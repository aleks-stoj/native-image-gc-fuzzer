package events;

import events.util.Event;

import java.io.DataOutput;
import java.io.IOException;

public record AllocateObject(int objectId) implements GCEvent {
    @Override
    public int eventId() {
        return Event.ALLOCATE_OBJECT.ordinal();
    }

    @Override
    public void writeEvent(DataOutput out) throws IOException {
        out.writeInt(eventId());
        out.writeInt(objectId());
    }
}