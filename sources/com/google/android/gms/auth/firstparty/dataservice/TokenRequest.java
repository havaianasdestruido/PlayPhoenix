package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AppDescription;
import com.google.android.gms.auth.firstparty.shared.CaptchaSolution;
import com.google.android.gms.auth.firstparty.shared.FACLConfig;
import com.google.android.gms.auth.firstparty.shared.PACLConfig;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* loaded from: classes.dex */
public class TokenRequest extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<TokenRequest> CREATOR = new zzac();
    String accountName;
    String accountType;
    AppDescription callingAppDescription;
    Bundle options;
    final int version;
    boolean zzanV;
    CaptchaSolution zzanl;
    boolean zzanr;
    String zzaog;
    FACLConfig zzaoh;
    PACLConfig zzaoi;
    String zzaoj;
    boolean zzaok;
    boolean zzaol;
    int zzaom;
    String zzaon;
    String zzaoo;

    /* loaded from: classes.dex */
    public enum Consent {
        UNKNOWN,
        GRANTED,
        REJECTED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TokenRequest(int i, String str, String str2, Bundle bundle, FACLConfig fACLConfig, PACLConfig pACLConfig, boolean z, boolean z2, String str3, AppDescription appDescription, CaptchaSolution captchaSolution, boolean z3, boolean z4, String str4, int i2, String str5, String str6) {
        this.options = new Bundle();
        this.zzaoj = Consent.UNKNOWN.toString();
        this.zzaok = false;
        this.zzaol = true;
        this.accountType = "com.google";
        this.zzaom = 0;
        this.version = i;
        this.zzaog = str;
        this.accountName = str2;
        this.options = bundle;
        this.zzaoh = fACLConfig;
        this.zzaoi = pACLConfig;
        this.zzanV = z;
        this.zzanr = z2;
        this.zzaoj = str3;
        this.callingAppDescription = appDescription;
        this.zzanl = captchaSolution;
        this.zzaok = z3;
        this.zzaol = z4;
        this.accountType = str4;
        this.zzaom = i2;
        this.zzaon = str5;
        this.zzaoo = str6;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzac.zza(this, parcel, i);
    }
}
