package com.google.android.gms.auth.firstparty.shared;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzac;

/* loaded from: classes.dex */
public class AppDescription extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<AppDescription> CREATOR;
    private static final String zzaoO;
    final int version;
    String zzRo;
    boolean zzans;
    private final String zzaoP;
    int zzaoQ;
    String zzaoR;
    String zzaoS;

    static {
        String valueOf = String.valueOf(AppDescription.class.getSimpleName());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 2);
        sb.append("[");
        sb.append(valueOf);
        sb.append("]");
        zzaoO = sb.toString();
        CREATOR = new zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppDescription(int i, int i2, String str, String str2, String str3, boolean z) {
        String valueOf = String.valueOf(getClass().getSimpleName());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
        sb.append("[");
        sb.append(valueOf);
        sb.append("] %s - %s: %s");
        this.zzaoP = sb.toString();
        this.version = i;
        this.zzRo = str;
        this.zzaoR = str2;
        this.zzaoS = zzac.zzi(str3, String.valueOf(zzaoO).concat(" callingPkg cannot be null or empty!"));
        zzac.zzb(i2 != 0, "Invalid callingUid! Cannot be 0!");
        this.zzaoQ = i2;
        this.zzans = z;
    }

    public String toString() {
        return getClass().getSimpleName() + "<" + this.zzaoS + ", " + this.zzaoQ + ">";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }
}
