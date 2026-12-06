package com.google.android.gms.internal;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
public final class zzef extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzef> CREATOR = new zzeh();
    public final Bundle extras;
    public final int versionCode;
    public final String zzzA;
    public final boolean zzzB;
    public final long zzzm;
    public final int zzzn;
    public final List<String> zzzo;
    public final boolean zzzp;
    public final int zzzq;
    public final boolean zzzr;
    public final String zzzs;
    public final zzfs zzzt;
    public final Location zzzu;
    public final String zzzv;
    public final Bundle zzzw;
    public final Bundle zzzx;
    public final List<String> zzzy;
    public final String zzzz;

    public zzef(int i, long j, Bundle bundle, int i2, List<String> list, boolean z, int i3, boolean z2, String str, zzfs zzfsVar, Location location, String str2, Bundle bundle2, Bundle bundle3, List<String> list2, String str3, String str4, boolean z3) {
        this.versionCode = i;
        this.zzzm = j;
        this.extras = bundle == null ? new Bundle() : bundle;
        this.zzzn = i2;
        this.zzzo = list;
        this.zzzp = z;
        this.zzzq = i3;
        this.zzzr = z2;
        this.zzzs = str;
        this.zzzt = zzfsVar;
        this.zzzu = location;
        this.zzzv = str2;
        this.zzzw = bundle2 == null ? new Bundle() : bundle2;
        this.zzzx = bundle3;
        this.zzzy = list2;
        this.zzzz = str3;
        this.zzzA = str4;
        this.zzzB = z3;
    }

    public static void zzi(zzef zzefVar) {
        zzefVar.zzzw.putBundle("com.google.ads.mediation.admob.AdMobAdapter", zzefVar.extras);
    }

    public boolean equals(Object obj) {
        if (obj instanceof zzef) {
            zzef zzefVar = (zzef) obj;
            return this.versionCode == zzefVar.versionCode && this.zzzm == zzefVar.zzzm && com.google.android.gms.common.internal.zzaa.equal(this.extras, zzefVar.extras) && this.zzzn == zzefVar.zzzn && com.google.android.gms.common.internal.zzaa.equal(this.zzzo, zzefVar.zzzo) && this.zzzp == zzefVar.zzzp && this.zzzq == zzefVar.zzzq && this.zzzr == zzefVar.zzzr && com.google.android.gms.common.internal.zzaa.equal(this.zzzs, zzefVar.zzzs) && com.google.android.gms.common.internal.zzaa.equal(this.zzzt, zzefVar.zzzt) && com.google.android.gms.common.internal.zzaa.equal(this.zzzu, zzefVar.zzzu) && com.google.android.gms.common.internal.zzaa.equal(this.zzzv, zzefVar.zzzv) && com.google.android.gms.common.internal.zzaa.equal(this.zzzw, zzefVar.zzzw) && com.google.android.gms.common.internal.zzaa.equal(this.zzzx, zzefVar.zzzx) && com.google.android.gms.common.internal.zzaa.equal(this.zzzy, zzefVar.zzzy) && com.google.android.gms.common.internal.zzaa.equal(this.zzzz, zzefVar.zzzz) && com.google.android.gms.common.internal.zzaa.equal(this.zzzA, zzefVar.zzzA) && this.zzzB == zzefVar.zzzB;
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(Integer.valueOf(this.versionCode), Long.valueOf(this.zzzm), this.extras, Integer.valueOf(this.zzzn), this.zzzo, Boolean.valueOf(this.zzzp), Integer.valueOf(this.zzzq), Boolean.valueOf(this.zzzr), this.zzzs, this.zzzt, this.zzzu, this.zzzv, this.zzzw, this.zzzx, this.zzzy, this.zzzz, this.zzzA, Boolean.valueOf(this.zzzB));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzeh.zza(this, parcel, i);
    }
}
