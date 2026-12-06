package com.google.android.gms.herrevad;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public class NetworkQualityReport extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<NetworkQualityReport> CREATOR = new zza();
    private static final ResultCallback<Status> zzbzB = new ResultCallback<Status>() { // from class: com.google.android.gms.herrevad.NetworkQualityReport.1
        @Override // com.google.android.gms.common.api.ResultCallback
        public /* bridge */ /* synthetic */ void onResult(Status status) {
        }
    };
    public long mBytesDownloaded;
    public long mBytesUploaded;
    public int mConnectivityType;
    public Bundle mCustomParams;
    public long mDurationMicros;
    public boolean mHighPriority;
    public boolean mIsCaptivePortal;
    public boolean mIsNoConnectivity;
    public int mLatencyMicros;
    public int mMeasurementType;

    public NetworkQualityReport() {
        this.mLatencyMicros = -1;
        this.mDurationMicros = -1L;
        this.mBytesDownloaded = -1L;
        this.mBytesUploaded = -1L;
        this.mMeasurementType = -1;
        this.mCustomParams = new Bundle();
        this.mIsNoConnectivity = false;
        this.mConnectivityType = -1;
        this.mIsCaptivePortal = false;
        this.mHighPriority = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NetworkQualityReport(int i, long j, long j2, long j3, int i2, Bundle bundle, boolean z, int i3, boolean z2, boolean z3) {
        this.mLatencyMicros = -1;
        this.mDurationMicros = -1L;
        this.mBytesDownloaded = -1L;
        this.mBytesUploaded = -1L;
        this.mMeasurementType = -1;
        this.mCustomParams = new Bundle();
        this.mIsNoConnectivity = false;
        this.mConnectivityType = -1;
        this.mIsCaptivePortal = false;
        this.mHighPriority = false;
        this.mLatencyMicros = i;
        this.mDurationMicros = j;
        this.mBytesDownloaded = j2;
        this.mBytesUploaded = j3;
        this.mMeasurementType = i2;
        this.mCustomParams = bundle;
        this.mIsNoConnectivity = z;
        this.mConnectivityType = i3;
        this.mIsCaptivePortal = z2;
        this.mHighPriority = z3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        sb.append("[\n");
        sb.append("mLatencyMicros: ");
        sb.append(this.mLatencyMicros);
        sb.append("\n");
        sb.append("mDurationMicros: ");
        sb.append(this.mDurationMicros);
        sb.append("\n");
        sb.append("mBytesDownloaded: ");
        sb.append(this.mBytesDownloaded);
        sb.append("\n");
        sb.append("mBytesUploaded: ");
        sb.append(this.mBytesUploaded);
        sb.append("\n");
        sb.append("mMeasurementType: ");
        sb.append(this.mMeasurementType);
        sb.append("\n");
        sb.append("mIsNoConnectivity: ");
        sb.append(this.mIsNoConnectivity);
        sb.append("\n");
        sb.append("mConnectivityType: ");
        sb.append(this.mConnectivityType);
        sb.append("\n");
        sb.append("mIsCaptivePortal: ");
        sb.append(this.mIsCaptivePortal);
        sb.append("\n");
        sb.append("mHighPriority: ");
        sb.append(this.mHighPriority);
        sb.append("\n");
        for (String str : this.mCustomParams.keySet()) {
            sb.append("custom param: ");
            sb.append(str);
            sb.append("/");
            sb.append(this.mCustomParams.getString(str));
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
