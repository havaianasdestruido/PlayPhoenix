package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbw extends zzca {
    private static volatile Long zzqZ = null;
    private static final Object zzqR = new Object();

    public zzbw(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        if (zzqZ == null) {
            synchronized (zzqR) {
                if (zzqZ == null) {
                    zzqZ = (Long) this.zzrd.invoke(null, new Object[0]);
                }
            }
        }
        synchronized (this.zzqU) {
            this.zzqU.zzby = zzqZ;
        }
    }
}
