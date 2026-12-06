package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzac;

/* loaded from: classes.dex */
public final class HintRequest extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<HintRequest> CREATOR = new zzd();
    final int mVersionCode;
    private final String[] zzalH;
    private final boolean zzalK;
    private final String zzalL;
    private final String zzalM;
    private final CredentialPickerConfig zzalN;
    private final boolean zzalO;
    private final boolean zzalP;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HintRequest(int i, CredentialPickerConfig credentialPickerConfig, boolean z, boolean z2, String[] strArr, boolean z3, String str, String str2) {
        this.mVersionCode = i;
        this.zzalN = (CredentialPickerConfig) zzac.zzC(credentialPickerConfig);
        this.zzalO = z;
        this.zzalP = z2;
        this.zzalH = (String[]) zzac.zzC(strArr);
        if (this.mVersionCode < 2) {
            this.zzalK = true;
            this.zzalL = null;
            this.zzalM = null;
            return;
        }
        this.zzalK = z3;
        this.zzalL = str;
        this.zzalM = str2;
    }

    public String[] getAccountTypes() {
        return this.zzalH;
    }

    public CredentialPickerConfig getHintPickerConfig() {
        return this.zzalN;
    }

    public String getIdTokenNonce() {
        return this.zzalM;
    }

    public String getServerClientId() {
        return this.zzalL;
    }

    public boolean isEmailAddressIdentifierSupported() {
        return this.zzalO;
    }

    public boolean isIdTokenRequested() {
        return this.zzalK;
    }

    public boolean isPhoneNumberIdentifierSupported() {
        return this.zzalP;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }
}
