package com.google.android.gms.internal;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@zzlz
/* loaded from: classes.dex */
public abstract class zzdj {
    private static MessageDigest zzyF = null;
    protected Object zzrU = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract byte[] zzE(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    public MessageDigest zzeD() {
        synchronized (this.zzrU) {
            if (zzyF != null) {
                return zzyF;
            }
            for (int i = 0; i < 2; i++) {
                try {
                    zzyF = MessageDigest.getInstance("MD5");
                } catch (NoSuchAlgorithmException e) {
                }
            }
            return zzyF;
        }
    }
}
