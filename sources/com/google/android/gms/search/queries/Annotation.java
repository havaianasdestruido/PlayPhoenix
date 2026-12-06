package com.google.android.gms.search.queries;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class Annotation extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<Annotation> CREATOR = new zzc();
    public final int annotationType;
    public final byte[] payloadBytes;

    public Annotation(int i, byte[] bArr) {
        this.annotationType = i;
        this.payloadBytes = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }
}
