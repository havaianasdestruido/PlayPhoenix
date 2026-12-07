package com.google.ads.interactivemedia.v3.a;

import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class v<T> extends w<T> {

    /* renamed from: a  reason: collision with root package name */
    private final s<T> f108a;
    private final k<T> b;
    private final f c;
    private final com.google.ads.interactivemedia.v3.a.c2.a<T> d;
    private final x e;
    private w<T> f;

    private v(s<T> sVar, k<T> kVar, f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar, x xVar) {
        this.f108a = sVar;
        this.b = kVar;
        this.c = fVar;
        this.d = aVar;
        this.e = xVar;
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public T read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
        if (this.b == null) {
            return a().read(aVar);
        }
        l a2 = com.google.ads.interactivemedia.v3.a.b2.j.a(aVar);
        if (a2.j()) {
            return null;
        }
        try {
            return this.b.b(a2, this.d.b(), this.c.f95a);
        } catch (p e) {
            throw e;
        } catch (Exception e2) {
            throw new p(e2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, T t) throws IOException {
        s<T> sVar = this.f108a;
        if (sVar == null) {
            a().write(cVar, t);
        } else if (t == null) {
            cVar.f();
        } else {
            com.google.ads.interactivemedia.v3.a.b2.j.a(sVar.a(t, this.d.b(), this.c.b), cVar);
        }
    }

    private w<T> a() {
        w<T> wVar = this.f;
        if (wVar != null) {
            return wVar;
        }
        w<T> a2 = this.c.a(this.e, this.d);
        this.f = a2;
        return a2;
    }

    public static x a(com.google.ads.interactivemedia.v3.a.c2.a<?> aVar, Object obj) {
        return new a(obj, aVar, false, null);
    }

    public static x b(com.google.ads.interactivemedia.v3.a.c2.a<?> aVar, Object obj) {
        return new a(obj, aVar, aVar.b() == aVar.a(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public static class a implements x {

        /* renamed from: a  reason: collision with root package name */
        private final com.google.ads.interactivemedia.v3.a.c2.a<?> f109a;
        private final boolean b;
        private final Class<?> c;
        private final s<?> d;
        private final k<?> e;

        private a(Object obj, com.google.ads.interactivemedia.v3.a.c2.a<?> aVar, boolean z, Class<?> cls) {
            this.d = obj instanceof s ? (s) obj : null;
            k<?> kVar = obj instanceof k ? (k) obj : null;
            this.e = kVar;
            com.google.ads.interactivemedia.v3.a.b2.a.a((this.d == null && kVar == null) ? false : true);
            this.f109a = aVar;
            this.b = z;
            this.c = cls;
        }

        @Override // com.google.ads.interactivemedia.v3.a.x
        public <T> w<T> a(f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
            boolean isAssignableFrom;
            com.google.ads.interactivemedia.v3.a.c2.a<?> aVar2 = this.f109a;
            if (aVar2 != null) {
                isAssignableFrom = aVar2.equals(aVar) || (this.b && this.f109a.b() == aVar.a());
            } else {
                isAssignableFrom = this.c.isAssignableFrom(aVar.a());
            }
            if (isAssignableFrom) {
                return new v(this.d, this.e, fVar, aVar, this);
            }
            return null;
        }
    }
}
