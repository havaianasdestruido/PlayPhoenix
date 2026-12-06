package com.google.android.gms.search.queries;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appdatasearch.QuerySpecification;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.queries.QueryCall;

/* loaded from: classes.dex */
public class zzj implements Parcelable.Creator<QueryCall.zzb> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(QueryCall.zzb zzbVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzbVar.query, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzbVar.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzbVar.zzcqo, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzbVar.start);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzbVar.limit);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, (Parcelable) zzbVar.zzcqh, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzqt */
    public QueryCall.zzb createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String[] strArr = null;
        QuerySpecification querySpecification = null;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 2:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 3:
                    strArr = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
                    break;
                case 4:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 6:
                    querySpecification = (QuerySpecification) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, QuerySpecification.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new QueryCall.zzb(str, str2, strArr, i, i2, querySpecification);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvA */
    public QueryCall.zzb[] newArray(int i) {
        return new QueryCall.zzb[i];
    }
}
