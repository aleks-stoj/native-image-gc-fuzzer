package events;

public record WriteFieldReference(int sourceId, int fieldIndex, int targetId) implements GCEvent{
    @Override
    public int eventId() {
        return 6;
    }
}
