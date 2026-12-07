package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.zzd;
import com.google.android.gms.flags.impl.zza;
import com.google.android.gms.internal.zzaqv;

/* loaded from: classes.dex */
public class FlagProviderImpl extends zzaqv.zza {
    private SharedPreferences zzBv;
    private boolean zzus = false;

    @Override // com.google.android.gms.internal.zzaqv
    public boolean getBooleanFlagValue(String str, boolean z, int i) {
        return !this.zzus ? z : com.google.android.gms.flags.impl.zza.C0031zza.zza(this.zzBv, str, Boolean.valueOf(z)).booleanValue();
    }

    @Override // com.google.android.gms.internal.zzaqv
    public int getIntFlagValue(String str, int i, int i2) {
        return !this.zzus ? i : com.google.android.gms.flags.impl.zza.zzb.zza(this.zzBv, str, Integer.valueOf(i)).intValue();
    }

    @Override // com.google.android.gms.internal.zzaqv
    public long getLongFlagValue(String str, long j, int i) {
        return !this.zzus ? j : com.google.android.gms.flags.impl.zza.zzc.zza(this.zzBv, str, Long.valueOf(j)).longValue();
    }

    @Override // com.google.android.gms.internal.zzaqv
    public String getStringFlagValue(String str, String str2, int i) {
        return !this.zzus ? str2 : com.google.android.gms.flags.impl.zza.zzd.zza(this.zzBv, str, str2);
    }

    @Override // com.google.android.gms.internal.zzaqv
    public void init(IObjectWrapper iObjectWrapper) {
        Context context = (Context) zzd.zzI(iObjectWrapper);
        if (this.zzus) {
            return;
        }
        try {
            this.zzBv = zzb.zzn(context.createPackageContext("com.google.android.gms", 0));
            this.zzus = true;
        } catch (PackageManager.NameNotFoundException e) {
        }
    }
}
