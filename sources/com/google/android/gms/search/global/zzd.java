package com.google.android.gms.search.global;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.global.GetGlobalSearchSourcesCall;

/* loaded from: classes.dex */
public class zzd implements Parcelable.Creator<GetGlobalSearchSourcesCall.GlobalSearchSource> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GetGlobalSearchSourcesCall.GlobalSearchSource globalSearchSource, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, globalSearchSource.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, globalSearchSource.labelId);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, globalSearchSource.settingsDescriptionId);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, globalSearchSource.iconId);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, globalSearchSource.defaultIntentAction, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, globalSearchSource.defaultIntentData, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, globalSearchSource.defaultIntentActivity, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable[]) globalSearchSource.corpora, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, globalSearchSource.enabled);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, globalSearchSource.sourceName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpV */
    public GetGlobalSearchSourcesCall.GlobalSearchSource createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        GetGlobalSearchSourcesCall.CorpusInfo[] corpusInfoArr = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 2:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 3:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 4:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 6:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 7:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 8:
                    corpusInfoArr = (GetGlobalSearchSourcesCall.CorpusInfo[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, GetGlobalSearchSourcesCall.CorpusInfo.CREATOR);
                    break;
                case 9:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 10:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GetGlobalSearchSourcesCall.GlobalSearchSource(str, str2, i, i2, i3, str3, str4, str5, corpusInfoArr, z);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvc */
    public GetGlobalSearchSourcesCall.GlobalSearchSource[] newArray(int i) {
        return new GetGlobalSearchSourcesCall.GlobalSearchSource[i];
    }
}
