package com.google.android.gms.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public class zzbge extends com.google.android.gms.common.internal.safeparcel.zza implements Result {
    public static final Parcelable.Creator<zzbge> CREATOR = new zzbgf();
    final int mVersionCode;
    private int zzcqD;
    private Intent zzcqE;

    public zzbge() {
        this(0, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbge(int i, int i2, Intent intent) {
        this.mVersionCode = i;
        this.zzcqD = i2;
        this.zzcqE = intent;
    }

    public zzbge(int i, Intent intent) {
        this(2, i, intent);
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzcqD == 0 ? Status.zzaLc : Status.zzaLg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbgf.zza(this, parcel, i);
    }

    public int zzWe() {
        return this.zzcqD;
    }

    public Intent zzWf() {
        return this.zzcqE;
    }
}
