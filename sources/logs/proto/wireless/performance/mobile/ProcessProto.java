package logs.proto.wireless.performance.mobile;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class ProcessProto {

    /* loaded from: classes2.dex */
    public interface AndroidProcessStatsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ProcessStatsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class ProcessStats extends GeneratedMessageLite<ProcessStats, ProcessStats.Builder> implements ProcessStatsOrBuilder {
        private static final ProcessStats DEFAULT_INSTANCE;
        private static volatile Parser<ProcessStats> PARSER;
        private AndroidProcessStats androidProcessStats_;
        private int bitField0_;

        private ProcessStats() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAndroidProcessStats(AndroidProcessStats value) {
            value.getClass();
            this.androidProcessStats_ = value;
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ProcessStats, ProcessStats.Builder> implements ProcessStatsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ProcessStats.DEFAULT_INSTANCE);
            }

            public Builder setAndroidProcessStats(AndroidProcessStats value) {
                copyOnWrite();
                ((ProcessStats) this.instance).setAndroidProcessStats(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ProcessStats();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t\u0000", new Object[]{"bitField0_", "androidProcessStats_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ProcessStats> parser = PARSER;
                    if (parser == null) {
                        synchronized (ProcessStats.class) {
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
            ProcessStats processStats = new ProcessStats();
            DEFAULT_INSTANCE = processStats;
            GeneratedMessageLite.registerDefaultInstance(ProcessStats.class, processStats);
        }
    }

    /* renamed from: logs.proto.wireless.performance.mobile.ProcessProto$1  reason: invalid class name */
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
    public static final class AndroidProcessStats extends GeneratedMessageLite<AndroidProcessStats, AndroidProcessStats.Builder> implements AndroidProcessStatsOrBuilder {
        private static final AndroidProcessStats DEFAULT_INSTANCE;
        private static volatile Parser<AndroidProcessStats> PARSER;
        private int bitField0_;
        private boolean isInForeground_;
        private long processElapsedTimeMs_;
        private String processName_ = "";
        private int threadCount_;

        private AndroidProcessStats() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProcessElapsedTimeMs(long value) {
            this.bitField0_ |= 1;
            this.processElapsedTimeMs_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsInForeground(boolean value) {
            this.bitField0_ |= 2;
            this.isInForeground_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setThreadCount(int value) {
            this.bitField0_ |= 4;
            this.threadCount_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProcessName(String value) {
            value.getClass();
            this.bitField0_ |= 8;
            this.processName_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<AndroidProcessStats, AndroidProcessStats.Builder> implements AndroidProcessStatsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(AndroidProcessStats.DEFAULT_INSTANCE);
            }

            public Builder setProcessElapsedTimeMs(long value) {
                copyOnWrite();
                ((AndroidProcessStats) this.instance).setProcessElapsedTimeMs(value);
                return this;
            }

            public Builder setIsInForeground(boolean value) {
                copyOnWrite();
                ((AndroidProcessStats) this.instance).setIsInForeground(value);
                return this;
            }

            public Builder setThreadCount(int value) {
                copyOnWrite();
                ((AndroidProcessStats) this.instance).setThreadCount(value);
                return this;
            }

            @Deprecated
            public Builder setProcessName(String value) {
                copyOnWrite();
                ((AndroidProcessStats) this.instance).setProcessName(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new AndroidProcessStats();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0002\u0000\u0002\u0007\u0001\u0003\u0004\u0002\u0004\b\u0003", new Object[]{"bitField0_", "processElapsedTimeMs_", "isInForeground_", "threadCount_", "processName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AndroidProcessStats> parser = PARSER;
                    if (parser == null) {
                        synchronized (AndroidProcessStats.class) {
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
            AndroidProcessStats androidProcessStats = new AndroidProcessStats();
            DEFAULT_INSTANCE = androidProcessStats;
            GeneratedMessageLite.registerDefaultInstance(AndroidProcessStats.class, androidProcessStats);
        }
    }
}
