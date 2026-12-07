package com.google.internal.play.music.innerjam.v1;

import com.google.internal.play.music.innerjam.v1.elements.ActionListV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.BottomSheetMessageV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.RenderContextV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.SystemNotificationMessageV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class MessageV1Proto {

    /* loaded from: classes2.dex */
    public interface CompatibilityLoggingTokensOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface MessageOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public enum MessageSlot implements Internal.EnumLite {
        MESSAGE_SLOT_UNSPECIFIED(0),
        LISTEN_NOW(1),
        QUICK_PLAY(2),
        SYSTEM_NOTIFICATION_AREA_BEST_GUESS(3),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<MessageSlot> internalValueMap = new Internal.EnumLiteMap<MessageSlot>() { // from class: com.google.internal.play.music.innerjam.v1.MessageV1Proto.MessageSlot.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MessageSlot findValueByNumber(int number) {
                return MessageSlot.forNumber(number);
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

        public static MessageSlot forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return SYSTEM_NOTIFICATION_AREA_BEST_GUESS;
                        }
                        return null;
                    }
                    return QUICK_PLAY;
                }
                return LISTEN_NOW;
            }
            return MESSAGE_SLOT_UNSPECIFIED;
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

        MessageSlot(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public enum MessageType implements Internal.EnumLite {
        MESSAGE_TYPE_UNSPECIFIED(0),
        BOTTOM_SHEET(1),
        SYSTEM_NOTIFICATION(2),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<MessageType> internalValueMap = new Internal.EnumLiteMap<MessageType>() { // from class: com.google.internal.play.music.innerjam.v1.MessageV1Proto.MessageType.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MessageType findValueByNumber(int number) {
                return MessageType.forNumber(number);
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

        public static MessageType forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value == 2) {
                        return SYSTEM_NOTIFICATION;
                    }
                    return null;
                }
                return BOTTOM_SHEET;
            }
            return MESSAGE_TYPE_UNSPECIFIED;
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

        MessageType(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class CompatibilityLoggingTokens extends GeneratedMessageLite<CompatibilityLoggingTokens, CompatibilityLoggingTokens.Builder> implements CompatibilityLoggingTokensOrBuilder {
        private static final CompatibilityLoggingTokens DEFAULT_INSTANCE;
        private static volatile Parser<CompatibilityLoggingTokens> PARSER;
        private String infoCardCollectionType_ = "";
        private String notificationPcampaignId_ = "";

        private CompatibilityLoggingTokens() {
        }

        public String getInfoCardCollectionType() {
            return this.infoCardCollectionType_;
        }

        public String getNotificationPcampaignId() {
            return this.notificationPcampaignId_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CompatibilityLoggingTokens, CompatibilityLoggingTokens.Builder> implements CompatibilityLoggingTokensOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CompatibilityLoggingTokens.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CompatibilityLoggingTokens();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"infoCardCollectionType_", "notificationPcampaignId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CompatibilityLoggingTokens> parser = PARSER;
                    if (parser == null) {
                        synchronized (CompatibilityLoggingTokens.class) {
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
            CompatibilityLoggingTokens compatibilityLoggingTokens = new CompatibilityLoggingTokens();
            DEFAULT_INSTANCE = compatibilityLoggingTokens;
            GeneratedMessageLite.registerDefaultInstance(CompatibilityLoggingTokens.class, compatibilityLoggingTokens);
        }

        public static CompatibilityLoggingTokens getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.MessageV1Proto$1  reason: invalid class name */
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
    public static final class Message extends GeneratedMessageLite<Message, Message.Builder> implements MessageOrBuilder {
        private static final Message DEFAULT_INSTANCE;
        private static volatile Parser<Message> PARSER;
        private CompatibilityLoggingTokens compatibilityLoggingTokens_;
        private ActionListV1Proto.DismissalOption dismissalOption_;
        private RenderContextV1Proto.RenderContext renderContext_;
        private Object renderer_;
        private int rendererCase_ = 0;
        private String dismissalKey_ = "";

        private Message() {
        }

        /* loaded from: classes2.dex */
        public enum RendererCase {
            BOTTOM_SHEET_MESSAGE(1),
            SYSTEM_NOTIFICATION_MESSAGE(3),
            RENDERER_NOT_SET(0);
            
            private final int value;

            RendererCase(int value) {
                this.value = value;
            }

            public static RendererCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value == 3) {
                            return SYSTEM_NOTIFICATION_MESSAGE;
                        }
                        return null;
                    }
                    return BOTTOM_SHEET_MESSAGE;
                }
                return RENDERER_NOT_SET;
            }
        }

        public RendererCase getRendererCase() {
            return RendererCase.forNumber(this.rendererCase_);
        }

        public BottomSheetMessageV1Proto.BottomSheetMessage getBottomSheetMessage() {
            if (this.rendererCase_ == 1) {
                return (BottomSheetMessageV1Proto.BottomSheetMessage) this.renderer_;
            }
            return BottomSheetMessageV1Proto.BottomSheetMessage.getDefaultInstance();
        }

        public SystemNotificationMessageV1Proto.SystemNotificationMessage getSystemNotificationMessage() {
            if (this.rendererCase_ == 3) {
                return (SystemNotificationMessageV1Proto.SystemNotificationMessage) this.renderer_;
            }
            return SystemNotificationMessageV1Proto.SystemNotificationMessage.getDefaultInstance();
        }

        public boolean hasCompatibilityLoggingTokens() {
            return this.compatibilityLoggingTokens_ != null;
        }

        public CompatibilityLoggingTokens getCompatibilityLoggingTokens() {
            CompatibilityLoggingTokens compatibilityLoggingTokens = this.compatibilityLoggingTokens_;
            return compatibilityLoggingTokens == null ? CompatibilityLoggingTokens.getDefaultInstance() : compatibilityLoggingTokens;
        }

        public RenderContextV1Proto.RenderContext getRenderContext() {
            RenderContextV1Proto.RenderContext renderContext = this.renderContext_;
            return renderContext == null ? RenderContextV1Proto.RenderContext.getDefaultInstance() : renderContext;
        }

        public String getDismissalKey() {
            return this.dismissalKey_;
        }

        public ActionListV1Proto.DismissalOption getDismissalOption() {
            ActionListV1Proto.DismissalOption dismissalOption = this.dismissalOption_;
            return dismissalOption == null ? ActionListV1Proto.DismissalOption.getDefaultInstance() : dismissalOption;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Message, Message.Builder> implements MessageOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Message.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Message();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001<\u0000\u0002\t\u0003<\u0000\u0004\t\u0005Ȉ\u0006\t", new Object[]{"renderer_", "rendererCase_", BottomSheetMessageV1Proto.BottomSheetMessage.class, "compatibilityLoggingTokens_", SystemNotificationMessageV1Proto.SystemNotificationMessage.class, "renderContext_", "dismissalKey_", "dismissalOption_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Message> parser = PARSER;
                    if (parser == null) {
                        synchronized (Message.class) {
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
            Message message = new Message();
            DEFAULT_INSTANCE = message;
            GeneratedMessageLite.registerDefaultInstance(Message.class, message);
        }
    }
}
