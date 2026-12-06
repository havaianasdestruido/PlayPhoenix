package com.google.android.gms.internal;

import java.nio.charset.Charset;
import java.security.MessageDigest;

@zzlz
/* loaded from: classes.dex */
public class zzdo extends zzdj {
    private MessageDigest zzyM;
    private final int zzyP;
    private final int zzyQ;

    public zzdo(int i) {
        int i2 = i / 8;
        this.zzyP = i % 8 > 0 ? i2 + 1 : i2;
        this.zzyQ = i;
    }

    @Override // com.google.android.gms.internal.zzdj
    public byte[] zzE(String str) {
        synchronized (this.zzrU) {
            MessageDigest zzeD = zzeD();
            this.zzyM = zzeD;
            if (zzeD == null) {
                return new byte[0];
            }
            zzeD.reset();
            this.zzyM.update(str.getBytes(Charset.forName("UTF-8")));
            byte[] digest = this.zzyM.digest();
            int length = digest.length > this.zzyP ? this.zzyP : digest.length;
            byte[] bArr = new byte[length];
            System.arraycopy(digest, 0, bArr, 0, length);
            if (this.zzyQ % 8 > 0) {
                long j = 0;
                for (int i = 0; i < length; i++) {
                    if (i > 0) {
                        j <<= 8;
                    }
                    j += bArr[i] & 255;
                }
                long j2 = j >>> (8 - (this.zzyQ % 8));
                for (int i2 = this.zzyP - 1; i2 >= 0; i2--) {
                    bArr[i2] = (byte) (255 & j2);
                    j2 >>>= 8;
                }
            }
            return bArr;
        }
    }
}
