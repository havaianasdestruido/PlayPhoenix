package com.google.ads.interactivemedia.v3.a.b2.a2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.a reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class a<E> extends w<Object> {

    /* renamed from: a  reason: collision with root package name */
    public static final x f30a = new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.a.1
        @Override // com.google.ads.interactivemedia.v3.a.x
        public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
            Type b = aVar.b();
            if (!(b instanceof GenericArrayType) && (!(b instanceof Class) || !((Class) b).isArray())) {
                return null;
            }
            Type g = com.google.ads.interactivemedia.v3.a.b2.b.g(b);
            return new a(fVar, fVar.a((com.google.ads.interactivemedia.v3.a.c2.a) com.google.ads.interactivemedia.v3.a.c2.a.a(g)), com.google.ads.interactivemedia.v3.a.b2.b.e(g));
        }
    };
    private final Class<E> b;
    private final w<E> c;

    public a(com.google.ads.interactivemedia.v3.a.f fVar, w<E> wVar, Class<E> cls) {
        this.c = new l(fVar, wVar, cls);
        this.b = cls;
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public Object read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
        if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
            aVar.j();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.e()) {
            arrayList.add(this.c.read(aVar));
        }
        aVar.b();
        Object newInstance = Array.newInstance((Class<?>) this.b, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.ads.interactivemedia.v3.a.w
    public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.f();
            return;
        }
        cVar.b();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.c.write(cVar, Array.get(obj, i));
        }
        cVar.c();
    }
}
