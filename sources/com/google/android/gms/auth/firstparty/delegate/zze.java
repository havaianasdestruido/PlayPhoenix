package com.google.android.gms.auth.firstparty.delegate;

import android.accounts.AccountAuthenticatorResponse;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AppDescription;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zze implements Parcelable.Creator<StartAddAccountSessionWorkflowRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(StartAddAccountSessionWorkflowRequest startAddAccountSessionWorkflowRequest, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zzc(parcel, 1, startAddAccountSessionWorkflowRequest.version);
        zzc.zzb(parcel, 2, startAddAccountSessionWorkflowRequest.getAllowedDomains(), false);
        zzc.zza(parcel, 3, startAddAccountSessionWorkflowRequest.getOptions(), false);
        zzc.zza(parcel, 4, (Parcelable) startAddAccountSessionWorkflowRequest.getCallingAppDescription(), i, false);
        zzc.zza(parcel, 5, startAddAccountSessionWorkflowRequest.getAccountType(), false);
        zzc.zza(parcel, 6, (Parcelable) startAddAccountSessionWorkflowRequest.getAmResponse(), i, false);
        zzc.zza(parcel, 7, startAddAccountSessionWorkflowRequest.isSetupWizard());
        zzc.zza(parcel, 8, startAddAccountSessionWorkflowRequest.useImmersiveMode());
        zzc.zza(parcel, 9, startAddAccountSessionWorkflowRequest.getPurchaserGaiaEmail(), false);
        zzc.zza(parcel, 10, startAddAccountSessionWorkflowRequest.getPurchaserName(), false);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbA */
    public StartAddAccountSessionWorkflowRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Bundle bundle = new Bundle();
        String str = "null";
        String str2 = str;
        ArrayList<String> arrayList = null;
        AppDescription appDescription = null;
        String str3 = null;
        AccountAuthenticatorResponse accountAuthenticatorResponse = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 3:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 4:
                    appDescription = (AppDescription) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AppDescription.CREATOR);
                    break;
                case 5:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 6:
                    accountAuthenticatorResponse = (AccountAuthenticatorResponse) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AccountAuthenticatorResponse.CREATOR);
                    break;
                case 7:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 8:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 9:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new StartAddAccountSessionWorkflowRequest(i, arrayList, bundle, appDescription, str3, accountAuthenticatorResponse, z, z2, str, str2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcR */
    public StartAddAccountSessionWorkflowRequest[] newArray(int i) {
        return new StartAddAccountSessionWorkflowRequest[i];
    }
}
