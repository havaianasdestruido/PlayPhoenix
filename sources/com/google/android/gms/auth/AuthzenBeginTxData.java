package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;
import java.util.Arrays;

/* loaded from: classes.dex */
public class AuthzenBeginTxData extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<AuthzenBeginTxData> CREATOR = new zze();
    final int mVersionCode;
    final int zzakI;
    private final byte[] zzakJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AuthzenBeginTxData(int i, int i2, byte[] bArr) {
        this.mVersionCode = i;
        this.zzakI = i2;
        this.zzakJ = bArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AuthzenBeginTxData) {
            AuthzenBeginTxData authzenBeginTxData = (AuthzenBeginTxData) obj;
            return this.zzakI == authzenBeginTxData.zzqp() && Arrays.equals(this.zzakJ, authzenBeginTxData.zzqq());
        }
        return false;
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.zzakI), this.zzakJ);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }

    public int zzqp() {
        return this.zzakI;
    }

    public byte[] zzqq() {
        return this.zzakJ;
    }
}
