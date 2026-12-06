package com.google.android.libraries.performance.primes.hprof.collect;

import com.google.android.libraries.stitch.util.Preconditions;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class IntIntMap {
    static final int[] TABLE_SIZES = {5, 11, 23, 47, 97, 197, 397, 797, 1597, 3203, 6421, 12853, 25717, 51437, 102877, 205759, 411527, 823117, 1646237, 3292489, 6584983, 13169977, 26339969, 52679969, 105359939, 210719881, 421439783, 842879579, 1685759167, 2147483629};
    private final int emptyValue;
    private int[] keys;
    private int size;
    private int sizeIndex;
    private int[] values;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int hash(int input) {
        return (input << 1) - (input << 8);
    }

    private IntIntMap(int emptyValue) {
        this.emptyValue = emptyValue;
        init();
    }

    public static IntIntMap getDefaultInstance() {
        return new IntIntMap(-1);
    }

    public void clear() {
        init();
    }

    private void init() {
        this.sizeIndex = 0;
        int[] iArr = TABLE_SIZES;
        this.keys = new int[iArr[0]];
        int[] iArr2 = new int[iArr[0]];
        this.values = iArr2;
        Arrays.fill(iArr2, this.emptyValue);
    }

    public int putIfAbsent(int key, int value) {
        Preconditions.checkArgument(value != this.emptyValue, "Cannot add emptyValue to map");
        int findKeyIndex = findKeyIndex(key);
        int[] iArr = this.values;
        if (iArr[findKeyIndex] == this.emptyValue) {
            int[] iArr2 = this.keys;
            iArr2[findKeyIndex] = key;
            int i = this.size + 1;
            this.size = i;
            iArr[findKeyIndex] = value;
            if (i > iArr2.length / 2) {
                resize();
            }
            return this.emptyValue;
        }
        return iArr[findKeyIndex];
    }

    private void resize() {
        int i = this.sizeIndex;
        int[] iArr = TABLE_SIZES;
        if (i < iArr.length - 1) {
            int[] iArr2 = this.keys;
            int[] iArr3 = this.values;
            int i2 = i + 1;
            this.sizeIndex = i2;
            this.keys = new int[iArr[i2]];
            int[] iArr4 = new int[iArr[i2]];
            this.values = iArr4;
            Arrays.fill(iArr4, this.emptyValue);
            int i3 = this.size;
            int length = iArr2.length;
            this.size = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (iArr3[i4] != this.emptyValue) {
                    putIfAbsent(iArr2[i4], iArr3[i4]);
                }
            }
            Preconditions.checkState(i3 == this.size);
            return;
        }
        throw new IllegalStateException("Too many items, you'd better use array map instead.");
    }

    public int get(int key) {
        return this.values[findKeyIndex(key)];
    }

    private int findKeyIndex(int key) {
        int length = this.keys.length;
        int hash = (hash(key) & Integer.MAX_VALUE) % length;
        while (this.values[hash] != this.emptyValue && this.keys[hash] != key) {
            hash++;
            if (hash >= length) {
                hash = 0;
            }
        }
        return hash;
    }

    public boolean containsKey(int key) {
        return get(key) != this.emptyValue;
    }

    public Enumerator enumerator() {
        return new Enumerator(this.keys, this.values, this.emptyValue);
    }

    /* loaded from: classes.dex */
    public static final class Enumerator {
        private final int emptyValue;
        private int key;
        private final int[] keys;
        private int nextIndex;
        private int value;
        private final int[] values;

        public Enumerator(int[] keys, int[] values, int emptyValue) {
            this.keys = keys;
            this.values = values;
            this.emptyValue = emptyValue;
        }

        public boolean next() {
            this.value = this.emptyValue;
            while (this.value == this.emptyValue) {
                int i = this.nextIndex;
                int[] iArr = this.values;
                if (i >= iArr.length) {
                    break;
                }
                this.nextIndex = i + 1;
                this.value = iArr[i];
            }
            int i2 = this.nextIndex;
            if (i2 > 0) {
                this.key = this.keys[i2 - 1];
            }
            return this.value != this.emptyValue;
        }

        public int getKey() {
            return this.key;
        }

        public int getValue() {
            return this.value;
        }
    }
}
