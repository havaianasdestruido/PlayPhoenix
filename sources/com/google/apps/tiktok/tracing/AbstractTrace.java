package com.google.apps.tiktok.tracing;

import com.google.apps.tiktok.tracing.Trace;
import java.util.UUID;

/* loaded from: classes2.dex */
abstract class AbstractTrace<T extends Trace> implements Trace {
    private final String name;
    private final T parent = null;
    private final UUID uuid;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractTrace(String name, UUID uuid) {
        this.name = name;
        this.uuid = uuid;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Tracer.endSpan(this);
    }

    @Override // com.google.apps.tiktok.tracing.Trace
    public final T getParent() {
        return this.parent;
    }

    @Override // com.google.apps.tiktok.tracing.Trace
    public final String getName() {
        return this.name;
    }

    public final String toString() {
        return Tracer.traceName(this);
    }
}
