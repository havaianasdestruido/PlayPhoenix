package com.google.android.libraries.performance.primes.leak;

import java.util.List;

/* loaded from: classes.dex */
public interface LeakListener {
    void onBatchComplete(boolean leakFound);

    void onHeapDumpResult(List<LeakInfo> leaks);

    void onLeaked(String name);

    void onReleased(String name);
}
