package com.google.android.exoplayer.extractor.mp4;

import android.support.v4.app.FragmentTransaction;
import com.google.android.exoplayer.util.Util;

/* loaded from: classes.dex */
final class FixedSampleSizeRechunker {

    /* loaded from: classes.dex */
    public static final class Results {
        public final int[] flags;
        public final int maximumSize;
        public final long[] offsets;
        public final int[] sizes;
        public final long[] timestamps;

        public Results(long[] offsets, int[] sizes, int maximumSize, long[] timestamps, int[] flags) {
            this.offsets = offsets;
            this.sizes = sizes;
            this.maximumSize = maximumSize;
            this.timestamps = timestamps;
            this.flags = flags;
        }
    }

    public static Results rechunk(int fixedSampleSize, long[] chunkOffsets, int[] chunkSampleCounts, long timestampDeltaInTimeUnits) {
        int i = FragmentTransaction.TRANSIT_EXIT_MASK / fixedSampleSize;
        int i2 = 0;
        for (int i3 : chunkSampleCounts) {
            i2 += Util.ceilDivide(i3, i);
        }
        long[] jArr = new long[i2];
        int[] iArr = new int[i2];
        long[] jArr2 = new long[i2];
        int[] iArr2 = new int[i2];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < chunkSampleCounts.length; i7++) {
            int i8 = chunkSampleCounts[i7];
            long j = chunkOffsets[i7];
            while (i8 > 0) {
                int min = Math.min(i, i8);
                jArr[i5] = j;
                iArr[i5] = fixedSampleSize * min;
                i6 = Math.max(i6, iArr[i5]);
                jArr2[i5] = i4 * timestampDeltaInTimeUnits;
                iArr2[i5] = 1;
                j += iArr[i5];
                i4 += min;
                i8 -= min;
                i5++;
            }
        }
        return new Results(jArr, iArr, i6, jArr2, iArr2);
    }
}
