package generator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class EventGeneratorTest {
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
}