package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.zzcfc;

/* loaded from: classes.dex */
public class zzch extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzch> CREATOR = new zzci();
    private final zzcfc.zzb zzrs;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzch(byte[] bArr) {
        zzcfc.zzb zzbVar;
        try {
            zzbVar = zzcfc.zzb.zzaq(bArr);
        } catch (zzcgf e) {
            Log.e("InterestRecordStub", "Could not deserialize interest bytes.", e);
            zzbVar = null;
        }
        this.zzrs = zzbVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzci.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] zzbp() {
        return zzcgg.zzf(this.zzrs);
    }
}
