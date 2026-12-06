package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class zzari extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzari> CREATOR = new zzarj();
    public final String packageName;
    public final int versionCode;
    public final String zzbwY;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzari(int i, String str, String str2) {
        this.versionCode = i;
        this.packageName = str;
        this.zzbwY = str2;
    }

    public zzari(String str, String str2) {
        this(1, str, str2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzarj.zza(this, parcel, i);
    }
}
