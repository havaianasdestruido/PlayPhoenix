package com.google.android.libraries.performance.primes.hprof.collect;

import com.google.android.libraries.stitch.util.Preconditions;

/* loaded from: classes.dex */
public final class IntObjectMap<E> {
    private static final Object DELETED = new Object();
    private int[] keys;
    private int size;
    private int sizeIndex;
    private Object[] values;

    public IntObjectMap() {
        init();
    }

    public void clear() {
        init();
    }

    private void init() {
        this.sizeIndex = 0;
        this.keys = new int[IntIntMap.TABLE_SIZES[this.sizeIndex]];
        this.values = new Object[IntIntMap.TABLE_SIZES[this.sizeIndex]];
    }

    public E putIfAbsent(int key, E value) {
        Preconditions.checkNotNull(value);
        int findKeyIndex = findKeyIndex(key);
        Object[] objArr = this.values;
        if (objArr[findKeyIndex] == null || objArr[findKeyIndex] == DELETED) {
            int[] iArr = this.keys;
            iArr[findKeyIndex] = key;
            int i = this.size + 1;
            this.size = i;
            this.values[findKeyIndex] = value;
            if (i > iArr.length / 2) {
                resize();
                return null;
            }
            return null;
        }
        return (E) objArr[findKeyIndex];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void resize() {
        if (this.sizeIndex < IntIntMap.TABLE_SIZES.length - 1) {
            int[] iArr = this.keys;
            Object[] objArr = this.values;
            this.sizeIndex++;
            this.keys = new int[IntIntMap.TABLE_SIZES[this.sizeIndex]];
            this.values = new Object[IntIntMap.TABLE_SIZES[this.sizeIndex]];
            int i = this.size;
            int length = iArr.length;
            this.size = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (objArr[i2] != null && objArr[i2] != DELETED) {
                    putIfAbsent(iArr[i2], (E) objArr[i2]);
                }
            }
            Preconditions.checkState(i == this.size);
            return;
        }
        throw new IllegalStateException("Too many items, you'd better use array map instead.");
    }

    public E get(int key) {
        E e = (E) this.values[findKeyIndex(key)];
        if (e == DELETED) {
            return null;
        }
        return e;
    }

    private int findKeyIndex(int key) {
        int length = this.keys.length;
        int hash = (IntIntMap.hash(key) & Integer.MAX_VALUE) % length;
        boolean z = false;
        int i = 0;
        while (true) {
            Object[] objArr = this.values;
            if (objArr[hash] == DELETED) {
                if (!z) {
                    z = true;
                    i = hash;
                }
            } else if (objArr[hash] == null) {
                return z ? i : hash;
            } else if (this.keys[hash] == key) {
                return hash;
            }
            hash++;
            if (hash >= length) {
                hash = 0;
            }
        }
    }

    public boolean containsKey(int key) {
        E e = get(key);
        return (e == null || e == DELETED) ? false : true;
    }

    public Enumerator<E> enumerator() {
        return new Enumerator<>(this.keys, this.values);
    }

    /* loaded from: classes.dex */
    public static final class Enumerator<E> {
        private int key;
        private final int[] keys;
        private int nextIndex;
        private Object value;
        private final Object[] values;

        private Enumerator(int[] keys, Object[] values) {
            this.keys = keys;
            this.values = values;
        }

        public boolean next() {
            this.value = null;
            while (true) {
                Object obj = this.value;
                if (obj != null && obj != IntObjectMap.DELETED) {
                    break;
                }
                int i = this.nextIndex;
                Object[] objArr = this.values;
                if (i >= objArr.length) {
                    break;
                }
                this.nextIndex = i + 1;
                this.value = objArr[i];
            }
            int i2 = this.nextIndex;
            if (i2 > 0) {
                this.key = this.keys[i2 - 1];
            }
            Object obj2 = this.value;
            return (obj2 == null || obj2 == IntObjectMap.DELETED) ? false : true;
        }

        public E getValue() {
            return (E) this.value;
        }
    }
}
