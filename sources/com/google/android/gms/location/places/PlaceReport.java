package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public class PlaceReport extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<PlaceReport> CREATOR = new zzi();
    private final String mTag;
    final int mVersionCode;
    private final String zzacE;
    private final String zzbFD;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlaceReport(int i, String str, String str2, String str3) {
        this.mVersionCode = i;
        this.zzbFD = str;
        this.mTag = str2;
        this.zzacE = str3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof PlaceReport) {
            PlaceReport placeReport = (PlaceReport) obj;
            return zzaa.equal(this.zzbFD, placeReport.zzbFD) && zzaa.equal(this.mTag, placeReport.mTag) && zzaa.equal(this.zzacE, placeReport.zzacE);
        }
        return false;
    }

    public String getPlaceId() {
        return this.zzbFD;
    }

    public String getSource() {
        return this.zzacE;
    }

    public String getTag() {
        return this.mTag;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzbFD, this.mTag, this.zzacE);
    }

    public String toString() {
        zzaa.zza zzB = zzaa.zzB(this);
        zzB.zzh("placeId", this.zzbFD);
        zzB.zzh("tag", this.mTag);
        if (!"unknown".equals(this.zzacE)) {
            zzB.zzh("source", this.zzacE);
        }
        return zzB.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzi.zza(this, parcel, i);
    }
}
