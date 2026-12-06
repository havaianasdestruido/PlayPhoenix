package com.google.android.music;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class LazyWeakReferenceProvider<T> implements Provider<T> {
    private WeakReference<T> mWeakReference;

    protected abstract T create();

    @Override // com.google.android.music.Provider
    public synchronized T get() {
        T t;
        t = null;
        if (this.mWeakReference != null) {
            t = this.mWeakReference.get();
        }
        if (t == null) {
            t = create();
            this.mWeakReference = new WeakReference<>(t);
        }
        return t;
    }
}
