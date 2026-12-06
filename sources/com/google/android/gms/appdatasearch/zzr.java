package com.google.android.gms.appdatasearch;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzr implements Parcelable.Creator<PIMEUpdate> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(PIMEUpdate pIMEUpdate, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, pIMEUpdate.zzagN, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, pIMEUpdate.zzagO, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, pIMEUpdate.sourceClass);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, pIMEUpdate.sourcePackageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, pIMEUpdate.sourceCorpusHandle, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, pIMEUpdate.inputByUser);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, pIMEUpdate.zzagP, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, pIMEUpdate.score);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, pIMEUpdate.createdTimestamp);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, (Parcelable) pIMEUpdate.account, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzO */
    public PIMEUpdate createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        long j = 0;
        long j2 = 0;
        byte[] bArr = null;
        byte[] bArr2 = null;
        String str = null;
        String str2 = null;
        Bundle bundle = null;
        Account account = null;
        int i = 0;
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    bArr = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, zzdz);
                    break;
                case 2:
                    bArr2 = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, zzdz);
                    break;
                case 3:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 4:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 5:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 6:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 7:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 8:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 9:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 10:
                    j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 11:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Account.CREATOR);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new PIMEUpdate(bArr, bArr2, i, str, str2, z, bundle, j, j2, account);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaS */
    public PIMEUpdate[] newArray(int i) {
        return new PIMEUpdate[i];
    }
}
