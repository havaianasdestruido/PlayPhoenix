package com.google.android.gms.internal;

import com.google.android.gms.cast.Cast;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzyr;

/* loaded from: classes.dex */
public abstract class zzwu<R extends Result> extends zzyr.zza<R, zzwx> {
    public zzwu(GoogleApiClient googleApiClient) {
        super(Cast.API, googleApiClient);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.zzyr.zza, com.google.android.gms.internal.zzyr.zzb
    public /* synthetic */ void setResult(Object obj) {
        super.zzb((zzwu<R>) ((Result) obj));
    }

    public void zzfq(int i) {
        zzb((zzwu<R>) zzb(new Status(i)));
    }
}
