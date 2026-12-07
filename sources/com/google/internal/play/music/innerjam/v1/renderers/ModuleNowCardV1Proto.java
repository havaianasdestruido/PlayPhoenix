package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.ads.v1.AdInfoV1Proto;
import com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.NumberedDescriptionSectionV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.PlayButtonV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.TitleSectionV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.RenderContextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ColorV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class ModuleNowCardV1Proto {

    /* loaded from: classes2.dex */
    public interface ModuleNowCardDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class ModuleNowCardDescriptor extends GeneratedMessageLite<ModuleNowCardDescriptor, ModuleNowCardDescriptor.Builder> implements ModuleNowCardDescriptorOrBuilder {
        private static final ModuleNowCardDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<ModuleNowCardDescriptor> PARSER;
        private AdInfoV1Proto.AdInfo adInfo_;
        private int explicitnessIconType_;
        private AttributedTextV1Proto.AttributedText itemDescription_;
        private PlayableItemIdV1Proto.PlayableItemId itemId_;
        private ImageReferenceV1Proto.ImageReference itemImageReference_;
        private PlayButtonV1Proto.PlayButton itemPlayButton_;
        private Object itemTitleSectionType_;
        private ImageReferenceV1Proto.ImageReference moduleImageReference_;
        private RenderContextV1Proto.RenderContext moduleRenderContext_;
        private ColorV1Proto.Color moduleScrimColor_;
        private TitleSectionV1Proto.TitleSection moduleTitleSection_;
        private ColorV1Proto.Color moduleTitleUnderlineColor_;
        private int itemTitleSectionTypeCase_ = 0;
        private String moduleToken_ = "";
        private String moduleA11YText_ = "";
        private String itemA11YText_ = "";

        private ModuleNowCardDescriptor() {
        }

        /* loaded from: classes2.dex */
        public enum ItemTitleSectionTypeCase {
            ITEM_TITLE_SECTION(7),
            ITEM_NUMBERED_TITLE_SECTION(15),
            ITEMTITLESECTIONTYPE_NOT_SET(0);
            
            private final int value;

            ItemTitleSectionTypeCase(int value) {
                this.value = value;
            }

            public static ItemTitleSectionTypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 7) {
                        if (value == 15) {
                            return ITEM_NUMBERED_TITLE_SECTION;
                        }
                        return null;
                    }
                    return ITEM_TITLE_SECTION;
                }
                return ITEMTITLESECTIONTYPE_NOT_SET;
            }
        }

        public ItemTitleSectionTypeCase getItemTitleSectionTypeCase() {
            return ItemTitleSectionTypeCase.forNumber(this.itemTitleSectionTypeCase_);
        }

        public boolean hasModuleRenderContext() {
            return this.moduleRenderContext_ != null;
        }

        public RenderContextV1Proto.RenderContext getModuleRenderContext() {
            RenderContextV1Proto.RenderContext renderContext = this.moduleRenderContext_;
            return renderContext == null ? RenderContextV1Proto.RenderContext.getDefaultInstance() : renderContext;
        }

        @Deprecated
        public String getModuleToken() {
            return this.moduleToken_;
        }

        public boolean hasModuleTitleSection() {
            return this.moduleTitleSection_ != null;
        }

        public TitleSectionV1Proto.TitleSection getModuleTitleSection() {
            TitleSectionV1Proto.TitleSection titleSection = this.moduleTitleSection_;
            return titleSection == null ? TitleSectionV1Proto.TitleSection.getDefaultInstance() : titleSection;
        }

        public boolean hasModuleTitleUnderlineColor() {
            return this.moduleTitleUnderlineColor_ != null;
        }

        public ColorV1Proto.Color getModuleTitleUnderlineColor() {
            ColorV1Proto.Color color = this.moduleTitleUnderlineColor_;
            return color == null ? ColorV1Proto.Color.getDefaultInstance() : color;
        }

        public String getModuleA11YText() {
            return this.moduleA11YText_;
        }

        public boolean hasModuleImageReference() {
            return this.moduleImageReference_ != null;
        }

        public ImageReferenceV1Proto.ImageReference getModuleImageReference() {
            ImageReferenceV1Proto.ImageReference imageReference = this.moduleImageReference_;
            return imageReference == null ? ImageReferenceV1Proto.ImageReference.getDefaultInstance() : imageReference;
        }

        public boolean hasModuleScrimColor() {
            return this.moduleScrimColor_ != null;
        }

        public ColorV1Proto.Color getModuleScrimColor() {
            ColorV1Proto.Color color = this.moduleScrimColor_;
            return color == null ? ColorV1Proto.Color.getDefaultInstance() : color;
        }

        public boolean hasItemId() {
            return this.itemId_ != null;
        }

        public PlayableItemIdV1Proto.PlayableItemId getItemId() {
            PlayableItemIdV1Proto.PlayableItemId playableItemId = this.itemId_;
            return playableItemId == null ? PlayableItemIdV1Proto.PlayableItemId.getDefaultInstance() : playableItemId;
        }

        public boolean hasItemImageReference() {
            return this.itemImageReference_ != null;
        }

        public ImageReferenceV1Proto.ImageReference getItemImageReference() {
            ImageReferenceV1Proto.ImageReference imageReference = this.itemImageReference_;
            return imageReference == null ? ImageReferenceV1Proto.ImageReference.getDefaultInstance() : imageReference;
        }

        public TitleSectionV1Proto.TitleSection getItemTitleSection() {
            if (this.itemTitleSectionTypeCase_ == 7) {
                return (TitleSectionV1Proto.TitleSection) this.itemTitleSectionType_;
            }
            return TitleSectionV1Proto.TitleSection.getDefaultInstance();
        }

        public NumberedDescriptionSectionV1Proto.NumberedDescriptionSection getItemNumberedTitleSection() {
            if (this.itemTitleSectionTypeCase_ == 15) {
                return (NumberedDescriptionSectionV1Proto.NumberedDescriptionSection) this.itemTitleSectionType_;
            }
            return NumberedDescriptionSectionV1Proto.NumberedDescriptionSection.getDefaultInstance();
        }

        public boolean hasItemDescription() {
            return this.itemDescription_ != null;
        }

        public AttributedTextV1Proto.AttributedText getItemDescription() {
            AttributedTextV1Proto.AttributedText attributedText = this.itemDescription_;
            return attributedText == null ? AttributedTextV1Proto.AttributedText.getDefaultInstance() : attributedText;
        }

        public String getItemA11YText() {
            return this.itemA11YText_;
        }

        public boolean hasItemPlayButton() {
            return this.itemPlayButton_ != null;
        }

        public PlayButtonV1Proto.PlayButton getItemPlayButton() {
            PlayButtonV1Proto.PlayButton playButton = this.itemPlayButton_;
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
        public static final class Builder extends GeneratedMessageLite.Builder<ModuleNowCardDescriptor, ModuleNowCardDescriptor.Builder> implements ModuleNowCardDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ModuleNowCardDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ModuleNowCardDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0010\u0001\u0000\u0001\u0011\u0010\u0000\u0000\u0000\u0001Ȉ\u0002\t\u0003Ȉ\u0004\t\u0005\t\u0006\t\u0007<\u0000\bȈ\t\t\n\t\u000b\t\f\t\r\f\u000f<\u0000\u0010\t\u0011\t", new Object[]{"itemTitleSectionType_", "itemTitleSectionTypeCase_", "moduleToken_", "moduleTitleSection_", "moduleA11YText_", "moduleImageReference_", "itemId_", "itemImageReference_", TitleSectionV1Proto.TitleSection.class, "itemA11YText_", "itemPlayButton_", "moduleScrimColor_", "moduleRenderContext_", "itemDescription_", "explicitnessIconType_", NumberedDescriptionSectionV1Proto.NumberedDescriptionSection.class, "moduleTitleUnderlineColor_", "adInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ModuleNowCardDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (ModuleNowCardDescriptor.class) {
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
            ModuleNowCardDescriptor moduleNowCardDescriptor = new ModuleNowCardDescriptor();
            DEFAULT_INSTANCE = moduleNowCardDescriptor;
            GeneratedMessageLite.registerDefaultInstance(ModuleNowCardDescriptor.class, moduleNowCardDescriptor);
        }

        public static ModuleNowCardDescriptor getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.ModuleNowCardV1Proto$1  reason: invalid class name */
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
