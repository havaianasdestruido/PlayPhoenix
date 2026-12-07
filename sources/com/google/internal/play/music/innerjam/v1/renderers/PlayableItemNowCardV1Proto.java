package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.ads.v1.AdInfoV1Proto;
import com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.PlayButtonV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.TitleSectionV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class PlayableItemNowCardV1Proto {

    /* loaded from: classes2.dex */
    public interface PlayableItemNowCardDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class PlayableItemNowCardDescriptor extends GeneratedMessageLite<PlayableItemNowCardDescriptor, PlayableItemNowCardDescriptor.Builder> implements PlayableItemNowCardDescriptorOrBuilder {
        private static final PlayableItemNowCardDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<PlayableItemNowCardDescriptor> PARSER;
        private String a11YText_ = "";
        private AdInfoV1Proto.AdInfo adInfo_;
        private int explicitnessIconType_;
        private ImageReferenceV1Proto.ImageReference imageReference_;
        private PlayableItemIdV1Proto.PlayableItemId itemId_;
        private PlayButtonV1Proto.PlayButton playButton_;
        private TitleSectionV1Proto.TitleSection titleSection_;

        private PlayableItemNowCardDescriptor() {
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

        public boolean hasPlayButton() {
            return this.playButton_ != null;
        }

        public PlayButtonV1Proto.PlayButton getPlayButton() {
            PlayButtonV1Proto.PlayButton playButton = this.playButton_;
            return playButton == null ? PlayButtonV1Proto.PlayButton.getDefaultInstance() : playButton;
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
        public static final class Builder extends GeneratedMessageLite.Builder<PlayableItemNowCardDescriptor, PlayableItemNowCardDescriptor.Builder> implements PlayableItemNowCardDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PlayableItemNowCardDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PlayableItemNowCardDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004Ȉ\u0005\t\u0006\f\u0007\t", new Object[]{"itemId_", "imageReference_", "titleSection_", "a11YText_", "playButton_", "explicitnessIconType_", "adInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PlayableItemNowCardDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (PlayableItemNowCardDescriptor.class) {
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
            PlayableItemNowCardDescriptor playableItemNowCardDescriptor = new PlayableItemNowCardDescriptor();
            DEFAULT_INSTANCE = playableItemNowCardDescriptor;
            GeneratedMessageLite.registerDefaultInstance(PlayableItemNowCardDescriptor.class, playableItemNowCardDescriptor);
        }

        public static PlayableItemNowCardDescriptor getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.PlayableItemNowCardV1Proto$1  reason: invalid class name */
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
