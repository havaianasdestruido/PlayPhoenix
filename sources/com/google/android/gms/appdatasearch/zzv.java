package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzv implements Parcelable.Creator<QuerySpecification> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(QuerySpecification querySpecification, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, querySpecification.wantUris);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 2, querySpecification.wantedTags, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, querySpecification.wantedSections, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, querySpecification.prefixMatch);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, querySpecification.zzagv);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, querySpecification.rankingStrategy);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, querySpecification.semanticSectionNames);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, querySpecification.queryTokenizer);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, querySpecification.prefixMatchAllTokens);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, querySpecification.wantedAnnotationTypes, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzS */
    public QuerySpecification createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        ArrayList<String> arrayList = null;
        ArrayList arrayList2 = null;
        int[] iArr = null;
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        int i2 = 0;
        boolean z3 = false;
        int i3 = 0;
        boolean z4 = true;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 2:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 3:
                    arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Section.CREATOR);
                    break;
                case 4:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 5:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 6:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 7:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 8:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 9:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 10:
                    iArr = com.google.android.gms.common.internal.safeparcel.zzb.zzw(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new QuerySpecification(z, arrayList, arrayList2, z2, i, i2, z3, i3, z4, iArr);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaW */
    public QuerySpecification[] newArray(int i) {
        return new QuerySpecification[i];
    }
}
