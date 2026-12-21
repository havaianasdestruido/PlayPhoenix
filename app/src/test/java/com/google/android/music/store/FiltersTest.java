package com.google.android.music.store;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class FiltersTest {
    @Test
    public void mapsEveryFilterVariantFromRecoveredDecisionTable() {
        assertEquals(0, Filters.getMusicFilterIndex(false, false, false, true));
        assertEquals(3, Filters.getMusicFilterIndex(false, false, false, false));
        assertEquals(0, Filters.getMusicFilterIndex(true, false, true, true));
        assertEquals(3, Filters.getMusicFilterIndex(true, false, true, false));
        assertEquals(1, Filters.getMusicFilterIndex(true, true, false, true));
        assertEquals(4, Filters.getMusicFilterIndex(true, true, false, false));
        assertEquals(2, Filters.getMusicFilterIndex(true, true, true, true));
        assertEquals(5, Filters.getMusicFilterIndex(true, true, true, false));
    }
}
