package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.CaptchaChallenge;
import java.util.List;

/* loaded from: classes.dex */
public class AccountNameCheckResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<AccountNameCheckResponse> CREATOR = new zzb();
    final int version;
    String zzann;
    List<String> zzano;
    String zzanp;
    CaptchaChallenge zzanq;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AccountNameCheckResponse(int i, String str, List<String> list, String str2, CaptchaChallenge captchaChallenge) {
        this.version = i;
        this.zzann = str;
        this.zzano = list;
        this.zzanp = str2;
        this.zzanq = captchaChallenge;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }
}
