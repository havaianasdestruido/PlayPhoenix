package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.MessageEvent;

/* loaded from: classes.dex */
public class zzbz extends com.google.android.gms.common.internal.safeparcel.zza implements MessageEvent {
    public static final Parcelable.Creator<zzbz> CREATOR = new zzca();
    private final String mPath;
    private final int zzaYs;
    private final String zzacE;
    private final byte[] zzbvA;

    public zzbz(int i, String str, byte[] bArr, String str2) {
        this.zzaYs = i;
        this.mPath = str;
        this.zzbvA = bArr;
        this.zzacE = str2;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public byte[] getData() {
        return this.zzbvA;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public String getPath() {
        return this.mPath;
    }

    public int getRequestId() {
        return this.zzaYs;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public String getSourceNodeId() {
        return this.zzacE;
    }

    public String toString() {
        int i = this.zzaYs;
        String str = this.mPath;
        byte[] bArr = this.zzbvA;
        String valueOf = String.valueOf(bArr == null ? "null" : Integer.valueOf(bArr.length));
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 43 + String.valueOf(valueOf).length());
        sb.append("MessageEventParcelable[");
        sb.append(i);
        sb.append(",");
        sb.append(str);
        sb.append(", size=");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzca.zza(this, parcel, i);
    }
}
