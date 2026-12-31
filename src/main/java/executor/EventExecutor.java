package executor;

import events.*;
import events.util.ElementType;

import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class EventExecutor {
    static Object[] gcRoots = new Object[1024];
    final Map<Integer, WeakReference<Object>> allocatedObjects = new HashMap<>();

    public void handleEvent(GCEvent event) {
        switch (event) {
            case AllocateObject object -> allocate(object.objectId(), new GCObject());
            case AllocateArray object -> {
                Object array = generateArray(object.elementType(), object.arrayLength());
                allocate(object.objectId(), array);
            }
            case Collect object -> System.gc();
            case AddGCRoot object -> setRoot(object.objectId(), allocatedObjects.get(object.objectId()));
            case RemoveGCRoot object -> removeRoot(object.objectId());
            case WriteFieldReference object -> {
                ((GCObject) resolveWeakReference(object.sourceId())).fields[object.fieldIndex()]
                        = resolveWeakReference(object.targetId());}
            case WriteArrayReference object -> {
                ((Object[]) resolveWeakReference(object.arrayId()))[object.arrayIndex()]
                        = resolveWeakReference(object.targetId());
            }
            default -> throw new IllegalStateException("Unexpected value: " + event);
        }
    }

    /// Allocates a new Object or Array as strong reference
    /// @param id ID of object to be allocated
    /// @param object Object to be allocated
    private void allocate(int id, Object object) {
        allocatedObjects.put(id, new WeakReference<>(object));
        setRoot(id, object);
    }

    /// Adds an array or object to GC roots
    /// @param id ID of root to be added
    /// @param object Object to be added to root
    private void setRoot(int id, Object object) {
        if(id >= gcRoots.length) { // Copy into array of duplicate size, if gcRoots length gets exceeded
            gcRoots = Arrays.copyOf(gcRoots, gcRoots.length * 2);
        }
        gcRoots[id] = object;
    }

    /// Removes an array or object from GC roots
    /// @param id ID of root to be removed
    private void removeRoot(int id) {
        gcRoots[id] = null;
    }

    /// Resolves an object from a weak reference
    /// @param id ID of weak reference to be resolved
    private Object resolveWeakReference(int id) {
        WeakReference<Object> weakReference = allocatedObjects.get(id);
        Object object = weakReference.get();

        if(object == null) { // Instance of object has been already cleared by GC
            /*
            * TODO: Handle this somehow
            *  Either throw an exception or
            *  return some sort of dummy object
             */
        }

        return object;
    }

    /// Generates a new array of given type and length
    /// @param type Return [type](ElementType) of array
    /// @param length Array length
    /// @return One dimensional array of type with length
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