package com.google.android.gms.auth.firstparty.shared;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public class PACLConfig extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<PACLConfig> CREATOR = new zzi();
    final int version;
    String zzapj;
    String zzapk;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PACLConfig(int i, String str, String str2) {
        this.version = i;
        this.zzapj = str;
        this.zzapk = str2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof PACLConfig) {
            PACLConfig pACLConfig = (PACLConfig) obj;
            return TextUtils.equals(this.zzapj, pACLConfig.zzapj) && TextUtils.equals(this.zzapk, pACLConfig.zzapk);
        }
        return false;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzapj, this.zzapk);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzi.zza(this, parcel, i);
    }
}
