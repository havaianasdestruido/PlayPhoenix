package com.google.android.gms.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzmg implements Parcelable.Creator<zzmf> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzmf zzmfVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzmfVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzmfVar.zzRj, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzmfVar.zzRk, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzmfVar.zzvK, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzmfVar.zzvE, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, (Parcelable) zzmfVar.applicationInfo, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, (Parcelable) zzmfVar.zzRl, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzmfVar.zzRm, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzmfVar.zzRn, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzmfVar.zzRo, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, (Parcelable) zzmfVar.zzvG, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzmfVar.zzRp, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 13, zzmfVar.zzRq);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 14, zzmfVar.zzwd, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, zzmfVar.zzRr, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, zzmfVar.zzRs);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 18, zzmfVar.zzRt);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 19, zzmfVar.zzRu);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 20, zzmfVar.zzxD);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 21, zzmfVar.zzRv, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 25, zzmfVar.zzRw);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 26, zzmfVar.zzRx, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 27, zzmfVar.zzRy, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 28, zzmfVar.zzvD, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 29, (Parcelable) zzmfVar.zzvY, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 30, zzmfVar.zzRz, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 31, zzmfVar.zzRA);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 32, (Parcelable) zzmfVar.zzRB, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 33, zzmfVar.zzRC, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 34, zzmfVar.zzRD);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 35, zzmfVar.zzRE);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 36, zzmfVar.zzRF);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 37, zzmfVar.zzRG);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 38, zzmfVar.zzRH);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 39, zzmfVar.zzRI, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 40, zzmfVar.zzRJ);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 41, zzmfVar.zzRK, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 42, zzmfVar.zzKy);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 43, zzmfVar.zzRL);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 44, zzmfVar.zzRM, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 45, zzmfVar.zzRN, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 46, (Parcelable) zzmfVar.zzwa, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 47, zzmfVar.zzRO);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 48, zzmfVar.zzRP, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 49, zzmfVar.zzRQ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 50, zzmfVar.zzRR, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 51, zzmfVar.zzRS, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 52, zzmfVar.zzRT);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzZ */
    public zzmf[] newArray(int i) {
        return new zzmf[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzn */
    public zzmf createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        long j = 0;
        long j2 = 0;
        Bundle bundle = null;
        zzef zzefVar = null;
        zzej zzejVar = null;
        String str = null;
        ApplicationInfo applicationInfo = null;
        PackageInfo packageInfo = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        zzqc zzqcVar = null;
        Bundle bundle2 = null;
        ArrayList<String> arrayList = null;
        Bundle bundle3 = null;
        String str5 = null;
        String str6 = null;
        ArrayList<String> arrayList2 = null;
        String str7 = null;
        zzgx zzgxVar = null;
        ArrayList<String> arrayList3 = null;
        zzmm zzmmVar = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        Bundle bundle4 = null;
        String str11 = null;
        zzff zzffVar = null;
        Bundle bundle5 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        int i7 = 0;
        boolean z6 = false;
        boolean z7 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 3:
                    zzefVar = (zzef) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzef.CREATOR);
                    break;
                case 4:
                    zzejVar = (zzej) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzej.CREATOR);
                    break;
                case 5:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 6:
                    applicationInfo = (ApplicationInfo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ApplicationInfo.CREATOR);
                    break;
                case 7:
                    packageInfo = (PackageInfo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PackageInfo.CREATOR);
                    break;
                case 8:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 9:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 11:
                    zzqcVar = (zzqc) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzqc.CREATOR);
                    break;
                case 12:
                    bundle2 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 13:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 14:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 15:
                    bundle3 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 16:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 17:
                case 22:
                case 23:
                case 24:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 18:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 19:
                    i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 20:
                    f = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
                    break;
                case 21:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 25:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 26:
                    str6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 27:
                    arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 28:
                    str7 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 29:
                    zzgxVar = (zzgx) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzgx.CREATOR);
                    break;
                case 30:
                    arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 31:
                    j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 32:
                    zzmmVar = (zzmm) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzmm.CREATOR);
                    break;
                case 33:
                    str8 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 34:
                    f2 = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
                    break;
                case 35:
                    i5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 36:
                    i6 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 37:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 38:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 39:
                    str9 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 40:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 41:
                    str10 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 42:
                    z5 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 43:
                    i7 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 44:
                    bundle4 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 45:
                    str11 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 46:
                    zzffVar = (zzff) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzff.CREATOR);
                    break;
                case 47:
                    z6 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 48:
                    bundle5 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 49:
                    str12 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 50:
                    str13 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 51:
                    str14 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 52:
                    z7 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzmf(i, bundle, zzefVar, zzejVar, str, applicationInfo, packageInfo, str2, str3, str4, zzqcVar, bundle2, i2, arrayList, bundle3, z, i3, i4, f, str5, j, str6, arrayList2, str7, zzgxVar, arrayList3, j2, zzmmVar, str8, f2, z2, i5, i6, z3, z4, str9, str10, z5, i7, bundle4, str11, zzffVar, z6, bundle5, str12, str13, str14, z7);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }
}
