package serialization;

import nativeevents.*;
import org.graalvm.nativeimage.UnmanagedMemory;
import org.graalvm.word.Pointer;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class EventDeserializer {
    public void deserializeEvents(String filename) throws IOException {
        int fileSize = (int) Files.size(Path.of(filename));
        Pointer memory = UnmanagedMemory.malloc(fileSize);
        try(DataInputStream in = new DataInputStream(new FileInputStream(filename))) {
            for(int offset = 0; offset < fileSize; offset += Integer.BYTES) {
                memory.writeInt(offset, in.readInt());
            }
            printEvents(memory, fileSize);
        }
        finally {
            UnmanagedMemory.free(memory);
        }
        System.out.println("Event(s) deserialized!");
    }

    private void printEvents(Pointer memory, int fileSize) throws IOException {
        int offset = 0;

        while (offset < fileSize) {
            int eventId = memory.readInt(offset);

            switch (eventId) {
                case 1 -> {
                    System.out.println("AllocateObject[objectId=" + memory.readInt(offset + 4) + "]");
                    offset += 8;
                }

                case 2 -> {
                    System.out.println("AllocateArray[objectId=" + memory.readInt(offset + 4) + ", arrayLength=" + memory.readInt(offset + 8) + "]");
                    offset += 12;
                }

                case 3 -> {
                    System.out.println("Collect[]");
                    offset += 4;
                }

                case 4 -> {
                    System.out.println("AddGCRoot[objectId=" + memory.readInt(offset + 4) + "]");
                    offset += 8;
                }

                case 5 -> {
                    System.out.println("RemoveGCRoot[objectId=" + memory.readInt(offset + 4) + "]");
                    offset += 8;
                }

                case 6 -> {
                    System.out.println("WriteFieldReference[sourceId=" + memory.readInt(offset + 4) + ", fieldIndex=" + memory.readInt(offset + 8) + ", targetId=" + memory.readInt(offset + 12) + "]");
                    offset += 16;
                }

                case 7 -> {
                    System.out.println("WriteArrayReference[arrayId=" + memory.readInt(offset + 4) + ", arrayIndex=" + memory.readInt(offset + 8) + ", targetId=" + memory.readInt(offset + 12) + "]");
                    offset += 16;
                }

                default -> throw new IOException("Unknown Event ID: " + eventId);
            }
        }
    }
}