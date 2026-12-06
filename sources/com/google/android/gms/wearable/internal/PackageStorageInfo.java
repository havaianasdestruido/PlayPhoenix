package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class PackageStorageInfo extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PackageStorageInfo> CREATOR = new zzcg();
    public final String label;
    public final String packageName;
    public final long totalSizeBytes;

    public PackageStorageInfo(String str, String str2, long j) {
        this.packageName = str;
        this.label = str2;
        this.totalSizeBytes = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzcg.zza(this, parcel, i);
    }
}
