package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class zzub extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzub> CREATOR = new zzuc();
    private final int zzaqa;

    public zzub(int i) {
        this.zzaqa = i;
    }

    public int getState() {
        return this.zzaqa;
    }

    public String toString() {
        return Integer.toString(this.zzaqa);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzuc.zza(this, parcel, i);
    }
}
