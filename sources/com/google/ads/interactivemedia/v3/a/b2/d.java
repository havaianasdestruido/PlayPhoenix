package com.google.ads.interactivemedia.v3.a.b2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.d reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class d implements x, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public static final d f73a = new d();
    private boolean e;
    private double b = -1.0d;
    private int c = 136;
    private boolean d = true;
    private List<com.google.ads.interactivemedia.v3.a.b> f = Collections.emptyList();
    private List<com.google.ads.interactivemedia.v3.a.b> g = Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    public d a(com.google.ads.interactivemedia.v3.a.b bVar, boolean z, boolean z2) {
        d clone = clone();
        if (z) {
            ArrayList arrayList = new ArrayList(this.f);
            clone.f = arrayList;
            arrayList.add(bVar);
        }
        if (z2) {
            ArrayList arrayList2 = new ArrayList(this.g);
            clone.g = arrayList2;
            arrayList2.add(bVar);
        }
        return clone;
    }

    @Override // com.google.ads.interactivemedia.v3.a.x
    public <T> w<T> a(final com.google.ads.interactivemedia.v3.a.f fVar, final com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
        Class<? super T> a2 = aVar.a();
        final boolean a3 = a((Class<?>) a2, true);
        final boolean a4 = a((Class<?>) a2, false);
        if (!a3 && !a4) {
            return null;
        }
        return new w<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.d.1
            private w<T> f;

            @Override // com.google.ads.interactivemedia.v3.a.w
            public T read(com.google.ads.interactivemedia.v3.a.d2.a aVar2) throws IOException {
                if (a4) {
                    aVar2.n();
                    return null;
                }
                return a().read(aVar2);
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, T t) throws IOException {
                if (a3) {
                    cVar.f();
                } else {
                    a().write(cVar, t);
                }
            }

            private w<T> a() {
                w<T> wVar = this.f;
                if (wVar != null) {
                    return wVar;
                }
                w<T> a5 = fVar.a(d.this, aVar);
                this.f = a5;
                return a5;
            }
        };
    }

    public boolean a(Field field, boolean z) {
        com.google.ads.interactivemedia.v3.a.a2.a aVar;
        if ((this.c & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.b == -1.0d || a((com.google.ads.interactivemedia.v3.a.a2.d) field.getAnnotation(com.google.ads.interactivemedia.v3.a.a2.d.class), (com.google.ads.interactivemedia.v3.a.a2.e) field.getAnnotation(com.google.ads.interactivemedia.v3.a.a2.e.class))) && !field.isSynthetic()) {
            if (!this.e || ((aVar = (com.google.ads.interactivemedia.v3.a.a2.a) field.getAnnotation(com.google.ads.interactivemedia.v3.a.a2.a.class)) != null && (!z ? !aVar.b() : !aVar.a()))) {
                if ((this.d || !b(field.getType())) && !a(field.getType())) {
                    List<com.google.ads.interactivemedia.v3.a.b> list = z ? this.f : this.g;
                    if (!list.isEmpty()) {
                        com.google.ads.interactivemedia.v3.a.c cVar = new com.google.ads.interactivemedia.v3.a.c(field);
                        for (com.google.ads.interactivemedia.v3.a.b bVar : list) {
                            if (bVar.a(cVar)) {
                                return true;
                            }
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public boolean a(Class<?> cls, boolean z) {
        if (this.b == -1.0d || a((com.google.ads.interactivemedia.v3.a.a2.d) cls.getAnnotation(com.google.ads.interactivemedia.v3.a.a2.d.class), (com.google.ads.interactivemedia.v3.a.a2.e) cls.getAnnotation(com.google.ads.interactivemedia.v3.a.a2.e.class))) {
            if ((this.d || !b(cls)) && !a(cls)) {
                for (com.google.ads.interactivemedia.v3.a.b bVar : z ? this.f : this.g) {
                    if (bVar.a(cls)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        return true;
    }

    private boolean a(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    private boolean b(Class<?> cls) {
        return cls.isMemberClass() && !c(cls);
    }

    private boolean c(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean a(com.google.ads.interactivemedia.v3.a.a2.d dVar, com.google.ads.interactivemedia.v3.a.a2.e eVar) {
        return a(dVar) && a(eVar);
    }

    private boolean a(com.google.ads.interactivemedia.v3.a.a2.d dVar) {
        if (dVar != null && dVar.a() > this.b) {
            return false;
        }
        return true;
    }

    private boolean a(com.google.ads.interactivemedia.v3.a.a2.e eVar) {
        if (eVar != null && eVar.a() <= this.b) {
            return false;
        }
        return true;
    }
}
