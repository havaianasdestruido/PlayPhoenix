package com.google.internal.play.music.innerjam.v1.visuals;

import com.google.internal.play.music.innerjam.v1.visuals.ColorV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class ImageReferenceV1Proto {

    /* loaded from: classes2.dex */
    public interface ImageReferenceOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public enum AspectRatio implements Internal.EnumLite {
        ASPECT_RATIO_UNSPECIFIED(0),
        ONE_BY_ONE(1),
        TWO_BY_ONE(2),
        THREE_BY_FOUR(3),
        FOUR_BY_THREE(4),
        THREE_BY_TWO(5),
        FIVE_BY_ONE(6),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<AspectRatio> internalValueMap = new Internal.EnumLiteMap<AspectRatio>() { // from class: com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto.AspectRatio.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AspectRatio findValueByNumber(int number) {
                return AspectRatio.forNumber(number);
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

        public static AspectRatio forNumber(int value) {
            switch (value) {
                case 0:
                    return ASPECT_RATIO_UNSPECIFIED;
                case 1:
                    return ONE_BY_ONE;
                case 2:
                    return TWO_BY_ONE;
                case 3:
                    return THREE_BY_FOUR;
                case 4:
                    return FOUR_BY_THREE;
                case 5:
                    return THREE_BY_TWO;
                case 6:
                    return FIVE_BY_ONE;
                default:
                    return null;
            }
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

        AspectRatio(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public enum ImageSource implements Internal.EnumLite {
        IMAGE_SOURCE_UNSPECIFIED(0),
        METAJAM(1),
        ARTPOP(2),
        STATIC(3),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<ImageSource> internalValueMap = new Internal.EnumLiteMap<ImageSource>() { // from class: com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto.ImageSource.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ImageSource findValueByNumber(int number) {
                return ImageSource.forNumber(number);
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

        public static ImageSource forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return STATIC;
                        }
                        return null;
                    }
                    return ARTPOP;
                }
                return METAJAM;
            }
            return IMAGE_SOURCE_UNSPECIFIED;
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

        ImageSource(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class ImageReference extends GeneratedMessageLite<ImageReference, ImageReference.Builder> implements ImageReferenceOrBuilder {
        private static final ImageReference DEFAULT_INSTANCE;
        private static volatile Parser<ImageReference> PARSER;
        private int aspectRatio_;
        private ColorV1Proto.Color representativeColor_;
        private int source_;
        private String url_ = "";

        private ImageReference() {
        }

        public String getUrl() {
            return this.url_;
        }

        public AspectRatio getAspectRatio() {
            AspectRatio forNumber = AspectRatio.forNumber(this.aspectRatio_);
            return forNumber == null ? AspectRatio.UNRECOGNIZED : forNumber;
        }

        public boolean hasRepresentativeColor() {
            return this.representativeColor_ != null;
        }

        public ColorV1Proto.Color getRepresentativeColor() {
            ColorV1Proto.Color color = this.representativeColor_;
            return color == null ? ColorV1Proto.Color.getDefaultInstance() : color;
        }

        public ImageSource getSource() {
            ImageSource forNumber = ImageSource.forNumber(this.source_);
            return forNumber == null ? ImageSource.UNRECOGNIZED : forNumber;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ImageReference, ImageReference.Builder> implements ImageReferenceOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ImageReference.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ImageReference();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0007\u0004\u0000\u0000\u0000\u0001Ȉ\u0004\f\u0005\t\u0007\f", new Object[]{"url_", "aspectRatio_", "representativeColor_", "source_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ImageReference> parser = PARSER;
                    if (parser == null) {
                        synchronized (ImageReference.class) {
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
            ImageReference imageReference = new ImageReference();
            DEFAULT_INSTANCE = imageReference;
            GeneratedMessageLite.registerDefaultInstance(ImageReference.class, imageReference);
        }

        public static ImageReference getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto$1  reason: invalid class name */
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
