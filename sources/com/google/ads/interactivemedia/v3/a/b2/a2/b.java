package com.google.ads.interactivemedia.v3.a.b2.a2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.b reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class b implements x {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.ads.interactivemedia.v3.a.b2.c f31a;

    public b(com.google.ads.interactivemedia.v3.a.b2.c cVar) {
        this.f31a = cVar;
    }

    @Override // com.google.ads.interactivemedia.v3.a.x
    public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
        Type b = aVar.b();
        Class<? super T> a2 = aVar.a();
        if (!Collection.class.isAssignableFrom(a2)) {
            return null;
        }
        Type a3 = com.google.ads.interactivemedia.v3.a.b2.b.a(b, (Class<?>) a2);
        return new a(fVar, a3, fVar.a((com.google.ads.interactivemedia.v3.a.c2.a) com.google.ads.interactivemedia.v3.a.c2.a.a(a3)), this.f31a.a(aVar));
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    private static final class a<E> extends w<Collection<E>> {

        /* renamed from: a  reason: collision with root package name */
        private final w<E> f32a;
        private final com.google.ads.interactivemedia.v3.a.b2.h<? extends Collection<E>> b;

        public a(com.google.ads.interactivemedia.v3.a.f fVar, Type type, w<E> wVar, com.google.ads.interactivemedia.v3.a.b2.h<? extends Collection<E>> hVar) {
            this.f32a = new l(fVar, wVar, type);
            this.b = hVar;
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        /* renamed from: a */
        public Collection<E> read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
            if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                aVar.j();
                return null;
            }
            Collection<E> a2 = this.b.a();
            aVar.a();
            while (aVar.e()) {
                a2.add(this.f32a.read(aVar));
            }
            aVar.b();
            return a2;
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        /* renamed from: a */
        public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.f();
                return;
            }
            cVar.b();
            for (E e : collection) {
                this.f32a.write(cVar, e);
            }
            cVar.c();
        }
    }
}
