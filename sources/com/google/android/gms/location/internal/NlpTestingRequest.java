package com.google.android.gms.location.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;

/* loaded from: classes.dex */
public class NlpTestingRequest extends zza {
    public static final Parcelable.Creator<NlpTestingRequest> CREATOR = new zzs();
    private final long zzbEU;

    public NlpTestingRequest(long j) {
        this.zzbEU = j;
    }

    public long getTriggers() {
        return this.zzbEU;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzs.zza(this, parcel, i);
    }
}
