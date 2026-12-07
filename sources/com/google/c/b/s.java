package com.google.c.b;

import java.util.Set;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public abstract class s<E> extends k<E> implements Set<E> {
    @Override // com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: c */
    public abstract aj<E> iterator();

    public static <E> s<E> g() {
        return (s<E>) (Object) ad.f223a;
    }

    public static <E> s<E> a(E e) {
        return new ah(e);
    }

    boolean f() {
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof s) && f() && ((s) obj).f() && hashCode() != obj.hashCode()) {
            return false;
        }
        return ae.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return ae.a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static abstract class a<E> extends s<E> {
        abstract E a(int i);

        @Override // com.google.c.b.s, com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: c */
        public aj<E> iterator() {
            return d().iterator();
        }

        @Override // com.google.c.b.k
        m<E> e() {
            return new i<E>() { // from class: com.google.c.b.s.a.1
                @Override // java.util.List
                public E get(int i) {
                    return (E) s.a.this.a(i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.google.c.b.i
                /* renamed from: h */
                public s.a<E> a() {
                    return s.a.this;
                }
            };
        }
    }
}
