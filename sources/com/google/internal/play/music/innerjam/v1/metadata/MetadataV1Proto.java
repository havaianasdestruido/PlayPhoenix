package com.google.internal.play.music.innerjam.v1.metadata;

import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.innerjam.v1.ExpirationPolicyV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class MetadataV1Proto {

    /* loaded from: classes2.dex */
    public interface PageMetadataOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PageRequestMetadataOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public enum ContentState implements Internal.EnumLite {
        CONTENT_STATE_UNSPECIFIED(0),
        CONTENT_MODIFIED(1),
        CONTENT_NOT_MODIFIED(2),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<ContentState> internalValueMap = new Internal.EnumLiteMap<ContentState>() { // from class: com.google.internal.play.music.innerjam.v1.metadata.MetadataV1Proto.ContentState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ContentState findValueByNumber(int number) {
                return ContentState.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        public static ContentState forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value == 2) {
                        return CONTENT_NOT_MODIFIED;
                    }
                    return null;
                }
                return CONTENT_MODIFIED;
            }
            return CONTENT_STATE_UNSPECIFIED;
        }

        @Override // java.lang.Enum
        public String toString() {
            StringBuilder sb = new StringBuilder("<");
            sb.append(getClass().getName());
            sb.append('@');
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            if (this != UNRECOGNIZED) {
                sb.append(" number=");
                sb.append(getNumber());
            }
            sb.append(" name=");
            sb.append(name());
            sb.append('>');
            return sb.toString();
        }

        ContentState(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class PageRequestMetadata extends GeneratedMessageLite<PageRequestMetadata, PageRequestMetadata.Builder> implements PageRequestMetadataOrBuilder {
        private static final PageRequestMetadata DEFAULT_INSTANCE;
        private static volatile Parser<PageRequestMetadata> PARSER;
        private ClientContextV1Proto.ClientContext clientContext_;
        private String etag_ = "";

        private PageRequestMetadata() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientContext(ClientContextV1Proto.ClientContext value) {
            value.getClass();
            this.clientContext_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEtag(String value) {
            value.getClass();
            this.etag_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PageRequestMetadata, PageRequestMetadata.Builder> implements PageRequestMetadataOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PageRequestMetadata.DEFAULT_INSTANCE);
            }

            public Builder setClientContext(ClientContextV1Proto.ClientContext value) {
                copyOnWrite();
                ((PageRequestMetadata) this.instance).setClientContext(value);
                return this;
            }

            public Builder setEtag(String value) {
                copyOnWrite();
                ((PageRequestMetadata) this.instance).setEtag(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PageRequestMetadata();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002Ȉ", new Object[]{"clientContext_", "etag_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PageRequestMetadata> parser = PARSER;
                    if (parser == null) {
                        synchronized (PageRequestMetadata.class) {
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
            PageRequestMetadata pageRequestMetadata = new PageRequestMetadata();
            DEFAULT_INSTANCE = pageRequestMetadata;
            GeneratedMessageLite.registerDefaultInstance(PageRequestMetadata.class, pageRequestMetadata);
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.metadata.MetadataV1Proto$1  reason: invalid class name */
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
    public static final class PageMetadata extends GeneratedMessageLite<PageMetadata, PageMetadata.Builder> implements PageMetadataOrBuilder {
        private static final PageMetadata DEFAULT_INSTANCE;
        private static volatile Parser<PageMetadata> PARSER;
        private int contentState_;
        private String distilledContextToken_ = "";
        private String etag_ = "";
        private ExpirationPolicyV1Proto.ExpirationPolicy expirationPolicy_;

        private PageMetadata() {
        }

        public String getDistilledContextToken() {
            return this.distilledContextToken_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDistilledContextToken(String value) {
            value.getClass();
            this.distilledContextToken_ = value;
        }

        public String getEtag() {
            return this.etag_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEtag(String value) {
            value.getClass();
            this.etag_ = value;
        }

        public ContentState getContentState() {
            ContentState forNumber = ContentState.forNumber(this.contentState_);
            return forNumber == null ? ContentState.UNRECOGNIZED : forNumber;
        }

        public boolean hasExpirationPolicy() {
            return this.expirationPolicy_ != null;
        }

        public ExpirationPolicyV1Proto.ExpirationPolicy getExpirationPolicy() {
            ExpirationPolicyV1Proto.ExpirationPolicy expirationPolicy = this.expirationPolicy_;
            return expirationPolicy == null ? ExpirationPolicyV1Proto.ExpirationPolicy.getDefaultInstance() : expirationPolicy;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExpirationPolicy(ExpirationPolicyV1Proto.ExpirationPolicy value) {
            value.getClass();
            this.expirationPolicy_ = value;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PageMetadata, PageMetadata.Builder> implements PageMetadataOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PageMetadata.DEFAULT_INSTANCE);
            }

            public Builder setDistilledContextToken(String value) {
                copyOnWrite();
                ((PageMetadata) this.instance).setDistilledContextToken(value);
                return this;
            }

            public Builder setEtag(String value) {
                copyOnWrite();
                ((PageMetadata) this.instance).setEtag(value);
                return this;
            }

            public Builder setExpirationPolicy(ExpirationPolicyV1Proto.ExpirationPolicy value) {
                copyOnWrite();
                ((PageMetadata) this.instance).setExpirationPolicy(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PageMetadata();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004\t", new Object[]{"distilledContextToken_", "etag_", "contentState_", "expirationPolicy_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PageMetadata> parser = PARSER;
                    if (parser == null) {
                        synchronized (PageMetadata.class) {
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
            PageMetadata pageMetadata = new PageMetadata();
            DEFAULT_INSTANCE = pageMetadata;
            GeneratedMessageLite.registerDefaultInstance(PageMetadata.class, pageMetadata);
        }

        public static PageMetadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
