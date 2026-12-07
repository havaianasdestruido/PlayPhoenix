package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.proto2api.Common;

/* loaded from: classes2.dex */
public final class SearchSuggest {

    /* loaded from: classes2.dex */
    public interface NavSuggestionOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SuggestTypeOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class SuggestType extends GeneratedMessageLite<SuggestType, SuggestType.Builder> implements SuggestTypeOrBuilder {
        private static final SuggestType DEFAULT_INSTANCE;
        private static volatile Parser<SuggestType> PARSER;

        private SuggestType() {
        }

        /* loaded from: classes2.dex */
        public enum Id implements Internal.EnumLite {
            UNKNOWN(1),
            QUERY_SUGGEST_TYPE(2),
            NAV_SUGGEST_TYPE(3),
            CAMPAIGN_SUGGEST_TYPE(4);
            
            private static final Internal.EnumLiteMap<Id> internalValueMap = new Internal.EnumLiteMap<Id>() { // from class: com.google.wireless.android.finsky.dfe.proto2api.SearchSuggest.SuggestType.Id.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Id findValueByNumber(int number) {
                    return Id.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Id forNumber(int value) {
                if (value != 1) {
                    if (value != 2) {
                        if (value != 3) {
                            if (value == 4) {
                                return CAMPAIGN_SUGGEST_TYPE;
                            }
                            return null;
                        }
                        return NAV_SUGGEST_TYPE;
                    }
                    return QUERY_SUGGEST_TYPE;
                }
                return UNKNOWN;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Id(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SuggestType, SuggestType.Builder> implements SuggestTypeOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SuggestType.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SuggestType();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SuggestType> parser = PARSER;
                    if (parser == null) {
                        synchronized (SuggestType.class) {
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
            SuggestType suggestType = new SuggestType();
            DEFAULT_INSTANCE = suggestType;
            GeneratedMessageLite.registerDefaultInstance(SuggestType.class, suggestType);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.proto2api.SearchSuggest$1  reason: invalid class name */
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
    public static final class NavSuggestion extends GeneratedMessageLite<NavSuggestion, NavSuggestion.Builder> implements NavSuggestionOrBuilder {
        private static final NavSuggestion DEFAULT_INSTANCE;
        private static volatile Parser<NavSuggestion> PARSER;
        private int bitField0_;
        private Common.Image image_;
        private byte memoizedIsInitialized = 2;

        private NavSuggestion() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<NavSuggestion, NavSuggestion.Builder> implements NavSuggestionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(NavSuggestion.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new NavSuggestion();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003Љ\u0003", new Object[]{"bitField0_", "image_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NavSuggestion> parser = PARSER;
                    if (parser == null) {
                        synchronized (NavSuggestion.class) {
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
            NavSuggestion navSuggestion = new NavSuggestion();
            DEFAULT_INSTANCE = navSuggestion;
            GeneratedMessageLite.registerDefaultInstance(NavSuggestion.class, navSuggestion);
        }

        public static Parser<NavSuggestion> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }
}
