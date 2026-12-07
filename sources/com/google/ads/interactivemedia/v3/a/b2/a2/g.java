package com.google.ads.interactivemedia.v3.a.b2.a2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.g reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.q;
import com.google.ads.interactivemedia.v3.a.t;
import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class g implements x {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.ads.interactivemedia.v3.a.b2.c f37a;
    private final boolean b;

    public g(com.google.ads.interactivemedia.v3.a.b2.c cVar, boolean z) {
        this.f37a = cVar;
        this.b = z;
    }

    @Override // com.google.ads.interactivemedia.v3.a.x
    public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
        Type b = aVar.b();
        if (!Map.class.isAssignableFrom(aVar.a())) {
            return null;
        }
        Type[] b2 = com.google.ads.interactivemedia.v3.a.b2.b.b(b, com.google.ads.interactivemedia.v3.a.b2.b.e(b));
        return new a(fVar, b2[0], a(fVar, b2[0]), b2[1], fVar.a((com.google.ads.interactivemedia.v3.a.c2.a) com.google.ads.interactivemedia.v3.a.c2.a.a(b2[1])), this.f37a.a(aVar));
    }

    private w<?> a(com.google.ads.interactivemedia.v3.a.f fVar, Type type) {
        if (type == Boolean.TYPE || type == Boolean.class) {
            return m.f;
        }
        return fVar.a((com.google.ads.interactivemedia.v3.a.c2.a) com.google.ads.interactivemedia.v3.a.c2.a.a(type));
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    private final class a<K, V> extends w<Map<K, V>> {
        private final w<K> b;
        private final w<V> c;
        private final com.google.ads.interactivemedia.v3.a.b2.h<? extends Map<K, V>> d;

        public a(com.google.ads.interactivemedia.v3.a.f fVar, Type type, w<K> wVar, Type type2, w<V> wVar2, com.google.ads.interactivemedia.v3.a.b2.h<? extends Map<K, V>> hVar) {
            this.b = new l(fVar, wVar, type);
            this.c = new l(fVar, wVar2, type2);
            this.d = hVar;
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        /* renamed from: a */
        public Map<K, V> read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
            com.google.ads.interactivemedia.v3.a.d2.b f = aVar.f();
            if (f == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                aVar.j();
                return null;
            }
            Map<K, V> a2 = this.d.a();
            if (f == com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.e()) {
                    aVar.a();
                    K read = this.b.read(aVar);
                    if (a2.put(read, this.c.read(aVar)) != null) {
                        String valueOf = String.valueOf(read);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
                        sb.append("duplicate key: ");
                        sb.append(valueOf);
                        throw new t(sb.toString());
                    }
                    aVar.b();
                }
                aVar.b();
            } else {
                aVar.c();
                while (aVar.e()) {
                    com.google.ads.interactivemedia.v3.a.b2.e.f75a.a(aVar);
                    K read2 = this.b.read(aVar);
                    if (a2.put(read2, this.c.read(aVar)) != null) {
                        String valueOf2 = String.valueOf(read2);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 15);
                        sb2.append("duplicate key: ");
                        sb2.append(valueOf2);
                        throw new t(sb2.toString());
                    }
                }
                aVar.d();
            }
            return a2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.ads.interactivemedia.v3.a.w
        /* renamed from: a */
        public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Map<K, V> map) throws IOException {
            if (map != null) {
                if (!g.this.b) {
                    cVar.d();
                    for (Map.Entry<K, V> entry : map.entrySet()) {
                        cVar.a(String.valueOf(entry.getKey()));
                        this.c.write(cVar, entry.getValue());
                    }
                    cVar.e();
                    return;
                }
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    com.google.ads.interactivemedia.v3.a.l jsonTree = this.b.toJsonTree(entry2.getKey());
                    arrayList.add(jsonTree);
                    arrayList2.add(entry2.getValue());
                    z |= jsonTree.g() || jsonTree.h();
                }
                if (z) {
                    cVar.b();
                    while (i < arrayList.size()) {
                        cVar.b();
                        com.google.ads.interactivemedia.v3.a.b2.j.a((com.google.ads.interactivemedia.v3.a.l) arrayList.get(i), cVar);
                        this.c.write(cVar, arrayList2.get(i));
                        cVar.c();
                        i++;
                    }
                    cVar.c();
                    return;
                }
                cVar.d();
                while (i < arrayList.size()) {
                    cVar.a(a((com.google.ads.interactivemedia.v3.a.l) arrayList.get(i)));
                    this.c.write(cVar, arrayList2.get(i));
                    i++;
                }
                cVar.e();
                return;
            }
            cVar.f();
        }

        private String a(com.google.ads.interactivemedia.v3.a.l lVar) {
            if (lVar.i()) {
                q m = lVar.m();
                if (m.p()) {
                    return String.valueOf(m.a());
                }
                if (m.o()) {
                    return Boolean.toString(m.f());
                }
                if (m.q()) {
                    return m.b();
                }
                throw new AssertionError();
            } else if (lVar.j()) {
                return "null";
            } else {
                throw new AssertionError();
            }
        }
    }
}
