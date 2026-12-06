package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.dataservice.TokenRequest;
import com.google.android.gms.auth.firstparty.shared.AppDescription;
import com.google.android.gms.auth.firstparty.shared.CaptchaSolution;
import com.google.android.gms.auth.firstparty.shared.FACLConfig;
import com.google.android.gms.auth.firstparty.shared.PACLConfig;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzac implements Parcelable.Creator<TokenRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(TokenRequest tokenRequest, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, tokenRequest.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, tokenRequest.zzaog, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, tokenRequest.accountName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, tokenRequest.options, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, (Parcelable) tokenRequest.zzaoh, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, (Parcelable) tokenRequest.zzaoi, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, tokenRequest.zzanV);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, tokenRequest.zzanr);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, tokenRequest.zzaoj, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, (Parcelable) tokenRequest.callingAppDescription, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, (Parcelable) tokenRequest.zzanl, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, tokenRequest.zzaok);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, tokenRequest.zzaol);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, tokenRequest.accountType, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 16, tokenRequest.zzaom);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, tokenRequest.zzaon, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, tokenRequest.zzaoo, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbp */
    public TokenRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Bundle bundle = new Bundle();
        String consent = TokenRequest.Consent.UNKNOWN.toString();
        String str = null;
        String str2 = null;
        FACLConfig fACLConfig = null;
        PACLConfig pACLConfig = null;
        AppDescription appDescription = null;
        CaptchaSolution captchaSolution = null;
        String str3 = null;
        String str4 = null;
        String str5 = "com.google";
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = true;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 3:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 4:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 5:
                    fACLConfig = (FACLConfig) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, FACLConfig.CREATOR);
                    break;
                case 6:
                    pACLConfig = (PACLConfig) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PACLConfig.CREATOR);
                    break;
                case 7:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 8:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 9:
                    consent = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    appDescription = (AppDescription) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AppDescription.CREATOR);
                    break;
                case 11:
                    captchaSolution = (CaptchaSolution) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, CaptchaSolution.CREATOR);
                    break;
                case 12:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 13:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 14:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 15:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 16:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 17:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 18:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new TokenRequest(i, str, str2, bundle, fACLConfig, pACLConfig, z, z2, consent, appDescription, captchaSolution, z3, z4, str5, i2, str3, str4);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcG */
    public TokenRequest[] newArray(int i) {
        return new TokenRequest[i];
    }
}
