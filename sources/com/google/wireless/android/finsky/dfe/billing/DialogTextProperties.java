package com.google.wireless.android.finsky.dfe.billing;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.dfe.billing.DialogViewGravity;
import com.google.wireless.android.finsky.dfe.billing.DialogViewPaint;
import com.google.wireless.android.finsky.proto2api.Common;

/* loaded from: classes2.dex */
public final class DialogTextProperties extends GeneratedMessageLite<DialogTextProperties, DialogTextProperties.Builder> implements DialogTextPropertiesOrBuilder {
    private static final DialogTextProperties DEFAULT_INSTANCE;
    private static volatile Parser<DialogTextProperties> PARSER;
    private int bitField0_;
    private int colorValueCase_;
    private Object colorValue_;
    private Common.Image drawableBottom_;
    private Common.Image drawableEnd_;
    private int drawablePaddingValueCase_;
    private Object drawablePaddingValue_;
    private Common.Image drawableStart_;
    private Common.Image drawableTop_;
    private byte memoizedIsInitialized = 2;
    private static final Internal.ListAdapter.Converter<Integer, DialogViewGravity.Id> gravity_converter_ = new Internal.ListAdapter.Converter<Integer, DialogViewGravity.Id>() { // from class: com.google.wireless.android.finsky.dfe.billing.DialogTextProperties.1
        @Override // com.google.protobuf.Internal.ListAdapter.Converter
        public DialogViewGravity.Id convert(Integer from) {
            DialogViewGravity.Id forNumber = DialogViewGravity.Id.forNumber(from.intValue());
            return forNumber == null ? DialogViewGravity.Id.NO_GRAVITY : forNumber;
        }
    };
    private static final Internal.ListAdapter.Converter<Integer, DialogViewPaint.Id> enablePaint_converter_ = new Internal.ListAdapter.Converter<Integer, DialogViewPaint.Id>() { // from class: com.google.wireless.android.finsky.dfe.billing.DialogTextProperties.2
        @Override // com.google.protobuf.Internal.ListAdapter.Converter
        public DialogViewPaint.Id convert(Integer from) {
            DialogViewPaint.Id forNumber = DialogViewPaint.Id.forNumber(from.intValue());
            return forNumber == null ? DialogViewPaint.Id.NO_PAINT : forNumber;
        }
    };
    private static final Internal.ListAdapter.Converter<Integer, DialogViewPaint.Id> disablePaint_converter_ = new Internal.ListAdapter.Converter<Integer, DialogViewPaint.Id>() { // from class: com.google.wireless.android.finsky.dfe.billing.DialogTextProperties.3
        @Override // com.google.protobuf.Internal.ListAdapter.Converter
        public DialogViewPaint.Id convert(Integer from) {
            DialogViewPaint.Id forNumber = DialogViewPaint.Id.forNumber(from.intValue());
            return forNumber == null ? DialogViewPaint.Id.NO_PAINT : forNumber;
        }
    };

    private DialogTextProperties() {
    }

    static {
        DialogTextProperties dialogTextProperties = new DialogTextProperties();
        DEFAULT_INSTANCE = dialogTextProperties;
        GeneratedMessageLite.registerDefaultInstance(DialogTextProperties.class, dialogTextProperties);
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<DialogTextProperties, DialogTextProperties.Builder> implements DialogTextPropertiesOrBuilder {
        private Builder() {
            super(DialogTextProperties.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.billing.DialogTextProperties$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass4 {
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
        switch (AnonymousClass4.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new DialogTextProperties();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0002\u0001\u0013\u0016\u0004\u0000\u0000\u0004\u0013Љ\u000e\u0014Љ\u000f\u0015Љ\u0010\u0016Љ\u0011", new Object[]{"colorValue_", "colorValueCase_", "drawablePaddingValue_", "drawablePaddingValueCase_", "bitField0_", "drawableStart_", "drawableTop_", "drawableEnd_", "drawableBottom_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DialogTextProperties> parser = PARSER;
                if (parser == null) {
                    synchronized (DialogTextProperties.class) {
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
