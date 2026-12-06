package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.CaptchaChallenge;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzb implements Parcelable.Creator<AccountNameCheckResponse> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(AccountNameCheckResponse accountNameCheckResponse, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, accountNameCheckResponse.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, accountNameCheckResponse.zzann, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 3, accountNameCheckResponse.zzano, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, accountNameCheckResponse.zzanp, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, (Parcelable) accountNameCheckResponse.zzanq, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaP */
    public AccountNameCheckResponse createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        ArrayList<String> arrayList = null;
        String str2 = null;
        CaptchaChallenge captchaChallenge = null;
        int i = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 2) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 3) {
                arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
            } else if (zzgg == 4) {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 5) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                captchaChallenge = (CaptchaChallenge) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, CaptchaChallenge.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new AccountNameCheckResponse(i, str, arrayList, str2, captchaChallenge);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcg */
    public AccountNameCheckResponse[] newArray(int i) {
        return new AccountNameCheckResponse[i];
    }
}
