package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class zzacy extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzacy> CREATOR = new zzacz();
    public final String zzaWA;
    public zzada zzaWB;
    public final long zzaWC;

    public zzacy(String str, long j, zzada zzadaVar) {
        this(com.google.android.gms.common.internal.zzac.zzdc(str), (zzada) com.google.android.gms.common.internal.zzac.zzC(zzadaVar), j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzacy(String str, zzada zzadaVar, long j) {
        this.zzaWA = str;
        this.zzaWB = zzadaVar;
        this.zzaWC = j;
    }

    public static zzacy zza(String str, long j, zzada zzadaVar) {
        return new zzacy(str, j, zzadaVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzacy) {
            zzacy zzacyVar = (zzacy) obj;
            return TextUtils.equals(this.zzaWA, zzacyVar.zzaWA) && this.zzaWC == zzacyVar.zzaWC;
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(this.zzaWA, Long.valueOf(this.zzaWC));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzacz.zza(this, parcel, i);
    }
}
