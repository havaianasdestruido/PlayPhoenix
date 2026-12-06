package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

@zzlz
/* loaded from: classes.dex */
public final class zznv extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zznv> CREATOR = new zznw();
    public final zzef zzRk;
    public final String zzvE;

    public zznv(zzef zzefVar, String str) {
        this.zzRk = zzefVar;
        this.zzvE = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zznw.zza(this, parcel, i);
    }
}
