package events;

public record RemoveGCRoot(int objectId) implements GCEvent {
    @Override
    public int eventId() {
        return 5;
    }
}
