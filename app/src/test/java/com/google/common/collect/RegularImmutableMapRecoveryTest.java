package com.google.common.collect;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.fail;

import org.junit.Test;

public class RegularImmutableMapRecoveryTest {
    @Test public void buildsAndLooksUpCollidingKeys() {
        ImmutableMap<String, Integer> map = ImmutableMap.<String, Integer>builder()
                .put("Aa", 1).put("BB", 2).put("third", 3).build();
        assertEquals(Integer.valueOf(1), map.get("Aa"));
        assertEquals(Integer.valueOf(2), map.get("BB"));
        assertEquals(Integer.valueOf(3), map.get("third"));
        assertNull(map.get("missing"));
    }

    @Test public void rejectsDuplicateKeys() {
        try {
            ImmutableMap.<String, Integer>builder().put("same", 1).put("same", 2).build();
            fail("Expected duplicate key to be rejected");
        } catch (IllegalArgumentException expected) {
            // Duplicate entries are invalid immutable maps.
        }
    }
}
