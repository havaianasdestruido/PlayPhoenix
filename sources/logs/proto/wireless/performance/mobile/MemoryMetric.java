package logs.proto.wireless.performance.mobile;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import logs.proto.wireless.performance.mobile.ProcessProto;

/* loaded from: classes2.dex */
public final class MemoryMetric {

    /* loaded from: classes2.dex */
    public interface AndroidMemoryStatsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface DeviceStatsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface MemoryStatsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface MemoryUsageMetricOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder<MemoryUsageMetric, MemoryUsageMetric.Builder> {
    }

    /* loaded from: classes2.dex */
    public static final class MemoryUsageMetric extends GeneratedMessageLite.ExtendableMessage<MemoryUsageMetric, MemoryUsageMetric.Builder> implements MemoryUsageMetricOrBuilder {
        private static final MemoryUsageMetric DEFAULT_INSTANCE;
        private static volatile Parser<MemoryUsageMetric> PARSER;
        private int bitField0_;
        private DeviceStats deviceStats_;
        private int memoryEventCode_;
        private MemoryStats memoryStats_;
        private ProcessProto.ProcessStats processStats_;
        private byte memoizedIsInitialized = 2;
        private String activityName_ = "";

        private MemoryUsageMetric() {
        }

        /* loaded from: classes2.dex */
        public enum MemoryEventCode implements Internal.EnumLite {
            UNKNOWN(0),
            APP_CREATED(1),
            APP_TO_BACKGROUND(2),
            APP_TO_FOREGROUND(3),
            APP_IN_BACKGROUND_FOR_SECONDS(4),
            APP_IN_FOREGROUND_FOR_SECONDS(5),
            DELTA_OF_MEMORY(6);
            
            private static final Internal.EnumLiteMap<MemoryEventCode> internalValueMap = new Internal.EnumLiteMap<MemoryEventCode>() { // from class: logs.proto.wireless.performance.mobile.MemoryMetric.MemoryUsageMetric.MemoryEventCode.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public MemoryEventCode findValueByNumber(int number) {
                    return MemoryEventCode.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static MemoryEventCode forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN;
                    case 1:
                        return APP_CREATED;
                    case 2:
                        return APP_TO_BACKGROUND;
                    case 3:
                        return APP_TO_FOREGROUND;
                    case 4:
                        return APP_IN_BACKGROUND_FOR_SECONDS;
                    case 5:
                        return APP_IN_FOREGROUND_FOR_SECONDS;
                    case 6:
                        return DELTA_OF_MEMORY;
                    default:
                        return null;
                }
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return MemoryEventCodeVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class MemoryEventCodeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new MemoryEventCodeVerifier();

