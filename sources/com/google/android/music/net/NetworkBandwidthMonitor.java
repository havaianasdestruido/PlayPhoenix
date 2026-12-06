package com.google.android.music.net;

import android.content.Context;
import android.os.Build;
import android.support.v4.app.NotificationCompat;
import com.google.android.music.log.Log;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.DebugUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class NetworkBandwidthMonitor implements NetworkConnectivityMonitor.NetworkChangedListener {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.NET);
    private final AtomicInteger mCurrentBitrate = new AtomicInteger(96);
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;

    /* loaded from: classes2.dex */
    public interface Factory {
        NetworkBandwidthMonitor create(Context context, ExecutorService executorService, NetworkConnectivityMonitor networkConnectivityMonitor, MusicPreferences musicPreferences);
    }

    public NetworkBandwidthMonitor(NetworkConnectivityMonitor networkConnectivityMonitor) {
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        networkConnectivityMonitor.registerNetworkChangeListener(this);
        resetBitrate();
    }

    public void destroy() {
        this.mNetworkConnectivityMonitor.unregisterNetworkChangeListener(this);
    }

    public int getRecommendedBitrate() {
        return this.mCurrentBitrate.get();
    }

    public void reportBitrate(long totalDownloadedBytes, long downloadDurationMillis) {
        if (totalDownloadedBytes < 524288 || downloadDurationMillis < 3000) {
            return;
        }
        double d = ((float) (totalDownloadedBytes * 8)) * 0.75f;
        Double.isNaN(d);
        double d2 = downloadDurationMillis;
        Double.isNaN(d2);
        int max = Math.max((int) ((d / 1000.0d) / (d2 / 1000.0d)), 48);
        StringBuilder sb = new StringBuilder(30);
        sb.append("Reported bitrate = ");
        sb.append(max);
        Log.i("NetworkBandwidthMonitor", sb.toString());
        this.mCurrentBitrate.set(max);
    }

    private void resetBitrate() {
        if (this.mNetworkConnectivityMonitor.isUnmeteredWifiOrEthernetConnected()) {
            this.mCurrentBitrate.set(NotificationCompat.FLAG_GROUP_SUMMARY);
        } else if (this.mNetworkConnectivityMonitor.isMobileOrMeteredConnected()) {
            if (this.mNetworkConnectivityMonitor.getConnectivityType() == 6) {
                this.mCurrentBitrate.set(256);
            } else if (Build.VERSION.SDK_INT >= 29) {
                int bandwidth = this.mNetworkConnectivityMonitor.getBandwidth();
                if (bandwidth > -1) {
                    if (bandwidth < 48) {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Detected bandwidth=");
                        sb.append(bandwidth);
                        sb.append(", using minimum.");
                        logv(sb.toString());
                        bandwidth = 48;
                    }
                    StringBuilder sb2 = new StringBuilder(28);
                    sb2.append("Bandwidth set to ");
                    sb2.append(bandwidth);
                    logv(sb2.toString());
                    this.mCurrentBitrate.set(bandwidth);
                    return;
                }
                logv("Bandwidth cannot be detected. Using default.");
                this.mCurrentBitrate.set(96);
            } else {
                switch (this.mNetworkConnectivityMonitor.getConnectedMobileDataType()) {
                    case 1:
                    case 2:
                    case 11:
                        this.mCurrentBitrate.set(64);
                        return;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                        this.mCurrentBitrate.set(192);
                        return;
                    case 13:
                        this.mCurrentBitrate.set(256);
                        return;
                    default:
                        this.mCurrentBitrate.set(96);
                        return;
                }
            }
        } else {
            this.mCurrentBitrate.set(96);
        }
    }

    private void logv(String message) {
        if (LOGV) {
            Log.v("NetworkBandwidthMonitor", message);
        }
    }

    @Override // com.google.android.music.net.NetworkConnectivityMonitor.NetworkChangedListener
    public void onNetworkChange() {
        processConnectivityChange();
    }

    private void processConnectivityChange() {
        resetBitrate();
    }

    /* loaded from: classes2.dex */
    public static class FactoryImpl implements Factory {
        @Override // com.google.android.music.net.NetworkBandwidthMonitor.Factory
        public NetworkBandwidthMonitor create(Context context, ExecutorService executorService, NetworkConnectivityMonitor networkConnectivityMonitor, MusicPreferences musicPreferences) {
            return new NetworkBandwidthMonitor(networkConnectivityMonitor);
        }
    }
}
