package com.google.android.gms.internal;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzeh implements Parcelable.Creator<zzef> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzef zzefVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzefVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzefVar.zzzm);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzefVar.extras, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzefVar.zzzn);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 5, zzefVar.zzzo, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzefVar.zzzp);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzefVar.zzzq);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzefVar.zzzr);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzefVar.zzzs, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, (Parcelable) zzefVar.zzzt, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, (Parcelable) zzefVar.zzzu, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzefVar.zzzv, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zzefVar.zzzw, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, zzefVar.zzzx, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 15, zzefVar.zzzy, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, zzefVar.zzzz, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, zzefVar.zzzA, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, zzefVar.zzzB);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zze */
    public zzef createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Bundle bundle = null;
        ArrayList<String> arrayList = null;
        String str = null;
        zzfs zzfsVar = null;
        Location location = null;
        String str2 = null;
        Bundle bundle2 = null;
        Bundle bundle3 = null;
        ArrayList<String> arrayList2 = null;
        String str3 = null;
        String str4 = null;
        long j = 0;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 3:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 4:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 6:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 7:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 8:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 9:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    zzfsVar = (zzfs) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzfs.CREATOR);
                    break;
                case 11:
                    location = (Location) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Location.CREATOR);
                    break;
                case 12:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 13:
                    bundle2 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 14:
                    bundle3 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 15:
                    arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 16:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 17:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 18:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzef(i, j, bundle, i2, arrayList, z, i3, z2, str, zzfsVar, location, str2, bundle2, bundle3, arrayList2, str3, str4, z3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzz */
    public zzef[] newArray(int i) {
        return new zzef[i];
    }
}
