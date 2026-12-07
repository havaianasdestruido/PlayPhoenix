package com.google.wireless.android.finsky.dfe.billing;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import com.google.wireless.android.finsky.dfe.billing.DialogViewGravity;

/* loaded from: classes2.dex */
public final class DialogViewProperties extends GeneratedMessageLite<DialogViewProperties, DialogViewProperties.Builder> implements DialogViewPropertiesOrBuilder {
    private static final DialogViewProperties DEFAULT_INSTANCE;
    private static volatile Parser<DialogViewProperties> PARSER;
    private static final Internal.ListAdapter.Converter<Integer, DialogViewGravity.Id> gravity_converter_ = new Internal.ListAdapter.Converter<Integer, DialogViewGravity.Id>() { // from class: com.google.wireless.android.finsky.dfe.billing.DialogViewProperties.1
        @Override // com.google.protobuf.Internal.ListAdapter.Converter
        public DialogViewGravity.Id convert(Integer from) {
            DialogViewGravity.Id forNumber = DialogViewGravity.Id.forNumber(from.intValue());
            return forNumber == null ? DialogViewGravity.Id.NO_GRAVITY : forNumber;
        }
    };
    private int backgroundColorValueCase_;
    private Object backgroundColorValue_;
    private int bitField0_;
    private int bitField1_;
    private int clickActionCase_;
    private Object clickAction_;
    private int marginBottomValueCase_;
    private Object marginBottomValue_;
    private int marginEndValueCase_;
    private Object marginEndValue_;
    private int marginStartValueCase_;
    private Object marginStartValue_;
    private int marginTopValueCase_;
    private Object marginTopValue_;
    private DialogAction onFocusChangeAction_;
    private DialogAction onFocusedAction_;
    private int paddingBottomValueCase_;
    private Object paddingBottomValue_;
    private int paddingEndValueCase_;
    private Object paddingEndValue_;
    private int paddingStartValueCase_;
    private Object paddingStartValue_;
    private int paddingTopValueCase_;
    private Object paddingTopValue_;
    private MapFieldLite<Integer, ViewPropertyAnimatorSet> stateListAnimator_ = MapFieldLite.emptyMapField();
    private byte memoizedIsInitialized = 2;

    /* loaded from: classes2.dex */
    private static final class StateListAnimatorDefaultEntryHolder {
        static final MapEntryLite<Integer, ViewPropertyAnimatorSet> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.INT32, 0, WireFormat.FieldType.MESSAGE, ViewPropertyAnimatorSet.getDefaultInstance());
    }

    private DialogViewProperties() {
    }

    static {
        DialogViewProperties dialogViewProperties = new DialogViewProperties();
        DEFAULT_INSTANCE = dialogViewProperties;
        GeneratedMessageLite.registerDefaultInstance(DialogViewProperties.class, dialogViewProperties);
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<DialogViewProperties, DialogViewProperties.Builder> implements DialogViewPropertiesOrBuilder {
        private Builder() {
            super(DialogViewProperties.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.billing.DialogViewProperties$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass2 {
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
        switch (AnonymousClass2.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new DialogViewProperties();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\n\u0002\u00144\u0004\u0001\u0000\u0003\u0014м\t!2#Љ*4Љ+", new Object[]{"marginStartValue_", "marginStartValueCase_", "marginTopValue_", "marginTopValueCase_", "marginEndValue_", "marginEndValueCase_", "marginBottomValue_", "marginBottomValueCase_", "paddingStartValue_", "paddingStartValueCase_", "paddingTopValue_", "paddingTopValueCase_", "paddingEndValue_", "paddingEndValueCase_", "paddingBottomValue_", "paddingBottomValueCase_", "backgroundColorValue_", "backgroundColorValueCase_", "clickAction_", "clickActionCase_", "bitField0_", "bitField1_", DialogAction.class, "stateListAnimator_", StateListAnimatorDefaultEntryHolder.defaultEntry, "onFocusChangeAction_", "onFocusedAction_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DialogViewProperties> parser = PARSER;
                if (parser == null) {
                    synchronized (DialogViewProperties.class) {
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
}
