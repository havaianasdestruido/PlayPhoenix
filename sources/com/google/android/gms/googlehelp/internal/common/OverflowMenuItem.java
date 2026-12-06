package com.google.android.gms.googlehelp.internal.common;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class OverflowMenuItem extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<OverflowMenuItem> CREATOR = new zzf();
    final int mId;
    final Intent mIntent;
    final String zzawO;

    public OverflowMenuItem(int i, String str, Intent intent) {
        this.mId = i;
        this.zzawO = str;
        this.mIntent = intent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }
}
