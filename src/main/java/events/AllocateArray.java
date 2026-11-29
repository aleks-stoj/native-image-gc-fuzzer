package events;

public record AllocateArray(int objectId, int arrayLength) implements GCEvent {
    @Override
    public int eventId() {
        return 2;
    }
}