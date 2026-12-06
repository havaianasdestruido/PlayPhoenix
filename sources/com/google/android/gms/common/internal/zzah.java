package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* loaded from: classes.dex */
public class zzah extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzah> CREATOR = new zzai();
    final int mVersionCode;
    @Deprecated
    private final Scope[] zzaRc;
    private final int zzaSI;
    private final int zzaSJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzah(int i, int i2, int i3, Scope[] scopeArr) {
        this.mVersionCode = i;
        this.zzaSI = i2;
        this.zzaSJ = i3;
        this.zzaRc = scopeArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzai.zza(this, parcel, i);
    }

    public int zzAe() {
        return this.zzaSI;
    }

    public int zzAf() {
        return this.zzaSJ;
    }

    @Deprecated
    public Scope[] zzAg() {
        return this.zzaRc;
    }
}
