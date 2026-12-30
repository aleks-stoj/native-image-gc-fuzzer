package events;

import events.util.Event;

import java.io.DataOutput;
import java.io.IOException;

public record RemoveGCRoot(int objectId) implements GCEvent {
    @Override
    public int eventId() {
        return Event.REMOVE_GC_ROOT.ordinal();
    }

    @Override
    public void writeEvent(DataOutput out) throws IOException {
        out.writeInt(eventId());
        out.writeInt(objectId());
    }
}
