package com.google.wireless.android.vending.common.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class SharedProtos {

    /* loaded from: classes2.dex */
    public interface SharedEnumsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class SharedEnums extends GeneratedMessageLite<SharedEnums, SharedEnums.Builder> implements SharedEnumsOrBuilder {
        private static final SharedEnums DEFAULT_INSTANCE;
        private static volatile Parser<SharedEnums> PARSER;

        private SharedEnums() {
        }

        /* loaded from: classes2.dex */
        public enum TrackId implements Internal.EnumLite {
            UNKNOWN_TRACK(0),
            QA(50),
            ALPHA(100),
            BETA(200),
            CANARY(300);
            
            private static final Internal.EnumLiteMap<TrackId> internalValueMap = new Internal.EnumLiteMap<TrackId>() { // from class: com.google.wireless.android.vending.common.proto2api.SharedProtos.SharedEnums.TrackId.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public TrackId findValueByNumber(int number) {
                    return TrackId.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static TrackId forNumber(int value) {
                if (value != 0) {
                    if (value != 50) {
                        if (value != 100) {
                            if (value != 200) {
                                if (value == 300) {
                                    return CANARY;
                                }
                                return null;
                            }
                            return BETA;
                        }
                        return ALPHA;
                    }
                    return QA;
                }
                return UNKNOWN_TRACK;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            TrackId(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum ApkInstallLocation implements Internal.EnumLite {
            UNKNOWN_INSTALL_LOCATION(0),
            INTERNAL_ONLY(1),
            AUTO(2),
            PREFER_EXTERNAL(3);
            
            private static final Internal.EnumLiteMap<ApkInstallLocation> internalValueMap = new Internal.EnumLiteMap<ApkInstallLocation>() { // from class: com.google.wireless.android.vending.common.proto2api.SharedProtos.SharedEnums.ApkInstallLocation.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public ApkInstallLocation findValueByNumber(int number) {
                    return ApkInstallLocation.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static ApkInstallLocation forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value == 3) {
                                return PREFER_EXTERNAL;
                            }
                            return null;
                        }
                        return AUTO;
                    }
                    return INTERNAL_ONLY;
                }
                return UNKNOWN_INSTALL_LOCATION;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            ApkInstallLocation(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SharedEnums, SharedEnums.Builder> implements SharedEnumsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SharedEnums.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SharedEnums();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SharedEnums> parser = PARSER;
                    if (parser == null) {
                        synchronized (SharedEnums.class) {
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
            SharedEnums sharedEnums = new SharedEnums();
            DEFAULT_INSTANCE = sharedEnums;
            GeneratedMessageLite.registerDefaultInstance(SharedEnums.class, sharedEnums);
        }
    }

    /* renamed from: com.google.wireless.android.vending.common.proto2api.SharedProtos$1  reason: invalid class name */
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
}
