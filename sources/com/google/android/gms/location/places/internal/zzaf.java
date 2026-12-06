package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.Locale;

/* loaded from: classes.dex */
public class zzaf extends com.google.android.gms.common.internal.safeparcel.zza {
    public final String accountName;
    public final String localeString;
    public final int versionCode;
    public final String zzbFP;
    public final String zzbHj;
    public final int zzbHk;
    public final int zzbHl;
    public static final zzaf zzbHi = new zzaf("com.google.android.gms", Locale.getDefault(), null);
    public static final Parcelable.Creator<zzaf> CREATOR = new zzag();

    public zzaf(int i, String str, String str2, String str3, String str4, int i2, int i3) {
        this.versionCode = i;
        this.zzbHj = str;
        this.localeString = str2;
        this.accountName = str3;
        this.zzbFP = str4;
        this.zzbHk = i2;
        this.zzbHl = i3;
    }

    public zzaf(String str, Locale locale, String str2) {
        this(3, str, locale.toString(), str2, null, GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzaf)) {
            return false;
        }
        zzaf zzafVar = (zzaf) obj;
        return this.zzbHk == zzafVar.zzbHk && this.zzbHl == zzafVar.zzbHl && this.localeString.equals(zzafVar.localeString) && this.zzbHj.equals(zzafVar.zzbHj) && com.google.android.gms.common.internal.zzaa.equal(this.accountName, zzafVar.accountName) && com.google.android.gms.common.internal.zzaa.equal(this.zzbFP, zzafVar.zzbFP);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(this.zzbHj, this.localeString, this.accountName, this.zzbFP, Integer.valueOf(this.zzbHk), Integer.valueOf(this.zzbHl));
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzaa.zzB(this).zzh("clientPackageName", this.zzbHj).zzh("locale", this.localeString).zzh("accountName", this.accountName).zzh("gCoreClientName", this.zzbFP).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzag.zza(this, parcel, i);
    }
}
