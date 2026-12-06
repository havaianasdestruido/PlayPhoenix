package com.google.c.b;

import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public abstract class p<K, V> extends s<Map.Entry<K, V>> {
    abstract n<K, V> a();

    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    static final class a<K, V> extends p<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private final transient n<K, V> f237a;
        private final transient Map.Entry<K, V>[] b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(n<K, V> nVar, Map.Entry<K, V>[] entryArr) {
            this.f237a = nVar;
            this.b = entryArr;
        }

        @Override // com.google.c.b.p
        n<K, V> a() {
            return this.f237a;
        }

        @Override // com.google.c.b.s, com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: c */
        public aj<Map.Entry<K, V>> iterator() {
            return d().iterator();
        }

        @Override // com.google.c.b.k
        m<Map.Entry<K, V>> e() {
            return new z(this, this.b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return a().size();
    }

    @Override // com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            V v = a().get(entry.getKey());
            return v != null && v.equals(entry.getValue());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.k
    public boolean b() {
        return a().k();
    }

    @Override // com.google.c.b.s
    boolean f() {
        return a().l();
    }

    @Override // com.google.c.b.s, java.util.Collection, java.util.Set
    public int hashCode() {
        return a().hashCode();
    }
}
