package com.google.ads.interactivemedia.v3.a;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    final j f95a;
    final r b;
    private final ThreadLocal<Map<com.google.ads.interactivemedia.v3.a.c2.a<?>, a<?>>> c;
    private final Map<com.google.ads.interactivemedia.v3.a.c2.a<?>, w<?>> d;
    private final List<x> e;
    private final com.google.ads.interactivemedia.v3.a.b2.c f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;

    public f() {
        this(com.google.ads.interactivemedia.v3.a.b2.d.f73a, d.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, u.DEFAULT, Collections.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(com.google.ads.interactivemedia.v3.a.b2.d dVar, e eVar, Map<Type, h<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, u uVar, List<x> list) {
        this.c = new ThreadLocal<>();
        this.d = Collections.synchronizedMap(new HashMap());
        this.f95a = new j() { // from class: com.google.ads.interactivemedia.v3.a.f.1
        };
        this.b = new r() { // from class: com.google.ads.interactivemedia.v3.a.f.2
        };
        this.f = new com.google.ads.interactivemedia.v3.a.b2.c(map);
        this.g = z;
        this.i = z3;
        this.h = z4;
        this.j = z5;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.Q);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.h.f39a);
        arrayList.add(dVar);
        arrayList.addAll(list);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.x);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.m);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.g);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.i);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.k);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.a(Long.TYPE, Long.class, a(uVar)));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.a(Double.TYPE, Double.class, a(z6)));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.a(Float.TYPE, Float.class, b(z6)));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.r);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.t);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.z);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.B);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.a(BigDecimal.class, com.google.ads.interactivemedia.v3.a.b2.a2.m.v));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.a(BigInteger.class, com.google.ads.interactivemedia.v3.a.b2.a2.m.w));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.D);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.F);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.J);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.O);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.H);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.d);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.c.f33a);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.M);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.k.f45a);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.j.f44a);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.K);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.a.f30a);
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.b);
        arrayList.add(new com.google.ads.interactivemedia.v3.a.b2.a2.b(this.f));
        arrayList.add(new com.google.ads.interactivemedia.v3.a.b2.a2.g(this.f, z2));
        arrayList.add(new com.google.ads.interactivemedia.v3.a.b2.a2.d(this.f));
        arrayList.add(com.google.ads.interactivemedia.v3.a.b2.a2.m.R);
        arrayList.add(new com.google.ads.interactivemedia.v3.a.b2.a2.i(this.f, eVar, dVar));
        this.e = Collections.unmodifiableList(arrayList);
    }

    private w<Number> a(boolean z) {
        if (z) {
            return com.google.ads.interactivemedia.v3.a.b2.a2.m.p;
        }
        return new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.f.3
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Double read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Double.valueOf(aVar.k());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.f();
                    return;
                }
                f.this.a(number.doubleValue());
                cVar.a(number);
            }
        };
    }

    private w<Number> b(boolean z) {
        if (z) {
            return com.google.ads.interactivemedia.v3.a.b2.a2.m.o;
        }
        return new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.f.4
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Float read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Float.valueOf((float) aVar.k());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.f();
                    return;
                }
                f.this.a(number.floatValue());
                cVar.a(number);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            StringBuilder sb = new StringBuilder(168);
            sb.append(d);
            sb.append(" is not a valid double value as per JSON specification. To override this");
            sb.append(" behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
            throw new IllegalArgumentException(sb.toString());
        }
    }

    private w<Number> a(u uVar) {
        if (uVar == u.DEFAULT) {
            return com.google.ads.interactivemedia.v3.a.b2.a2.m.n;
        }
        return new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.f.5
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Number read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Long.valueOf(aVar.l());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.f();
                } else {
                    cVar.b(number.toString());
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> w<T> a(com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
        w<T> wVar = (w<T>) this.d.get(aVar);
        if (wVar != null) {
            return wVar;
        }
        Map<com.google.ads.interactivemedia.v3.a.c2.a<?>, a<?>> map = this.c.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.c.set(map);
            z = true;
        }
        a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a<?> aVar3 = new a<>();
            map.put(aVar, aVar3);
            for (x xVar : this.e) {
                w wVar2 = (w<T>) xVar.a(this, aVar);
                if (wVar2 != null) {
                    aVar3.a(wVar2);
                    this.d.put(aVar, wVar2);
                    return wVar2;
                }
            }
            String valueOf = String.valueOf(aVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
            sb.append("GSON cannot handle ");
            sb.append(valueOf);
            throw new IllegalArgumentException(sb.toString());
        } finally {
            map.remove(aVar);
            if (z) {
                this.c.remove();
            }
        }
    }

    public <T> w<T> a(x xVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
        boolean z = !this.e.contains(xVar);
        for (x xVar2 : this.e) {
            if (!z) {
                if (xVar2 == xVar) {
                    z = true;
                }
            } else {
                w<T> a2 = xVar2.a(this, aVar);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        String valueOf = String.valueOf(aVar);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
        sb.append("GSON cannot serialize ");
        sb.append(valueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> w<T> a(Class<T> cls) {
        return a((com.google.ads.interactivemedia.v3.a.c2.a) com.google.ads.interactivemedia.v3.a.c2.a.b(cls));
    }

    public String a(Object obj) {
        if (obj == null) {
            return a((l) n.f104a);
        }
        return a(obj, obj.getClass());
    }

    public String a(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void a(Object obj, Type type, Appendable appendable) throws m {
        try {
            a(obj, type, a(com.google.ads.interactivemedia.v3.a.b2.j.a(appendable)));
        } catch (IOException e) {
            throw new m(e);
        }
    }

    public void a(Object obj, Type type, com.google.ads.interactivemedia.v3.a.d2.c cVar) throws m {
        w a2 = a((com.google.ads.interactivemedia.v3.a.c2.a) com.google.ads.interactivemedia.v3.a.c2.a.a(type));
        boolean g = cVar.g();
        cVar.b(true);
        boolean h = cVar.h();
        cVar.c(this.h);
        boolean i = cVar.i();
        cVar.d(this.g);
        try {
            try {
                a2.write(cVar, obj);
            } catch (IOException e) {
                throw new m(e);
            }
        } finally {
            cVar.b(g);
            cVar.c(h);
            cVar.d(i);
        }
    }

    public String a(l lVar) {
        StringWriter stringWriter = new StringWriter();
        a(lVar, stringWriter);
        return stringWriter.toString();
    }

    public void a(l lVar, Appendable appendable) throws m {
        try {
            a(lVar, a(com.google.ads.interactivemedia.v3.a.b2.j.a(appendable)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public com.google.ads.interactivemedia.v3.a.d2.c a(Writer writer) throws IOException {
        if (this.i) {
            writer.write(")]}'\n");
        }
        com.google.ads.interactivemedia.v3.a.d2.c cVar = new com.google.ads.interactivemedia.v3.a.d2.c(writer);
        if (this.j) {
            cVar.c("  ");
        }
        cVar.d(this.g);
        return cVar;
    }

    public void a(l lVar, com.google.ads.interactivemedia.v3.a.d2.c cVar) throws m {
        boolean g = cVar.g();
        cVar.b(true);
        boolean h = cVar.h();
        cVar.c(this.h);
        boolean i = cVar.i();
        cVar.d(this.g);
        try {
            try {
                com.google.ads.interactivemedia.v3.a.b2.j.a(lVar, cVar);
            } catch (IOException e) {
                throw new m(e);
            }
        } finally {
            cVar.b(g);
            cVar.c(h);
            cVar.d(i);
        }
    }

    public <T> T a(String str, Class<T> cls) throws t {
        return (T) com.google.ads.interactivemedia.v3.a.b2.i.a((Class) cls).cast(a(str, (Type) cls));
    }

    public <T> T a(String str, Type type) throws t {
        if (str == null) {
            return null;
        }
        return (T) a((Reader) new StringReader(str), type);
    }

    public <T> T a(Reader reader, Type type) throws m, t {
        com.google.ads.interactivemedia.v3.a.d2.a aVar = new com.google.ads.interactivemedia.v3.a.d2.a(reader);
        T t = (T) a(aVar, type);
        a(t, aVar);
        return t;
    }

    private static void a(Object obj, com.google.ads.interactivemedia.v3.a.d2.a aVar) {
        if (obj != null) {
            try {
                if (aVar.f() != com.google.ads.interactivemedia.v3.a.d2.b.END_DOCUMENT) {
                    throw new m("JSON document was not fully consumed.");
                }
            } catch (com.google.ads.interactivemedia.v3.a.d2.d e) {
                throw new t(e);
            } catch (IOException e2) {
                throw new m(e2);
            }
        }
    }

    public <T> T a(com.google.ads.interactivemedia.v3.a.d2.a aVar, Type type) throws m, t {
        T t;
        boolean p = aVar.p();
        boolean z = true;
        aVar.a(true);
        try {
            try {
                aVar.f();
                z = false;
                t = a((com.google.ads.interactivemedia.v3.a.c2.a) com.google.ads.interactivemedia.v3.a.c2.a.a(type)).read(aVar);
            } catch (EOFException e) {
                if (z) {
                    t = null;
                } else {
                    throw new t(e);
                }
            } catch (IOException e2) {
                throw new t(e2);
            } catch (IllegalStateException e3) {
                throw new t(e3);
            }
            return t;
        } finally {
            aVar.a(p);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public static class a<T> extends w<T> {

        /* renamed from: a  reason: collision with root package name */
        private w<T> f101a;

        a() {
        }

        public void a(w<T> wVar) {
            if (this.f101a != null) {
                throw new AssertionError();
            }
            this.f101a = wVar;
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        public T read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
            w<T> wVar = this.f101a;
            if (wVar == null) {
                throw new IllegalStateException();
            }
            return wVar.read(aVar);
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, T t) throws IOException {
            w<T> wVar = this.f101a;
            if (wVar == null) {
                throw new IllegalStateException();
            }
            wVar.write(cVar, t);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.g + "factories:" + this.e + ",instanceCreators:" + this.f + "}";
    }
}
