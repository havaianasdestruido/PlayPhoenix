package com.google.android.music;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Smoke unit tests verifying the Phase 01 Gradle application configuration and
 * generated BuildConfig / R metadata.
 */
public class Phase01ProjectConfigTest {

    @Test
    public void buildConfigMatchesBaselineApkMetadata() {
        assertEquals("com.google.android.music", BuildConfig.APPLICATION_ID);
        assertEquals(82611, BuildConfig.VERSION_CODE);
        assertEquals("8.22.8261-1.P", BuildConfig.VERSION_NAME);
        assertTrue(BuildConfig.DEBUG);
    }

    @Test
    public void generatedAppRContainsMaterializedPublicOnlySymbols() {
        // Standalone id materialized from docs/phase00/public_only_symbols.tsv
        assertTrue(R.id.BindAdapter_viewResId != 0);
        // Layout alias restored after JADX omission (values/layouts.xml)
        assertTrue(R.layout.nowplaying_art_page != 0);
        assertTrue(R.layout.nowplaying_art_page_regular != 0);
        assertTrue(R.layout.nowplaying_art_page_mutant != 0);
    }

    @Test
    public void forwardingLibraryRDelegatesToGeneratedAppR() {
        assertEquals(R.id.BindAdapter_viewResId,
                com.google.android.libraries.bind.R.id.BindAdapter_viewResId);
        assertEquals(R.styleable.ActionMenuView.length,
                android.support.v7.appcompat.R.styleable.ActionMenuView.length);
    }
}
