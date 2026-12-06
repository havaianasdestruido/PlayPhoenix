package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzw implements Parcelable.Creator<RegisterCorpusIMEInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(RegisterCorpusIMEInfo registerCorpusIMEInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, registerCorpusIMEInfo.sourceClass);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, registerCorpusIMEInfo.sectionNames, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, registerCorpusIMEInfo.userInputTag, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, registerCorpusIMEInfo.userInputSectionName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, registerCorpusIMEInfo.toAddressesSectionName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, registerCorpusIMEInfo.userInputSectionValues, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzT */
    public RegisterCorpusIMEInfo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String[] strArr = null;
        String str = null;
        String str2 = null;
        String[] strArr2 = null;
        String str3 = null;
        int i = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 2) {
                strArr = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
            } else if (zzgg == 3) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 4) {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 6) {
                str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 7) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                strArr2 = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new RegisterCorpusIMEInfo(i, strArr, str, str2, strArr2, str3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaX */
    public RegisterCorpusIMEInfo[] newArray(int i) {
        return new RegisterCorpusIMEInfo[i];
    }
}
