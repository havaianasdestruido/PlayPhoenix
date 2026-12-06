package com.google.android.gms.herrevad;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class PredictedNetworkQuality extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PredictedNetworkQuality> CREATOR = new zzb();
    public int networkType;
    public long predictedDownThroughputBps;
    public int predictedLatencyMicros;
    public long predictedUpThroughputBps;

    public PredictedNetworkQuality() {
        this.predictedLatencyMicros = -1;
        this.predictedDownThroughputBps = -1L;
        this.predictedUpThroughputBps = -1L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PredictedNetworkQuality(int i, int i2, long j, long j2) {
        this.networkType = i;
        this.predictedLatencyMicros = i2;
        this.predictedDownThroughputBps = j;
        this.predictedUpThroughputBps = j2;
    }

    public String toString() {
        return getClass().getName() + "[\nnetworkType: " + this.networkType + "\npredictedLatencyMicros: " + this.predictedLatencyMicros + "\npredictedDownThroughputBps: " + this.predictedDownThroughputBps + "\npredictedUpThroughputBps: " + this.predictedUpThroughputBps + "\n]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }
}
