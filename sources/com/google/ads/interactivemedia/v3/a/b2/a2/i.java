package com.google.ads.interactivemedia.v3.a.b2.a2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.i reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.t;
import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class i implements x {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.ads.interactivemedia.v3.a.b2.c f41a;
    private final com.google.ads.interactivemedia.v3.a.e b;
    private final com.google.ads.interactivemedia.v3.a.b2.d c;

    public i(com.google.ads.interactivemedia.v3.a.b2.c cVar, com.google.ads.interactivemedia.v3.a.e eVar, com.google.ads.interactivemedia.v3.a.b2.d dVar) {
        this.f41a = cVar;
        this.b = eVar;
        this.c = dVar;
    }

    public boolean a(Field field, boolean z) {
        return a(field, z, this.c);
    }

    static boolean a(Field field, boolean z, com.google.ads.interactivemedia.v3.a.b2.d dVar) {
        return (dVar.a(field.getType(), z) || dVar.a(field, z)) ? false : true;
    }

    private List<String> a(Field field) {
        return a(this.b, field);
    }

    static List<String> a(com.google.ads.interactivemedia.v3.a.e eVar, Field field) {
        com.google.ads.interactivemedia.v3.a.a2.c cVar = (com.google.ads.interactivemedia.v3.a.a2.c) field.getAnnotation(com.google.ads.interactivemedia.v3.a.a2.c.class);
        LinkedList linkedList = new LinkedList();
        if (cVar == null) {
            linkedList.add(eVar.a(field));
        } else {
            linkedList.add(cVar.a());
            String[] b2 = cVar.b();
            for (String str : b2) {
                linkedList.add(str);
            }
        }
        return linkedList;
    }

    @Override // com.google.ads.interactivemedia.v3.a.x
    public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
        Class<? super T> a2 = aVar.a();
        if (Object.class.isAssignableFrom(a2)) {
            return new a(this.f41a.a(aVar), a(fVar, (com.google.ads.interactivemedia.v3.a.c2.a<?>) aVar, (Class<?>) a2));
        }
        return null;
    }

    private b a(final com.google.ads.interactivemedia.v3.a.f fVar, final Field field, String str, final com.google.ads.interactivemedia.v3.a.c2.a<?> aVar, boolean z, boolean z2) {
        final boolean a2 = com.google.ads.interactivemedia.v3.a.b2.i.a((Type) aVar.a());
        return new b(str, z, z2) { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.i.1

            /* renamed from: a  reason: collision with root package name */
            final w<?> f42a;

            {
                this.f42a = i.this.a(fVar, field, aVar);
            }

            @Override // com.google.ads.interactivemedia.v3.a.b2.a2.i.b
            void a(com.google.ads.interactivemedia.v3.a.d2.c cVar, Object obj) throws IOException, IllegalAccessException {
                new l(fVar, this.f42a, aVar.b()).write(cVar, field.get(obj));
            }

            @Override // com.google.ads.interactivemedia.v3.a.b2.a2.i.b
            void a(com.google.ads.interactivemedia.v3.a.d2.a aVar2, Object obj) throws IOException, IllegalAccessException {
                Object read = this.f42a.read(aVar2);
                if (read != null || !a2) {
                    field.set(obj, read);
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.b2.a2.i.b
            public boolean a(Object obj) throws IOException, IllegalAccessException {
                return this.h && field.get(obj) != obj;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public w<?> a(com.google.ads.interactivemedia.v3.a.f fVar, Field field, com.google.ads.interactivemedia.v3.a.c2.a<?> aVar) {
        w<?> a2;
        com.google.ads.interactivemedia.v3.a.a2.b bVar = (com.google.ads.interactivemedia.v3.a.a2.b) field.getAnnotation(com.google.ads.interactivemedia.v3.a.a2.b.class);
        return (bVar == null || (a2 = d.a(this.f41a, fVar, aVar, bVar)) == null) ? fVar.a((com.google.ads.interactivemedia.v3.a.c2.a) aVar) : a2;
    }

    private Map<String, b> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type b2 = aVar.b();
        com.google.ads.interactivemedia.v3.a.c2.a<?> aVar2 = aVar;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean a2 = a(field, true);
                boolean a3 = a(field, z);
                if (a2 || a3) {
                    field.setAccessible(true);
                    Type a4 = com.google.ads.interactivemedia.v3.a.b2.b.a(aVar2.b(), cls2, field.getGenericType());
                    List<String> a5 = a(field);
                    b bVar = null;
                    int i2 = 0;
                    while (i2 < a5.size()) {
                        String str = a5.get(i2);
                        boolean z2 = i2 != 0 ? false : a2;
                        b bVar2 = bVar;
                        int i3 = i2;
                        List<String> list = a5;
                        Field field2 = field;
                        bVar = bVar2 == null ? (b) linkedHashMap.put(str, a(fVar, field, str, com.google.ads.interactivemedia.v3.a.c2.a.a(a4), z2, a3)) : bVar2;
                        i2 = i3 + 1;
                        a2 = z2;
                        a5 = list;
                        field = field2;
                    }
                    b bVar3 = bVar;
                    if (bVar3 != null) {
                        String valueOf = String.valueOf(b2);
                        String str2 = bVar3.g;
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37 + String.valueOf(str2).length());
                        sb.append(valueOf);
                        sb.append(" declares multiple JSON fields named ");
                        sb.append(str2);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }
                i++;
                z = false;
            }
            aVar2 = com.google.ads.interactivemedia.v3.a.c2.a.a(com.google.ads.interactivemedia.v3.a.b2.b.a(aVar2.b(), cls2, cls2.getGenericSuperclass()));
            cls2 = aVar2.a();
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public static abstract class b {
        final String g;
        final boolean h;
        final boolean i;

        abstract void a(com.google.ads.interactivemedia.v3.a.d2.a aVar, Object obj) throws IOException, IllegalAccessException;

        abstract void a(com.google.ads.interactivemedia.v3.a.d2.c cVar, Object obj) throws IOException, IllegalAccessException;

        abstract boolean a(Object obj) throws IOException, IllegalAccessException;

        protected b(String str, boolean z, boolean z2) {
            this.g = str;
            this.h = z;
            this.i = z2;
        }
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public static final class a<T> extends w<T> {

        /* renamed from: a  reason: collision with root package name */
        private final com.google.ads.interactivemedia.v3.a.b2.h<T> f43a;
        private final Map<String, b> b;

        private a(com.google.ads.interactivemedia.v3.a.b2.h<T> hVar, Map<String, b> map) {
            this.f43a = hVar;
            this.b = map;
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        public T read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
            if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                aVar.j();
                return null;
            }
            T a2 = this.f43a.a();
            try {
                aVar.c();
                while (aVar.e()) {
                    b bVar = this.b.get(aVar.g());
                    if (bVar != null && bVar.i) {
                        bVar.a(aVar, a2);
                    }
                    aVar.n();
                }
                aVar.d();
                return a2;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new t(e2);
            }
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.f();
                return;
            }
            cVar.d();
            try {
                for (b bVar : this.b.values()) {
                    if (bVar.a(t)) {
                        cVar.a(bVar.g);
                        bVar.a(cVar, t);
                    }
                }
                cVar.e();
            } catch (IllegalAccessException e) {
                throw new AssertionError();
            }
        }
    }
}
