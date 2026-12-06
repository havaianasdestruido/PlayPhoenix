package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.Node;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class zzo extends com.google.android.gms.common.internal.safeparcel.zza implements CapabilityInfo {
    public static final Parcelable.Creator<zzo> CREATOR = new zzp();

    /* renamed from: do  reason: not valid java name */
    private final List<zzcc> f0do;
    private final String mName;
    private final Object zzrU = new Object();
    private Set<Node> dl = null;

    public zzo(String str, List<zzcc> list) {
        this.mName = str;
        this.f0do = list;
        zzach();
    }

    private void zzach() {
        com.google.android.gms.common.internal.zzac.zzC(this.mName);
        com.google.android.gms.common.internal.zzac.zzC(this.f0do);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zzo zzoVar = (zzo) obj;
        String str = this.mName;
        if (str == null ? zzoVar.mName == null : str.equals(zzoVar.mName)) {
            List<zzcc> list = this.f0do;
            List<zzcc> list2 = zzoVar.f0do;
            return list == null ? list2 == null : list.equals(list2);
        }
        return false;
    }

    @Override // com.google.android.gms.wearable.CapabilityInfo
    public String getName() {
        return this.mName;
    }

    @Override // com.google.android.gms.wearable.CapabilityInfo
    public Set<Node> getNodes() {
        Set<Node> set;
        synchronized (this.zzrU) {
            if (this.dl == null) {
                this.dl = new HashSet(this.f0do);
            }
            set = this.dl;
        }
        return set;
    }

    public int hashCode() {
        String str = this.mName;
        int hashCode = ((str != null ? str.hashCode() : 0) + 31) * 31;
        List<zzcc> list = this.f0do;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.mName;
        String valueOf = String.valueOf(this.f0do);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 18 + String.valueOf(valueOf).length());
        sb.append("CapabilityInfo{");
        sb.append(str);
        sb.append(", ");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }

    public List<zzcc> zzaci() {
        return this.f0do;
    }
}
