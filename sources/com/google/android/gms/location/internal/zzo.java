package com.google.android.gms.location.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class zzo extends zza {
    String mTag;
    boolean zzbCO = true;
    List<zzc> zzbDa;
    boolean zzbEN;
    boolean zzbEO;
    LocationRequest zzbmE;
    static final List<zzc> zzbEM = Collections.emptyList();
    public static final Parcelable.Creator<zzo> CREATOR = new zzp();

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzo(LocationRequest locationRequest, List<zzc> list, String str, boolean z, boolean z2) {
        this.zzbmE = locationRequest;
        this.zzbDa = list;
        this.mTag = str;
        this.zzbEN = z;
        this.zzbEO = z2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof zzo) {
            zzo zzoVar = (zzo) obj;
            return zzaa.equal(this.zzbmE, zzoVar.zzbmE) && zzaa.equal(this.zzbDa, zzoVar.zzbDa) && zzaa.equal(this.mTag, zzoVar.mTag) && this.zzbEN == zzoVar.zzbEN && this.zzbEO == zzoVar.zzbEO;
        }
        return false;
    }

    public int hashCode() {
        return this.zzbmE.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.zzbmE.toString());
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        sb.append(" hideAppOps=");
        sb.append(this.zzbEN);
        sb.append(" clients=");
        sb.append(this.zzbDa);
        sb.append(" forceCoarseLocation=");
        sb.append(this.zzbEO);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }
}
