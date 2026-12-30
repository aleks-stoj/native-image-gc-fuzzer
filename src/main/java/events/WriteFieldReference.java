package events;

import events.util.Event;

import java.io.DataOutput;
import java.io.IOException;

public record WriteFieldReference(int sourceId, int fieldIndex, int targetId) implements GCEvent{
    @Override
    public int eventId() {
        return Event.WRITE_FIELD_REFERENCE.ordinal();
    }

    @Override
    public void writeEvent(DataOutput out) throws IOException {
        out.writeInt(eventId());
        out.writeInt(sourceId());
        out.writeInt(fieldIndex());
        out.writeInt(targetId());
    }
}
