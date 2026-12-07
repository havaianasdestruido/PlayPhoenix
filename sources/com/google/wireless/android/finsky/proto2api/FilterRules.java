package com.google.wireless.android.finsky.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protos.proto2.bridge.MessageSet;
import com.google.wireless.android.finsky.proto2api.Ownership;

/* loaded from: classes2.dex */
public final class FilterRules {

    /* loaded from: classes2.dex */
    public interface AvailabilityIssueOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface AvailabilityOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface AvailabilityProblemOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface FilterEvaluationInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface RuleOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class Rule extends GeneratedMessageLite<Rule, Rule.Builder> implements RuleOrBuilder {
        private static final Rule DEFAULT_INSTANCE;
        private static volatile Parser<Rule> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private int operator_ = 1;

        private Rule() {
        }

        /* loaded from: classes2.dex */
        public enum Operator implements Internal.EnumLite {
            LESS_THAN(1),
            GREATER_THAN(2),
            EQUALS(3),
            CONTAINS_ANY(4),
            CONTAINS_ALL(5),
            IS_TRUE(6),
            IS_FALSE(7),
            RE_FULLY_MATCHES(12),
            AND_SUBRULES(8),
            OR_SUBRULES(9),
            ALWAYS_TRUE(10),
            IN_CANARY(11),
            USER_IN_HASH_RANGE(13),
            USER_IN_MENDEL_HASH_RANGE(18),
            ANDROID_ID_IN_HASH_RANGE(20),
            EQUALS_DELIMITED(14),
            CONTAINS_ANY_DELIMITED(15),
            CONTAINS_ALL_DELIMITED(16),
            IS_SUBSET_OF(17),
            USER_TAG_EQ(19),
            RULE_REFERENCE_IS(21),
            USER_IN_MOBILE_HOLDBACK_RANGES(22),
            IN_MENDEL_HASH_RANGE(23);
            
