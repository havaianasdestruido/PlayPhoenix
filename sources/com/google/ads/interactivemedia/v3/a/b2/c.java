package com.google.ads.interactivemedia.v3.a.b2;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.c reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.m;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Type, com.google.ads.interactivemedia.v3.a.h<?>> f60a;

    public c(Map<Type, com.google.ads.interactivemedia.v3.a.h<?>> map) {
        this.f60a = map;
    }

    public <T> h<T> a(com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
        final Type b = aVar.b();
        Class<? super T> a2 = aVar.a();
        final com.google.ads.interactivemedia.v3.a.h<?> hVar = this.f60a.get(b);
        if (hVar != null) {
            return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.1
                @Override // com.google.ads.interactivemedia.v3.a.b2.h
                public T a() {
                    return (T) hVar.a(b);
                }
            };
        }
        final com.google.ads.interactivemedia.v3.a.h<?> hVar2 = this.f60a.get(a2);
        if (hVar2 != null) {
            return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.5
                @Override // com.google.ads.interactivemedia.v3.a.b2.h
                public T a() {
                    return (T) hVar2.a(b);
                }
            };
        }
        h<T> a3 = a(a2);
        if (a3 != null) {
            return a3;
        }
        h<T> a4 = a(b, a2);
        if (a4 != null) {
            return a4;
        }
        return b(b, a2);
    }

    private <T> h<T> a(Class<? super T> cls) {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.6
                @Override // com.google.ads.interactivemedia.v3.a.b2.h
                public T a() {
                    try {
                        return (T) declaredConstructor.newInstance(null);
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    } catch (InstantiationException e2) {
                        String valueOf = String.valueOf(declaredConstructor);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                        sb.append("Failed to invoke ");
                        sb.append(valueOf);
                        sb.append(" with no args");
                        throw new RuntimeException(sb.toString(), e2);
                    } catch (InvocationTargetException e3) {
                        String valueOf2 = String.valueOf(declaredConstructor);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 30);
                        sb2.append("Failed to invoke ");
                        sb2.append(valueOf2);
                        sb2.append(" with no args");
                        throw new RuntimeException(sb2.toString(), e3.getTargetException());
                    }
                }
            };
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    private <T> h<T> a(final Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.7
                    @Override // com.google.ads.interactivemedia.v3.a.b2.h
                    public T a() {
                        return (T) new TreeSet();
                    }
                };
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.8
                    @Override // com.google.ads.interactivemedia.v3.a.b2.h
                    public T a() {
                        Type type2 = type;
                        if (type2 instanceof ParameterizedType) {
                            Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type3 instanceof Class) {
                                return (T) EnumSet.noneOf((Class) type3);
                            }
                            String valueOf = String.valueOf(type.toString());
                            throw new m(valueOf.length() != 0 ? "Invalid EnumSet type: ".concat(valueOf) : new String("Invalid EnumSet type: "));
                        }
                        String valueOf2 = String.valueOf(type.toString());
                        throw new m(valueOf2.length() != 0 ? "Invalid EnumSet type: ".concat(valueOf2) : new String("Invalid EnumSet type: "));
                    }
                };
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.9
                    @Override // com.google.ads.interactivemedia.v3.a.b2.h
                    public T a() {
                        return (T) new LinkedHashSet();
                    }
                };
            }
            if (Queue.class.isAssignableFrom(cls)) {
                return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.10
                    @Override // com.google.ads.interactivemedia.v3.a.b2.h
                    public T a() {
                        return (T) new LinkedList();
                    }
                };
            }
            return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.11
                @Override // com.google.ads.interactivemedia.v3.a.b2.h
                public T a() {
                    return (T) new ArrayList();
                }
            };
        } else if (Map.class.isAssignableFrom(cls)) {
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.12
                    @Override // com.google.ads.interactivemedia.v3.a.b2.h
                    public T a() {
                        return (T) new TreeMap();
                    }
                };
            }
            if ((type instanceof ParameterizedType) && !String.class.isAssignableFrom(com.google.ads.interactivemedia.v3.a.c2.a.a(((ParameterizedType) type).getActualTypeArguments()[0]).a())) {
                return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.2
                    @Override // com.google.ads.interactivemedia.v3.a.b2.h
                    public T a() {
                        return (T) new LinkedHashMap();
                    }
                };
            }
            return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.3
                @Override // com.google.ads.interactivemedia.v3.a.b2.h
                public T a() {
                    return (T) new g();
                }
            };
        } else {
            return null;
        }
    }

    private <T> h<T> b(final Type type, final Class<? super T> cls) {
        return new h<T>() { // from class: com.google.ads.interactivemedia.v3.a.b2.c.4
            private final k d = k.a();

            @Override // com.google.ads.interactivemedia.v3.a.b2.h
            public T a() {
                try {
                    return (T) this.d.a(cls);
                } catch (Exception e) {
                    String valueOf = String.valueOf(type);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 116);
                    sb.append("Unable to invoke no-args constructor for ");
                    sb.append(valueOf);
                    sb.append(". ");
                    sb.append("Register an InstanceCreator with Gson for this type may fix this problem.");
                    throw new RuntimeException(sb.toString(), e);
                }
            }
        };
    }

    public String toString() {
        return this.f60a.toString();
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class a extends ExtendableMessageNano<a> {
        public a clear() {
            return this;
        }

        @Override
        public a mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
