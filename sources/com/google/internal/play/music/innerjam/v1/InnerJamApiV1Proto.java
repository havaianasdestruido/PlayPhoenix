package com.google.internal.play.music.innerjam.v1;

import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.innerjam.v1.ContentPageV1Proto;
import com.google.internal.play.music.innerjam.v1.ExpirationPolicyV1Proto;
import com.google.internal.play.music.innerjam.v1.MessageV1Proto;
import com.google.internal.play.music.innerjam.v1.metadata.MetadataV1Proto;
import com.google.internal.play.music.innerjam.v1.resources.ResourceIdV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class InnerJamApiV1Proto {

    /* loaded from: classes2.dex */
    public interface GetHomeRequestOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface GetHomeResponseOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface GetMessagesRequestOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface GetMessagesResponseOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface GetPageRequestOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface MessageSlotRequestOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface MessageSlotResponseOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class GetHomeRequest extends GeneratedMessageLite<GetHomeRequest, GetHomeRequest.Builder> implements GetHomeRequestOrBuilder {
        private static final GetHomeRequest DEFAULT_INSTANCE;
        private static volatile Parser<GetHomeRequest> PARSER;
        private ClientContextV1Proto.ClientContext clientContext_;
        private String previousDistilledContextToken_ = "";

        private GetHomeRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientContext(ClientContextV1Proto.ClientContext value) {
            value.getClass();
            this.clientContext_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPreviousDistilledContextToken(String value) {
            value.getClass();
            this.previousDistilledContextToken_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<GetHomeRequest, GetHomeRequest.Builder> implements GetHomeRequestOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(GetHomeRequest.DEFAULT_INSTANCE);
            }

            public Builder setClientContext(ClientContextV1Proto.ClientContext value) {
                copyOnWrite();
                ((GetHomeRequest) this.instance).setClientContext(value);
                return this;
            }

            public Builder setPreviousDistilledContextToken(String value) {
                copyOnWrite();
                ((GetHomeRequest) this.instance).setPreviousDistilledContextToken(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new GetHomeRequest();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\t\u0003Ȉ", new Object[]{"clientContext_", "previousDistilledContextToken_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GetHomeRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (GetHomeRequest.class) {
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
            GetHomeRequest getHomeRequest = new GetHomeRequest();
            DEFAULT_INSTANCE = getHomeRequest;
            GeneratedMessageLite.registerDefaultInstance(GetHomeRequest.class, getHomeRequest);
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto$1  reason: invalid class name */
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
    public static final class GetHomeResponse extends GeneratedMessageLite<GetHomeResponse, GetHomeResponse.Builder> implements GetHomeResponseOrBuilder {
        private static final GetHomeResponse DEFAULT_INSTANCE;
        private static volatile Parser<GetHomeResponse> PARSER;
        private Internal.ProtobufList<ContentPageV1Proto.ContentPage> additionalContentPages_ = emptyProtobufList();
        private String distilledContextToken_ = "";
        private ContentPageV1Proto.ContentPage homeContentPage_;
        private int previousContentState_;

        private GetHomeResponse() {
        }

        /* loaded from: classes2.dex */
        public enum PreviousContentState implements Internal.EnumLite {
            ALL_CONTENT_NEEDS_TO_BE_UPDATED(0),
            ALL_CONTENT_UP_TO_DATE(1),
            UNRECOGNIZED(-1);
            
            private static final Internal.EnumLiteMap<PreviousContentState> internalValueMap = new Internal.EnumLiteMap<PreviousContentState>() { // from class: com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto.GetHomeResponse.PreviousContentState.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public PreviousContentState findValueByNumber(int number) {
                    return PreviousContentState.forNumber(number);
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

            public static PreviousContentState forNumber(int value) {
                if (value != 0) {
                    if (value == 1) {
                        return ALL_CONTENT_UP_TO_DATE;
                    }
                    return null;
                }
                return ALL_CONTENT_NEEDS_TO_BE_UPDATED;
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

            PreviousContentState(int value) {
                this.value = value;
            }
        }

        public boolean hasHomeContentPage() {
            return this.homeContentPage_ != null;
        }

        public ContentPageV1Proto.ContentPage getHomeContentPage() {
            ContentPageV1Proto.ContentPage contentPage = this.homeContentPage_;
            return contentPage == null ? ContentPageV1Proto.ContentPage.getDefaultInstance() : contentPage;
        }

        public String getDistilledContextToken() {
            return this.distilledContextToken_;
        }

        public PreviousContentState getPreviousContentState() {
            PreviousContentState forNumber = PreviousContentState.forNumber(this.previousContentState_);
            return forNumber == null ? PreviousContentState.UNRECOGNIZED : forNumber;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<GetHomeResponse, GetHomeResponse.Builder> implements GetHomeResponseOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(GetHomeResponse.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new GetHomeResponse();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\t\u0002\u001b\u0003Ȉ\u0004\f", new Object[]{"homeContentPage_", "additionalContentPages_", ContentPageV1Proto.ContentPage.class, "distilledContextToken_", "previousContentState_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GetHomeResponse> parser = PARSER;
                    if (parser == null) {
                        synchronized (GetHomeResponse.class) {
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
            GetHomeResponse getHomeResponse = new GetHomeResponse();
            DEFAULT_INSTANCE = getHomeResponse;
            GeneratedMessageLite.registerDefaultInstance(GetHomeResponse.class, getHomeResponse);
        }

        public static GetHomeResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class MessageSlotRequest extends GeneratedMessageLite<MessageSlotRequest, MessageSlotRequest.Builder> implements MessageSlotRequestOrBuilder {
        private static final MessageSlotRequest DEFAULT_INSTANCE;
        private static volatile Parser<MessageSlotRequest> PARSER;
        private static final Internal.ListAdapter.Converter<Integer, MessageV1Proto.MessageType> supportedMessageTypes_converter_ = new Internal.ListAdapter.Converter<Integer, MessageV1Proto.MessageType>() { // from class: com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto.MessageSlotRequest.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public MessageV1Proto.MessageType convert(Integer from) {
                MessageV1Proto.MessageType forNumber = MessageV1Proto.MessageType.forNumber(from.intValue());
                return forNumber == null ? MessageV1Proto.MessageType.UNRECOGNIZED : forNumber;
            }
        };
        private int limit_;
        private int slot_;
        private Internal.IntList supportedMessageTypes_ = emptyIntList();
        private Internal.ProtobufList<String> messageIds_ = GeneratedMessageLite.emptyProtobufList();

        private MessageSlotRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSlot(MessageV1Proto.MessageSlot value) {
            this.slot_ = value.getNumber();
        }

        static {
            MessageSlotRequest messageSlotRequest = new MessageSlotRequest();
            DEFAULT_INSTANCE = messageSlotRequest;
            GeneratedMessageLite.registerDefaultInstance(MessageSlotRequest.class, messageSlotRequest);
        }

        private void ensureSupportedMessageTypesIsMutable() {
            if (!this.supportedMessageTypes_.isModifiable()) {
                this.supportedMessageTypes_ = GeneratedMessageLite.mutableCopy(this.supportedMessageTypes_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllSupportedMessageTypes(Iterable<? extends MessageV1Proto.MessageType> values) {
            ensureSupportedMessageTypesIsMutable();
            for (MessageV1Proto.MessageType messageType : values) {
                this.supportedMessageTypes_.addInt(messageType.getNumber());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLimit(int value) {
            this.limit_ = value;
        }

        private void ensureMessageIdsIsMutable() {
            if (!this.messageIds_.isModifiable()) {
                this.messageIds_ = GeneratedMessageLite.mutableCopy(this.messageIds_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMessageIds(String value) {
            value.getClass();
            ensureMessageIdsIsMutable();
            this.messageIds_.add(value);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<MessageSlotRequest, MessageSlotRequest.Builder> implements MessageSlotRequestOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(MessageSlotRequest.DEFAULT_INSTANCE);
            }

            public Builder setSlot(MessageV1Proto.MessageSlot value) {
                copyOnWrite();
                ((MessageSlotRequest) this.instance).setSlot(value);
                return this;
            }

            public Builder addAllSupportedMessageTypes(Iterable<? extends MessageV1Proto.MessageType> values) {
                copyOnWrite();
                ((MessageSlotRequest) this.instance).addAllSupportedMessageTypes(values);
                return this;
            }

            public Builder setLimit(int value) {
                copyOnWrite();
                ((MessageSlotRequest) this.instance).setLimit(value);
                return this;
            }

            public Builder addMessageIds(String value) {
                copyOnWrite();
                ((MessageSlotRequest) this.instance).addMessageIds(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new MessageSlotRequest();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0002\u0000\u0001\f\u0002,\u0003\u0004\u0004Ț", new Object[]{"slot_", "supportedMessageTypes_", "limit_", "messageIds_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MessageSlotRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (MessageSlotRequest.class) {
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
    }

    /* loaded from: classes2.dex */
    public static final class GetMessagesRequest extends GeneratedMessageLite<GetMessagesRequest, GetMessagesRequest.Builder> implements GetMessagesRequestOrBuilder {
        private static final GetMessagesRequest DEFAULT_INSTANCE;
        private static volatile Parser<GetMessagesRequest> PARSER;
        private ClientContextV1Proto.ClientContext clientContext_;
        private Internal.ProtobufList<MessageSlotRequest> slotRequests_ = emptyProtobufList();

        private GetMessagesRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientContext(ClientContextV1Proto.ClientContext value) {
            value.getClass();
            this.clientContext_ = value;
        }

        private void ensureSlotRequestsIsMutable() {
            if (!this.slotRequests_.isModifiable()) {
                this.slotRequests_ = GeneratedMessageLite.mutableCopy(this.slotRequests_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addSlotRequests(MessageSlotRequest value) {
            value.getClass();
            ensureSlotRequestsIsMutable();
            this.slotRequests_.add(value);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<GetMessagesRequest, GetMessagesRequest.Builder> implements GetMessagesRequestOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(GetMessagesRequest.DEFAULT_INSTANCE);
            }

            public Builder setClientContext(ClientContextV1Proto.ClientContext value) {
                copyOnWrite();
                ((GetMessagesRequest) this.instance).setClientContext(value);
                return this;
            }

            public Builder addSlotRequests(MessageSlotRequest value) {
                copyOnWrite();
                ((GetMessagesRequest) this.instance).addSlotRequests(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new GetMessagesRequest();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\t\u0002\u001b", new Object[]{"clientContext_", "slotRequests_", MessageSlotRequest.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GetMessagesRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (GetMessagesRequest.class) {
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
            GetMessagesRequest getMessagesRequest = new GetMessagesRequest();
            DEFAULT_INSTANCE = getMessagesRequest;
            GeneratedMessageLite.registerDefaultInstance(GetMessagesRequest.class, getMessagesRequest);
        }
    }

    /* loaded from: classes2.dex */
    public static final class MessageSlotResponse extends GeneratedMessageLite<MessageSlotResponse, MessageSlotResponse.Builder> implements MessageSlotResponseOrBuilder {
        private static final MessageSlotResponse DEFAULT_INSTANCE;
        private static volatile Parser<MessageSlotResponse> PARSER;
        private ExpirationPolicyV1Proto.ExpirationPolicy expirationPolicy_;
        private Internal.ProtobufList<MessageV1Proto.Message> messages_ = emptyProtobufList();

        private MessageSlotResponse() {
        }

        public List<MessageV1Proto.Message> getMessagesList() {
            return this.messages_;
        }

        public MessageV1Proto.Message getMessages(int index) {
            return this.messages_.get(index);
        }

        public ExpirationPolicyV1Proto.ExpirationPolicy getExpirationPolicy() {
            ExpirationPolicyV1Proto.ExpirationPolicy expirationPolicy = this.expirationPolicy_;
            return expirationPolicy == null ? ExpirationPolicyV1Proto.ExpirationPolicy.getDefaultInstance() : expirationPolicy;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<MessageSlotResponse, MessageSlotResponse.Builder> implements MessageSlotResponseOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(MessageSlotResponse.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new MessageSlotResponse();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0001\u0000\u0002\u001b\u0003\t", new Object[]{"messages_", MessageV1Proto.Message.class, "expirationPolicy_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MessageSlotResponse> parser = PARSER;
                    if (parser == null) {
                        synchronized (MessageSlotResponse.class) {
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
            MessageSlotResponse messageSlotResponse = new MessageSlotResponse();
            DEFAULT_INSTANCE = messageSlotResponse;
            GeneratedMessageLite.registerDefaultInstance(MessageSlotResponse.class, messageSlotResponse);
        }

        public static MessageSlotResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class GetMessagesResponse extends GeneratedMessageLite<GetMessagesResponse, GetMessagesResponse.Builder> implements GetMessagesResponseOrBuilder {
        private static final GetMessagesResponse DEFAULT_INSTANCE;
        private static volatile Parser<GetMessagesResponse> PARSER;
        private Internal.ProtobufList<MessageSlotResponse> slotResponses_ = emptyProtobufList();

        private GetMessagesResponse() {
        }

        public MessageSlotResponse getSlotResponses(int index) {
            return this.slotResponses_.get(index);
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<GetMessagesResponse, GetMessagesResponse.Builder> implements GetMessagesResponseOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(GetMessagesResponse.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new GetMessagesResponse();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"slotResponses_", MessageSlotResponse.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GetMessagesResponse> parser = PARSER;
                    if (parser == null) {
                        synchronized (GetMessagesResponse.class) {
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
            GetMessagesResponse getMessagesResponse = new GetMessagesResponse();
            DEFAULT_INSTANCE = getMessagesResponse;
            GeneratedMessageLite.registerDefaultInstance(GetMessagesResponse.class, getMessagesResponse);
        }

        public static GetMessagesResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class GetPageRequest extends GeneratedMessageLite<GetPageRequest, GetPageRequest.Builder> implements GetPageRequestOrBuilder {
        private static final GetPageRequest DEFAULT_INSTANCE;
        private static volatile Parser<GetPageRequest> PARSER;
        private MetadataV1Proto.PageRequestMetadata pageRequestMetadata_;
        private ResourceIdV1Proto.ResourceId resourceId_;

        private GetPageRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResourceId(ResourceIdV1Proto.ResourceId value) {
            value.getClass();
            this.resourceId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPageRequestMetadata(MetadataV1Proto.PageRequestMetadata value) {
            value.getClass();
            this.pageRequestMetadata_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<GetPageRequest, GetPageRequest.Builder> implements GetPageRequestOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(GetPageRequest.DEFAULT_INSTANCE);
            }

            public Builder setResourceId(ResourceIdV1Proto.ResourceId value) {
                copyOnWrite();
                ((GetPageRequest) this.instance).setResourceId(value);
                return this;
            }

            public Builder setPageRequestMetadata(MetadataV1Proto.PageRequestMetadata.Builder builderForValue) {
                copyOnWrite();
                ((GetPageRequest) this.instance).setPageRequestMetadata(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new GetPageRequest();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"resourceId_", "pageRequestMetadata_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GetPageRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (GetPageRequest.class) {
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
            GetPageRequest getPageRequest = new GetPageRequest();
            DEFAULT_INSTANCE = getPageRequest;
            GeneratedMessageLite.registerDefaultInstance(GetPageRequest.class, getPageRequest);
        }
    }
}
