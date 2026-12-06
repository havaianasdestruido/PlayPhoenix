package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class zzuk extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzuk> CREATOR = new zzul();
    private final int zzaqg;

    public zzuk(int i) {
        this.zzaqg = i;
    }

    public int getScreenState() {
        return this.zzaqg;
    }

    public String toString() {
        int i = this.zzaqg;
        return i == 1 ? "ScreenState: SCREEN_OFF" : i == 2 ? "ScreenState: SCREEN_ON" : "ScreenState: UNKNOWN";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzul.zza(this, parcel, i);
    }
}
