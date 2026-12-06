package com.google.android.gms.feedback;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class LogOptions extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<LogOptions> CREATOR = new zzd();
    public boolean mIncludeRadioLogs;
    public String mLogFilter;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LogOptions(String str, boolean z) {
        this.mLogFilter = str;
        this.mIncludeRadioLogs = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }
}
