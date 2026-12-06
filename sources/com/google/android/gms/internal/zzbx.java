package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbx extends zzca {
    public zzbx(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        zzag.zza zzaVar;
        int i;
        this.zzqU.zzbJ = 2;
        boolean booleanValue = ((Boolean) this.zzrd.invoke(null, this.zzpy.getApplicationContext())).booleanValue();
        synchronized (this.zzqU) {
            if (booleanValue) {
                zzaVar = this.zzqU;
                i = 1;
            } else {
                zzaVar = this.zzqU;
                i = 0;
            }
            zzaVar.zzbJ = i;
        }
    }
}
