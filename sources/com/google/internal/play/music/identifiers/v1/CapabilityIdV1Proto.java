package com.google.internal.play.music.identifiers.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class CapabilityIdV1Proto {

    /* loaded from: classes2.dex */
    public interface CapabilityIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public enum CapabilityType implements Internal.EnumLite {
        CAPABILITY_TYPE_UNSPECIFIED(0),
        QUICKPLAY(1),
        ANDROID_AUTO_DEPRECATED(2),
        INNERJAM_WIDE_PLAYABLE_CARD(3),
        INNERJAM_TALL_PLAYABLE_CARD(4),
        USER_LOCATION_REPORTING(5),
        FINE_GRAINED_LOCATION_PERMISSION(6),
        USER_LOCATION_HISTORY(7),
        THRILLER_NOW_MODULE(8),
        THUMBNAILED_MODULE_NOW_CARDS(9),
        NUMBERED_MODULE_NOW_CARDS(10),
        THRILLER_NOW_COLOR_BLOCKS(11),
        THRILLER_USER_PLAYLISTS(12),
        TRACK_RADIO(13),
        ARTIST_SHUFFLE(14),
        IM_FEELING_LUCKY(15),
        LOCAL_LIBRARY_PLAYLIST_PLAYABLE_ITEMS(16),
        SHARED_PLAYLIST_PLAYABLE_ITEMS(17),
        SERVER_RECENTS_MODULE(18),
        SERVER_RECENTS_SECTION(19),
        WHEN_IN_USE_LOCATION_PERMISSION(20),
        SYSTEM_NOTIFICATION_BODY_NAVIGATION_ACTION(21),
        PLAY_PLAYLISTS_FROM_PLAYABLE_ITEM_ID(22),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<CapabilityType> internalValueMap = new Internal.EnumLiteMap<CapabilityType>() { // from class: com.google.internal.play.music.identifiers.v1.CapabilityIdV1Proto.CapabilityType.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public CapabilityType findValueByNumber(int number) {
                return CapabilityType.forNumber(number);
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

        public static CapabilityType forNumber(int value) {
            switch (value) {
                case 0:
                    return CAPABILITY_TYPE_UNSPECIFIED;
                case 1:
                    return QUICKPLAY;
                case 2:
                    return ANDROID_AUTO_DEPRECATED;
                case 3:
                    return INNERJAM_WIDE_PLAYABLE_CARD;
                case 4:
                    return INNERJAM_TALL_PLAYABLE_CARD;
                case 5:
                    return USER_LOCATION_REPORTING;
                case 6:
                    return FINE_GRAINED_LOCATION_PERMISSION;
                case 7:
                    return USER_LOCATION_HISTORY;
                case 8:
                    return THRILLER_NOW_MODULE;
                case 9:
                    return THUMBNAILED_MODULE_NOW_CARDS;
                case 10:
                    return NUMBERED_MODULE_NOW_CARDS;
                case 11:
                    return THRILLER_NOW_COLOR_BLOCKS;
                case 12:
                    return THRILLER_USER_PLAYLISTS;
                case 13:
                    return TRACK_RADIO;
                case 14:
                    return ARTIST_SHUFFLE;
                case 15:
                    return IM_FEELING_LUCKY;
                case 16:
                    return LOCAL_LIBRARY_PLAYLIST_PLAYABLE_ITEMS;
                case 17:
                    return SHARED_PLAYLIST_PLAYABLE_ITEMS;
                case 18:
                    return SERVER_RECENTS_MODULE;
                case 19:
                    return SERVER_RECENTS_SECTION;
                case 20:
                    return WHEN_IN_USE_LOCATION_PERMISSION;
                case 21:
                    return SYSTEM_NOTIFICATION_BODY_NAVIGATION_ACTION;
                case 22:
                    return PLAY_PLAYLISTS_FROM_PLAYABLE_ITEM_ID;
                default:
                    return null;
            }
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

        CapabilityType(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class CapabilityId extends GeneratedMessageLite<CapabilityId, CapabilityId.Builder> implements CapabilityIdOrBuilder {
        private static final CapabilityId DEFAULT_INSTANCE;
        private static volatile Parser<CapabilityId> PARSER;
        private int type_;

        private CapabilityId() {
        }

        public CapabilityType getType() {
            CapabilityType forNumber = CapabilityType.forNumber(this.type_);
            return forNumber == null ? CapabilityType.UNRECOGNIZED : forNumber;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(CapabilityType value) {
            this.type_ = value.getNumber();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CapabilityId, CapabilityId.Builder> implements CapabilityIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CapabilityId.DEFAULT_INSTANCE);
            }

            public Builder setType(CapabilityType value) {
                copyOnWrite();
                ((CapabilityId) this.instance).setType(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CapabilityId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"type_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CapabilityId> parser = PARSER;
                    if (parser == null) {
                        synchronized (CapabilityId.class) {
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
            CapabilityId capabilityId = new CapabilityId();
            DEFAULT_INSTANCE = capabilityId;
            GeneratedMessageLite.registerDefaultInstance(CapabilityId.class, capabilityId);
        }

        public static CapabilityId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.identifiers.v1.CapabilityIdV1Proto$1  reason: invalid class name */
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
