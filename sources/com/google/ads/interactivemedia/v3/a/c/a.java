package com.google.ads.interactivemedia.v3.a.c;

import com.google.ads.interactivemedia.v3.a.b.b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    final Class<? super T> f90a;
    final Type b;
    final int c;

    protected a() {
        Type a2 = a(getClass());
        this.b = a2;
        this.f90a = (Class<? super T>) com.google.ads.interactivemedia.v3.a.b.b.e(a2);
        this.c = this.b.hashCode();
    }

    a(Type type) {
        Type d = com.google.ads.interactivemedia.v3.a.b.b.d((Type) com.google.ads.interactivemedia.v3.a.b.a.a(type));
        this.b = d;
        this.f90a = (Class<? super T>) com.google.ads.interactivemedia.v3.a.b.b.e(d);
        this.c = this.b.hashCode();
    }

    static Type a(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        return com.google.ads.interactivemedia.v3.a.b.b.d(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
    }

    public final Class<? super T> a() {
        return this.f90a;
    }

    public final Type b() {
        return this.b;
    }

    public final int hashCode() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && com.google.ads.interactivemedia.v3.a.b.b.a(this.b, ((a) obj).b);
    }

    public final String toString() {
        return com.google.ads.interactivemedia.v3.a.b.b.f(this.b);
    }

    public static a<?> a(Type type) {
        return new a<>(type);
    }

    public static <T> a<T> b(Class<T> cls) {
        return new a<>(cls);
    }
}
