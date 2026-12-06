package com.google.android.gms.internal;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.appdatasearch.GetRecentContextCall;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzrj;
import com.google.android.gms.internal.zzyr;

/* loaded from: classes.dex */
public abstract class zzrk<T> extends zzrj.zza {
    protected zzyr.zzb<T> zzaik;

    public zzrk(zzyr.zzb<T> zzbVar) {
        this.zzaik = zzbVar;
    }

    @Override // com.google.android.gms.internal.zzrj
    public void zza(GetRecentContextCall.Response response) {
    }

    @Override // com.google.android.gms.internal.zzrj
    public void zza(Status status, ParcelFileDescriptor parcelFileDescriptor) {
    }

    @Override // com.google.android.gms.internal.zzrj
    public void zza(Status status, boolean z) {
    }

    @Override // com.google.android.gms.internal.zzrj
    public void zzc(Status status) {
    }
}
