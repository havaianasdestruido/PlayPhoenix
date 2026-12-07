package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.innerjam.v1.renderers.HomeRecentsV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.NowCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.NumberedItemV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.RenderContextV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.ServerRecentsV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.SquarePlayableCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.TallPlayableCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.WidePlayableCardV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ColorV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class FullBleedModuleV1Proto {

    /* loaded from: classes2.dex */
    public interface FullBleedModuleListOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface FullBleedModuleOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface FullBleedSectionOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class FullBleedModuleList extends GeneratedMessageLite<FullBleedModuleList, FullBleedModuleList.Builder> implements FullBleedModuleListOrBuilder {
        private static final FullBleedModuleList DEFAULT_INSTANCE;
        private static volatile Parser<FullBleedModuleList> PARSER;
        private int initialModuleIndex_;
        private Internal.ProtobufList<FullBleedModule> modules_ = emptyProtobufList();
        private String recentsModuleToken_ = "";

        private FullBleedModuleList() {
        }

        public List<FullBleedModule> getModulesList() {
            return this.modules_;
        }

        @Deprecated
        public int getInitialModuleIndex() {
            return this.initialModuleIndex_;
        }

        public String getRecentsModuleToken() {
            return this.recentsModuleToken_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FullBleedModuleList, FullBleedModuleList.Builder> implements FullBleedModuleListOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FullBleedModuleList.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FullBleedModuleList();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002\u0004\u0003Ȉ", new Object[]{"modules_", FullBleedModule.class, "initialModuleIndex_", "recentsModuleToken_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FullBleedModuleList> parser = PARSER;
                    if (parser == null) {
                        synchronized (FullBleedModuleList.class) {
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
            FullBleedModuleList fullBleedModuleList = new FullBleedModuleList();
            DEFAULT_INSTANCE = fullBleedModuleList;
            GeneratedMessageLite.registerDefaultInstance(FullBleedModuleList.class, fullBleedModuleList);
        }

        public static FullBleedModuleList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.FullBleedModuleV1Proto$1  reason: invalid class name */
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
    public static final class FullBleedModule extends GeneratedMessageLite<FullBleedModule, FullBleedModule.Builder> implements FullBleedModuleOrBuilder {
        private static final FullBleedModule DEFAULT_INSTANCE;
        private static volatile Parser<FullBleedModule> PARSER;
        private ColorV1Proto.Color backgroundColor_;
        private ImageReferenceV1Proto.ImageReference backgroundImageReference_;
        private Object modulePaginationActiveColorType_;
        private Object modulePaginationInactiveColorType_;
        private AttributedTextV1Proto.AttributedText moduleSubtitle_;
        private Object moduleTitleUnderlineColorType_;
        private AttributedTextV1Proto.AttributedText moduleTitle_;
        private RenderContextV1Proto.RenderContext renderContext_;
        private FullBleedSection singleSection_;
        private int moduleTitleUnderlineColorTypeCase_ = 0;
        private int modulePaginationActiveColorTypeCase_ = 0;
        private int modulePaginationInactiveColorTypeCase_ = 0;
        private String a11YText_ = "";
        private String moduleToken_ = "";

        private FullBleedModule() {
        }

        /* loaded from: classes2.dex */
        public enum ModuleTitleUnderlineColorTypeCase {
            MODULE_TITLE_UNDERLINE_COLOR(7),
            MODULE_TITLE_UNDERLINE_COLOR_ID(13),
            MODULETITLEUNDERLINECOLORTYPE_NOT_SET(0);
            
            private final int value;

            ModuleTitleUnderlineColorTypeCase(int value) {
                this.value = value;
            }

            public static ModuleTitleUnderlineColorTypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 7) {
                        if (value == 13) {
                            return MODULE_TITLE_UNDERLINE_COLOR_ID;
                        }
                        return null;
                    }
                    return MODULE_TITLE_UNDERLINE_COLOR;
                }
                return MODULETITLEUNDERLINECOLORTYPE_NOT_SET;
            }
        }

        public ModuleTitleUnderlineColorTypeCase getModuleTitleUnderlineColorTypeCase() {
            return ModuleTitleUnderlineColorTypeCase.forNumber(this.moduleTitleUnderlineColorTypeCase_);
        }

        /* loaded from: classes2.dex */
        public enum ModulePaginationActiveColorTypeCase {
            MODULE_PAGINATION_ACTIVE_COLOR(14),
            MODULE_PAGINATION_ACTIVE_COLOR_ID(15),
            MODULEPAGINATIONACTIVECOLORTYPE_NOT_SET(0);
            
            private final int value;

            ModulePaginationActiveColorTypeCase(int value) {
                this.value = value;
            }

            public static ModulePaginationActiveColorTypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 14) {
                        if (value == 15) {
                            return MODULE_PAGINATION_ACTIVE_COLOR_ID;
                        }
                        return null;
                    }
                    return MODULE_PAGINATION_ACTIVE_COLOR;
                }
                return MODULEPAGINATIONACTIVECOLORTYPE_NOT_SET;
            }
        }

        public ModulePaginationActiveColorTypeCase getModulePaginationActiveColorTypeCase() {
            return ModulePaginationActiveColorTypeCase.forNumber(this.modulePaginationActiveColorTypeCase_);
        }

        /* loaded from: classes2.dex */
        public enum ModulePaginationInactiveColorTypeCase {
            MODULE_PAGINATION_INACTIVE_COLOR(16),
            MODULE_PAGINATION_INACTIVE_COLOR_ID(17),
            MODULEPAGINATIONINACTIVECOLORTYPE_NOT_SET(0);
            
            private final int value;

            ModulePaginationInactiveColorTypeCase(int value) {
                this.value = value;
            }

            public static ModulePaginationInactiveColorTypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 16) {
                        if (value == 17) {
                            return MODULE_PAGINATION_INACTIVE_COLOR_ID;
                        }
                        return null;
                    }
                    return MODULE_PAGINATION_INACTIVE_COLOR;
                }
                return MODULEPAGINATIONINACTIVECOLORTYPE_NOT_SET;
            }
        }

        public ModulePaginationInactiveColorTypeCase getModulePaginationInactiveColorTypeCase() {
            return ModulePaginationInactiveColorTypeCase.forNumber(this.modulePaginationInactiveColorTypeCase_);
        }

        public boolean hasRenderContext() {
            return this.renderContext_ != null;
        }

        public RenderContextV1Proto.RenderContext getRenderContext() {
            RenderContextV1Proto.RenderContext renderContext = this.renderContext_;
            return renderContext == null ? RenderContextV1Proto.RenderContext.getDefaultInstance() : renderContext;
        }

        public boolean hasBackgroundImageReference() {
            return this.backgroundImageReference_ != null;
        }

        public ImageReferenceV1Proto.ImageReference getBackgroundImageReference() {
            ImageReferenceV1Proto.ImageReference imageReference = this.backgroundImageReference_;
            return imageReference == null ? ImageReferenceV1Proto.ImageReference.getDefaultInstance() : imageReference;
        }

        public String getA11YText() {
            return this.a11YText_;
        }

        public boolean hasModuleTitle() {
            return this.moduleTitle_ != null;
        }

        public AttributedTextV1Proto.AttributedText getModuleTitle() {
            AttributedTextV1Proto.AttributedText attributedText = this.moduleTitle_;
            return attributedText == null ? AttributedTextV1Proto.AttributedText.getDefaultInstance() : attributedText;
        }

        public ColorV1Proto.Color getModuleTitleUnderlineColor() {
            if (this.moduleTitleUnderlineColorTypeCase_ == 7) {
                return (ColorV1Proto.Color) this.moduleTitleUnderlineColorType_;
            }
            return ColorV1Proto.Color.getDefaultInstance();
        }

        public ColorV1Proto.Color getModulePaginationActiveColor() {
            if (this.modulePaginationActiveColorTypeCase_ == 14) {
                return (ColorV1Proto.Color) this.modulePaginationActiveColorType_;
            }
            return ColorV1Proto.Color.getDefaultInstance();
        }

        public ColorV1Proto.Color getModulePaginationInactiveColor() {
            if (this.modulePaginationInactiveColorTypeCase_ == 16) {
                return (ColorV1Proto.Color) this.modulePaginationInactiveColorType_;
            }
            return ColorV1Proto.Color.getDefaultInstance();
        }

        public boolean hasModuleSubtitle() {
            return this.moduleSubtitle_ != null;
        }

        public AttributedTextV1Proto.AttributedText getModuleSubtitle() {
            AttributedTextV1Proto.AttributedText attributedText = this.moduleSubtitle_;
            return attributedText == null ? AttributedTextV1Proto.AttributedText.getDefaultInstance() : attributedText;
        }

        public boolean hasSingleSection() {
            return this.singleSection_ != null;
        }

        public FullBleedSection getSingleSection() {
            FullBleedSection fullBleedSection = this.singleSection_;
            return fullBleedSection == null ? FullBleedSection.getDefaultInstance() : fullBleedSection;
        }

        public boolean hasBackgroundColor() {
            return this.backgroundColor_ != null;
        }

        public ColorV1Proto.Color getBackgroundColor() {
            ColorV1Proto.Color color = this.backgroundColor_;
            return color == null ? ColorV1Proto.Color.getDefaultInstance() : color;
        }

        public String getModuleToken() {
            return this.moduleToken_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FullBleedModule, FullBleedModule.Builder> implements FullBleedModuleOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FullBleedModule.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FullBleedModule();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0003\u0000\u0001\u0010\u000b\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003\t\u0004\t\u0005\t\u0007<\u0000\t\t\n\t\u000bȈ\u000e<\u0001\u0010<\u0002", new Object[]{"moduleTitleUnderlineColorType_", "moduleTitleUnderlineColorTypeCase_", "modulePaginationActiveColorType_", "modulePaginationActiveColorTypeCase_", "modulePaginationInactiveColorType_", "modulePaginationInactiveColorTypeCase_", "backgroundImageReference_", "a11YText_", "moduleTitle_", "moduleSubtitle_", "singleSection_", ColorV1Proto.Color.class, "backgroundColor_", "renderContext_", "moduleToken_", ColorV1Proto.Color.class, ColorV1Proto.Color.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FullBleedModule> parser = PARSER;
                    if (parser == null) {
                        synchronized (FullBleedModule.class) {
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
            FullBleedModule fullBleedModule = new FullBleedModule();
            DEFAULT_INSTANCE = fullBleedModule;
            GeneratedMessageLite.registerDefaultInstance(FullBleedModule.class, fullBleedModule);
        }
    }

    /* loaded from: classes2.dex */
    public static final class FullBleedSection extends GeneratedMessageLite<FullBleedSection, FullBleedSection.Builder> implements FullBleedSectionOrBuilder {
        private static final FullBleedSection DEFAULT_INSTANCE;
        private static volatile Parser<FullBleedSection> PARSER;
        private int contentCase_ = 0;
        private Object content_;

        private FullBleedSection() {
        }

        /* loaded from: classes2.dex */
        public enum ContentCase {
            RECENTS(1),
            SERVER_RECENTS(7),
            NUMBERED_ITEM_LIST(2),
            SQUARE_PLAYABLE_CARD_LIST(3),
            NOW_CARD_LIST(4),
            WIDE_PLAYABLE_CARD_LIST(5),
            TALL_PLAYABLE_CARD_LIST(6),
            CONTENT_NOT_SET(0);
            
            private final int value;

            ContentCase(int value) {
                this.value = value;
            }

            public static ContentCase forNumber(int value) {
                switch (value) {
                    case 0:
                        return CONTENT_NOT_SET;
                    case 1:
                        return RECENTS;
                    case 2:
                        return NUMBERED_ITEM_LIST;
                    case 3:
                        return SQUARE_PLAYABLE_CARD_LIST;
                    case 4:
                        return NOW_CARD_LIST;
                    case 5:
                        return WIDE_PLAYABLE_CARD_LIST;
                    case 6:
                        return TALL_PLAYABLE_CARD_LIST;
                    case 7:
                        return SERVER_RECENTS;
                    default:
                        return null;
                }
            }
        }

        public ContentCase getContentCase() {
            return ContentCase.forNumber(this.contentCase_);
        }

        public HomeRecentsV1Proto.HomeRecents getRecents() {
            if (this.contentCase_ == 1) {
                return (HomeRecentsV1Proto.HomeRecents) this.content_;
            }
            return HomeRecentsV1Proto.HomeRecents.getDefaultInstance();
        }

        public ServerRecentsV1Proto.ServerRecents getServerRecents() {
            if (this.contentCase_ == 7) {
                return (ServerRecentsV1Proto.ServerRecents) this.content_;
            }
            return ServerRecentsV1Proto.ServerRecents.getDefaultInstance();
        }

        public NumberedItemV1Proto.NumberedItemList getNumberedItemList() {
            if (this.contentCase_ == 2) {
                return (NumberedItemV1Proto.NumberedItemList) this.content_;
            }
            return NumberedItemV1Proto.NumberedItemList.getDefaultInstance();
        }

        public SquarePlayableCardV1Proto.SquarePlayableCardList getSquarePlayableCardList() {
            if (this.contentCase_ == 3) {
                return (SquarePlayableCardV1Proto.SquarePlayableCardList) this.content_;
            }
            return SquarePlayableCardV1Proto.SquarePlayableCardList.getDefaultInstance();
        }

        public NowCardV1Proto.NowCardList getNowCardList() {
            if (this.contentCase_ == 4) {
                return (NowCardV1Proto.NowCardList) this.content_;
            }
            return NowCardV1Proto.NowCardList.getDefaultInstance();
        }

        public WidePlayableCardV1Proto.WidePlayableCardList getWidePlayableCardList() {
            if (this.contentCase_ == 5) {
                return (WidePlayableCardV1Proto.WidePlayableCardList) this.content_;
            }
            return WidePlayableCardV1Proto.WidePlayableCardList.getDefaultInstance();
        }

        public TallPlayableCardV1Proto.TallPlayableCardList getTallPlayableCardList() {
            if (this.contentCase_ == 6) {
                return (TallPlayableCardV1Proto.TallPlayableCardList) this.content_;
            }
            return TallPlayableCardV1Proto.TallPlayableCardList.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FullBleedSection, FullBleedSection.Builder> implements FullBleedSectionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FullBleedSection.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FullBleedSection();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"content_", "contentCase_", HomeRecentsV1Proto.HomeRecents.class, NumberedItemV1Proto.NumberedItemList.class, SquarePlayableCardV1Proto.SquarePlayableCardList.class, NowCardV1Proto.NowCardList.class, WidePlayableCardV1Proto.WidePlayableCardList.class, TallPlayableCardV1Proto.TallPlayableCardList.class, ServerRecentsV1Proto.ServerRecents.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FullBleedSection> parser = PARSER;
                    if (parser == null) {
                        synchronized (FullBleedSection.class) {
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
            FullBleedSection fullBleedSection = new FullBleedSection();
            DEFAULT_INSTANCE = fullBleedSection;
            GeneratedMessageLite.registerDefaultInstance(FullBleedSection.class, fullBleedSection);
        }

        public static FullBleedSection getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
