package com.google.c.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public final class ad<E> extends s<E> {

    /* renamed from: a  reason: collision with root package name */
    static final ad<Object> f223a = new ad<>(w.f249a, 0, null, 0);
    final transient Object[] b;
    private final transient Object[] c;
    private final transient int d;
    private final transient int e;

    ad(Object[] objArr, int i, Object[] objArr2, int i2) {
        this.c = objArr;
        this.b = objArr2;
        this.d = i2;
        this.e = i;
    }

    @Override // com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.b;
        if (obj == null || objArr == null) {
            return false;
        }
        int a2 = h.a(obj);
        while (true) {
            int i = a2 & this.d;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (!obj2.equals(obj)) {
                a2 = i + 1;
            } else {
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.c.length;
    }

    @Override // com.google.c.b.s, com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: c */
    public aj<E> iterator() {
        return (aj<E>) (Object) t.a(this.c);
    }

    @Override // com.google.c.b.k
    int a(Object[] objArr, int i) {
        Object[] objArr2 = this.c;
        System.arraycopy(objArr2, 0, objArr, i, objArr2.length);
        return i + this.c.length;
    }

    @Override // com.google.c.b.k
    m<E> e() {
        return this.b == null ? m.f() : new z(this, this.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.k
    public boolean b() {
        return false;
    }

    @Override // com.google.c.b.s, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.e;
    }

    @Override // com.google.c.b.s
    boolean f() {
        return true;
    }
}
