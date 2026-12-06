package com.google.android.gms.location.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.zza;

/* loaded from: classes.dex */
public final class zzf extends zza implements Result {
    private final Status zzaiT;
    public static final zzf zzbEC = new zzf(Status.zzaLc);
    public static final Parcelable.Creator<zzf> CREATOR = new zzg();

    public zzf(Status status) {
        this.zzaiT = status;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzaiT;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }
}
