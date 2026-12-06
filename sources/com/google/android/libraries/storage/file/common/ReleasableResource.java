package com.google.android.libraries.storage.file.common;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class ReleasableResource<T extends Closeable> implements Closeable {
    private T resource;

    private ReleasableResource(T t) {
        this.resource = t;
    }

    public static <T extends Closeable> ReleasableResource<T> create(T t) {
        return new ReleasableResource<>(t);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        T t = this.resource;
        if (t != null) {
            t.close();
        }
    }

    public T get() {
        return this.resource;
    }

    public T release() {
        T t = this.resource;
        this.resource = null;
        return t;
    }
}
