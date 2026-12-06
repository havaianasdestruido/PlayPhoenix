package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class WifiScan extends com.google.android.gms.common.internal.safeparcel.zza {
    private final long zzbEk;
    final long[] zzbEl;
    static final long[] zzbEj = new long[0];
    public static final Parcelable.Creator<WifiScan> CREATOR = new zzy();

    /* JADX INFO: Access modifiers changed from: package-private */
    public WifiScan(long j, long[] jArr) {
        this.zzbEk = j;
        this.zzbEl = jArr == null ? zzbEj : jArr;
    }

    private void zzoh(int i) {
        if (i < 0 || i >= getNumDevices()) {
            int numDevices = getNumDevices();
            StringBuilder sb = new StringBuilder(49);
            sb.append("Index ");
            sb.append(i);
            sb.append(" out of bounds: [0, ");
            sb.append(numDevices);
            sb.append(")");
            throw new IndexOutOfBoundsException(sb.toString());
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof WifiScan) {
            WifiScan wifiScan = (WifiScan) obj;
            return wifiScan.zzbEk == this.zzbEk && Arrays.equals(wifiScan.zzbEl, this.zzbEl);
        }
        return false;
    }

    public long getElapsedRealtimeMs() {
        return this.zzbEk;
    }

    public long getMac(int i) {
        zzoh(i);
        return this.zzbEl[i] & 281474976710655L;
    }

    public int getNumDevices() {
        return this.zzbEl.length;
    }

    public byte getPowerLevelDbm(int i) {
        zzoh(i);
        return (byte) ((this.zzbEl[i] & 71776119061217280L) >>> 48);
    }

    public int hashCode() {
        return Arrays.hashCode(this.zzbEl);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WifiScan[elapsed rt: ");
        sb.append(this.zzbEk);
        int numDevices = getNumDevices();
        int i = 0;
        while (true) {
            String str = "]";
            if (i >= numDevices) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(", Device[mac: ");
            sb.append(getMac(i));
            sb.append(", power [dbm]: ");
            sb.append((int) getPowerLevelDbm(i));
            if (i < numDevices - 1) {
                str = "], ";
            }
            sb.append(str);
            i++;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzy.zza(this, parcel, i);
    }
}
