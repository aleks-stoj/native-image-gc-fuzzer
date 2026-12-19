package events;

import java.io.DataOutput;
import java.io.IOException;

public record Collect() implements GCEvent {
    @Override
    public int eventId() {
        return Event.COLLECT.ordinal();
    }

    @Override
    public void writeEvent(DataOutput out) throws IOException {
        out.writeInt(eventId());
    }
}