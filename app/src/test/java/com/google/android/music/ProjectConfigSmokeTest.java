package com.google.android.music;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Minimal Phase 01 JVM unit test verifying the Gradle test task and generated
 * BuildConfig metadata match the original Google Play Music 8.22.8261-1.P snapshot.
 */
public class ProjectConfigSmokeTest {

    @Test
    public void buildConfigMatchesSnapshotMetadata() {
        assertEquals("com.google.android.music", BuildConfig.APPLICATION_ID);
        assertEquals(82611, BuildConfig.VERSION_CODE);
        assertEquals("8.22.8261-1.P", BuildConfig.VERSION_NAME);
        assertNotNull(BuildConfig.BUILD_TYPE);
    }
}
