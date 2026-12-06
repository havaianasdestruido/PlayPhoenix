package com.google.android.gms.auth.firstparty.shared;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CaptchaChallenge extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<CaptchaChallenge> CREATOR = new zzd();
    final int version;
    String zzann;
    String zzanu;
    Bitmap zzaoW;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CaptchaChallenge(int i, String str, String str2, Bitmap bitmap) {
        this.version = i;
        this.zzann = str;
        this.zzanu = str2;
        this.zzaoW = bitmap;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }
}
