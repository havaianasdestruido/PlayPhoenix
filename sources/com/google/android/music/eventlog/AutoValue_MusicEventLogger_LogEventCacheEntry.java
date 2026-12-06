package com.google.android.music.eventlog;

import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.play.analytics.nano.PlaySystemHealthMetricProto;
import com.google.wireless.android.play.logging.proto.PlayLoggingClient;
import com.google.wireless.android.skyjam.proto.log.client.nano.MusicClientEvent;

/* loaded from: classes2.dex */
final class AutoValue_MusicEventLogger_LogEventCacheEntry extends MusicEventLogger.LogEventCacheEntry {
    private final MusicClientEvent event;
    private final long eventTimeMillis;
    private final PlayLoggingClient.ActiveExperiments experiments;
    private final PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric;

    private AutoValue_MusicEventLogger_LogEventCacheEntry(MusicClientEvent event, PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric, long eventTimeMillis, PlayLoggingClient.ActiveExperiments experiments) {
        this.event = event;
        this.systemHealthMetric = systemHealthMetric;
        this.eventTimeMillis = eventTimeMillis;
        this.experiments = experiments;
    }

    @Override // com.google.android.music.eventlog.MusicEventLogger.LogEventCacheEntry
    public MusicClientEvent getEvent() {
        return this.event;
    }

    @Override // com.google.android.music.eventlog.MusicEventLogger.LogEventCacheEntry
    public PlaySystemHealthMetricProto.PlaySystemHealthMetric getSystemHealthMetric() {
        return this.systemHealthMetric;
    }

    @Override // com.google.android.music.eventlog.MusicEventLogger.LogEventCacheEntry
    public long getEventTimeMillis() {
        return this.eventTimeMillis;
    }

    @Override // com.google.android.music.eventlog.MusicEventLogger.LogEventCacheEntry
    public PlayLoggingClient.ActiveExperiments getExperiments() {
        return this.experiments;
    }

    public String toString() {
        String valueOf = String.valueOf(this.event);
        String valueOf2 = String.valueOf(this.systemHealthMetric);
        long j = this.eventTimeMillis;
        String valueOf3 = String.valueOf(this.experiments);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 99 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append("LogEventCacheEntry{event=");
        sb.append(valueOf);
        sb.append(", systemHealthMetric=");
        sb.append(valueOf2);
        sb.append(", eventTimeMillis=");
        sb.append(j);
        sb.append(", experiments=");
        sb.append(valueOf3);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof MusicEventLogger.LogEventCacheEntry) {
            MusicEventLogger.LogEventCacheEntry logEventCacheEntry = (MusicEventLogger.LogEventCacheEntry) o;
            MusicClientEvent musicClientEvent = this.event;
            if (musicClientEvent != null ? musicClientEvent.equals(logEventCacheEntry.getEvent()) : logEventCacheEntry.getEvent() == null) {
                PlaySystemHealthMetricProto.PlaySystemHealthMetric playSystemHealthMetric = this.systemHealthMetric;
                if (playSystemHealthMetric != null ? playSystemHealthMetric.equals(logEventCacheEntry.getSystemHealthMetric()) : logEventCacheEntry.getSystemHealthMetric() == null) {
                    if (this.eventTimeMillis == logEventCacheEntry.getEventTimeMillis()) {
                        PlayLoggingClient.ActiveExperiments activeExperiments = this.experiments;
                        if (activeExperiments == null) {
                            if (logEventCacheEntry.getExperiments() == null) {
                                return true;
                            }
                        } else if (activeExperiments.equals(logEventCacheEntry.getExperiments())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        MusicClientEvent musicClientEvent = this.event;
        int hashCode = ((musicClientEvent == null ? 0 : musicClientEvent.hashCode()) ^ 1000003) * 1000003;
        PlaySystemHealthMetricProto.PlaySystemHealthMetric playSystemHealthMetric = this.systemHealthMetric;
        int hashCode2 = playSystemHealthMetric == null ? 0 : playSystemHealthMetric.hashCode();
        long j = this.eventTimeMillis;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        PlayLoggingClient.ActiveExperiments activeExperiments = this.experiments;
        return i ^ (activeExperiments != null ? activeExperiments.hashCode() : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends MusicEventLogger.LogEventCacheEntry.Builder {
        private MusicClientEvent event;
        private Long eventTimeMillis;
        private PlayLoggingClient.ActiveExperiments experiments;
        private PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric;

        @Override // com.google.android.music.eventlog.MusicEventLogger.LogEventCacheEntry.Builder
        public MusicEventLogger.LogEventCacheEntry.Builder setEvent(MusicClientEvent event) {
            this.event = event;
            return this;
        }

        @Override // com.google.android.music.eventlog.MusicEventLogger.LogEventCacheEntry.Builder
        public MusicEventLogger.LogEventCacheEntry.Builder setSystemHealthMetric(PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric) {
            this.systemHealthMetric = systemHealthMetric;
            return this;
        }

        @Override // com.google.android.music.eventlog.MusicEventLogger.LogEventCacheEntry.Builder
        public MusicEventLogger.LogEventCacheEntry.Builder setEventTimeMillis(long eventTimeMillis) {
            this.eventTimeMillis = Long.valueOf(eventTimeMillis);
            return this;
        }

        @Override // com.google.android.music.eventlog.MusicEventLogger.LogEventCacheEntry.Builder
        public MusicEventLogger.LogEventCacheEntry.Builder setExperiments(PlayLoggingClient.ActiveExperiments experiments) {
            this.experiments = experiments;
            return this;
        }

        @Override // com.google.android.music.eventlog.MusicEventLogger.LogEventCacheEntry.Builder
        MusicEventLogger.LogEventCacheEntry autoBuild() {
            String concat = this.eventTimeMillis == null ? String.valueOf("").concat(" eventTimeMillis") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_MusicEventLogger_LogEventCacheEntry(this.event, this.systemHealthMetric, this.eventTimeMillis.longValue(), this.experiments);
        }
    }
}
