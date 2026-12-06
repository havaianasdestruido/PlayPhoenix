package com.google.android.gms.gcm;

import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* loaded from: classes.dex */
public abstract class Task implements ReflectedParcelable {
    private final Bundle mExtras;
    private final String mTag;
    private final String zzbxM;
    private final boolean zzbxN;
    private final boolean zzbxO;
    private final int zzbxP;
    private final boolean zzbxQ;
    private final boolean zzbxR;
    private final RetryStrategy zzbxS;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public Task(Parcel parcel) {
        Log.e("Task", "Constructing a Task object using a parcel.");
        this.zzbxM = parcel.readString();
        this.mTag = parcel.readString();
        this.zzbxN = parcel.readInt() == 1;
        this.zzbxO = parcel.readInt() == 1;
        this.zzbxP = 2;
        this.zzbxQ = false;
        this.zzbxR = false;
        this.zzbxS = RetryStrategy.PRESET_EXPONENTIAL;
        this.mExtras = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.zzbxM);
        parcel.writeString(this.mTag);
        parcel.writeInt(this.zzbxN ? 1 : 0);
        parcel.writeInt(this.zzbxO ? 1 : 0);
    }
}
