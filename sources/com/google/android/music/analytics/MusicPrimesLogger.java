package com.google.android.music.analytics;

import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.play.analytics.ConnectionTypeUtils;
import com.google.android.play.analytics.PrimesLogger;
import com.google.android.play.analytics.nano.PlaySystemHealthMetricProto;

/* loaded from: classes.dex */
public class MusicPrimesLogger implements PrimesLogger {
    private MusicEventLogger mEventLogger;
    private NetworkConnectivityMonitor mNetworkMonitor;

    public MusicPrimesLogger(MusicEventLogger eventLogger, NetworkConnectivityMonitor networkMonitor) {
        this.mEventLogger = eventLogger;
        this.mNetworkMonitor = networkMonitor;
    }

    @Override // com.google.android.play.analytics.PrimesLogger
    public void logSystemHealthMetric(PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealth) {
        systemHealth.setEndConnectionType(ConnectionTypeUtils.getConnectionType(this.mNetworkMonitor.getNetworkInfo()));
        this.mEventLogger.logSystemHealthMetric(systemHealth);
    }
}
