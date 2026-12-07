package logs.proto.wireless.performance.mobile;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import logs.proto.wireless.performance.mobile.BatteryMetric;
import logs.proto.wireless.performance.mobile.CpuProfiling;
import logs.proto.wireless.performance.mobile.ExtensionMetric;
import logs.proto.wireless.performance.mobile.MemoryMetric;
import logs.proto.wireless.performance.mobile.NetworkMetric;
import logs.proto.wireless.performance.mobile.PrimesTraceOuterClass;
import logs.proto.wireless.performance.mobile.ProcessProto;

/* loaded from: classes2.dex */
public final class SystemHealthProto {

    /* loaded from: classes2.dex */
    public interface AccountableComponentOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ApplicationInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface CrashMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface DeviceInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface HistogramBucketOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface JankMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface MagicEyeMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface MemoryLeakMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ObjectInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PackageMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PrimesStatsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface StrictModeViolationMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SystemHealthMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface TimerMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class SystemHealthMetric extends GeneratedMessageLite<SystemHealthMetric, SystemHealthMetric.Builder> implements SystemHealthMetricOrBuilder {
        private static final SystemHealthMetric DEFAULT_INSTANCE;
        private static volatile Parser<SystemHealthMetric> PARSER;
        private AccountableComponent accountableComponent_;
        private ApplicationInfo applicationInfo_;
        private BatteryMetric.BatteryUsageMetric batteryUsageMetric_;
        private int bitField0_;
        private CpuProfiling.CpuProfilingMetric cpuProfilingMetric_;
        private CrashMetric crashMetric_;
        private DeviceInfo deviceInfo_;
        private long hashedCustomEventName_;
        private JankMetric jankMetric_;
        private MagicEyeMetric magicEyeMetric_;
        private MemoryLeakMetric memoryLeakMetric_;
        private MemoryMetric.MemoryUsageMetric memoryUsageMetric_;
        private ExtensionMetric.MetricExtension metricExtension_;
        private NetworkMetric.NetworkUsageMetric networkUsageMetric_;
        private PackageMetric packageMetric_;
        private PrimesStats primesStats_;
        private PrimesTraceOuterClass.PrimesTrace primesTrace_;
        private StrictModeViolationMetric strictModeViolation_;
        private TimerMetric timerMetric_;
        private byte memoizedIsInitialized = 2;
        private String customEventName_ = "";
        private String constantEventName_ = "";