                private MemoryEventCodeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return MemoryEventCode.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            MemoryEventCode(int value) {
                this.value = value;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMemoryStats(MemoryStats value) {
            value.getClass();
            this.memoryStats_ = value;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProcessStats(ProcessProto.ProcessStats value) {
            value.getClass();
            this.processStats_ = value;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMemoryEventCode(MemoryEventCode value) {
            this.memoryEventCode_ = value.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceStats(DeviceStats value) {
            value.getClass();
            this.deviceStats_ = value;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActivityName(String value) {
            value.getClass();
            this.bitField0_ |= 16;
            this.activityName_ = value;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<MemoryUsageMetric, MemoryUsageMetric.Builder> implements MemoryUsageMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(MemoryUsageMetric.DEFAULT_INSTANCE);
            }

            public Builder setMemoryStats(MemoryStats.Builder builderForValue) {
                copyOnWrite();
                ((MemoryUsageMetric) this.instance).setMemoryStats(builderForValue.build());
                return this;
            }

            public Builder setProcessStats(ProcessProto.ProcessStats.Builder builderForValue) {
                copyOnWrite();
                ((MemoryUsageMetric) this.instance).setProcessStats(builderForValue.build());
                return this;
            }

            public Builder setMemoryEventCode(MemoryEventCode value) {
                copyOnWrite();
                ((MemoryUsageMetric) this.instance).setMemoryEventCode(value);
                return this;
            }

            public Builder setDeviceStats(DeviceStats.Builder builderForValue) {
                copyOnWrite();
                ((MemoryUsageMetric) this.instance).setDeviceStats(builderForValue.build());
                return this;
            }

            public Builder setActivityName(String value) {
                copyOnWrite();
                ((MemoryUsageMetric) this.instance).setActivityName(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new MemoryUsageMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\t\u0000\u0002\t\u0001\u0003\f\u0002\u0004\t\u0003\u0005\b\u0004", new Object[]{"bitField0_", "memoryStats_", "processStats_", "memoryEventCode_", MemoryEventCode.internalGetVerifier(), "deviceStats_", "activityName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MemoryUsageMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (MemoryUsageMetric.class) {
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
            MemoryUsageMetric memoryUsageMetric = new MemoryUsageMetric();
            DEFAULT_INSTANCE = memoryUsageMetric;
            GeneratedMessageLite.registerDefaultInstance(MemoryUsageMetric.class, memoryUsageMetric);
        }
    }

    /* renamed from: logs.proto.wireless.performance.mobile.MemoryMetric$1  reason: invalid class name */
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
    public static final class MemoryStats extends GeneratedMessageLite<MemoryStats, MemoryStats.Builder> implements MemoryStatsOrBuilder {
        private static final MemoryStats DEFAULT_INSTANCE;
        private static volatile Parser<MemoryStats> PARSER;
        private AndroidMemoryStats androidMemoryStats_;
        private int bitField0_;

        private MemoryStats() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAndroidMemoryStats(AndroidMemoryStats value) {
            value.getClass();
            this.androidMemoryStats_ = value;
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<MemoryStats, MemoryStats.Builder> implements MemoryStatsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(MemoryStats.DEFAULT_INSTANCE);
            }

            public Builder setAndroidMemoryStats(AndroidMemoryStats value) {
                copyOnWrite();
                ((MemoryStats) this.instance).setAndroidMemoryStats(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new MemoryStats();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t\u0000", new Object[]{"bitField0_", "androidMemoryStats_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MemoryStats> parser = PARSER;
                    if (parser == null) {
                        synchronized (MemoryStats.class) {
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
            MemoryStats memoryStats = new MemoryStats();
            DEFAULT_INSTANCE = memoryStats;
            GeneratedMessageLite.registerDefaultInstance(MemoryStats.class, memoryStats);
        }
    }

    /* loaded from: classes2.dex */
    public static final class AndroidMemoryStats extends GeneratedMessageLite<AndroidMemoryStats, AndroidMemoryStats.Builder> implements AndroidMemoryStatsOrBuilder {
        private static final AndroidMemoryStats DEFAULT_INSTANCE;
        private static volatile Parser<AndroidMemoryStats> PARSER;
        private int availableMemoryKb_;
        private int bitField0_;
        private int dalvikPrivateDirtyKb_;
        private int dalvikPssKb_;
        private int nativePrivateDirtyKb_;
        private int nativePssKb_;
        private int otherGraphicsPssKb_;
        private int otherPrivateDirtyKb_;
        private int otherPssKb_;
        private long rssHwmKb_;
        private int summaryCodeKb_;
        private int summaryGraphicsKb_;
        private int summaryJavaHeapKb_;
        private int summaryPrivateOtherKb_;
        private int summaryStackKb_;
        private int summarySystemKb_;
        private int totalMemoryMb_;
        private int totalPrivateCleanKb_;
        private int totalPssByMemInfoKb_;
        private int totalSharedDirtyKb_;
        private int totalSwappablePssKb_;

        private AndroidMemoryStats() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDalvikPssKb(int value) {
            this.bitField0_ |= 1;
            this.dalvikPssKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNativePssKb(int value) {
            this.bitField0_ |= 2;
            this.nativePssKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOtherPssKb(int value) {
            this.bitField0_ |= 4;
            this.otherPssKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDalvikPrivateDirtyKb(int value) {
            this.bitField0_ |= 8;
            this.dalvikPrivateDirtyKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNativePrivateDirtyKb(int value) {
            this.bitField0_ |= 16;
            this.nativePrivateDirtyKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOtherPrivateDirtyKb(int value) {
            this.bitField0_ |= 32;
            this.otherPrivateDirtyKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalPssByMemInfoKb(int value) {
            this.bitField0_ |= 64;
            this.totalPssByMemInfoKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalPrivateCleanKb(int value) {
            this.bitField0_ |= 128;
            this.totalPrivateCleanKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalSharedDirtyKb(int value) {
            this.bitField0_ |= 256;
            this.totalSharedDirtyKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalSwappablePssKb(int value) {
            this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
            this.totalSwappablePssKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOtherGraphicsPssKb(int value) {
            this.bitField0_ |= 1024;
            this.otherGraphicsPssKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSummaryJavaHeapKb(int value) {
            this.bitField0_ |= 2048;
            this.summaryJavaHeapKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSummaryCodeKb(int value) {
            this.bitField0_ |= 4096;
            this.summaryCodeKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSummaryStackKb(int value) {
            this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
            this.summaryStackKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSummaryGraphicsKb(int value) {
            this.bitField0_ |= 16384;
            this.summaryGraphicsKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSummaryPrivateOtherKb(int value) {
            this.bitField0_ |= 32768;
            this.summaryPrivateOtherKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSummarySystemKb(int value) {
            this.bitField0_ |= 65536;
            this.summarySystemKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAvailableMemoryKb(int value) {
            this.bitField0_ |= 131072;
            this.availableMemoryKb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalMemoryMb(int value) {
            this.bitField0_ |= 262144;
            this.totalMemoryMb_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRssHwmKb(long value) {
            this.bitField0_ |= 524288;
            this.rssHwmKb_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<AndroidMemoryStats, AndroidMemoryStats.Builder> implements AndroidMemoryStatsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(AndroidMemoryStats.DEFAULT_INSTANCE);
            }

            public Builder setDalvikPssKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setDalvikPssKb(value);
                return this;
            }

            public Builder setNativePssKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setNativePssKb(value);
                return this;
            }

            public Builder setOtherPssKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setOtherPssKb(value);
                return this;
            }

            public Builder setDalvikPrivateDirtyKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setDalvikPrivateDirtyKb(value);
                return this;
            }

            public Builder setNativePrivateDirtyKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setNativePrivateDirtyKb(value);
                return this;
            }

            public Builder setOtherPrivateDirtyKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setOtherPrivateDirtyKb(value);
                return this;
            }

            public Builder setTotalPssByMemInfoKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setTotalPssByMemInfoKb(value);
                return this;
            }

            public Builder setTotalPrivateCleanKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setTotalPrivateCleanKb(value);
                return this;
            }

            public Builder setTotalSharedDirtyKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setTotalSharedDirtyKb(value);
                return this;
            }

            public Builder setTotalSwappablePssKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setTotalSwappablePssKb(value);
                return this;
            }

            public Builder setOtherGraphicsPssKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setOtherGraphicsPssKb(value);
                return this;
            }

            public Builder setSummaryJavaHeapKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setSummaryJavaHeapKb(value);
                return this;
            }

            public Builder setSummaryCodeKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setSummaryCodeKb(value);
                return this;
            }

            public Builder setSummaryStackKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setSummaryStackKb(value);
                return this;
            }

            public Builder setSummaryGraphicsKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setSummaryGraphicsKb(value);
                return this;
            }

            public Builder setSummaryPrivateOtherKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setSummaryPrivateOtherKb(value);
                return this;
            }

            public Builder setSummarySystemKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setSummarySystemKb(value);
                return this;
            }

            public Builder setAvailableMemoryKb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setAvailableMemoryKb(value);
                return this;
            }

            public Builder setTotalMemoryMb(int value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setTotalMemoryMb(value);
                return this;
            }

            public Builder setRssHwmKb(long value) {
                copyOnWrite();
                ((AndroidMemoryStats) this.instance).setRssHwmKb(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new AndroidMemoryStats();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0014\u0000\u0001\u0001\u0014\u0014\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u0004\u0005\u0007\u0004\u0007\b\u0004\b\t\u0004\t\n\u0004\n\u000b\u0004\u000b\f\u0004\f\r\u0004\r\u000e\u0004\u000e\u000f\u0004\u000f\u0010\u0004\u0010\u0011\u0004\u0011\u0012\u0004\u0012\u0013\u0004\u0006\u0014\u0002\u0013", new Object[]{"bitField0_", "dalvikPssKb_", "nativePssKb_", "otherPssKb_", "dalvikPrivateDirtyKb_", "nativePrivateDirtyKb_", "otherPrivateDirtyKb_", "totalPrivateCleanKb_", "totalSharedDirtyKb_", "totalSwappablePssKb_", "otherGraphicsPssKb_", "summaryJavaHeapKb_", "summaryCodeKb_", "summaryStackKb_", "summaryGraphicsKb_", "summaryPrivateOtherKb_", "summarySystemKb_", "availableMemoryKb_", "totalMemoryMb_", "totalPssByMemInfoKb_", "rssHwmKb_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AndroidMemoryStats> parser = PARSER;
                    if (parser == null) {
                        synchronized (AndroidMemoryStats.class) {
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
            AndroidMemoryStats androidMemoryStats = new AndroidMemoryStats();
            DEFAULT_INSTANCE = androidMemoryStats;
            GeneratedMessageLite.registerDefaultInstance(AndroidMemoryStats.class, androidMemoryStats);
        }
    }

    /* loaded from: classes2.dex */
    public static final class DeviceStats extends GeneratedMessageLite<DeviceStats, DeviceStats.Builder> implements DeviceStatsOrBuilder {
        private static final DeviceStats DEFAULT_INSTANCE;
        private static volatile Parser<DeviceStats> PARSER;
        private int bitField0_;
        private boolean isScreenOn_;

        private DeviceStats() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsScreenOn(boolean value) {
            this.bitField0_ |= 1;
            this.isScreenOn_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<DeviceStats, DeviceStats.Builder> implements DeviceStatsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(DeviceStats.DEFAULT_INSTANCE);
            }

            public Builder setIsScreenOn(boolean value) {
                copyOnWrite();
                ((DeviceStats) this.instance).setIsScreenOn(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new DeviceStats();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007\u0000", new Object[]{"bitField0_", "isScreenOn_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DeviceStats> parser = PARSER;
                    if (parser == null) {
                        synchronized (DeviceStats.class) {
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
            DeviceStats deviceStats = new DeviceStats();
            DEFAULT_INSTANCE = deviceStats;
            GeneratedMessageLite.registerDefaultInstance(DeviceStats.class, deviceStats);
        }
    }
}
