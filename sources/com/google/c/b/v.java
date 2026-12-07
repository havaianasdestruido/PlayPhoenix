package com.google.c.b;

import com.google.c.a.c;
import java.util.Map;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    static final c.a f246a = f.f227a.c("=");

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public enum a implements com.google.c.a.b<Map.Entry<?, ?>, Object> {
        KEY { // from class: com.google.c.b.v.a.1
            @Override // com.google.c.a.b
            public Object a(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        },
        VALUE { // from class: com.google.c.b.v.a.2
            @Override // com.google.c.a.b
            public Object a(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        };

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <V> com.google.c.a.b<Map.Entry<?, V>, V> a() {
        return a.VALUE;
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* compiled from: IMASDK */
    /* renamed from: com.google.c.b.v$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    final class AnonymousClass1<K, V> extends ai<K, Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ com.google.c.a.b f247a = null;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.c.b.ai
        /* renamed from: a */
        public Map.Entry<K, V> b(K k) {
            return v.a(k, this.f247a.a(k));
        }
    }

    public static <K, V> Map.Entry<K, V> a(K k, V v) {
        return new l(k, v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Map<?, ?> map) {
        StringBuilder a2 = f.a(map.size());
        a2.append('{');
        f246a.a(a2, map);
        a2.append('}');
        return a2.toString();
    }
}
