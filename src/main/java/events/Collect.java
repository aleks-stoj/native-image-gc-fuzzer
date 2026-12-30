package events;

import events.util.Event;
import events.util.GCGeneration;

import java.io.DataOutput;
import java.io.IOException;

public record Collect(GCGeneration generation) implements GCEvent {
    @Override
    public int eventId() {
        return Event.COLLECT.ordinal();
    }

    @Override
    public void writeEvent(DataOutput out) throws IOException {
        out.writeInt(eventId());
        out.writeInt(generation().getId());
    }
}