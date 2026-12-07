package com.google.android.music;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Test;

/**
 * Phase 01 smoke unit tests verifying AGP-generated BuildConfig metadata and
 * materialized resource symbol availability.
 */
public class Phase01BuildConfigTest {

    @Test
    public void buildConfigMatchesOriginalSnapshotMetadata() {
        assertEquals("com.google.android.music", BuildConfig.APPLICATION_ID);
        assertEquals(82611, BuildConfig.VERSION_CODE);
        assertEquals("8.22.8261-1.P", BuildConfig.VERSION_NAME);
    }

    @Test
    public void materializedLayoutAliasAndCompatRDelegateToAppR() {
        assertNotEquals(0, R.layout.nowplaying_art_page);
        assertEquals(R.id.BindAdapter_viewResId, com.google.android.libraries.bind.R.id.BindAdapter_viewResId);
    }
}
