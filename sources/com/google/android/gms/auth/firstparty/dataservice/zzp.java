package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AccountCredentials;
import com.google.android.gms.auth.firstparty.shared.AppDescription;
import com.google.android.gms.auth.firstparty.shared.CaptchaSolution;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzp implements Parcelable.Creator<GoogleAccountSetupRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GoogleAccountSetupRequest googleAccountSetupRequest, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, googleAccountSetupRequest.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, googleAccountSetupRequest.options, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, googleAccountSetupRequest.zzanR);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, googleAccountSetupRequest.zzanS);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, googleAccountSetupRequest.zzanT);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, googleAccountSetupRequest.firstName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, googleAccountSetupRequest.lastName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, googleAccountSetupRequest.zzanU, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, googleAccountSetupRequest.gender, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, googleAccountSetupRequest.zzanr);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, googleAccountSetupRequest.zzanV);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, googleAccountSetupRequest.zzans);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, googleAccountSetupRequest.zzanW, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, (Parcelable) googleAccountSetupRequest.callingAppDescription, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, (Parcelable) googleAccountSetupRequest.zzant, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, (Parcelable) googleAccountSetupRequest.zzanl, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, googleAccountSetupRequest.phoneNumber, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, googleAccountSetupRequest.zzanX, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbd */
    public GoogleAccountSetupRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Bundle bundle = new Bundle();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        AppDescription appDescription = null;
        AccountCredentials accountCredentials = null;
        CaptchaSolution captchaSolution = null;
        String str6 = null;
        String str7 = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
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
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 4:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 5:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 6:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 7:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 8:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 9:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 11:
                    z5 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 12:
                    z6 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 13:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 14:
                    appDescription = (AppDescription) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AppDescription.CREATOR);
                    break;
                case 15:
                    accountCredentials = (AccountCredentials) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AccountCredentials.CREATOR);
                    break;
                case 16:
                    captchaSolution = (CaptchaSolution) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, CaptchaSolution.CREATOR);
                    break;
                case 17:
                    str6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 18:
                    str7 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GoogleAccountSetupRequest(i, bundle, z, z2, z3, str, str2, str3, str4, z4, z5, z6, str5, appDescription, accountCredentials, captchaSolution, str6, str7);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcu */
    public GoogleAccountSetupRequest[] newArray(int i) {
        return new GoogleAccountSetupRequest[i];
    }
}
