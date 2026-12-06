package com.google.android.gms.internal;

import android.provider.Settings;
import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbi extends zzca {
    public zzbi(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        this.zzqU.zzbK = 2;
        try {
            int i = 1;
            boolean booleanValue = ((Boolean) this.zzrd.invoke(null, this.zzpy.getApplicationContext())).booleanValue();
            zzag.zza zzaVar = this.zzqU;
            if (!booleanValue) {
                i = 0;
            }
            zzaVar.zzbK = Integer.valueOf(i);
        } catch (InvocationTargetException e) {
            if (!(e.getTargetException() instanceof Settings.SettingNotFoundException)) {
                throw e;
            }
        }
    }
}
