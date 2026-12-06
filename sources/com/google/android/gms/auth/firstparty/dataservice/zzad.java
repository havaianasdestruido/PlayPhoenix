package com.google.android.gms.auth.firstparty.dataservice;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.AuthzenBeginTxData;
import com.google.android.gms.auth.ResolutionData;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.firstparty.shared.CaptchaChallenge;
import com.google.android.gms.auth.firstparty.shared.ScopeDetail;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzad implements Parcelable.Creator<TokenResponse> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(TokenResponse tokenResponse, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, tokenResponse.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, tokenResponse.accountName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, tokenResponse.zzann, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, tokenResponse.zzanu, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, tokenResponse.zzaoq, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, tokenResponse.zzanp, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, tokenResponse.zzaor, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, tokenResponse.firstName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, tokenResponse.lastName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, tokenResponse.zzaos);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, tokenResponse.zzaot);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, tokenResponse.zzaou);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, tokenResponse.zzaov);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, (Parcelable) tokenResponse.zzanq, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 15, tokenResponse.zzaow, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, tokenResponse.zzaoc, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, tokenResponse.zzanW, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 19, tokenResponse.zzaox);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 20, tokenResponse.title);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 21, (Parcelable) tokenResponse.zzaoy, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 22, (Parcelable) tokenResponse.account, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 26, tokenResponse.zzaoz, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 27, (Parcelable) tokenResponse.zzaoA, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 28, tokenResponse.zzaoB, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 29, tokenResponse.zzaoo, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 30, (Parcelable) tokenResponse.zzaoC, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 31, (Parcelable) tokenResponse.zzaoD, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbq */
    public TokenResponse createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        ArrayList arrayList = new ArrayList();
        Bundle bundle = new Bundle();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        CaptchaChallenge captchaChallenge = null;
        String str9 = null;
        String str10 = null;
        PostSignInData postSignInData = null;
        Account account = null;
        String str11 = null;
        TokenData tokenData = null;
        String str12 = null;
        ResolutionData resolutionData = null;
        AuthzenBeginTxData authzenBeginTxData = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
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
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 5:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 6:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 7:
                    str6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 8:
                    str7 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 9:
                    str8 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 11:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 12:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 13:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 14:
                    captchaChallenge = (CaptchaChallenge) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, CaptchaChallenge.CREATOR);
                    break;
                case 15:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, ScopeDetail.CREATOR);
                    break;
                case 16:
                    str9 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 17:
                    str10 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 18:
                case 23:
                case 24:
                case 25:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 19:
                    z5 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 20:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 21:
                    postSignInData = (PostSignInData) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PostSignInData.CREATOR);
                    break;
                case 22:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Account.CREATOR);
                    break;
                case 26:
                    str11 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 27:
                    tokenData = (TokenData) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, TokenData.CREATOR);
                    break;
                case 28:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 29:
                    str12 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 30:
                    resolutionData = (ResolutionData) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ResolutionData.CREATOR);
                    break;
                case 31:
                    authzenBeginTxData = (AuthzenBeginTxData) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AuthzenBeginTxData.CREATOR);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new TokenResponse(i, str, str2, str3, str4, str5, str6, str7, str8, z, z2, z3, z4, captchaChallenge, arrayList, str9, str10, z5, i2, postSignInData, account, str11, tokenData, bundle, str12, resolutionData, authzenBeginTxData);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcH */
    public TokenResponse[] newArray(int i) {
        return new TokenResponse[i];
    }
}
