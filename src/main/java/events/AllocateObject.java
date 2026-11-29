package events;

public record AllocateObject(int objectId) implements GCEvent {
    @Override
    public int eventId() {
        return 1;
    }
}