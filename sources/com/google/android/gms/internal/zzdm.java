package com.google.android.gms.internal;

import java.security.MessageDigest;

@zzlz
/* loaded from: classes.dex */
public class zzdm extends zzdj {
    private MessageDigest zzyM;

    @Override // com.google.android.gms.internal.zzdj
    public byte[] zzE(String str) {
        byte[] zza = zza(str.split(" "));
        this.zzyM = zzeD();
        synchronized (this.zzrU) {
            if (this.zzyM == null) {
                return new byte[0];
            }
            this.zzyM.reset();
            this.zzyM.update(zza);
            byte[] digest = this.zzyM.digest();
            int i = 4;
            if (digest.length <= 4) {
                i = digest.length;
            }
            byte[] bArr = new byte[i];
            System.arraycopy(digest, 0, bArr, 0, i);
            return bArr;
        }
    }

    byte[] zza(String[] strArr) {
        if (strArr.length == 1) {
            return zzdl.zzt(zzdl.zzG(strArr[0]));
        }
        if (strArr.length >= 5) {
            byte[] bArr = new byte[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                bArr[i] = zzv(zzdl.zzG(strArr[i]));
            }
            return bArr;
        }
        byte[] bArr2 = new byte[strArr.length * 2];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            byte[] zzw = zzw(zzdl.zzG(strArr[i2]));
            int i3 = i2 * 2;
            bArr2[i3] = zzw[0];
            bArr2[i3 + 1] = zzw[1];
        }
        return bArr2;
    }

    byte zzv(int i) {
        return (byte) (((i & (-16777216)) >> 24) ^ (((i & 255) ^ ((65280 & i) >> 8)) ^ ((16711680 & i) >> 16)));
    }

    byte[] zzw(int i) {
        int i2 = ((i & (-65536)) >> 16) ^ (65535 & i);
        return new byte[]{(byte) i2, (byte) (i2 >> 8)};
    }
}
