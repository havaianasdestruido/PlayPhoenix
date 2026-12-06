package com.google.android.libraries.performance.primes.transmitter.impl;

import android.text.TextUtils;
import com.google.android.libraries.performance.primes.Hashing;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.protobuf.MessageLite;
import logs.proto.wireless.performance.mobile.BatteryMetric;
import logs.proto.wireless.performance.mobile.NetworkMetric;
import logs.proto.wireless.performance.mobile.PrimesTraceOuterClass;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
public abstract class HashedNamesTransmitter implements MetricTransmitter {
    static final MetricNameAccess<SystemHealthProto.SystemHealthMetric.Builder> SHM_METRIC_NAME_ACCESS = new MetricNameAccess<SystemHealthProto.SystemHealthMetric.Builder>() { // from class: com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.1
        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public String getConstantName(SystemHealthProto.SystemHealthMetric.Builder message) {
            return message.getConstantEventName();
        }

        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public String getCustomName(SystemHealthProto.SystemHealthMetric.Builder message) {
            return message.getCustomEventName();
        }

        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public void setCustomName(SystemHealthProto.SystemHealthMetric.Builder message, String name) {
            if (name != null) {
                message.setCustomEventName(name);
            } else {
                message.clearCustomEventName();
            }
        }

        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public void setHashedName(SystemHealthProto.SystemHealthMetric.Builder message, Long hash) {
            if (hash != null) {
                message.setHashedCustomEventName(hash.longValue());
            } else {
                message.clearHashedCustomEventName();
            }
        }
    };
    static final MetricNameAccess<BatteryMetric.BatteryStatsDiff.Builder> BATTERY_METRIC_NAME_ACCESS = new MetricNameAccess<BatteryMetric.BatteryStatsDiff.Builder>() { // from class: com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.2
        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public String getConstantName(BatteryMetric.BatteryStatsDiff.Builder message) {
            return message.getStartConstantEventName();
        }

        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public String getCustomName(BatteryMetric.BatteryStatsDiff.Builder message) {
            return message.getStartCustomEventName();
        }

        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public void setCustomName(BatteryMetric.BatteryStatsDiff.Builder message, String name) {
            if (name != null) {
                message.setStartCustomEventName(name);
            } else {
                message.clearStartCustomEventName();
            }
        }

        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public void setHashedName(BatteryMetric.BatteryStatsDiff.Builder message, Long hash) {
            if (hash != null) {
                message.setStartHashedCustomEventName(hash.longValue());
            } else {
                message.clearStartHashedCustomEventName();
            }
        }
    };
    static final MetricNameAccess<PrimesTraceOuterClass.Span.Builder> SPAN_METRIC_NAME_ACCESS = new MetricNameAccess<PrimesTraceOuterClass.Span.Builder>() { // from class: com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.3
        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public String getConstantName(PrimesTraceOuterClass.Span.Builder message) {
            return message.getConstantName();
        }

        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public String getCustomName(PrimesTraceOuterClass.Span.Builder message) {
            return message.getName();
        }

        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public void setCustomName(PrimesTraceOuterClass.Span.Builder messageBuilder, String name) {
            if (name == null) {
                messageBuilder.clearName();
            } else {
                messageBuilder.setName(name);
            }
        }

        @Override // com.google.android.libraries.performance.primes.transmitter.impl.HashedNamesTransmitter.MetricNameAccess
        public void setHashedName(PrimesTraceOuterClass.Span.Builder messageBuilder, Long hash) {
            if (hash == null) {
                messageBuilder.clearHashedName();
            } else {
                messageBuilder.setHashedName(hash.longValue());
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface MetricNameAccess<T extends MessageLite.Builder> {
        String getConstantName(T message);

        String getCustomName(T message);

        void setCustomName(T message, String name);

        void setHashedName(T message, Long hash);
    }

    protected abstract void sendHashedEvent(SystemHealthProto.SystemHealthMetric message);

    static <T extends MessageLite.Builder> void ensureNoPiiName(MetricNameAccess<T> messageAccess, T message) {
        if (TextUtils.isEmpty(messageAccess.getConstantName(message))) {
            messageAccess.setHashedName(message, Hashing.hash(messageAccess.getCustomName(message)));
        } else {
            messageAccess.setHashedName(message, null);
        }
        messageAccess.setCustomName(message, null);
    }

    @Override // com.google.android.libraries.performance.primes.transmitter.MetricTransmitter
    public void send(SystemHealthProto.SystemHealthMetric message) {
        if (PrimesLog.vLoggable("HashedNamesTransmitter")) {
            PrimesLog.v("HashedNamesTransmitter", "unhashed: %s", message);
        }
        SystemHealthProto.SystemHealthMetric.Builder builder = message.toBuilder();
        convertTopLevelFields(builder);
        convertMetricSpecificFields(builder);
        sendHashedEvent(builder.build());
    }

    private static void convertTopLevelFields(SystemHealthProto.SystemHealthMetric.Builder message) {
        ensureNoPiiName(SHM_METRIC_NAME_ACCESS, message);
    }

    private static void convertMetricSpecificFields(SystemHealthProto.SystemHealthMetric.Builder message) {
        convertBatteryUsageMetricNames(message);
        convertPackageDirectoryNames(message);
        convertRpcPathNames(message);
        convertSpanNames(message);
    }

    private static void convertBatteryUsageMetricNames(SystemHealthProto.SystemHealthMetric.Builder metric) {
        if (!metric.hasBatteryUsageMetric() || !metric.getBatteryUsageMetric().hasBatteryStatsDiff()) {
            return;
        }
        BatteryMetric.BatteryStatsDiff.Builder builder = metric.getBatteryUsageMetric().getBatteryStatsDiff().toBuilder();
        ensureNoPiiName(BATTERY_METRIC_NAME_ACCESS, builder);
        metric.setBatteryUsageMetric(metric.getBatteryUsageMetric().toBuilder().setBatteryStatsDiff(builder));
    }

    private static String[] splitTokens(String slashSeparatedTokens) {
        return slashSeparatedTokens.replaceFirst("^/+", "").split("/+");
    }

    private static long[] hashTokens(String slashSeparatedTokens) {
        String[] splitTokens = splitTokens(slashSeparatedTokens);
        int length = splitTokens.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = Hashing.hash(splitTokens[i]).longValue();
        }
        return jArr;
    }

    private static void convertPackageDirectoryNames(SystemHealthProto.SystemHealthMetric.Builder metric) {
        if (!metric.hasPackageMetric() || metric.getPackageMetric().getDirStatsCount() == 0) {
            return;
        }
        SystemHealthProto.PackageMetric.Builder builder = metric.getPackageMetric().toBuilder();
        for (int i = 0; i < builder.getDirStatsCount(); i++) {
            SystemHealthProto.PackageMetric.DirStats.Builder builder2 = builder.getDirStats(i).toBuilder();
            if (!TextUtils.isEmpty(builder2.getDirPath())) {
                builder2.clearHashedDirPath();
                for (String str : splitTokens(builder2.getDirPath())) {
                    builder2.addHashedDirPath(Hashing.hash(str).longValue());
                }
            }
            builder2.clearDirPath();
            builder.setDirStats(i, builder2);
        }
        metric.setPackageMetric(builder);
    }

    private static void convertRpcPathNames(SystemHealthProto.SystemHealthMetric.Builder metric) {
        if (!metric.hasNetworkUsageMetric() || metric.getNetworkUsageMetric().getNetworkEventUsageCount() == 0) {
            return;
        }
        NetworkMetric.NetworkUsageMetric.Builder builder = metric.getNetworkUsageMetric().toBuilder();
        for (int i = 0; i < builder.getNetworkEventUsageCount(); i++) {
            NetworkMetric.NetworkEventUsage.Builder builder2 = builder.getNetworkEventUsage(i).toBuilder();
            if (!TextUtils.isEmpty(builder2.getRpcPath())) {
                builder2.clearHashedRpcPath();
                for (long j : hashTokens(builder2.getRpcPath())) {
                    builder2.addHashedRpcPath(j);
                }
            }
            builder2.clearRpcPath();
            builder.setNetworkEventUsage(i, builder2);
        }
        metric.setNetworkUsageMetric(builder);
    }

    private static void convertSpanNames(SystemHealthProto.SystemHealthMetric.Builder metric) {
        if (!metric.hasPrimesTrace() || metric.getPrimesTrace().getSpansCount() == 0) {
            return;
        }
        PrimesTraceOuterClass.PrimesTrace.Builder builder = metric.getPrimesTrace().toBuilder();
        for (int i = 0; i < builder.getSpansCount(); i++) {
            PrimesTraceOuterClass.Span.Builder builder2 = builder.getSpans(i).toBuilder();
            ensureNoPiiName(SPAN_METRIC_NAME_ACCESS, builder2);
            builder.setSpans(i, builder2);
        }
        metric.setPrimesTrace(builder);
    }
}
