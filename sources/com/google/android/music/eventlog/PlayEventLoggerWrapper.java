package com.google.android.music.eventlog;

import com.google.android.play.analytics.PlayEventLogger;
import com.google.android.play.analytics.nano.PlaySystemHealthMetricProto;
import com.google.protobuf.nano.MessageNano;
import com.google.wireless.android.play.logging.proto.PlayLoggingClient;

/* loaded from: classes2.dex */
public class PlayEventLoggerWrapper {
    private PlayEventLogger mEventLogger;

    public PlayEventLoggerWrapper(PlayEventLogger eventLogger) {
        this.mEventLogger = eventLogger;
    }

    public void logEvent(String tag, PlayLoggingClient.ActiveExperiments experiments, MessageNano sourceExtension, long eventTimeMs, String... extras) {
        this.mEventLogger.logEvent(tag, experiments, sourceExtension, eventTimeMs, extras);
    }

    public void flush(Runnable onFlushCompletedCallback) {
        this.mEventLogger.flush(onFlushCompletedCallback);
    }

    public void logSystemHealthMetric(PlayLoggingClient.ActiveExperiments experiments, PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric, long eventTimeMs) {
        this.mEventLogger.logSystemHealthMetric(experiments, systemHealthMetric, eventTimeMs);
    }

    public void logSystemHealthMetric(PlayLoggingClient.ActiveExperiments experiments, PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric) {
        this.mEventLogger.logSystemHealthMetric(experiments, systemHealthMetric);
    }
}
