package com.google.android.music.ui;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.google.android.music.NautilusStatus;
import org.junit.Test;

public class HomeOfflineLibraryPolicyTest {
    @Test
    public void unavailableBackendStillShowsLocalLibrary() {
        assertTrue(HomeActivity.shouldShowLibraryForStatus(NautilusStatus.UNAVAILABLE));
        assertTrue(HomeActivity.shouldShowLibraryForStatus(NautilusStatus.GOT_NAUTILUS));
    }

    @Test
    public void pendingSignupStatusesDoNotSelectOfflineLibrary() {
        assertFalse(HomeActivity.shouldShowLibraryForStatus(NautilusStatus.TRIAL_AVAILABLE));
        assertFalse(HomeActivity.shouldShowLibraryForStatus(NautilusStatus.PURCHASE_AVAILABLE_NO_TRIAL));
    }
}
