package com.google.android.gms.internal;

/* loaded from: classes.dex */
public class zzces {
    private final byte[] DN = new byte[256];
    private int DO;
    private int DP;

    public zzces(byte[] bArr) {
        for (int i = 0; i < 256; i++) {
            this.DN[i] = (byte) i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            byte[] bArr2 = this.DN;
            i2 = (i2 + bArr2[i3] + bArr[i3 % bArr.length]) & 255;
            byte b = bArr2[i3];
            bArr2[i3] = bArr2[i2];
            bArr2[i2] = b;
        }
        this.DO = 0;
        this.DP = 0;
    }

    public void zzam(byte[] bArr) {
        int i = this.DO;
        int i2 = this.DP;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) & 255;
            byte[] bArr2 = this.DN;
            i2 = (i2 + bArr2[i]) & 255;
            byte b = bArr2[i];
            bArr2[i] = bArr2[i2];
            bArr2[i2] = b;
            bArr[i3] = (byte) (bArr2[(bArr2[i] + bArr2[i2]) & 255] ^ bArr[i3]);
        }
        this.DO = i;
        this.DP = i2;
    }
}
