package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class NativeApiInfo extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<NativeApiInfo> CREATOR = new zzq();
    public final String downloadManagerFilename;
    public final String sharedLibAbsoluteFilename;
    public final String sharedLibExtensionAbsoluteFilename;

    public NativeApiInfo(String str, String str2, String str3) {
        this.sharedLibAbsoluteFilename = str;
        this.sharedLibExtensionAbsoluteFilename = str2;
        this.downloadManagerFilename = str3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzq.zza(this, parcel, i);
    }
}
