package events;

public record AddGCRoot(int objectId) implements GCEvent {
    @Override
    public int eventId() {
        return 4;
    }
}
