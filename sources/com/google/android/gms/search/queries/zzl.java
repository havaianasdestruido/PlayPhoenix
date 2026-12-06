package com.google.android.gms.search.queries;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appdatasearch.SuggestSpecification;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.queries.QuerySuggestCall;

/* loaded from: classes.dex */
public class zzl implements Parcelable.Creator<QuerySuggestCall.zzb> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(QuerySuggestCall.zzb zzbVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzbVar.query, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzbVar.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzbVar.zzcqo, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzbVar.zzcqq);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, (Parcelable) zzbVar.zzcqr, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzqv */
    public QuerySuggestCall.zzb createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String[] strArr = null;
        SuggestSpecification suggestSpecification = null;
        int i = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 2) {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 3) {
                strArr = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
            } else if (zzgg == 4) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg != 5) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                suggestSpecification = (SuggestSpecification) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, SuggestSpecification.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new QuerySuggestCall.zzb(str, str2, strArr, i, suggestSpecification);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvC */
    public QuerySuggestCall.zzb[] newArray(int i) {
        return new QuerySuggestCall.zzb[i];
    }
}
