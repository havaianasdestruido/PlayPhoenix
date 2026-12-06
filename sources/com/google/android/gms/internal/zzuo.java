package com.google.android.gms.internal;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.location.ActivityRecognitionResult;

/* loaded from: classes.dex */
public class zzuo implements Parcelable.Creator<zzum> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzum zzumVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzumVar.getActivityRecognitionResult(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzumVar.zzru(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzumVar.zzrv(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, (Parcelable) zzumVar.getLocation(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, (Parcelable) zzumVar.zzrw(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, (Parcelable) zzumVar.zzrx(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable) zzumVar.zzry(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, (Parcelable) zzumVar.zzrz(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, (Parcelable) zzumVar.zzrA(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, (Parcelable) zzumVar.zzrB(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbX */
    public zzum createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        ActivityRecognitionResult activityRecognitionResult = null;
        zztz zztzVar = null;
        zzub zzubVar = null;
        Location location = null;
        zzud zzudVar = null;
        DataHolder dataHolder = null;
        zzui zzuiVar = null;
        zzuk zzukVar = null;
        zzuv zzuvVar = null;
        zzus zzusVar = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    activityRecognitionResult = (ActivityRecognitionResult) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ActivityRecognitionResult.CREATOR);
                    break;
                case 3:
                    zztzVar = (zztz) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zztz.CREATOR);
                    break;
                case 4:
                    zzubVar = (zzub) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzub.CREATOR);
                    break;
                case 5:
                    location = (Location) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Location.CREATOR);
                    break;
                case 6:
                    zzudVar = (zzud) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzud.CREATOR);
                    break;
                case 7:
                    dataHolder = (DataHolder) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, DataHolder.CREATOR);
                    break;
                case 8:
                    zzuiVar = (zzui) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzui.CREATOR);
                    break;
                case 9:
                    zzukVar = (zzuk) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzuk.CREATOR);
                    break;
                case 10:
                    zzuvVar = (zzuv) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzuv.CREATOR);
                    break;
                case 11:
                    zzusVar = (zzus) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzus.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzum(activityRecognitionResult, zztzVar, zzubVar, location, zzudVar, dataHolder, zzuiVar, zzukVar, zzuvVar, zzusVar);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzdr */
    public zzum[] newArray(int i) {
        return new zzum[i];
    }
}
