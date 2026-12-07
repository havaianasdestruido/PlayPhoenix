package com.google.internal.play.music.innerjam.v1.pages;

import com.google.internal.play.music.innerjam.v1.metadata.MetadataV1Proto;
import com.google.internal.play.music.innerjam.v1.pages.SectionedPageV1Proto;
import com.google.internal.play.music.innerjam.v1.pages.TabPageV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class PagesV1Proto {

    /* loaded from: classes2.dex */
    public interface PageOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class Page extends GeneratedMessageLite<Page, Page.Builder> implements PageOrBuilder {
        private static final Page DEFAULT_INSTANCE;
        private static volatile Parser<Page> PARSER;
        private int contentTypeCase_ = 0;
        private Object contentType_;
        private MetadataV1Proto.PageMetadata metadata_;

        private Page() {
        }

        /* loaded from: classes2.dex */
        public enum ContentTypeCase {
            TAB_PAGE(3),
            SECTIONED_PAGE(4),
            CONTENTTYPE_NOT_SET(0);
            
            private final int value;

            ContentTypeCase(int value) {
                this.value = value;
            }

            public static ContentTypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 3) {
                        if (value == 4) {
                            return SECTIONED_PAGE;
                        }
                        return null;
                    }
                    return TAB_PAGE;
                }
                return CONTENTTYPE_NOT_SET;
            }
        }

        public ContentTypeCase getContentTypeCase() {
            return ContentTypeCase.forNumber(this.contentTypeCase_);
        }

        public MetadataV1Proto.PageMetadata getMetadata() {
            MetadataV1Proto.PageMetadata pageMetadata = this.metadata_;
            return pageMetadata == null ? MetadataV1Proto.PageMetadata.getDefaultInstance() : pageMetadata;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMetadata(MetadataV1Proto.PageMetadata value) {
            value.getClass();
            this.metadata_ = value;
        }

        public SectionedPageV1Proto.SectionedPage getSectionedPage() {
            if (this.contentTypeCase_ == 4) {
                return (SectionedPageV1Proto.SectionedPage) this.contentType_;
            }
            return SectionedPageV1Proto.SectionedPage.getDefaultInstance();
        }

        public static Page parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return (Page) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Page, Page.Builder> implements PageOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Page.DEFAULT_INSTANCE);
            }

            public Builder setMetadata(MetadataV1Proto.PageMetadata.Builder builderForValue) {
                copyOnWrite();
                ((Page) this.instance).setMetadata(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Page();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0002\u0004\u0003\u0000\u0000\u0000\u0002\t\u0003<\u0000\u0004<\u0000", new Object[]{"contentType_", "contentTypeCase_", "metadata_", TabPageV1Proto.TabPage.class, SectionedPageV1Proto.SectionedPage.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Page> parser = PARSER;
                    if (parser == null) {
                        synchronized (Page.class) {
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
            Page page = new Page();
            DEFAULT_INSTANCE = page;
            GeneratedMessageLite.registerDefaultInstance(Page.class, page);
        }

        public static Page getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.pages.PagesV1Proto$1  reason: invalid class name */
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
