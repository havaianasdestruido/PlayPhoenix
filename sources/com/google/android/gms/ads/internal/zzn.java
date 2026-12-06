package com.google.android.gms.ads.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.zzlz;

@zzlz
/* loaded from: classes.dex */
public final class zzn extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzn> CREATOR = new zzo();
    public final boolean zzud;
    public final boolean zzue;
    public final String zzuf;
    public final boolean zzug;
    public final float zzuh;
    public final int zzui;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzn(boolean z, boolean z2, String str, boolean z3, float f, int i) {
        this.zzud = z;
        this.zzue = z2;
        this.zzuf = str;
        this.zzug = z3;
        this.zzuh = f;
        this.zzui = i;
    }

    public zzn(boolean z, boolean z2, boolean z3, float f, int i) {
        this(z, z2, null, z3, f, i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzo.zza(this, parcel, i);
    }
}
