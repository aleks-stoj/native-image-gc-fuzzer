package events;

import java.io.DataOutput;
import java.io.IOException;

public record RemoveGCRoot(int objectId) implements GCEvent {
    @Override
    public int eventId() {
        return 5;
    }

    @Override
    public void writeEvent(DataOutput out) throws IOException {
        out.writeInt(eventId());
        out.writeInt(objectId());
    }
}
