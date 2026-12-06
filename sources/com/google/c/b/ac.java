package com.google.c.b;

import com.google.c.b.o;
import com.google.c.b.p;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public final class ac<K, V> extends n<K, V> {
    private final transient Map.Entry<K, V>[] b;
    private final transient o<K, V>[] c;
    private final transient int d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> ac<K, V> a(int i, Map.Entry<K, V>[] entryArr) {
        Map.Entry<K, V>[] a2;
        o aVar;
        com.google.c.a.e.b(i, entryArr.length);
        if (i == entryArr.length) {
            a2 = entryArr;
        } else {
            a2 = o.a(i);
        }
        int a3 = h.a(i, 1.2d);
        o[] a4 = o.a(a3);
        int i2 = a3 - 1;
        for (int i3 = 0; i3 < i; i3++) {
            Map.Entry<K, V> entry = entryArr[i3];
            K key = entry.getKey();
            V value = entry.getValue();
            e.a(key, value);
            int a5 = h.a(key.hashCode()) & i2;
            o oVar = a4[a5];
            if (oVar == null) {
                aVar = (entry instanceof o) && ((o) entry).c() ? (o) entry : new o(key, value);
            } else {
                aVar = new o.a(key, value, oVar);
            }
            a4[a5] = aVar;
            a2[i3] = aVar;
            a(key, aVar, oVar);
        }
        return new ac<>(a2, a4, i2);
    }

    private ac(Map.Entry<K, V>[] entryArr, o<K, V>[] oVarArr, int i) {
        this.b = entryArr;
        this.c = oVarArr;
        this.d = i;
    }

    static void a(Object obj, Map.Entry<?, ?> entry, o<?, ?> oVar) {
        while (oVar != null) {
            a(!obj.equals(oVar.getKey()), "key", entry, oVar);
            oVar = oVar.a();
        }
    }

    @Override // com.google.c.b.n, java.util.Map
    public V get(Object obj) {
        return (V) a(obj, (o<?, Object>[]) this.c, this.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <V> V a(Object obj, o<?, V>[] oVarArr, int i) {
        if (obj == null) {
            return null;
        }
        for (o<?, V> oVar = oVarArr[i & h.a(obj.hashCode())]; oVar != null; oVar = oVar.a()) {
            if (obj.equals(oVar.getKey())) {
                return oVar.getValue();
            }
        }
        return null;
    }

    @Override // java.util.Map
    public int size() {
        return this.b.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.n
    public boolean k() {
        return false;
    }

    @Override // com.google.c.b.n
    s<Map.Entry<K, V>> g() {
        return new p.a(this, this.b);
    }
}
