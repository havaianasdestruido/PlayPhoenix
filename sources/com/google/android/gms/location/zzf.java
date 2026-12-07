package com.google.android.gms.location;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class zzf extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzf> CREATOR = new zzg();
    public static final Comparator<zzd> zzbCY = new Comparator<zzd>() { // from class: com.google.android.gms.location.zzf.1
        @Override // java.util.Comparator
        /* renamed from: zza */
        public int compare(zzd zzdVar, zzd zzdVar2) {
            int activityType = zzdVar.getActivityType();
            int activityType2 = zzdVar2.getActivityType();
            if (activityType != activityType2) {
                return activityType < activityType2 ? -1 : 1;
            }
            int zzKg = zzdVar.zzKg();
            int zzKg2 = zzdVar2.zzKg();
            if (zzKg == zzKg2) {
                return 0;
            }
            return zzKg < zzKg2 ? -1 : 1;
        }
    };
    private final String mTag;
    private final List<zzd> zzbCZ;
    private final List<com.google.android.gms.location.internal.zzc> zzbDa;

    public zzf(List<zzd> list, String str, List<com.google.android.gms.location.internal.zzc> list2) {
        zzac.zzb(list, "transitions can't be null");
        zzac.zzb(list.size() > 0, "transitions can't be empty.");
        zzO(list);
        this.zzbCZ = Collections.unmodifiableList(list);
        this.mTag = str;
        this.zzbDa = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
    }

    private static void zzO(List<zzd> list) {
        TreeSet treeSet = new TreeSet(zzbCY);
        for (zzd zzdVar : list) {
            zzac.zzb(treeSet.add(zzdVar), String.format("Found duplicated transition: %s.", zzdVar));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return zzaa.equal(this.zzbCZ, zzfVar.zzbCZ) && zzaa.equal(this.mTag, zzfVar.mTag) && zzaa.equal(this.zzbDa, zzfVar.zzbDa);
    }

    public String getTag() {
        return this.mTag;
    }

    public int hashCode() {
        int hashCode = this.zzbCZ.hashCode() * 31;
        String str = this.mTag;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<com.google.android.gms.location.internal.zzc> list = this.zzbDa;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String valueOf = String.valueOf(this.zzbCZ);
        String str = this.mTag;
        String valueOf2 = String.valueOf(this.zzbDa);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 61 + String.valueOf(str).length() + String.valueOf(valueOf2).length());
        sb.append("ActivityTransitionRequest [mTransitions=");
        sb.append(valueOf);
        sb.append(", mTag='");
        sb.append(str);
        sb.append("'");
        sb.append(", mClients=");
        sb.append(valueOf2);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }

    public List<zzd> zzKh() {
        return this.zzbCZ;
    }

    public List<com.google.android.gms.location.internal.zzc> zzKi() {
        return this.zzbDa;
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class InterfaceC0020zzf extends ExtendableMessageNano<InterfaceC0020zzf> {
        public InterfaceC0020zzf clear() {
            return this;
        }

        @Override
        public InterfaceC0020zzf mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
