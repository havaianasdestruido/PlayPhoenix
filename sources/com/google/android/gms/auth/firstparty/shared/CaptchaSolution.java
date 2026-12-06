package com.google.android.gms.auth.firstparty.shared;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CaptchaSolution extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<CaptchaSolution> CREATOR = new zze();
    final int version;
    String zzanu;
    String zzaoX;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CaptchaSolution(int i, String str, String str2) {
        this.version = i;
        this.zzanu = str;
        this.zzaoX = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }
}
