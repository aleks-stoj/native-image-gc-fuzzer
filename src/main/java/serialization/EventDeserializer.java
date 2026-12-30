package serialization;

import com.oracle.svm.core.os.RawFileOperationSupport;
import events.util.ElementType;
import events.util.Event;
import events.util.GCGeneration;
import events.util.ObjectType;
import nativeevents.*;
import org.graalvm.nativeimage.UnmanagedMemory;
import org.graalvm.nativeimage.c.struct.SizeOf;
import org.graalvm.word.Pointer;
import org.graalvm.word.WordFactory;

import java.io.IOException;
import java.nio.ByteOrder;

public class EventDeserializer {
    public void deserializeEvents(String filename) throws IOException {
        RawFileOperationSupport rawFileOperationSupport = RawFileOperationSupport.littleEndian();
        RawFileOperationSupport.RawFileDescriptor rawFileDescriptor = rawFileOperationSupport.open(filename, RawFileOperationSupport.FileAccessMode.READ);

        if(!rawFileOperationSupport.isValid(rawFileDescriptor)) {
            throw new IOException("Could not open file " + filename);
        }

        try {
            long fileSize = rawFileOperationSupport.size(rawFileDescriptor);
            Pointer memory = UnmanagedMemory.malloc(Math.toIntExact(fileSize));
            long offset = 0;

            try{
                while(offset < fileSize) {
                    long readBytes = rawFileOperationSupport.read(rawFileDescriptor, memory.add(Math.toIntExact(offset)),
                            WordFactory.unsigned(fileSize - offset));

                    if(readBytes <= 0) {
                        throw new IOException("File read operation was unsuccessful");
                    }

                    offset += readBytes;
                }
                printEvents(memory, Math.toIntExact(fileSize));
            }
            finally {
                UnmanagedMemory.free(memory);
            }
        }
        finally {
            rawFileOperationSupport.close(rawFileDescriptor);
        }

        System.out.println("Event(s) deserialized!");
    }

    private void printEvents(Pointer memory, int fileSize) throws IOException {
        int offset = 0;

        while (offset < fileSize) {
            int eventId = Integer.reverseBytes(memory.readInt(offset));
            Event event = Event.values()[eventId];
            switch (event) {
                case ALLOCATE_OBJECT -> {
                    AllocateObjectStruct allocateObject = (AllocateObjectStruct) memory.add(offset);
                    System.out.println("AllocateObject[objectId=" + decodeEventField(allocateObject.getObjectId()) + "]");
                    offset += getSizeOf(event);
                }

                case ALLOCATE_ARRAY -> {
                    AllocateArrayStruct allocateArray = (AllocateArrayStruct) memory.add(offset);
                    System.out.println("AllocateArray[objectId=" + decodeEventField(allocateArray.getObjectId())
                            + ", elementType=" + decodeArrayType(decodeEventField(allocateArray.getElementType()))
                            + ", arrayLength=" + decodeEventField(allocateArray.getArrayLength()) + "]");
                    offset += getSizeOf(event);
                }

                case COLLECT -> {
                    CollectStruct collect = (CollectStruct) memory.add(offset);
                    System.out.println("Collect[generation=" + decodeGeneration(collect.getGenerationId()) + "]");
                    offset += getSizeOf(event);
                }

                case ADD_GC_ROOT -> {
                    AddGCRootStruct addGCRoot = (AddGCRootStruct) memory.add(offset);
                    System.out.println("AddGCRoot[objectId=" + decodeEventField(addGCRoot.getObjectId()) + "]");
                    offset += getSizeOf(event);
                }

                case REMOVE_GC_ROOT -> {
                    RemoveGCRootStruct removeGCRoot = (RemoveGCRootStruct) memory.add(offset);
                    System.out.println("RemoveGCRoot[objectId=" + decodeEventField(removeGCRoot.getObjectId()) + "]");
                    offset += getSizeOf(event);
                }

                case WRITE_FIELD_REFERENCE -> {
                    WriteFieldReferenceStruct writeFieldReference = (WriteFieldReferenceStruct) memory.add(offset);
                    System.out.println("WriteFieldReference[sourceId=" + decodeEventField(writeFieldReference.getSourceId()) +
                            ", fieldIndex=" + decodeEventField(writeFieldReference.getFieldIndex()) +
                            ", targetId=" + decodeEventField(writeFieldReference.getTargetId()) + "]");
                    offset += getSizeOf(event);
                }

                case WRITE_ARRAY_REFERENCE -> {
                    WriteArrayReferenceStruct writeArrayReference = (WriteArrayReferenceStruct) memory.add(offset);
                    System.out.println("WriteArrayReference[arrayId=" + decodeEventField(writeArrayReference.getArrayId()) +
                            ", arrayIndex=" + decodeEventField(writeArrayReference.getArrayIndex()) +
                            ", targetId=" + decodeEventField(writeArrayReference.getTargetId()) + "]");
                    offset += getSizeOf(event);
                }

                default -> throw new IOException("Unknown Event ID: " + eventId);
            }
        }
    }

    /// Returns the name associated to the typeId defined in [ObjectType]
    private String decodeArrayType(int typeId) {
        ElementType type = ElementType.values()[typeId];
        return switch (type) {
            case ElementType.OBJECT -> "Object";
            case ElementType.INT -> "int";
            case ElementType.LONG -> "long";
            case ElementType.FLOAT -> "float";
            case ElementType.DOUBLE -> "double";
            case ElementType.CHAR -> "char";
            case ElementType.BOOLEAN -> "boolean";
            case ElementType.BYTE -> "byte";
            case ElementType.SHORT -> "short";
        };
    }

    /// Reverses bytes if endianness necessitates it
    private int decodeEventField(int eventField) {
        return ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN
                ? Integer.reverseBytes(eventField)
                : eventField;
    }

    /// Reverses bytes if endianness necessitates it
    private String decodeGeneration(int generationId) {
        generationId = decodeEventField(generationId);
        GCGeneration generation = GCGeneration.values()[generationId];
        return switch (generation) {
            case GCGeneration.YOUNG_GEN -> "Young Generation";
            case GCGeneration.OLD_GEN -> "Old Generation";
        };
    }

    /// Returns size of Event RawStruct
    /// @param event Garbage Collector event
    /// @return Size of Event RawStruct in Native Image
    private int getSizeOf(Event event) {
        return switch (event) {
            case ALLOCATE_OBJECT -> SizeOf.get(AllocateObjectStruct.class);
            case ALLOCATE_ARRAY -> SizeOf.get(AllocateArrayStruct.class);
            case COLLECT -> SizeOf.get(CollectStruct.class);
            case ADD_GC_ROOT -> SizeOf.get(AddGCRootStruct.class);
            case REMOVE_GC_ROOT -> SizeOf.get(RemoveGCRootStruct.class);
            case WRITE_FIELD_REFERENCE -> SizeOf.get(WriteFieldReferenceStruct.class);
            case WRITE_ARRAY_REFERENCE -> SizeOf.get(WriteArrayReferenceStruct.class);
        };
    }
}