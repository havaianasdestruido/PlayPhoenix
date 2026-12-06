package com.google.android.libraries.storage.file.common;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
public final class LockScope {
    private final ConcurrentMap<String, Semaphore> lockMap;

    @Deprecated
    public LockScope() {
        this(new ConcurrentHashMap());
    }

    private LockScope(ConcurrentMap<String, Semaphore> concurrentMap) {
        this.lockMap = concurrentMap;
    }
}
