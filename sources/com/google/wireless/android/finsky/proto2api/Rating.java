package com.google.wireless.android.finsky.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class Rating {

    /* loaded from: classes2.dex */
    public interface AggregateRatingOrBuilder extends MessageLiteOrBuilder {
    }

    /* renamed from: com.google.wireless.android.finsky.proto2api.Rating$1  reason: invalid class name */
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
    public static final class AggregateRating extends GeneratedMessageLite<AggregateRating, AggregateRating.Builder> implements AggregateRatingOrBuilder {
        private static final AggregateRating DEFAULT_INSTANCE;
        private static volatile Parser<AggregateRating> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private int type_ = 1;

        private AggregateRating() {
        }

        /* loaded from: classes2.dex */
        public enum AggregateRatingType implements Internal.EnumLite {
            FIVE_STAR_AVERAGE(1),
            FIVE_STAR_HISTOGRAM(2),
            THUMBS_UP_AND_DOWN(3);
            
            private static final Internal.EnumLiteMap<AggregateRatingType> internalValueMap = new Internal.EnumLiteMap<AggregateRatingType>() { // from class: com.google.wireless.android.finsky.proto2api.Rating.AggregateRating.AggregateRatingType.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public AggregateRatingType findValueByNumber(int number) {
                    return AggregateRatingType.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static AggregateRatingType forNumber(int value) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return THUMBS_UP_AND_DOWN;
                        }
                        return null;
                    }
                    return FIVE_STAR_HISTOGRAM;
                }
                return FIVE_STAR_AVERAGE;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return AggregateRatingTypeVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class AggregateRatingTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new AggregateRatingTypeVerifier();

                private AggregateRatingTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return AggregateRatingType.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            AggregateRatingType(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<AggregateRating, AggregateRating.Builder> implements AggregateRatingOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(AggregateRating.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new AggregateRating();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001Ԍ\u0000", new Object[]{"bitField0_", "type_", AggregateRatingType.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AggregateRating> parser = PARSER;
                    if (parser == null) {
                        synchronized (AggregateRating.class) {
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
            AggregateRating aggregateRating = new AggregateRating();
            DEFAULT_INSTANCE = aggregateRating;
            GeneratedMessageLite.registerDefaultInstance(AggregateRating.class, aggregateRating);
        }

        public static Parser<AggregateRating> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }
}
