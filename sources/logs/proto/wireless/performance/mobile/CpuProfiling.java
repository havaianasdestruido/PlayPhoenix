package logs.proto.wireless.performance.mobile;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class CpuProfiling {

    /* loaded from: classes2.dex */
    public interface CpuProfilingMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface DeviceMetadataOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface DeviceStateOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class DeviceMetadata extends GeneratedMessageLite<DeviceMetadata, DeviceMetadata.Builder> implements DeviceMetadataOrBuilder {
        private static final DeviceMetadata DEFAULT_INSTANCE;
        private static volatile Parser<DeviceMetadata> PARSER;
        private DeviceState afterState_;
        private float batteryDropPercent_;
        private DeviceState beforeState_;
        private int bitField0_;

        private DeviceMetadata() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBeforeState(DeviceState value) {
            value.getClass();
            this.beforeState_ = value;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAfterState(DeviceState value) {
            value.getClass();
            this.afterState_ = value;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBatteryDropPercent(float value) {
            this.bitField0_ |= 4;
            this.batteryDropPercent_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<DeviceMetadata, DeviceMetadata.Builder> implements DeviceMetadataOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(DeviceMetadata.DEFAULT_INSTANCE);
            }

            public Builder setBeforeState(DeviceState value) {
                copyOnWrite();
                ((DeviceMetadata) this.instance).setBeforeState(value);
                return this;
            }

            public Builder setAfterState(DeviceState value) {
                copyOnWrite();
                ((DeviceMetadata) this.instance).setAfterState(value);
                return this;
            }

            public Builder setBatteryDropPercent(float value) {
                copyOnWrite();
                ((DeviceMetadata) this.instance).setBatteryDropPercent(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new DeviceMetadata();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0000\u0002\t\u0001\u0003\u0001\u0002", new Object[]{"bitField0_", "beforeState_", "afterState_", "batteryDropPercent_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DeviceMetadata> parser = PARSER;
                    if (parser == null) {
                        synchronized (DeviceMetadata.class) {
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
            DeviceMetadata deviceMetadata = new DeviceMetadata();
            DEFAULT_INSTANCE = deviceMetadata;
            GeneratedMessageLite.registerDefaultInstance(DeviceMetadata.class, deviceMetadata);
        }
    }

    /* renamed from: logs.proto.wireless.performance.mobile.CpuProfiling$1  reason: invalid class name */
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
    public static final class DeviceState extends GeneratedMessageLite<DeviceState, DeviceState.Builder> implements DeviceStateOrBuilder {
        private static final DeviceState DEFAULT_INSTANCE;
        private static volatile Parser<DeviceState> PARSER;
        private int bitField0_;
        private boolean bluetoothOn_;
        private boolean charging_;
        private boolean screenOn_;
        private boolean wifiOn_;

        private DeviceState() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScreenOn(boolean value) {
            this.bitField0_ |= 1;
            this.screenOn_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCharging(boolean value) {
            this.bitField0_ |= 2;
            this.charging_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWifiOn(boolean value) {
            this.bitField0_ |= 4;
            this.wifiOn_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBluetoothOn(boolean value) {
            this.bitField0_ |= 8;
            this.bluetoothOn_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<DeviceState, DeviceState.Builder> implements DeviceStateOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(DeviceState.DEFAULT_INSTANCE);
            }

            public Builder setScreenOn(boolean value) {
                copyOnWrite();
                ((DeviceState) this.instance).setScreenOn(value);
                return this;
            }

            public Builder setCharging(boolean value) {
                copyOnWrite();
                ((DeviceState) this.instance).setCharging(value);
                return this;
            }

            public Builder setWifiOn(boolean value) {
                copyOnWrite();
                ((DeviceState) this.instance).setWifiOn(value);
                return this;
            }

            public Builder setBluetoothOn(boolean value) {
                copyOnWrite();
                ((DeviceState) this.instance).setBluetoothOn(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new DeviceState();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0000\u0002\u0007\u0001\u0003\u0007\u0002\u0004\u0007\u0003", new Object[]{"bitField0_", "screenOn_", "charging_", "wifiOn_", "bluetoothOn_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DeviceState> parser = PARSER;
                    if (parser == null) {
                        synchronized (DeviceState.class) {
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
            DeviceState deviceState = new DeviceState();
            DEFAULT_INSTANCE = deviceState;
            GeneratedMessageLite.registerDefaultInstance(DeviceState.class, deviceState);
        }
    }

    /* loaded from: classes2.dex */
    public static final class CpuProfilingMetric extends GeneratedMessageLite<CpuProfilingMetric, CpuProfilingMetric.Builder> implements CpuProfilingMetricOrBuilder {
        private static final CpuProfilingMetric DEFAULT_INSTANCE;
        private static volatile Parser<CpuProfilingMetric> PARSER;
        private int bitField0_;
        private DeviceMetadata deviceMetadata_;
        private int sampleBufferSize_;
        private int sampleDurationActual_;
        private int sampleDurationScheduled_;
        private int sampleFrequency_;
        private double samplesPerEpoch_;
        private ByteString traceBlob_ = ByteString.EMPTY;

        private CpuProfilingMetric() {
        }

        public ByteString getTraceBlob() {
            return this.traceBlob_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTraceBlob(ByteString value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.traceBlob_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceMetadata(DeviceMetadata value) {
            value.getClass();
            this.deviceMetadata_ = value;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSamplesPerEpoch(double value) {
            this.bitField0_ |= 4;
            this.samplesPerEpoch_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSampleDurationScheduled(int value) {
            this.bitField0_ |= 8;
            this.sampleDurationScheduled_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSampleDurationActual(int value) {
            this.bitField0_ |= 16;
            this.sampleDurationActual_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSampleFrequency(int value) {
            this.bitField0_ |= 32;
            this.sampleFrequency_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSampleBufferSize(int value) {
            this.bitField0_ |= 64;
            this.sampleBufferSize_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CpuProfilingMetric, CpuProfilingMetric.Builder> implements CpuProfilingMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CpuProfilingMetric.DEFAULT_INSTANCE);
            }

            public ByteString getTraceBlob() {
                return ((CpuProfilingMetric) this.instance).getTraceBlob();
            }

            public Builder setTraceBlob(ByteString value) {
                copyOnWrite();
                ((CpuProfilingMetric) this.instance).setTraceBlob(value);
                return this;
            }

            public Builder setDeviceMetadata(DeviceMetadata value) {
                copyOnWrite();
                ((CpuProfilingMetric) this.instance).setDeviceMetadata(value);
                return this;
            }

            public Builder setSamplesPerEpoch(double value) {
                copyOnWrite();
                ((CpuProfilingMetric) this.instance).setSamplesPerEpoch(value);
                return this;
            }

            public Builder setSampleDurationScheduled(int value) {
                copyOnWrite();
                ((CpuProfilingMetric) this.instance).setSampleDurationScheduled(value);
                return this;
            }

            public Builder setSampleDurationActual(int value) {
                copyOnWrite();
                ((CpuProfilingMetric) this.instance).setSampleDurationActual(value);
                return this;
            }

            public Builder setSampleFrequency(int value) {
                copyOnWrite();
                ((CpuProfilingMetric) this.instance).setSampleFrequency(value);
                return this;
            }

            public Builder setSampleBufferSize(int value) {
                copyOnWrite();
                ((CpuProfilingMetric) this.instance).setSampleBufferSize(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CpuProfilingMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\n\u0000\u0002\t\u0001\u0003\u0000\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u0004\u0005\u0007\u0004\u0006", new Object[]{"bitField0_", "traceBlob_", "deviceMetadata_", "samplesPerEpoch_", "sampleDurationScheduled_", "sampleDurationActual_", "sampleFrequency_", "sampleBufferSize_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CpuProfilingMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (CpuProfilingMetric.class) {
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
            CpuProfilingMetric cpuProfilingMetric = new CpuProfilingMetric();
            DEFAULT_INSTANCE = cpuProfilingMetric;
            GeneratedMessageLite.registerDefaultInstance(CpuProfilingMetric.class, cpuProfilingMetric);
        }
    }
}
