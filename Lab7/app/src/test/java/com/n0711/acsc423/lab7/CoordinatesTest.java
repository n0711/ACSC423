package com.n0711.acsc423.lab7;

import org.junit.Test;
import static org.junit.Assert.*;

public class CoordinatesTest {
    @Test public void acceptsDecimalsAndBoundaries() {
        assertEquals(34.6786, Coordinates.parse("34.6786", 90), 0.000001);
        assertEquals(-180, Coordinates.parse("-180", 180), 0);
        assertEquals(90, Coordinates.parse("90", 90), 0);
        assertEquals(33.04, Coordinates.parse("33,04", 180), 0.000001);
    }
    @Test public void rejectsInvalidCoordinates() {
        for (String invalid : new String[]{"", "abc", "NaN", "Infinity", "90.1", "-90.1"}) {
            assertThrows(IllegalArgumentException.class, () -> Coordinates.parse(invalid, 90));
        }
        assertThrows(IllegalArgumentException.class, () -> Coordinates.parse("180.1", 180));
    }
}
