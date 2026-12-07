package com.google.internal.play.music.innerjam.v1;

import com.google.internal.play.music.innerjam.v1.ExpirationPolicyV1Proto;
import com.google.internal.play.music.innerjam.v1.HomePageV1Proto;
import com.google.internal.play.music.innerjam.v1.ModulePageV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class ContentPageV1Proto {

    /* loaded from: classes2.dex */
    public interface ContentPageOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class ContentPage extends GeneratedMessageLite<ContentPage, ContentPage.Builder> implements ContentPageOrBuilder {
        private static final ContentPage DEFAULT_INSTANCE;
        private static volatile Parser<ContentPage> PARSER;
        private ExpirationPolicyV1Proto.ExpirationPolicy expirationPolicy_;
        private int pageTypeCase_ = 0;
        private Object pageType_;

        private ContentPage() {
        }

        /* loaded from: classes2.dex */
        public enum PageTypeCase {
            HOME_PAGE(2),
            MODULE_PAGE(3),
            PAGETYPE_NOT_SET(0);
            
            private final int value;

            PageTypeCase(int value) {
                this.value = value;
            }

            public static PageTypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 2) {
                        if (value == 3) {
                            return MODULE_PAGE;
                        }
                        return null;
                    }
                    return HOME_PAGE;
                }
                return PAGETYPE_NOT_SET;
            }
        }

        public PageTypeCase getPageTypeCase() {
            return PageTypeCase.forNumber(this.pageTypeCase_);
        }

        public ExpirationPolicyV1Proto.ExpirationPolicy getExpirationPolicy() {
            ExpirationPolicyV1Proto.ExpirationPolicy expirationPolicy = this.expirationPolicy_;
            return expirationPolicy == null ? ExpirationPolicyV1Proto.ExpirationPolicy.getDefaultInstance() : expirationPolicy;
        }

        public HomePageV1Proto.HomePage getHomePage() {
            if (this.pageTypeCase_ == 2) {
                return (HomePageV1Proto.HomePage) this.pageType_;
            }
            return HomePageV1Proto.HomePage.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ContentPage, ContentPage.Builder> implements ContentPageOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ContentPage.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ContentPage();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002<\u0000\u0003<\u0000", new Object[]{"pageType_", "pageTypeCase_", "expirationPolicy_", HomePageV1Proto.HomePage.class, ModulePageV1Proto.ModulePage.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ContentPage> parser = PARSER;
                    if (parser == null) {
                        synchronized (ContentPage.class) {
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
            ContentPage contentPage = new ContentPage();
            DEFAULT_INSTANCE = contentPage;
            GeneratedMessageLite.registerDefaultInstance(ContentPage.class, contentPage);
        }

        public static ContentPage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.ContentPageV1Proto$1  reason: invalid class name */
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
