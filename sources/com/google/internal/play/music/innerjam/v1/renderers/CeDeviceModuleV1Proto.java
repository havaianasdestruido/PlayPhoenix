package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.innerjam.v1.renderers.CeDeviceCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.RenderContextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class CeDeviceModuleV1Proto {

    /* loaded from: classes2.dex */
    public interface CeDeviceModuleListOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface CeDeviceModuleOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface CeDeviceSectionOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class CeDeviceModuleList extends GeneratedMessageLite<CeDeviceModuleList, CeDeviceModuleList.Builder> implements CeDeviceModuleListOrBuilder {
        private static final CeDeviceModuleList DEFAULT_INSTANCE;
        private static volatile Parser<CeDeviceModuleList> PARSER;
        private Internal.ProtobufList<CeDeviceModule> modules_ = emptyProtobufList();

        private CeDeviceModuleList() {
        }

        public List<CeDeviceModule> getModulesList() {
            return this.modules_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CeDeviceModuleList, CeDeviceModuleList.Builder> implements CeDeviceModuleListOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CeDeviceModuleList.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CeDeviceModuleList();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"modules_", CeDeviceModule.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CeDeviceModuleList> parser = PARSER;
                    if (parser == null) {
                        synchronized (CeDeviceModuleList.class) {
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
            CeDeviceModuleList ceDeviceModuleList = new CeDeviceModuleList();
            DEFAULT_INSTANCE = ceDeviceModuleList;
            GeneratedMessageLite.registerDefaultInstance(CeDeviceModuleList.class, ceDeviceModuleList);
        }

        public static CeDeviceModuleList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.CeDeviceModuleV1Proto$1  reason: invalid class name */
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
    public static final class CeDeviceModule extends GeneratedMessageLite<CeDeviceModule, CeDeviceModule.Builder> implements CeDeviceModuleOrBuilder {
        private static final CeDeviceModule DEFAULT_INSTANCE;
        private static volatile Parser<CeDeviceModule> PARSER;
        private AttributedTextV1Proto.AttributedText moduleTitle_;
        private String moduleToken_ = "";
        private RenderContextV1Proto.RenderContext renderContext_;
        private CeDeviceSection section_;

        private CeDeviceModule() {
        }

        public boolean hasRenderContext() {
            return this.renderContext_ != null;
        }

        public RenderContextV1Proto.RenderContext getRenderContext() {
            RenderContextV1Proto.RenderContext renderContext = this.renderContext_;
            return renderContext == null ? RenderContextV1Proto.RenderContext.getDefaultInstance() : renderContext;
        }

        public boolean hasModuleTitle() {
            return this.moduleTitle_ != null;
        }

        public AttributedTextV1Proto.AttributedText getModuleTitle() {
            AttributedTextV1Proto.AttributedText attributedText = this.moduleTitle_;
            return attributedText == null ? AttributedTextV1Proto.AttributedText.getDefaultInstance() : attributedText;
        }

        public boolean hasSection() {
            return this.section_ != null;
        }

        public CeDeviceSection getSection() {
            CeDeviceSection ceDeviceSection = this.section_;
            return ceDeviceSection == null ? CeDeviceSection.getDefaultInstance() : ceDeviceSection;
        }

        public String getModuleToken() {
            return this.moduleToken_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CeDeviceModule, CeDeviceModule.Builder> implements CeDeviceModuleOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CeDeviceModule.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CeDeviceModule();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0005\u0004\u0000\u0000\u0000\u0001\t\u0003\t\u0004\t\u0005Ȉ", new Object[]{"renderContext_", "moduleTitle_", "section_", "moduleToken_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CeDeviceModule> parser = PARSER;
                    if (parser == null) {
                        synchronized (CeDeviceModule.class) {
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
            CeDeviceModule ceDeviceModule = new CeDeviceModule();
            DEFAULT_INSTANCE = ceDeviceModule;
            GeneratedMessageLite.registerDefaultInstance(CeDeviceModule.class, ceDeviceModule);
        }
    }

    /* loaded from: classes2.dex */
    public static final class CeDeviceSection extends GeneratedMessageLite<CeDeviceSection, CeDeviceSection.Builder> implements CeDeviceSectionOrBuilder {
        private static final CeDeviceSection DEFAULT_INSTANCE;
        private static volatile Parser<CeDeviceSection> PARSER;
        private int contentCase_ = 0;
        private Object content_;

        private CeDeviceSection() {
        }

        /* loaded from: classes2.dex */
        public enum ContentCase {
            RECENTS(1),
            LIBRARY(2),
            BROWSE(4),
            CE_DEVICE_CARD_LIST(3),
            CONTENT_NOT_SET(0);
            
            private final int value;

            ContentCase(int value) {
                this.value = value;
            }

            public static ContentCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value != 3) {
                                if (value == 4) {
                                    return BROWSE;
                                }
                                return null;
                            }
                            return CE_DEVICE_CARD_LIST;
                        }
                        return LIBRARY;
                    }
                    return RECENTS;
                }
                return CONTENT_NOT_SET;
            }
        }

        public ContentCase getContentCase() {
            return ContentCase.forNumber(this.contentCase_);
        }

        public CeDeviceCardV1Proto.CeDeviceCardList getCeDeviceCardList() {
            if (this.contentCase_ == 3) {
                return (CeDeviceCardV1Proto.CeDeviceCardList) this.content_;
            }
            return CeDeviceCardV1Proto.CeDeviceCardList.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CeDeviceSection, CeDeviceSection.Builder> implements CeDeviceSectionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CeDeviceSection.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CeDeviceSection();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0003\u0003\u0001\u0000\u0000\u0000\u0003<\u0000", new Object[]{"content_", "contentCase_", CeDeviceCardV1Proto.CeDeviceCardList.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CeDeviceSection> parser = PARSER;
                    if (parser == null) {
                        synchronized (CeDeviceSection.class) {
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
            CeDeviceSection ceDeviceSection = new CeDeviceSection();
            DEFAULT_INSTANCE = ceDeviceSection;
            GeneratedMessageLite.registerDefaultInstance(CeDeviceSection.class, ceDeviceSection);
        }

        public static CeDeviceSection getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
