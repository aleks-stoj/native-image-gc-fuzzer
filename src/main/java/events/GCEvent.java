package events;

import java.io.DataOutput;
import java.io.IOException;

public interface GCEvent {
    int eventId();
    void writeEvent(DataOutput out) throws IOException;
}