package com.google.android.gms.auth.firstparty.shared;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzd implements Parcelable.Creator<CaptchaChallenge> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(CaptchaChallenge captchaChallenge, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, captchaChallenge.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, captchaChallenge.zzann, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, captchaChallenge.zzanu, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) captchaChallenge.zzaoW, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbG */
    public CaptchaChallenge createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        int i = 0;
        String str2 = null;
        Bitmap bitmap = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 2) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 3) {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                bitmap = (Bitmap) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Bitmap.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new CaptchaChallenge(i, str, str2, bitmap);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcX */
    public CaptchaChallenge[] newArray(int i) {
        return new CaptchaChallenge[i];
    }
}
