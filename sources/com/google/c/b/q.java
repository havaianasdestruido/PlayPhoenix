package com.google.c.b;

import com.google.c.b.s;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public final class q<K, V> extends s.a<K> {

    /* renamed from: a  reason: collision with root package name */
    private final n<K, V> f238a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(n<K, V> nVar) {
        this.f238a = nVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f238a.size();
    }

    @Override // com.google.c.b.s.a, com.google.c.b.s, com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: c */
    public aj<K> iterator() {
        return this.f238a.j();
    }

    @Override // com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f238a.containsKey(obj);
    }

    @Override // com.google.c.b.s.a
    K a(int i) {
        return this.f238a.entrySet().d().get(i).getKey();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.k
    public boolean b() {
        return true;
    }
}
