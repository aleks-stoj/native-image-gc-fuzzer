package events;

import events.util.Event;

import java.io.DataOutput;
import java.io.IOException;

public record WriteArrayReference(int arrayId, int arrayIndex, int targetId) implements GCEvent {
    @Override
    public int eventId() {
        return Event.WRITE_ARRAY_REFERENCE.ordinal();
    }

    @Override
    public void writeEvent(DataOutput out) throws IOException {
        out.writeInt(eventId());
        out.writeInt(arrayId());
        out.writeInt(arrayIndex());
        out.writeInt(targetId());
    }
}
