package com.google.wireless.android.finsky.dfe.billing;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class DialogViewGravity extends GeneratedMessageLite<DialogViewGravity, DialogViewGravity.Builder> implements DialogViewGravityOrBuilder {
    private static final DialogViewGravity DEFAULT_INSTANCE;
    private static volatile Parser<DialogViewGravity> PARSER;

    private DialogViewGravity() {
    }

    /* loaded from: classes2.dex */
    public enum Id implements Internal.EnumLite {
        NO_GRAVITY(0),
        BOTTOM(1),
        CENTER(2),
        CENTER_HORIZONTAL(3),
        CENTER_VERTICAL(4),
        CLIP_HORIZONTAL(5),
        CLIP_VERTICAL(6),
        END(7),
        FILL(8),
        FILL_HORIZONTAL(9),
        FILL_VERTICAL(10),
        LEFT(11),
        RIGHT(12),
        START(13),
        TOP(14);
        
        private static final Internal.EnumLiteMap<Id> internalValueMap = new Internal.EnumLiteMap<Id>() { // from class: com.google.wireless.android.finsky.dfe.billing.DialogViewGravity.Id.1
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
                    return NO_GRAVITY;
                case 1:
                    return BOTTOM;
                case 2:
                    return CENTER;
                case 3:
                    return CENTER_HORIZONTAL;
                case 4:
                    return CENTER_VERTICAL;
                case 5:
                    return CLIP_HORIZONTAL;
                case 6:
                    return CLIP_VERTICAL;
                case 7:
                    return END;
                case 8:
                    return FILL;
                case 9:
                    return FILL_HORIZONTAL;
                case 10:
                    return FILL_VERTICAL;
                case 11:
                    return LEFT;
                case 12:
                    return RIGHT;
                case 13:
                    return START;
                case 14:
                    return TOP;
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
    public static final class Builder extends GeneratedMessageLite.Builder<DialogViewGravity, DialogViewGravity.Builder> implements DialogViewGravityOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(DialogViewGravity.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.billing.DialogViewGravity$1  reason: invalid class name */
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
                return new DialogViewGravity();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DialogViewGravity> parser = PARSER;
                if (parser == null) {
                    synchronized (DialogViewGravity.class) {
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
        DialogViewGravity dialogViewGravity = new DialogViewGravity();
        DEFAULT_INSTANCE = dialogViewGravity;
        GeneratedMessageLite.registerDefaultInstance(DialogViewGravity.class, dialogViewGravity);
    }
}
