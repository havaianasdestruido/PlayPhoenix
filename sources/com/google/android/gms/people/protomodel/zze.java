package com.google.android.gms.people.protomodel;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zze extends com.google.android.gms.common.internal.safeparcel.zza implements zzc {
    public static final Parcelable.Creator<zze> CREATOR = new zzd();
    public final int mVersionCode;
    private final zzo zzceD;
    private final Long zzceE;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zze(int i, zzo zzoVar, Long l) {
        this.zzceD = zzoVar;
        this.zzceE = l;
        this.mVersionCode = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* renamed from: zzSp */
    public zzc freeze() {
        return this;
    }

    public zzm zzSq() {
        return this.zzceD;
    }

    public Long zzSr() {
        return this.zzceE;
    }
}
