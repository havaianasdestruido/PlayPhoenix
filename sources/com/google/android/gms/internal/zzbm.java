package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbm extends zzca {
    private static volatile Long zzbH = null;
    private static final Object zzqR = new Object();

    public zzbm(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        if (zzbH == null) {
            synchronized (zzqR) {
                if (zzbH == null) {
                    zzbH = (Long) this.zzrd.invoke(null, new Object[0]);
                }
            }
        }
        synchronized (this.zzqU) {
            this.zzqU.zzbH = zzbH;
        }
    }
}
