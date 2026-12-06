package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzp implements Parcelable.Creator<GlobalSearchQuerySpecification> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GlobalSearchQuerySpecification globalSearchQuerySpecification, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable[]) globalSearchQuerySpecification.zzagt, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, globalSearchQuerySpecification.scoringVerbosityLevel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable[]) globalSearchQuerySpecification.zzagu, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, globalSearchQuerySpecification.zzagv);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, globalSearchQuerySpecification.rankingStrategy);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, globalSearchQuerySpecification.queryTokenizer);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, globalSearchQuerySpecification.context, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, globalSearchQuerySpecification.returnPerCorpusResults);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, globalSearchQuerySpecification.experimentOverrideConfig, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, globalSearchQuerySpecification.prefixMatch);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, globalSearchQuerySpecification.prefixMatchAllTokens);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, globalSearchQuerySpecification.useSectionRestricts);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, globalSearchQuerySpecification.wantedAnnotationTypes, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzM */
    public GlobalSearchQuerySpecification createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        CorpusId[] corpusIdArr = null;
        CorpusScoringInfo[] corpusScoringInfoArr = null;
        String str = null;
        byte[] bArr = null;
        int[] iArr = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    corpusIdArr = (CorpusId[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, CorpusId.CREATOR);
                    break;
                case 2:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 3:
                    corpusScoringInfoArr = (CorpusScoringInfo[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, CorpusScoringInfo.CREATOR);
                    break;
                case 4:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 6:
                    i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 7:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 8:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 9:
                    bArr = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, zzdz);
                    break;
                case 10:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 11:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 12:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 13:
                    iArr = com.google.android.gms.common.internal.safeparcel.zzb.zzw(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GlobalSearchQuerySpecification(corpusIdArr, i, corpusScoringInfoArr, i2, i3, i4, str, z, bArr, z2, z3, z4, iArr);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaQ */
    public GlobalSearchQuerySpecification[] newArray(int i) {
        return new GlobalSearchQuerySpecification[i];
    }
}
