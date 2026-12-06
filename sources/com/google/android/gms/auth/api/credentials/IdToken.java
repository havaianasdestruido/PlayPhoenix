package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzsr;

/* loaded from: classes.dex */
public final class IdToken extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<IdToken> CREATOR = new zze();
    private final String mAccountType;
    final int mVersionCode;
    private final String zzalQ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public IdToken(int i, String str, String str2) {
        zzsr.zzbV(str);
        zzac.zzb(!TextUtils.isEmpty(str2), "id token string cannot be null or empty");
        this.mVersionCode = i;
        this.mAccountType = str;
        this.zzalQ = str2;
    }

    public String getAccountType() {
        return this.mAccountType;
    }

    public String getIdToken() {
        return this.zzalQ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }
}
