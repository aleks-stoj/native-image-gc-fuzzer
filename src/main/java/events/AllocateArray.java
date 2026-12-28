package events;

import java.io.DataOutput;
import java.io.IOException;

public record AllocateArray(int objectId, ObjectType type, int arrayLength) implements GCEvent {
    @Override
    public int eventId() {
        return Event.ALLOCATE_ARRAY.ordinal();
    }

    @Override
    public void writeEvent(DataOutput out) throws IOException {
        out.writeInt(eventId());
        out.writeInt(objectId());
        out.writeInt(type().getId());
        out.writeInt(arrayLength());
    }
}