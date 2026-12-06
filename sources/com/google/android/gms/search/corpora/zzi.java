package com.google.android.gms.search.corpora;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appdatasearch.RegisterCorpusInfo;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.corpora.RegisterCorpusInfoCall;

/* loaded from: classes.dex */
public class zzi implements Parcelable.Creator<RegisterCorpusInfoCall.zza> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(RegisterCorpusInfoCall.zza zzaVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzaVar.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzaVar.corpusName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzaVar.zzcpL, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpO */
    public RegisterCorpusInfoCall.zza createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        RegisterCorpusInfo registerCorpusInfo = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 2) {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 3) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                registerCorpusInfo = (RegisterCorpusInfo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, RegisterCorpusInfo.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new RegisterCorpusInfoCall.zza(str, str2, registerCorpusInfo);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzuV */
    public RegisterCorpusInfoCall.zza[] newArray(int i) {
        return new RegisterCorpusInfoCall.zza[i];
    }
}
