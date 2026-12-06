package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zzud extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzud> CREATOR = new zzue();
    private final int zzaqb;
    private final int zzaqc;

    public zzud(int i, int i2) {
        this.zzaqb = i;
        this.zzaqc = i2;
    }

    public static String zzdk(int i) {
        return Integer.toString(i);
    }

    public static String zzdl(int i) {
        return Integer.toString(i);
    }

    public int getConnectionState() {
        return this.zzaqb;
    }

    public String toString() {
        String valueOf = String.valueOf(zzdk(this.zzaqb));
        String valueOf2 = String.valueOf(zzdl(this.zzaqc));
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 41 + String.valueOf(valueOf2).length());
        sb.append("ConnectionState = ");
        sb.append(valueOf);
        sb.append(" NetworkMeteredState = ");
        sb.append(valueOf2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzue.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int zzrs() {
        return this.zzaqc;
    }
}
