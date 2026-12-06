package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class StorageStats extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<StorageStats> CREATOR = new zzae();
    public final long allServicesDiskUsageBytes;
    public final long otherReclaimableBytes;
    public final RegisteredPackageInfo[] packageStats;
    public final long searchDiskUsageBytes;

    public StorageStats(RegisteredPackageInfo[] registeredPackageInfoArr, long j, long j2, long j3) {
        this.packageStats = registeredPackageInfoArr;
        this.otherReclaimableBytes = j;
        this.searchDiskUsageBytes = j2;
        this.allServicesDiskUsageBytes = j3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzae.zza(this, parcel, i);
    }
}
