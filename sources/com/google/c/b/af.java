package com.google.c.b;

import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public final class af<K, V> extends j<K, V> {
    final transient K b;
    final transient V c;
    transient j<V, K> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public af(K k, V v) {
        e.a(k, v);
        this.b = k;
        this.c = v;
    }

    private af(K k, V v, j<V, K> jVar) {
        this.b = k;
        this.c = v;
        this.d = jVar;
    }

    @Override // com.google.c.b.n, java.util.Map
    public V get(Object obj) {
        if (this.b.equals(obj)) {
            return this.c;
        }
        return null;
    }

    @Override // java.util.Map
    public int size() {
        return 1;
    }

    @Override // com.google.c.b.n, java.util.Map
    public boolean containsKey(Object obj) {
        return this.b.equals(obj);
    }

    @Override // com.google.c.b.n, java.util.Map
    public boolean containsValue(Object obj) {
        return this.c.equals(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.n
    public boolean k() {
        return false;
    }

    @Override // com.google.c.b.n
    s<Map.Entry<K, V>> g() {
        return s.a(v.a(this.b, this.c));
    }

    @Override // com.google.c.b.n
    s<K> i() {
        return s.a(this.b);
    }

    @Override // com.google.c.b.j
    public j<V, K> b() {
        j<V, K> jVar = this.d;
        if (jVar == null) {
            af afVar = new af(this.c, this.b, this);
            this.d = afVar;
            return afVar;
        }
        return jVar;
    }
}
