package com.google.android.libraries.performance.primes;

import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class PrimesDirStatsConfigurations {
    private boolean enabled;
    private Pattern[] listFilesPatterns;
    private int maxFolderDepth;

    public boolean isEnabled() {
        return this.enabled;
    }

    public int getMaxFolderDepth() {
        return this.maxFolderDepth;
    }

    public Pattern[] getListFilesPatterns() {
        return (Pattern[]) this.listFilesPatterns.clone();
    }
}
