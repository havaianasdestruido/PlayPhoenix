package com.google.c.b;

import java.util.Iterator;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
abstract class ai<F, T> implements Iterator<T> {
    Iterator<? extends F> b = null;

    abstract T b(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return b(this.b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.b.remove();
    }
}
