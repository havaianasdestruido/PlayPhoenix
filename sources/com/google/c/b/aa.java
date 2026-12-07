package com.google.c.b;

import com.google.c.b.p;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public class aa<K, V> extends j<K, V> {
    static final aa<Object, Object> b = new aa<Object, Object>(null, null, (Map.Entry<Object, Object>[]) n.f234a, 0, 0);
    private final transient o<K, V>[] c;
    private final transient o<K, V>[] d;
    private final transient Map.Entry<K, V>[] e;
    private final transient int f;
    private final transient int g;
    private transient j<V, K> h;

    private aa(o<K, V>[] oVarArr, o<K, V>[] oVarArr2, Map.Entry<K, V>[] entryArr, int i, int i2) {
        this.c = oVarArr;
        this.d = oVarArr2;
        this.e = entryArr;
        this.f = i;
        this.g = i2;
    }

    @Override // com.google.c.b.n, java.util.Map
    public V get(Object obj) {
        o<K, V>[] oVarArr = this.c;
        if (oVarArr == null) {
            return null;
        }
        return (V) ac.a(obj, (o<?, Object>[]) oVarArr, this.f);
    }

    @Override // com.google.c.b.n
    s<Map.Entry<K, V>> g() {
        if (isEmpty()) {
            return s.g();
        }
        return new p.a(this, this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.n
    public boolean l() {
        return true;
    }

    @Override // com.google.c.b.n, java.util.Map
    public int hashCode() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.n
    public boolean k() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.e.length;
    }

    @Override // com.google.c.b.j
    public j<V, K> b() {
        if (isEmpty()) {
            return j.a();
        }
        j<V, K> jVar = this.h;
        if (jVar == null) {
            a aVar = new a();
            this.h = aVar;
            return aVar;
        }
        return jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public final class a extends j<V, K> {
        private a() {
        }

        @Override // java.util.Map
        public int size() {
            return b().size();
        }

        @Override // com.google.c.b.j
        public j<K, V> b() {
            return aa.this;
        }

        @Override // com.google.c.b.n, java.util.Map
        public K get(Object obj) {
            if (obj != null && aa.this.d != null) {
                for (o oVar = aa.this.d[com.google.c.b.h.a(obj.hashCode()) & aa.this.f]; oVar != null; oVar = oVar.b()) {
                    if (obj.equals(oVar.getValue())) {
                        return (K) oVar.getKey();
                    }
                }
                return null;
            }
            return null;
        }

        @Override // com.google.c.b.n
        s<Map.Entry<V, K>> g() {
            return new C0197a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: IMASDK */
        /* renamed from: com.google.c.b.aa$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0197a extends p<V, K> {
            C0197a() {
            }

            @Override // com.google.c.b.p
            n<V, K> a() {
                return aa.a.this;
            }

            @Override // com.google.c.b.p, com.google.c.b.s
            boolean f() {
                return true;
            }

            @Override // com.google.c.b.p, com.google.c.b.s, java.util.Collection, java.util.Set
            public int hashCode() {
                return aa.this.g;
            }

            @Override // com.google.c.b.s, com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* renamed from: c */
            public aj<Map.Entry<V, K>> iterator() {
                return (aj<Map.Entry<V, K>>) (Object) d().iterator();
            }

            @Override // com.google.c.b.k
            m<Map.Entry<V, K>> e() {
                return new i<Map.Entry<V, K>>() { // from class: com.google.c.b.aa.a.a.1
                    @Override // java.util.List
                    /* renamed from: b */
                    public Map.Entry<V, K> get(int i) {
                        Map.Entry entry = aa.this.e[i];
                        return v.a((V) entry.getValue(), (K) entry.getKey());
                    }

                    @Override // com.google.c.b.i
                    k<Map.Entry<V, K>> a() {
                        return C0197a.this;
                    }
                };
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.c.b.n
        public boolean k() {
            return false;
        }
    }
}
