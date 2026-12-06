package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzi implements Parcelable.Creator<FloorChangeEvent> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(FloorChangeEvent floorChangeEvent, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, floorChangeEvent.getType());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, floorChangeEvent.getConfidence());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, floorChangeEvent.getStartTimeMillis());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, floorChangeEvent.getEndTimeMillis());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, floorChangeEvent.getStartElapsedRealtimeMillis());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, floorChangeEvent.getEndElapsedRealtimeMillis());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, floorChangeEvent.getElevationChange());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzjK */
    public FloorChangeEvent createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        int i = 0;
        int i2 = 0;
        float f = 0.0f;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 3:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 4:
                    j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 5:
                    j3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 6:
                    j4 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 7:
                    f = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new FloorChangeEvent(i, i2, j, j2, j3, j4, f);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zznP */
    public FloorChangeEvent[] newArray(int i) {
        return new FloorChangeEvent[i];
    }
}
