package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.people.identity.models.PersonReference;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzbam extends com.google.android.gms.common.internal.safeparcel.zza implements PersonReference {
    public static final Parcelable.Creator<zzbam> CREATOR = new zzban();
    String mName;
    final int mVersionCode;
    String zzaPn;
    final Set<Integer> zzbZI;
    zzazw zzcbq;

    public zzbam() {
        this.zzbZI = new HashSet();
        this.mVersionCode = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbam(Set<Integer> set, int i, String str, String str2, zzazw zzazwVar) {
        this.zzbZI = set;
        this.mVersionCode = i;
        this.mName = str;
        this.zzaPn = str2;
        this.zzcbq = zzazwVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzban.zza(this, parcel, i);
    }
}
