package com.google.wireless.android.finsky.dfe.modulo;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.dfe.billing.DialogIconTextCombinationComponent;
import com.google.wireless.android.finsky.dfe.billing.DialogViewProperties;

/* loaded from: classes2.dex */
public final class ModuloContentComponent extends GeneratedMessageLite<ModuloContentComponent, ModuloContentComponent.Builder> implements ModuloContentComponentOrBuilder {
    private static final ModuloContentComponent DEFAULT_INSTANCE;
    private static volatile Parser<ModuloContentComponent> PARSER;
    private int bitField0_;
    private int componentCase_;
    private int componentWidthPolicyCase_;
    private Object componentWidthPolicy_;
    private Object component_;
    private DialogViewProperties dialogViewProps_;
    private byte memoizedIsInitialized = 2;

    private ModuloContentComponent() {
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<ModuloContentComponent, ModuloContentComponent.Builder> implements ModuloContentComponentOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ModuloContentComponent.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.modulo.ModuloContentComponent$1  reason: invalid class name */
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

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new ModuloContentComponent();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0002\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001Љ\u0000\u0002м\u0001", new Object[]{"componentWidthPolicy_", "componentWidthPolicyCase_", "component_", "componentCase_", "bitField0_", "dialogViewProps_", DialogIconTextCombinationComponent.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ModuloContentComponent> parser = PARSER;
                if (parser == null) {
                    synchronized (ModuloContentComponent.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case 6:
                return Byte.valueOf(this.memoizedIsInitialized);
            case 7:
                this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        ModuloContentComponent moduloContentComponent = new ModuloContentComponent();
        DEFAULT_INSTANCE = moduloContentComponent;
        GeneratedMessageLite.registerDefaultInstance(ModuloContentComponent.class, moduloContentComponent);
    }
}
