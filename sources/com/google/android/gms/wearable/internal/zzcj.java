package com.google.android.gms.wearable.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.internal.zzbv;

/* loaded from: classes.dex */
public class zzcj extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzcj> CREATOR = new zzck();
    public final zzbv cQ;
    final int mVersionCode;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcj(int i, IBinder iBinder) {
        this.mVersionCode = i;
        this.cQ = iBinder != null ? zzbv.zza.zzjx(iBinder) : null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzck.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zzCp() {
        zzbv zzbvVar = this.cQ;
        if (zzbvVar == null) {
            return null;
        }
        return zzbvVar.asBinder();
    }
}
