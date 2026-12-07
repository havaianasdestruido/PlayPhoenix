package com.google.internal.play.music.dismissal.v1;

import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.dismissal.v1.DismissalV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class DismissalApiV1Proto {

    /* loaded from: classes2.dex */
    public interface SubmitDismissalRequestOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class SubmitDismissalRequest extends GeneratedMessageLite<SubmitDismissalRequest, SubmitDismissalRequest.Builder> implements SubmitDismissalRequestOrBuilder {
        private static final SubmitDismissalRequest DEFAULT_INSTANCE;
        private static volatile Parser<SubmitDismissalRequest> PARSER;
        private ClientContextV1Proto.ClientContext clientContext_;
        private DismissalV1Proto.Dismissal dismissalSubmissionParams_;

        private SubmitDismissalRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientContext(ClientContextV1Proto.ClientContext value) {
            value.getClass();
            this.clientContext_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDismissalSubmissionParams(DismissalV1Proto.Dismissal value) {
            value.getClass();
            this.dismissalSubmissionParams_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SubmitDismissalRequest, SubmitDismissalRequest.Builder> implements SubmitDismissalRequestOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SubmitDismissalRequest.DEFAULT_INSTANCE);
            }

            public Builder setClientContext(ClientContextV1Proto.ClientContext value) {
                copyOnWrite();
                ((SubmitDismissalRequest) this.instance).setClientContext(value);
                return this;
            }

            public Builder setDismissalSubmissionParams(DismissalV1Proto.Dismissal value) {
                copyOnWrite();
                ((SubmitDismissalRequest) this.instance).setDismissalSubmissionParams(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SubmitDismissalRequest();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"clientContext_", "dismissalSubmissionParams_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SubmitDismissalRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (SubmitDismissalRequest.class) {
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
            SubmitDismissalRequest submitDismissalRequest = new SubmitDismissalRequest();
            DEFAULT_INSTANCE = submitDismissalRequest;
            GeneratedMessageLite.registerDefaultInstance(SubmitDismissalRequest.class, submitDismissalRequest);
        }
    }

    /* renamed from: com.google.internal.play.music.dismissal.v1.DismissalApiV1Proto$1  reason: invalid class name */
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
