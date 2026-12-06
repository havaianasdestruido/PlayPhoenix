package com.google.android.gms.auth.firstparty.shared;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzh implements Parcelable.Creator<LatencyTracker> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(LatencyTracker latencyTracker, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, latencyTracker.mVersion);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, latencyTracker.mName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, latencyTracker.zzapi);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) latencyTracker.parent, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbK */
    public LatencyTracker createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        LatencyTracker latencyTracker = null;
        long j = 0;
        int i = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 2) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 3) {
                j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                latencyTracker = (LatencyTracker) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, LatencyTracker.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new LatencyTracker(i, str, j, latencyTracker);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzdb */
    public LatencyTracker[] newArray(int i) {
        return new LatencyTracker[i];
    }
}
