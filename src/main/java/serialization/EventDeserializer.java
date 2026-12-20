package serialization;

import com.oracle.svm.core.os.RawFileOperationSupport;
import events.Event;
import events.ArrayType;
import org.graalvm.nativeimage.UnmanagedMemory;
import org.graalvm.word.Pointer;
import org.graalvm.word.WordFactory;

import java.io.IOException;

public class EventDeserializer {
    public void deserializeEvents(String filename) throws IOException {
        RawFileOperationSupport rawFileOperationSupport = RawFileOperationSupport.nativeByteOrder();
        RawFileOperationSupport.RawFileDescriptor rawFileDescriptor = rawFileOperationSupport.open(filename, RawFileOperationSupport.FileAccessMode.READ);

        if(!rawFileOperationSupport.isValid(rawFileDescriptor)) {
            throw new IOException("Could not open file " + filename);
        }

        try {
            long fileSize = rawFileOperationSupport.size(rawFileDescriptor);
            Pointer memory = UnmanagedMemory.malloc(Math.toIntExact(fileSize));

            try{
                for(int offset = 0; offset < fileSize; offset += Integer.BYTES) {
                    long readBytes = rawFileOperationSupport.read(rawFileDescriptor, memory.add(offset),
                            WordFactory.unsigned(fileSize - offset));

                    if(readBytes < 0) {
                        throw new IOException("File read operation was unsuccessful");
                    }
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
                    //AllocateObject object = (AllocateObject) memory.toObject();
                    System.out.println("AllocateObject[objectId=" + /*object.objectId()*/ Integer.reverseBytes(memory.readInt(offset + 4)) + "]");
                    offset += 8;
                }

                case ALLOCATE_ARRAY -> {
                    System.out.println("AllocateArray[objectId=" + Integer.reverseBytes(memory.readInt(offset + 4))
                            + ", arrayType=" + decodeArrayType(Integer.reverseBytes(memory.readInt(offset + 8)))
                            + ", arrayLength=" + Integer.reverseBytes(memory.readInt(offset + 12)) + "]");
                    offset += 16;
                }

                case COLLECT -> {
                    System.out.println("Collect[]");
                    offset += 4;
                }

                case ADD_GC_ROOT -> {
                    System.out.println("AddGCRoot[objectId=" + Integer.reverseBytes(memory.readInt(offset + 4)) + "]");
                    offset += 8;
                }

                case REMOVE_GC_ROOT -> {
                    System.out.println("RemoveGCRoot[objectId=" + Integer.reverseBytes(memory.readInt(offset + 4)) + "]");
                    offset += 8;
                }

                case WRITE_FIELD_REFERENCE -> {
                    System.out.println("WriteFieldReference[sourceId=" + Integer.reverseBytes(memory.readInt(offset + 4)) +
                            ", fieldIndex=" + Integer.reverseBytes(memory.readInt(offset + 8)) +
                            ", targetId=" + Integer.reverseBytes(memory.readInt(offset + 12)) + "]");
                    offset += 16;
                }

                case WRITE_ARRAY_REFERENCE -> {
                    System.out.println("WriteArrayReference[arrayId=" + Integer.reverseBytes(memory.readInt(offset + 4)) +
                            ", arrayIndex=" + Integer.reverseBytes(memory.readInt(offset + 8)) +
                            ", targetId=" + Integer.reverseBytes(memory.readInt(offset + 12)) + "]");
                    offset += 16;
                }

                default -> throw new IOException("Unknown Event ID: " + eventId);
            }
        }
    }

    /// Returns the name associated to the typeId defined in [ArrayType]
    private String decodeArrayType(int typeId) {
        ArrayType type = ArrayType.values()[typeId];
        return switch (type) {
            case ArrayType.OBJECT -> "Object";
            case ArrayType.INT -> "int";
            case ArrayType.LONG -> "long";
            case ArrayType.FLOAT -> "float";
            case ArrayType.DOUBLE -> "double";
            case ArrayType.STRING -> "String";
            default -> throw new EnumConstantNotPresentException(type.getDeclaringClass(), "Unknown array type");
        };
    }
}