            private static final Internal.EnumLiteMap<Operator> internalValueMap = new Internal.EnumLiteMap<Operator>() { // from class: com.google.wireless.android.finsky.proto2api.FilterRules.Rule.Operator.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Operator findValueByNumber(int number) {
                    return Operator.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Operator forNumber(int value) {
                switch (value) {
                    case 1:
                        return LESS_THAN;
                    case 2:
                        return GREATER_THAN;
                    case 3:
                        return EQUALS;
                    case 4:
                        return CONTAINS_ANY;
                    case 5:
                        return CONTAINS_ALL;
                    case 6:
                        return IS_TRUE;
                    case 7:
                        return IS_FALSE;
                    case 8:
                        return AND_SUBRULES;
                    case 9:
                        return OR_SUBRULES;
                    case 10:
                        return ALWAYS_TRUE;
                    case 11:
                        return IN_CANARY;
                    case 12:
                        return RE_FULLY_MATCHES;
                    case 13:
                        return USER_IN_HASH_RANGE;
                    case 14:
                        return EQUALS_DELIMITED;
                    case 15:
                        return CONTAINS_ANY_DELIMITED;
                    case 16:
                        return CONTAINS_ALL_DELIMITED;
                    case 17:
                        return IS_SUBSET_OF;
                    case 18:
                        return USER_IN_MENDEL_HASH_RANGE;
                    case 19:
                        return USER_TAG_EQ;
                    case 20:
                        return ANDROID_ID_IN_HASH_RANGE;
                    case 21:
                        return RULE_REFERENCE_IS;
                    case 22:
                        return USER_IN_MOBILE_HOLDBACK_RANGES;
                    case 23:
                        return IN_MENDEL_HASH_RANGE;
                    default:
                        return null;
                }
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return OperatorVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class OperatorVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new OperatorVerifier();

                private OperatorVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return Operator.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Operator(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Rule, Rule.Builder> implements RuleOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Rule.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Rule();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002Ԍ\u0001", new Object[]{"bitField0_", "operator_", Operator.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Rule> parser = PARSER;
                    if (parser == null) {
                        synchronized (Rule.class) {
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
            Rule rule = new Rule();
            DEFAULT_INSTANCE = rule;
            GeneratedMessageLite.registerDefaultInstance(Rule.class, rule);
        }

        public static Parser<Rule> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* renamed from: com.google.wireless.android.finsky.proto2api.FilterRules$1  reason: invalid class name */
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
    public static final class FilterEvaluationInfo extends GeneratedMessageLite<FilterEvaluationInfo, FilterEvaluationInfo.Builder> implements FilterEvaluationInfoOrBuilder {
        private static final FilterEvaluationInfo DEFAULT_INSTANCE;
        private static volatile Parser<FilterEvaluationInfo> PARSER;
        private byte memoizedIsInitialized = 2;

        private FilterEvaluationInfo() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FilterEvaluationInfo, FilterEvaluationInfo.Builder> implements FilterEvaluationInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FilterEvaluationInfo.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FilterEvaluationInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FilterEvaluationInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (FilterEvaluationInfo.class) {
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
                    this.memoizedIsInitialized = (byte) (arg0 != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            FilterEvaluationInfo filterEvaluationInfo = new FilterEvaluationInfo();
            DEFAULT_INSTANCE = filterEvaluationInfo;
            GeneratedMessageLite.registerDefaultInstance(FilterEvaluationInfo.class, filterEvaluationInfo);
        }

        public static Parser<FilterEvaluationInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class AvailabilityProblem extends GeneratedMessageLite<AvailabilityProblem, AvailabilityProblem.Builder> implements AvailabilityProblemOrBuilder {
        private static final AvailabilityProblem DEFAULT_INSTANCE;
        private static volatile Parser<AvailabilityProblem> PARSER;

        private AvailabilityProblem() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<AvailabilityProblem, AvailabilityProblem.Builder> implements AvailabilityProblemOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(AvailabilityProblem.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new AvailabilityProblem();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AvailabilityProblem> parser = PARSER;
                    if (parser == null) {
                        synchronized (AvailabilityProblem.class) {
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
            AvailabilityProblem availabilityProblem = new AvailabilityProblem();
            DEFAULT_INSTANCE = availabilityProblem;
            GeneratedMessageLite.registerDefaultInstance(AvailabilityProblem.class, availabilityProblem);
        }

        public static Parser<AvailabilityProblem> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class AvailabilityIssue extends GeneratedMessageLite<AvailabilityIssue, AvailabilityIssue.Builder> implements AvailabilityIssueOrBuilder {
        private static final AvailabilityIssue DEFAULT_INSTANCE;
        private static volatile Parser<AvailabilityIssue> PARSER;

        private AvailabilityIssue() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<AvailabilityIssue, AvailabilityIssue.Builder> implements AvailabilityIssueOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(AvailabilityIssue.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new AvailabilityIssue();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AvailabilityIssue> parser = PARSER;
                    if (parser == null) {
                        synchronized (AvailabilityIssue.class) {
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
            AvailabilityIssue availabilityIssue = new AvailabilityIssue();
            DEFAULT_INSTANCE = availabilityIssue;
            GeneratedMessageLite.registerDefaultInstance(AvailabilityIssue.class, availabilityIssue);
        }

        public static Parser<AvailabilityIssue> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class Availability extends GeneratedMessageLite<Availability, Availability.Builder> implements AvailabilityOrBuilder {
        private static final Availability DEFAULT_INSTANCE;
        private static volatile Parser<Availability> PARSER;
        private MessageSet backendAvailability_;
        private int bitField0_;
        private FilterEvaluationInfo filterInfo_;
        private byte memoizedIsInitialized = 2;
        private Ownership.OwnershipInfo ownershipInfo_;
        private Rule rule_;

        /* loaded from: classes2.dex */
        public interface PerDeviceAvailabilityRestrictionOrBuilder extends MessageLiteOrBuilder {
        }

        private Availability() {
        }

        /* loaded from: classes2.dex */
        public enum AvailabilityRestriction implements Internal.EnumLite {
            AVAILABLE(1),
            UNAVAILABLE_COUNTRY(2),
            UNAVAILABLE_UNKNOWN_REASON(6),
            UNAVAILABLE_UNLESS_PURCHASED(7),
            UNAVAILABLE_UNLESS_IN_GROUP(8),
            UNAVAILABLE_DEVICE_HARDWARE(9),
            UNAVAILABLE_DEVICE_CARRIER(10),
            UNAVAILABLE_COUNTRY_OR_CARRIER(11),
            UNAVAILABLE_SAFE_SEARCH_LEVEL(12),
            UNAVAILABLE_ALBUM_ONLY(13),
            UNAVAILABLE_DOMAIN(14),
            UNAVAILABLE_REMOVED(15),
            BLACKLISTED(16),
            UNAVAILABLE_LANGUAGE(17),
            UNAVAILABLE_DISCONTINUED(18),
            UNAVAILABLE_UNLESS_IN_GAIA_GROUP(20),
            UNAVAILABLE_FOR_MANAGED_ACCOUNT(21),
            UNAVAILABLE_MISSING_PERMISSION(22),
            UNAVAILABLE_APPROVAL_TYPE(23),
            UNAVAILABLE_MANAGED_UNAPPROVED(24),
            UNAVAILABLE_INSUFFICIENT_RAM(25),
            UNAVAILABLE_FOR_TITANIUM_ACCOUNT(26);
            
            private static final Internal.EnumLiteMap<AvailabilityRestriction> internalValueMap = new Internal.EnumLiteMap<AvailabilityRestriction>() { // from class: com.google.wireless.android.finsky.proto2api.FilterRules.Availability.AvailabilityRestriction.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public AvailabilityRestriction findValueByNumber(int number) {
                    return AvailabilityRestriction.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static AvailabilityRestriction forNumber(int value) {
                switch (value) {
                    case 1:
                        return AVAILABLE;
                    case 2:
                        return UNAVAILABLE_COUNTRY;
                    case 3:
                    case 4:
                    case 5:
                    case 19:
                    default:
                        return null;
                    case 6:
                        return UNAVAILABLE_UNKNOWN_REASON;
                    case 7:
                        return UNAVAILABLE_UNLESS_PURCHASED;
                    case 8:
                        return UNAVAILABLE_UNLESS_IN_GROUP;
                    case 9:
                        return UNAVAILABLE_DEVICE_HARDWARE;
                    case 10:
                        return UNAVAILABLE_DEVICE_CARRIER;
                    case 11:
                        return UNAVAILABLE_COUNTRY_OR_CARRIER;
                    case 12:
                        return UNAVAILABLE_SAFE_SEARCH_LEVEL;
                    case 13:
                        return UNAVAILABLE_ALBUM_ONLY;
                    case 14:
                        return UNAVAILABLE_DOMAIN;
                    case 15:
                        return UNAVAILABLE_REMOVED;
                    case 16:
                        return BLACKLISTED;
                    case 17:
                        return UNAVAILABLE_LANGUAGE;
                    case 18:
                        return UNAVAILABLE_DISCONTINUED;
                    case 20:
                        return UNAVAILABLE_UNLESS_IN_GAIA_GROUP;
                    case 21:
                        return UNAVAILABLE_FOR_MANAGED_ACCOUNT;
                    case 22:
                        return UNAVAILABLE_MISSING_PERMISSION;
                    case 23:
                        return UNAVAILABLE_APPROVAL_TYPE;
                    case 24:
                        return UNAVAILABLE_MANAGED_UNAPPROVED;
                    case 25:
                        return UNAVAILABLE_INSUFFICIENT_RAM;
                    case 26:
                        return UNAVAILABLE_FOR_TITANIUM_ACCOUNT;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            AvailabilityRestriction(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class PerDeviceAvailabilityRestriction extends GeneratedMessageLite<PerDeviceAvailabilityRestriction, PerDeviceAvailabilityRestriction.Builder> implements PerDeviceAvailabilityRestrictionOrBuilder {
            private static final PerDeviceAvailabilityRestriction DEFAULT_INSTANCE;
            private static volatile Parser<PerDeviceAvailabilityRestriction> PARSER;
            private long androidId_;
            private MessageSet backendAvailability_;
            private int bitField0_;
            private FilterEvaluationInfo filterInfo_;
            private byte memoizedIsInitialized = 2;

            private PerDeviceAvailabilityRestriction() {
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<PerDeviceAvailabilityRestriction, PerDeviceAvailabilityRestriction.Builder> implements PerDeviceAvailabilityRestrictionOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(PerDeviceAvailabilityRestriction.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new PerDeviceAvailabilityRestriction();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\n\u0014\u0003\u0000\u0000\u0003\nԅ\u0000\u000fЉ\u0005\u0014Љ\u0006", new Object[]{"bitField0_", "androidId_", "filterInfo_", "backendAvailability_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<PerDeviceAvailabilityRestriction> parser = PARSER;
                        if (parser == null) {
                            synchronized (PerDeviceAvailabilityRestriction.class) {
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
                PerDeviceAvailabilityRestriction perDeviceAvailabilityRestriction = new PerDeviceAvailabilityRestriction();
                DEFAULT_INSTANCE = perDeviceAvailabilityRestriction;
                GeneratedMessageLite.registerDefaultInstance(PerDeviceAvailabilityRestriction.class, perDeviceAvailabilityRestriction);
            }

            public static Parser<PerDeviceAvailabilityRestriction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Availability, Availability.Builder> implements AvailabilityOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Availability.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Availability();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0007\u0013\u0004\u0000\u0000\u0004\u0007Љ\t\u0010Љ\u000b\u0011Љ\u0004\u0013Љ\n", new Object[]{"bitField0_", "rule_", "filterInfo_", "ownershipInfo_", "backendAvailability_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Availability> parser = PARSER;
                    if (parser == null) {
                        synchronized (Availability.class) {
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
            Availability availability = new Availability();
            DEFAULT_INSTANCE = availability;
            GeneratedMessageLite.registerDefaultInstance(Availability.class, availability);
        }
    }
}