        private SystemHealthMetric() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMemoryUsageMetric(MemoryMetric.MemoryUsageMetric value) {
            value.getClass();
            this.memoryUsageMetric_ = value;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHashedCustomEventName(long value) {
            this.bitField0_ |= 2;
            this.hashedCustomEventName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHashedCustomEventName() {
            this.bitField0_ &= -3;
            this.hashedCustomEventName_ = 0L;
        }

        public String getCustomEventName() {
            return this.customEventName_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCustomEventName(String value) {
            value.getClass();
            this.bitField0_ |= 4;
            this.customEventName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCustomEventName() {
            this.bitField0_ &= -5;
            this.customEventName_ = getDefaultInstance().getCustomEventName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimerMetric(TimerMetric value) {
            value.getClass();
            this.timerMetric_ = value;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setApplicationInfo(ApplicationInfo value) {
            value.getClass();
            this.applicationInfo_ = value;
            this.bitField0_ |= 16;
        }

        public boolean hasNetworkUsageMetric() {
            return (this.bitField0_ & 32) != 0;
        }

        public NetworkMetric.NetworkUsageMetric getNetworkUsageMetric() {
            NetworkMetric.NetworkUsageMetric networkUsageMetric = this.networkUsageMetric_;
            return networkUsageMetric == null ? NetworkMetric.NetworkUsageMetric.getDefaultInstance() : networkUsageMetric;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetworkUsageMetric(NetworkMetric.NetworkUsageMetric value) {
            value.getClass();
            this.networkUsageMetric_ = value;
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCrashMetric(CrashMetric value) {
            value.getClass();
            this.crashMetric_ = value;
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrimesStats(PrimesStats value) {
            value.getClass();
            this.primesStats_ = value;
            this.bitField0_ |= 128;
        }

        public boolean hasPackageMetric() {
            return (this.bitField0_ & 256) != 0;
        }

        public PackageMetric getPackageMetric() {
            PackageMetric packageMetric = this.packageMetric_;
            return packageMetric == null ? PackageMetric.getDefaultInstance() : packageMetric;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackageMetric(PackageMetric value) {
            value.getClass();
            this.packageMetric_ = value;
            this.bitField0_ |= 256;
        }

        public boolean hasBatteryUsageMetric() {
            return (this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0;
        }

        public BatteryMetric.BatteryUsageMetric getBatteryUsageMetric() {
            BatteryMetric.BatteryUsageMetric batteryUsageMetric = this.batteryUsageMetric_;
            return batteryUsageMetric == null ? BatteryMetric.BatteryUsageMetric.getDefaultInstance() : batteryUsageMetric;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBatteryUsageMetric(BatteryMetric.BatteryUsageMetric value) {
            value.getClass();
            this.batteryUsageMetric_ = value;
            this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJankMetric(JankMetric value) {
            value.getClass();
            this.jankMetric_ = value;
            this.bitField0_ |= 2048;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMemoryLeakMetric(MemoryLeakMetric value) {
            value.getClass();
            this.memoryLeakMetric_ = value;
            this.bitField0_ |= 4096;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMetricExtension(ExtensionMetric.MetricExtension value) {
            value.getClass();
            this.metricExtension_ = value;
            this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMagicEyeMetric(MagicEyeMetric value) {
            value.getClass();
            this.magicEyeMetric_ = value;
            this.bitField0_ |= 16384;
        }

        public boolean hasPrimesTrace() {
            return (this.bitField0_ & 32768) != 0;
        }

        public PrimesTraceOuterClass.PrimesTrace getPrimesTrace() {
            PrimesTraceOuterClass.PrimesTrace primesTrace = this.primesTrace_;
            return primesTrace == null ? PrimesTraceOuterClass.PrimesTrace.getDefaultInstance() : primesTrace;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrimesTrace(PrimesTraceOuterClass.PrimesTrace value) {
            value.getClass();
            this.primesTrace_ = value;
            this.bitField0_ |= 32768;
        }

        public String getConstantEventName() {
            return this.constantEventName_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConstantEventName(String value) {
            value.getClass();
            this.bitField0_ |= 65536;
            this.constantEventName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConstantEventName() {
            this.bitField0_ &= -65537;
            this.constantEventName_ = getDefaultInstance().getConstantEventName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCpuProfilingMetric(CpuProfiling.CpuProfilingMetric value) {
            value.getClass();
            this.cpuProfilingMetric_ = value;
            this.bitField0_ |= 262144;
        }

        public AccountableComponent getAccountableComponent() {
            AccountableComponent accountableComponent = this.accountableComponent_;
            return accountableComponent == null ? AccountableComponent.getDefaultInstance() : accountableComponent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAccountableComponent(AccountableComponent value) {
            value.getClass();
            this.accountableComponent_ = value;
            this.bitField0_ |= 1048576;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceInfo(DeviceInfo value) {
            value.getClass();
            this.deviceInfo_ = value;
            this.bitField0_ |= 4194304;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStrictModeViolation(StrictModeViolationMetric value) {
            value.getClass();
            this.strictModeViolation_ = value;
            this.bitField0_ |= 33554432;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SystemHealthMetric, SystemHealthMetric.Builder> implements SystemHealthMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SystemHealthMetric.DEFAULT_INSTANCE);
            }

            public Builder setMemoryUsageMetric(MemoryMetric.MemoryUsageMetric value) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setMemoryUsageMetric(value);
                return this;
            }

            public Builder setHashedCustomEventName(long value) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setHashedCustomEventName(value);
                return this;
            }

            public Builder clearHashedCustomEventName() {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).clearHashedCustomEventName();
                return this;
            }

            public String getCustomEventName() {
                return ((SystemHealthMetric) this.instance).getCustomEventName();
            }

            public Builder setCustomEventName(String value) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setCustomEventName(value);
                return this;
            }

            public Builder clearCustomEventName() {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).clearCustomEventName();
                return this;
            }

            public Builder setTimerMetric(TimerMetric value) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setTimerMetric(value);
                return this;
            }

            public Builder setApplicationInfo(ApplicationInfo.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setApplicationInfo(builderForValue.build());
                return this;
            }

            public boolean hasNetworkUsageMetric() {
                return ((SystemHealthMetric) this.instance).hasNetworkUsageMetric();
            }

            public NetworkMetric.NetworkUsageMetric getNetworkUsageMetric() {
                return ((SystemHealthMetric) this.instance).getNetworkUsageMetric();
            }

            public Builder setNetworkUsageMetric(NetworkMetric.NetworkUsageMetric.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setNetworkUsageMetric(builderForValue.build());
                return this;
            }

            public Builder setCrashMetric(CrashMetric value) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setCrashMetric(value);
                return this;
            }

            public Builder setPrimesStats(PrimesStats.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setPrimesStats(builderForValue.build());
                return this;
            }

            public boolean hasPackageMetric() {
                return ((SystemHealthMetric) this.instance).hasPackageMetric();
            }

            public PackageMetric getPackageMetric() {
                return ((SystemHealthMetric) this.instance).getPackageMetric();
            }

            public Builder setPackageMetric(PackageMetric.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setPackageMetric(builderForValue.build());
                return this;
            }

            public boolean hasBatteryUsageMetric() {
                return ((SystemHealthMetric) this.instance).hasBatteryUsageMetric();
            }

            public BatteryMetric.BatteryUsageMetric getBatteryUsageMetric() {
                return ((SystemHealthMetric) this.instance).getBatteryUsageMetric();
            }

            public Builder setBatteryUsageMetric(BatteryMetric.BatteryUsageMetric.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setBatteryUsageMetric(builderForValue.build());
                return this;
            }

            public Builder setJankMetric(JankMetric.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setJankMetric(builderForValue.build());
                return this;
            }

            public Builder setMemoryLeakMetric(MemoryLeakMetric.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setMemoryLeakMetric(builderForValue.build());
                return this;
            }

            public Builder setMetricExtension(ExtensionMetric.MetricExtension value) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setMetricExtension(value);
                return this;
            }

            public Builder setMagicEyeMetric(MagicEyeMetric.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setMagicEyeMetric(builderForValue.build());
                return this;
            }

            public boolean hasPrimesTrace() {
                return ((SystemHealthMetric) this.instance).hasPrimesTrace();
            }

            public PrimesTraceOuterClass.PrimesTrace getPrimesTrace() {
                return ((SystemHealthMetric) this.instance).getPrimesTrace();
            }

            public Builder setPrimesTrace(PrimesTraceOuterClass.PrimesTrace value) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setPrimesTrace(value);
                return this;
            }

            public Builder setPrimesTrace(PrimesTraceOuterClass.PrimesTrace.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setPrimesTrace(builderForValue.build());
                return this;
            }

            public String getConstantEventName() {
                return ((SystemHealthMetric) this.instance).getConstantEventName();
            }

            public Builder setConstantEventName(String value) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setConstantEventName(value);
                return this;
            }

            public Builder clearConstantEventName() {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).clearConstantEventName();
                return this;
            }

            public Builder setCpuProfilingMetric(CpuProfiling.CpuProfilingMetric.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setCpuProfilingMetric(builderForValue.build());
                return this;
            }

            public Builder setAccountableComponent(AccountableComponent.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setAccountableComponent(builderForValue.build());
                return this;
            }

            public Builder setDeviceInfo(DeviceInfo.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setDeviceInfo(builderForValue.build());
                return this;
            }

            public Builder setStrictModeViolation(StrictModeViolationMetric.Builder builderForValue) {
                copyOnWrite();
                ((SystemHealthMetric) this.instance).setStrictModeViolation(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SystemHealthMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0014\u0000\u0001\u0001\u001c\u0014\u0000\u0000\u0001\u0001Љ\u0000\u0002\u0005\u0001\u0003\b\u0002\u0004\t\u0003\u0005\t\u0004\u0006\t\u0005\u0007\t\u0006\b\t\u0007\t\t\b\n\t\t\f\t\u000b\r\t\f\u000e\t\r\u000f\t\u000e\u0010\t\u000f\u0011\b\u0010\u0015\t\u0014\u0017\t\u0016\u001b\t\u0012\u001c\t\u0019", new Object[]{"bitField0_", "memoryUsageMetric_", "hashedCustomEventName_", "customEventName_", "timerMetric_", "applicationInfo_", "networkUsageMetric_", "crashMetric_", "primesStats_", "packageMetric_", "batteryUsageMetric_", "jankMetric_", "memoryLeakMetric_", "metricExtension_", "magicEyeMetric_", "primesTrace_", "constantEventName_", "accountableComponent_", "deviceInfo_", "cpuProfilingMetric_", "strictModeViolation_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SystemHealthMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (SystemHealthMetric.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            SystemHealthMetric systemHealthMetric = new SystemHealthMetric();
            DEFAULT_INSTANCE = systemHealthMetric;
            GeneratedMessageLite.registerDefaultInstance(SystemHealthMetric.class, systemHealthMetric);
        }

        public static SystemHealthMetric getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SystemHealthMetric> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* renamed from: logs.proto.wireless.performance.mobile.SystemHealthProto$1  reason: invalid class name */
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
    public static final class AccountableComponent extends GeneratedMessageLite<AccountableComponent, AccountableComponent.Builder> implements AccountableComponentOrBuilder {
        private static final AccountableComponent DEFAULT_INSTANCE;
        private static volatile Parser<AccountableComponent> PARSER;
        private int bitField0_;
        private String customName_ = "";

        private AccountableComponent() {
        }

        public String getCustomName() {
            return this.customName_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCustomName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.customName_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<AccountableComponent, AccountableComponent.Builder> implements AccountableComponentOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(AccountableComponent.DEFAULT_INSTANCE);
            }

            public String getCustomName() {
                return ((AccountableComponent) this.instance).getCustomName();
            }

            public Builder setCustomName(String value) {
                copyOnWrite();
                ((AccountableComponent) this.instance).setCustomName(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new AccountableComponent();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\b\u0000", new Object[]{"bitField0_", "customName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AccountableComponent> parser = PARSER;
                    if (parser == null) {
                        synchronized (AccountableComponent.class) {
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
            AccountableComponent accountableComponent = new AccountableComponent();
            DEFAULT_INSTANCE = accountableComponent;
            GeneratedMessageLite.registerDefaultInstance(AccountableComponent.class, accountableComponent);
        }

        public static AccountableComponent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class TimerMetric extends GeneratedMessageLite<TimerMetric, TimerMetric.Builder> implements TimerMetricOrBuilder {
        private static final TimerMetric DEFAULT_INSTANCE;
        private static volatile Parser<TimerMetric> PARSER;
        private int bitField0_;
        private long durationMs_;
        private int endStatus_;

        private TimerMetric() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDurationMs(long value) {
            this.bitField0_ |= 1;
            this.durationMs_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndStatus(PrimesTraceOuterClass.EndStatus value) {
            this.endStatus_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<TimerMetric, TimerMetric.Builder> implements TimerMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(TimerMetric.DEFAULT_INSTANCE);
            }

            public Builder setDurationMs(long value) {
                copyOnWrite();
                ((TimerMetric) this.instance).setDurationMs(value);
                return this;
            }

            public Builder setEndStatus(PrimesTraceOuterClass.EndStatus value) {
                copyOnWrite();
                ((TimerMetric) this.instance).setEndStatus(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new TimerMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0000\u0002\f\u0001", new Object[]{"bitField0_", "durationMs_", "endStatus_", PrimesTraceOuterClass.EndStatus.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TimerMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (TimerMetric.class) {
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
            TimerMetric timerMetric = new TimerMetric();
            DEFAULT_INSTANCE = timerMetric;
            GeneratedMessageLite.registerDefaultInstance(TimerMetric.class, timerMetric);
        }
    }

    /* loaded from: classes2.dex */
    public static final class ApplicationInfo extends GeneratedMessageLite<ApplicationInfo, ApplicationInfo.Builder> implements ApplicationInfoOrBuilder {
        private static final ApplicationInfo DEFAULT_INSTANCE;
        private static volatile Parser<ApplicationInfo> PARSER;
        private int bitField0_;
        private int hardwareVariant_;
        private long primesVersion_;
        private String applicationPackage_ = "";
        private String applicationVersionName_ = "";
        private String shortProcessName_ = "";

        private ApplicationInfo() {
        }

        /* loaded from: classes2.dex */
        public enum HardwareVariant implements Internal.EnumLite {
            UNKNOWN_HARDWARE_VARIANT(0),
            PHONE_OR_TABLET(1),
            WATCH(2),
            LEANBACK(3),
            AUTOMOTIVE(4);
            
            private static final Internal.EnumLiteMap<HardwareVariant> internalValueMap = new Internal.EnumLiteMap<HardwareVariant>() { // from class: logs.proto.wireless.performance.mobile.SystemHealthProto.ApplicationInfo.HardwareVariant.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public HardwareVariant findValueByNumber(int number) {
                    return HardwareVariant.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static HardwareVariant forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value != 3) {
                                if (value == 4) {
                                    return AUTOMOTIVE;
                                }
                                return null;
                            }
                            return LEANBACK;
                        }
                        return WATCH;
                    }
                    return PHONE_OR_TABLET;
                }
                return UNKNOWN_HARDWARE_VARIANT;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return HardwareVariantVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class HardwareVariantVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new HardwareVariantVerifier();

                private HardwareVariantVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return HardwareVariant.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            HardwareVariant(int value) {
                this.value = value;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setApplicationPackage(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.applicationPackage_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setApplicationVersionName(String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.applicationVersionName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHardwareVariant(HardwareVariant value) {
            this.hardwareVariant_ = value.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrimesVersion(long value) {
            this.bitField0_ |= 8;
            this.primesVersion_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setShortProcessName(String value) {
            value.getClass();
            this.bitField0_ |= 16;
            this.shortProcessName_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ApplicationInfo, ApplicationInfo.Builder> implements ApplicationInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ApplicationInfo.DEFAULT_INSTANCE);
            }

            public Builder setApplicationPackage(String value) {
                copyOnWrite();
                ((ApplicationInfo) this.instance).setApplicationPackage(value);
                return this;
            }

            public Builder setApplicationVersionName(String value) {
                copyOnWrite();
                ((ApplicationInfo) this.instance).setApplicationVersionName(value);
                return this;
            }

            public Builder setHardwareVariant(HardwareVariant value) {
                copyOnWrite();
                ((ApplicationInfo) this.instance).setHardwareVariant(value);
                return this;
            }

            public Builder setPrimesVersion(long value) {
                copyOnWrite();
                ((ApplicationInfo) this.instance).setPrimesVersion(value);
                return this;
            }

            public Builder setShortProcessName(String value) {
                copyOnWrite();
                ((ApplicationInfo) this.instance).setShortProcessName(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ApplicationInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\f\u0002\u0004\u0002\u0003\u0005\b\u0004", new Object[]{"bitField0_", "applicationPackage_", "applicationVersionName_", "hardwareVariant_", HardwareVariant.internalGetVerifier(), "primesVersion_", "shortProcessName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ApplicationInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (ApplicationInfo.class) {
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
            ApplicationInfo applicationInfo = new ApplicationInfo();
            DEFAULT_INSTANCE = applicationInfo;
            GeneratedMessageLite.registerDefaultInstance(ApplicationInfo.class, applicationInfo);
        }
    }

    /* loaded from: classes2.dex */
    public static final class CrashMetric extends GeneratedMessageLite<CrashMetric, CrashMetric.Builder> implements CrashMetricOrBuilder {
        private static final CrashMetric DEFAULT_INSTANCE;
        private static volatile Parser<CrashMetric> PARSER;
        private int bitField0_;
        private int crashType_;
        private boolean hasCrashed_;
        private long hashedStackTrace_;
        private ProcessProto.ProcessStats processStats_;
        private String activeComponentName_ = "";
        private String threadName_ = "";
        private String crashClassName_ = "";

        private CrashMetric() {
        }

        /* loaded from: classes2.dex */
        public enum CrashType implements Internal.EnumLite {
            UNKNOWN(0),
            NULL_POINTER_EXCEPTION(1),
            OUT_OF_MEMORY_ERROR(2),
            OTHER_RUNTIME_EXCEPTION(3),
            OTHER_ERROR(4);
            
            private static final Internal.EnumLiteMap<CrashType> internalValueMap = new Internal.EnumLiteMap<CrashType>() { // from class: logs.proto.wireless.performance.mobile.SystemHealthProto.CrashMetric.CrashType.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public CrashType findValueByNumber(int number) {
                    return CrashType.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static CrashType forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value != 3) {
                                if (value == 4) {
                                    return OTHER_ERROR;
                                }
                                return null;
                            }
                            return OTHER_RUNTIME_EXCEPTION;
                        }
                        return OUT_OF_MEMORY_ERROR;
                    }
                    return NULL_POINTER_EXCEPTION;
                }
                return UNKNOWN;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return CrashTypeVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class CrashTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new CrashTypeVerifier();

                private CrashTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return CrashType.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            CrashType(int value) {
                this.value = value;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHasCrashed(boolean value) {
            this.bitField0_ |= 1;
            this.hasCrashed_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProcessStats(ProcessProto.ProcessStats value) {
            value.getClass();
            this.processStats_ = value;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActiveComponentName(String value) {
            value.getClass();
            this.bitField0_ |= 4;
            this.activeComponentName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setThreadName(String value) {
            value.getClass();
            this.bitField0_ |= 8;
            this.threadName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCrashType(CrashType value) {
            this.crashType_ = value.getNumber();
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHashedStackTrace(long value) {
            this.bitField0_ |= 32;
            this.hashedStackTrace_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCrashClassName(String value) {
            value.getClass();
            this.bitField0_ |= 64;
            this.crashClassName_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CrashMetric, CrashMetric.Builder> implements CrashMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CrashMetric.DEFAULT_INSTANCE);
            }

            public Builder setHasCrashed(boolean value) {
                copyOnWrite();
                ((CrashMetric) this.instance).setHasCrashed(value);
                return this;
            }

            public Builder setProcessStats(ProcessProto.ProcessStats.Builder builderForValue) {
                copyOnWrite();
                ((CrashMetric) this.instance).setProcessStats(builderForValue.build());
                return this;
            }

            public Builder setActiveComponentName(String value) {
                copyOnWrite();
                ((CrashMetric) this.instance).setActiveComponentName(value);
                return this;
            }

            public Builder setThreadName(String value) {
                copyOnWrite();
                ((CrashMetric) this.instance).setThreadName(value);
                return this;
            }

            public Builder setCrashType(CrashType value) {
                copyOnWrite();
                ((CrashMetric) this.instance).setCrashType(value);
                return this;
            }

            public Builder setHashedStackTrace(long value) {
                copyOnWrite();
                ((CrashMetric) this.instance).setHashedStackTrace(value);
                return this;
            }

            public Builder setCrashClassName(String value) {
                copyOnWrite();
                ((CrashMetric) this.instance).setCrashClassName(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CrashMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0007\u0000\u0002\t\u0001\u0003\b\u0002\u0004\b\u0003\u0005\f\u0004\u0006\u0005\u0005\u0007\b\u0006", new Object[]{"bitField0_", "hasCrashed_", "processStats_", "activeComponentName_", "threadName_", "crashType_", CrashType.internalGetVerifier(), "hashedStackTrace_", "crashClassName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CrashMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (CrashMetric.class) {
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
            CrashMetric crashMetric = new CrashMetric();
            DEFAULT_INSTANCE = crashMetric;
            GeneratedMessageLite.registerDefaultInstance(CrashMetric.class, crashMetric);
        }
    }

    /* loaded from: classes2.dex */
    public static final class MemoryLeakMetric extends GeneratedMessageLite<MemoryLeakMetric, MemoryLeakMetric.Builder> implements MemoryLeakMetricOrBuilder {
        private static final MemoryLeakMetric DEFAULT_INSTANCE;
        private static volatile Parser<MemoryLeakMetric> PARSER;
        private Internal.ProtobufList<ObjectInfo> objectInfo_ = emptyProtobufList();

        private MemoryLeakMetric() {
        }

        public int getObjectInfoCount() {
            return this.objectInfo_.size();
        }

        private void ensureObjectInfoIsMutable() {
            if (!this.objectInfo_.isModifiable()) {
                this.objectInfo_ = GeneratedMessageLite.mutableCopy(this.objectInfo_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addObjectInfo(ObjectInfo value) {
            value.getClass();
            ensureObjectInfoIsMutable();
            this.objectInfo_.add(value);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<MemoryLeakMetric, MemoryLeakMetric.Builder> implements MemoryLeakMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(MemoryLeakMetric.DEFAULT_INSTANCE);
            }

            public int getObjectInfoCount() {
                return ((MemoryLeakMetric) this.instance).getObjectInfoCount();
            }

            public Builder addObjectInfo(ObjectInfo.Builder builderForValue) {
                copyOnWrite();
                ((MemoryLeakMetric) this.instance).addObjectInfo(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new MemoryLeakMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"objectInfo_", ObjectInfo.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MemoryLeakMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (MemoryLeakMetric.class) {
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
            MemoryLeakMetric memoryLeakMetric = new MemoryLeakMetric();
            DEFAULT_INSTANCE = memoryLeakMetric;
            GeneratedMessageLite.registerDefaultInstance(MemoryLeakMetric.class, memoryLeakMetric);
        }
    }

    /* loaded from: classes2.dex */
    public static final class ObjectInfo extends GeneratedMessageLite<ObjectInfo, ObjectInfo.Builder> implements ObjectInfoOrBuilder {
        private static final ObjectInfo DEFAULT_INSTANCE;
        private static volatile Parser<ObjectInfo> PARSER;
        private int bitField0_;
        private String className_ = "";
        private String leakPath_ = "";
        private int leakedCount_;
        private int releasedCount_;
        private int retainedHeapBytes_;

        private ObjectInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClassName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.className_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReleasedCount(int value) {
            this.bitField0_ |= 2;
            this.releasedCount_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLeakedCount(int value) {
            this.bitField0_ |= 4;
            this.leakedCount_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLeakPath(String value) {
            value.getClass();
            this.bitField0_ |= 8;
            this.leakPath_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRetainedHeapBytes(int value) {
            this.bitField0_ |= 16;
            this.retainedHeapBytes_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ObjectInfo, ObjectInfo.Builder> implements ObjectInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ObjectInfo.DEFAULT_INSTANCE);
            }

            public Builder setClassName(String value) {
                copyOnWrite();
                ((ObjectInfo) this.instance).setClassName(value);
                return this;
            }

            public Builder setReleasedCount(int value) {
                copyOnWrite();
                ((ObjectInfo) this.instance).setReleasedCount(value);
                return this;
            }

            public Builder setLeakedCount(int value) {
                copyOnWrite();
                ((ObjectInfo) this.instance).setLeakedCount(value);
                return this;
            }

            public Builder setLeakPath(String value) {
                copyOnWrite();
                ((ObjectInfo) this.instance).setLeakPath(value);
                return this;
            }

            public Builder setRetainedHeapBytes(int value) {
                copyOnWrite();
                ((ObjectInfo) this.instance).setRetainedHeapBytes(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ObjectInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\b\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\b\u0003\u0005\u0004\u0004", new Object[]{"bitField0_", "className_", "releasedCount_", "leakedCount_", "leakPath_", "retainedHeapBytes_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ObjectInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (ObjectInfo.class) {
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
            ObjectInfo objectInfo = new ObjectInfo();
            DEFAULT_INSTANCE = objectInfo;
            GeneratedMessageLite.registerDefaultInstance(ObjectInfo.class, objectInfo);
        }
    }

    /* loaded from: classes2.dex */
    public static final class PrimesStats extends GeneratedMessageLite<PrimesStats, PrimesStats.Builder> implements PrimesStatsOrBuilder {
        private static final PrimesStats DEFAULT_INSTANCE;
        private static volatile Parser<PrimesStats> PARSER;
        private int bitField0_;
        private int estimatedCount_ = 1;
        private PrimesDebugMessage primesDebugMessage_;
        private int primesEvent_;

        /* loaded from: classes2.dex */
        public interface PrimesDebugMessageOrBuilder extends MessageLiteOrBuilder {
        }

        private PrimesStats() {
        }

        /* loaded from: classes2.dex */
        public enum PrimesEvent implements Internal.EnumLite {
            UNKNOWN(0),
            PRIMES_INITIALIZED(1),
            PRIMES_CRASH_MONITORING_INITIALIZED(2),
            PRIMES_FIRST_ACTIVITY_LAUNCHED(3),
            PRIMES_CUSTOM_LAUNCHED(4);
            
            private static final Internal.EnumLiteMap<PrimesEvent> internalValueMap = new Internal.EnumLiteMap<PrimesEvent>() { // from class: logs.proto.wireless.performance.mobile.SystemHealthProto.PrimesStats.PrimesEvent.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public PrimesEvent findValueByNumber(int number) {
                    return PrimesEvent.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static PrimesEvent forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value != 3) {
                                if (value == 4) {
                                    return PRIMES_CUSTOM_LAUNCHED;
                                }
                                return null;
                            }
                            return PRIMES_FIRST_ACTIVITY_LAUNCHED;
                        }
                        return PRIMES_CRASH_MONITORING_INITIALIZED;
                    }
                    return PRIMES_INITIALIZED;
                }
                return UNKNOWN;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return PrimesEventVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class PrimesEventVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new PrimesEventVerifier();

                private PrimesEventVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return PrimesEvent.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            PrimesEvent(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class PrimesDebugMessage extends GeneratedMessageLite<PrimesDebugMessage, PrimesDebugMessage.Builder> implements PrimesDebugMessageOrBuilder {
            private static final PrimesDebugMessage DEFAULT_INSTANCE;
            private static volatile Parser<PrimesDebugMessage> PARSER;
            private int bitField0_;
            private CrashMetric previousCrash_;

            private PrimesDebugMessage() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setPreviousCrash(CrashMetric value) {
                value.getClass();
                this.previousCrash_ = value;
                this.bitField0_ |= 1;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<PrimesDebugMessage, PrimesDebugMessage.Builder> implements PrimesDebugMessageOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(PrimesDebugMessage.DEFAULT_INSTANCE);
                }

                public Builder setPreviousCrash(CrashMetric value) {
                    copyOnWrite();
                    ((PrimesDebugMessage) this.instance).setPreviousCrash(value);
                    return this;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new PrimesDebugMessage();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t\u0000", new Object[]{"bitField0_", "previousCrash_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<PrimesDebugMessage> parser = PARSER;
                        if (parser == null) {
                            synchronized (PrimesDebugMessage.class) {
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
                PrimesDebugMessage primesDebugMessage = new PrimesDebugMessage();
                DEFAULT_INSTANCE = primesDebugMessage;
                GeneratedMessageLite.registerDefaultInstance(PrimesDebugMessage.class, primesDebugMessage);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrimesEvent(PrimesEvent value) {
            this.primesEvent_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEstimatedCount(int value) {
            this.bitField0_ |= 2;
            this.estimatedCount_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrimesDebugMessage(PrimesDebugMessage value) {
            value.getClass();
            this.primesDebugMessage_ = value;
            this.bitField0_ |= 4;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PrimesStats, PrimesStats.Builder> implements PrimesStatsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PrimesStats.DEFAULT_INSTANCE);
            }

            public Builder setPrimesEvent(PrimesEvent value) {
                copyOnWrite();
                ((PrimesStats) this.instance).setPrimesEvent(value);
                return this;
            }

            public Builder setEstimatedCount(int value) {
                copyOnWrite();
                ((PrimesStats) this.instance).setEstimatedCount(value);
                return this;
            }

            public Builder setPrimesDebugMessage(PrimesDebugMessage value) {
                copyOnWrite();
                ((PrimesStats) this.instance).setPrimesDebugMessage(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PrimesStats();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\u0004\u0001\u0003\t\u0002", new Object[]{"bitField0_", "primesEvent_", PrimesEvent.internalGetVerifier(), "estimatedCount_", "primesDebugMessage_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PrimesStats> parser = PARSER;
                    if (parser == null) {
                        synchronized (PrimesStats.class) {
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
            PrimesStats primesStats = new PrimesStats();
            DEFAULT_INSTANCE = primesStats;
            GeneratedMessageLite.registerDefaultInstance(PrimesStats.class, primesStats);
        }
    }

    /* loaded from: classes2.dex */
    public static final class PackageMetric extends GeneratedMessageLite<PackageMetric, PackageMetric.Builder> implements PackageMetricOrBuilder {
        private static final PackageMetric DEFAULT_INSTANCE;
        private static volatile Parser<PackageMetric> PARSER;
        private int bitField0_;
        private long cacheSize_;
        private long codeSize_;
        private long dataSize_;
        private Internal.ProtobufList<DirStats> dirStats_ = emptyProtobufList();
        private long externalCacheSize_;
        private long externalCodeSize_;
        private long externalDataSize_;
        private long externalMediaSize_;
        private long externalObbSize_;

        /* loaded from: classes2.dex */
        public interface DirStatsOrBuilder extends MessageLiteOrBuilder {
        }

        private PackageMetric() {
        }

        /* loaded from: classes2.dex */
        public static final class DirStats extends GeneratedMessageLite<DirStats, DirStats.Builder> implements DirStatsOrBuilder {
            private static final DirStats DEFAULT_INSTANCE;
            private static volatile Parser<DirStats> PARSER;
            private int bitField0_;
            private long sizeBytes_;
            private int hashedDirPathMemoizedSerializedSize = -1;
            private String dirPath_ = "";
            private Internal.LongList hashedDirPath_ = emptyLongList();

            private DirStats() {
            }

            public String getDirPath() {
                return this.dirPath_;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setDirPath(String value) {
                value.getClass();
                this.bitField0_ |= 1;
                this.dirPath_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearDirPath() {
                this.bitField0_ &= -2;
                this.dirPath_ = getDefaultInstance().getDirPath();
            }

            private void ensureHashedDirPathIsMutable() {
                if (!this.hashedDirPath_.isModifiable()) {
                    this.hashedDirPath_ = GeneratedMessageLite.mutableCopy(this.hashedDirPath_);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addHashedDirPath(long value) {
                ensureHashedDirPathIsMutable();
                this.hashedDirPath_.addLong(value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearHashedDirPath() {
                this.hashedDirPath_ = emptyLongList();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSizeBytes(long value) {
                this.bitField0_ |= 2;
                this.sizeBytes_ = value;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<DirStats, DirStats.Builder> implements DirStatsOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(DirStats.DEFAULT_INSTANCE);
                }

                public String getDirPath() {
                    return ((DirStats) this.instance).getDirPath();
                }

                public Builder setDirPath(String value) {
                    copyOnWrite();
                    ((DirStats) this.instance).setDirPath(value);
                    return this;
                }

                public Builder clearDirPath() {
                    copyOnWrite();
                    ((DirStats) this.instance).clearDirPath();
                    return this;
                }

                public Builder addHashedDirPath(long value) {
                    copyOnWrite();
                    ((DirStats) this.instance).addHashedDirPath(value);
                    return this;
                }

                public Builder clearHashedDirPath() {
                    copyOnWrite();
                    ((DirStats) this.instance).clearHashedDirPath();
                    return this;
                }

                public Builder setSizeBytes(long value) {
                    copyOnWrite();
                    ((DirStats) this.instance).setSizeBytes(value);
                    return this;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new DirStats();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\b\u0000\u0002\u0002\u0001\u0003(", new Object[]{"bitField0_", "dirPath_", "sizeBytes_", "hashedDirPath_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<DirStats> parser = PARSER;
                        if (parser == null) {
                            synchronized (DirStats.class) {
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
                DirStats dirStats = new DirStats();
                DEFAULT_INSTANCE = dirStats;
                GeneratedMessageLite.registerDefaultInstance(DirStats.class, dirStats);
            }

            public static DirStats getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCacheSize(long value) {
            this.bitField0_ |= 1;
            this.cacheSize_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCodeSize(long value) {
            this.bitField0_ |= 2;
            this.codeSize_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataSize(long value) {
            this.bitField0_ |= 4;
            this.dataSize_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExternalCacheSize(long value) {
            this.bitField0_ |= 8;
            this.externalCacheSize_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExternalCodeSize(long value) {
            this.bitField0_ |= 16;
            this.externalCodeSize_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExternalDataSize(long value) {
            this.bitField0_ |= 32;
            this.externalDataSize_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExternalMediaSize(long value) {
            this.bitField0_ |= 64;
            this.externalMediaSize_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExternalObbSize(long value) {
            this.bitField0_ |= 128;
            this.externalObbSize_ = value;
        }

        public int getDirStatsCount() {
            return this.dirStats_.size();
        }

        public DirStats getDirStats(int index) {
            return this.dirStats_.get(index);
        }

        private void ensureDirStatsIsMutable() {
            if (!this.dirStats_.isModifiable()) {
                this.dirStats_ = GeneratedMessageLite.mutableCopy(this.dirStats_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDirStats(int index, DirStats value) {
            value.getClass();
            ensureDirStatsIsMutable();
            this.dirStats_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDirStats(Iterable<? extends DirStats> values) {
            ensureDirStatsIsMutable();
            AbstractMessageLite.addAll(values, this.dirStats_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDirStats() {
            this.dirStats_ = emptyProtobufList();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PackageMetric, PackageMetric.Builder> implements PackageMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PackageMetric.DEFAULT_INSTANCE);
            }

            public Builder setCacheSize(long value) {
                copyOnWrite();
                ((PackageMetric) this.instance).setCacheSize(value);
                return this;
            }

            public Builder setCodeSize(long value) {
                copyOnWrite();
                ((PackageMetric) this.instance).setCodeSize(value);
                return this;
            }

            public Builder setDataSize(long value) {
                copyOnWrite();
                ((PackageMetric) this.instance).setDataSize(value);
                return this;
            }

            public Builder setExternalCacheSize(long value) {
                copyOnWrite();
                ((PackageMetric) this.instance).setExternalCacheSize(value);
                return this;
            }

            public Builder setExternalCodeSize(long value) {
                copyOnWrite();
                ((PackageMetric) this.instance).setExternalCodeSize(value);
                return this;
            }

            public Builder setExternalDataSize(long value) {
                copyOnWrite();
                ((PackageMetric) this.instance).setExternalDataSize(value);
                return this;
            }

            public Builder setExternalMediaSize(long value) {
                copyOnWrite();
                ((PackageMetric) this.instance).setExternalMediaSize(value);
                return this;
            }

            public Builder setExternalObbSize(long value) {
                copyOnWrite();
                ((PackageMetric) this.instance).setExternalObbSize(value);
                return this;
            }

            public int getDirStatsCount() {
                return ((PackageMetric) this.instance).getDirStatsCount();
            }

            public DirStats getDirStats(int index) {
                return ((PackageMetric) this.instance).getDirStats(index);
            }

            public Builder setDirStats(int index, DirStats.Builder builderForValue) {
                copyOnWrite();
                ((PackageMetric) this.instance).setDirStats(index, builderForValue.build());
                return this;
            }

            public Builder addAllDirStats(Iterable<? extends DirStats> values) {
                copyOnWrite();
                ((PackageMetric) this.instance).addAllDirStats(values);
                return this;
            }

            public Builder clearDirStats() {
                copyOnWrite();
                ((PackageMetric) this.instance).clearDirStats();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PackageMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\t\u0000\u0001\u0001\n\t\u0000\u0001\u0000\u0001\u0002\u0000\u0002\u0002\u0001\u0003\u0002\u0002\u0004\u0002\u0003\u0005\u0002\u0004\u0006\u0002\u0005\u0007\u0002\u0006\b\u0002\u0007\n\u001b", new Object[]{"bitField0_", "cacheSize_", "codeSize_", "dataSize_", "externalCacheSize_", "externalCodeSize_", "externalDataSize_", "externalMediaSize_", "externalObbSize_", "dirStats_", DirStats.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PackageMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (PackageMetric.class) {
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
            PackageMetric packageMetric = new PackageMetric();
            DEFAULT_INSTANCE = packageMetric;
            GeneratedMessageLite.registerDefaultInstance(PackageMetric.class, packageMetric);
        }

        public static PackageMetric getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class JankMetric extends GeneratedMessageLite<JankMetric, JankMetric.Builder> implements JankMetricOrBuilder {
        private static final JankMetric DEFAULT_INSTANCE;
        private static volatile Parser<JankMetric> PARSER;
        private int bitField0_;
        private int deviceRefreshRate_;
        private int durationMs_;
        private Internal.ProtobufList<HistogramBucket> frameTimeHistogram_ = emptyProtobufList();
        private int jankyFrameCount_;
        private int maxFrameRenderTimeMs_;
        private int renderedFrameCount_;

        private JankMetric() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJankyFrameCount(int value) {
            this.bitField0_ |= 1;
            this.jankyFrameCount_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRenderedFrameCount(int value) {
            this.bitField0_ |= 2;
            this.renderedFrameCount_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxFrameRenderTimeMs(int value) {
            this.bitField0_ |= 4;
            this.maxFrameRenderTimeMs_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDurationMs(int value) {
            this.bitField0_ |= 8;
            this.durationMs_ = value;
        }

        private void ensureFrameTimeHistogramIsMutable() {
            if (!this.frameTimeHistogram_.isModifiable()) {
                this.frameTimeHistogram_ = GeneratedMessageLite.mutableCopy(this.frameTimeHistogram_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllFrameTimeHistogram(Iterable<? extends HistogramBucket> values) {
            ensureFrameTimeHistogramIsMutable();
            AbstractMessageLite.addAll(values, this.frameTimeHistogram_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceRefreshRate(int value) {
            this.bitField0_ |= 16;
            this.deviceRefreshRate_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<JankMetric, JankMetric.Builder> implements JankMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(JankMetric.DEFAULT_INSTANCE);
            }

            public Builder setJankyFrameCount(int value) {
                copyOnWrite();
                ((JankMetric) this.instance).setJankyFrameCount(value);
                return this;
            }

            public Builder setRenderedFrameCount(int value) {
                copyOnWrite();
                ((JankMetric) this.instance).setRenderedFrameCount(value);
                return this;
            }

            public Builder setMaxFrameRenderTimeMs(int value) {
                copyOnWrite();
                ((JankMetric) this.instance).setMaxFrameRenderTimeMs(value);
                return this;
            }

            public Builder setDurationMs(int value) {
                copyOnWrite();
                ((JankMetric) this.instance).setDurationMs(value);
                return this;
            }

            public Builder addAllFrameTimeHistogram(Iterable<? extends HistogramBucket> values) {
                copyOnWrite();
                ((JankMetric) this.instance).addAllFrameTimeHistogram(values);
                return this;
            }

            public Builder setDeviceRefreshRate(int value) {
                copyOnWrite();
                ((JankMetric) this.instance).setDeviceRefreshRate(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new JankMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u001b\u0006\u0004\u0004", new Object[]{"bitField0_", "jankyFrameCount_", "renderedFrameCount_", "maxFrameRenderTimeMs_", "durationMs_", "frameTimeHistogram_", HistogramBucket.class, "deviceRefreshRate_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<JankMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (JankMetric.class) {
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
            JankMetric jankMetric = new JankMetric();
            DEFAULT_INSTANCE = jankMetric;
            GeneratedMessageLite.registerDefaultInstance(JankMetric.class, jankMetric);
        }
    }

    /* loaded from: classes2.dex */
    public static final class HistogramBucket extends GeneratedMessageLite<HistogramBucket, HistogramBucket.Builder> implements HistogramBucketOrBuilder {
        private static final HistogramBucket DEFAULT_INSTANCE;
        private static volatile Parser<HistogramBucket> PARSER;
        private int bitField0_;
        private int count_;
        private int max_;
        private int min_;

        private HistogramBucket() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCount(int value) {
            this.bitField0_ |= 1;
            this.count_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMin(int value) {
            this.bitField0_ |= 2;
            this.min_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMax(int value) {
            this.bitField0_ |= 4;
            this.max_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<HistogramBucket, HistogramBucket.Builder> implements HistogramBucketOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(HistogramBucket.DEFAULT_INSTANCE);
            }

            public Builder setCount(int value) {
                copyOnWrite();
                ((HistogramBucket) this.instance).setCount(value);
                return this;
            }

            public Builder setMin(int value) {
                copyOnWrite();
                ((HistogramBucket) this.instance).setMin(value);
                return this;
            }

            public Builder setMax(int value) {
                copyOnWrite();
                ((HistogramBucket) this.instance).setMax(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new HistogramBucket();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002", new Object[]{"bitField0_", "count_", "min_", "max_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HistogramBucket> parser = PARSER;
                    if (parser == null) {
                        synchronized (HistogramBucket.class) {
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
            HistogramBucket histogramBucket = new HistogramBucket();
            DEFAULT_INSTANCE = histogramBucket;
            GeneratedMessageLite.registerDefaultInstance(HistogramBucket.class, histogramBucket);
        }
    }

    /* loaded from: classes2.dex */
    public static final class MagicEyeMetric extends GeneratedMessageLite<MagicEyeMetric, MagicEyeMetric.Builder> implements MagicEyeMetricOrBuilder {
        private static final MagicEyeMetric DEFAULT_INSTANCE;
        private static volatile Parser<MagicEyeMetric> PARSER;
        private int appStateEvent_;
        private int bitField0_;

        private MagicEyeMetric() {
        }

        /* loaded from: classes2.dex */
        public enum AppStateEvent implements Internal.EnumLite {
            UNKNOWN(0),
            APP_TO_FOREGROUND(1),
            APP_TO_BACKGROUND(2);
            
            private static final Internal.EnumLiteMap<AppStateEvent> internalValueMap = new Internal.EnumLiteMap<AppStateEvent>() { // from class: logs.proto.wireless.performance.mobile.SystemHealthProto.MagicEyeMetric.AppStateEvent.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public AppStateEvent findValueByNumber(int number) {
                    return AppStateEvent.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static AppStateEvent forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value == 2) {
                            return APP_TO_BACKGROUND;
                        }
                        return null;
                    }
                    return APP_TO_FOREGROUND;
                }
                return UNKNOWN;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return AppStateEventVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class AppStateEventVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new AppStateEventVerifier();

                private AppStateEventVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return AppStateEvent.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            AppStateEvent(int value) {
                this.value = value;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppStateEvent(AppStateEvent value) {
            this.appStateEvent_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<MagicEyeMetric, MagicEyeMetric.Builder> implements MagicEyeMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(MagicEyeMetric.DEFAULT_INSTANCE);
            }

            public Builder setAppStateEvent(AppStateEvent value) {
                copyOnWrite();
                ((MagicEyeMetric) this.instance).setAppStateEvent(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new MagicEyeMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"bitField0_", "appStateEvent_", AppStateEvent.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MagicEyeMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (MagicEyeMetric.class) {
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
            MagicEyeMetric magicEyeMetric = new MagicEyeMetric();
            DEFAULT_INSTANCE = magicEyeMetric;
            GeneratedMessageLite.registerDefaultInstance(MagicEyeMetric.class, magicEyeMetric);
        }
    }

    /* loaded from: classes2.dex */
    public static final class DeviceInfo extends GeneratedMessageLite<DeviceInfo, DeviceInfo.Builder> implements DeviceInfoOrBuilder {
        private static final DeviceInfo DEFAULT_INSTANCE;
        private static volatile Parser<DeviceInfo> PARSER;
        private long availableDiskSizeKb_;
        private int bitField0_;
        private long totalDiskSizeKb_;

        private DeviceInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAvailableDiskSizeKb(long value) {
            this.bitField0_ |= 1;
            this.availableDiskSizeKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalDiskSizeKb(long value) {
            this.bitField0_ |= 2;
            this.totalDiskSizeKb_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<DeviceInfo, DeviceInfo.Builder> implements DeviceInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(DeviceInfo.DEFAULT_INSTANCE);
            }

            public Builder setAvailableDiskSizeKb(long value) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setAvailableDiskSizeKb(value);
                return this;
            }

            public Builder setTotalDiskSizeKb(long value) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setTotalDiskSizeKb(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new DeviceInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0000\u0002\u0002\u0001", new Object[]{"bitField0_", "availableDiskSizeKb_", "totalDiskSizeKb_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DeviceInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (DeviceInfo.class) {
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
            DeviceInfo deviceInfo = new DeviceInfo();
            DEFAULT_INSTANCE = deviceInfo;
            GeneratedMessageLite.registerDefaultInstance(DeviceInfo.class, deviceInfo);
        }
    }

    /* loaded from: classes2.dex */
    public static final class StrictModeViolationMetric extends GeneratedMessageLite<StrictModeViolationMetric, StrictModeViolationMetric.Builder> implements StrictModeViolationMetricOrBuilder {
        private static final StrictModeViolationMetric DEFAULT_INSTANCE;
        private static volatile Parser<StrictModeViolationMetric> PARSER;
        private int bitField0_;
        private int violationType_;

        private StrictModeViolationMetric() {
        }

        /* loaded from: classes2.dex */
        public enum ViolationType implements Internal.EnumLite {
            UNKNOWN(0),
            DISK_READ(1),
            DISK_WRITE(2),
            SLOW(3);
            
            private static final Internal.EnumLiteMap<ViolationType> internalValueMap = new Internal.EnumLiteMap<ViolationType>() { // from class: logs.proto.wireless.performance.mobile.SystemHealthProto.StrictModeViolationMetric.ViolationType.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public ViolationType findValueByNumber(int number) {
                    return ViolationType.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static ViolationType forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value == 3) {
                                return SLOW;
                            }
                            return null;
                        }
                        return DISK_WRITE;
                    }
                    return DISK_READ;
                }
                return UNKNOWN;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return ViolationTypeVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class ViolationTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new ViolationTypeVerifier();

                private ViolationTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return ViolationType.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            ViolationType(int value) {
                this.value = value;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setViolationType(ViolationType value) {
            this.violationType_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<StrictModeViolationMetric, StrictModeViolationMetric.Builder> implements StrictModeViolationMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(StrictModeViolationMetric.DEFAULT_INSTANCE);
            }

            public Builder setViolationType(ViolationType value) {
                copyOnWrite();
                ((StrictModeViolationMetric) this.instance).setViolationType(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new StrictModeViolationMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"bitField0_", "violationType_", ViolationType.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<StrictModeViolationMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (StrictModeViolationMetric.class) {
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
            StrictModeViolationMetric strictModeViolationMetric = new StrictModeViolationMetric();
            DEFAULT_INSTANCE = strictModeViolationMetric;
            GeneratedMessageLite.registerDefaultInstance(StrictModeViolationMetric.class, strictModeViolationMetric);
        }
    }
}
