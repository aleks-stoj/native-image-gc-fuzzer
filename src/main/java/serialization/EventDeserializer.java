package serialization;

import events.GCEvent;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EventDeserializer {
    public List<GCEvent> deserializeEvents(String filename) {
        List<GCEvent> events = new ArrayList<>();
        var filter = ObjectInputFilter.Config.createFilter("events.GCEvent;events.Collect;events.AllocateObject;!*;");
        try(FileInputStream file = new FileInputStream(filename);
            ObjectInputStream in = new ObjectInputStream(file)) {
            in.setObjectInputFilter(filter);
            while (true) {
                try {
                    GCEvent event = (GCEvent) in.readObject();
                    events.add(event);
                } catch (EOFException e) {
                    break;
                }
            }

            System.out.println("Event(s) deserialized!");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization failed: " + e.getMessage());
        }

        return events;
    }
}
