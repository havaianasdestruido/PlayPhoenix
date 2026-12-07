package com.google.internal.play.music.innerjam.v1.visuals;

import com.google.internal.play.music.innerjam.v1.visuals.ColorV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class AttributedTextV1Proto {

    /* loaded from: classes2.dex */
    public interface AttributedTextOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public enum TextDecoration implements Internal.EnumLite {
        TEXT_DECORATIONS_UNSPECIFIED(0),
        STRONG(1),
        UNDERLINE(2),
        EMPHASIS(3),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<TextDecoration> internalValueMap = new Internal.EnumLiteMap<TextDecoration>() { // from class: com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto.TextDecoration.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public TextDecoration findValueByNumber(int number) {
                return TextDecoration.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        public static TextDecoration forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return EMPHASIS;
                        }
                        return null;
                    }
                    return UNDERLINE;
                }
                return STRONG;
            }
            return TEXT_DECORATIONS_UNSPECIFIED;
        }

        @Override // java.lang.Enum
        public String toString() {
            StringBuilder sb = new StringBuilder("<");
            sb.append(getClass().getName());
            sb.append('@');
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            if (this != UNRECOGNIZED) {
                sb.append(" number=");
                sb.append(getNumber());
            }
            sb.append(" name=");
            sb.append(name());
            sb.append('>');
            return sb.toString();
        }

        TextDecoration(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class AttributedText extends GeneratedMessageLite<AttributedText, AttributedText.Builder> implements AttributedTextOrBuilder {
        private static final AttributedText DEFAULT_INSTANCE;
        private static volatile Parser<AttributedText> PARSER;
        private static final Internal.ListAdapter.Converter<Integer, TextDecoration> decoration_converter_ = new Internal.ListAdapter.Converter<Integer, TextDecoration>() { // from class: com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto.AttributedText.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public TextDecoration convert(Integer from) {
                TextDecoration forNumber = TextDecoration.forNumber(from.intValue());
                return forNumber == null ? TextDecoration.UNRECOGNIZED : forNumber;
            }
        };
        private ColorV1Proto.Color color_;
        private String text_ = "";
        private Internal.IntList decoration_ = emptyIntList();

        private AttributedText() {
        }

        public String getText() {
            return this.text_;
        }

        public ColorV1Proto.Color getColor() {
            ColorV1Proto.Color color = this.color_;
            return color == null ? ColorV1Proto.Color.getDefaultInstance() : color;
        }

        static {
            AttributedText attributedText = new AttributedText();
            DEFAULT_INSTANCE = attributedText;
            GeneratedMessageLite.registerDefaultInstance(AttributedText.class, attributedText);
        }

        public List<TextDecoration> getDecorationList() {
            return new Internal.ListAdapter(this.decoration_, decoration_converter_);
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<AttributedText, AttributedText.Builder> implements AttributedTextOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(AttributedText.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new AttributedText();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0004\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\t\u0004,", new Object[]{"text_", "color_", "decoration_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AttributedText> parser = PARSER;
                    if (parser == null) {
                        synchronized (AttributedText.class) {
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

        public static AttributedText getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto$1  reason: invalid class name */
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
