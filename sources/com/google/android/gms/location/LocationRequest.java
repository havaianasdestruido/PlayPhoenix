package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public final class LocationRequest extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new zzp();
    int mPriority;
    long zzbDN;
    long zzbDO;
    int zzbDP;
    float zzbDQ;
    long zzbDR;
    long zzbDn;
    boolean zzbmG;

    public LocationRequest() {
        this.mPriority = 102;
        this.zzbDN = 3600000L;
        this.zzbDO = 600000L;
        this.zzbmG = false;
        this.zzbDn = Long.MAX_VALUE;
        this.zzbDP = Integer.MAX_VALUE;
        this.zzbDQ = 0.0f;
        this.zzbDR = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocationRequest(int i, long j, long j2, boolean z, long j3, int i2, float f, long j4) {
        this.mPriority = i;
        this.zzbDN = j;
        this.zzbDO = j2;
        this.zzbmG = z;
        this.zzbDn = j3;
        this.zzbDP = i2;
        this.zzbDQ = f;
        this.zzbDR = j4;
    }

    public static String zznW(int i) {
        return i != 100 ? i != 102 ? i != 104 ? i != 105 ? "???" : "PRIORITY_NO_POWER" : "PRIORITY_LOW_POWER" : "PRIORITY_BALANCED_POWER_ACCURACY" : "PRIORITY_HIGH_ACCURACY";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            return this.mPriority == locationRequest.mPriority && this.zzbDN == locationRequest.zzbDN && this.zzbDO == locationRequest.zzbDO && this.zzbmG == locationRequest.zzbmG && this.zzbDn == locationRequest.zzbDn && this.zzbDP == locationRequest.zzbDP && this.zzbDQ == locationRequest.zzbDQ && getMaxWaitTime() == locationRequest.getMaxWaitTime();
        }
        return false;
    }

    public long getMaxWaitTime() {
        long j = this.zzbDR;
        long j2 = this.zzbDN;
        return j < j2 ? j2 : j;
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.mPriority), Long.valueOf(this.zzbDN), Float.valueOf(this.zzbDQ), Long.valueOf(this.zzbDR));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        sb.append(zznW(this.mPriority));
        if (this.mPriority != 105) {
            sb.append(" requested=");
            sb.append(this.zzbDN);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.zzbDO);
        sb.append("ms");
        if (this.zzbDR > this.zzbDN) {
            sb.append(" maxWait=");
            sb.append(this.zzbDR);
            sb.append("ms");
        }
        if (this.zzbDQ > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(this.zzbDQ);
            sb.append("m");
        }
        long j = this.zzbDn;
        if (j != Long.MAX_VALUE) {
            sb.append(" expireIn=");
            sb.append(j - SystemClock.elapsedRealtime());
            sb.append("ms");
        }
        if (this.zzbDP != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.zzbDP);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }
}
