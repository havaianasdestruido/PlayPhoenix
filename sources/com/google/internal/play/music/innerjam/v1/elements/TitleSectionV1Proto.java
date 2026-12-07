package com.google.internal.play.music.innerjam.v1.elements;

import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class TitleSectionV1Proto {

    /* loaded from: classes2.dex */
    public interface TitleSectionOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class TitleSection extends GeneratedMessageLite<TitleSection, TitleSection.Builder> implements TitleSectionOrBuilder {
        private static final TitleSection DEFAULT_INSTANCE;
        private static volatile Parser<TitleSection> PARSER;
        private Object subtitleType_;
        private Object titleType_;
        private int titleTypeCase_ = 0;
        private int subtitleTypeCase_ = 0;

        private TitleSection() {
        }

        /* loaded from: classes2.dex */
        public enum TitleTypeCase {
            TITLE(1),
            ACTIONABLE_TITLE(3),
            TITLETYPE_NOT_SET(0);
            
            private final int value;

            TitleTypeCase(int value) {
                this.value = value;
            }

            public static TitleTypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value == 3) {
                            return ACTIONABLE_TITLE;
                        }
                        return null;
                    }
                    return TITLE;
                }
                return TITLETYPE_NOT_SET;
            }
        }

        public TitleTypeCase getTitleTypeCase() {
            return TitleTypeCase.forNumber(this.titleTypeCase_);
        }

        /* loaded from: classes2.dex */
        public enum SubtitleTypeCase {
            SUBTITLE(2),
            ACTIONABLE_SUBTITLE(4),
            SUBTITLETYPE_NOT_SET(0);
            
            private final int value;

            SubtitleTypeCase(int value) {
                this.value = value;
            }

            public static SubtitleTypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 2) {
                        if (value == 4) {
                            return ACTIONABLE_SUBTITLE;
                        }
                        return null;
                    }
                    return SUBTITLE;
                }
                return SUBTITLETYPE_NOT_SET;
            }
        }

        public SubtitleTypeCase getSubtitleTypeCase() {
            return SubtitleTypeCase.forNumber(this.subtitleTypeCase_);
        }

        public AttributedTextV1Proto.AttributedText getTitle() {
            if (this.titleTypeCase_ == 1) {
                return (AttributedTextV1Proto.AttributedText) this.titleType_;
            }
            return AttributedTextV1Proto.AttributedText.getDefaultInstance();
        }

        public AttributedTextV1Proto.AttributedText getSubtitle() {
            if (this.subtitleTypeCase_ == 2) {
                return (AttributedTextV1Proto.AttributedText) this.subtitleType_;
            }
            return AttributedTextV1Proto.AttributedText.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<TitleSection, TitleSection.Builder> implements TitleSectionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(TitleSection.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new TitleSection();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0002\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0001", new Object[]{"titleType_", "titleTypeCase_", "subtitleType_", "subtitleTypeCase_", AttributedTextV1Proto.AttributedText.class, AttributedTextV1Proto.AttributedText.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TitleSection> parser = PARSER;
                    if (parser == null) {
                        synchronized (TitleSection.class) {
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
            TitleSection titleSection = new TitleSection();
            DEFAULT_INSTANCE = titleSection;
            GeneratedMessageLite.registerDefaultInstance(TitleSection.class, titleSection);
        }

        public static TitleSection getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.elements.TitleSectionV1Proto$1  reason: invalid class name */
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
