package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.ads.v1.AdInfoV1Proto;
import com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.PlayButtonV1Proto;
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
public final class WidePlayableCardV1Proto {

    /* loaded from: classes2.dex */
    public interface WidePlayableCardDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface WidePlayableCardListOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class WidePlayableCardList extends GeneratedMessageLite<WidePlayableCardList, WidePlayableCardList.Builder> implements WidePlayableCardListOrBuilder {
        private static final WidePlayableCardList DEFAULT_INSTANCE;
        private static volatile Parser<WidePlayableCardList> PARSER;
        private Internal.ProtobufList<WidePlayableCardDescriptor> cards_ = emptyProtobufList();

        private WidePlayableCardList() {
        }

        public List<WidePlayableCardDescriptor> getCardsList() {
            return this.cards_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<WidePlayableCardList, WidePlayableCardList.Builder> implements WidePlayableCardListOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(WidePlayableCardList.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new WidePlayableCardList();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"cards_", WidePlayableCardDescriptor.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WidePlayableCardList> parser = PARSER;
                    if (parser == null) {
                        synchronized (WidePlayableCardList.class) {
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
            WidePlayableCardList widePlayableCardList = new WidePlayableCardList();
            DEFAULT_INSTANCE = widePlayableCardList;
            GeneratedMessageLite.registerDefaultInstance(WidePlayableCardList.class, widePlayableCardList);
        }

        public static WidePlayableCardList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.WidePlayableCardV1Proto$1  reason: invalid class name */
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
    public static final class WidePlayableCardDescriptor extends GeneratedMessageLite<WidePlayableCardDescriptor, WidePlayableCardDescriptor.Builder> implements WidePlayableCardDescriptorOrBuilder {
        private static final WidePlayableCardDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<WidePlayableCardDescriptor> PARSER;
        private AdInfoV1Proto.AdInfo adInfo_;
        private ContextMenuV1Proto.ContextMenuDescriptor contextMenu_;
        private AttributedTextV1Proto.AttributedText description_;
        private int explicitnessIconType_;
        private ImageReferenceV1Proto.ImageReference imageReference_;
        private PlayableItemIdV1Proto.PlayableItemId itemId_;
        private PlayButtonV1Proto.PlayButton playButton_;
        private RenderContextV1Proto.RenderContext renderContext_;
        private Object titleType_;
        private int titleTypeCase_ = 0;
        private String a11YText_ = "";
        private String dismissalKey_ = "";

        private WidePlayableCardDescriptor() {
        }

        /* loaded from: classes2.dex */
        public enum TitleTypeCase {
            TITLE(5),
            ACTIONABLE_TITLE(12),
            TITLETYPE_NOT_SET(0);
            
            private final int value;

            TitleTypeCase(int value) {
                this.value = value;
            }

            public static TitleTypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 5) {
                        if (value == 12) {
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

        public AttributedTextV1Proto.AttributedText getTitle() {
            if (this.titleTypeCase_ == 5) {
                return (AttributedTextV1Proto.AttributedText) this.titleType_;
            }
            return AttributedTextV1Proto.AttributedText.getDefaultInstance();
        }

        public boolean hasDescription() {
            return this.description_ != null;
        }

        public AttributedTextV1Proto.AttributedText getDescription() {
            AttributedTextV1Proto.AttributedText attributedText = this.description_;
            return attributedText == null ? AttributedTextV1Proto.AttributedText.getDefaultInstance() : attributedText;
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
        public static final class Builder extends GeneratedMessageLite.Builder<WidePlayableCardDescriptor, WidePlayableCardDescriptor.Builder> implements WidePlayableCardDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(WidePlayableCardDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new WidePlayableCardDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001\r\u000b\u0000\u0000\u0000\u0001\t\u0002\t\u0004\t\u0005<\u0000\u0006\t\u0007Ȉ\b\t\t\t\nȈ\u000b\f\r\t", new Object[]{"titleType_", "titleTypeCase_", "renderContext_", "itemId_", "imageReference_", AttributedTextV1Proto.AttributedText.class, "description_", "a11YText_", "playButton_", "contextMenu_", "dismissalKey_", "explicitnessIconType_", "adInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WidePlayableCardDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (WidePlayableCardDescriptor.class) {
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
            WidePlayableCardDescriptor widePlayableCardDescriptor = new WidePlayableCardDescriptor();
            DEFAULT_INSTANCE = widePlayableCardDescriptor;
            GeneratedMessageLite.registerDefaultInstance(WidePlayableCardDescriptor.class, widePlayableCardDescriptor);
        }
    }
}
