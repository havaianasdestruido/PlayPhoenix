package com.google.wireless.android.finsky.dfe.billing;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class DialogViewPaint extends GeneratedMessageLite<DialogViewPaint, DialogViewPaint.Builder> implements DialogViewPaintOrBuilder {
    private static final DialogViewPaint DEFAULT_INSTANCE;
    private static volatile Parser<DialogViewPaint> PARSER;

    private DialogViewPaint() {
    }

    /* loaded from: classes2.dex */
    public enum Id implements Internal.EnumLite {
        NO_PAINT(0),
        ANTI_ALIAS_FLAG(1),
        FILTER_BITMAP_FLAG(2),
        DITHER_FLAG(3),
        UNDERLINE_TEXT_FLAG(4),
        STRIKE_THRU_TEXT_FLAG(5),
        FAKE_BOLD_TEXT_FLAG(6),
        LINEAR_TEXT_FLAG(7),
        SUBPIXEL_TEXT_FLAG(8),
        DEV_KERN_TEXT_FLAG(9),
        EMBEDDED_BITMAP_TEXT_FLAG(10);
        
        private static final Internal.EnumLiteMap<Id> internalValueMap = new Internal.EnumLiteMap<Id>() { // from class: com.google.wireless.android.finsky.dfe.billing.DialogViewPaint.Id.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Id findValueByNumber(int number) {
                return Id.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static Id forNumber(int value) {
            switch (value) {
                case 0:
                    return NO_PAINT;
                case 1:
                    return ANTI_ALIAS_FLAG;
                case 2:
                    return FILTER_BITMAP_FLAG;
                case 3:
                    return DITHER_FLAG;
                case 4:
                    return UNDERLINE_TEXT_FLAG;
                case 5:
                    return STRIKE_THRU_TEXT_FLAG;
                case 6:
                    return FAKE_BOLD_TEXT_FLAG;
                case 7:
                    return LINEAR_TEXT_FLAG;
                case 8:
                    return SUBPIXEL_TEXT_FLAG;
                case 9:
                    return DEV_KERN_TEXT_FLAG;
                case 10:
                    return EMBEDDED_BITMAP_TEXT_FLAG;
                default:
                    return null;
            }
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        Id(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<DialogViewPaint, DialogViewPaint.Builder> implements DialogViewPaintOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(DialogViewPaint.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.billing.DialogViewPaint$1  reason: invalid class name */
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
                return new DialogViewPaint();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DialogViewPaint> parser = PARSER;
                if (parser == null) {
                    synchronized (DialogViewPaint.class) {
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
        DialogViewPaint dialogViewPaint = new DialogViewPaint();
        DEFAULT_INSTANCE = dialogViewPaint;
        GeneratedMessageLite.registerDefaultInstance(DialogViewPaint.class, dialogViewPaint);
    }
}
