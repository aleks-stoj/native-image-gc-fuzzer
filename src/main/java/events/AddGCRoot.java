package events;

import java.io.DataOutput;
import java.io.IOException;

public record AddGCRoot(int objectId) implements GCEvent {
    @Override
    public int eventId() {
        return 4;
    }

    @Override
    public void writeEvent(DataOutput out) throws IOException {
        out.writeInt(eventId());
        out.writeInt(objectId());
    }
}
