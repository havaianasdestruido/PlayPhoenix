package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcgj {
    static final int Gr = zzaf(1, 3);
    static final int Gs = zzaf(1, 4);
    static final int Gt = zzaf(2, 0);
    static final int Gu = zzaf(3, 2);
    public static final int[] Gv = new int[0];
    public static final long[] Gw = new long[0];
    public static final float[] Gx = new float[0];
    public static final double[] Gy = new double[0];
    public static final boolean[] Gz = new boolean[0];
    public static final String[] GA = new String[0];
    public static final byte[][] GB = new byte[0][];
    public static final byte[] GC = new byte[0];

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzBO(int i) {
        return i & 7;
    }

    public static int zzBP(int i) {
        return i >>> 3;
    }

    public static int zzaf(int i, int i2) {
        return (i << 3) | i2;
    }

    public static final int zzb(zzcfx zzcfxVar, int i) throws IOException {
        int position = zzcfxVar.getPosition();
        zzcfxVar.zzBu(i);
        int i2 = 1;
        while (zzcfxVar.zzamJ() == i) {
            zzcfxVar.zzBu(i);
            i2++;
        }
        zzcfxVar.zzBy(position);
        return i2;
    }
}
