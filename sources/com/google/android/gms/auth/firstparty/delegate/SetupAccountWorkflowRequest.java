package com.google.android.gms.auth.firstparty.delegate;

import android.accounts.AccountAuthenticatorResponse;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AppDescription;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzac;
import java.util.List;

/* loaded from: classes.dex */
public class SetupAccountWorkflowRequest extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<SetupAccountWorkflowRequest> CREATOR = new zzd();
    public String accountName;
    public final String accountType;
    public List<String> allowedDomains;
    public AccountAuthenticatorResponse amResponse;
    public final AppDescription callingAppDescription;
    public boolean isCreditCardAllowed;
    public boolean isMultiUser;
    public boolean isResolveFrpOnly;
    public boolean isSetupWizard;
    public String loginTemplate;
    public Bundle options;
    public String purchaserGaiaEmail;
    public String purchaserName;
    public boolean suppressBackupOptIn;
    public boolean suppressD2d;
    public boolean suppressDeviceManagement;
    public boolean suppressGoogleServices;
    public boolean useImmersiveMode;
    public final int version;

    public SetupAccountWorkflowRequest(int i, boolean z, boolean z2, List<String> list, Bundle bundle, AppDescription appDescription, boolean z3, String str, AccountAuthenticatorResponse accountAuthenticatorResponse, boolean z4, boolean z5, String str2, String str3, String str4, String str5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.version = i;
        this.isMultiUser = z;
        this.isSetupWizard = z2;
        this.allowedDomains = list;
        this.options = bundle;
        this.callingAppDescription = (AppDescription) zzac.zzC(appDescription);
        this.isCreditCardAllowed = z3;
        this.accountType = str;
        this.amResponse = accountAuthenticatorResponse;
        this.suppressD2d = z4;
        this.useImmersiveMode = z5;
        this.purchaserGaiaEmail = str2;
        this.purchaserName = str3;
        this.accountName = str4;
        this.loginTemplate = str5;
        this.isResolveFrpOnly = z6;
        this.suppressGoogleServices = z7;
        this.suppressDeviceManagement = z8;
        this.suppressBackupOptIn = z9;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }
}
