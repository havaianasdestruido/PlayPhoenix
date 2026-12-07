package com.google.ads.interactivemedia.v3.a.b2.a2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.h reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class h extends w<Object> {

    /* renamed from: a  reason: collision with root package name */
    public static final x f39a = new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.h.1
        @Override // com.google.ads.interactivemedia.v3.a.x
        public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
            if (aVar.a() == Object.class) {
                return new h(fVar);
            }
            return null;
        }
    };
    private final com.google.ads.interactivemedia.v3.a.f b;

    private h(com.google.ads.interactivemedia.v3.a.f fVar) {
        this.b = fVar;
    }

    /* compiled from: IMASDK */
    /* renamed from: com.google.ads.interactivemedia.v3.a.b.a.h$2  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40a;

        static {
            int[] iArr = new int[com.google.ads.interactivemedia.v3.a.d2.b.values().length];
            f40a = iArr;
            try {
                iArr[com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f40a[com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                f40a[com.google.ads.interactivemedia.v3.a.d2.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                f40a[com.google.ads.interactivemedia.v3.a.d2.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                f40a[com.google.ads.interactivemedia.v3.a.d2.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                f40a[com.google.ads.interactivemedia.v3.a.d2.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public Object read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
        switch (AnonymousClass2.f40a[aVar.f().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.e()) {
                    arrayList.add(read(aVar));
                }
                aVar.b();
                return arrayList;
            case 2:
                com.google.ads.interactivemedia.v3.a.b2.g gVar = new com.google.ads.interactivemedia.v3.a.b2.g();
                aVar.c();
                while (aVar.e()) {
                    gVar.put(aVar.g(), read(aVar));
                }
                aVar.d();
                return gVar;
            case 3:
                return aVar.h();
            case 4:
                return Double.valueOf(aVar.k());
            case 5:
                return Boolean.valueOf(aVar.i());
            case 6:
                aVar.j();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.f();
            return;
        }
        w a2 = this.b.a((Class) obj.getClass());
        if (a2 instanceof h) {
            cVar.d();
            cVar.e();
            return;
        }
        a2.write(cVar, obj);
    }
}
