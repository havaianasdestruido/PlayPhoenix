package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.innerjam.v1.elements.ActionListV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.IconTextButtonV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class SystemNotificationMessageV1Proto {

    /* loaded from: classes2.dex */
    public interface SystemNotificationMessageOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class SystemNotificationMessage extends GeneratedMessageLite<SystemNotificationMessage, SystemNotificationMessage.Builder> implements SystemNotificationMessageOrBuilder {
        private static final SystemNotificationMessage DEFAULT_INSTANCE;
        private static volatile Parser<SystemNotificationMessage> PARSER;
        private AttributedTextV1Proto.AttributedText body_;
        private ImageReferenceV1Proto.ImageReference thumbnailImageReference_;
        private AttributedTextV1Proto.AttributedText title_;
        private Internal.ProtobufList<IconTextButtonV1Proto.IconTextButtonDescriptor> buttons_ = emptyProtobufList();
        private Internal.ProtobufList<ActionListV1Proto.Action> bodyClickActions_ = emptyProtobufList();

        private SystemNotificationMessage() {
        }

        public AttributedTextV1Proto.AttributedText getTitle() {
            AttributedTextV1Proto.AttributedText attributedText = this.title_;
            return attributedText == null ? AttributedTextV1Proto.AttributedText.getDefaultInstance() : attributedText;
        }

        public AttributedTextV1Proto.AttributedText getBody() {
            AttributedTextV1Proto.AttributedText attributedText = this.body_;
            return attributedText == null ? AttributedTextV1Proto.AttributedText.getDefaultInstance() : attributedText;
        }

        public boolean hasThumbnailImageReference() {
            return this.thumbnailImageReference_ != null;
        }

        public ImageReferenceV1Proto.ImageReference getThumbnailImageReference() {
            ImageReferenceV1Proto.ImageReference imageReference = this.thumbnailImageReference_;
            return imageReference == null ? ImageReferenceV1Proto.ImageReference.getDefaultInstance() : imageReference;
        }

        public List<IconTextButtonV1Proto.IconTextButtonDescriptor> getButtonsList() {
            return this.buttons_;
        }

        public List<ActionListV1Proto.Action> getBodyClickActionsList() {
            return this.bodyClickActions_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SystemNotificationMessage, SystemNotificationMessage.Builder> implements SystemNotificationMessageOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SystemNotificationMessage.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SystemNotificationMessage();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0002\b\u0005\u0000\u0002\u0000\u0002\t\u0003\t\u0004\t\u0005\u001b\b\u001b", new Object[]{"title_", "body_", "thumbnailImageReference_", "buttons_", IconTextButtonV1Proto.IconTextButtonDescriptor.class, "bodyClickActions_", ActionListV1Proto.Action.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SystemNotificationMessage> parser = PARSER;
                    if (parser == null) {
                        synchronized (SystemNotificationMessage.class) {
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
            SystemNotificationMessage systemNotificationMessage = new SystemNotificationMessage();
            DEFAULT_INSTANCE = systemNotificationMessage;
            GeneratedMessageLite.registerDefaultInstance(SystemNotificationMessage.class, systemNotificationMessage);
        }

        public static SystemNotificationMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.SystemNotificationMessageV1Proto$1  reason: invalid class name */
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
