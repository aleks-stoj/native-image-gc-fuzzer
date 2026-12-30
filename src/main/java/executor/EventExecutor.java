package executor;

import events.*;

import java.util.HashMap;
import java.util.Map;

public class EventExecutor {
    static Object[] gcRoots = new Object[1024];
    static final Map<Integer, Object> allocatedObjects = new HashMap<>();

    public void handleEvent(GCEvent event) {
        switch (event) {
            case AllocateObject object -> allocate(object.objectId(), new GCObject());
            case AllocateArray object -> {
                Object array = generateArray(object.elementType(), object.arrayLength());
                allocate(object.objectId(), array);
            }
            case Collect() -> System.gc();
            case AddGCRoot object -> setRoot(object.objectId(), allocatedObjects.get(object.objectId()));
            case RemoveGCRoot object -> removeRoot(object.objectId());
            case WriteFieldReference object -> {
                ((GCObject) allocatedObjects.get(object.sourceId())).fields[object.fieldIndex()] = allocatedObjects.get(object.targetId());
            }
            case WriteArrayReference object -> {
                ((Object[]) allocatedObjects.get(object.arrayId()))[object.arrayIndex()] = allocatedObjects.get(object.targetId());
            }
            default -> throw new IllegalStateException("Unexpected value: " + event);
        }
    }

    private void allocate(int id, Object object) {
        allocatedObjects.put(id, object);
        setRoot(id, object);
    }

    private void setRoot(int id, Object object) {
        gcRoots[id] = object;
    }

    private void removeRoot(int id) {
        gcRoots[id] = null;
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