package com.google.c.b;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public abstract class j<K, V> extends n<K, V> implements c<K, V> {
    public abstract j<V, K> b();

    public static <K, V> j<K, V> a() {
        return (j<K, V>) (Object) aa.b;
    }

    public static <K, V> j<K, V> a(K k, V v) {
        return new af(k, v);
    }

    @Override // com.google.c.b.n, java.util.Map
    /* renamed from: c */
    public s<V> values() {
        return b().keySet();
    }
}
