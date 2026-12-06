package com.google.android.gms.feedback;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class ThemeSettings extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<ThemeSettings> CREATOR = new zze();
    int zzbiU;
    int zzbiV;

    public ThemeSettings() {
        this(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ThemeSettings(int i, int i2) {
        this.zzbiU = i;
        this.zzbiV = i2;
    }

    public ThemeSettings setPrimaryColor(int i) {
        this.zzbiV = i;
        return this;
    }

    public ThemeSettings setTheme(int i) {
        this.zzbiU = i;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }
}
