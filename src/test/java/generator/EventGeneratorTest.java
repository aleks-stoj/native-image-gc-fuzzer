package generator;

import events.*;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class EventGeneratorTest {
    private static final int MAX_ARRAY_LENGTH = 5;

    @Test
    public void sameSeedProducesSameEvents() {
        EventGenerator generator1 = new EventGenerator(123L);
        EventGenerator generator2 = new EventGenerator(123L);

        assertEquals(generator1.createEventList(100), generator2.createEventList(100));
    }

    @Test
    public void differentSeedsProduceDifferentEvents() {
        EventGenerator generator1 = new EventGenerator(123L);
        EventGenerator generator2 = new EventGenerator(456L);

        assertNotEquals(generator1.createEventList(100), generator2.createEventList(100));
    }

    @Test
    public void generatedArrayHasValidLength() {
        EventGenerator generator = new EventGenerator(123L);
        List<GCEvent> eventList = generator.createEventList(100);

        for(GCEvent event : eventList) {
            if(event instanceof AllocateArray array) {
                assertTrue(array.arrayLength() >= 0);
                assertTrue(array.arrayLength() <= MAX_ARRAY_LENGTH);
            }
        }
    }

    @Test
    public void fieldReferenceTargetsExistingObject() {
        EventGenerator generator = new EventGenerator(123L);
        List<GCEvent> eventList = generator.createEventList(100);
        Set<Integer> allocatedIds = new HashSet<>();


        for(GCEvent event : eventList) {
            if(event instanceof AllocateObject(int objectId)) {
                allocatedIds.add(objectId);
            }
            else if(event instanceof AllocateArray array) {
                allocatedIds.add(array.objectId());
            }
            else if(event instanceof WriteFieldReference reference) {
                assertTrue(allocatedIds.contains(reference.targetId()));
            }
        }
    }

    @Test
    public void arrayReferenceTargetsExistingObject() {
        EventGenerator generator = new EventGenerator(123L);
        List<GCEvent> eventList = generator.createEventList(100);
        Set<Integer> allocatedIds = new HashSet<>();


        for(GCEvent event : eventList) {
            if(event instanceof AllocateObject(int objectId)) {
                allocatedIds.add(objectId);
            }
            else if(event instanceof AllocateArray array) {
                allocatedIds.add(array.objectId());
            }
            else if(event instanceof WriteArrayReference reference) {
                assertTrue(allocatedIds.contains(reference.targetId()));
            }
        }
    }
}