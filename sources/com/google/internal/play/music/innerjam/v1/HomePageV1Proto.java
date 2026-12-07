package com.google.internal.play.music.innerjam.v1;

import com.google.internal.play.music.innerjam.v1.renderers.CeDeviceModuleV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.FullBleedModuleV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class HomePageV1Proto {

    /* loaded from: classes2.dex */
    public interface HomePageOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class HomePage extends GeneratedMessageLite<HomePage, HomePage.Builder> implements HomePageOrBuilder {
        private static final HomePage DEFAULT_INSTANCE;
        private static volatile Parser<HomePage> PARSER;
        private int rendererCase_ = 0;
        private Object renderer_;

        private HomePage() {
        }

        /* loaded from: classes2.dex */
        public enum RendererCase {
            FULL_BLEED_MODULE_LIST(3),
            CE_DEVICE_MODULE_LIST(4),
            RENDERER_NOT_SET(0);
            
            private final int value;

            RendererCase(int value) {
                this.value = value;
            }

            public static RendererCase forNumber(int value) {
                if (value != 0) {
                    if (value != 3) {
                        if (value == 4) {
                            return CE_DEVICE_MODULE_LIST;
                        }
                        return null;
                    }
                    return FULL_BLEED_MODULE_LIST;
                }
                return RENDERER_NOT_SET;
            }
        }

        public RendererCase getRendererCase() {
            return RendererCase.forNumber(this.rendererCase_);
        }

        public FullBleedModuleV1Proto.FullBleedModuleList getFullBleedModuleList() {
            if (this.rendererCase_ == 3) {
                return (FullBleedModuleV1Proto.FullBleedModuleList) this.renderer_;
            }
            return FullBleedModuleV1Proto.FullBleedModuleList.getDefaultInstance();
        }

        public CeDeviceModuleV1Proto.CeDeviceModuleList getCeDeviceModuleList() {
            if (this.rendererCase_ == 4) {
                return (CeDeviceModuleV1Proto.CeDeviceModuleList) this.renderer_;
            }
            return CeDeviceModuleV1Proto.CeDeviceModuleList.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<HomePage, HomePage.Builder> implements HomePageOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(HomePage.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new HomePage();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0003\u0004\u0002\u0000\u0000\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"renderer_", "rendererCase_", FullBleedModuleV1Proto.FullBleedModuleList.class, CeDeviceModuleV1Proto.CeDeviceModuleList.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HomePage> parser = PARSER;
                    if (parser == null) {
                        synchronized (HomePage.class) {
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
            HomePage homePage = new HomePage();
            DEFAULT_INSTANCE = homePage;
            GeneratedMessageLite.registerDefaultInstance(HomePage.class, homePage);
        }

        public static HomePage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.HomePageV1Proto$1  reason: invalid class name */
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
