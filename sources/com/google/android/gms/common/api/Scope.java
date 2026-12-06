package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzac;

/* loaded from: classes.dex */
public final class Scope extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new zzg();
    final int mVersionCode;
    private final String zzaLb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Scope(int i, String str) {
        zzac.zzi(str, "scopeUri must not be null or empty");
        this.mVersionCode = i;
        this.zzaLb = str;
    }

    public Scope(String str) {
        this(1, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.zzaLb.equals(((Scope) obj).zzaLb);
        }
        return false;
    }

    public int hashCode() {
        return this.zzaLb.hashCode();
    }

    public String toString() {
        return this.zzaLb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }

    public String zzxg() {
        return this.zzaLb;
    }
}
