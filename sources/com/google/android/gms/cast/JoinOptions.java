package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public class JoinOptions extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<JoinOptions> CREATOR = new zzf();
    private int zzayj;

    public JoinOptions() {
        this(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JoinOptions(int i) {
        this.zzayj = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof JoinOptions) && this.zzayj == ((JoinOptions) obj).zzayj;
    }

    public int getConnectionType() {
        return this.zzayj;
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.zzayj));
    }

    public String toString() {
        int i = this.zzayj;
        return String.format("joinOptions(connectionType=%s)", i != 0 ? i != 2 ? "UNKNOWN" : "INVISIBLE" : "STRONG");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }
}
