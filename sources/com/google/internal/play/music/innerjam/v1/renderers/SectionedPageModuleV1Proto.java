package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.innerjam.v1.renderers.GridCollectionV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.ModalUserHeaderV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.RenderContextV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.SmallTextFooterV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.StackableEntitiesV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ColorV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class SectionedPageModuleV1Proto {

    /* loaded from: classes2.dex */
    public interface SectionedPageModuleContentOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SectionedPageModuleFooterOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SectionedPageModuleHeaderOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SectionedPageModuleOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class SectionedPageModule extends GeneratedMessageLite<SectionedPageModule, SectionedPageModule.Builder> implements SectionedPageModuleOrBuilder {
        private static final SectionedPageModule DEFAULT_INSTANCE;
        private static volatile Parser<SectionedPageModule> PARSER;
        private ColorV1Proto.Color backgroundColor_;
        private SectionedPageModuleContent content_;
        private SectionedPageModuleFooter footer_;
        private SectionedPageModuleHeader header_;
        private ImageReferenceV1Proto.ImageReference image_;
        private String moduleToken_ = "";
        private RenderContextV1Proto.RenderContext renderContext_;

        private SectionedPageModule() {
        }

        public RenderContextV1Proto.RenderContext getRenderContext() {
            RenderContextV1Proto.RenderContext renderContext = this.renderContext_;
            return renderContext == null ? RenderContextV1Proto.RenderContext.getDefaultInstance() : renderContext;
        }

        public String getModuleToken() {
            return this.moduleToken_;
        }

        public SectionedPageModuleHeader getHeader() {
            SectionedPageModuleHeader sectionedPageModuleHeader = this.header_;
            return sectionedPageModuleHeader == null ? SectionedPageModuleHeader.getDefaultInstance() : sectionedPageModuleHeader;
        }

        public SectionedPageModuleContent getContent() {
            SectionedPageModuleContent sectionedPageModuleContent = this.content_;
            return sectionedPageModuleContent == null ? SectionedPageModuleContent.getDefaultInstance() : sectionedPageModuleContent;
        }

        public boolean hasBackgroundColor() {
            return this.backgroundColor_ != null;
        }

        public ColorV1Proto.Color getBackgroundColor() {
            ColorV1Proto.Color color = this.backgroundColor_;
            return color == null ? ColorV1Proto.Color.getDefaultInstance() : color;
        }

        public ImageReferenceV1Proto.ImageReference getImage() {
            ImageReferenceV1Proto.ImageReference imageReference = this.image_;
            return imageReference == null ? ImageReferenceV1Proto.ImageReference.getDefaultInstance() : imageReference;
        }

        public boolean hasFooter() {
            return this.footer_ != null;
        }

        public SectionedPageModuleFooter getFooter() {
            SectionedPageModuleFooter sectionedPageModuleFooter = this.footer_;
            return sectionedPageModuleFooter == null ? SectionedPageModuleFooter.getDefaultInstance() : sectionedPageModuleFooter;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SectionedPageModule, SectionedPageModule.Builder> implements SectionedPageModuleOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SectionedPageModule.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SectionedPageModule();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\b\u0007\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003\t\u0004\t\u0006\t\u0007\t\b\t", new Object[]{"renderContext_", "moduleToken_", "header_", "content_", "backgroundColor_", "image_", "footer_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SectionedPageModule> parser = PARSER;
                    if (parser == null) {
                        synchronized (SectionedPageModule.class) {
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
            SectionedPageModule sectionedPageModule = new SectionedPageModule();
            DEFAULT_INSTANCE = sectionedPageModule;
            GeneratedMessageLite.registerDefaultInstance(SectionedPageModule.class, sectionedPageModule);
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.SectionedPageModuleV1Proto$1  reason: invalid class name */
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
    public static final class SectionedPageModuleHeader extends GeneratedMessageLite<SectionedPageModuleHeader, SectionedPageModuleHeader.Builder> implements SectionedPageModuleHeaderOrBuilder {
        private static final SectionedPageModuleHeader DEFAULT_INSTANCE;
        private static volatile Parser<SectionedPageModuleHeader> PARSER;
        private int typeCase_ = 0;
        private Object type_;

        private SectionedPageModuleHeader() {
        }

        /* loaded from: classes2.dex */
        public enum TypeCase {
            HEADLINE_HEADER(1),
            TEXT_HEADER(2),
            LINK_HEADER(3),
            MODAL_USER_HEADER(4),
            TYPE_NOT_SET(0);
            
            private final int value;

            TypeCase(int value) {
                this.value = value;
            }

            public static TypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value != 3) {
                                if (value == 4) {
                                    return MODAL_USER_HEADER;
                                }
                                return null;
                            }
                            return LINK_HEADER;
                        }
                        return TEXT_HEADER;
                    }
                    return HEADLINE_HEADER;
                }
                return TYPE_NOT_SET;
            }
        }

        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        public boolean hasModalUserHeader() {
            return this.typeCase_ == 4;
        }

        public ModalUserHeaderV1Proto.ModalUserHeaderDescriptor getModalUserHeader() {
            if (this.typeCase_ == 4) {
                return (ModalUserHeaderV1Proto.ModalUserHeaderDescriptor) this.type_;
            }
            return ModalUserHeaderV1Proto.ModalUserHeaderDescriptor.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SectionedPageModuleHeader, SectionedPageModuleHeader.Builder> implements SectionedPageModuleHeaderOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SectionedPageModuleHeader.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SectionedPageModuleHeader();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0004\u0004\u0001\u0000\u0000\u0000\u0004<\u0000", new Object[]{"type_", "typeCase_", ModalUserHeaderV1Proto.ModalUserHeaderDescriptor.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SectionedPageModuleHeader> parser = PARSER;
                    if (parser == null) {
                        synchronized (SectionedPageModuleHeader.class) {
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
            SectionedPageModuleHeader sectionedPageModuleHeader = new SectionedPageModuleHeader();
            DEFAULT_INSTANCE = sectionedPageModuleHeader;
            GeneratedMessageLite.registerDefaultInstance(SectionedPageModuleHeader.class, sectionedPageModuleHeader);
        }

        public static SectionedPageModuleHeader getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class SectionedPageModuleFooter extends GeneratedMessageLite<SectionedPageModuleFooter, SectionedPageModuleFooter.Builder> implements SectionedPageModuleFooterOrBuilder {
        private static final SectionedPageModuleFooter DEFAULT_INSTANCE;
        private static volatile Parser<SectionedPageModuleFooter> PARSER;
        private int typeCase_ = 0;
        private Object type_;

        private SectionedPageModuleFooter() {
        }

        /* loaded from: classes2.dex */
        public enum TypeCase {
            SMALL_TEXT_FOOTER(1),
            TYPE_NOT_SET(0);
            
            private final int value;

            TypeCase(int value) {
                this.value = value;
            }

            public static TypeCase forNumber(int value) {
                if (value != 0) {
                    if (value == 1) {
                        return SMALL_TEXT_FOOTER;
                    }
                    return null;
                }
                return TYPE_NOT_SET;
            }
        }

        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        public SmallTextFooterV1Proto.SmallTextFooterDescriptor getSmallTextFooter() {
            if (this.typeCase_ == 1) {
                return (SmallTextFooterV1Proto.SmallTextFooterDescriptor) this.type_;
            }
            return SmallTextFooterV1Proto.SmallTextFooterDescriptor.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SectionedPageModuleFooter, SectionedPageModuleFooter.Builder> implements SectionedPageModuleFooterOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SectionedPageModuleFooter.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SectionedPageModuleFooter();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"type_", "typeCase_", SmallTextFooterV1Proto.SmallTextFooterDescriptor.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SectionedPageModuleFooter> parser = PARSER;
                    if (parser == null) {
                        synchronized (SectionedPageModuleFooter.class) {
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
            SectionedPageModuleFooter sectionedPageModuleFooter = new SectionedPageModuleFooter();
            DEFAULT_INSTANCE = sectionedPageModuleFooter;
            GeneratedMessageLite.registerDefaultInstance(SectionedPageModuleFooter.class, sectionedPageModuleFooter);
        }

        public static SectionedPageModuleFooter getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class SectionedPageModuleContent extends GeneratedMessageLite<SectionedPageModuleContent, SectionedPageModuleContent.Builder> implements SectionedPageModuleContentOrBuilder {
        private static final SectionedPageModuleContent DEFAULT_INSTANCE;
        private static volatile Parser<SectionedPageModuleContent> PARSER;
        private int contentCase_ = 0;
        private Object content_;

        private SectionedPageModuleContent() {
        }

        /* loaded from: classes2.dex */
        public enum ContentCase {
            VERTICAL_LIST(1),
            GRID_COLLECTION(2),
            STACKABLE_ENTITY(3),
            CONTENT_NOT_SET(0);
            
            private final int value;

            ContentCase(int value) {
                this.value = value;
            }

            public static ContentCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value == 3) {
                                return STACKABLE_ENTITY;
                            }
                            return null;
                        }
                        return GRID_COLLECTION;
                    }
                    return VERTICAL_LIST;
                }
                return CONTENT_NOT_SET;
            }
        }

        public ContentCase getContentCase() {
            return ContentCase.forNumber(this.contentCase_);
        }

        public StackableEntitiesV1Proto.StackableEntities getStackableEntity() {
            if (this.contentCase_ == 3) {
                return (StackableEntitiesV1Proto.StackableEntities) this.content_;
            }
            return StackableEntitiesV1Proto.StackableEntities.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SectionedPageModuleContent, SectionedPageModuleContent.Builder> implements SectionedPageModuleContentOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SectionedPageModuleContent.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SectionedPageModuleContent();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"content_", "contentCase_", GridCollectionV1Proto.GridCollection.class, StackableEntitiesV1Proto.StackableEntities.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SectionedPageModuleContent> parser = PARSER;
                    if (parser == null) {
                        synchronized (SectionedPageModuleContent.class) {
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
            SectionedPageModuleContent sectionedPageModuleContent = new SectionedPageModuleContent();
            DEFAULT_INSTANCE = sectionedPageModuleContent;
            GeneratedMessageLite.registerDefaultInstance(SectionedPageModuleContent.class, sectionedPageModuleContent);
        }

        public static SectionedPageModuleContent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
