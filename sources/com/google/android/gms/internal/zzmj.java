package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzmj implements Parcelable.Creator<zzmi> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzmi zzmiVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzmiVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzmiVar.zzNw, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzmiVar.body, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 4, zzmiVar.zzKu, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzmiVar.errorCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 6, zzmiVar.zzKv, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzmiVar.zzRY);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzmiVar.zzRZ);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzmiVar.zzSa);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 10, zzmiVar.zzSb, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zzmiVar.zzKA);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 12, zzmiVar.orientation);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zzmiVar.zzSc, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, zzmiVar.zzSd);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, zzmiVar.zzSe, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, zzmiVar.zzSf);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 19, zzmiVar.zzSg, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 21, zzmiVar.zzSh, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 22, zzmiVar.zzSi);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 23, zzmiVar.zzzU);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 24, zzmiVar.zzRs);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 25, zzmiVar.zzSj);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 26, zzmiVar.zzSk);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 28, (Parcelable) zzmiVar.zzSl, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 29, zzmiVar.zzSm, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 30, zzmiVar.zzSn, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 31, zzmiVar.zzzV);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 32, zzmiVar.zzzW);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 33, (Parcelable) zzmiVar.zzSo, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 34, zzmiVar.zzSp, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 35, zzmiVar.zzSq, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 36, zzmiVar.zzSr);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 37, (Parcelable) zzmiVar.zzSs, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 38, zzmiVar.zzRH);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 39, zzmiVar.zzRI, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 40, zzmiVar.zzKx, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 42, zzmiVar.zzKy);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 43, zzmiVar.zzSt, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 44, (Parcelable) zzmiVar.zzSu, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 45, zzmiVar.zzSv, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 46, zzmiVar.zzSw);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 47, zzmiVar.zzRT);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaa */
    public zzmi[] newArray(int i) {
        return new zzmi[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzo */
    public zzmi createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        String str = null;
        String str2 = null;
        ArrayList<String> arrayList = null;
        ArrayList<String> arrayList2 = null;
        ArrayList<String> arrayList3 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        zzmq zzmqVar = null;
        String str7 = null;
        String str8 = null;
        zzoj zzojVar = null;
        ArrayList<String> arrayList4 = null;
        ArrayList<String> arrayList5 = null;
        zzmk zzmkVar = null;
        String str9 = null;
        ArrayList<String> arrayList6 = null;
        String str10 = null;
        zzom zzomVar = null;
        String str11 = null;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 3:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 4:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 5:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 6:
                    arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 7:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 8:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 9:
                    j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 10:
                    arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 11:
                    j3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 12:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 13:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 14:
                    j4 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 15:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 16:
                case 17:
                case 20:
                case 27:
                case 41:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 18:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 19:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 21:
                    str6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 22:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 23:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 24:
                    z5 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 25:
                    z6 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 26:
                    z7 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 28:
                    zzmqVar = (zzmq) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzmq.CREATOR);
                    break;
                case 29:
                    str7 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 30:
                    str8 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 31:
                    z8 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 32:
                    z9 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 33:
                    zzojVar = (zzoj) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzoj.CREATOR);
                    break;
                case 34:
                    arrayList4 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 35:
                    arrayList5 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 36:
                    z10 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 37:
                    zzmkVar = (zzmk) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzmk.CREATOR);
                    break;
                case 38:
                    z11 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 39:
                    str9 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 40:
                    arrayList6 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 42:
                    z12 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 43:
                    str10 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 44:
                    zzomVar = (zzom) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzom.CREATOR);
                    break;
                case 45:
                    str11 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 46:
                    z13 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 47:
                    z14 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzmi(i, str, str2, arrayList, i2, arrayList2, j, z, j2, arrayList3, j3, i3, str3, j4, str4, z2, str5, str6, z3, z4, z5, z6, z7, zzmqVar, str7, str8, z8, z9, zzojVar, arrayList4, arrayList5, z10, zzmkVar, z11, str9, arrayList6, z12, str10, zzomVar, str11, z13, z14);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }
}
