package com.google.c.b;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public abstract class m<E> extends k<E> implements List<E>, RandomAccess {
    public static <E> m<E> f() {
        return (m<E>) ab.f222a;
    }

    public static <E> m<E> a(E e) {
        return new ag(e);
    }

    public static <E> m<E> a(Collection<? extends E> collection) {
        if (collection instanceof k) {
            m<E> d = ((k) collection).d();
            return d.b() ? a(d.toArray()) : d;
        }
        return b(collection.toArray());
    }

    private static <E> m<E> b(Object... objArr) {
        return a(w.a(objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> m<E> a(Object[] objArr) {
        return b(objArr, objArr.length);
    }

    static <E> m<E> b(Object[] objArr, int i) {
        if (i != 0) {
            if (i == 1) {
                return new ag(objArr[0]);
            }
            if (i < objArr.length) {
                objArr = w.b(objArr, i);
            }
            return new ab(objArr);
        }
        return f();
    }

    @Override // com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: c */
    public aj<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    /* renamed from: g */
    public ak<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: a */
    public ak<E> listIterator(int i) {
        return new com.google.c.b.a<E>(size(), i) { // from class: com.google.c.b.m.1
            @Override // com.google.c.b.a
            protected E a(int i2) {
                return m.this.get(i2);
            }
        };
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return u.b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return u.c(this, obj);
    }

    @Override // com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List
    /* renamed from: a */
    public m<E> subList(int i, int i2) {
        com.google.c.a.e.a(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 != 0) {
            if (i3 == 1) {
                return a(get(i));
            }
            return b(i, i2);
        }
        return f();
    }

    m<E> b(int i, int i2) {
        return new a(i, i2 - i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public class a extends m<E> {

        /* renamed from: a  reason: collision with root package name */
        final transient int f233a;
        final transient int b;

        @Override // com.google.c.b.m, com.google.c.b.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.c.b.m, java.util.List
        public /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.c.b.m, java.util.List
        public /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }

        a(int i, int i2) {
            this.f233a = i;
            this.b = i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.b;
        }

        @Override // java.util.List
        public E get(int i) {
            com.google.c.a.e.a(i, this.b);
            return m.this.get(i + this.f233a);
        }

        @Override // com.google.c.b.m, java.util.List
        /* renamed from: a */
        public m<E> subList(int i, int i2) {
            com.google.c.a.e.a(i, i2, this.b);
            m mVar = m.this;
            int i3 = this.f233a;
            return mVar.subList(i + i3, i2 + i3);
        }

        @Override // com.google.c.b.k
        public boolean b() {
            return true;
        }
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.c.b.k
    public final m<E> d() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.c.b.k
    public int a(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return u.a(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = (((i * 31) + get(i2).hashCode()) ^ (-1)) ^ (-1);
        }
        return i;
    }
}
