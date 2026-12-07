package com.google.wireless.android.finsky.dfe.video.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class VideoCredit extends GeneratedMessageLite<VideoCredit, VideoCredit.Builder> implements VideoCreditOrBuilder {
    private static final VideoCredit DEFAULT_INSTANCE;
    private static volatile Parser<VideoCredit> PARSER;
    private int bitField0_;
    private int creditType_;
    private byte memoizedIsInitialized = 2;
    private String credit_ = "";

    private VideoCredit() {
    }

    /* loaded from: classes2.dex */
    public enum CreditType implements Internal.EnumLite {
        ACTOR(0),
        DIRECTOR(1),
        PRODUCER(2),
        WRITER(3);
        
        private static final Internal.EnumLiteMap<CreditType> internalValueMap = new Internal.EnumLiteMap<CreditType>() { // from class: com.google.wireless.android.finsky.dfe.video.proto2api.VideoCredit.CreditType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public CreditType findValueByNumber(int number) {
                return CreditType.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static CreditType forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return WRITER;
                        }
                        return null;
                    }
                    return PRODUCER;
                }
                return DIRECTOR;
            }
            return ACTOR;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return CreditTypeVerifier.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public static final class CreditTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new CreditTypeVerifier();

            private CreditTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int number) {
                return CreditType.forNumber(number) != null;
            }
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        CreditType(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<VideoCredit, VideoCredit.Builder> implements VideoCreditOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(VideoCredit.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.video.proto2api.VideoCredit$1  reason: invalid class name */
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

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new VideoCredit();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001Ԍ\u0000\u0002Ԉ\u0001", new Object[]{"bitField0_", "creditType_", CreditType.internalGetVerifier(), "credit_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VideoCredit> parser = PARSER;
                if (parser == null) {
                    synchronized (VideoCredit.class) {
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
        VideoCredit videoCredit = new VideoCredit();
        DEFAULT_INSTANCE = videoCredit;
        GeneratedMessageLite.registerDefaultInstance(VideoCredit.class, videoCredit);
    }

    public static Parser<VideoCredit> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
