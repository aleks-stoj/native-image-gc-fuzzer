package executor;

import events.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventExecutor {
    Map<Integer, Object> allocatedObjects = new HashMap<>();
    List<Integer> roots = new ArrayList<>();

    public void executeEvent(GCEvent event) {
        switch (event) {
            case AllocateObject(int id) -> registerEvent(id, new GCObject());
            case AllocateArray(int id, ElementType type, int length) -> {
                Object array = generateArray(type, length);
                registerEvent(id, array);
            }
            case Collect() -> System.gc();
            case AddGCRoot(int id) -> allocatedObjects.put(id, new GCObject());
            case RemoveGCRoot(int id) -> allocatedObjects.remove(id);
            case WriteFieldReference(int sourceId, int fieldIndex, int targetId) -> allocatedObjects.put(sourceId, new GCObject());
            case WriteArrayReference(int arrayId, int arrayIndex, int targetId) -> allocatedObjects.put(arrayId, new GCObject());
            default -> throw new IllegalStateException("Unexpected value: " + event);
        }
    }

    private void registerEvent(int id, Object object) {
        allocatedObjects.put(id, object);
        roots.add(id);
    }

    /// Generates a new array of given type and length
    private Object generateArray(ElementType type, int length) {
        return switch (type) {
            case OBJECT -> new Object[length];
            case INT -> new int[length];
            case LONG -> new long[length];
            case FLOAT -> new float[length];
            case DOUBLE -> new double[length];
            case CHAR -> new char[length];
            case BOOLEAN -> new boolean[length];
            case BYTE -> new byte[length];
            case SHORT -> new short[length];
        };
    }
}