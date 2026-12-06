package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class zzayy extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzayy> CREATOR = new zzayz();
    private final int mVersionCode;
    private final String zzakE;
    private final String zzbXG;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzayy(int i, String str, String str2) {
        this.mVersionCode = i;
        this.zzakE = str;
        this.zzbXG = str2;
    }

    public String getAccountName() {
        return this.zzakE;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzayz.zza(this, parcel, i);
    }

    public String zzQP() {
        return this.zzbXG;
    }
}
