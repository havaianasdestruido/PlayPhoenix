package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.internal.zzwy;
import java.util.Locale;

/* loaded from: classes.dex */
public class LaunchOptions extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<LaunchOptions> CREATOR = new zzg();
    private String zzacN;
    private boolean zzayk;

    public LaunchOptions() {
        this(false, zzwy.zzb(Locale.getDefault()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LaunchOptions(boolean z, String str) {
        this.zzayk = z;
        this.zzacN = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LaunchOptions) {
            LaunchOptions launchOptions = (LaunchOptions) obj;
            return this.zzayk == launchOptions.zzayk && zzwy.zza(this.zzacN, launchOptions.zzacN);
        }
        return false;
    }

    public String getLanguage() {
        return this.zzacN;
    }

    public boolean getRelaunchIfRunning() {
        return this.zzayk;
    }

    public int hashCode() {
        return zzaa.hashCode(Boolean.valueOf(this.zzayk), this.zzacN);
    }

    public void setRelaunchIfRunning(boolean z) {
        this.zzayk = z;
    }

    public String toString() {
        return String.format("LaunchOptions(relaunchIfRunning=%b, language=%s)", Boolean.valueOf(this.zzayk), this.zzacN);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }
}
