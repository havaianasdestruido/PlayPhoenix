package com.google.android.gms.internal;

import android.text.TextUtils;

@zzlz
/* loaded from: classes.dex */
public class zzgb {
    public zzga zza(zzfz zzfzVar) {
        if (zzfzVar != null) {
            if (!zzfzVar.zzfD()) {
                zzpf.v("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
                return null;
            } else if (zzfzVar.getContext() != null) {
                if (TextUtils.isEmpty(zzfzVar.zzdL())) {
                    throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
                }
                return new zzga(zzfzVar.getContext(), zzfzVar.zzdL(), zzfzVar.zzfE(), zzfzVar.zzfF());
            } else {
                throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
            }
        }
        throw new IllegalArgumentException("CSI configuration can't be null. ");
    }
}
