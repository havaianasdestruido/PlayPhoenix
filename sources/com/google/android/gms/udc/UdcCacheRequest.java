package com.google.android.gms.udc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import java.util.Arrays;

/* loaded from: classes.dex */
public class UdcCacheRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<UdcCacheRequest> CREATOR = new zzi();
    private final int[] zzcFm;

    public UdcCacheRequest(int[] iArr) {
        this.zzcFm = iArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof UdcCacheRequest)) {
            return Arrays.equals(this.zzcFm, ((UdcCacheRequest) obj).zzcFm);
        }
        return false;
    }

    public int[] getSettingId() {
        return this.zzcFm;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzcFm);
    }

    public String toString() {
        return zzaa.zzB(this).zzh("SettingId", Arrays.toString(this.zzcFm)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzi.zza(this, parcel, i);
    }
}
