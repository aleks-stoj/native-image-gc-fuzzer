package generator;

import events.*;

import java.util.*;

public class EventGenerator {
    // Maximum field count for objects - how many field an object can be generated with
    private static final int MAX_OBJECT_FIELDS = 3;
    // Maximum array length
    private static final int MAX_ARRAY_LENGTH = 5;

    private final Random random;
    private final Map<Integer, ModelHeapObject> allocatedObjects;
    private final List<Integer> roots;

    private int nextObjectId = 0;

    public EventGenerator(long seed) {
        this.random = new Random(seed);
        this.allocatedObjects = new HashMap<>();
        this.roots = new ArrayList<>();
    }

    public List<GCEvent> createEventList(int length) {
        List<GCEvent> events = new ArrayList<>();

        for(int i = 0; i < length; i++) {
            events.add(generate());
        }

        return events;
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
        int id = addRootObject(new ModelHeapObject(ObjectType.OBJECT, null, new Integer[MAX_OBJECT_FIELDS]));
        return new AllocateObject(id);
    }

    private GCEvent generateAllocatedArray() {
        ObjectType objectType = ObjectType.ARRAY;
        int arrayLength = random.nextInt(MAX_ARRAY_LENGTH + 1);
        ElementType elementType = ElementType.values()[random.nextInt(ElementType.values().length)];
        int id = addRootObject(new ModelHeapObject(objectType, elementType, new Integer[arrayLength]));
        return new AllocateArray(id, objectType, elementType, arrayLength);
    }

    private GCEvent generateWriteFieldReference() {
        List<Integer> reachable = getReachableIds();
        List<Integer> sources = reachable.stream()
                .filter(id -> allocatedObjects.get(id).objectType() == ObjectType.OBJECT)
                .filter(id -> allocatedObjects.get(id).references().length > 0)
                .toList();

        if(sources.isEmpty()) { // no sources --> generate new object
            return generateAllocatedObject();
        }

        int sourceId = sources.get(random.nextInt(sources.size()));
        int fieldIndex = random.nextInt(allocatedObjects.get(sourceId).references().length);
        int targetId = reachable.get(random.nextInt(reachable.size()));

        allocatedObjects.get(sourceId).references()[fieldIndex] = targetId;

        return new WriteFieldReference(sourceId, fieldIndex, targetId);
    }

    private GCEvent generateWriteArrayReference() {
        List<Integer> reachable = getReachableIds();
        List<Integer> sources = reachable.stream() // Select sources which are arrays and have at least 1 element
                .filter(id -> allocatedObjects.get(id).objectType() == ObjectType.ARRAY)
                .filter(id -> allocatedObjects.get(id).references().length > 0)
                .toList();

        if(sources.isEmpty()) { // no sources --> generate new object
            return generateAllocatedObject();
        }

        int sourceId = sources.get(random.nextInt(sources.size()));
        int arrayIndex = random.nextInt(allocatedObjects.get(sourceId).references().length);

        List<Integer> targets = reachable.stream() // Targets must have identical object and element types
                .filter(id -> allocatedObjects.get(id).objectType() == allocatedObjects.get(sourceId).objectType())
                .filter(id -> allocatedObjects.get(id).elementType() == allocatedObjects.get(sourceId).elementType())
                .toList();

        int targetId = targets.get(random.nextInt(targets.size()));

        allocatedObjects.get(sourceId).references()[arrayIndex] = targetId;

        return new WriteArrayReference(sourceId, arrayIndex, targetId);
    }

    private GCEvent generateAddGCRoot() {
        List<Integer> candidates = getReachableIds().stream()
                .filter(id -> !roots.contains(id))
                .toList();

        if(candidates.isEmpty()) { // There are no candidates --> generate object
            return generateAllocatedObject();
        }

        int id = candidates.get(random.nextInt(candidates.size()));
        roots.add(id);
        return new AddGCRoot(id);
    }

    private GCEvent generateRemoveGCRoot() {
        if(roots.isEmpty()) { // There are no roots --> generate object
            return generateAllocatedObject();
        }

        int id = roots.get(random.nextInt(roots.size()));
        roots.remove(Integer.valueOf(id));
        return new RemoveGCRoot(id);
    }

    // TODO: Is separating object allocation and root generation a worthwhile goal?
    /// Adds objects to model heap.
    /// Important for roots and reachability.
    /// @return Object id
    private int addRootObject(ModelHeapObject object) {
        int id = nextObjectId++;
        allocatedObjects.put(id, object);
        roots.add(id);
        return id;
    }

    /// Returns all IDs that are reachable from a root
    /// @return List of IDs reachable by a root
    private List<Integer> getReachableIds() {
        Set<Integer> seen = new HashSet<>(roots);
        List<Integer> found = new ArrayList<>(roots);

        for(int i = 0; i < found.size(); i++) {
            for(Integer child : allocatedObjects.get(found.get(i)).references()) {
                if(child != null && seen.add(child)) {
                    found.add(child);
                }
            }
        }

        return found;
    }
}
