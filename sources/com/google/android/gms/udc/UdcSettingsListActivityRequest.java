package com.google.android.gms.udc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* loaded from: classes.dex */
public class UdcSettingsListActivityRequest extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<UdcSettingsListActivityRequest> CREATOR = new zzn();
    private final String zzacR;
    private final boolean zzcFu;

    public UdcSettingsListActivityRequest(String str, boolean z) {
        this.zzacR = str;
        this.zzcFu = z;
    }

    public String getUserId() {
        return this.zzacR;
    }

    public boolean shouldReportChanges() {
        return this.zzcFu;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzn.zza(this, parcel, i);
    }
}
