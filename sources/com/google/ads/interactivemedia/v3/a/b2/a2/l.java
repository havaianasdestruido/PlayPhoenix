package com.google.ads.interactivemedia.v3.a.b2.a2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.l reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.b2.a2.i;
import com.google.ads.interactivemedia.v3.a.w;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class l<T> extends w<T> {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.ads.interactivemedia.v3.a.f f46a;
    private final w<T> b;
    private final Type c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(com.google.ads.interactivemedia.v3.a.f fVar, w<T> wVar, Type type) {
        this.f46a = fVar;
        this.b = wVar;
        this.c = type;
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public T read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
        return this.b.read(aVar);
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, T t) throws IOException {
        w<T> wVar = this.b;
        Type a2 = a(this.c, t);
        if (a2 != this.c) {
            wVar = this.f46a.a((com.google.ads.interactivemedia.v3.a.c2.a) com.google.ads.interactivemedia.v3.a.c2.a.a(a2));
            if (wVar instanceof i.a) {
                w<T> wVar2 = this.b;
                if (!(wVar2 instanceof i.a)) {
                    wVar = wVar2;
                }
            }
        }
        wVar.write(cVar, t);
    }

    private Type a(Type type, Object obj) {
        if (obj != null) {
            if (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) {
                return obj.getClass();
            }
            return type;
        }
        return type;
    }
}
