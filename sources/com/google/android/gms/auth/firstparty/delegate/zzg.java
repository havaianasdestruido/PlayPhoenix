package com.google.android.gms.auth.firstparty.delegate;

import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AppDescription;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

/* loaded from: classes.dex */
public class zzg implements Parcelable.Creator<UpdateCredentialsWorkflowRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(UpdateCredentialsWorkflowRequest updateCredentialsWorkflowRequest, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zzc(parcel, 1, updateCredentialsWorkflowRequest.version);
        zzc.zza(parcel, 2, updateCredentialsWorkflowRequest.accountName, false);
        zzc.zza(parcel, 3, (Parcelable) updateCredentialsWorkflowRequest.callingAppDescription, i, false);
        zzc.zza(parcel, 4, updateCredentialsWorkflowRequest.options, false);
        zzc.zza(parcel, 5, (Parcelable) updateCredentialsWorkflowRequest.account, i, false);
        zzc.zza(parcel, 6, (Parcelable) updateCredentialsWorkflowRequest.amResponse, i, false);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbC */
    public UpdateCredentialsWorkflowRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Bundle bundle = new Bundle();
        String str = null;
        AppDescription appDescription = null;
        Account account = null;
        AccountAuthenticatorResponse accountAuthenticatorResponse = null;
        int i = 0;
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
                    appDescription = (AppDescription) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AppDescription.CREATOR);
                    break;
                case 4:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 5:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Account.CREATOR);
                    break;
                case 6:
                    accountAuthenticatorResponse = (AccountAuthenticatorResponse) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AccountAuthenticatorResponse.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new UpdateCredentialsWorkflowRequest(i, str, appDescription, bundle, account, accountAuthenticatorResponse);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcT */
    public UpdateCredentialsWorkflowRequest[] newArray(int i) {
        return new UpdateCredentialsWorkflowRequest[i];
    }
}
