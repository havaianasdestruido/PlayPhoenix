package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.innerjam.v1.renderers.IconTextButtonV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ActionableTextV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class ModalUserHeaderV1Proto {

    /* loaded from: classes2.dex */
    public interface ModalUserHeaderDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class ModalUserHeaderDescriptor extends GeneratedMessageLite<ModalUserHeaderDescriptor, ModalUserHeaderDescriptor.Builder> implements ModalUserHeaderDescriptorOrBuilder {
        private static final ModalUserHeaderDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<ModalUserHeaderDescriptor> PARSER;
        private int accountSwitcher_;
        private IconTextButtonV1Proto.IconTextButtonDescriptor closeButtonDescriptor_;
        private ActionableTextV1Proto.ActionableText subtitle_;
        private ActionableTextV1Proto.ActionableText title_;

        private ModalUserHeaderDescriptor() {
        }

        /* loaded from: classes2.dex */
        public enum AccountSwitcherDescriptor implements Internal.EnumLite {
            ACCOUNT_SWITCHER_DESCRIPTOR_UNSPECIFIED(0),
            HIDDEN(1),
            VISIBLE(2),
            UNRECOGNIZED(-1);
            
            private static final Internal.EnumLiteMap<AccountSwitcherDescriptor> internalValueMap = new Internal.EnumLiteMap<AccountSwitcherDescriptor>() { // from class: com.google.internal.play.music.innerjam.v1.renderers.ModalUserHeaderV1Proto.ModalUserHeaderDescriptor.AccountSwitcherDescriptor.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public AccountSwitcherDescriptor findValueByNumber(int number) {
                    return AccountSwitcherDescriptor.forNumber(number);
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

            public static AccountSwitcherDescriptor forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value == 2) {
                            return VISIBLE;
                        }
                        return null;
                    }
                    return HIDDEN;
                }
                return ACCOUNT_SWITCHER_DESCRIPTOR_UNSPECIFIED;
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

            AccountSwitcherDescriptor(int value) {
                this.value = value;
            }
        }

        public boolean hasCloseButtonDescriptor() {
            return this.closeButtonDescriptor_ != null;
        }

        public IconTextButtonV1Proto.IconTextButtonDescriptor getCloseButtonDescriptor() {
            IconTextButtonV1Proto.IconTextButtonDescriptor iconTextButtonDescriptor = this.closeButtonDescriptor_;
            return iconTextButtonDescriptor == null ? IconTextButtonV1Proto.IconTextButtonDescriptor.getDefaultInstance() : iconTextButtonDescriptor;
        }

        public AccountSwitcherDescriptor getAccountSwitcher() {
            AccountSwitcherDescriptor forNumber = AccountSwitcherDescriptor.forNumber(this.accountSwitcher_);
            return forNumber == null ? AccountSwitcherDescriptor.UNRECOGNIZED : forNumber;
        }

        public ActionableTextV1Proto.ActionableText getTitle() {
            ActionableTextV1Proto.ActionableText actionableText = this.title_;
            return actionableText == null ? ActionableTextV1Proto.ActionableText.getDefaultInstance() : actionableText;
        }

        public boolean hasSubtitle() {
            return this.subtitle_ != null;
        }

        public ActionableTextV1Proto.ActionableText getSubtitle() {
            ActionableTextV1Proto.ActionableText actionableText = this.subtitle_;
            return actionableText == null ? ActionableTextV1Proto.ActionableText.getDefaultInstance() : actionableText;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ModalUserHeaderDescriptor, ModalUserHeaderDescriptor.Builder> implements ModalUserHeaderDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ModalUserHeaderDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ModalUserHeaderDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\t\u0004\t", new Object[]{"closeButtonDescriptor_", "accountSwitcher_", "title_", "subtitle_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ModalUserHeaderDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (ModalUserHeaderDescriptor.class) {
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
            ModalUserHeaderDescriptor modalUserHeaderDescriptor = new ModalUserHeaderDescriptor();
            DEFAULT_INSTANCE = modalUserHeaderDescriptor;
            GeneratedMessageLite.registerDefaultInstance(ModalUserHeaderDescriptor.class, modalUserHeaderDescriptor);
        }

        public static ModalUserHeaderDescriptor getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.ModalUserHeaderV1Proto$1  reason: invalid class name */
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
