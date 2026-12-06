package com.google.c.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public final class ag<E> extends m<E> {

    /* renamed from: a  reason: collision with root package name */
    final transient E f224a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ag(E e) {
        this.f224a = (E) com.google.c.a.e.a(e);
    }

    @Override // java.util.List
    public E get(int i) {
        com.google.c.a.e.a(i, 1);
        return this.f224a;
    }

    @Override // com.google.c.b.m, com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: c */
    public aj<E> iterator() {
        return t.a(this.f224a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return 1;
    }

    @Override // com.google.c.b.m, java.util.List
    /* renamed from: a */
    public m<E> subList(int i, int i2) {
        com.google.c.a.e.a(i, i2, 1);
        return i == i2 ? m.f() : this;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String obj = this.f224a.toString();
        StringBuilder sb = new StringBuilder(obj.length() + 2);
        sb.append('[');
        sb.append(obj);
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.k
    public boolean b() {
        return false;
    }
}
