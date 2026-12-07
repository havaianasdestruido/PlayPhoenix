package com.google.wireless.android.finsky.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class UserSettingDirtyData extends GeneratedMessageLite<UserSettingDirtyData, UserSettingDirtyData.Builder> implements UserSettingDirtyDataOrBuilder {
    private static final UserSettingDirtyData DEFAULT_INSTANCE;
    private static volatile Parser<UserSettingDirtyData> PARSER;

    private UserSettingDirtyData() {
    }

    /* loaded from: classes2.dex */
    public enum Type implements Internal.EnumLite {
        UNDEFINED(0),
        ALL_SETTINGS(7),
        MARKETING_SETTINGS(1),
        PRIVACY_SETTINGS(2),
        FAMILY_INFO(3),
        ONBOARDING_INSTRUCTIONS(4),
        USER_PURCHASE_CACHE(5),
        GLOBAL_PURCHASE_CACHE(6),
        FAMILY_SETTINGS(8),
        MANAGED_ACCOUNT_INFO(9),
        CONTENT_FILTER_SETTINGS(10),
        BILLING_INFO(11),
        CRM_NOTIFICATION_SETTINGS(12),
        LOYALTY_MEMBERSHIP_SUMMARY(13),
        PLAY_PASS_SUBSCRIPTION_STATUS(14),
        EC_CHOICE_SETTINGS(15),
        INSTANT_APPS_SETTINGS(16);
        
        private static final Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: com.google.wireless.android.finsky.proto2api.UserSettingDirtyData.Type.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Type findValueByNumber(int number) {
                return Type.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static Type forNumber(int value) {
            switch (value) {
                case 0:
                    return UNDEFINED;
                case 1:
                    return MARKETING_SETTINGS;
                case 2:
                    return PRIVACY_SETTINGS;
                case 3:
                    return FAMILY_INFO;
                case 4:
                    return ONBOARDING_INSTRUCTIONS;
                case 5:
                    return USER_PURCHASE_CACHE;
                case 6:
                    return GLOBAL_PURCHASE_CACHE;
                case 7:
                    return ALL_SETTINGS;
                case 8:
                    return FAMILY_SETTINGS;
                case 9:
                    return MANAGED_ACCOUNT_INFO;
                case 10:
                    return CONTENT_FILTER_SETTINGS;
                case 11:
                    return BILLING_INFO;
                case 12:
                    return CRM_NOTIFICATION_SETTINGS;
                case 13:
                    return LOYALTY_MEMBERSHIP_SUMMARY;
                case 14:
                    return PLAY_PASS_SUBSCRIPTION_STATUS;
                case 15:
                    return EC_CHOICE_SETTINGS;
                case 16:
                    return INSTANT_APPS_SETTINGS;
                default:
                    return null;
            }
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        Type(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<UserSettingDirtyData, UserSettingDirtyData.Builder> implements UserSettingDirtyDataOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(UserSettingDirtyData.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.proto2api.UserSettingDirtyData$1  reason: invalid class name */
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
                return new UserSettingDirtyData();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<UserSettingDirtyData> parser = PARSER;
                if (parser == null) {
                    synchronized (UserSettingDirtyData.class) {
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
        UserSettingDirtyData userSettingDirtyData = new UserSettingDirtyData();
        DEFAULT_INSTANCE = userSettingDirtyData;
        GeneratedMessageLite.registerDefaultInstance(UserSettingDirtyData.class, userSettingDirtyData);
    }
}
