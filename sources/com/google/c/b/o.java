package com.google.c.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public class o<K, V> extends l<K, V> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> o<K, V>[] a(int i) {
        return new o[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(K k, V v) {
        super(k, v);
        e.a(k, v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o<K, V> a() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o<K, V> b() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return true;
    }

    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    static class a<K, V> extends o<K, V> {
        private final transient o<K, V> c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(K k, V v, o<K, V> oVar) {
            super(k, v);
            this.c = oVar;
        }

        @Override // com.google.c.b.o
        public final o<K, V> a() {
            return this.c;
        }

        @Override // com.google.c.b.o
        public final boolean c() {
            return false;
        }
    }
}
