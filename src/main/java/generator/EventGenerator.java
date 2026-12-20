package generator;

import events.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EventGenerator {
    private final Random random;
    private final List<Integer> allocatedObjects;

    private int nextObjectId = 0;

    public EventGenerator(long seed) {
        this.random = new Random(seed);
        this.allocatedObjects = new ArrayList<>();
    }

    private GCEvent generate() {
        return switch (random.nextInt(7)) {
            case 0 -> generateAllocatedObject();
            case 1 -> generateAllocatedArray();
            case 2 -> generateWriteFieldReference();
            case 3 -> generateWriteArrayReference();
            case 4 -> new Collect();
            case 5 -> generateAddGCRoot();
            case 6 -> generateRemoveGCRoot();
            default -> throw new IllegalStateException();
        };
    }

    private GCEvent generateAllocatedObject() {
        int id = nextObjectId++;
        allocatedObjects.add(id);
        return new AllocateObject(id);
    }

    private GCEvent generateAllocatedArray() {
        int id = nextObjectId++;
        int arrayTypeId = random.nextInt(0, ArrayType.values().length);
        ArrayType arrayType = ArrayType.values()[arrayTypeId];
        int arrayLength = random.nextInt(0,Integer.MAX_VALUE);
        allocatedObjects.add(id);
        return new AllocateArray(id, arrayType, arrayLength);
    }

    private GCEvent generateWriteFieldReference() {
        int sourceId = random.nextInt(0, Integer.MAX_VALUE);
        int fieldIndex = random.nextInt(0, Integer.MAX_VALUE);
        int targetId = random.nextInt(0, Integer.MAX_VALUE);
        return new WriteFieldReference(sourceId, fieldIndex, targetId);
    }

    private GCEvent generateWriteArrayReference() {
        int arrayLength = random.nextInt(0, Integer.MAX_VALUE);

        int sourceId = random.nextInt(0, Integer.MAX_VALUE);
        int arrayIndex = random.nextInt(0, arrayLength);
        int targetId = random.nextInt(0, Integer.MAX_VALUE);
        return new WriteArrayReference(sourceId, arrayIndex, targetId);
    }

    private GCEvent generateAddGCRoot() {
        int id = nextObjectId++;
        allocatedObjects.add(id);
        return new AddGCRoot(id);
    }

    private GCEvent generateRemoveGCRoot() {
        int id = nextObjectId++;
        allocatedObjects.add(id);
        return new RemoveGCRoot(id);
    }
    
    public List<GCEvent> createEventList(int length) {
        List<GCEvent> events = new ArrayList<>();
        
        for(int i = 0; i < length; i++) {
            events.add(generate());
        }
        
        return events;
    }
}
