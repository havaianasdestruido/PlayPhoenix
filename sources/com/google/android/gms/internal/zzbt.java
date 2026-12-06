package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes.dex */
public class zzbt extends zzca {
    private List<Long> zzqX;

    public zzbt(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
        this.zzqX = null;
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        this.zzqU.zzbw = -1L;
        this.zzqU.zzbx = -1L;
        if (this.zzqX == null) {
            this.zzqX = (List) this.zzrd.invoke(null, this.zzpy.getContext());
        }
        List<Long> list = this.zzqX;
        if (list == null || list.size() != 2) {
            return;
        }
        synchronized (this.zzqU) {
            this.zzqU.zzbw = Long.valueOf(this.zzqX.get(0).longValue());
            this.zzqU.zzbx = Long.valueOf(this.zzqX.get(1).longValue());
        }
    }
}
