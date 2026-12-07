package logs.proto.wireless.performance.mobile;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import android.support.v7.widget.RecyclerView;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.Collections;
import java.util.List;
import logs.proto.wireless.performance.mobile.ExtensionMetric;

/* loaded from: classes2.dex */
public final class BatteryMetric {

    /* loaded from: classes2.dex */
    public interface BatteryStatsDiffOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface BatteryUsageMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface CounterOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface HashedStringOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PackageHealthProtoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PidHealthProtoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ProcessHealthProtoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ServiceHealthProtoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface TimerOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface UidHealthProtoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class BatteryUsageMetric extends GeneratedMessageLite<BatteryUsageMetric, BatteryUsageMetric.Builder> implements BatteryUsageMetricOrBuilder {
        private static final BatteryUsageMetric DEFAULT_INSTANCE;
        private static volatile Parser<BatteryUsageMetric> PARSER;
        private BatteryStatsDiff batteryStatsDiff_;
        private int bitField0_;

        private BatteryUsageMetric() {
        }

        public boolean hasBatteryStatsDiff() {
            return (this.bitField0_ & 1) != 0;
        }

        public BatteryStatsDiff getBatteryStatsDiff() {
            BatteryStatsDiff batteryStatsDiff = this.batteryStatsDiff_;
            return batteryStatsDiff == null ? BatteryStatsDiff.getDefaultInstance() : batteryStatsDiff;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBatteryStatsDiff(BatteryStatsDiff value) {
            value.getClass();
            this.batteryStatsDiff_ = value;
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<BatteryUsageMetric, BatteryUsageMetric.Builder> implements BatteryUsageMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(BatteryUsageMetric.DEFAULT_INSTANCE);
            }

            public Builder setBatteryStatsDiff(BatteryStatsDiff.Builder builderForValue) {
                copyOnWrite();
                ((BatteryUsageMetric) this.instance).setBatteryStatsDiff(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new BatteryUsageMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t\u0000", new Object[]{"bitField0_", "batteryStatsDiff_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<BatteryUsageMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (BatteryUsageMetric.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            BatteryUsageMetric batteryUsageMetric = new BatteryUsageMetric();
            DEFAULT_INSTANCE = batteryUsageMetric;
            GeneratedMessageLite.registerDefaultInstance(BatteryUsageMetric.class, batteryUsageMetric);
        }

        public static BatteryUsageMetric getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: logs.proto.wireless.performance.mobile.BatteryMetric$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class BatteryStatsDiff extends GeneratedMessageLite<BatteryStatsDiff, BatteryStatsDiff.Builder> implements BatteryStatsDiffOrBuilder {
        private static final BatteryStatsDiff DEFAULT_INSTANCE;
        private static volatile Parser<BatteryStatsDiff> PARSER;
        private int bitField0_;
        private long durationMs_;
        private long elapedRealtimeMs_;
        private int endInfo_;
        private long startHashedCustomEventName_;
        private int startInfo_;
        private ExtensionMetric.MetricExtension startMetricExtension_;
        private UidHealthProto uidHealthProtoDiff_;
        private String startCustomEventName_ = "";
        private String startConstantEventName_ = "";

        private BatteryStatsDiff() {
        }

        /* loaded from: classes2.dex */
        public enum SampleInfo implements Internal.EnumLite {
            UNKNOWN(0),
            FOREGROUND_TO_BACKGROUND(1),
            BACKGROUND_TO_FOREGROUND(2),
            FOREGROUND_SERVICE_START(3),
            FOREGROUND_SERVICE_STOP(4),
            CUSTOM_MEASURE_START(5),
            CUSTOM_MEASURE_STOP(6);
            
            private static final Internal.EnumLiteMap<SampleInfo> internalValueMap = new Internal.EnumLiteMap<SampleInfo>() { // from class: logs.proto.wireless.performance.mobile.BatteryMetric.BatteryStatsDiff.SampleInfo.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public SampleInfo findValueByNumber(int number) {
                    return SampleInfo.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static SampleInfo forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN;
                    case 1:
                        return FOREGROUND_TO_BACKGROUND;
                    case 2:
                        return BACKGROUND_TO_FOREGROUND;
                    case 3:
                        return FOREGROUND_SERVICE_START;
                    case 4:
                        return FOREGROUND_SERVICE_STOP;
                    case 5:
                        return CUSTOM_MEASURE_START;
                    case 6:
                        return CUSTOM_MEASURE_STOP;
                    default:
                        return null;
                }
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return SampleInfoVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class SampleInfoVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new SampleInfoVerifier();

                private SampleInfoVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return SampleInfo.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            SampleInfo(int value) {
                this.value = value;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartInfo(SampleInfo value) {
            this.startInfo_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartHashedCustomEventName(long value) {
            this.bitField0_ |= 2;
            this.startHashedCustomEventName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartHashedCustomEventName() {
            this.bitField0_ &= -3;
            this.startHashedCustomEventName_ = 0L;
        }

        public String getStartCustomEventName() {
            return this.startCustomEventName_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartCustomEventName(String value) {
            value.getClass();
            this.bitField0_ |= 4;
            this.startCustomEventName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartCustomEventName() {
            this.bitField0_ &= -5;
            this.startCustomEventName_ = getDefaultInstance().getStartCustomEventName();
        }

        public String getStartConstantEventName() {
            return this.startConstantEventName_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartConstantEventName(String value) {
            value.getClass();
            this.bitField0_ |= 8;
            this.startConstantEventName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartMetricExtension(ExtensionMetric.MetricExtension value) {
            value.getClass();
            this.startMetricExtension_ = value;
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndInfo(SampleInfo value) {
            this.endInfo_ = value.getNumber();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDurationMs(long value) {
            this.bitField0_ |= 64;
            this.durationMs_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUidHealthProtoDiff(UidHealthProto value) {
            value.getClass();
            this.uidHealthProtoDiff_ = value;
            this.bitField0_ |= 128;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setElapedRealtimeMs(long value) {
            this.bitField0_ |= 256;
            this.elapedRealtimeMs_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<BatteryStatsDiff, BatteryStatsDiff.Builder> implements BatteryStatsDiffOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(BatteryStatsDiff.DEFAULT_INSTANCE);
            }

            public Builder setStartInfo(SampleInfo value) {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).setStartInfo(value);
                return this;
            }

            public Builder setStartHashedCustomEventName(long value) {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).setStartHashedCustomEventName(value);
                return this;
            }

            public Builder clearStartHashedCustomEventName() {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).clearStartHashedCustomEventName();
                return this;
            }

            public String getStartCustomEventName() {
                return ((BatteryStatsDiff) this.instance).getStartCustomEventName();
            }

            public Builder setStartCustomEventName(String value) {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).setStartCustomEventName(value);
                return this;
            }

            public Builder clearStartCustomEventName() {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).clearStartCustomEventName();
                return this;
            }

            public String getStartConstantEventName() {
                return ((BatteryStatsDiff) this.instance).getStartConstantEventName();
            }

            public Builder setStartConstantEventName(String value) {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).setStartConstantEventName(value);
                return this;
            }

            public Builder setStartMetricExtension(ExtensionMetric.MetricExtension value) {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).setStartMetricExtension(value);
                return this;
            }

            public Builder setEndInfo(SampleInfo value) {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).setEndInfo(value);
                return this;
            }

            public Builder setDurationMs(long value) {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).setDurationMs(value);
                return this;
            }

            public Builder setUidHealthProtoDiff(UidHealthProto value) {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).setUidHealthProtoDiff(value);
                return this;
            }

            public Builder setElapedRealtimeMs(long value) {
                copyOnWrite();
                ((BatteryStatsDiff) this.instance).setElapedRealtimeMs(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new BatteryStatsDiff();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\t\u0000\u0001\u0001\u000b\t\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0005\u0003\u0002\u0006\u0006\t\u0007\u0007\u0002\b\b\u0005\u0001\t\b\u0002\n\b\u0003\u000b\t\u0004", new Object[]{"bitField0_", "startInfo_", SampleInfo.internalGetVerifier(), "endInfo_", SampleInfo.internalGetVerifier(), "durationMs_", "uidHealthProtoDiff_", "elapedRealtimeMs_", "startHashedCustomEventName_", "startCustomEventName_", "startConstantEventName_", "startMetricExtension_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<BatteryStatsDiff> parser = PARSER;
                    if (parser == null) {
                        synchronized (BatteryStatsDiff.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            BatteryStatsDiff batteryStatsDiff = new BatteryStatsDiff();
            DEFAULT_INSTANCE = batteryStatsDiff;
            GeneratedMessageLite.registerDefaultInstance(BatteryStatsDiff.class, batteryStatsDiff);
        }

        public static BatteryStatsDiff getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class UidHealthProto extends GeneratedMessageLite<UidHealthProto, UidHealthProto.Builder> implements UidHealthProtoOrBuilder {
        private static final UidHealthProto DEFAULT_INSTANCE;
        private static volatile Parser<UidHealthProto> PARSER;
        private Timer audio_;
        private int bitField0_;
        private int bitField1_;
        private long bluetoothIdleMs_;
        private long bluetoothPowerMams_;
        private long bluetoothRxBytes_;
        private long bluetoothRxMs_;
        private long bluetoothRxPackets_;
        private Timer bluetoothScan_;
        private long bluetoothTxBytes_;
        private long bluetoothTxMs_;
        private long bluetoothTxPackets_;
        private long buttonUserActivityCount_;
        private Timer camera_;
        private long cpuPowerMams_;
        private Timer flashlight_;
        private Timer foregroundActivity_;
        private Timer gpsSensor_;
        private long mobileIdleMs_;
        private long mobilePowerMams_;
        private Timer mobileRadioActive_;
        private long mobileRxBytes_;
        private long mobileRxMs_;
        private long mobileRxPackets_;
        private long mobileTxBytes_;
        private long mobileTxMs_;
        private long mobileTxPackets_;
        private long otherUserActivityCount_;
        private Timer processStateBackgroundMs_;
        private Timer processStateCachedMs_;
        private Timer processStateForegroundMs_;
        private Timer processStateForegroundServiceMs_;
        private Timer processStateTopMs_;
        private Timer processStateTopSleepingMs_;
        private long realtimeBatteryMs_;
        private long realtimeScreenOffBatteryMs_;
        private long systemCpuTimeMs_;
        private long touchUserActivityCount_;
        private long uptimeBatteryMs_;
        private long uptimeScreenOffBatteryMs_;
        private long userCpuTimeMs_;
        private Timer vibrator_;
        private Timer video_;
        private long wifiFullLockMs_;
        private long wifiIdleMs_;
        private long wifiMulticastMs_;
        private long wifiPowerMams_;
        private long wifiRunningMs_;
        private long wifiRxBytes_;
        private long wifiRxMs_;
        private long wifiRxPackets_;
        private Timer wifiScan_;
        private long wifiTxBytes_;
        private long wifiTxMs_;
        private long wifiTxPackets_;
        private Internal.ProtobufList<Timer> wakelocksFull_ = emptyProtobufList();
        private Internal.ProtobufList<Timer> wakelocksPartial_ = emptyProtobufList();
        private Internal.ProtobufList<Timer> wakelocksWindow_ = emptyProtobufList();
        private Internal.ProtobufList<Timer> wakelocksDraw_ = emptyProtobufList();
        private Internal.ProtobufList<Timer> syncs_ = emptyProtobufList();
        private Internal.ProtobufList<Timer> jobs_ = emptyProtobufList();
        private Internal.ProtobufList<Timer> sensors_ = emptyProtobufList();
        private Internal.ProtobufList<PidHealthProto> statsPids_ = emptyProtobufList();
        private Internal.ProtobufList<ProcessHealthProto> statsProcesses_ = emptyProtobufList();
        private Internal.ProtobufList<PackageHealthProto> statsPackages_ = emptyProtobufList();

        private UidHealthProto() {
        }

        public boolean hasRealtimeBatteryMs() {
            return (this.bitField0_ & 1) != 0;
        }

        public long getRealtimeBatteryMs() {
            return this.realtimeBatteryMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRealtimeBatteryMs(long value) {
            this.bitField0_ |= 1;
            this.realtimeBatteryMs_ = value;
        }

        public boolean hasUptimeBatteryMs() {
            return (this.bitField0_ & 2) != 0;
        }

        public long getUptimeBatteryMs() {
            return this.uptimeBatteryMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUptimeBatteryMs(long value) {
            this.bitField0_ |= 2;
            this.uptimeBatteryMs_ = value;
        }

        public boolean hasRealtimeScreenOffBatteryMs() {
            return (this.bitField0_ & 4) != 0;
        }

        public long getRealtimeScreenOffBatteryMs() {
            return this.realtimeScreenOffBatteryMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRealtimeScreenOffBatteryMs(long value) {
            this.bitField0_ |= 4;
            this.realtimeScreenOffBatteryMs_ = value;
        }

        public boolean hasUptimeScreenOffBatteryMs() {
            return (this.bitField0_ & 8) != 0;
        }

        public long getUptimeScreenOffBatteryMs() {
            return this.uptimeScreenOffBatteryMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUptimeScreenOffBatteryMs(long value) {
            this.bitField0_ |= 8;
            this.uptimeScreenOffBatteryMs_ = value;
        }

        public List<Timer> getWakelocksFullList() {
            return this.wakelocksFull_;
        }

        public int getWakelocksFullCount() {
            return this.wakelocksFull_.size();
        }

        public Timer getWakelocksFull(int index) {
            return this.wakelocksFull_.get(index);
        }

        private void ensureWakelocksFullIsMutable() {
            if (!this.wakelocksFull_.isModifiable()) {
                this.wakelocksFull_ = GeneratedMessageLite.mutableCopy(this.wakelocksFull_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWakelocksFull(int index, Timer value) {
            value.getClass();
            ensureWakelocksFullIsMutable();
            this.wakelocksFull_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWakelocksFull(Iterable<? extends Timer> values) {
            ensureWakelocksFullIsMutable();
            AbstractMessageLite.addAll(values, this.wakelocksFull_);
        }

        public List<Timer> getWakelocksPartialList() {
            return this.wakelocksPartial_;
        }

        public int getWakelocksPartialCount() {
            return this.wakelocksPartial_.size();
        }

        public Timer getWakelocksPartial(int index) {
            return this.wakelocksPartial_.get(index);
        }

        private void ensureWakelocksPartialIsMutable() {
            if (!this.wakelocksPartial_.isModifiable()) {
                this.wakelocksPartial_ = GeneratedMessageLite.mutableCopy(this.wakelocksPartial_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWakelocksPartial(int index, Timer value) {
            value.getClass();
            ensureWakelocksPartialIsMutable();
            this.wakelocksPartial_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWakelocksPartial(Iterable<? extends Timer> values) {
            ensureWakelocksPartialIsMutable();
            AbstractMessageLite.addAll(values, this.wakelocksPartial_);
        }

        public List<Timer> getWakelocksWindowList() {
            return this.wakelocksWindow_;
        }

        public int getWakelocksWindowCount() {
            return this.wakelocksWindow_.size();
        }

        public Timer getWakelocksWindow(int index) {
            return this.wakelocksWindow_.get(index);
        }

        private void ensureWakelocksWindowIsMutable() {
            if (!this.wakelocksWindow_.isModifiable()) {
                this.wakelocksWindow_ = GeneratedMessageLite.mutableCopy(this.wakelocksWindow_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWakelocksWindow(int index, Timer value) {
            value.getClass();
            ensureWakelocksWindowIsMutable();
            this.wakelocksWindow_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWakelocksWindow(Iterable<? extends Timer> values) {
            ensureWakelocksWindowIsMutable();
            AbstractMessageLite.addAll(values, this.wakelocksWindow_);
        }

        public List<Timer> getWakelocksDrawList() {
            return this.wakelocksDraw_;
        }

        public int getWakelocksDrawCount() {
            return this.wakelocksDraw_.size();
        }

        public Timer getWakelocksDraw(int index) {
            return this.wakelocksDraw_.get(index);
        }

        private void ensureWakelocksDrawIsMutable() {
            if (!this.wakelocksDraw_.isModifiable()) {
                this.wakelocksDraw_ = GeneratedMessageLite.mutableCopy(this.wakelocksDraw_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWakelocksDraw(int index, Timer value) {
            value.getClass();
            ensureWakelocksDrawIsMutable();
            this.wakelocksDraw_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWakelocksDraw(Iterable<? extends Timer> values) {
            ensureWakelocksDrawIsMutable();
            AbstractMessageLite.addAll(values, this.wakelocksDraw_);
        }

        public List<Timer> getSyncsList() {
            return this.syncs_;
        }

        public int getSyncsCount() {
            return this.syncs_.size();
        }

        public Timer getSyncs(int index) {
            return this.syncs_.get(index);
        }

        private void ensureSyncsIsMutable() {
            if (!this.syncs_.isModifiable()) {
                this.syncs_ = GeneratedMessageLite.mutableCopy(this.syncs_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyncs(int index, Timer value) {
            value.getClass();
            ensureSyncsIsMutable();
            this.syncs_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllSyncs(Iterable<? extends Timer> values) {
            ensureSyncsIsMutable();
            AbstractMessageLite.addAll(values, this.syncs_);
        }

        public List<Timer> getJobsList() {
            return this.jobs_;
        }

        public int getJobsCount() {
            return this.jobs_.size();
        }

        public Timer getJobs(int index) {
            return this.jobs_.get(index);
        }

        private void ensureJobsIsMutable() {
            if (!this.jobs_.isModifiable()) {
                this.jobs_ = GeneratedMessageLite.mutableCopy(this.jobs_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJobs(int index, Timer value) {
            value.getClass();
            ensureJobsIsMutable();
            this.jobs_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllJobs(Iterable<? extends Timer> values) {
            ensureJobsIsMutable();
            AbstractMessageLite.addAll(values, this.jobs_);
        }

        public boolean hasGpsSensor() {
            return (this.bitField0_ & 16) != 0;
        }

        public Timer getGpsSensor() {
            Timer timer = this.gpsSensor_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGpsSensor(Timer value) {
            value.getClass();
            this.gpsSensor_ = value;
            this.bitField0_ |= 16;
        }

        public List<Timer> getSensorsList() {
            return this.sensors_;
        }

        public int getSensorsCount() {
            return this.sensors_.size();
        }

        public Timer getSensors(int index) {
            return this.sensors_.get(index);
        }

        private void ensureSensorsIsMutable() {
            if (!this.sensors_.isModifiable()) {
                this.sensors_ = GeneratedMessageLite.mutableCopy(this.sensors_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSensors(int index, Timer value) {
            value.getClass();
            ensureSensorsIsMutable();
            this.sensors_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllSensors(Iterable<? extends Timer> values) {
            ensureSensorsIsMutable();
            AbstractMessageLite.addAll(values, this.sensors_);
        }

        public int getStatsPidsCount() {
            return this.statsPids_.size();
        }

        public List<ProcessHealthProto> getStatsProcessesList() {
            return this.statsProcesses_;
        }

        public int getStatsProcessesCount() {
            return this.statsProcesses_.size();
        }

        private void ensureStatsProcessesIsMutable() {
            if (!this.statsProcesses_.isModifiable()) {
                this.statsProcesses_ = GeneratedMessageLite.mutableCopy(this.statsProcesses_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllStatsProcesses(Iterable<? extends ProcessHealthProto> values) {
            ensureStatsProcessesIsMutable();
            AbstractMessageLite.addAll(values, this.statsProcesses_);
        }

        public List<PackageHealthProto> getStatsPackagesList() {
            return this.statsPackages_;
        }

        public int getStatsPackagesCount() {
            return this.statsPackages_.size();
        }

        private void ensureStatsPackagesIsMutable() {
            if (!this.statsPackages_.isModifiable()) {
                this.statsPackages_ = GeneratedMessageLite.mutableCopy(this.statsPackages_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllStatsPackages(Iterable<? extends PackageHealthProto> values) {
            ensureStatsPackagesIsMutable();
            AbstractMessageLite.addAll(values, this.statsPackages_);
        }

        public boolean hasWifiIdleMs() {
            return (this.bitField0_ & 32) != 0;
        }

        public long getWifiIdleMs() {
            return this.wifiIdleMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiIdleMs(long value) {
            this.bitField0_ |= 32;
            this.wifiIdleMs_ = value;
        }

        public boolean hasWifiRxMs() {
            return (this.bitField0_ & 64) != 0;
        }

        public long getWifiRxMs() {
            return this.wifiRxMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiRxMs(long value) {
            this.bitField0_ |= 64;
            this.wifiRxMs_ = value;
        }

        public boolean hasWifiTxMs() {
            return (this.bitField0_ & 128) != 0;
        }

        public long getWifiTxMs() {
            return this.wifiTxMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiTxMs(long value) {
            this.bitField0_ |= 128;
            this.wifiTxMs_ = value;
        }

        public boolean hasWifiPowerMams() {
            return (this.bitField0_ & 256) != 0;
        }

        public long getWifiPowerMams() {
            return this.wifiPowerMams_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiPowerMams(long value) {
            this.bitField0_ |= 256;
            this.wifiPowerMams_ = value;
        }

        public boolean hasBluetoothIdleMs() {
            return (this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0;
        }

        public long getBluetoothIdleMs() {
            return this.bluetoothIdleMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBluetoothIdleMs(long value) {
            this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
            this.bluetoothIdleMs_ = value;
        }

        public boolean hasBluetoothRxMs() {
            return (this.bitField0_ & 1024) != 0;
        }

        public long getBluetoothRxMs() {
            return this.bluetoothRxMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBluetoothRxMs(long value) {
            this.bitField0_ |= 1024;
            this.bluetoothRxMs_ = value;
        }

        public boolean hasBluetoothTxMs() {
            return (this.bitField0_ & 2048) != 0;
        }

        public long getBluetoothTxMs() {
            return this.bluetoothTxMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBluetoothTxMs(long value) {
            this.bitField0_ |= 2048;
            this.bluetoothTxMs_ = value;
        }

        public boolean hasBluetoothPowerMams() {
            return (this.bitField0_ & 4096) != 0;
        }

        public long getBluetoothPowerMams() {
            return this.bluetoothPowerMams_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBluetoothPowerMams(long value) {
            this.bitField0_ |= 4096;
            this.bluetoothPowerMams_ = value;
        }

        public boolean hasMobileIdleMs() {
            return (this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0;
        }

        public long getMobileIdleMs() {
            return this.mobileIdleMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMobileIdleMs(long value) {
            this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
            this.mobileIdleMs_ = value;
        }

        public boolean hasMobileRxMs() {
            return (this.bitField0_ & 16384) != 0;
        }

        public long getMobileRxMs() {
            return this.mobileRxMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMobileRxMs(long value) {
            this.bitField0_ |= 16384;
            this.mobileRxMs_ = value;
        }

        public boolean hasMobileTxMs() {
            return (this.bitField0_ & 32768) != 0;
        }

        public long getMobileTxMs() {
            return this.mobileTxMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMobileTxMs(long value) {
            this.bitField0_ |= 32768;
            this.mobileTxMs_ = value;
        }

        public boolean hasMobilePowerMams() {
            return (this.bitField0_ & 65536) != 0;
        }

        public long getMobilePowerMams() {
            return this.mobilePowerMams_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMobilePowerMams(long value) {
            this.bitField0_ |= 65536;
            this.mobilePowerMams_ = value;
        }

        public boolean hasWifiRunningMs() {
            return (this.bitField0_ & 131072) != 0;
        }

        public long getWifiRunningMs() {
            return this.wifiRunningMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiRunningMs(long value) {
            this.bitField0_ |= 131072;
            this.wifiRunningMs_ = value;
        }

        public boolean hasWifiFullLockMs() {
            return (this.bitField0_ & 262144) != 0;
        }

        public long getWifiFullLockMs() {
            return this.wifiFullLockMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiFullLockMs(long value) {
            this.bitField0_ |= 262144;
            this.wifiFullLockMs_ = value;
        }

        public boolean hasWifiScan() {
            return (this.bitField0_ & 524288) != 0;
        }

        public Timer getWifiScan() {
            Timer timer = this.wifiScan_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiScan(Timer value) {
            value.getClass();
            this.wifiScan_ = value;
            this.bitField0_ |= 524288;
        }

        public boolean hasWifiMulticastMs() {
            return (this.bitField0_ & 1048576) != 0;
        }

        public long getWifiMulticastMs() {
            return this.wifiMulticastMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiMulticastMs(long value) {
            this.bitField0_ |= 1048576;
            this.wifiMulticastMs_ = value;
        }

        public boolean hasAudio() {
            return (this.bitField0_ & 2097152) != 0;
        }

        public Timer getAudio() {
            Timer timer = this.audio_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAudio(Timer value) {
            value.getClass();
            this.audio_ = value;
            this.bitField0_ |= 2097152;
        }

        public boolean hasVideo() {
            return (this.bitField0_ & 4194304) != 0;
        }

        public Timer getVideo() {
            Timer timer = this.video_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideo(Timer value) {
            value.getClass();
            this.video_ = value;
            this.bitField0_ |= 4194304;
        }

        public boolean hasFlashlight() {
            return (this.bitField0_ & 8388608) != 0;
        }

        public Timer getFlashlight() {
            Timer timer = this.flashlight_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFlashlight(Timer value) {
            value.getClass();
            this.flashlight_ = value;
            this.bitField0_ |= 8388608;
        }

        public boolean hasCamera() {
            return (this.bitField0_ & 16777216) != 0;
        }

        public Timer getCamera() {
            Timer timer = this.camera_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCamera(Timer value) {
            value.getClass();
            this.camera_ = value;
            this.bitField0_ |= 16777216;
        }

        public boolean hasForegroundActivity() {
            return (this.bitField0_ & 33554432) != 0;
        }

        public Timer getForegroundActivity() {
            Timer timer = this.foregroundActivity_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setForegroundActivity(Timer value) {
            value.getClass();
            this.foregroundActivity_ = value;
            this.bitField0_ |= 33554432;
        }

        public boolean hasBluetoothScan() {
            return (this.bitField0_ & 67108864) != 0;
        }

        public Timer getBluetoothScan() {
            Timer timer = this.bluetoothScan_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBluetoothScan(Timer value) {
            value.getClass();
            this.bluetoothScan_ = value;
            this.bitField0_ |= 67108864;
        }

        public boolean hasProcessStateTopMs() {
            return (this.bitField0_ & 134217728) != 0;
        }

        public Timer getProcessStateTopMs() {
            Timer timer = this.processStateTopMs_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProcessStateTopMs(Timer value) {
            value.getClass();
            this.processStateTopMs_ = value;
            this.bitField0_ |= 134217728;
        }

        public boolean hasProcessStateForegroundServiceMs() {
            return (this.bitField0_ & 268435456) != 0;
        }

        public Timer getProcessStateForegroundServiceMs() {
            Timer timer = this.processStateForegroundServiceMs_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProcessStateForegroundServiceMs(Timer value) {
            value.getClass();
            this.processStateForegroundServiceMs_ = value;
            this.bitField0_ |= 268435456;
        }

        public boolean hasProcessStateTopSleepingMs() {
            return (this.bitField0_ & 536870912) != 0;
        }

        public Timer getProcessStateTopSleepingMs() {
            Timer timer = this.processStateTopSleepingMs_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProcessStateTopSleepingMs(Timer value) {
            value.getClass();
            this.processStateTopSleepingMs_ = value;
            this.bitField0_ |= 536870912;
        }

        public boolean hasProcessStateForegroundMs() {
            return (this.bitField0_ & 1073741824) != 0;
        }

        public Timer getProcessStateForegroundMs() {
            Timer timer = this.processStateForegroundMs_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProcessStateForegroundMs(Timer value) {
            value.getClass();
            this.processStateForegroundMs_ = value;
            this.bitField0_ |= 1073741824;
        }

        public boolean hasProcessStateBackgroundMs() {
            return (this.bitField0_ & RecyclerView.UNDEFINED_DURATION) != 0;
        }

        public Timer getProcessStateBackgroundMs() {
            Timer timer = this.processStateBackgroundMs_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProcessStateBackgroundMs(Timer value) {
            value.getClass();
            this.processStateBackgroundMs_ = value;
            this.bitField0_ |= RecyclerView.UNDEFINED_DURATION;
        }

        public boolean hasProcessStateCachedMs() {
            return (this.bitField1_ & 1) != 0;
        }

        public Timer getProcessStateCachedMs() {
            Timer timer = this.processStateCachedMs_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProcessStateCachedMs(Timer value) {
            value.getClass();
            this.processStateCachedMs_ = value;
            this.bitField1_ |= 1;
        }

        public boolean hasVibrator() {
            return (this.bitField1_ & 2) != 0;
        }

        public Timer getVibrator() {
            Timer timer = this.vibrator_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVibrator(Timer value) {
            value.getClass();
            this.vibrator_ = value;
            this.bitField1_ |= 2;
        }

        public boolean hasOtherUserActivityCount() {
            return (this.bitField1_ & 4) != 0;
        }

        public long getOtherUserActivityCount() {
            return this.otherUserActivityCount_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOtherUserActivityCount(long value) {
            this.bitField1_ |= 4;
            this.otherUserActivityCount_ = value;
        }

        public boolean hasButtonUserActivityCount() {
            return (this.bitField1_ & 8) != 0;
        }

        public long getButtonUserActivityCount() {
            return this.buttonUserActivityCount_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setButtonUserActivityCount(long value) {
            this.bitField1_ |= 8;
            this.buttonUserActivityCount_ = value;
        }

        public boolean hasTouchUserActivityCount() {
            return (this.bitField1_ & 16) != 0;
        }

        public long getTouchUserActivityCount() {
            return this.touchUserActivityCount_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTouchUserActivityCount(long value) {
            this.bitField1_ |= 16;
            this.touchUserActivityCount_ = value;
        }

        public boolean hasMobileRxBytes() {
            return (this.bitField1_ & 32) != 0;
        }

        public long getMobileRxBytes() {
            return this.mobileRxBytes_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMobileRxBytes(long value) {
            this.bitField1_ |= 32;
            this.mobileRxBytes_ = value;
        }

        public boolean hasMobileTxBytes() {
            return (this.bitField1_ & 64) != 0;
        }

        public long getMobileTxBytes() {
            return this.mobileTxBytes_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMobileTxBytes(long value) {
            this.bitField1_ |= 64;
            this.mobileTxBytes_ = value;
        }

        public boolean hasWifiRxBytes() {
            return (this.bitField1_ & 128) != 0;
        }

        public long getWifiRxBytes() {
            return this.wifiRxBytes_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiRxBytes(long value) {
            this.bitField1_ |= 128;
            this.wifiRxBytes_ = value;
        }

        public boolean hasWifiTxBytes() {
            return (this.bitField1_ & 256) != 0;
        }

        public long getWifiTxBytes() {
            return this.wifiTxBytes_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiTxBytes(long value) {
            this.bitField1_ |= 256;
            this.wifiTxBytes_ = value;
        }

        public boolean hasBluetoothRxBytes() {
            return (this.bitField1_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0;
        }

        public long getBluetoothRxBytes() {
            return this.bluetoothRxBytes_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBluetoothRxBytes(long value) {
            this.bitField1_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
            this.bluetoothRxBytes_ = value;
        }

        public boolean hasBluetoothTxBytes() {
            return (this.bitField1_ & 1024) != 0;
        }

        public long getBluetoothTxBytes() {
            return this.bluetoothTxBytes_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBluetoothTxBytes(long value) {
            this.bitField1_ |= 1024;
            this.bluetoothTxBytes_ = value;
        }

        public boolean hasMobileRxPackets() {
            return (this.bitField1_ & 2048) != 0;
        }

        public long getMobileRxPackets() {
            return this.mobileRxPackets_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMobileRxPackets(long value) {
            this.bitField1_ |= 2048;
            this.mobileRxPackets_ = value;
        }

        public boolean hasMobileTxPackets() {
            return (this.bitField1_ & 4096) != 0;
        }

        public long getMobileTxPackets() {
            return this.mobileTxPackets_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMobileTxPackets(long value) {
            this.bitField1_ |= 4096;
            this.mobileTxPackets_ = value;
        }

        public boolean hasWifiRxPackets() {
            return (this.bitField1_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0;
        }

        public long getWifiRxPackets() {
            return this.wifiRxPackets_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiRxPackets(long value) {
            this.bitField1_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
            this.wifiRxPackets_ = value;
        }

        public boolean hasWifiTxPackets() {
            return (this.bitField1_ & 16384) != 0;
        }

        public long getWifiTxPackets() {
            return this.wifiTxPackets_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiTxPackets(long value) {
            this.bitField1_ |= 16384;
            this.wifiTxPackets_ = value;
        }

        public boolean hasBluetoothRxPackets() {
            return (this.bitField1_ & 32768) != 0;
        }

        public long getBluetoothRxPackets() {
            return this.bluetoothRxPackets_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBluetoothRxPackets(long value) {
            this.bitField1_ |= 32768;
            this.bluetoothRxPackets_ = value;
        }

        public boolean hasBluetoothTxPackets() {
            return (this.bitField1_ & 65536) != 0;
        }

        public long getBluetoothTxPackets() {
            return this.bluetoothTxPackets_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBluetoothTxPackets(long value) {
            this.bitField1_ |= 65536;
            this.bluetoothTxPackets_ = value;
        }

        public boolean hasMobileRadioActive() {
            return (this.bitField1_ & 131072) != 0;
        }

        public Timer getMobileRadioActive() {
            Timer timer = this.mobileRadioActive_;
            return timer == null ? Timer.getDefaultInstance() : timer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMobileRadioActive(Timer value) {
            value.getClass();
            this.mobileRadioActive_ = value;
            this.bitField1_ |= 131072;
        }

        public boolean hasUserCpuTimeMs() {
            return (this.bitField1_ & 262144) != 0;
        }

        public long getUserCpuTimeMs() {
            return this.userCpuTimeMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUserCpuTimeMs(long value) {
            this.bitField1_ |= 262144;
            this.userCpuTimeMs_ = value;
        }

        public boolean hasSystemCpuTimeMs() {
            return (this.bitField1_ & 524288) != 0;
        }

        public long getSystemCpuTimeMs() {
            return this.systemCpuTimeMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSystemCpuTimeMs(long value) {
            this.bitField1_ |= 524288;
            this.systemCpuTimeMs_ = value;
        }

        public boolean hasCpuPowerMams() {
            return (this.bitField1_ & 1048576) != 0;
        }

        public long getCpuPowerMams() {
            return this.cpuPowerMams_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCpuPowerMams(long value) {
            this.bitField1_ |= 1048576;
            this.cpuPowerMams_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<UidHealthProto, UidHealthProto.Builder> implements UidHealthProtoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(UidHealthProto.DEFAULT_INSTANCE);
            }

            public Builder setRealtimeBatteryMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setRealtimeBatteryMs(value);
                return this;
            }

            public Builder setUptimeBatteryMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setUptimeBatteryMs(value);
                return this;
            }

            public Builder setRealtimeScreenOffBatteryMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setRealtimeScreenOffBatteryMs(value);
                return this;
            }

            public Builder setUptimeScreenOffBatteryMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setUptimeScreenOffBatteryMs(value);
                return this;
            }

            public List<Timer> getWakelocksFullList() {
                return Collections.unmodifiableList(((UidHealthProto) this.instance).getWakelocksFullList());
            }

            public int getWakelocksFullCount() {
                return ((UidHealthProto) this.instance).getWakelocksFullCount();
            }

            public Timer getWakelocksFull(int index) {
                return ((UidHealthProto) this.instance).getWakelocksFull(index);
            }

            public Builder setWakelocksFull(int index, Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWakelocksFull(index, value);
                return this;
            }

            public Builder addAllWakelocksFull(Iterable<? extends Timer> values) {
                copyOnWrite();
                ((UidHealthProto) this.instance).addAllWakelocksFull(values);
                return this;
            }

            public List<Timer> getWakelocksPartialList() {
                return Collections.unmodifiableList(((UidHealthProto) this.instance).getWakelocksPartialList());
            }

            public int getWakelocksPartialCount() {
                return ((UidHealthProto) this.instance).getWakelocksPartialCount();
            }

            public Timer getWakelocksPartial(int index) {
                return ((UidHealthProto) this.instance).getWakelocksPartial(index);
            }

            public Builder setWakelocksPartial(int index, Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWakelocksPartial(index, value);
                return this;
            }

            public Builder addAllWakelocksPartial(Iterable<? extends Timer> values) {
                copyOnWrite();
                ((UidHealthProto) this.instance).addAllWakelocksPartial(values);
                return this;
            }

            public List<Timer> getWakelocksWindowList() {
                return Collections.unmodifiableList(((UidHealthProto) this.instance).getWakelocksWindowList());
            }

            public int getWakelocksWindowCount() {
                return ((UidHealthProto) this.instance).getWakelocksWindowCount();
            }

            public Timer getWakelocksWindow(int index) {
                return ((UidHealthProto) this.instance).getWakelocksWindow(index);
            }

            public Builder setWakelocksWindow(int index, Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWakelocksWindow(index, value);
                return this;
            }

            public Builder addAllWakelocksWindow(Iterable<? extends Timer> values) {
                copyOnWrite();
                ((UidHealthProto) this.instance).addAllWakelocksWindow(values);
                return this;
            }

            public List<Timer> getWakelocksDrawList() {
                return Collections.unmodifiableList(((UidHealthProto) this.instance).getWakelocksDrawList());
            }

            public int getWakelocksDrawCount() {
                return ((UidHealthProto) this.instance).getWakelocksDrawCount();
            }

            public Timer getWakelocksDraw(int index) {
                return ((UidHealthProto) this.instance).getWakelocksDraw(index);
            }

            public Builder setWakelocksDraw(int index, Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWakelocksDraw(index, value);
                return this;
            }

            public Builder addAllWakelocksDraw(Iterable<? extends Timer> values) {
                copyOnWrite();
                ((UidHealthProto) this.instance).addAllWakelocksDraw(values);
                return this;
            }

            public List<Timer> getSyncsList() {
                return Collections.unmodifiableList(((UidHealthProto) this.instance).getSyncsList());
            }

            public int getSyncsCount() {
                return ((UidHealthProto) this.instance).getSyncsCount();
            }

            public Timer getSyncs(int index) {
                return ((UidHealthProto) this.instance).getSyncs(index);
            }

            public Builder setSyncs(int index, Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setSyncs(index, value);
                return this;
            }

            public Builder addAllSyncs(Iterable<? extends Timer> values) {
                copyOnWrite();
                ((UidHealthProto) this.instance).addAllSyncs(values);
                return this;
            }

            public List<Timer> getJobsList() {
                return Collections.unmodifiableList(((UidHealthProto) this.instance).getJobsList());
            }

            public int getJobsCount() {
                return ((UidHealthProto) this.instance).getJobsCount();
            }

            public Timer getJobs(int index) {
                return ((UidHealthProto) this.instance).getJobs(index);
            }

            public Builder setJobs(int index, Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setJobs(index, value);
                return this;
            }

            public Builder addAllJobs(Iterable<? extends Timer> values) {
                copyOnWrite();
                ((UidHealthProto) this.instance).addAllJobs(values);
                return this;
            }

            public Builder setGpsSensor(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setGpsSensor(value);
                return this;
            }

            public List<Timer> getSensorsList() {
                return Collections.unmodifiableList(((UidHealthProto) this.instance).getSensorsList());
            }

            public int getSensorsCount() {
                return ((UidHealthProto) this.instance).getSensorsCount();
            }

            public Timer getSensors(int index) {
                return ((UidHealthProto) this.instance).getSensors(index);
            }

            public Builder setSensors(int index, Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setSensors(index, value);
                return this;
            }

            public Builder addAllSensors(Iterable<? extends Timer> values) {
                copyOnWrite();
                ((UidHealthProto) this.instance).addAllSensors(values);
                return this;
            }

            public Builder addAllStatsProcesses(Iterable<? extends ProcessHealthProto> values) {
                copyOnWrite();
                ((UidHealthProto) this.instance).addAllStatsProcesses(values);
                return this;
            }

            public Builder addAllStatsPackages(Iterable<? extends PackageHealthProto> values) {
                copyOnWrite();
                ((UidHealthProto) this.instance).addAllStatsPackages(values);
                return this;
            }

            public Builder setWifiIdleMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiIdleMs(value);
                return this;
            }

            public Builder setWifiRxMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiRxMs(value);
                return this;
            }

            public Builder setWifiTxMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiTxMs(value);
                return this;
            }

            public Builder setWifiPowerMams(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiPowerMams(value);
                return this;
            }

            public Builder setBluetoothIdleMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setBluetoothIdleMs(value);
                return this;
            }

            public Builder setBluetoothRxMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setBluetoothRxMs(value);
                return this;
            }

            public Builder setBluetoothTxMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setBluetoothTxMs(value);
                return this;
            }

            public Builder setBluetoothPowerMams(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setBluetoothPowerMams(value);
                return this;
            }

            public Builder setMobileIdleMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setMobileIdleMs(value);
                return this;
            }

            public Builder setMobileRxMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setMobileRxMs(value);
                return this;
            }

            public Builder setMobileTxMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setMobileTxMs(value);
                return this;
            }

            public Builder setMobilePowerMams(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setMobilePowerMams(value);
                return this;
            }

            public Builder setWifiRunningMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiRunningMs(value);
                return this;
            }

            public Builder setWifiFullLockMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiFullLockMs(value);
                return this;
            }

            public Builder setWifiScan(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiScan(value);
                return this;
            }

            public Builder setWifiMulticastMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiMulticastMs(value);
                return this;
            }

            public Builder setAudio(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setAudio(value);
                return this;
            }

            public Builder setVideo(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setVideo(value);
                return this;
            }

            public Builder setFlashlight(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setFlashlight(value);
                return this;
            }

            public Builder setCamera(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setCamera(value);
                return this;
            }

            public Builder setForegroundActivity(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setForegroundActivity(value);
                return this;
            }

            public Builder setBluetoothScan(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setBluetoothScan(value);
                return this;
            }

            public Builder setProcessStateTopMs(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setProcessStateTopMs(value);
                return this;
            }

            public Builder setProcessStateForegroundServiceMs(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setProcessStateForegroundServiceMs(value);
                return this;
            }

            public Builder setProcessStateTopSleepingMs(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setProcessStateTopSleepingMs(value);
                return this;
            }

            public Builder setProcessStateForegroundMs(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setProcessStateForegroundMs(value);
                return this;
            }

            public Builder setProcessStateBackgroundMs(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setProcessStateBackgroundMs(value);
                return this;
            }

            public Builder setProcessStateCachedMs(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setProcessStateCachedMs(value);
                return this;
            }

            public Builder setVibrator(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setVibrator(value);
                return this;
            }

            public Builder setOtherUserActivityCount(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setOtherUserActivityCount(value);
                return this;
            }

            public Builder setButtonUserActivityCount(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setButtonUserActivityCount(value);
                return this;
            }

            public Builder setTouchUserActivityCount(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setTouchUserActivityCount(value);
                return this;
            }

            public Builder setMobileRxBytes(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setMobileRxBytes(value);
                return this;
            }

            public Builder setMobileTxBytes(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setMobileTxBytes(value);
                return this;
            }

            public Builder setWifiRxBytes(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiRxBytes(value);
                return this;
            }

            public Builder setWifiTxBytes(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiTxBytes(value);
                return this;
            }

            public Builder setBluetoothRxBytes(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setBluetoothRxBytes(value);
                return this;
            }

            public Builder setBluetoothTxBytes(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setBluetoothTxBytes(value);
                return this;
            }

            public Builder setMobileRxPackets(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setMobileRxPackets(value);
                return this;
            }

            public Builder setMobileTxPackets(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setMobileTxPackets(value);
                return this;
            }

            public Builder setWifiRxPackets(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiRxPackets(value);
                return this;
            }

            public Builder setWifiTxPackets(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setWifiTxPackets(value);
                return this;
            }

            public Builder setBluetoothRxPackets(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setBluetoothRxPackets(value);
                return this;
            }

            public Builder setBluetoothTxPackets(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setBluetoothTxPackets(value);
                return this;
            }

            public Builder setMobileRadioActive(Timer value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setMobileRadioActive(value);
                return this;
            }

            public Builder setUserCpuTimeMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setUserCpuTimeMs(value);
                return this;
            }

            public Builder setSystemCpuTimeMs(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setSystemCpuTimeMs(value);
                return this;
            }

            public Builder setCpuPowerMams(long value) {
                copyOnWrite();
                ((UidHealthProto) this.instance).setCpuPowerMams(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new UidHealthProto();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001?\u0000\u0002\u0001@?\u0000\n\u0000\u0001\u0002\u0000\u0002\u0002\u0001\u0003\u0002\u0002\u0004\u0002\u0003\u0005\u001b\u0006\u001b\u0007\u001b\b\u001b\t\u001b\n\u001b\u000b\t\u0004\f\u001b\r\u001b\u000e\u001b\u000f\u001b\u0010\u0002\u0005\u0011\u0002\u0006\u0012\u0002\u0007\u0013\u0002\b\u0014\u0002\t\u0015\u0002\n\u0016\u0002\u000b\u0017\u0002\f\u0018\u0002\r\u0019\u0002\u000e\u001a\u0002\u000f\u001b\u0002\u0010\u001c\u0002\u0011\u001d\u0002\u0012\u001e\t\u0013\u001f\u0002\u0014 \t\u0015!\t\u0016\"\t\u0017#\t\u0018$\t\u0019%\t\u001a&\t\u001b'\t\u001c(\t\u001d)\t\u001e*\t\u001f+\t ,\t!-\u0002\".\u0002#/\u0002$0\u0002%1\u0002&2\u0002'3\u0002(4\u0002)5\u0002*6\u0002+7\u0002,8\u0002-9\u0002.:\u0002/;\u00020=\t1>\u00022?\u00023@\u00024", new Object[]{"bitField0_", "bitField1_", "realtimeBatteryMs_", "uptimeBatteryMs_", "realtimeScreenOffBatteryMs_", "uptimeScreenOffBatteryMs_", "wakelocksFull_", Timer.class, "wakelocksPartial_", Timer.class, "wakelocksWindow_", Timer.class, "wakelocksDraw_", Timer.class, "syncs_", Timer.class, "jobs_", Timer.class, "gpsSensor_", "sensors_", Timer.class, "statsPids_", PidHealthProto.class, "statsProcesses_", ProcessHealthProto.class, "statsPackages_", PackageHealthProto.class, "wifiIdleMs_", "wifiRxMs_", "wifiTxMs_", "wifiPowerMams_", "bluetoothIdleMs_", "bluetoothRxMs_", "bluetoothTxMs_", "bluetoothPowerMams_", "mobileIdleMs_", "mobileRxMs_", "mobileTxMs_", "mobilePowerMams_", "wifiRunningMs_", "wifiFullLockMs_", "wifiScan_", "wifiMulticastMs_", "audio_", "video_", "flashlight_", "camera_", "foregroundActivity_", "bluetoothScan_", "processStateTopMs_", "processStateForegroundServiceMs_", "processStateTopSleepingMs_", "processStateForegroundMs_", "processStateBackgroundMs_", "processStateCachedMs_", "vibrator_", "otherUserActivityCount_", "buttonUserActivityCount_", "touchUserActivityCount_", "mobileRxBytes_", "mobileTxBytes_", "wifiRxBytes_", "wifiTxBytes_", "bluetoothRxBytes_", "bluetoothTxBytes_", "mobileRxPackets_", "mobileTxPackets_", "wifiRxPackets_", "wifiTxPackets_", "bluetoothRxPackets_", "bluetoothTxPackets_", "mobileRadioActive_", "userCpuTimeMs_", "systemCpuTimeMs_", "cpuPowerMams_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<UidHealthProto> parser = PARSER;
                    if (parser == null) {
                        synchronized (UidHealthProto.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            UidHealthProto uidHealthProto = new UidHealthProto();
            DEFAULT_INSTANCE = uidHealthProto;
            GeneratedMessageLite.registerDefaultInstance(UidHealthProto.class, uidHealthProto);
        }

        public static UidHealthProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class PidHealthProto extends GeneratedMessageLite<PidHealthProto, PidHealthProto.Builder> implements PidHealthProtoOrBuilder {
        private static final PidHealthProto DEFAULT_INSTANCE;
        private static volatile Parser<PidHealthProto> PARSER;

        private PidHealthProto() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PidHealthProto, PidHealthProto.Builder> implements PidHealthProtoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PidHealthProto.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PidHealthProto();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PidHealthProto> parser = PARSER;
                    if (parser == null) {
                        synchronized (PidHealthProto.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PidHealthProto pidHealthProto = new PidHealthProto();
            DEFAULT_INSTANCE = pidHealthProto;
            GeneratedMessageLite.registerDefaultInstance(PidHealthProto.class, pidHealthProto);
        }
    }

    /* loaded from: classes2.dex */
    public static final class ProcessHealthProto extends GeneratedMessageLite<ProcessHealthProto, ProcessHealthProto.Builder> implements ProcessHealthProtoOrBuilder {
        private static final ProcessHealthProto DEFAULT_INSTANCE;
        private static volatile Parser<ProcessHealthProto> PARSER;
        private long anrCount_;
        private int bitField0_;
        private long crashesCount_;
        private long foregroundMs_;
        private HashedString name_;
        private long startsCount_;
        private long systemTimeMs_;
        private long userTimeMs_;

        private ProcessHealthProto() {
        }

        public boolean hasUserTimeMs() {
            return (this.bitField0_ & 1) != 0;
        }

        public long getUserTimeMs() {
            return this.userTimeMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUserTimeMs(long value) {
            this.bitField0_ |= 1;
            this.userTimeMs_ = value;
        }

        public boolean hasSystemTimeMs() {
            return (this.bitField0_ & 2) != 0;
        }

        public long getSystemTimeMs() {
            return this.systemTimeMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSystemTimeMs(long value) {
            this.bitField0_ |= 2;
            this.systemTimeMs_ = value;
        }

        public boolean hasStartsCount() {
            return (this.bitField0_ & 4) != 0;
        }

        public long getStartsCount() {
            return this.startsCount_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartsCount(long value) {
            this.bitField0_ |= 4;
            this.startsCount_ = value;
        }

        public boolean hasCrashesCount() {
            return (this.bitField0_ & 8) != 0;
        }

        public long getCrashesCount() {
            return this.crashesCount_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCrashesCount(long value) {
            this.bitField0_ |= 8;
            this.crashesCount_ = value;
        }

        public boolean hasAnrCount() {
            return (this.bitField0_ & 16) != 0;
        }

        public long getAnrCount() {
            return this.anrCount_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAnrCount(long value) {
            this.bitField0_ |= 16;
            this.anrCount_ = value;
        }

        public boolean hasForegroundMs() {
            return (this.bitField0_ & 32) != 0;
        }

        public long getForegroundMs() {
            return this.foregroundMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setForegroundMs(long value) {
            this.bitField0_ |= 32;
            this.foregroundMs_ = value;
        }

        public HashedString getName() {
            HashedString hashedString = this.name_;
            return hashedString == null ? HashedString.getDefaultInstance() : hashedString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(HashedString value) {
            value.getClass();
            this.name_ = value;
            this.bitField0_ |= 64;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ProcessHealthProto, ProcessHealthProto.Builder> implements ProcessHealthProtoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ProcessHealthProto.DEFAULT_INSTANCE);
            }

            public Builder setUserTimeMs(long value) {
                copyOnWrite();
                ((ProcessHealthProto) this.instance).setUserTimeMs(value);
                return this;
            }

            public Builder setSystemTimeMs(long value) {
                copyOnWrite();
                ((ProcessHealthProto) this.instance).setSystemTimeMs(value);
                return this;
            }

            public Builder setStartsCount(long value) {
                copyOnWrite();
                ((ProcessHealthProto) this.instance).setStartsCount(value);
                return this;
            }

            public Builder setCrashesCount(long value) {
                copyOnWrite();
                ((ProcessHealthProto) this.instance).setCrashesCount(value);
                return this;
            }

            public Builder setAnrCount(long value) {
                copyOnWrite();
                ((ProcessHealthProto) this.instance).setAnrCount(value);
                return this;
            }

            public Builder setForegroundMs(long value) {
                copyOnWrite();
                ((ProcessHealthProto) this.instance).setForegroundMs(value);
                return this;
            }

            public Builder setName(HashedString value) {
                copyOnWrite();
                ((ProcessHealthProto) this.instance).setName(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ProcessHealthProto();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0002\u0000\u0002\u0002\u0001\u0003\u0002\u0002\u0004\u0002\u0003\u0005\u0002\u0004\u0006\u0002\u0005\u0007\t\u0006", new Object[]{"bitField0_", "userTimeMs_", "systemTimeMs_", "startsCount_", "crashesCount_", "anrCount_", "foregroundMs_", "name_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ProcessHealthProto> parser = PARSER;
                    if (parser == null) {
                        synchronized (ProcessHealthProto.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            ProcessHealthProto processHealthProto = new ProcessHealthProto();
            DEFAULT_INSTANCE = processHealthProto;
            GeneratedMessageLite.registerDefaultInstance(ProcessHealthProto.class, processHealthProto);
        }
    }

    /* loaded from: classes2.dex */
    public static final class PackageHealthProto extends GeneratedMessageLite<PackageHealthProto, PackageHealthProto.Builder> implements PackageHealthProtoOrBuilder {
        private static final PackageHealthProto DEFAULT_INSTANCE;
        private static volatile Parser<PackageHealthProto> PARSER;
        private int bitField0_;
        private HashedString name_;
        private Internal.ProtobufList<ServiceHealthProto> statsServices_ = emptyProtobufList();
        private Internal.ProtobufList<Counter> wakeupAlarmsCount_ = emptyProtobufList();

        private PackageHealthProto() {
        }

        public List<ServiceHealthProto> getStatsServicesList() {
            return this.statsServices_;
        }

        public int getStatsServicesCount() {
            return this.statsServices_.size();
        }

        private void ensureStatsServicesIsMutable() {
            if (!this.statsServices_.isModifiable()) {
                this.statsServices_ = GeneratedMessageLite.mutableCopy(this.statsServices_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllStatsServices(Iterable<? extends ServiceHealthProto> values) {
            ensureStatsServicesIsMutable();
            AbstractMessageLite.addAll(values, this.statsServices_);
        }

        public List<Counter> getWakeupAlarmsCountList() {
            return this.wakeupAlarmsCount_;
        }

        public int getWakeupAlarmsCountCount() {
            return this.wakeupAlarmsCount_.size();
        }

        private void ensureWakeupAlarmsCountIsMutable() {
            if (!this.wakeupAlarmsCount_.isModifiable()) {
                this.wakeupAlarmsCount_ = GeneratedMessageLite.mutableCopy(this.wakeupAlarmsCount_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWakeupAlarmsCount(Iterable<? extends Counter> values) {
            ensureWakeupAlarmsCountIsMutable();
            AbstractMessageLite.addAll(values, this.wakeupAlarmsCount_);
        }

        public HashedString getName() {
            HashedString hashedString = this.name_;
            return hashedString == null ? HashedString.getDefaultInstance() : hashedString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(HashedString value) {
            value.getClass();
            this.name_ = value;
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PackageHealthProto, PackageHealthProto.Builder> implements PackageHealthProtoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PackageHealthProto.DEFAULT_INSTANCE);
            }

            public Builder addAllStatsServices(Iterable<? extends ServiceHealthProto> values) {
                copyOnWrite();
                ((PackageHealthProto) this.instance).addAllStatsServices(values);
                return this;
            }

            public Builder addAllWakeupAlarmsCount(Iterable<? extends Counter> values) {
                copyOnWrite();
                ((PackageHealthProto) this.instance).addAllWakeupAlarmsCount(values);
                return this;
            }

            public Builder setName(HashedString value) {
                copyOnWrite();
                ((PackageHealthProto) this.instance).setName(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PackageHealthProto();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003\t\u0000", new Object[]{"bitField0_", "statsServices_", ServiceHealthProto.class, "wakeupAlarmsCount_", Counter.class, "name_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PackageHealthProto> parser = PARSER;
                    if (parser == null) {
                        synchronized (PackageHealthProto.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PackageHealthProto packageHealthProto = new PackageHealthProto();
            DEFAULT_INSTANCE = packageHealthProto;
            GeneratedMessageLite.registerDefaultInstance(PackageHealthProto.class, packageHealthProto);
        }
    }

    /* loaded from: classes2.dex */
    public static final class ServiceHealthProto extends GeneratedMessageLite<ServiceHealthProto, ServiceHealthProto.Builder> implements ServiceHealthProtoOrBuilder {
        private static final ServiceHealthProto DEFAULT_INSTANCE;
        private static volatile Parser<ServiceHealthProto> PARSER;
        private int bitField0_;
        private int launchCount_;
        private HashedString name_;
        private int startServiceCount_;

        private ServiceHealthProto() {
        }

        public boolean hasStartServiceCount() {
            return (this.bitField0_ & 1) != 0;
        }

        public int getStartServiceCount() {
            return this.startServiceCount_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartServiceCount(int value) {
            this.bitField0_ |= 1;
            this.startServiceCount_ = value;
        }

        public boolean hasLaunchCount() {
            return (this.bitField0_ & 2) != 0;
        }

        public int getLaunchCount() {
            return this.launchCount_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLaunchCount(int value) {
            this.bitField0_ |= 2;
            this.launchCount_ = value;
        }

        public HashedString getName() {
            HashedString hashedString = this.name_;
            return hashedString == null ? HashedString.getDefaultInstance() : hashedString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(HashedString value) {
            value.getClass();
            this.name_ = value;
            this.bitField0_ |= 4;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ServiceHealthProto, ServiceHealthProto.Builder> implements ServiceHealthProtoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ServiceHealthProto.DEFAULT_INSTANCE);
            }

            public Builder setStartServiceCount(int value) {
                copyOnWrite();
                ((ServiceHealthProto) this.instance).setStartServiceCount(value);
                return this;
            }

            public Builder setLaunchCount(int value) {
                copyOnWrite();
                ((ServiceHealthProto) this.instance).setLaunchCount(value);
                return this;
            }

            public Builder setName(HashedString value) {
                copyOnWrite();
                ((ServiceHealthProto) this.instance).setName(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ServiceHealthProto();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\t\u0002", new Object[]{"bitField0_", "startServiceCount_", "launchCount_", "name_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ServiceHealthProto> parser = PARSER;
                    if (parser == null) {
                        synchronized (ServiceHealthProto.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            ServiceHealthProto serviceHealthProto = new ServiceHealthProto();
            DEFAULT_INSTANCE = serviceHealthProto;
            GeneratedMessageLite.registerDefaultInstance(ServiceHealthProto.class, serviceHealthProto);
        }
    }

    /* loaded from: classes2.dex */
    public static final class Timer extends GeneratedMessageLite<Timer, Timer.Builder> implements TimerOrBuilder {
        private static final Timer DEFAULT_INSTANCE;
        private static volatile Parser<Timer> PARSER;
        private int bitField0_;
        private int count_;
        private long durationMs_;
        private HashedString name_;

        private Timer() {
        }

        public int getCount() {
            return this.count_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCount(int value) {
            this.bitField0_ |= 1;
            this.count_ = value;
        }

        public long getDurationMs() {
            return this.durationMs_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDurationMs(long value) {
            this.bitField0_ |= 2;
            this.durationMs_ = value;
        }

        public HashedString getName() {
            HashedString hashedString = this.name_;
            return hashedString == null ? HashedString.getDefaultInstance() : hashedString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(HashedString value) {
            value.getClass();
            this.name_ = value;
            this.bitField0_ |= 4;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Timer, Timer.Builder> implements TimerOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Timer.DEFAULT_INSTANCE);
            }

            public int getCount() {
                return ((Timer) this.instance).getCount();
            }

            public Builder setCount(int value) {
                copyOnWrite();
                ((Timer) this.instance).setCount(value);
                return this;
            }

            public long getDurationMs() {
                return ((Timer) this.instance).getDurationMs();
            }

            public Builder setDurationMs(long value) {
                copyOnWrite();
                ((Timer) this.instance).setDurationMs(value);
                return this;
            }

            public Builder setName(HashedString value) {
                copyOnWrite();
                ((Timer) this.instance).setName(value);
                return this;
            }

            public Builder setName(HashedString.Builder builderForValue) {
                copyOnWrite();
                ((Timer) this.instance).setName(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Timer();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0002\u0001\u0003\t\u0002", new Object[]{"bitField0_", "count_", "durationMs_", "name_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Timer> parser = PARSER;
                    if (parser == null) {
                        synchronized (Timer.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Timer timer = new Timer();
            DEFAULT_INSTANCE = timer;
            GeneratedMessageLite.registerDefaultInstance(Timer.class, timer);
        }

        public static Timer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class Counter extends GeneratedMessageLite<Counter, Counter.Builder> implements CounterOrBuilder {
        private static final Counter DEFAULT_INSTANCE;
        private static volatile Parser<Counter> PARSER;
        private int bitField0_;
        private int count_;
        private HashedString name_;

        private Counter() {
        }

        public boolean hasCount() {
            return (this.bitField0_ & 1) != 0;
        }

        public int getCount() {
            return this.count_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCount(int value) {
            this.bitField0_ |= 1;
            this.count_ = value;
        }

        public HashedString getName() {
            HashedString hashedString = this.name_;
            return hashedString == null ? HashedString.getDefaultInstance() : hashedString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(HashedString value) {
            value.getClass();
            this.name_ = value;
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Counter, Counter.Builder> implements CounterOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Counter.DEFAULT_INSTANCE);
            }

            public Builder setCount(int value) {
                copyOnWrite();
                ((Counter) this.instance).setCount(value);
                return this;
            }

            public Builder setName(HashedString value) {
                copyOnWrite();
                ((Counter) this.instance).setName(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Counter();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0000\u0002\t\u0001", new Object[]{"bitField0_", "count_", "name_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Counter> parser = PARSER;
                    if (parser == null) {
                        synchronized (Counter.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Counter counter = new Counter();
            DEFAULT_INSTANCE = counter;
            GeneratedMessageLite.registerDefaultInstance(Counter.class, counter);
        }
    }

    /* loaded from: classes2.dex */
    public static final class HashedString extends GeneratedMessageLite<HashedString, HashedString.Builder> implements HashedStringOrBuilder {
        private static final HashedString DEFAULT_INSTANCE;
        private static volatile Parser<HashedString> PARSER;
        private int bitField0_;
        private long hash_;
        private String unhashedName_ = "";

        private HashedString() {
        }

        public boolean hasHash() {
            return (this.bitField0_ & 1) != 0;
        }

        public long getHash() {
            return this.hash_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHash(long value) {
            this.bitField0_ |= 1;
            this.hash_ = value;
        }

        public boolean hasUnhashedName() {
            return (this.bitField0_ & 2) != 0;
        }

        public String getUnhashedName() {
            return this.unhashedName_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUnhashedName(String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.unhashedName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUnhashedName() {
            this.bitField0_ &= -3;
            this.unhashedName_ = getDefaultInstance().getUnhashedName();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<HashedString, HashedString.Builder> implements HashedStringOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(HashedString.DEFAULT_INSTANCE);
            }

            public long getHash() {
                return ((HashedString) this.instance).getHash();
            }

            public Builder setHash(long value) {
                copyOnWrite();
                ((HashedString) this.instance).setHash(value);
                return this;
            }

            public String getUnhashedName() {
                return ((HashedString) this.instance).getUnhashedName();
            }

            public Builder setUnhashedName(String value) {
                copyOnWrite();
                ((HashedString) this.instance).setUnhashedName(value);
                return this;
            }

            public Builder clearUnhashedName() {
                copyOnWrite();
                ((HashedString) this.instance).clearUnhashedName();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new HashedString();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0005\u0000\u0002\b\u0001", new Object[]{"bitField0_", "hash_", "unhashedName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HashedString> parser = PARSER;
                    if (parser == null) {
                        synchronized (HashedString.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            HashedString hashedString = new HashedString();
            DEFAULT_INSTANCE = hashedString;
            GeneratedMessageLite.registerDefaultInstance(HashedString.class, hashedString);
        }

        public static HashedString getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
