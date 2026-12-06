package com.google.c.b;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
final class ah<E> extends s<E> {

    /* renamed from: a  reason: collision with root package name */
    final transient E f225a;
    private transient int b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ah(E e) {
        this.f225a = (E) com.google.c.a.e.a(e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f225a.equals(obj);
    }

    @Override // com.google.c.b.s, com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: c */
    public aj<E> iterator() {
        return t.a(this.f225a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.k
    public boolean b() {
        return false;
    }

    @Override // com.google.c.b.k
    int a(Object[] objArr, int i) {
        objArr[i] = this.f225a;
        return i + 1;
    }

    @Override // com.google.c.b.s, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int hashCode = this.f225a.hashCode();
            this.b = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.google.c.b.s
    boolean f() {
        return this.b != 0;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String obj = this.f225a.toString();
        StringBuilder sb = new StringBuilder(obj.length() + 2);
        sb.append('[');
        sb.append(obj);
        sb.append(']');
        return sb.toString();
    }
}
