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
public class zzd implements Parcelable.Creator<SetupAccountWorkflowRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(SetupAccountWorkflowRequest setupAccountWorkflowRequest, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zzc(parcel, 1, setupAccountWorkflowRequest.version);
        zzc.zza(parcel, 2, setupAccountWorkflowRequest.isMultiUser);
        zzc.zza(parcel, 3, setupAccountWorkflowRequest.isSetupWizard);
        zzc.zzb(parcel, 4, setupAccountWorkflowRequest.allowedDomains, false);
        zzc.zza(parcel, 5, setupAccountWorkflowRequest.options, false);
        zzc.zza(parcel, 6, (Parcelable) setupAccountWorkflowRequest.callingAppDescription, i, false);
        zzc.zza(parcel, 7, setupAccountWorkflowRequest.isCreditCardAllowed);
        zzc.zza(parcel, 8, setupAccountWorkflowRequest.accountType, false);
        zzc.zza(parcel, 9, (Parcelable) setupAccountWorkflowRequest.amResponse, i, false);
        zzc.zza(parcel, 10, setupAccountWorkflowRequest.suppressD2d);
        zzc.zza(parcel, 11, setupAccountWorkflowRequest.useImmersiveMode);
        zzc.zza(parcel, 12, setupAccountWorkflowRequest.purchaserGaiaEmail, false);
        zzc.zza(parcel, 13, setupAccountWorkflowRequest.purchaserName, false);
        zzc.zza(parcel, 14, setupAccountWorkflowRequest.accountName, false);
        zzc.zza(parcel, 15, setupAccountWorkflowRequest.loginTemplate, false);
        zzc.zza(parcel, 16, setupAccountWorkflowRequest.isResolveFrpOnly);
        zzc.zza(parcel, 17, setupAccountWorkflowRequest.suppressGoogleServices);
        zzc.zza(parcel, 18, setupAccountWorkflowRequest.suppressDeviceManagement);
        zzc.zza(parcel, 19, setupAccountWorkflowRequest.suppressBackupOptIn);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbz */
    public SetupAccountWorkflowRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Bundle bundle = new Bundle();
        String str = "null";
        String str2 = str;
        ArrayList<String> arrayList = null;
        AppDescription appDescription = null;
        String str3 = null;
        AccountAuthenticatorResponse accountAuthenticatorResponse = null;
        String str4 = null;
        String str5 = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 3:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 4:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 5:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 6:
                    appDescription = (AppDescription) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AppDescription.CREATOR);
                    break;
                case 7:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 8:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 9:
                    accountAuthenticatorResponse = (AccountAuthenticatorResponse) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AccountAuthenticatorResponse.CREATOR);
                    break;
                case 10:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 11:
                    z5 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 12:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 13:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 14:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 15:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 16:
                    z6 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 17:
                    z7 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 18:
                    z8 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 19:
                    z9 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new SetupAccountWorkflowRequest(i, z, z2, arrayList, bundle, appDescription, z3, str3, accountAuthenticatorResponse, z4, z5, str, str2, str4, str5, z6, z7, z8, z9);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcQ */
    public SetupAccountWorkflowRequest[] newArray(int i) {
        return new SetupAccountWorkflowRequest[i];
    }
}
