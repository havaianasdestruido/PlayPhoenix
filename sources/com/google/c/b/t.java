package com.google.c.b;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    static final ak<Object> f243a = new ak<Object>() { // from class: com.google.c.b.t.1
        @Override // java.util.Iterator, java.util.ListIterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator, java.util.ListIterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return false;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return 0;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return -1;
        }
    };
    private static final Iterator<Object> b = new Iterator<Object>() { // from class: com.google.c.b.t.4
        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            e.a(false);
        }
    };

    static <T> ak<T> a() {
        return (ak<T>) f243a;
    }

    public static boolean a(Iterator<?> it, Object obj) {
        return a((Iterator) it, com.google.c.a.g.a(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.util.Iterator<?> r3, java.util.Iterator<?> r4) {
        /*
        L0:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1e
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            java.lang.Object r0 = r3.next()
            java.lang.Object r2 = r4.next()
            boolean r0 = com.google.c.a.d.a(r0, r2)
            if (r0 != 0) goto L1d
            return r1
        L1d:
            goto L0
        L1e:
            boolean r3 = r4.hasNext()
            r3 = r3 ^ 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.b.t.a(java.util.Iterator, java.util.Iterator):boolean");
    }

    public static <T> boolean a(Iterator<T> it, com.google.c.a.f<? super T> fVar) {
        return b(it, fVar) != -1;
    }

    public static <T> int b(Iterator<T> it, com.google.c.a.f<? super T> fVar) {
        com.google.c.a.e.a(fVar, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (!fVar.a(it.next())) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static <T> aj<T> a(T... tArr) {
        return a(tArr, 0, tArr.length, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> ak<T> a(final T[] tArr, final int i, int i2, int i3) {
        com.google.c.a.e.a(i2 >= 0);
        com.google.c.a.e.a(i, i + i2, tArr.length);
        com.google.c.a.e.b(i3, i2);
        if (i2 == 0) {
            return a();
        }
        return new a<T>(i2, i3) { // from class: com.google.c.b.t.2
            @Override // com.google.c.b.a
            protected T a(int i4) {
                return (T) tArr[i + i4];
            }
        };
    }

    public static <T> aj<T> a(final T t) {
        return new aj<T>() { // from class: com.google.c.b.t.3

            /* renamed from: a  reason: collision with root package name */
            boolean f245a;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.f245a;
            }

            @Override // java.util.Iterator
            public T next() {
                if (this.f245a) {
                    throw new NoSuchElementException();
                }
                this.f245a = true;
                return (T) t;
            }
        };
    }
}
