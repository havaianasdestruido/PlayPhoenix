package com.google.android.gms.internal;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* loaded from: classes.dex */
public final class zzcfy {
    private final ByteBuffer Gg;

    /* loaded from: classes.dex */
    public static class zza extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        zza(int r3, int r4) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 108(0x6c, float:1.51E-43)
                r0.<init>(r1)
                java.lang.String r1 = "CodedOutputStream was writing to a flat byte array and ran out of space (pos "
                r0.append(r1)
                r0.append(r3)
                java.lang.String r3 = " limit "
                r0.append(r3)
                r0.append(r4)
                java.lang.String r3 = ")."
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzcfy.zza.<init>(int, int):void");
        }
    }

    private zzcfy(ByteBuffer byteBuffer) {
        this.Gg = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    private zzcfy(byte[] bArr, int i, int i2) {
        this(ByteBuffer.wrap(bArr, i, i2));
    }

    public static int zzBC(int i) {
        if (i >= 0) {
            return zzBH(i);
        }
        return 10;
    }

    public static int zzBD(int i) {
        return zzBH(zzBJ(i));
    }

    public static int zzBF(int i) {
        return zzBH(zzcgj.zzaf(i, 0));
    }

    public static int zzBH(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzBJ(int i) {
        return (i >> 31) ^ (i << 1);
    }

    private static int zza(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        while (i < length) {
            char charAt = charSequence.charAt(i);
            if (charAt < 2048) {
                i2 += (127 - charAt) >>> 31;
            } else {
                i2 += 2;
                if (55296 <= charAt && charAt <= 57343) {
                    if (Character.codePointAt(charSequence, i) < 65536) {
                        StringBuilder sb = new StringBuilder(39);
                        sb.append("Unpaired surrogate at index ");
                        sb.append(i);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    i++;
                }
            }
            i++;
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        return r8 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int zza(java.lang.CharSequence r6, byte[] r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzcfy.zza(java.lang.CharSequence, byte[], int, int):int");
    }

    private static void zza(CharSequence charSequence, ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (!byteBuffer.hasArray()) {
            zzb(charSequence, byteBuffer);
            return;
        }
        try {
            byteBuffer.position(zza(charSequence, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining()) - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e);
            throw bufferOverflowException;
        }
    }

    public static int zzac(int i, int i2) {
        return zzBF(i) + zzBC(i2);
    }

    public static int zzad(int i, int i2) {
        return zzBF(i) + zzBD(i2);
    }

    public static zzcfy zzas(byte[] bArr) {
        return zzd(bArr, 0, bArr.length);
    }

    public static int zzau(byte[] bArr) {
        return zzBH(bArr.length) + bArr.length;
    }

    public static int zzb(int i, double d) {
        return zzBF(i) + 8;
    }

    public static int zzb(int i, zzcgg zzcggVar) {
        return (zzBF(i) * 2) + zzd(zzcggVar);
    }

    private static int zzb(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) < 128) {
            i++;
        }
        int i2 = length;
        while (true) {
            if (i < length) {
                char charAt = charSequence.charAt(i);
                if (charAt >= 2048) {
                    i2 += zza(charSequence, i);
                    break;
                }
                i2 += (127 - charAt) >>> 31;
                i++;
            } else {
                break;
            }
        }
        if (i2 >= length) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(i2 + 4294967296L);
        throw new IllegalArgumentException(sb.toString());
    }

    private static void zzb(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            char c = charAt;
            if (charAt >= 128) {
                if (charAt < 2048) {
                    i = (charAt >>> 6) | 960;
                } else if (charAt >= 55296 && 57343 >= charAt) {
                    int i3 = i2 + 1;
                    if (i3 != charSequence.length()) {
                        char charAt2 = charSequence.charAt(i3);
                        if (Character.isSurrogatePair(charAt, charAt2)) {
                            int codePoint = Character.toCodePoint(charAt, charAt2);
                            byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                            byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                            byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                            byteBuffer.put((byte) ((codePoint & 63) | 128));
                            i2 = i3;
                            i2++;
                        } else {
                            i2 = i3;
                        }
                    }
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("Unpaired surrogate at index ");
                    sb.append(i2 - 1);
                    throw new IllegalArgumentException(sb.toString());
                } else {
                    byteBuffer.put((byte) ((charAt >>> '\f') | 480));
                    i = ((charAt >>> 6) & 63) | 128;
                }
                byteBuffer.put((byte) i);
                c = (char) ((charAt & '?') | 128);
            }
            byteBuffer.put((byte) c);
            i2++;
        }
    }

    public static long zzbB(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int zzbv(long j) {
        return zzbz(j);
    }

    public static int zzbw(long j) {
        return zzbz(j);
    }

    public static int zzbx(long j) {
        return zzbz(zzbB(j));
    }

    public static int zzbz(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int zzc(int i, zzcgg zzcggVar) {
        return zzBF(i) + zze(zzcggVar);
    }

    public static int zzc(int i, byte[] bArr) {
        return zzBF(i) + zzau(bArr);
    }

    public static int zzd(int i, float f) {
        return zzBF(i) + 4;
    }

    public static int zzd(zzcgg zzcggVar) {
        return zzcggVar.zzano();
    }

    public static zzcfy zzd(byte[] bArr, int i, int i2) {
        return new zzcfy(bArr, i, i2);
    }

    public static int zze(zzcgg zzcggVar) {
        int zzano = zzcggVar.zzano();
        return zzBH(zzano) + zzano;
    }

    public static int zzi(int i, long j) {
        return zzBF(i) + zzbv(j);
    }

    public static int zzj(int i, long j) {
        return zzBF(i) + zzbw(j);
    }

    public static int zzl(int i, long j) {
        return zzBF(i) + zzbx(j);
    }

    public static int zzl(int i, boolean z) {
        return zzBF(i) + 1;
    }

    public static int zzmU(String str) {
        int zzb = zzb(str);
        return zzBH(zzb) + zzb;
    }

    public static int zzv(int i, String str) {
        return zzBF(i) + zzmU(str);
    }

    public void zzBA(int i) throws IOException {
        if (i >= 0) {
            zzBG(i);
        } else {
            zzby(i);
        }
    }

    public void zzBB(int i) throws IOException {
        zzBG(zzBJ(i));
    }

    public void zzBE(int i) throws IOException {
        zzd((byte) i);
    }

    public void zzBG(int i) throws IOException {
        while ((i & (-128)) != 0) {
            zzBE((i & 127) | 128);
            i >>>= 7;
        }
        zzBE(i);
    }

    public void zzBI(int i) throws IOException {
        if (this.Gg.remaining() < 4) {
            throw new zza(this.Gg.position(), this.Gg.limit());
        }
        this.Gg.putInt(i);
    }

    public void zza(int i, double d) throws IOException {
        zzae(i, 1);
        zzr(d);
    }

    public void zza(int i, zzcgg zzcggVar) throws IOException {
        zzae(i, 2);
        zzc(zzcggVar);
    }

    public void zzaa(int i, int i2) throws IOException {
        zzae(i, 0);
        zzBA(i2);
    }

    public void zzab(int i, int i2) throws IOException {
        zzae(i, 0);
        zzBB(i2);
    }

    public void zzae(int i, int i2) throws IOException {
        zzBG(zzcgj.zzaf(i, i2));
    }

    public int zzana() {
        return this.Gg.remaining();
    }

    public void zzanb() {
        if (zzana() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public void zzat(byte[] bArr) throws IOException {
        zzBG(bArr.length);
        zzav(bArr);
    }

    public void zzav(byte[] bArr) throws IOException {
        zze(bArr, 0, bArr.length);
    }

    public void zzb(int i, byte[] bArr) throws IOException {
        zzae(i, 2);
        zzat(bArr);
    }

    public void zzb(zzcgg zzcggVar) throws IOException {
        zzcggVar.writeTo(this);
    }

    public void zzbA(long j) throws IOException {
        if (this.Gg.remaining() < 8) {
            throw new zza(this.Gg.position(), this.Gg.limit());
        }
        this.Gg.putLong(j);
    }

    public void zzbr(long j) throws IOException {
        zzby(j);
    }

    public void zzbs(long j) throws IOException {
        zzby(j);
    }

    public void zzbu(long j) throws IOException {
        zzby(zzbB(j));
    }

    public void zzby(long j) throws IOException {
        while (((-128) & j) != 0) {
            zzBE((((int) j) & 127) | 128);
            j >>>= 7;
        }
        zzBE((int) j);
    }

    public void zzc(int i, float f) throws IOException {
        zzae(i, 5);
        zzj(f);
    }

    public void zzc(zzcgg zzcggVar) throws IOException {
        zzBG(zzcggVar.zzann());
        zzcggVar.writeTo(this);
    }

    public void zzcb(boolean z) throws IOException {
        zzBE(z ? 1 : 0);
    }

    public void zzd(byte b) throws IOException {
        if (!this.Gg.hasRemaining()) {
            throw new zza(this.Gg.position(), this.Gg.limit());
        }
        this.Gg.put(b);
    }

    public void zze(int i, long j) throws IOException {
        zzae(i, 0);
        zzbr(j);
    }

    public void zze(byte[] bArr, int i, int i2) throws IOException {
        if (this.Gg.remaining() < i2) {
            throw new zza(this.Gg.position(), this.Gg.limit());
        }
        this.Gg.put(bArr, i, i2);
    }

    public void zzf(int i, long j) throws IOException {
        zzae(i, 0);
        zzbs(j);
    }

    public void zzh(int i, long j) throws IOException {
        zzae(i, 0);
        zzbu(j);
    }

    public void zzj(float f) throws IOException {
        zzBI(Float.floatToIntBits(f));
    }

    public void zzk(int i, boolean z) throws IOException {
        zzae(i, 0);
        zzcb(z);
    }

    public void zzmT(String str) throws IOException {
        try {
            int zzBH = zzBH(str.length());
            if (zzBH != zzBH(str.length() * 3)) {
                zzBG(zzb(str));
                zza(str, this.Gg);
                return;
            }
            int position = this.Gg.position();
            if (this.Gg.remaining() < zzBH) {
                throw new zza(position + zzBH, this.Gg.limit());
            }
            this.Gg.position(position + zzBH);
            zza(str, this.Gg);
            int position2 = this.Gg.position();
            this.Gg.position(position);
            zzBG((position2 - position) - zzBH);
            this.Gg.position(position2);
        } catch (BufferOverflowException e) {
            zza zzaVar = new zza(this.Gg.position(), this.Gg.limit());
            zzaVar.initCause(e);
            throw zzaVar;
        }
    }

    public void zzr(double d) throws IOException {
        zzbA(Double.doubleToLongBits(d));
    }

    public void zzu(int i, String str) throws IOException {
        zzae(i, 2);
        zzmT(str);
    }
}
