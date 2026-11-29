package serialization;

import events.GCEvent;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class EventSerializer {
    public void serializeEvents(List<GCEvent> events, String filename) {
        try(DataOutputStream out = new DataOutputStream(new FileOutputStream(filename))){
            for(GCEvent event : events) {
                event.writeEvent(out);
            }
            System.out.println("Event(s) serialized!");
        } catch (IOException e) {
            System.out.println("Serialization failed: " + e);
        }
    }


}
