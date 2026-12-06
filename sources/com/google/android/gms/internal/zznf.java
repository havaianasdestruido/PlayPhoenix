package com.google.android.gms.internal;

import android.content.Context;

@zzlz
/* loaded from: classes.dex */
public abstract class zznf {
    public abstract void zza(Context context, zzmz zzmzVar, zzqc zzqcVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public void zze(zzmz zzmzVar) {
        if (zzmzVar.zzjB() != null) {
            zzmzVar.zzjB().release();
        }
    }
}
