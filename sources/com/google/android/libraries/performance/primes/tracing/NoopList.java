package com.google.android.libraries.performance.primes.tracing;

import java.util.AbstractList;

/* loaded from: classes.dex */
final class NoopList<E> extends AbstractList<E> {
    private static final NoopList NOOP_LIST = new NoopList();

    NoopList() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> NoopList<E> getInstance() {
        return NOOP_LIST;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        return null;
    }
}
