package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzab implements Parcelable.Creator<ReauthSettingsResponse> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(ReauthSettingsResponse reauthSettingsResponse, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, reauthSettingsResponse.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, reauthSettingsResponse.status);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) reauthSettingsResponse.password, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) reauthSettingsResponse.pin, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbo */
    public ReauthSettingsResponse createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        PasswordSettings passwordSettings = null;
        PinSettings pinSettings = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 2) {
                i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 3) {
                passwordSettings = (PasswordSettings) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PasswordSettings.CREATOR);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                pinSettings = (PinSettings) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PinSettings.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new ReauthSettingsResponse(i, i2, passwordSettings, pinSettings);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcF */
    public ReauthSettingsResponse[] newArray(int i) {
        return new ReauthSettingsResponse[i];
    }
}
