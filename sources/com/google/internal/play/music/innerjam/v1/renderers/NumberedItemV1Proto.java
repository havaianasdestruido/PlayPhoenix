package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.identifiers.v1.AudioIdV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.TitleSectionV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.ContextMenuV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.RenderContextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class NumberedItemV1Proto {

    /* loaded from: classes2.dex */
    public interface NumberedItemDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface NumberedItemListOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class NumberedItemList extends GeneratedMessageLite<NumberedItemList, NumberedItemList.Builder> implements NumberedItemListOrBuilder {
        private static final NumberedItemList DEFAULT_INSTANCE;
        private static volatile Parser<NumberedItemList> PARSER;
        private int itemDividerLineColorTypeCase_;
        private Object itemDividerLineColorType_;
        private Internal.ProtobufList<NumberedItemDescriptor> items_ = emptyProtobufList();

        private NumberedItemList() {
        }

        public List<NumberedItemDescriptor> getItemsList() {
            return this.items_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<NumberedItemList, NumberedItemList.Builder> implements NumberedItemListOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(NumberedItemList.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new NumberedItemList();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"itemDividerLineColorType_", "itemDividerLineColorTypeCase_", "items_", NumberedItemDescriptor.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NumberedItemList> parser = PARSER;
                    if (parser == null) {
                        synchronized (NumberedItemList.class) {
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
            NumberedItemList numberedItemList = new NumberedItemList();
            DEFAULT_INSTANCE = numberedItemList;
            GeneratedMessageLite.registerDefaultInstance(NumberedItemList.class, numberedItemList);
        }

        public static NumberedItemList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.NumberedItemV1Proto$1  reason: invalid class name */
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
    public static final class NumberedItemDescriptor extends GeneratedMessageLite<NumberedItemDescriptor, NumberedItemDescriptor.Builder> implements NumberedItemDescriptorOrBuilder {
        private static final NumberedItemDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<NumberedItemDescriptor> PARSER;
        private String a11YText_ = "";
        private ContextMenuV1Proto.ContextMenuDescriptor contextMenu_;
        private int explicitnessIconType_;
        private ImageReferenceV1Proto.ImageReference imageReference_;
        private AudioIdV1Proto.AudioId itemId_;
        private AttributedTextV1Proto.AttributedText number_;
        private RenderContextV1Proto.RenderContext renderContext_;
        private TitleSectionV1Proto.TitleSection titleSection_;

        private NumberedItemDescriptor() {
        }

        public boolean hasRenderContext() {
            return this.renderContext_ != null;
        }

        public RenderContextV1Proto.RenderContext getRenderContext() {
            RenderContextV1Proto.RenderContext renderContext = this.renderContext_;
            return renderContext == null ? RenderContextV1Proto.RenderContext.getDefaultInstance() : renderContext;
        }

        public boolean hasItemId() {
            return this.itemId_ != null;
        }

        public AudioIdV1Proto.AudioId getItemId() {
            AudioIdV1Proto.AudioId audioId = this.itemId_;
            return audioId == null ? AudioIdV1Proto.AudioId.getDefaultInstance() : audioId;
        }

        public boolean hasNumber() {
            return this.number_ != null;
        }

        public AttributedTextV1Proto.AttributedText getNumber() {
            AttributedTextV1Proto.AttributedText attributedText = this.number_;
            return attributedText == null ? AttributedTextV1Proto.AttributedText.getDefaultInstance() : attributedText;
        }

        public boolean hasImageReference() {
            return this.imageReference_ != null;
        }

        public ImageReferenceV1Proto.ImageReference getImageReference() {
            ImageReferenceV1Proto.ImageReference imageReference = this.imageReference_;
            return imageReference == null ? ImageReferenceV1Proto.ImageReference.getDefaultInstance() : imageReference;
        }

        public boolean hasTitleSection() {
            return this.titleSection_ != null;
        }

        public TitleSectionV1Proto.TitleSection getTitleSection() {
            TitleSectionV1Proto.TitleSection titleSection = this.titleSection_;
            return titleSection == null ? TitleSectionV1Proto.TitleSection.getDefaultInstance() : titleSection;
        }

        public String getA11YText() {
            return this.a11YText_;
        }

        public boolean hasContextMenu() {
            return this.contextMenu_ != null;
        }

        public ContextMenuV1Proto.ContextMenuDescriptor getContextMenu() {
            ContextMenuV1Proto.ContextMenuDescriptor contextMenuDescriptor = this.contextMenu_;
            return contextMenuDescriptor == null ? ContextMenuV1Proto.ContextMenuDescriptor.getDefaultInstance() : contextMenuDescriptor;
        }

        public int getExplicitnessIconTypeValue() {
            return this.explicitnessIconType_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<NumberedItemDescriptor, NumberedItemDescriptor.Builder> implements NumberedItemDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(NumberedItemDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new NumberedItemDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\f\b\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004\t\u0005\t\u0006Ȉ\b\t\f\f", new Object[]{"renderContext_", "itemId_", "number_", "imageReference_", "titleSection_", "a11YText_", "contextMenu_", "explicitnessIconType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NumberedItemDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (NumberedItemDescriptor.class) {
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
            NumberedItemDescriptor numberedItemDescriptor = new NumberedItemDescriptor();
            DEFAULT_INSTANCE = numberedItemDescriptor;
            GeneratedMessageLite.registerDefaultInstance(NumberedItemDescriptor.class, numberedItemDescriptor);
        }
    }
}
