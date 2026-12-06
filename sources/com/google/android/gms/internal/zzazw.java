package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.people.identity.models.ImageReference;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzazw extends com.google.android.gms.common.internal.safeparcel.zza implements ImageReference {
    public static final Parcelable.Creator<zzazw> CREATOR = new zzazx();
    final int mVersionCode;
    int zzahZ;
    final Set<Integer> zzbZI;
    String zzbZK;
    byte[] zzbvA;

    public zzazw() {
        this.zzbZI = new HashSet();
        this.mVersionCode = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzazw(Set<Integer> set, int i, int i2, String str, byte[] bArr) {
        this.zzbZI = set;
        this.mVersionCode = i;
        this.zzahZ = i2;
        this.zzbZK = str;
        this.zzbvA = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzazx.zza(this, parcel, i);
    }
}
