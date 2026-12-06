package com.google.android.gms.clearcut.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class zzd {
    private static long zzL(long j) {
        return j ^ (j >>> 47);
    }

    private static long zza(byte[] bArr, int i, int i2) {
        int min = Math.min(i2, 8);
        long j = 0;
        for (int i3 = 0; i3 < min; i3++) {
            j |= (bArr[i + i3] & 255) << (i3 * 8);
        }
        return j;
    }

    private static long zza(byte[] bArr, long j) {
        int length = bArr.length & (-8);
        int length2 = bArr.length & 7;
        long length3 = j ^ (bArr.length * (-4132994306676758123L));
        for (int i = 0; i < length; i += 8) {
            length3 = (length3 ^ (zzL(zzd(bArr, i) * (-4132994306676758123L)) * (-4132994306676758123L))) * (-4132994306676758123L);
        }
        if (length2 != 0) {
            length3 = (length3 ^ zza(bArr, length, length2)) * (-4132994306676758123L);
        }
        return zzL(zzL(length3) * (-4132994306676758123L));
    }

    private static void zza(byte[] bArr, int i, long j, long j2, long[] jArr) {
        long zzd = zzd(bArr, i);
        long zzd2 = zzd(bArr, i + 8);
        long zzd3 = zzd(bArr, i + 16);
        long zzd4 = zzd(bArr, i + 24);
        long j3 = j + zzd;
        long j4 = zzd2 + j3 + zzd3;
        jArr[0] = j4 + zzd4;
        jArr[1] = Long.rotateRight(j2 + j3 + zzd4, 51) + Long.rotateRight(j4, 23) + j3;
    }

    private static long zzd(byte[] bArr, int i) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr, i, 8);
        wrap.order(ByteOrder.LITTLE_ENDIAN);
        return wrap.getLong();
    }

    private static long zze(long j, long j2) {
        long j3 = (j2 ^ j) * (-4132994306676758123L);
        long j4 = (j ^ (j3 ^ (j3 >>> 47))) * (-4132994306676758123L);
        return (j4 ^ (j4 >>> 47)) * (-4132994306676758123L);
    }

    public static long zzp(byte[] bArr) {
        long zze = zze((bArr.length <= 32 ? zza(bArr, -1397348546323613475L) : bArr.length <= 64 ? zzq(bArr) : zzr(bArr)) + (bArr.length >= 9 ? zzd(bArr, bArr.length - 8) : -6505348102511208375L), bArr.length >= 8 ? zzd(bArr, 0) : -6505348102511208375L);
        return (zze == 0 || zze == 1) ? zze - 2 : zze;
    }

    private static long zzq(byte[] bArr) {
        int length = bArr.length;
        long zzd = zzd(bArr, 24);
        int i = length - 16;
        long zzd2 = zzd(bArr, 0) + ((length + zzd(bArr, i)) * (-6505348102511208375L));
        long rotateRight = Long.rotateRight(zzd2 + zzd, 52);
        long rotateRight2 = Long.rotateRight(zzd2, 37);
        long zzd3 = zzd2 + zzd(bArr, 8);
        long rotateRight3 = rotateRight2 + Long.rotateRight(zzd3, 7);
        long zzd4 = zzd3 + zzd(bArr, 16);
        long j = zzd + zzd4;
        long rotateRight4 = rotateRight + Long.rotateRight(zzd4, 31) + rotateRight3;
        long zzd5 = zzd(bArr, 16) + zzd(bArr, length - 32);
        long zzd6 = zzd(bArr, length - 8);
        long rotateRight5 = Long.rotateRight(zzd5 + zzd6, 52);
        long rotateRight6 = Long.rotateRight(zzd5, 37);
        long zzd7 = zzd5 + zzd(bArr, length - 24);
        long zzd8 = zzd7 + zzd(bArr, i);
        return zzL((zzL(((j + rotateRight5 + Long.rotateRight(zzd8, 31) + rotateRight6 + Long.rotateRight(zzd7, 7)) * (-4288712594273399085L)) + ((zzd6 + zzd8 + rotateRight4) * (-6505348102511208375L))) * (-6505348102511208375L)) + rotateRight4) * (-4288712594273399085L);
    }

    private static long zzr(byte[] bArr) {
        int length = bArr.length;
        long zzd = zzd(bArr, 0);
        long zzd2 = zzd(bArr, length - 16) ^ (-8261664234251669945L);
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long j = length;
        zza(bArr, length - 64, j, zzd2, jArr);
        zza(bArr, length - 32, j * (-8261664234251669945L), -6505348102511208375L, jArr2);
        long zzd3 = (zzd(bArr, length - 56) ^ (-6505348102511208375L)) + (zzL(jArr[1]) * (-8261664234251669945L));
        long rotateRight = Long.rotateRight(zzd3 + zzd, 39) * (-8261664234251669945L);
        long rotateRight2 = Long.rotateRight(zzd2, 33) * (-8261664234251669945L);
        int i = (length - 1) & (-64);
        int i2 = 0;
        while (true) {
            long rotateRight3 = (Long.rotateRight(((rotateRight + rotateRight2) + jArr[0]) + zzd(bArr, i2 + 16), 37) * (-8261664234251669945L)) ^ jArr2[1];
            long rotateRight4 = (Long.rotateRight((rotateRight2 + jArr[1]) + zzd(bArr, i2 + 48), 42) * (-8261664234251669945L)) ^ jArr[0];
            long rotateRight5 = Long.rotateRight(zzd3 ^ jArr2[0], 33);
            zza(bArr, i2, jArr[1] * (-8261664234251669945L), rotateRight3 + jArr2[0], jArr);
            zza(bArr, i2 + 32, rotateRight5 + jArr2[1], rotateRight4, jArr2);
            i2 += 64;
            i -= 64;
            if (i == 0) {
                return zze(zze(jArr[0], jArr2[0]) + (zzL(rotateRight4) * (-8261664234251669945L)) + rotateRight3, zze(jArr[1], jArr2[1]) + rotateRight5);
            }
            rotateRight = rotateRight5;
            rotateRight2 = rotateRight4;
            zzd3 = rotateRight3;
        }
    }
}
