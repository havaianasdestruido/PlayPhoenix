package com.google.android.gms.googlehelp;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class OfflineSuggestion extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<OfflineSuggestion> CREATOR = new zzg();
    final String zzGK;
    final String zzGg;
    final String zzawO;
    final String zzbyZ;

    public OfflineSuggestion(String str, String str2, String str3, String str4) {
        this.zzGK = str;
        this.zzawO = str2;
        this.zzGg = str4;
        this.zzbyZ = str3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }
}
