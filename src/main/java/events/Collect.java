package events;

public record Collect() implements GCEvent {
    @Override
    public int eventId() {
        return 3;
    }
}