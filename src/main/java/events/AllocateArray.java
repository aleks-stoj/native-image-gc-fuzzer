package events;

import events.util.ElementType;
import events.util.Event;

import java.io.DataOutput;
import java.io.IOException;

public record AllocateArray(int objectId, ElementType elementType, int arrayLength) implements GCEvent {
    @Override
    public int eventId() {
        return Event.ALLOCATE_ARRAY.ordinal();
    }

    @Override
    public void writeEvent(DataOutput out) throws IOException {
        out.writeInt(eventId());
        out.writeInt(objectId());
        out.writeInt(elementType().getId());
        out.writeInt(arrayLength());
    }
}