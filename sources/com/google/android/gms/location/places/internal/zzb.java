package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.location.places.internal.zza;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzb implements Parcelable.Creator<zza> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zza zzaVar, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zza(parcel, 1, zzaVar.zzbFV, false);
        zzc.zza(parcel, 2, zzaVar.zzbFD, false);
        zzc.zza(parcel, 3, zzaVar.zzbEY, false);
        zzc.zzc(parcel, 4, zzaVar.zzbFW, false);
        zzc.zzc(parcel, 5, zzaVar.zzbFX);
        zzc.zza(parcel, 6, zzaVar.zzbFY, false);
        zzc.zzc(parcel, 7, zzaVar.zzbFZ, false);
        zzc.zzc(parcel, 1000, zzaVar.mVersionCode);
        zzc.zza(parcel, 8, zzaVar.zzbGa, false);
        zzc.zzc(parcel, 9, zzaVar.zzbGb, false);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzko */
    public zza createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        ArrayList<Integer> arrayList = null;
        String str2 = null;
        ArrayList arrayList2 = null;
        String str3 = null;
        ArrayList arrayList3 = null;
        String str4 = null;
        ArrayList arrayList4 = null;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg != 1000) {
                switch (zzgg) {
                    case 1:
                        str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    case 2:
                        str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    case 3:
                        arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzD(parcel, zzdz);
                        continue;
                    case 4:
                        arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zza.C0146zza.CREATOR);
                        continue;
                    case 5:
                        i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 6:
                        str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    case 7:
                        arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zza.C0146zza.CREATOR);
                        continue;
                    case 8:
                        str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    case 9:
                        arrayList4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zza.C0146zza.CREATOR);
                        continue;
                    default:
                        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                        continue;
                }
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zza(i, str, arrayList, i2, str2, arrayList2, str3, arrayList3, str4, arrayList4);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoE */
    public zza[] newArray(int i) {
        return new zza[i];
    }
}
