package com.google.c.b;

import java.util.Comparator;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public abstract class x<T> implements Comparator<T> {
    @Override // java.util.Comparator
    public abstract int compare(T t, T t2);

    public static <T> x<T> a(Comparator<T> comparator) {
        if (comparator instanceof x) {
            return (x) comparator;
        }
        return new g(comparator);
    }

    public <F> x<F> a(com.google.c.a.b<F, ? extends T> bVar) {
        return new d(bVar, this);
    }
}
