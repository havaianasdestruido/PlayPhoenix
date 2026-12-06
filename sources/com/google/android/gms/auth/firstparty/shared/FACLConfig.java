package com.google.android.gms.auth.firstparty.shared;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public class FACLConfig extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<FACLConfig> CREATOR = new zzf();
    final int version;
    boolean zzaoY;
    String zzaoZ;
    boolean zzapa;
    boolean zzapb;
    boolean zzapc;
    boolean zzapd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FACLConfig(int i, boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.version = i;
        this.zzaoY = z;
        this.zzaoZ = str;
        this.zzapa = z2;
        this.zzapb = z3;
        this.zzapc = z4;
        this.zzapd = z5;
    }

    public boolean equals(Object obj) {
        if (obj instanceof FACLConfig) {
            FACLConfig fACLConfig = (FACLConfig) obj;
            return this.zzaoY == fACLConfig.zzaoY && TextUtils.equals(this.zzaoZ, fACLConfig.zzaoZ) && this.zzapa == fACLConfig.zzapa && this.zzapb == fACLConfig.zzapb && this.zzapc == fACLConfig.zzapc && this.zzapd == fACLConfig.zzapd;
        }
        return false;
    }

    public int hashCode() {
        return zzaa.hashCode(Boolean.valueOf(this.zzaoY), this.zzaoZ, Boolean.valueOf(this.zzapa), Boolean.valueOf(this.zzapb), Boolean.valueOf(this.zzapc), Boolean.valueOf(this.zzapd));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }
}
