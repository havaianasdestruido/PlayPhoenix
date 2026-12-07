package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.ads.v1.AdInfoV1Proto;
import com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.NumberedDescriptionSectionV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.PlayButtonV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.TitleSectionV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.ContextMenuV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.RenderContextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class SquarePlayableCardV1Proto {

    /* loaded from: classes2.dex */
    public interface SquarePlayableCardDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SquarePlayableCardListOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class SquarePlayableCardList extends GeneratedMessageLite<SquarePlayableCardList, SquarePlayableCardList.Builder> implements SquarePlayableCardListOrBuilder {
        private static final SquarePlayableCardList DEFAULT_INSTANCE;
        private static volatile Parser<SquarePlayableCardList> PARSER;
        private Internal.ProtobufList<SquarePlayableCardDescriptor> cards_ = emptyProtobufList();

        private SquarePlayableCardList() {
        }

        public List<SquarePlayableCardDescriptor> getCardsList() {
            return this.cards_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SquarePlayableCardList, SquarePlayableCardList.Builder> implements SquarePlayableCardListOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SquarePlayableCardList.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SquarePlayableCardList();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"cards_", SquarePlayableCardDescriptor.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SquarePlayableCardList> parser = PARSER;
                    if (parser == null) {
                        synchronized (SquarePlayableCardList.class) {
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
            SquarePlayableCardList squarePlayableCardList = new SquarePlayableCardList();
            DEFAULT_INSTANCE = squarePlayableCardList;
            GeneratedMessageLite.registerDefaultInstance(SquarePlayableCardList.class, squarePlayableCardList);
        }

        public static SquarePlayableCardList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.SquarePlayableCardV1Proto$1  reason: invalid class name */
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
    public static final class SquarePlayableCardDescriptor extends GeneratedMessageLite<SquarePlayableCardDescriptor, SquarePlayableCardDescriptor.Builder> implements SquarePlayableCardDescriptorOrBuilder {
        private static final SquarePlayableCardDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<SquarePlayableCardDescriptor> PARSER;
        private AdInfoV1Proto.AdInfo adInfo_;
        private ContextMenuV1Proto.ContextMenuDescriptor contextMenu_;
        private Object descriptionSection_;
        private int explicitnessIconType_;
        private ImageReferenceV1Proto.ImageReference imageReference_;
        private PlayableItemIdV1Proto.PlayableItemId itemId_;
        private PlayButtonV1Proto.PlayButton playButton_;
        private RenderContextV1Proto.RenderContext renderContext_;
        private int descriptionSectionCase_ = 0;
        private String a11YText_ = "";
        private String dismissalKey_ = "";

        private SquarePlayableCardDescriptor() {
        }

        /* loaded from: classes2.dex */
        public enum DescriptionSectionCase {
            TITLE_SECTION(4),
            NUMBERED_DESCRIPTION_SECTION(9),
            DESCRIPTIONSECTION_NOT_SET(0);
            
            private final int value;

            DescriptionSectionCase(int value) {
                this.value = value;
            }

            public static DescriptionSectionCase forNumber(int value) {
                if (value != 0) {
                    if (value != 4) {
                        if (value == 9) {
                            return NUMBERED_DESCRIPTION_SECTION;
                        }
                        return null;
                    }
                    return TITLE_SECTION;
                }
                return DESCRIPTIONSECTION_NOT_SET;
            }
        }

        public DescriptionSectionCase getDescriptionSectionCase() {
            return DescriptionSectionCase.forNumber(this.descriptionSectionCase_);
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

        public PlayableItemIdV1Proto.PlayableItemId getItemId() {
            PlayableItemIdV1Proto.PlayableItemId playableItemId = this.itemId_;
            return playableItemId == null ? PlayableItemIdV1Proto.PlayableItemId.getDefaultInstance() : playableItemId;
        }

        public boolean hasImageReference() {
            return this.imageReference_ != null;
        }

        public ImageReferenceV1Proto.ImageReference getImageReference() {
            ImageReferenceV1Proto.ImageReference imageReference = this.imageReference_;
            return imageReference == null ? ImageReferenceV1Proto.ImageReference.getDefaultInstance() : imageReference;
        }

        public TitleSectionV1Proto.TitleSection getTitleSection() {
            if (this.descriptionSectionCase_ == 4) {
                return (TitleSectionV1Proto.TitleSection) this.descriptionSection_;
            }
            return TitleSectionV1Proto.TitleSection.getDefaultInstance();
        }

        public NumberedDescriptionSectionV1Proto.NumberedDescriptionSection getNumberedDescriptionSection() {
            if (this.descriptionSectionCase_ == 9) {
                return (NumberedDescriptionSectionV1Proto.NumberedDescriptionSection) this.descriptionSection_;
            }
            return NumberedDescriptionSectionV1Proto.NumberedDescriptionSection.getDefaultInstance();
        }

        public String getA11YText() {
            return this.a11YText_;
        }

        public boolean hasPlayButton() {
            return this.playButton_ != null;
        }

        public PlayButtonV1Proto.PlayButton getPlayButton() {
            PlayButtonV1Proto.PlayButton playButton = this.playButton_;
            return playButton == null ? PlayButtonV1Proto.PlayButton.getDefaultInstance() : playButton;
        }

        public boolean hasContextMenu() {
            return this.contextMenu_ != null;
        }

        public ContextMenuV1Proto.ContextMenuDescriptor getContextMenu() {
            ContextMenuV1Proto.ContextMenuDescriptor contextMenuDescriptor = this.contextMenu_;
            return contextMenuDescriptor == null ? ContextMenuV1Proto.ContextMenuDescriptor.getDefaultInstance() : contextMenuDescriptor;
        }

        public String getDismissalKey() {
            return this.dismissalKey_;
        }

        public int getExplicitnessIconTypeValue() {
            return this.explicitnessIconType_;
        }

        public boolean hasAdInfo() {
            return this.adInfo_ != null;
        }

        public AdInfoV1Proto.AdInfo getAdInfo() {
            AdInfoV1Proto.AdInfo adInfo = this.adInfo_;
            return adInfo == null ? AdInfoV1Proto.AdInfo.getDefaultInstance() : adInfo;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SquarePlayableCardDescriptor, SquarePlayableCardDescriptor.Builder> implements SquarePlayableCardDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SquarePlayableCardDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SquarePlayableCardDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001\r\u000b\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004<\u0000\u0005Ȉ\u0007\t\b\t\t<\u0000\nȈ\f\f\r\t", new Object[]{"descriptionSection_", "descriptionSectionCase_", "renderContext_", "itemId_", "imageReference_", TitleSectionV1Proto.TitleSection.class, "a11YText_", "contextMenu_", "playButton_", NumberedDescriptionSectionV1Proto.NumberedDescriptionSection.class, "dismissalKey_", "explicitnessIconType_", "adInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SquarePlayableCardDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (SquarePlayableCardDescriptor.class) {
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
            SquarePlayableCardDescriptor squarePlayableCardDescriptor = new SquarePlayableCardDescriptor();
            DEFAULT_INSTANCE = squarePlayableCardDescriptor;
            GeneratedMessageLite.registerDefaultInstance(SquarePlayableCardDescriptor.class, squarePlayableCardDescriptor);
        }
    }
}
