package com.google.android.exoplayer.util;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class LongArray {
    private int size;
    private long[] values;

    public LongArray() {
        this(32);
    }

    public LongArray(int initialCapacity) {
        this.values = new long[initialCapacity];
    }

    public void add(long value) {
        int i = this.size;
        long[] jArr = this.values;
        if (i == jArr.length) {
            this.values = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.values;
        int i2 = this.size;
        this.size = i2 + 1;
        jArr2[i2] = value;
    }

    public long get(int index) {
        if (index < 0 || index >= this.size) {
            int i = this.size;
            StringBuilder sb = new StringBuilder(45);
            sb.append("Invalid size ");
            sb.append(index);
            sb.append(", size is ");
            sb.append(i);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        return this.values[index];
    }

    public int size() {
        return this.size;
    }
}
