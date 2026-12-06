package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzd implements Parcelable.Creator<HintRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(HintRequest hintRequest, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) hintRequest.getHintPickerConfig(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, hintRequest.isEmailAddressIdentifierSupported());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, hintRequest.isPhoneNumberIdentifierSupported());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, hintRequest.getAccountTypes(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, hintRequest.isIdTokenRequested());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, hintRequest.getServerClientId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, hintRequest.getIdTokenNonce(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, hintRequest.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaA */
    public HintRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        CredentialPickerConfig credentialPickerConfig = null;
        String[] strArr = null;
        String str = null;
        String str2 = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg != 1000) {
                switch (zzgg) {
                    case 1:
                        credentialPickerConfig = (CredentialPickerConfig) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, CredentialPickerConfig.CREATOR);
                        continue;
                    case 2:
                        z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                        continue;
                    case 3:
                        z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                        continue;
                    case 4:
                        strArr = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
                        continue;
                    case 5:
                        z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                        continue;
                    case 6:
                        str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    case 7:
                        str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    default:
                        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                        continue;
                }
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new HintRequest(i, credentialPickerConfig, z, z2, strArr, z3, str, str2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbQ */
    public HintRequest[] newArray(int i) {
        return new HintRequest[i];
    }
}
