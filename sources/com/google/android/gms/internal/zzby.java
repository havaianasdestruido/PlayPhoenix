package com.google.android.gms.internal;

import android.view.View;
import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzby extends zzca {
    private final View zzra;

    public zzby(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2, View view) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
        this.zzra = view;
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        if (this.zzra != null) {
            zzbg zzbgVar = new zzbg((String) this.zzrd.invoke(null, this.zzra));
            synchronized (this.zzqU) {
                this.zzqU.zzbT = new zzag.zza.zzb();
                this.zzqU.zzbT.zzcm = zzbgVar.zzqP;
            }
        }
    }
}
