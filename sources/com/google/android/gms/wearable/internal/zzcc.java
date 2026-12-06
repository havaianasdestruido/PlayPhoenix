package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.Node;

/* loaded from: classes.dex */
public class zzcc extends com.google.android.gms.common.internal.safeparcel.zza implements Node {
    public static final Parcelable.Creator<zzcc> CREATOR = new zzcd();
    private final int er;
    private final boolean es;
    private final String zzGK;
    private final String zzaiV;

    public zzcc(String str, String str2, int i, boolean z) {
        this.zzGK = str;
        this.zzaiV = str2;
        this.er = i;
        this.es = z;
    }

    public boolean equals(Object obj) {
        if (obj instanceof zzcc) {
            return ((zzcc) obj).zzGK.equals(this.zzGK);
        }
        return false;
    }

    @Override // com.google.android.gms.wearable.Node
    public String getDisplayName() {
        return this.zzaiV;
    }

    public int getHopCount() {
        return this.er;
    }

    @Override // com.google.android.gms.wearable.Node
    public String getId() {
        return this.zzGK;
    }

    public int hashCode() {
        return this.zzGK.hashCode();
    }

    public boolean isNearby() {
        return this.es;
    }

    public String toString() {
        String str = this.zzaiV;
        String str2 = this.zzGK;
        int i = this.er;
        boolean z = this.es;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45 + String.valueOf(str2).length());
        sb.append("Node{");
        sb.append(str);
        sb.append(", id=");
        sb.append(str2);
        sb.append(", hops=");
        sb.append(i);
        sb.append(", isNearby=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzcd.zza(this, parcel, i);
    }
}
