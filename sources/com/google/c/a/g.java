package com.google.c.a;

import java.io.Serializable;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private static final c f216a = c.a(',');

    public static <T> f<T> a() {
        return b.IS_NULL.a();
    }

    public static <T> f<T> a(T t) {
        return t == null ? a() : new a(t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public enum b implements f<Object> {
        ALWAYS_TRUE { // from class: com.google.c.a.g.b.1
            @Override // com.google.c.a.f
            public boolean a(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE { // from class: com.google.c.a.g.b.2
            @Override // com.google.c.a.f
            public boolean a(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL { // from class: com.google.c.a.g.b.3
            @Override // com.google.c.a.f
            public boolean a(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL { // from class: com.google.c.a.g.b.4
            @Override // com.google.c.a.f
            public boolean a(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        };

        <T> f<T> a() {
            return (f<T>) this;
        }
    }

    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    private static class a<T> implements f<T>, Serializable {

        /* renamed from: a  reason: collision with root package name */
        private final T f217a;

        private a(T t) {
            this.f217a = t;
        }

        @Override // com.google.c.a.f
        public boolean a(T t) {
            return this.f217a.equals(t);
        }

        public int hashCode() {
            return this.f217a.hashCode();
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return this.f217a.equals(((a) obj).f217a);
            }
            return false;
        }

        public String toString() {
            String valueOf = String.valueOf(this.f217a);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
            sb.append("Predicates.equalTo(");
            sb.append(valueOf);
            sb.append(")");
            return sb.toString();
        }
    }
}
