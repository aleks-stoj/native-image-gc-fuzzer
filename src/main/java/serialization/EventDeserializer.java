package serialization;

import com.oracle.svm.core.os.RawFileOperationSupport;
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

            switch (eventId) {
                case 1 -> {
                    System.out.println("AllocateObject[objectId=" + Integer.reverseBytes(memory.readInt(offset + 4)) + "]");
                    offset += 8;
                }

                case 2 -> {
                    System.out.println("AllocateArray[objectId=" + Integer.reverseBytes(memory.readInt(offset + 4))
                            + ", arrayLength=" + Integer.reverseBytes(memory.readInt(offset + 8)) + "]");
                    offset += 12;
                }

                case 3 -> {
                    System.out.println("Collect[]");
                    offset += 4;
                }

                case 4 -> {
                    System.out.println("AddGCRoot[objectId=" + Integer.reverseBytes(memory.readInt(offset + 4)) + "]");
                    offset += 8;
                }

                case 5 -> {
                    System.out.println("RemoveGCRoot[objectId=" + Integer.reverseBytes(memory.readInt(offset + 4)) + "]");
                    offset += 8;
                }

                case 6 -> {
                    System.out.println("WriteFieldReference[sourceId=" + Integer.reverseBytes(memory.readInt(offset + 4)) +
                            ", fieldIndex=" + Integer.reverseBytes(memory.readInt(offset + 8)) +
                            ", targetId=" + Integer.reverseBytes(memory.readInt(offset + 12)) + "]");
                    offset += 16;
                }

                case 7 -> {
                    System.out.println("WriteArrayReference[arrayId=" + Integer.reverseBytes(memory.readInt(offset + 4)) +
                            ", arrayIndex=" + Integer.reverseBytes(memory.readInt(offset + 8)) +
                            ", targetId=" + Integer.reverseBytes(memory.readInt(offset + 12)) + "]");
                    offset += 16;
                }

                default -> throw new IOException("Unknown Event ID: " + eventId);
            }
        }
    }
}