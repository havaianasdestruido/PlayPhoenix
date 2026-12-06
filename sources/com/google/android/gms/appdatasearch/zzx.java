package com.google.android.gms.appdatasearch;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzx implements Parcelable.Creator<RegisterCorpusInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(RegisterCorpusInfo registerCorpusInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, registerCorpusInfo.name, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, registerCorpusInfo.version, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) registerCorpusInfo.contentProviderUri, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable[]) registerCorpusInfo.sections, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, (Parcelable) registerCorpusInfo.globalSearchConfig, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, registerCorpusInfo.trimmable);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, (Parcelable) registerCorpusInfo.account, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, (Parcelable) registerCorpusInfo.imeConfig, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, registerCorpusInfo.schemaOrgType, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, registerCorpusInfo.semanticallySearchable);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 13, registerCorpusInfo.documentMaxAgeSecs);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzU */
    public RegisterCorpusInfo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        Uri uri = null;
        RegisterSectionInfo[] registerSectionInfoArr = null;
        GlobalSearchCorpusConfig globalSearchCorpusConfig = null;
        Account account = null;
        RegisterCorpusIMEInfo registerCorpusIMEInfo = null;
        String str2 = null;
        String str3 = "0";
        boolean z = true;
        boolean z2 = false;
        int i = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 2:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 3:
                    uri = (Uri) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Uri.CREATOR);
                    break;
                case 4:
                    registerSectionInfoArr = (RegisterSectionInfo[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, RegisterSectionInfo.CREATOR);
                    break;
                case 5:
                case 6:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 7:
                    globalSearchCorpusConfig = (GlobalSearchCorpusConfig) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, GlobalSearchCorpusConfig.CREATOR);
                    break;
                case 8:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 9:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Account.CREATOR);
                    break;
                case 10:
                    registerCorpusIMEInfo = (RegisterCorpusIMEInfo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, RegisterCorpusIMEInfo.CREATOR);
                    break;
                case 11:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 12:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 13:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new RegisterCorpusInfo(str, str3, uri, registerSectionInfoArr, globalSearchCorpusConfig, z, account, registerCorpusIMEInfo, str2, z2, i);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaY */
    public RegisterCorpusInfo[] newArray(int i) {
        return new RegisterCorpusInfo[i];
    }
}
