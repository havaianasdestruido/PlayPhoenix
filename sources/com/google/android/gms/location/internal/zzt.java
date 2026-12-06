package com.google.android.gms.location.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import java.util.Locale;

/* loaded from: classes.dex */
public class zzt extends zza {
    public static final Parcelable.Creator<zzt> CREATOR = new zzu();
    private final String zzOI;
    private final int zzbDm;
    private final short zzbDo;
    private final double zzbDp;
    private final double zzbDq;
    private final float zzbDr;
    private final int zzbDs;
    private final int zzbDt;
    private final long zzbEV;

    public zzt(String str, int i, short s, double d, double d2, float f, long j, int i2, int i3) {
        zzeU(str);
        zze(f);
        zze(d, d2);
        int zzop = zzop(i);
        this.zzbDo = s;
        this.zzOI = str;
        this.zzbDp = d;
        this.zzbDq = d2;
        this.zzbDr = f;
        this.zzbEV = j;
        this.zzbDm = zzop;
        this.zzbDs = i2;
        this.zzbDt = i3;
    }

    private static void zze(double d, double d2) {
        if (d > 90.0d || d < -90.0d) {
            StringBuilder sb = new StringBuilder(42);
            sb.append("invalid latitude: ");
            sb.append(d);
            throw new IllegalArgumentException(sb.toString());
        } else if (d2 > 180.0d || d2 < -180.0d) {
            StringBuilder sb2 = new StringBuilder(43);
            sb2.append("invalid longitude: ");
            sb2.append(d2);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    private static void zze(float f) {
        if (f > 0.0f) {
            return;
        }
        StringBuilder sb = new StringBuilder(31);
        sb.append("invalid radius: ");
        sb.append(f);
        throw new IllegalArgumentException(sb.toString());
    }

    private static void zzeU(String str) {
        if (str == null || str.length() > 100) {
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "requestId is null or too long: ".concat(valueOf) : new String("requestId is null or too long: "));
        }
    }

    private static int zzop(int i) {
        int i2 = i & 7;
        if (i2 != 0) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(46);
        sb.append("No supported transition specified: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    private static String zzoq(int i) {
        if (i != 1) {
            return null;
        }
        return "CIRCLE";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zzt)) {
            zzt zztVar = (zzt) obj;
            return this.zzbDr == zztVar.zzbDr && this.zzbDp == zztVar.zzbDp && this.zzbDq == zztVar.zzbDq && this.zzbDo == zztVar.zzbDo;
        }
        return false;
    }

    public long getExpirationTime() {
        return this.zzbEV;
    }

    public double getLatitude() {
        return this.zzbDp;
    }

    public double getLongitude() {
        return this.zzbDq;
    }

    public float getRadius() {
        return this.zzbDr;
    }

    public String getRequestId() {
        return this.zzOI;
    }

    public int getTransitionTypes() {
        return this.zzbDm;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.zzbDp);
        long doubleToLongBits2 = Double.doubleToLongBits(this.zzbDq);
        return ((((((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.zzbDr)) * 31) + this.zzbDo) * 31) + this.zzbDm;
    }

    public String toString() {
        return String.format(Locale.US, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", zzoq(this.zzbDo), this.zzOI, Integer.valueOf(this.zzbDm), Double.valueOf(this.zzbDp), Double.valueOf(this.zzbDq), Float.valueOf(this.zzbDr), Integer.valueOf(this.zzbDs / 1000), Integer.valueOf(this.zzbDt), Long.valueOf(this.zzbEV));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzu.zza(this, parcel, i);
    }

    public short zzKw() {
        return this.zzbDo;
    }

    public int zzKx() {
        return this.zzbDs;
    }

    public int zzKy() {
        return this.zzbDt;
    }
}
