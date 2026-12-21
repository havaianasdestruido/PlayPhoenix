package com.google.android.music.ui.tutorial;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class TutorialUtilsOfflineStartupTest {
    @Test
    public void offlineStartupNeverLaunchesSignupTutorial() {
        assertFalse(TutorialUtils.shouldLaunchStartupTutorial(false, false, true, true, false));
        assertFalse(TutorialUtils.shouldLaunchStartupTutorial(false, true, false, false, false));
        assertFalse(TutorialUtils.shouldLaunchStartupTutorial(false, true, false, true, true));
    }

    @Test
    public void onlineStartupPreservesSignupAndFirstRunRules() {
        assertTrue(TutorialUtils.shouldLaunchStartupTutorial(true, false, true, false, true));
        assertTrue(TutorialUtils.shouldLaunchStartupTutorial(true, true, false, true, true));
        assertTrue(TutorialUtils.shouldLaunchStartupTutorial(true, true, false, false, false));
        assertFalse(TutorialUtils.shouldLaunchStartupTutorial(true, true, false, false, true));
    }
}
