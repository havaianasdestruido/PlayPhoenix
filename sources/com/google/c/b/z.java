package com.google.c.b;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
class z<E> extends i<E> {

    /* renamed from: a  reason: collision with root package name */
    private final k<E> f250a;
    private final m<? extends E> b;

    z(k<E> kVar, m<? extends E> mVar) {
        this.f250a = kVar;
        this.b = mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(k<E> kVar, Object[] objArr) {
        this(kVar, m.a(objArr));
    }

    @Override // com.google.c.b.i
    k<E> a() {
        return this.f250a;
    }

    @Override // com.google.c.b.m, java.util.List
    /* renamed from: a */
    public ak<E> listIterator(int i) {
        return (ak<? extends E>) this.b.listIterator(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.m, com.google.c.b.k
    public int a(Object[] objArr, int i) {
        return this.b.a(objArr, i);
    }

    @Override // java.util.List
    public E get(int i) {
        return this.b.get(i);
    }
}
