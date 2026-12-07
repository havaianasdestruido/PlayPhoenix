package com.google.wireless.android.skyjam.proto.log.client;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import com.google.protobuf.nano.ExtendableMessageNano;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.wireless.android.skyjam.proto.log.client.PlayerError;

/* loaded from: classes2.dex */
public final class PlayMusicLogClient {

    /* loaded from: classes2.dex */
    public interface PlaylogMusicClientExtensionOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class PlaylogMusicClientExtension extends GeneratedMessageLite<PlaylogMusicClientExtension, PlaylogMusicClientExtension.Builder> implements PlaylogMusicClientExtensionOrBuilder {
        private static final PlaylogMusicClientExtension DEFAULT_INSTANCE;
        private static volatile Parser<PlaylogMusicClientExtension> PARSER;

        /* loaded from: classes2.dex */
        public static final class ActivityEventInfo extends GeneratedMessageLite<ActivityEventInfo, ActivityEventInfo.Builder> implements ActivityEventInfoOrBuilder {
            private static final ActivityEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<ActivityEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class ActivityEventDropped extends GeneratedMessageLite<ActivityEventDropped, ActivityEventDropped.Builder> implements ActivityEventDroppedOrBuilder {

                private static final ActivityEventDropped DEFAULT_INSTANCE;
                private static volatile Parser<ActivityEventDropped> PARSER;
                private int bitField0_;
                private int eventType_;
                private int numDropped_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<ActivityEventDropped, ActivityEventDropped.Builder> implements ActivityEventDroppedOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(ActivityEventDropped.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setEventType(EventType value) {
                        copyOnWrite();
                        ((ActivityEventDropped) this.instance).setEventType(value);
                        return this;
                    }

                    public Builder setNumDropped(int value) {
                        copyOnWrite();
                        ((ActivityEventDropped) this.instance).setNumDropped(value);
                        return this;
                    }
                }

                static {
                    ActivityEventDropped activityEventDropped = new ActivityEventDropped();
                    DEFAULT_INSTANCE = activityEventDropped;
                    GeneratedMessageLite.registerDefaultInstance(ActivityEventDropped.class, activityEventDropped);
                }

                private ActivityEventDropped() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<ActivityEventDropped> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setEventType(EventType value) {
                    this.eventType_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setNumDropped(int value) {
                    this.bitField0_ |= 2;
                    this.numDropped_ = value;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new ActivityEventDropped();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\u0004\u0001", new Object[]{"bitField0_", "eventType_", EventType.internalGetVerifier(), "numDropped_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<ActivityEventDropped> parser = PARSER;
                            if (parser == null) {
                                synchronized (ActivityEventDropped.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface ActivityEventDroppedOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public enum ActivityEventType implements Internal.EnumLite {
                UNKNOWN_ACTIVITY_EVENT_TYPE(0),
                ACTIVITY_EVENT_DROPPED(1);
                
                private static final Internal.EnumLiteMap<ActivityEventType> internalValueMap = new Internal.EnumLiteMap<ActivityEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ActivityEventType findValueByNumber(int number) {
                        return ActivityEventType.forNumber(number);
                    }
                };
                private final int value;

                ActivityEventType(int value) {
                    this.value = value;
                }

                public static ActivityEventType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            return null;
                        }
                        return ACTIVITY_EVENT_DROPPED;
                    }
                    return UNKNOWN_ACTIVITY_EVENT_TYPE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<ActivityEventInfo, ActivityEventInfo.Builder> implements ActivityEventInfoOrBuilder {
                private Builder() {
                    super(ActivityEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            /* loaded from: classes2.dex */
            public enum EventType implements Internal.EnumLite {
                UNKNOWN_EVENT_TYPE(0),
                CANCELLATION(1),
                MULTI_PLAY(2),
                PLAY(3),
                RATING(4),
                SKIP(5);
                
                private static final Internal.EnumLiteMap<EventType> internalValueMap = new Internal.EnumLiteMap<EventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.EventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public EventType findValueByNumber(int number) {
                        return EventType.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class EventTypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new EventTypeVerifier();

                    private EventTypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return EventType.forNumber(number) != null;
                    }
                }

                EventType(int value) {
                    this.value = value;
                }

                public static EventType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value != 4) {
                                        if (value != 5) {
                                            return null;
                                        }
                                        return SKIP;
                                    }
                                    return RATING;
                                }
                                return PLAY;
                            }
                            return MULTI_PLAY;
                        }
                        return CANCELLATION;
                    }
                    return UNKNOWN_EVENT_TYPE;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return EventTypeVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            static {
                ActivityEventInfo activityEventInfo = new ActivityEventInfo();
                DEFAULT_INSTANCE = activityEventInfo;
                GeneratedMessageLite.registerDefaultInstance(ActivityEventInfo.class, activityEventInfo);
            }

            public ActivityEventInfo() {
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new ActivityEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ActivityEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (ActivityEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface ActivityEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class AndroidDebugEventInfo extends GeneratedMessageLite<AndroidDebugEventInfo, AndroidDebugEventInfo.Builder> implements AndroidDebugEventInfoOrBuilder {

            private static final AndroidDebugEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<AndroidDebugEventInfo> PARSER;
            private int androidDebugEventType_;
            private int bitField0_;

            /* loaded from: classes2.dex */
            public enum AndroidDebugEventType implements Internal.EnumLite {
                UNKNOWN_ANDROID_DEBUG_EVENT_TYPE(0),
                SHARED_PLAYLIST_FREQUENT_UPDATE(1),
                STORAGE_PERMISSIONS_PLAYBACK_ERROR(2),
                GSA_GPM_ACCOUNT_SKEW(3),
                SUBSCRIPTION_STATE_SKEW(4);
                
                private static final Internal.EnumLiteMap<AndroidDebugEventType> internalValueMap = new Internal.EnumLiteMap<AndroidDebugEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.AndroidDebugEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public AndroidDebugEventType findValueByNumber(int number) {
                        return AndroidDebugEventType.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class AndroidDebugEventTypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new AndroidDebugEventTypeVerifier();

                    private AndroidDebugEventTypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return AndroidDebugEventType.forNumber(number) != null;
                    }
                }

                AndroidDebugEventType(int value) {
                    this.value = value;
                }

                public static AndroidDebugEventType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value != 4) {
                                        return null;
                                    }
                                    return SUBSCRIPTION_STATE_SKEW;
                                }
                                return GSA_GPM_ACCOUNT_SKEW;
                            }
                            return STORAGE_PERMISSIONS_PLAYBACK_ERROR;
                        }
                        return SHARED_PLAYLIST_FREQUENT_UPDATE;
                    }
                    return UNKNOWN_ANDROID_DEBUG_EVENT_TYPE;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return AndroidDebugEventTypeVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<AndroidDebugEventInfo, AndroidDebugEventInfo.Builder> implements AndroidDebugEventInfoOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                private Builder() {
                    super(AndroidDebugEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                public Builder setAndroidDebugEventType(AndroidDebugEventType value) {
                    copyOnWrite();
                    ((AndroidDebugEventInfo) this.instance).setAndroidDebugEventType(value);
                    return this;
                }
            }

            static {
                AndroidDebugEventInfo androidDebugEventInfo = new AndroidDebugEventInfo();
                DEFAULT_INSTANCE = androidDebugEventInfo;
                GeneratedMessageLite.registerDefaultInstance(AndroidDebugEventInfo.class, androidDebugEventInfo);
            }

            private AndroidDebugEventInfo() {
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Parser<AndroidDebugEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setAndroidDebugEventType(AndroidDebugEventType value) {
                this.androidDebugEventType_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new AndroidDebugEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"bitField0_", "androidDebugEventType_", AndroidDebugEventType.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<AndroidDebugEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (AndroidDebugEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface AndroidDebugEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class AndroidGpmApiUseInfo extends GeneratedMessageLite<AndroidGpmApiUseInfo, AndroidGpmApiUseInfo.Builder> implements AndroidGpmApiUseInfoOrBuilder {
            private static final AndroidGpmApiUseInfo DEFAULT_INSTANCE;
            private static volatile Parser<AndroidGpmApiUseInfo> PARSER;

            /* loaded from: classes2.dex */
            public enum AndroidGpmApiUseType implements Internal.EnumLite {
                UNKNOWN_ANDROID_GPM_API_USE_TYPE(0),
                MEDIA_BROWSER(1),
                MEDIA_SESSION(2),
                CONTENT_PROVIDER(3);
                
                private static final Internal.EnumLiteMap<AndroidGpmApiUseType> internalValueMap = new Internal.EnumLiteMap<AndroidGpmApiUseType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public AndroidGpmApiUseType findValueByNumber(int number) {
                        return AndroidGpmApiUseType.forNumber(number);
                    }
                };
                private final int value;

                AndroidGpmApiUseType(int value) {
                    this.value = value;
                }

                public static AndroidGpmApiUseType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    return null;
                                }
                                return CONTENT_PROVIDER;
                            }
                            return MEDIA_SESSION;
                        }
                        return MEDIA_BROWSER;
                    }
                    return UNKNOWN_ANDROID_GPM_API_USE_TYPE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<AndroidGpmApiUseInfo, AndroidGpmApiUseInfo.Builder> implements AndroidGpmApiUseInfoOrBuilder {
                private Builder() {
                    super(AndroidGpmApiUseInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            /* loaded from: classes2.dex */
            public static final class CallingPackageInfo extends GeneratedMessageLite<CallingPackageInfo, CallingPackageInfo.Builder> implements CallingPackageInfoOrBuilder {


                private static final CallingPackageInfo DEFAULT_INSTANCE;
                private static volatile Parser<CallingPackageInfo> PARSER;
                private int bitField0_;
                private int callingPackageId_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<CallingPackageInfo, CallingPackageInfo.Builder> implements CallingPackageInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(CallingPackageInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public CallingPackageId getCallingPackageId() {
                        return ((CallingPackageInfo) this.instance).getCallingPackageId();
                    }

                    public Builder setCallingPackageId(CallingPackageId value) {
                        copyOnWrite();
                        ((CallingPackageInfo) this.instance).setCallingPackageId(value);
                        return this;
                    }

                    public Builder setCallingPackageName(String value) {
                        copyOnWrite();
                        ((CallingPackageInfo) this.instance).setCallingPackageName(value);
                        return this;
                    }
                }

                /* loaded from: classes2.dex */
                public enum CallingPackageId implements Internal.EnumLite {
                    UNKNOWN_CALLING_PACKAGE(0),
                    ANDROID_AUTO(1),
                    ANDROID_AUTO_MEDIA_SIMULATOR(2),
                    ANDROID_WEAR(3),
                    GPM(4),
                    GPM_EXPERIMENTAL(5),
                    GSA(6),
                    BLUETOOTH(7),
                    SAMSUNG_S_VOICE(8),
                    SAMSUNG_S_HEALTH(9),
                    SAMSUNG_CAR_MODE(10),
                    GOOGLE_HOME(11),
                    RUNTASTIC(12),
                    RUNTASTIC_PRO_APP(13),
                    ANDROID_AUTO_EMBEDDED(14),
                    ANDROID_AUTO_TEAMFOOD(15),
                    MUSIX_MATCH(16);
                    
                    private static final Internal.EnumLiteMap<CallingPackageId> internalValueMap = new Internal.EnumLiteMap<CallingPackageId>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public CallingPackageId findValueByNumber(int number) {
                            return CallingPackageId.forNumber(number);
                        }
                    };
                    private final int value;

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class CallingPackageIdVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new CallingPackageIdVerifier();

                        private CallingPackageIdVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return CallingPackageId.forNumber(number) != null;
                        }
                    }

                    CallingPackageId(int value) {
                        this.value = value;
                    }

                    public static CallingPackageId forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN_CALLING_PACKAGE;
                            case 1:
                                return ANDROID_AUTO;
                            case 2:
                                return ANDROID_AUTO_MEDIA_SIMULATOR;
                            case 3:
                                return ANDROID_WEAR;
                            case 4:
                                return GPM;
                            case 5:
                                return GPM_EXPERIMENTAL;
                            case 6:
                                return GSA;
                            case 7:
                                return BLUETOOTH;
                            case 8:
                                return SAMSUNG_S_VOICE;
                            case 9:
                                return SAMSUNG_S_HEALTH;
                            case 10:
                                return SAMSUNG_CAR_MODE;
                            case 11:
                                return GOOGLE_HOME;
                            case 12:
                                return RUNTASTIC;
                            case 13:
                                return RUNTASTIC_PRO_APP;
                            case 14:
                                return ANDROID_AUTO_EMBEDDED;
                            case 15:
                                return ANDROID_AUTO_TEAMFOOD;
                            case 16:
                                return MUSIX_MATCH;
                            default:
                                return null;
                        }
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return CallingPackageIdVerifier.INSTANCE;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }
                }

                static {
                    CallingPackageInfo callingPackageInfo = new CallingPackageInfo();
                    DEFAULT_INSTANCE = callingPackageInfo;
                    GeneratedMessageLite.registerDefaultInstance(CallingPackageInfo.class, callingPackageInfo);
                }

                private CallingPackageInfo() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<CallingPackageInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setCallingPackageId(CallingPackageId value) {
                    this.callingPackageId_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String callingPackageName_;
                public void setCallingPackageName(String value) {
                    value.getClass();
                    this.bitField0_ |= 2;
                    this.callingPackageName_ = value;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new CallingPackageInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\b\u0001", new Object[]{"bitField0_", "callingPackageId_", CallingPackageId.internalGetVerifier(), "callingPackageName_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<CallingPackageInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (CallingPackageInfo.class) {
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

                public CallingPackageId getCallingPackageId() {
                    CallingPackageId forNumber = CallingPackageId.forNumber(this.callingPackageId_);
                    return forNumber == null ? CallingPackageId.UNKNOWN_CALLING_PACKAGE : forNumber;
                }
            }

            /* loaded from: classes2.dex */
            public interface CallingPackageInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public static final class ContentProviderEventInfo extends GeneratedMessageLite<ContentProviderEventInfo, ContentProviderEventInfo.Builder> implements ContentProviderEventInfoOrBuilder {

                private static final ContentProviderEventInfo DEFAULT_INSTANCE;
                private static volatile Parser<ContentProviderEventInfo> PARSER;
                private int bitField0_;
                private int contentProviderEventType_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<ContentProviderEventInfo, ContentProviderEventInfo.Builder> implements ContentProviderEventInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(ContentProviderEventInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setContentProviderEventType(ContentProviderEventType value) {
                        copyOnWrite();
                        ((ContentProviderEventInfo) this.instance).setContentProviderEventType(value);
                        return this;
                    }
                }

                /* loaded from: classes2.dex */
                public enum ContentProviderEventType implements Internal.EnumLite {
                    UNKNOWN(0),
                    WHITELIST_ACCESS_DENIED(1),
                    GET_PREFERENCES(2),
                    SET_PREFERENCES(3),
                    GET_ACCOUNTS(4),
                    SET_ACCOUNT(5);
                    
                    private static final Internal.EnumLiteMap<ContentProviderEventType> internalValueMap = new Internal.EnumLiteMap<ContentProviderEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public ContentProviderEventType findValueByNumber(int number) {
                            return ContentProviderEventType.forNumber(number);
                        }
                    };
                    private final int value;

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class ContentProviderEventTypeVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new ContentProviderEventTypeVerifier();

                        private ContentProviderEventTypeVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return ContentProviderEventType.forNumber(number) != null;
                        }
                    }

                    ContentProviderEventType(int value) {
                        this.value = value;
                    }

                    public static ContentProviderEventType forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value != 2) {
                                    if (value != 3) {
                                        if (value != 4) {
                                            if (value != 5) {
                                                return null;
                                            }
                                            return SET_ACCOUNT;
                                        }
                                        return GET_ACCOUNTS;
                                    }
                                    return SET_PREFERENCES;
                                }
                                return GET_PREFERENCES;
                            }
                            return WHITELIST_ACCESS_DENIED;
                        }
                        return UNKNOWN;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return ContentProviderEventTypeVerifier.INSTANCE;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }
                }

                static {
                    ContentProviderEventInfo contentProviderEventInfo = new ContentProviderEventInfo();
                    DEFAULT_INSTANCE = contentProviderEventInfo;
                    GeneratedMessageLite.registerDefaultInstance(ContentProviderEventInfo.class, contentProviderEventInfo);
                }

                private ContentProviderEventInfo() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<ContentProviderEventInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setContentProviderEventType(ContentProviderEventType value) {
                    this.contentProviderEventType_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new ContentProviderEventInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"bitField0_", "contentProviderEventType_", ContentProviderEventType.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<ContentProviderEventInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (ContentProviderEventInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface ContentProviderEventInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public static final class MediaBrowserEventInfo extends GeneratedMessageLite<MediaBrowserEventInfo, MediaBrowserEventInfo.Builder> implements MediaBrowserEventInfoOrBuilder {
                private static final MediaBrowserEventInfo DEFAULT_INSTANCE;
                private static volatile Parser<MediaBrowserEventInfo> PARSER;

                /* loaded from: classes2.dex */
                public static final class BrowseTreeInfo extends GeneratedMessageLite<BrowseTreeInfo, BrowseTreeInfo.Builder> implements BrowseTreeInfoOrBuilder {

                    private static final BrowseTreeInfo DEFAULT_INSTANCE;
                    private static volatile Parser<BrowseTreeInfo> PARSER;
                    private int bitField0_;
                    private boolean offlineRootHint_;
                    private boolean recentRootHint_;
                    private boolean suggestedRootHint_;

                    /* loaded from: classes2.dex */
                    public static final class Builder extends GeneratedMessageLite.Builder<BrowseTreeInfo, BrowseTreeInfo.Builder> implements BrowseTreeInfoOrBuilder {
                        public com.google.protobuf.GeneratedMessageLite instance;

                        private Builder() {
                            super(BrowseTreeInfo.DEFAULT_INSTANCE);
                        }

                        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                            this();
                        }

                        public Builder setOfflineRootHint(boolean value) {
                            copyOnWrite();
                            ((BrowseTreeInfo) this.instance).setOfflineRootHint(value);
                            return this;
                        }

                        public Builder setRecentRootHint(boolean value) {
                            copyOnWrite();
                            ((BrowseTreeInfo) this.instance).setRecentRootHint(value);
                            return this;
                        }

                        public Builder setSuggestedRootHint(boolean value) {
                            copyOnWrite();
                            ((BrowseTreeInfo) this.instance).setSuggestedRootHint(value);
                            return this;
                        }
                    }

                    static {
                        BrowseTreeInfo browseTreeInfo = new BrowseTreeInfo();
                        DEFAULT_INSTANCE = browseTreeInfo;
                        GeneratedMessageLite.registerDefaultInstance(BrowseTreeInfo.class, browseTreeInfo);
                    }

                    private BrowseTreeInfo() {
                    }

                    public static Builder newBuilder() {
                        return DEFAULT_INSTANCE.createBuilder();
                    }

                    public static Parser<BrowseTreeInfo> parser() {
                        return DEFAULT_INSTANCE.getParserForType();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setOfflineRootHint(boolean value) {
                        this.bitField0_ |= 8;
                        this.offlineRootHint_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setRecentRootHint(boolean value) {
                        this.bitField0_ |= 4;
                        this.recentRootHint_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setSuggestedRootHint(boolean value) {
                        this.bitField0_ |= 2;
                        this.suggestedRootHint_ = value;
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                            case 1:
                                return new BrowseTreeInfo();
                            case 2:
                                return new Builder(null);
                            case 3:
                                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0002\u0004\u0003\u0000\u0000\u0000\u0002\u0007\u0001\u0003\u0007\u0002\u0004\u0007\u0003", new Object[]{"bitField0_", "suggestedRootHint_", "recentRootHint_", "offlineRootHint_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<BrowseTreeInfo> parser = PARSER;
                                if (parser == null) {
                                    synchronized (BrowseTreeInfo.class) {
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
                }

                /* loaded from: classes2.dex */
                public interface BrowseTreeInfoOrBuilder extends MessageLiteOrBuilder {
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<MediaBrowserEventInfo, MediaBrowserEventInfo.Builder> implements MediaBrowserEventInfoOrBuilder {
                    private Builder() {
                        super(MediaBrowserEventInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }
                }

                /* loaded from: classes2.dex */
                public enum MediaBrowserEventType implements Internal.EnumLite {
                    UNKNOWN_MEDIA_BROWSER_EVENT_TYPE(0),
                    MEDIA_BROWSER_ACCESS_DENIED(1),
                    CONNECT(2),
                    GET_ROOT(3);
                    
                    private static final Internal.EnumLiteMap<MediaBrowserEventType> internalValueMap = new Internal.EnumLiteMap<MediaBrowserEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public MediaBrowserEventType findValueByNumber(int number) {
                            return MediaBrowserEventType.forNumber(number);
                        }
                    };
                    private final int value;

                    MediaBrowserEventType(int value) {
                        this.value = value;
                    }

                    public static MediaBrowserEventType forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value != 2) {
                                    if (value != 3) {
                                        return null;
                                    }
                                    return GET_ROOT;
                                }
                                return CONNECT;
                            }
                            return MEDIA_BROWSER_ACCESS_DENIED;
                        }
                        return UNKNOWN_MEDIA_BROWSER_EVENT_TYPE;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }
                }

                static {
                    MediaBrowserEventInfo mediaBrowserEventInfo = new MediaBrowserEventInfo();
                    DEFAULT_INSTANCE = mediaBrowserEventInfo;
                    GeneratedMessageLite.registerDefaultInstance(MediaBrowserEventInfo.class, mediaBrowserEventInfo);
                }

                private MediaBrowserEventInfo() {
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new MediaBrowserEventInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<MediaBrowserEventInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (MediaBrowserEventInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface MediaBrowserEventInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public static final class MediaSessionEventInfo extends GeneratedMessageLite<MediaSessionEventInfo, MediaSessionEventInfo.Builder> implements MediaSessionEventInfoOrBuilder {

                private static final MediaSessionEventInfo DEFAULT_INSTANCE;
                private static volatile Parser<MediaSessionEventInfo> PARSER;
                private int bitField0_;
                private int mediaSessionAccessDeniedEvent_;
                private int mediaSessionEventType_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<MediaSessionEventInfo, MediaSessionEventInfo.Builder> implements MediaSessionEventInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(MediaSessionEventInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setMediaSessionAccessDeniedEvent(MediaSessionEventType value) {
                        copyOnWrite();
                        ((MediaSessionEventInfo) this.instance).setMediaSessionAccessDeniedEvent(value);
                        return this;
                    }

                    public Builder setMediaSessionEventType(MediaSessionEventType value) {
                        copyOnWrite();
                        ((MediaSessionEventInfo) this.instance).setMediaSessionEventType(value);
                        return this;
                    }
                }

                /* loaded from: classes2.dex */
                public enum MediaSessionEventType implements Internal.EnumLite {
                    UNKNOWN_MEDIA_SESSION_EVENT_TYPE(0),
                    MEDIA_SESSION_ACCESS_DENIED(1),
                    PLAY_FROM_MEDIA_ID(2),
                    PLAY_FROM_SEARCH(3),
                    UNKNOWN_CUSTOM_ACTION(4),
                    THUMBS_UP(5),
                    THUMBS_DOWN(6),
                    TOGGLE_SHUFFLE(7),
                    START_RADIO(8),
                    SAMSUNG_AVRCP(9),
                    PODCAST_FWD(10),
                    PODCAST_BACK(11),
                    SELECT_FOR_DOWNLOAD(12),
                    DESELECT_FOR_DOWNLOAD(13);
                    
                    private static final Internal.EnumLiteMap<MediaSessionEventType> internalValueMap = new Internal.EnumLiteMap<MediaSessionEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public MediaSessionEventType findValueByNumber(int number) {
                            return MediaSessionEventType.forNumber(number);
                        }
                    };
                    private final int value;

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class MediaSessionEventTypeVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new MediaSessionEventTypeVerifier();

                        private MediaSessionEventTypeVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return MediaSessionEventType.forNumber(number) != null;
                        }
                    }

                    MediaSessionEventType(int value) {
                        this.value = value;
                    }

                    public static MediaSessionEventType forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN_MEDIA_SESSION_EVENT_TYPE;
                            case 1:
                                return MEDIA_SESSION_ACCESS_DENIED;
                            case 2:
                                return PLAY_FROM_MEDIA_ID;
                            case 3:
                                return PLAY_FROM_SEARCH;
                            case 4:
                                return UNKNOWN_CUSTOM_ACTION;
                            case 5:
                                return THUMBS_UP;
                            case 6:
                                return THUMBS_DOWN;
                            case 7:
                                return TOGGLE_SHUFFLE;
                            case 8:
                                return START_RADIO;
                            case 9:
                                return SAMSUNG_AVRCP;
                            case 10:
                                return PODCAST_FWD;
                            case 11:
                                return PODCAST_BACK;
                            case 12:
                                return SELECT_FOR_DOWNLOAD;
                            case 13:
                                return DESELECT_FOR_DOWNLOAD;
                            default:
                                return null;
                        }
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return MediaSessionEventTypeVerifier.INSTANCE;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }
                }

                static {
                    MediaSessionEventInfo mediaSessionEventInfo = new MediaSessionEventInfo();
                    DEFAULT_INSTANCE = mediaSessionEventInfo;
                    GeneratedMessageLite.registerDefaultInstance(MediaSessionEventInfo.class, mediaSessionEventInfo);
                }

                private MediaSessionEventInfo() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<MediaSessionEventInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setMediaSessionAccessDeniedEvent(MediaSessionEventType value) {
                    this.mediaSessionAccessDeniedEvent_ = value.getNumber();
                    this.bitField0_ |= 2;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setMediaSessionEventType(MediaSessionEventType value) {
                    this.mediaSessionEventType_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new MediaSessionEventInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001", new Object[]{"bitField0_", "mediaSessionEventType_", MediaSessionEventType.internalGetVerifier(), "mediaSessionAccessDeniedEvent_", MediaSessionEventType.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<MediaSessionEventInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (MediaSessionEventInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface MediaSessionEventInfoOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                AndroidGpmApiUseInfo androidGpmApiUseInfo = new AndroidGpmApiUseInfo();
                DEFAULT_INSTANCE = androidGpmApiUseInfo;
                GeneratedMessageLite.registerDefaultInstance(AndroidGpmApiUseInfo.class, androidGpmApiUseInfo);
            }

            public AndroidGpmApiUseInfo() {
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new AndroidGpmApiUseInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<AndroidGpmApiUseInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (AndroidGpmApiUseInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface AndroidGpmApiUseInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class AudioAdEventInfo extends GeneratedMessageLite<AudioAdEventInfo, AudioAdEventInfo.Builder> implements AudioAdEventInfoOrBuilder {

            private static final AudioAdEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<AudioAdEventInfo> PARSER;
            private int bitField0_;
            private boolean companionAdShown_;
            private int errorCode_;
            private int networkType_;
            private int renderResult_;
            private long responseLatencyMillis_;
            private long totalAdLengthMillis_;
            private int unitPlatform_;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<AudioAdEventInfo, AudioAdEventInfo.Builder> implements AudioAdEventInfoOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                private Builder() {
                    super(AudioAdEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                public Builder setCompanionAdShown(boolean value) {
                    copyOnWrite();
                    ((AudioAdEventInfo) this.instance).setCompanionAdShown(value);
                    return this;
                }

                public Builder setErrorCode(VideoAdEventInfo.ErrorCode value) {
                    copyOnWrite();
                    ((AudioAdEventInfo) this.instance).setErrorCode(value);
                    return this;
                }

                public Builder setNetworkType(DownloadEventInfo.NetworkType value) {
                    copyOnWrite();
                    ((AudioAdEventInfo) this.instance).setNetworkType(value);
                    return this;
                }

                public Builder setRenderResult(RenderResult value) {
                    copyOnWrite();
                    ((AudioAdEventInfo) this.instance).setRenderResult(value);
                    return this;
                }

                public Builder setResponseLatencyMillis(long value) {
                    copyOnWrite();
                    ((AudioAdEventInfo) this.instance).setResponseLatencyMillis(value);
                    return this;
                }

                public Builder setTotalAdLengthMillis(long value) {
                    copyOnWrite();
                    ((AudioAdEventInfo) this.instance).setTotalAdLengthMillis(value);
                    return this;
                }

                public Builder setUnitPlatform(AdUnitPlatform value) {
                    copyOnWrite();
                    ((AudioAdEventInfo) this.instance).setUnitPlatform(value);
                    return this;
                }
            }

            static {
                AudioAdEventInfo audioAdEventInfo = new AudioAdEventInfo();
                DEFAULT_INSTANCE = audioAdEventInfo;
                GeneratedMessageLite.registerDefaultInstance(AudioAdEventInfo.class, audioAdEventInfo);
            }

            private AudioAdEventInfo() {
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Parser<AudioAdEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setCompanionAdShown(boolean value) {
                this.bitField0_ |= 64;
                this.companionAdShown_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setErrorCode(VideoAdEventInfo.ErrorCode value) {
                this.errorCode_ = value.getNumber();
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNetworkType(DownloadEventInfo.NetworkType value) {
                this.networkType_ = value.getNumber();
                this.bitField0_ |= 16;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRenderResult(RenderResult value) {
                this.renderResult_ = value.getNumber();
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponseLatencyMillis(long value) {
                this.bitField0_ |= 8;
                this.responseLatencyMillis_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTotalAdLengthMillis(long value) {
                this.bitField0_ |= 32;
                this.totalAdLengthMillis_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setUnitPlatform(AdUnitPlatform value) {
                this.unitPlatform_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new AudioAdEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\f\u0002\u0004\u0002\u0003\u0005\f\u0004\u0006\u0002\u0005\u0007\u0007\u0006", new Object[]{"bitField0_", "unitPlatform_", AdUnitPlatform.internalGetVerifier(), "renderResult_", RenderResult.internalGetVerifier(), "errorCode_", VideoAdEventInfo.ErrorCode.internalGetVerifier(), "responseLatencyMillis_", "networkType_", DownloadEventInfo.NetworkType.internalGetVerifier(), "totalAdLengthMillis_", "companionAdShown_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<AudioAdEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (AudioAdEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface AudioAdEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PlaylogMusicClientExtension, PlaylogMusicClientExtension.Builder> implements PlaylogMusicClientExtensionOrBuilder {
            private Builder() {
                super(PlaylogMusicClientExtension.DEFAULT_INSTANCE);
            }

            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        /* loaded from: classes2.dex */
        public interface CardOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface CastEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface CastSenderEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class CastUserActionEventInfo extends GeneratedMessageLite<CastUserActionEventInfo, CastUserActionEventInfo.Builder> implements CastUserActionEventInfoOrBuilder {

            private static final CastUserActionEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<CastUserActionEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<CastUserActionEventInfo, CastUserActionEventInfo.Builder> implements CastUserActionEventInfoOrBuilder {
                private Builder() {
                    super(CastUserActionEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            static {
                CastUserActionEventInfo castUserActionEventInfo = new CastUserActionEventInfo();
                DEFAULT_INSTANCE = castUserActionEventInfo;
                GeneratedMessageLite.registerDefaultInstance(CastUserActionEventInfo.class, castUserActionEventInfo);
            }

            private CastUserActionEventInfo() {
            }

            public static Parser<CastUserActionEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new CastUserActionEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<CastUserActionEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (CastUserActionEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface CastUserActionEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface ContainerIdOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface ContainerOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class DatabaseResetEventInfo extends GeneratedMessageLite<DatabaseResetEventInfo, DatabaseResetEventInfo.Builder> implements DatabaseResetEventInfoOrBuilder {

            private static final DatabaseResetEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<DatabaseResetEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<DatabaseResetEventInfo, DatabaseResetEventInfo.Builder> implements DatabaseResetEventInfoOrBuilder {
                private Builder() {
                    super(DatabaseResetEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            static {
                DatabaseResetEventInfo databaseResetEventInfo = new DatabaseResetEventInfo();
                DEFAULT_INSTANCE = databaseResetEventInfo;
                GeneratedMessageLite.registerDefaultInstance(DatabaseResetEventInfo.class, databaseResetEventInfo);
            }

            private DatabaseResetEventInfo() {
            }

            public static Parser<DatabaseResetEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new DatabaseResetEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<DatabaseResetEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (DatabaseResetEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface DatabaseResetEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class DebugEventInfo extends GeneratedMessageLite<DebugEventInfo, DebugEventInfo.Builder> implements DebugEventInfoOrBuilder {
            private static final DebugEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<DebugEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<DebugEventInfo, DebugEventInfo.Builder> implements DebugEventInfoOrBuilder {
                private Builder() {
                    super(DebugEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            /* loaded from: classes2.dex */
            public enum DebugEventType implements Internal.EnumLite {
                UNKNOWN_DEBUG_EVENT_TYPE(0),
                MEMORY_SNAPSHOT(1),
                ANDROID_DEBUG_EVENT(2),
                ERROR(3);
                
                private static final Internal.EnumLiteMap<DebugEventType> internalValueMap = new Internal.EnumLiteMap<DebugEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.DebugEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public DebugEventType findValueByNumber(int number) {
                        return DebugEventType.forNumber(number);
                    }
                };
                private final int value;

                DebugEventType(int value) {
                    this.value = value;
                }

                public static DebugEventType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    return null;
                                }
                                return ERROR;
                            }
                            return ANDROID_DEBUG_EVENT;
                        }
                        return MEMORY_SNAPSHOT;
                    }
                    return UNKNOWN_DEBUG_EVENT_TYPE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public static final class ErrorInfo extends GeneratedMessageLite<ErrorInfo, ErrorInfo.Builder> implements ErrorInfoOrBuilder {

                private static final ErrorInfo DEFAULT_INSTANCE;
                private static volatile Parser<ErrorInfo> PARSER;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<ErrorInfo, ErrorInfo.Builder> implements ErrorInfoOrBuilder {
                    private Builder() {
                        super(ErrorInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }
                }

                static {
                    ErrorInfo errorInfo = new ErrorInfo();
                    DEFAULT_INSTANCE = errorInfo;
                    GeneratedMessageLite.registerDefaultInstance(ErrorInfo.class, errorInfo);
                }

                private ErrorInfo() {
                }

                public static Parser<ErrorInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new ErrorInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<ErrorInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (ErrorInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface ErrorInfoOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                DebugEventInfo debugEventInfo = new DebugEventInfo();
                DEFAULT_INSTANCE = debugEventInfo;
                GeneratedMessageLite.registerDefaultInstance(DebugEventInfo.class, debugEventInfo);
            }

            public DebugEventInfo() {
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new DebugEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<DebugEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (DebugEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface DebugEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface DetailPageInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class DisplayAdEventInfo extends GeneratedMessageLite<DisplayAdEventInfo, DisplayAdEventInfo.Builder> implements DisplayAdEventInfoOrBuilder {

            private static final DisplayAdEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<DisplayAdEventInfo> PARSER;
            private int bitField0_;
            private int errorCode_;
            private int networkType_;
            private int renderResult_;
            private long responseLatencyMillis_;
            private int size_;
            private int unitPlatform_;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<DisplayAdEventInfo, DisplayAdEventInfo.Builder> implements DisplayAdEventInfoOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                private Builder() {
                    super(DisplayAdEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                public Builder setErrorCode(ErrorCode value) {
                    copyOnWrite();
                    ((DisplayAdEventInfo) this.instance).setErrorCode(value);
                    return this;
                }

                public Builder setNetworkType(DownloadEventInfo.NetworkType value) {
                    copyOnWrite();
                    ((DisplayAdEventInfo) this.instance).setNetworkType(value);
                    return this;
                }

                public Builder setRenderResult(RenderResult value) {
                    copyOnWrite();
                    ((DisplayAdEventInfo) this.instance).setRenderResult(value);
                    return this;
                }

                public Builder setResponseLatencyMillis(long value) {
                    copyOnWrite();
                    ((DisplayAdEventInfo) this.instance).setResponseLatencyMillis(value);
                    return this;
                }

                public Builder setSize(Size value) {
                    copyOnWrite();
                    ((DisplayAdEventInfo) this.instance).setSize(value);
                    return this;
                }

                public Builder setUnitPlatform(AdUnitPlatform value) {
                    copyOnWrite();
                    ((DisplayAdEventInfo) this.instance).setUnitPlatform(value);
                    return this;
                }
            }

            /* loaded from: classes2.dex */
            public enum ErrorCode implements Internal.EnumLite {
                UNKNOWN_ERROR_CODE(0),
                ERROR_CODE_INTERNAL_ERROR(1),
                ERROR_CODE_INVALID_REQUEST(2),
                ERROR_CODE_NETWORK_ERROR(3),
                ERROR_CODE_NO_FILL(4),
                NO_ERROR_CODE(5);
                
                private static final Internal.EnumLiteMap<ErrorCode> internalValueMap = new Internal.EnumLiteMap<ErrorCode>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.ErrorCode.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ErrorCode findValueByNumber(int number) {
                        return ErrorCode.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class ErrorCodeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new ErrorCodeVerifier();

                    private ErrorCodeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return ErrorCode.forNumber(number) != null;
                    }
                }

                ErrorCode(int value) {
                    this.value = value;
                }

                public static ErrorCode forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value != 4) {
                                        if (value != 5) {
                                            return null;
                                        }
                                        return NO_ERROR_CODE;
                                    }
                                    return ERROR_CODE_NO_FILL;
                                }
                                return ERROR_CODE_NETWORK_ERROR;
                            }
                            return ERROR_CODE_INVALID_REQUEST;
                        }
                        return ERROR_CODE_INTERNAL_ERROR;
                    }
                    return UNKNOWN_ERROR_CODE;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return ErrorCodeVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public enum Size implements Internal.EnumLite {
                UNKNOWN_SIZE(0),
                BANNER(1),
                MEDIUM_RECTANGLE(2),
                FULL_BANNER(3),
                LEADERBOARD(4);
                
                private static final Internal.EnumLiteMap<Size> internalValueMap = new Internal.EnumLiteMap<Size>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.Size.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public Size findValueByNumber(int number) {
                        return Size.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class SizeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new SizeVerifier();

                    private SizeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return Size.forNumber(number) != null;
                    }
                }

                Size(int value) {
                    this.value = value;
                }

                public static Size forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value != 4) {
                                        return null;
                                    }
                                    return LEADERBOARD;
                                }
                                return FULL_BANNER;
                            }
                            return MEDIUM_RECTANGLE;
                        }
                        return BANNER;
                    }
                    return UNKNOWN_SIZE;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return SizeVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            static {
                DisplayAdEventInfo displayAdEventInfo = new DisplayAdEventInfo();
                DEFAULT_INSTANCE = displayAdEventInfo;
                GeneratedMessageLite.registerDefaultInstance(DisplayAdEventInfo.class, displayAdEventInfo);
            }

            private DisplayAdEventInfo() {
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Parser<DisplayAdEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setErrorCode(ErrorCode value) {
                this.errorCode_ = value.getNumber();
                this.bitField0_ |= 8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNetworkType(DownloadEventInfo.NetworkType value) {
                this.networkType_ = value.getNumber();
                this.bitField0_ |= 32;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRenderResult(RenderResult value) {
                this.renderResult_ = value.getNumber();
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponseLatencyMillis(long value) {
                this.bitField0_ |= 16;
                this.responseLatencyMillis_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSize(Size value) {
                this.size_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setUnitPlatform(AdUnitPlatform value) {
                this.unitPlatform_ = value.getNumber();
                this.bitField0_ |= 2;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new DisplayAdEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\f\u0002\u0004\f\u0003\u0005\u0002\u0004\u0006\f\u0005", new Object[]{"bitField0_", "size_", Size.internalGetVerifier(), "unitPlatform_", AdUnitPlatform.internalGetVerifier(), "renderResult_", RenderResult.internalGetVerifier(), "errorCode_", ErrorCode.internalGetVerifier(), "responseLatencyMillis_", "networkType_", DownloadEventInfo.NetworkType.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<DisplayAdEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (DisplayAdEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface DisplayAdEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface DownloadEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class GcmEventInfo extends GeneratedMessageLite<GcmEventInfo, GcmEventInfo.Builder> implements GcmEventInfoOrBuilder {
            private static final GcmEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<GcmEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<GcmEventInfo, GcmEventInfo.Builder> implements GcmEventInfoOrBuilder {
                private Builder() {
                    super(GcmEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            /* loaded from: classes2.dex */
            public enum EventType implements Internal.EnumLite {
                UNKNOWN_EVENT(0),
                REGISTRATION(1),
                UNREGISTRATION(2);
                
                private static final Internal.EnumLiteMap<EventType> internalValueMap = new Internal.EnumLiteMap<EventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public EventType findValueByNumber(int number) {
                        return EventType.forNumber(number);
                    }
                };
                private final int value;

                EventType(int value) {
                    this.value = value;
                }

                public static EventType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                return null;
                            }
                            return UNREGISTRATION;
                        }
                        return REGISTRATION;
                    }
                    return UNKNOWN_EVENT;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public static final class OperationInfo extends GeneratedMessageLite<OperationInfo, OperationInfo.Builder> implements OperationInfoOrBuilder {

                private static final OperationInfo DEFAULT_INSTANCE;
                private static volatile Parser<OperationInfo> PARSER;
                private int bitField0_;
                private int gcmResult_;
                private int initiatingEvent_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<OperationInfo, OperationInfo.Builder> implements OperationInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(OperationInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setGcmResult(GcmResult value) {
                        copyOnWrite();
                        ((OperationInfo) this.instance).setGcmResult(value);
                        return this;
                    }

                    public Builder setInitiatingEvent(InitiatingEvent value) {
                        copyOnWrite();
                        ((OperationInfo) this.instance).setInitiatingEvent(value);
                        return this;
                    }
                }

                /* loaded from: classes2.dex */
                public enum GcmResult implements Internal.EnumLite {
                    UNKNOWN_GCM_RESULT(0),
                    SUCCESS(1),
                    FAILED_TO_GENERATE_INSTANCE_ID(2),
                    GCM_OPERATION_FAILED(3);
                    
                    private static final Internal.EnumLiteMap<GcmResult> internalValueMap = new Internal.EnumLiteMap<GcmResult>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.GcmResult.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public GcmResult findValueByNumber(int number) {
                            return GcmResult.forNumber(number);
                        }
                    };
                    private final int value;

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class GcmResultVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new GcmResultVerifier();

                        private GcmResultVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return GcmResult.forNumber(number) != null;
                        }
                    }

                    GcmResult(int value) {
                        this.value = value;
                    }

                    public static GcmResult forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value != 2) {
                                    if (value != 3) {
                                        return null;
                                    }
                                    return GCM_OPERATION_FAILED;
                                }
                                return FAILED_TO_GENERATE_INSTANCE_ID;
                            }
                            return SUCCESS;
                        }
                        return UNKNOWN_GCM_RESULT;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return GcmResultVerifier.INSTANCE;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }
                }

                /* loaded from: classes2.dex */
                public enum InitiatingEvent implements Internal.EnumLite {
                    UNKNOWN_EVENT(0),
                    APPLICATION_STARTED(1),
                    PACKAGE_REPLACED(2),
                    INSTANCE_ID_INVALIDATED(3),
                    ACCOUNT_SWITCHED(4);
                    
                    private static final Internal.EnumLiteMap<InitiatingEvent> internalValueMap = new Internal.EnumLiteMap<InitiatingEvent>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.InitiatingEvent.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public InitiatingEvent findValueByNumber(int number) {
                            return InitiatingEvent.forNumber(number);
                        }
                    };
                    private final int value;

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class InitiatingEventVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new InitiatingEventVerifier();

                        private InitiatingEventVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return InitiatingEvent.forNumber(number) != null;
                        }
                    }

                    InitiatingEvent(int value) {
                        this.value = value;
                    }

                    public static InitiatingEvent forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value != 2) {
                                    if (value != 3) {
                                        if (value != 4) {
                                            return null;
                                        }
                                        return ACCOUNT_SWITCHED;
                                    }
                                    return INSTANCE_ID_INVALIDATED;
                                }
                                return PACKAGE_REPLACED;
                            }
                            return APPLICATION_STARTED;
                        }
                        return UNKNOWN_EVENT;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return InitiatingEventVerifier.INSTANCE;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }
                }

                static {
                    OperationInfo operationInfo = new OperationInfo();
                    DEFAULT_INSTANCE = operationInfo;
                    GeneratedMessageLite.registerDefaultInstance(OperationInfo.class, operationInfo);
                }

                private OperationInfo() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<OperationInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setGcmResult(GcmResult value) {
                    this.gcmResult_ = value.getNumber();
                    this.bitField0_ |= 2;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setInitiatingEvent(InitiatingEvent value) {
                    this.initiatingEvent_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new OperationInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001", new Object[]{"bitField0_", "initiatingEvent_", InitiatingEvent.internalGetVerifier(), "gcmResult_", GcmResult.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<OperationInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (OperationInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface OperationInfoOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                GcmEventInfo gcmEventInfo = new GcmEventInfo();
                DEFAULT_INSTANCE = gcmEventInfo;
                GeneratedMessageLite.registerDefaultInstance(GcmEventInfo.class, gcmEventInfo);
            }

            public GcmEventInfo() {
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new GcmEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<GcmEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (GcmEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface GcmEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class GiftEventInfo extends GeneratedMessageLite<GiftEventInfo, GiftEventInfo.Builder> implements GiftEventInfoOrBuilder {

            private static final GiftEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<GiftEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<GiftEventInfo, GiftEventInfo.Builder> implements GiftEventInfoOrBuilder {
                private Builder() {
                    super(GiftEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            static {
                GiftEventInfo giftEventInfo = new GiftEventInfo();
                DEFAULT_INSTANCE = giftEventInfo;
                GeneratedMessageLite.registerDefaultInstance(GiftEventInfo.class, giftEventInfo);
            }

            private GiftEventInfo() {
            }

            public static Parser<GiftEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new GiftEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<GiftEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (GiftEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface GiftEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class InnerjamEventInfo extends GeneratedMessageLite<InnerjamEventInfo, InnerjamEventInfo.Builder> implements InnerjamEventInfoOrBuilder {
            private static final InnerjamEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<InnerjamEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<InnerjamEventInfo, InnerjamEventInfo.Builder> implements InnerjamEventInfoOrBuilder {
                private Builder() {
                    super(InnerjamEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            /* loaded from: classes2.dex */
            public enum InnerjamEventType implements Internal.EnumLite {
                UNKNOWN_INNERJAM_EVENT_TYPE(0),
                INNERJAM_IMPRESSION(1),
                INNERJAM_CLICK(2),
                INTERNAL_FEEDBACK(3),
                INNERJAM_DISMISS(4);
                
                private static final Internal.EnumLiteMap<InnerjamEventType> internalValueMap = new Internal.EnumLiteMap<InnerjamEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public InnerjamEventType findValueByNumber(int number) {
                        return InnerjamEventType.forNumber(number);
                    }
                };
                private final int value;

                InnerjamEventType(int value) {
                    this.value = value;
                }

                public static InnerjamEventType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value != 4) {
                                        return null;
                                    }
                                    return INNERJAM_DISMISS;
                                }
                                return INTERNAL_FEEDBACK;
                            }
                            return INNERJAM_CLICK;
                        }
                        return INNERJAM_IMPRESSION;
                    }
                    return UNKNOWN_INNERJAM_EVENT_TYPE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public static final class InternalFeedback extends GeneratedMessageLite<InternalFeedback, InternalFeedback.Builder> implements InternalFeedbackOrBuilder {

                private static final InternalFeedback DEFAULT_INSTANCE;
                private static volatile Parser<InternalFeedback> PARSER;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<InternalFeedback, InternalFeedback.Builder> implements InternalFeedbackOrBuilder {
                    private Builder() {
                        super(InternalFeedback.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }
                }

                static {
                    InternalFeedback internalFeedback = new InternalFeedback();
                    DEFAULT_INSTANCE = internalFeedback;
                    GeneratedMessageLite.registerDefaultInstance(InternalFeedback.class, internalFeedback);
                }

                private InternalFeedback() {
                }

                public static Parser<InternalFeedback> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new InternalFeedback();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<InternalFeedback> parser = PARSER;
                            if (parser == null) {
                                synchronized (InternalFeedback.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface InternalFeedbackOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                InnerjamEventInfo innerjamEventInfo = new InnerjamEventInfo();
                DEFAULT_INSTANCE = innerjamEventInfo;
                GeneratedMessageLite.registerDefaultInstance(InnerjamEventInfo.class, innerjamEventInfo);
            }

            public InnerjamEventInfo() {
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new InnerjamEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<InnerjamEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (InnerjamEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface InnerjamEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class InnerjamRequestTriggerInfo extends GeneratedMessageLite<InnerjamRequestTriggerInfo, InnerjamRequestTriggerInfo.Builder> implements InnerjamRequestTriggerInfoOrBuilder {

            private static final InnerjamRequestTriggerInfo DEFAULT_INSTANCE;
            private static volatile Parser<InnerjamRequestTriggerInfo> PARSER;
            private int bitField0_;
            private int bypassReason_;
            private int triggerResult_;
            private int triggerType_;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<InnerjamRequestTriggerInfo, InnerjamRequestTriggerInfo.Builder> implements InnerjamRequestTriggerInfoOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                private Builder() {
                    super(InnerjamRequestTriggerInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                public Builder setBypassReason(BypassReason value) {
                    copyOnWrite();
                    ((InnerjamRequestTriggerInfo) this.instance).setBypassReason(value);
                    return this;
                }

                public Builder setTriggerResult(TriggerResult value) {
                    copyOnWrite();
                    ((InnerjamRequestTriggerInfo) this.instance).setTriggerResult(value);
                    return this;
                }

                public Builder setTriggerType(TriggerType value) {
                    copyOnWrite();
                    ((InnerjamRequestTriggerInfo) this.instance).setTriggerType(value);
                    return this;
                }
            }

            /* loaded from: classes2.dex */
            public enum BypassReason implements Internal.EnumLite {
                UNKNOWN_BYPASS_REASON(0),
                TTL_NOT_EXPIRED(1),
                TRIGGER_THROTTLED(2),
                EXPIRED_DATA_ALLOWED(3);
                
                private static final Internal.EnumLiteMap<BypassReason> internalValueMap = new Internal.EnumLiteMap<BypassReason>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.BypassReason.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public BypassReason findValueByNumber(int number) {
                        return BypassReason.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class BypassReasonVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new BypassReasonVerifier();

                    private BypassReasonVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return BypassReason.forNumber(number) != null;
                    }
                }

                BypassReason(int value) {
                    this.value = value;
                }

                public static BypassReason forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    return null;
                                }
                                return EXPIRED_DATA_ALLOWED;
                            }
                            return TRIGGER_THROTTLED;
                        }
                        return TTL_NOT_EXPIRED;
                    }
                    return UNKNOWN_BYPASS_REASON;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return BypassReasonVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public enum TriggerResult implements Internal.EnumLite {
                UNKNOWN_RESULT(0),
                TRIGGER_BYPASSED(1),
                ERROR(2),
                NO_NEW_CONTENT(3),
                NEW_CONTENT_RECEIVED(4);
                
                private static final Internal.EnumLiteMap<TriggerResult> internalValueMap = new Internal.EnumLiteMap<TriggerResult>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerResult.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public TriggerResult findValueByNumber(int number) {
                        return TriggerResult.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class TriggerResultVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new TriggerResultVerifier();

                    private TriggerResultVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return TriggerResult.forNumber(number) != null;
                    }
                }

                TriggerResult(int value) {
                    this.value = value;
                }

                public static TriggerResult forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value != 4) {
                                        return null;
                                    }
                                    return NEW_CONTENT_RECEIVED;
                                }
                                return NO_NEW_CONTENT;
                            }
                            return ERROR;
                        }
                        return TRIGGER_BYPASSED;
                    }
                    return UNKNOWN_RESULT;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return TriggerResultVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public enum TriggerType implements Internal.EnumLite {
                UNKNOWN_TRIGGER_TYPE(0),
                PREFLIGHT_REQUEST(1),
                PAGE_VIEW(2),
                PERIODIC_POLL(3),
                IOS_BACKGROUND_FETCH(4),
                CONTEXT_FENCE(5),
                USER_REFRESH(6),
                INVALIDATION_TICKLE(7),
                AUTO_RELOAD_CONTENT_INVALIDATED(8),
                AUTO_RELOAD_EXPIRED_DATA_DETECTED(9),
                AUTO_RELOAD_EXPIRED_DATA_AUTOMATICALLY_REPLACED(10),
                USER_CLICKED_SHOW_LATEST(11);
                
                private static final Internal.EnumLiteMap<TriggerType> internalValueMap = new Internal.EnumLiteMap<TriggerType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public TriggerType findValueByNumber(int number) {
                        return TriggerType.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class TriggerTypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new TriggerTypeVerifier();

                    private TriggerTypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return TriggerType.forNumber(number) != null;
                    }
                }

                TriggerType(int value) {
                    this.value = value;
                }

                public static TriggerType forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_TRIGGER_TYPE;
                        case 1:
                            return PREFLIGHT_REQUEST;
                        case 2:
                            return PAGE_VIEW;
                        case 3:
                            return PERIODIC_POLL;
                        case 4:
                            return IOS_BACKGROUND_FETCH;
                        case 5:
                            return CONTEXT_FENCE;
                        case 6:
                            return USER_REFRESH;
                        case 7:
                            return INVALIDATION_TICKLE;
                        case 8:
                            return AUTO_RELOAD_CONTENT_INVALIDATED;
                        case 9:
                            return AUTO_RELOAD_EXPIRED_DATA_DETECTED;
                        case 10:
                            return AUTO_RELOAD_EXPIRED_DATA_AUTOMATICALLY_REPLACED;
                        case 11:
                            return USER_CLICKED_SHOW_LATEST;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return TriggerTypeVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            static {
                InnerjamRequestTriggerInfo innerjamRequestTriggerInfo = new InnerjamRequestTriggerInfo();
                DEFAULT_INSTANCE = innerjamRequestTriggerInfo;
                GeneratedMessageLite.registerDefaultInstance(InnerjamRequestTriggerInfo.class, innerjamRequestTriggerInfo);
            }

            private InnerjamRequestTriggerInfo() {
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Parser<InnerjamRequestTriggerInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setBypassReason(BypassReason value) {
                this.bypassReason_ = value.getNumber();
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTriggerResult(TriggerResult value) {
                this.triggerResult_ = value.getNumber();
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTriggerType(TriggerType value) {
                this.triggerType_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new InnerjamRequestTriggerInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\f\u0002", new Object[]{"bitField0_", "triggerType_", TriggerType.internalGetVerifier(), "triggerResult_", TriggerResult.internalGetVerifier(), "bypassReason_", BypassReason.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<InnerjamRequestTriggerInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (InnerjamRequestTriggerInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface InnerjamRequestTriggerInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface IntentOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class LatencyEventInfo extends GeneratedMessageLite<LatencyEventInfo, LatencyEventInfo.Builder> implements LatencyEventInfoOrBuilder {
            private static final LatencyEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<LatencyEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class AndroidAdaptiveHomeLauncherStartupLatency extends GeneratedMessageLite<AndroidAdaptiveHomeLauncherStartupLatency, AndroidAdaptiveHomeLauncherStartupLatency.Builder> implements AndroidAdaptiveHomeLauncherStartupLatencyOrBuilder {
                private static final AndroidAdaptiveHomeLauncherStartupLatency DEFAULT_INSTANCE;
                private static volatile Parser<AndroidAdaptiveHomeLauncherStartupLatency> PARSER;
                private int bitField0_;
                private Timestamps timestamps_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<AndroidAdaptiveHomeLauncherStartupLatency, AndroidAdaptiveHomeLauncherStartupLatency.Builder> implements AndroidAdaptiveHomeLauncherStartupLatencyOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(AndroidAdaptiveHomeLauncherStartupLatency.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setTimestamps(Timestamps.Builder builderForValue) {
                        copyOnWrite();
                        ((AndroidAdaptiveHomeLauncherStartupLatency) this.instance).setTimestamps(builderForValue.build());
                        return this;
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Timestamps extends GeneratedMessageLite<Timestamps, Timestamps.Builder> implements TimestampsOrBuilder {

                    private static final Timestamps DEFAULT_INSTANCE;
                    private static volatile Parser<Timestamps> PARSER;
                    private long adaptiveHomeOnCreateViewBeginMillis_;
                    private long adaptiveHomeOnResumeEndMillis_;
                    private long adaptiveHomeRenderedMillis_;
                    private int bitField0_;
                    private long homeActivityOnCreateBeginMillis_;
                    private long homeActivityOnResumeEndMillis_;
                    private long musicApplicationOnCreateBeginMillis_;
                    private long musicApplicationOnCreateEndMillis_;

                    /* loaded from: classes2.dex */
                    public static final class Builder extends GeneratedMessageLite.Builder<Timestamps, Timestamps.Builder> implements TimestampsOrBuilder {
                        public com.google.protobuf.GeneratedMessageLite instance;

                        private Builder() {
                            super(Timestamps.DEFAULT_INSTANCE);
                        }

                        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                            this();
                        }

                        public Builder setAdaptiveHomeOnCreateViewBeginMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setAdaptiveHomeOnCreateViewBeginMillis(value);
                            return this;
                        }

                        public Builder setAdaptiveHomeOnResumeEndMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setAdaptiveHomeOnResumeEndMillis(value);
                            return this;
                        }

                        public Builder setAdaptiveHomeRenderedMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setAdaptiveHomeRenderedMillis(value);
                            return this;
                        }

                        public Builder setHomeActivityOnCreateBeginMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setHomeActivityOnCreateBeginMillis(value);
                            return this;
                        }

                        public Builder setHomeActivityOnResumeEndMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setHomeActivityOnResumeEndMillis(value);
                            return this;
                        }

                        public Builder setMusicApplicationOnCreateBeginMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setMusicApplicationOnCreateBeginMillis(value);
                            return this;
                        }

                        public Builder setMusicApplicationOnCreateEndMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setMusicApplicationOnCreateEndMillis(value);
                            return this;
                        }
                    }

                    static {
                        Timestamps timestamps = new Timestamps();
                        DEFAULT_INSTANCE = timestamps;
                        GeneratedMessageLite.registerDefaultInstance(Timestamps.class, timestamps);
                    }

                    private Timestamps() {
                    }

                    public static Builder newBuilder() {
                        return DEFAULT_INSTANCE.createBuilder();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setAdaptiveHomeOnCreateViewBeginMillis(long value) {
                        this.bitField0_ |= 16;
                        this.adaptiveHomeOnCreateViewBeginMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setAdaptiveHomeOnResumeEndMillis(long value) {
                        this.bitField0_ |= 32;
                        this.adaptiveHomeOnResumeEndMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setAdaptiveHomeRenderedMillis(long value) {
                        this.bitField0_ |= 64;
                        this.adaptiveHomeRenderedMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setHomeActivityOnCreateBeginMillis(long value) {
                        this.bitField0_ |= 4;
                        this.homeActivityOnCreateBeginMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setHomeActivityOnResumeEndMillis(long value) {
                        this.bitField0_ |= 8;
                        this.homeActivityOnResumeEndMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setMusicApplicationOnCreateBeginMillis(long value) {
                        this.bitField0_ |= 1;
                        this.musicApplicationOnCreateBeginMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setMusicApplicationOnCreateEndMillis(long value) {
                        this.bitField0_ |= 2;
                        this.musicApplicationOnCreateEndMillis_ = value;
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                            case 1:
                                return new Timestamps();
                            case 2:
                                return new Builder(null);
                            case 3:
                                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0002\u0000\u0002\u0002\u0001\u0003\u0002\u0002\u0004\u0002\u0003\u0005\u0002\u0004\u0006\u0002\u0005\u0007\u0002\u0006", new Object[]{"bitField0_", "musicApplicationOnCreateBeginMillis_", "musicApplicationOnCreateEndMillis_", "homeActivityOnCreateBeginMillis_", "homeActivityOnResumeEndMillis_", "adaptiveHomeOnCreateViewBeginMillis_", "adaptiveHomeOnResumeEndMillis_", "adaptiveHomeRenderedMillis_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<Timestamps> parser = PARSER;
                                if (parser == null) {
                                    synchronized (Timestamps.class) {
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
                }

                /* loaded from: classes2.dex */
                public interface TimestampsOrBuilder extends MessageLiteOrBuilder {
                }

                static {
                    AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency = new AndroidAdaptiveHomeLauncherStartupLatency();
                    DEFAULT_INSTANCE = androidAdaptiveHomeLauncherStartupLatency;
                    GeneratedMessageLite.registerDefaultInstance(AndroidAdaptiveHomeLauncherStartupLatency.class, androidAdaptiveHomeLauncherStartupLatency);
                }

                private AndroidAdaptiveHomeLauncherStartupLatency() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<AndroidAdaptiveHomeLauncherStartupLatency> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setTimestamps(Timestamps value) {
                    value.getClass();
                    this.timestamps_ = value;
                    this.bitField0_ |= 1;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new AndroidAdaptiveHomeLauncherStartupLatency();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t\u0000", new Object[]{"bitField0_", "timestamps_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<AndroidAdaptiveHomeLauncherStartupLatency> parser = PARSER;
                            if (parser == null) {
                                synchronized (AndroidAdaptiveHomeLauncherStartupLatency.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface AndroidAdaptiveHomeLauncherStartupLatencyOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public static final class AndroidListenNowLauncherStartupLatency extends GeneratedMessageLite<AndroidListenNowLauncherStartupLatency, AndroidListenNowLauncherStartupLatency.Builder> implements AndroidListenNowLauncherStartupLatencyOrBuilder {
                private static final AndroidListenNowLauncherStartupLatency DEFAULT_INSTANCE;
                private static volatile Parser<AndroidListenNowLauncherStartupLatency> PARSER;
                private int bitField0_;
                private Timestamps timestamps_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<AndroidListenNowLauncherStartupLatency, AndroidListenNowLauncherStartupLatency.Builder> implements AndroidListenNowLauncherStartupLatencyOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(AndroidListenNowLauncherStartupLatency.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setTimestamps(Timestamps.Builder builderForValue) {
                        copyOnWrite();
                        ((AndroidListenNowLauncherStartupLatency) this.instance).setTimestamps(builderForValue.build());
                        return this;
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Timestamps extends GeneratedMessageLite<Timestamps, Timestamps.Builder> implements TimestampsOrBuilder {

                    private static final Timestamps DEFAULT_INSTANCE;
                    private static volatile Parser<Timestamps> PARSER;
                    private int bitField0_;
                    private long homeActivityOnCreateBeginMillis_;
                    private long homeActivityOnResumeEndMillis_;
                    private long materialMainstageOnCreateViewBeginMillis_;
                    private long materialMainstageOnResumeEndMillis_;
                    private long materialMainstageSituationsRenderedMillis_;
                    private long musicApplicationOnCreateBeginMillis_;
                    private long musicApplicationOnCreateEndMillis_;

                    /* loaded from: classes2.dex */
                    public static final class Builder extends GeneratedMessageLite.Builder<Timestamps, Timestamps.Builder> implements TimestampsOrBuilder {
                        public com.google.protobuf.GeneratedMessageLite instance;

                        private Builder() {
                            super(Timestamps.DEFAULT_INSTANCE);
                        }

                        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                            this();
                        }

                        public Builder setHomeActivityOnCreateBeginMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setHomeActivityOnCreateBeginMillis(value);
                            return this;
                        }

                        public Builder setHomeActivityOnResumeEndMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setHomeActivityOnResumeEndMillis(value);
                            return this;
                        }

                        public Builder setMaterialMainstageOnCreateViewBeginMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setMaterialMainstageOnCreateViewBeginMillis(value);
                            return this;
                        }

                        public Builder setMaterialMainstageOnResumeEndMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setMaterialMainstageOnResumeEndMillis(value);
                            return this;
                        }

                        public Builder setMaterialMainstageSituationsRenderedMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setMaterialMainstageSituationsRenderedMillis(value);
                            return this;
                        }

                        public Builder setMusicApplicationOnCreateBeginMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setMusicApplicationOnCreateBeginMillis(value);
                            return this;
                        }

                        public Builder setMusicApplicationOnCreateEndMillis(long value) {
                            copyOnWrite();
                            ((Timestamps) this.instance).setMusicApplicationOnCreateEndMillis(value);
                            return this;
                        }
                    }

                    static {
                        Timestamps timestamps = new Timestamps();
                        DEFAULT_INSTANCE = timestamps;
                        GeneratedMessageLite.registerDefaultInstance(Timestamps.class, timestamps);
                    }

                    private Timestamps() {
                    }

                    public static Builder newBuilder() {
                        return DEFAULT_INSTANCE.createBuilder();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setHomeActivityOnCreateBeginMillis(long value) {
                        this.bitField0_ |= 4;
                        this.homeActivityOnCreateBeginMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setHomeActivityOnResumeEndMillis(long value) {
                        this.bitField0_ |= 8;
                        this.homeActivityOnResumeEndMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setMaterialMainstageOnCreateViewBeginMillis(long value) {
                        this.bitField0_ |= 16;
                        this.materialMainstageOnCreateViewBeginMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setMaterialMainstageOnResumeEndMillis(long value) {
                        this.bitField0_ |= 32;
                        this.materialMainstageOnResumeEndMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setMaterialMainstageSituationsRenderedMillis(long value) {
                        this.bitField0_ |= 64;
                        this.materialMainstageSituationsRenderedMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setMusicApplicationOnCreateBeginMillis(long value) {
                        this.bitField0_ |= 1;
                        this.musicApplicationOnCreateBeginMillis_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setMusicApplicationOnCreateEndMillis(long value) {
                        this.bitField0_ |= 2;
                        this.musicApplicationOnCreateEndMillis_ = value;
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                            case 1:
                                return new Timestamps();
                            case 2:
                                return new Builder(null);
                            case 3:
                                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0002\u0000\u0002\u0002\u0001\u0003\u0002\u0002\u0004\u0002\u0003\u0005\u0002\u0004\u0006\u0002\u0005\u0007\u0002\u0006", new Object[]{"bitField0_", "musicApplicationOnCreateBeginMillis_", "musicApplicationOnCreateEndMillis_", "homeActivityOnCreateBeginMillis_", "homeActivityOnResumeEndMillis_", "materialMainstageOnCreateViewBeginMillis_", "materialMainstageOnResumeEndMillis_", "materialMainstageSituationsRenderedMillis_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<Timestamps> parser = PARSER;
                                if (parser == null) {
                                    synchronized (Timestamps.class) {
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
                }

                /* loaded from: classes2.dex */
                public interface TimestampsOrBuilder extends MessageLiteOrBuilder {
                }

                static {
                    AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency = new AndroidListenNowLauncherStartupLatency();
                    DEFAULT_INSTANCE = androidListenNowLauncherStartupLatency;
                    GeneratedMessageLite.registerDefaultInstance(AndroidListenNowLauncherStartupLatency.class, androidListenNowLauncherStartupLatency);
                }

                private AndroidListenNowLauncherStartupLatency() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<AndroidListenNowLauncherStartupLatency> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setTimestamps(Timestamps value) {
                    value.getClass();
                    this.timestamps_ = value;
                    this.bitField0_ |= 1;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new AndroidListenNowLauncherStartupLatency();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t\u0000", new Object[]{"bitField0_", "timestamps_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<AndroidListenNowLauncherStartupLatency> parser = PARSER;
                            if (parser == null) {
                                synchronized (AndroidListenNowLauncherStartupLatency.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface AndroidListenNowLauncherStartupLatencyOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public static final class AudioAdSessionLatency extends GeneratedMessageLite<AudioAdSessionLatency, AudioAdSessionLatency.Builder> implements AudioAdSessionLatencyOrBuilder {
                private static final AudioAdSessionLatency DEFAULT_INSTANCE;
                private static volatile Parser<AudioAdSessionLatency> PARSER;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<AudioAdSessionLatency, AudioAdSessionLatency.Builder> implements AudioAdSessionLatencyOrBuilder {
                    private Builder() {
                        super(AudioAdSessionLatency.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Context extends GeneratedMessageLite<Context, Context.Builder> implements ContextOrBuilder {

                    private static final Context DEFAULT_INSTANCE;
                    private static volatile Parser<Context> PARSER;

                    /* loaded from: classes2.dex */
                    public enum AndroidMusicPlaybackMode implements Internal.EnumLite {
                        V1(0),
                        V2_MEDIA_PLAYER_CONTROLLER(1),
                        V2_EXO_PLAYER_CONTROLLER(2);
                        
                        private static final Internal.EnumLiteMap<AndroidMusicPlaybackMode> internalValueMap = new Internal.EnumLiteMap<AndroidMusicPlaybackMode>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AudioAdSessionLatency.Context.AndroidMusicPlaybackMode.1
                            @Override // com.google.protobuf.Internal.EnumLiteMap
                            public AndroidMusicPlaybackMode findValueByNumber(int number) {
                                return AndroidMusicPlaybackMode.forNumber(number);
                            }
                        };
                        private final int value;

                        AndroidMusicPlaybackMode(int value) {
                            this.value = value;
                        }

                        public static AndroidMusicPlaybackMode forNumber(int value) {
                            if (value != 0) {
                                if (value != 1) {
                                    if (value != 2) {
                                        return null;
                                    }
                                    return V2_EXO_PLAYER_CONTROLLER;
                                }
                                return V2_MEDIA_PLAYER_CONTROLLER;
                            }
                            return V1;
                        }

                        @Override // com.google.protobuf.Internal.EnumLite
                        public final int getNumber() {
                            return this.value;
                        }

                        @Override // java.lang.Enum
                        public String toString() {
                            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                        }
                    }

                    /* loaded from: classes2.dex */
                    public static final class Builder extends GeneratedMessageLite.Builder<Context, Context.Builder> implements ContextOrBuilder {
                        private Builder() {
                            super(Context.DEFAULT_INSTANCE);
                        }

                        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                            this();
                        }
                    }

                    static {
                        Context context = new Context();
                        DEFAULT_INSTANCE = context;
                        GeneratedMessageLite.registerDefaultInstance(Context.class, context);
                    }

                    private Context() {
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                            case 1:
                                return new Context();
                            case 2:
                                return new Builder(null);
                            case 3:
                                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<Context> parser = PARSER;
                                if (parser == null) {
                                    synchronized (Context.class) {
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
                }

                /* loaded from: classes2.dex */
                public interface ContextOrBuilder extends MessageLiteOrBuilder {
                }

                static {
                    AudioAdSessionLatency audioAdSessionLatency = new AudioAdSessionLatency();
                    DEFAULT_INSTANCE = audioAdSessionLatency;
                    GeneratedMessageLite.registerDefaultInstance(AudioAdSessionLatency.class, audioAdSessionLatency);
                }

                public AudioAdSessionLatency() {
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new AudioAdSessionLatency();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<AudioAdSessionLatency> parser = PARSER;
                            if (parser == null) {
                                synchronized (AudioAdSessionLatency.class) {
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
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Timestamps extends ExtendableMessageNano<Timestamps> {
                    public java.lang.Long adEndMillis;

                    public java.lang.Long adStartMillis;

                    public java.lang.Long playbackControlAcquireMillis;

                    public java.lang.Long playbackControlReleaseMillis;

                    public int cachedSize;

                    public java.lang.Long nextTrackPrepareBeginMillis;

                    public java.lang.Long nextTrackStartMillis;

                    public java.lang.Long previousTrackEndMillis;

                    public Timestamps clear() {
                        return this;
                    }

                    @Override
                    public Timestamps mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                    }
            }

            /* loaded from: classes2.dex */
            public interface AudioAdSessionLatencyOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<LatencyEventInfo, LatencyEventInfo.Builder> implements LatencyEventInfoOrBuilder {
                private Builder() {
                    super(LatencyEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            /* loaded from: classes2.dex */
            public enum LatencyEventType implements Internal.EnumLite {
                UNKNOWN_LATENCY_EVENT_TYPE(0),
                ANDROID_LISTEN_NOW_LAUNCHER_STARTUP(1),
                AUDIO_AD_SESSION(2),
                ANDROID_ADAPTIVE_HOME_LAUNCHER_STARTUP(3),
                WEB_APP_START(4);
                
                private static final Internal.EnumLiteMap<LatencyEventType> internalValueMap = new Internal.EnumLiteMap<LatencyEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public LatencyEventType findValueByNumber(int number) {
                        return LatencyEventType.forNumber(number);
                    }
                };
                private final int value;

                LatencyEventType(int value) {
                    this.value = value;
                }

                public static LatencyEventType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value != 4) {
                                        return null;
                                    }
                                    return WEB_APP_START;
                                }
                                return ANDROID_ADAPTIVE_HOME_LAUNCHER_STARTUP;
                            }
                            return AUDIO_AD_SESSION;
                        }
                        return ANDROID_LISTEN_NOW_LAUNCHER_STARTUP;
                    }
                    return UNKNOWN_LATENCY_EVENT_TYPE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public static final class WebAppStartLatency extends GeneratedMessageLite<WebAppStartLatency, WebAppStartLatency.Builder> implements WebAppStartLatencyOrBuilder {

                private static final WebAppStartLatency DEFAULT_INSTANCE;
                private static volatile Parser<WebAppStartLatency> PARSER;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<WebAppStartLatency, WebAppStartLatency.Builder> implements WebAppStartLatencyOrBuilder {
                    private Builder() {
                        super(WebAppStartLatency.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }
                }

                static {
                    WebAppStartLatency webAppStartLatency = new WebAppStartLatency();
                    DEFAULT_INSTANCE = webAppStartLatency;
                    GeneratedMessageLite.registerDefaultInstance(WebAppStartLatency.class, webAppStartLatency);
                }

                private WebAppStartLatency() {
                }

                public static Parser<WebAppStartLatency> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new WebAppStartLatency();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<WebAppStartLatency> parser = PARSER;
                            if (parser == null) {
                                synchronized (WebAppStartLatency.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface WebAppStartLatencyOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                LatencyEventInfo latencyEventInfo = new LatencyEventInfo();
                DEFAULT_INSTANCE = latencyEventInfo;
                GeneratedMessageLite.registerDefaultInstance(LatencyEventInfo.class, latencyEventInfo);
            }

            public LatencyEventInfo() {
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new LatencyEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<LatencyEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (LatencyEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface LatencyEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class MediaStoreMismatchRecoveryEventInfo extends GeneratedMessageLite<MediaStoreMismatchRecoveryEventInfo, MediaStoreMismatchRecoveryEventInfo.Builder> implements MediaStoreMismatchRecoveryEventInfoOrBuilder {

            private static final MediaStoreMismatchRecoveryEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<MediaStoreMismatchRecoveryEventInfo> PARSER;
            private int bitField0_;
            private int result_;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<MediaStoreMismatchRecoveryEventInfo, MediaStoreMismatchRecoveryEventInfo.Builder> implements MediaStoreMismatchRecoveryEventInfoOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                private Builder() {
                    super(MediaStoreMismatchRecoveryEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                public Builder setResult(RecoveryResult value) {
                    copyOnWrite();
                    ((MediaStoreMismatchRecoveryEventInfo) this.instance).setResult(value);
                    return this;
                }
            }

            /* loaded from: classes2.dex */
            public enum RecoveryResult implements Internal.EnumLite {
                UNKNOWN_RESULT(0),
                SUCCESSFUL(1),
                FAIL_IMPORTED_LESS_THAN_AVAILABLE(2);
                
                private static final Internal.EnumLiteMap<RecoveryResult> internalValueMap = new Internal.EnumLiteMap<RecoveryResult>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MediaStoreMismatchRecoveryEventInfo.RecoveryResult.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public RecoveryResult findValueByNumber(int number) {
                        return RecoveryResult.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class RecoveryResultVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new RecoveryResultVerifier();

                    private RecoveryResultVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return RecoveryResult.forNumber(number) != null;
                    }
                }

                RecoveryResult(int value) {
                    this.value = value;
                }

                public static RecoveryResult forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                return null;
                            }
                            return FAIL_IMPORTED_LESS_THAN_AVAILABLE;
                        }
                        return SUCCESSFUL;
                    }
                    return UNKNOWN_RESULT;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return RecoveryResultVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            static {
                MediaStoreMismatchRecoveryEventInfo mediaStoreMismatchRecoveryEventInfo = new MediaStoreMismatchRecoveryEventInfo();
                DEFAULT_INSTANCE = mediaStoreMismatchRecoveryEventInfo;
                GeneratedMessageLite.registerDefaultInstance(MediaStoreMismatchRecoveryEventInfo.class, mediaStoreMismatchRecoveryEventInfo);
            }

            private MediaStoreMismatchRecoveryEventInfo() {
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Parser<MediaStoreMismatchRecoveryEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResult(RecoveryResult value) {
                this.result_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new MediaStoreMismatchRecoveryEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002\f\u0000", new Object[]{"bitField0_", "result_", RecoveryResult.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<MediaStoreMismatchRecoveryEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (MediaStoreMismatchRecoveryEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface MediaStoreMismatchRecoveryEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class MemorySnapshotInfo extends GeneratedMessageLite<MemorySnapshotInfo, MemorySnapshotInfo.Builder> implements MemorySnapshotInfoOrBuilder {

            private static final MemorySnapshotInfo DEFAULT_INSTANCE;
            private static volatile Parser<MemorySnapshotInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<MemorySnapshotInfo, MemorySnapshotInfo.Builder> implements MemorySnapshotInfoOrBuilder {
                private Builder() {
                    super(MemorySnapshotInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            static {
                MemorySnapshotInfo memorySnapshotInfo = new MemorySnapshotInfo();
                DEFAULT_INSTANCE = memorySnapshotInfo;
                GeneratedMessageLite.registerDefaultInstance(MemorySnapshotInfo.class, memorySnapshotInfo);
            }

            private MemorySnapshotInfo() {
            }

            public static Parser<MemorySnapshotInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new MemorySnapshotInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<MemorySnapshotInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (MemorySnapshotInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface MemorySnapshotInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface NavigationEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class NotificationEventInfo extends GeneratedMessageLite<NotificationEventInfo, NotificationEventInfo.Builder> implements NotificationEventInfoOrBuilder {
            private static final NotificationEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<NotificationEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<NotificationEventInfo, NotificationEventInfo.Builder> implements NotificationEventInfoOrBuilder {
                private Builder() {
                    super(NotificationEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            /* loaded from: classes2.dex */
            public static final class ClickedInfo extends GeneratedMessageLite<ClickedInfo, ClickedInfo.Builder> implements ClickedInfoOrBuilder {
                private static final ClickedInfo DEFAULT_INSTANCE;
                private static volatile Parser<ClickedInfo> PARSER;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<ClickedInfo, ClickedInfo.Builder> implements ClickedInfoOrBuilder {
                    private Builder() {
                        super(ClickedInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }
                }

                /* loaded from: classes2.dex */
                public static final class ClickAction extends GeneratedMessageLite<ClickAction, ClickAction.Builder> implements ClickActionOrBuilder {

                    private static final ClickAction DEFAULT_INSTANCE;
                    private static volatile Parser<ClickAction> PARSER;
                    private int bitField0_;
                    private ClickActionDetails clickActionDetails_;
                    private int clickActionType_;

                    /* loaded from: classes2.dex */
                    public static final class Builder extends GeneratedMessageLite.Builder<ClickAction, ClickAction.Builder> implements ClickActionOrBuilder {
                        public com.google.protobuf.GeneratedMessageLite instance;

                        private Builder() {
                            super(ClickAction.DEFAULT_INSTANCE);
                        }

                        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                            this();
                        }

                        public Builder setClickActionDetails(ClickActionDetails.Builder builderForValue) {
                            copyOnWrite();
                            ((ClickAction) this.instance).setClickActionDetails(builderForValue.build());
                            return this;
                        }

                        public Builder setClickActionType(ClickActionType value) {
                            copyOnWrite();
                            ((ClickAction) this.instance).setClickActionType(value);
                            return this;
                        }
                    }

                    /* loaded from: classes2.dex */
                    public enum ClickActionType implements Internal.EnumLite {
                        UNKNOWN_ACTION(0),
                        LINK(1),
                        EXTERNAL_LINK(2);
                        
                        private static final Internal.EnumLiteMap<ClickActionType> internalValueMap = new Internal.EnumLiteMap<ClickActionType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction.ClickActionType.1
                            @Override // com.google.protobuf.Internal.EnumLiteMap
                            public ClickActionType findValueByNumber(int number) {
                                return ClickActionType.forNumber(number);
                            }
                        };
                        private final int value;

                        /* JADX INFO: Access modifiers changed from: private */
                        /* loaded from: classes2.dex */
                        public static final class ClickActionTypeVerifier implements Internal.EnumVerifier {

                            static final Internal.EnumVerifier INSTANCE = new ClickActionTypeVerifier();

                            private ClickActionTypeVerifier() {
                            }

                            @Override // com.google.protobuf.Internal.EnumVerifier
                            public boolean isInRange(int number) {
                                return ClickActionType.forNumber(number) != null;
                            }
                        }

                        ClickActionType(int value) {
                            this.value = value;
                        }

                        public static ClickActionType forNumber(int value) {
                            if (value != 0) {
                                if (value != 1) {
                                    if (value != 2) {
                                        return null;
                                    }
                                    return EXTERNAL_LINK;
                                }
                                return LINK;
                            }
                            return UNKNOWN_ACTION;
                        }

                        public static Internal.EnumVerifier internalGetVerifier() {
                            return ClickActionTypeVerifier.INSTANCE;
                        }

                        @Override // com.google.protobuf.Internal.EnumLite
                        public final int getNumber() {
                            return this.value;
                        }

                        @Override // java.lang.Enum
                        public String toString() {
                            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                        }
                    }

                    static {
                        ClickAction clickAction = new ClickAction();
                        DEFAULT_INSTANCE = clickAction;
                        GeneratedMessageLite.registerDefaultInstance(ClickAction.class, clickAction);
                    }

                    private ClickAction() {
                    }

                    public static Builder newBuilder() {
                        return DEFAULT_INSTANCE.createBuilder();
                    }

                    public static Parser<ClickAction> parser() {
                        return DEFAULT_INSTANCE.getParserForType();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setClickActionDetails(ClickActionDetails value) {
                        value.getClass();
                        this.clickActionDetails_ = value;
                        this.bitField0_ |= 2;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setClickActionType(ClickActionType value) {
                        this.clickActionType_ = value.getNumber();
                        this.bitField0_ |= 1;
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                            case 1:
                                return new ClickAction();
                            case 2:
                                return new Builder(null);
                            case 3:
                                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\t\u0001", new Object[]{"bitField0_", "clickActionType_", ClickActionType.internalGetVerifier(), "clickActionDetails_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<ClickAction> parser = PARSER;
                                if (parser == null) {
                                    synchronized (ClickAction.class) {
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
                }

                /* loaded from: classes2.dex */
                public static final class ClickActionDetails extends GeneratedMessageLite<ClickActionDetails, ClickActionDetails.Builder> implements ClickActionDetailsOrBuilder {

                    private static final ClickActionDetails DEFAULT_INSTANCE;
                    private static volatile Parser<ClickActionDetails> PARSER;
                    private int actionDetailCase_;
                    private Object actionDetail_;
                    private int bitField0_;

                    /* loaded from: classes2.dex */
                    public static final class Builder extends GeneratedMessageLite.Builder<ClickActionDetails, ClickActionDetails.Builder> implements ClickActionDetailsOrBuilder {
                        public com.google.protobuf.GeneratedMessageLite instance;

                        private Builder() {
                            super(ClickActionDetails.DEFAULT_INSTANCE);
                        }

                        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                            this();
                        }

                        public Builder setLinkUrl(String value) {
                            copyOnWrite();
                            ((ClickActionDetails) this.instance).setLinkUrl(value);
                            return this;
                        }
                    }

                    static {
                        ClickActionDetails clickActionDetails = new ClickActionDetails();
                        DEFAULT_INSTANCE = clickActionDetails;
                        GeneratedMessageLite.registerDefaultInstance(ClickActionDetails.class, clickActionDetails);
                    }

                    private ClickActionDetails() {
                    }

                    public static Builder newBuilder() {
                        return DEFAULT_INSTANCE.createBuilder();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setLinkUrl(String value) {
                        value.getClass();
                        this.actionDetailCase_ = 1;
                        this.actionDetail_ = value;
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                            case 1:
                                return new ClickActionDetails();
                            case 2:
                                return new Builder(null);
                            case 3:
                                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001;\u0000", new Object[]{"actionDetail_", "actionDetailCase_", "bitField0_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<ClickActionDetails> parser = PARSER;
                                if (parser == null) {
                                    synchronized (ClickActionDetails.class) {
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
                }

                /* loaded from: classes2.dex */
                public interface ClickActionDetailsOrBuilder extends MessageLiteOrBuilder {
                }

                /* loaded from: classes2.dex */
                public interface ClickActionOrBuilder extends MessageLiteOrBuilder {
                }

                static {
                    ClickedInfo clickedInfo = new ClickedInfo();
                    DEFAULT_INSTANCE = clickedInfo;
                    GeneratedMessageLite.registerDefaultInstance(ClickedInfo.class, clickedInfo);
                }

                private ClickedInfo() {
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new ClickedInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<ClickedInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (ClickedInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface ClickedInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public static final class DismissedInfo extends GeneratedMessageLite<DismissedInfo, DismissedInfo.Builder> implements DismissedInfoOrBuilder {

                private static final DismissedInfo DEFAULT_INSTANCE;
                private static volatile Parser<DismissedInfo> PARSER;
                private int bitField0_;
                private int dismissedReason_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<DismissedInfo, DismissedInfo.Builder> implements DismissedInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(DismissedInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setDismissedReason(DismissedReason value) {
                        copyOnWrite();
                        ((DismissedInfo) this.instance).setDismissedReason(value);
                        return this;
                    }
                }

                /* loaded from: classes2.dex */
                public enum DismissedReason implements Internal.EnumLite {
                    UNKNOWN_DISMISSED_REASON(0),
                    DISMISSED(1),
                    CLICKED(2),
                    SETTINGS_OPT_OUT(3),
                    DISMISSED_REMOTELY(4);
                    
                    private static final Internal.EnumLiteMap<DismissedReason> internalValueMap = new Internal.EnumLiteMap<DismissedReason>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public DismissedReason findValueByNumber(int number) {
                            return DismissedReason.forNumber(number);
                        }
                    };
                    private final int value;

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class DismissedReasonVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new DismissedReasonVerifier();

                        private DismissedReasonVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return DismissedReason.forNumber(number) != null;
                        }
                    }

                    DismissedReason(int value) {
                        this.value = value;
                    }

                    public static DismissedReason forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value != 2) {
                                    if (value != 3) {
                                        if (value != 4) {
                                            return null;
                                        }
                                        return DISMISSED_REMOTELY;
                                    }
                                    return SETTINGS_OPT_OUT;
                                }
                                return CLICKED;
                            }
                            return DISMISSED;
                        }
                        return UNKNOWN_DISMISSED_REASON;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return DismissedReasonVerifier.INSTANCE;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }
                }

                static {
                    DismissedInfo dismissedInfo = new DismissedInfo();
                    DEFAULT_INSTANCE = dismissedInfo;
                    GeneratedMessageLite.registerDefaultInstance(DismissedInfo.class, dismissedInfo);
                }

                private DismissedInfo() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<DismissedInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setDismissedReason(DismissedReason value) {
                    this.dismissedReason_ = value.getNumber();
                    this.bitField0_ |= 2;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new DismissedInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002\f\u0001", new Object[]{"bitField0_", "dismissedReason_", DismissedReason.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<DismissedInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (DismissedInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface DismissedInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public static final class FetchedNotificationInfo extends GeneratedMessageLite<FetchedNotificationInfo, FetchedNotificationInfo.Builder> implements FetchedNotificationInfoOrBuilder {


                private static final FetchedNotificationInfo DEFAULT_INSTANCE;
                private static volatile Parser<FetchedNotificationInfo> PARSER;
                private int bitField0_;
                private boolean notificationAvailable_;
                private int unavailableReason_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<FetchedNotificationInfo, FetchedNotificationInfo.Builder> implements FetchedNotificationInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(FetchedNotificationInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setNotificationAvailable(boolean value) {
                        copyOnWrite();
                        ((FetchedNotificationInfo) this.instance).setNotificationAvailable(value);
                        return this;
                    }

                    public Builder setPcampaignId(String value) {
                        copyOnWrite();
                        ((FetchedNotificationInfo) this.instance).setPcampaignId(value);
                        return this;
                    }

                    public Builder setUnavailableReason(UnavailableReason value) {
                        copyOnWrite();
                        ((FetchedNotificationInfo) this.instance).setUnavailableReason(value);
                        return this;
                    }
                }

                /* loaded from: classes2.dex */
                public enum UnavailableReason implements Internal.EnumLite {
                    UNKNOWN_REASON(0),
                    UNKNOWN_NOTIFICATION_ID(1),
                    CONTROL_GROUP(2),
                    EXPIRED(3),
                    NOT_WOODSTOCK_ELIGIBLE(4),
                    UNSUPPORTED_LOCALE(5),
                    SUBSCRIPTION_ACCOUNT_EXISTS(6),
                    UNSUPPORTED_DEVICE_TYPE(7),
                    SUBSCRIPTION_ORDER_NOT_ON_HOLD(8),
                    SUBSCRIPTION_NOT_FREE_TRIAL(9),
                    NOT_FOP_DECLINED(10),
                    NOT_EXPIRING_SOON(11),
                    APP_VERSION_NOT_SUPPORTED(12),
                    NOT_IN_TARGET_LIST(13),
                    DUPLICATED_NOTIFICATION(14),
                    IN_SUBSCRIPTION_NOW(15),
                    IN_FREE_TRIAL(16);
                    
                    private static final Internal.EnumLiteMap<UnavailableReason> internalValueMap = new Internal.EnumLiteMap<UnavailableReason>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo.UnavailableReason.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public UnavailableReason findValueByNumber(int number) {
                            return UnavailableReason.forNumber(number);
                        }
                    };
                    private final int value;

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class UnavailableReasonVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new UnavailableReasonVerifier();

                        private UnavailableReasonVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return UnavailableReason.forNumber(number) != null;
                        }
                    }

                    UnavailableReason(int value) {
                        this.value = value;
                    }

                    public static UnavailableReason forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN_REASON;
                            case 1:
                                return UNKNOWN_NOTIFICATION_ID;
                            case 2:
                                return CONTROL_GROUP;
                            case 3:
                                return EXPIRED;
                            case 4:
                                return NOT_WOODSTOCK_ELIGIBLE;
                            case 5:
                                return UNSUPPORTED_LOCALE;
                            case 6:
                                return SUBSCRIPTION_ACCOUNT_EXISTS;
                            case 7:
                                return UNSUPPORTED_DEVICE_TYPE;
                            case 8:
                                return SUBSCRIPTION_ORDER_NOT_ON_HOLD;
                            case 9:
                                return SUBSCRIPTION_NOT_FREE_TRIAL;
                            case 10:
                                return NOT_FOP_DECLINED;
                            case 11:
                                return NOT_EXPIRING_SOON;
                            case 12:
                                return APP_VERSION_NOT_SUPPORTED;
                            case 13:
                                return NOT_IN_TARGET_LIST;
                            case 14:
                                return DUPLICATED_NOTIFICATION;
                            case 15:
                                return IN_SUBSCRIPTION_NOW;
                            case 16:
                                return IN_FREE_TRIAL;
                            default:
                                return null;
                        }
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return UnavailableReasonVerifier.INSTANCE;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }
                }

                static {
                    FetchedNotificationInfo fetchedNotificationInfo = new FetchedNotificationInfo();
                    DEFAULT_INSTANCE = fetchedNotificationInfo;
                    GeneratedMessageLite.registerDefaultInstance(FetchedNotificationInfo.class, fetchedNotificationInfo);
                }

                private FetchedNotificationInfo() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<FetchedNotificationInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setNotificationAvailable(boolean value) {
                    this.bitField0_ |= 1;
                    this.notificationAvailable_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String pcampaignId_;
                public void setPcampaignId(String value) {
                    value.getClass();
                    this.bitField0_ |= 4;
                    this.pcampaignId_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setUnavailableReason(UnavailableReason value) {
                    this.unavailableReason_ = value.getNumber();
                    this.bitField0_ |= 2;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new FetchedNotificationInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0007\u0000\u0002\f\u0001\u0003\b\u0002", new Object[]{"bitField0_", "notificationAvailable_", "unavailableReason_", UnavailableReason.internalGetVerifier(), "pcampaignId_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<FetchedNotificationInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (FetchedNotificationInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface FetchedNotificationInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public enum State implements Internal.EnumLite {
                UNKNOWN_STATE(0),
                RECEIVED_LIGHT_TICKLE(1),
                FETCHED_NOTIFICATION(2),
                UNSUPPORTED_NOTIFICATION(3),
                SCHEDULED_TO_BE_SHOWN(4),
                SHOWN(5),
                CLICKED(6),
                DISMISSED(7);
                
                private static final Internal.EnumLiteMap<State> internalValueMap = new Internal.EnumLiteMap<State>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public State findValueByNumber(int number) {
                        return State.forNumber(number);
                    }
                };
                private final int value;

                State(int value) {
                    this.value = value;
                }

                public static State forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_STATE;
                        case 1:
                            return RECEIVED_LIGHT_TICKLE;
                        case 2:
                            return FETCHED_NOTIFICATION;
                        case 3:
                            return UNSUPPORTED_NOTIFICATION;
                        case 4:
                            return SCHEDULED_TO_BE_SHOWN;
                        case 5:
                            return SHOWN;
                        case 6:
                            return CLICKED;
                        case 7:
                            return DISMISSED;
                        default:
                            return null;
                    }
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public enum Type implements Internal.EnumLite {
                UNKNOWN_TYPE(0),
                PAYMENT_DECLINED(1),
                WELCOME(2),
                FOPLESS_EXPIRING(3),
                APP_UPDATE(4),
                GENERIC(5),
                EE_PROMO(6);
                
                private static final Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.Type.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public Type findValueByNumber(int number) {
                        return Type.forNumber(number);
                    }
                };
                private final int value;

                Type(int value) {
                    this.value = value;
                }

                public static Type forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_TYPE;
                        case 1:
                            return PAYMENT_DECLINED;
                        case 2:
                            return WELCOME;
                        case 3:
                            return FOPLESS_EXPIRING;
                        case 4:
                            return APP_UPDATE;
                        case 5:
                            return GENERIC;
                        case 6:
                            return EE_PROMO;
                        default:
                            return null;
                    }
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public static final class UnsupportedNotificationInfo extends GeneratedMessageLite<UnsupportedNotificationInfo, UnsupportedNotificationInfo.Builder> implements UnsupportedNotificationInfoOrBuilder {

                private static final UnsupportedNotificationInfo DEFAULT_INSTANCE;
                private static volatile Parser<UnsupportedNotificationInfo> PARSER;
                private int bitField0_;
                private int reason_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<UnsupportedNotificationInfo, UnsupportedNotificationInfo.Builder> implements UnsupportedNotificationInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(UnsupportedNotificationInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setReason(Reason value) {
                        copyOnWrite();
                        ((UnsupportedNotificationInfo) this.instance).setReason(value);
                        return this;
                    }
                }

                /* loaded from: classes2.dex */
                public enum Reason implements Internal.EnumLite {
                    UNKNOWN_REASON(0),
                    EXPIRED(1),
                    UNSUPPORTED_CLICK_ACTION(2),
                    USER_OPT_OUT(3);
                    
                    private static final Internal.EnumLiteMap<Reason> internalValueMap = new Internal.EnumLiteMap<Reason>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo.Reason.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public Reason findValueByNumber(int number) {
                            return Reason.forNumber(number);
                        }
                    };
                    private final int value;

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class ReasonVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new ReasonVerifier();

                        private ReasonVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return Reason.forNumber(number) != null;
                        }
                    }

                    Reason(int value) {
                        this.value = value;
                    }

                    public static Reason forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value != 2) {
                                    if (value != 3) {
                                        return null;
                                    }
                                    return USER_OPT_OUT;
                                }
                                return UNSUPPORTED_CLICK_ACTION;
                            }
                            return EXPIRED;
                        }
                        return UNKNOWN_REASON;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return ReasonVerifier.INSTANCE;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }
                }

                static {
                    UnsupportedNotificationInfo unsupportedNotificationInfo = new UnsupportedNotificationInfo();
                    DEFAULT_INSTANCE = unsupportedNotificationInfo;
                    GeneratedMessageLite.registerDefaultInstance(UnsupportedNotificationInfo.class, unsupportedNotificationInfo);
                }

                private UnsupportedNotificationInfo() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<UnsupportedNotificationInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setReason(Reason value) {
                    this.reason_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new UnsupportedNotificationInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"bitField0_", "reason_", Reason.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<UnsupportedNotificationInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (UnsupportedNotificationInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface UnsupportedNotificationInfoOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                NotificationEventInfo notificationEventInfo = new NotificationEventInfo();
                DEFAULT_INSTANCE = notificationEventInfo;
                GeneratedMessageLite.registerDefaultInstance(NotificationEventInfo.class, notificationEventInfo);
            }

            public NotificationEventInfo() {
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new NotificationEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<NotificationEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (NotificationEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface NotificationEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class PinningEventInfo extends GeneratedMessageLite<PinningEventInfo, PinningEventInfo.Builder> implements PinningEventInfoOrBuilder {
            private static final PinningEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<PinningEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<PinningEventInfo, PinningEventInfo.Builder> implements PinningEventInfoOrBuilder {
                private Builder() {
                    super(PinningEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            /* loaded from: classes2.dex */
            public enum EventType implements Internal.EnumLite {
                UNKNOWN_EVENT_TYPE(0),
                PIN_CONTAINER(1),
                UNPIN_CONTAINER(2),
                UNPIN_ALL_CONTAINERS(3),
                PINNING_STATUS(4);
                
                private static final Internal.EnumLiteMap<EventType> internalValueMap = new Internal.EnumLiteMap<EventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.EventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public EventType findValueByNumber(int number) {
                        return EventType.forNumber(number);
                    }
                };
                private final int value;

                EventType(int value) {
                    this.value = value;
                }

                public static EventType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value != 4) {
                                        return null;
                                    }
                                    return PINNING_STATUS;
                                }
                                return UNPIN_ALL_CONTAINERS;
                            }
                            return UNPIN_CONTAINER;
                        }
                        return PIN_CONTAINER;
                    }
                    return UNKNOWN_EVENT_TYPE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public static final class PinningStatusDetails extends GeneratedMessageLite<PinningStatusDetails, PinningStatusDetails.Builder> implements PinningStatusDetailsOrBuilder {

                private static final PinningStatusDetails DEFAULT_INSTANCE;
                private static volatile Parser<PinningStatusDetails> PARSER;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<PinningStatusDetails, PinningStatusDetails.Builder> implements PinningStatusDetailsOrBuilder {
                    private Builder() {
                        super(PinningStatusDetails.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }
                }

                static {
                    PinningStatusDetails pinningStatusDetails = new PinningStatusDetails();
                    DEFAULT_INSTANCE = pinningStatusDetails;
                    GeneratedMessageLite.registerDefaultInstance(PinningStatusDetails.class, pinningStatusDetails);
                }

                private PinningStatusDetails() {
                }

                public static Parser<PinningStatusDetails> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new PinningStatusDetails();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<PinningStatusDetails> parser = PARSER;
                            if (parser == null) {
                                synchronized (PinningStatusDetails.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface PinningStatusDetailsOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                PinningEventInfo pinningEventInfo = new PinningEventInfo();
                DEFAULT_INSTANCE = pinningEventInfo;
                GeneratedMessageLite.registerDefaultInstance(PinningEventInfo.class, pinningEventInfo);
            }

            public PinningEventInfo() {
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new PinningEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<PinningEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (PinningEventInfo.class) {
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
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class PinDetails extends ExtendableMessageNano<PinDetails> {
                public PinDetails clear() {
                    return this;
                }
                @Override
                public PinDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class UnpinDetails extends ExtendableMessageNano<UnpinDetails> {
                public UnpinDetails clear() {
                    return this;
                }
                @Override
                public UnpinDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }

        /* loaded from: classes2.dex */
        public interface PinningEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class PlaybackLatencyEventInfo extends GeneratedMessageLite<PlaybackLatencyEventInfo, PlaybackLatencyEventInfo.Builder> implements PlaybackLatencyEventInfoOrBuilder {

            private static final PlaybackLatencyEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<PlaybackLatencyEventInfo> PARSER;
            private int bitField0_;
            private boolean contentProtected_;
            private int latencyMillis_;
            private int networkSpeedKbps_;
            private int networkSubtype_;
            private int networkType_;
            private int playbackLatencyEventType_;
            private int storage_;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<PlaybackLatencyEventInfo, PlaybackLatencyEventInfo.Builder> implements PlaybackLatencyEventInfoOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                private Builder() {
                    super(PlaybackLatencyEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                public Builder setContentProtected(boolean value) {
                    copyOnWrite();
                    ((PlaybackLatencyEventInfo) this.instance).setContentProtected(value);
                    return this;
                }

                public Builder setLatencyMillis(int value) {
                    copyOnWrite();
                    ((PlaybackLatencyEventInfo) this.instance).setLatencyMillis(value);
                    return this;
                }

                public Builder setNetworkSpeedKbps(int value) {
                    copyOnWrite();
                    ((PlaybackLatencyEventInfo) this.instance).setNetworkSpeedKbps(value);
                    return this;
                }

                public Builder setNetworkSubtype(DownloadEventInfo.NetworkSubtype value) {
                    copyOnWrite();
                    ((PlaybackLatencyEventInfo) this.instance).setNetworkSubtype(value);
                    return this;
                }

                public Builder setNetworkType(DownloadEventInfo.NetworkType value) {
                    copyOnWrite();
                    ((PlaybackLatencyEventInfo) this.instance).setNetworkType(value);
                    return this;
                }

                public Builder setPlaybackLatencyEventType(PlaybackLatencyEventType value) {
                    copyOnWrite();
                    ((PlaybackLatencyEventInfo) this.instance).setPlaybackLatencyEventType(value);
                    return this;
                }

                public Builder setStorage(Storage value) {
                    copyOnWrite();
                    ((PlaybackLatencyEventInfo) this.instance).setStorage(value);
                    return this;
                }
            }

            /* loaded from: classes2.dex */
            public enum PlaybackLatencyEventType implements Internal.EnumLite {
                UNKNOWN_EVENT_TYPE(0),
                ANDROID_LAMP_SET_DATA_SOURCE_TO_START(1),
                ANDROID_MEDIA_PLAYER_CONTROLLER_SET_DATA_SOURCE_TO_START(2),
                ANDROID_EXO_PLAYER_CONTROLLER_SET_DATA_SOURCE_TO_START(3),
                DOWNLOAD_STREAM_AUTH_REQUEST(4),
                DOWNLOAD_REDIRECTS(5),
                DOWNLOAD_STREAM_TIME_TO_FIRST_BYTE(6),
                WEB_MSE_PLAY_REQUEST_TO_START(7),
                DROIDGUARD_EVALUATION(8),
                BOTGUARD_EVALUATION(9);
                
                private static final Internal.EnumLiteMap<PlaybackLatencyEventType> internalValueMap = new Internal.EnumLiteMap<PlaybackLatencyEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlaybackLatencyEventInfo.PlaybackLatencyEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public PlaybackLatencyEventType findValueByNumber(int number) {
                        return PlaybackLatencyEventType.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class PlaybackLatencyEventTypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new PlaybackLatencyEventTypeVerifier();

                    private PlaybackLatencyEventTypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return PlaybackLatencyEventType.forNumber(number) != null;
                    }
                }

                PlaybackLatencyEventType(int value) {
                    this.value = value;
                }

                public static PlaybackLatencyEventType forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_EVENT_TYPE;
                        case 1:
                            return ANDROID_LAMP_SET_DATA_SOURCE_TO_START;
                        case 2:
                            return ANDROID_MEDIA_PLAYER_CONTROLLER_SET_DATA_SOURCE_TO_START;
                        case 3:
                            return ANDROID_EXO_PLAYER_CONTROLLER_SET_DATA_SOURCE_TO_START;
                        case 4:
                            return DOWNLOAD_STREAM_AUTH_REQUEST;
                        case 5:
                            return DOWNLOAD_REDIRECTS;
                        case 6:
                            return DOWNLOAD_STREAM_TIME_TO_FIRST_BYTE;
                        case 7:
                            return WEB_MSE_PLAY_REQUEST_TO_START;
                        case 8:
                            return DROIDGUARD_EVALUATION;
                        case 9:
                            return BOTGUARD_EVALUATION;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return PlaybackLatencyEventTypeVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            static {
                PlaybackLatencyEventInfo playbackLatencyEventInfo = new PlaybackLatencyEventInfo();
                DEFAULT_INSTANCE = playbackLatencyEventInfo;
                GeneratedMessageLite.registerDefaultInstance(PlaybackLatencyEventInfo.class, playbackLatencyEventInfo);
            }

            private PlaybackLatencyEventInfo() {
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Parser<PlaybackLatencyEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setContentProtected(boolean value) {
                this.bitField0_ |= 8;
                this.contentProtected_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setLatencyMillis(int value) {
                this.bitField0_ |= 2;
                this.latencyMillis_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNetworkSpeedKbps(int value) {
                this.bitField0_ |= 16;
                this.networkSpeedKbps_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNetworkSubtype(DownloadEventInfo.NetworkSubtype value) {
                this.networkSubtype_ = value.getNumber();
                this.bitField0_ |= 64;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNetworkType(DownloadEventInfo.NetworkType value) {
                this.networkType_ = value.getNumber();
                this.bitField0_ |= 32;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setPlaybackLatencyEventType(PlaybackLatencyEventType value) {
                this.playbackLatencyEventType_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setStorage(Storage value) {
                this.storage_ = value.getNumber();
                this.bitField0_ |= 4;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new PlaybackLatencyEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\f\u0000\u0002\u0004\u0001\u0003\f\u0002\u0004\u0007\u0003\u0005\u0004\u0004\u0006\f\u0005\u0007\f\u0006", new Object[]{"bitField0_", "playbackLatencyEventType_", PlaybackLatencyEventType.internalGetVerifier(), "latencyMillis_", "storage_", Storage.internalGetVerifier(), "contentProtected_", "networkSpeedKbps_", "networkType_", DownloadEventInfo.NetworkType.internalGetVerifier(), "networkSubtype_", DownloadEventInfo.NetworkSubtype.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<PlaybackLatencyEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (PlaybackLatencyEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface PlaybackLatencyEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface PlayerEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface QueueEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface RadioSeedOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface SignupEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class SyncEventInfo extends GeneratedMessageLite<SyncEventInfo, SyncEventInfo.Builder> implements SyncEventInfoOrBuilder {
            private static final SyncEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<SyncEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<SyncEventInfo, SyncEventInfo.Builder> implements SyncEventInfoOrBuilder {
                private Builder() {
                    super(SyncEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            /* loaded from: classes2.dex */
            public static final class FeedSyncInfo extends GeneratedMessageLite<FeedSyncInfo, FeedSyncInfo.Builder> implements FeedSyncInfoOrBuilder {

                private static final FeedSyncInfo DEFAULT_INSTANCE;
                private static volatile Parser<FeedSyncInfo> PARSER;
                private int bitField0_;
                private int feed_;
                private int numSyncItemsReturned_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<FeedSyncInfo, FeedSyncInfo.Builder> implements FeedSyncInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(FeedSyncInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setFeed(Feed value) {
                        copyOnWrite();
                        ((FeedSyncInfo) this.instance).setFeed(value);
                        return this;
                    }

                    public Builder setNumSyncItemsReturned(int value) {
                        copyOnWrite();
                        ((FeedSyncInfo) this.instance).setNumSyncItemsReturned(value);
                        return this;
                    }
                }

                /* loaded from: classes2.dex */
                public enum Feed implements Internal.EnumLite {
                    UNKNOWN_FEED(0),
                    TRACKS(1),
                    PLAYLISTS(2),
                    PLAYLIST_ENTRIES(3),
                    RADIO_STATIONS(4),
                    BLACKLIST_ITEMS(5),
                    PODCAST_SERIES(6),
                    PODCAST_EPISODE(7),
                    CONFIG(8),
                    PLAYLIST_SOUND_SEARCH(9),
                    CLOUD_QUEUE_UPDATE(10);
                    
                    private static final Internal.EnumLiteMap<Feed> internalValueMap = new Internal.EnumLiteMap<Feed>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo.Feed.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public Feed findValueByNumber(int number) {
                            return Feed.forNumber(number);
                        }
                    };
                    private final int value;

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class FeedVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new FeedVerifier();

                        private FeedVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return Feed.forNumber(number) != null;
                        }
                    }

                    Feed(int value) {
                        this.value = value;
                    }

                    public static Feed forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN_FEED;
                            case 1:
                                return TRACKS;
                            case 2:
                                return PLAYLISTS;
                            case 3:
                                return PLAYLIST_ENTRIES;
                            case 4:
                                return RADIO_STATIONS;
                            case 5:
                                return BLACKLIST_ITEMS;
                            case 6:
                                return PODCAST_SERIES;
                            case 7:
                                return PODCAST_EPISODE;
                            case 8:
                                return CONFIG;
                            case 9:
                                return PLAYLIST_SOUND_SEARCH;
                            case 10:
                                return CLOUD_QUEUE_UPDATE;
                            default:
                                return null;
                        }
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return FeedVerifier.INSTANCE;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }
                }

                static {
                    FeedSyncInfo feedSyncInfo = new FeedSyncInfo();
                    DEFAULT_INSTANCE = feedSyncInfo;
                    GeneratedMessageLite.registerDefaultInstance(FeedSyncInfo.class, feedSyncInfo);
                }

                private FeedSyncInfo() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<FeedSyncInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setFeed(Feed value) {
                    this.feed_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setNumSyncItemsReturned(int value) {
                    this.bitField0_ |= 2;
                    this.numSyncItemsReturned_ = value;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new FeedSyncInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\u0004\u0001", new Object[]{"bitField0_", "feed_", Feed.internalGetVerifier(), "numSyncItemsReturned_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<FeedSyncInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (FeedSyncInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface FeedSyncInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public enum SyncType implements Internal.EnumLite {
                UNKNOWN_SYNC_TYPE(0),
                USER_INITIATED_FULL_SYNC(1),
                SCHEDULED_FULL_SYNC(2),
                SYNC_TICKLE_INITIATED(3),
                APP_START(4);
                
                private static final Internal.EnumLiteMap<SyncType> internalValueMap = new Internal.EnumLiteMap<SyncType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public SyncType findValueByNumber(int number) {
                        return SyncType.forNumber(number);
                    }
                };
                private final int value;

                SyncType(int value) {
                    this.value = value;
                }

                public static SyncType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value != 4) {
                                        return null;
                                    }
                                    return APP_START;
                                }
                                return SYNC_TICKLE_INITIATED;
                            }
                            return SCHEDULED_FULL_SYNC;
                        }
                        return USER_INITIATED_FULL_SYNC;
                    }
                    return UNKNOWN_SYNC_TYPE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            static {
                SyncEventInfo syncEventInfo = new SyncEventInfo();
                DEFAULT_INSTANCE = syncEventInfo;
                GeneratedMessageLite.registerDefaultInstance(SyncEventInfo.class, syncEventInfo);
            }

            public SyncEventInfo() {
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new SyncEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<SyncEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (SyncEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface SyncEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface TimingEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public interface UploadEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class VideoAdEventInfo extends GeneratedMessageLite<VideoAdEventInfo, VideoAdEventInfo.Builder> implements VideoAdEventInfoOrBuilder {

            private static final VideoAdEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<VideoAdEventInfo> PARSER;
            private int bitField0_;
            private int errorCode_;
            private int networkType_;
            private int renderResult_;
            private long responseLatencyMillis_;
            private int size_;
            private int unitPlatform_;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<VideoAdEventInfo, VideoAdEventInfo.Builder> implements VideoAdEventInfoOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                private Builder() {
                    super(VideoAdEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                public Builder setErrorCode(ErrorCode value) {
                    copyOnWrite();
                    ((VideoAdEventInfo) this.instance).setErrorCode(value);
                    return this;
                }

                public Builder setNetworkType(DownloadEventInfo.NetworkType value) {
                    copyOnWrite();
                    ((VideoAdEventInfo) this.instance).setNetworkType(value);
                    return this;
                }

                public Builder setRenderResult(RenderResult value) {
                    copyOnWrite();
                    ((VideoAdEventInfo) this.instance).setRenderResult(value);
                    return this;
                }

                public Builder setResponseLatencyMillis(long value) {
                    copyOnWrite();
                    ((VideoAdEventInfo) this.instance).setResponseLatencyMillis(value);
                    return this;
                }

                public Builder setSize(Size value) {
                    copyOnWrite();
                    ((VideoAdEventInfo) this.instance).setSize(value);
                    return this;
                }

                public Builder setUnitPlatform(AdUnitPlatform value) {
                    copyOnWrite();
                    ((VideoAdEventInfo) this.instance).setUnitPlatform(value);
                    return this;
                }
            }

            /* loaded from: classes2.dex */
            public enum ErrorCode implements Internal.EnumLite {
                UNKNOWN_ERROR_CODE(0),
                ADS_REQUEST_NETWORK_ERROR(1),
                COMPANION_AD_LOADING_FAILED(2),
                FAILED_TO_REQUEST_ADS(3),
                INTERNAL_ERROR(4),
                INVALID_ARGUMENTS(5),
                OVERLAY_AD_LOADING_FAILED(6),
                OVERLAY_AD_PLAYING_FAILED(7),
                PLAYLIST_NO_CONTENT_TRACKING(8),
                UNKNOWN_AD_RESPONSE(9),
                UNKNOWN_ERROR(10),
                VAST_ASSET_NOT_FOUND(11),
                VAST_LINEAR_ASSET_MISMATCH(12),
                VAST_LOAD_TIMEOUT(13),
                VAST_MALFORMED_RESPONSE(14),
                VAST_MEDIA_LOAD_TIMEOUT(15),
                VAST_NONLINEAR_ASSET_MISMATCH(16),
                VAST_TOO_MANY_REDIRECTS(17),
                VIDEO_PLAY_ERROR(18),
                FAILED_LOADING_AD(19),
                VIDEO_ELEMENT_USED(20),
                VIDEO_ELEMENT_REQUIRED(21),
                VAST_INVALID_URL(22),
                REQUIRED_LISTENERS_NOT_ADDED(23),
                PLAYLIST_MALFORMED_RESPONSE(24),
                CONTENT_PLAYHEAD_MISSING(25),
                IOS_RUNTIME_TOO_OLD(26),
                API_ERROR(27),
                ADSLOT_NOT_VISIBLE(28),
                VAST_EMPTY_RESPONSE(29),
                NO_ERROR_CODE(30),
                COMPANION_REQUIRED_ERROR(31),
                NONLINEAR_DIMENSIONS_ERROR(32),
                UNSUPPORTED_LOCALE(33),
                VAST_NO_ADS_AFTER_WRAPPER(34),
                VAST_SCHEMA_VALIDATION_ERROR(35),
                VAST_TRAFFICKING_ERROR(36),
                VAST_UNEXPECTED_DURATION_ERROR(37),
                VAST_UNEXPECTED_LINEARITY(38),
                VAST_UNSUPPORTED_VERSION(39),
                VAST_WRAPPER_ERROR(40),
                SYSTEM_ERROR_IMA_SDK_INIT_FAIL_UNKNOWN_REASON(41),
                SYSTEM_ERROR_IMA_SDK_INIT_FAIL_ADBLOCK(42);
                
                private static final Internal.EnumLiteMap<ErrorCode> internalValueMap = new Internal.EnumLiteMap<ErrorCode>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ErrorCode findValueByNumber(int number) {
                        return ErrorCode.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class ErrorCodeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new ErrorCodeVerifier();

                    private ErrorCodeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return ErrorCode.forNumber(number) != null;
                    }
                }

                ErrorCode(int value) {
                    this.value = value;
                }

                public static ErrorCode forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_ERROR_CODE;
                        case 1:
                            return ADS_REQUEST_NETWORK_ERROR;
                        case 2:
                            return COMPANION_AD_LOADING_FAILED;
                        case 3:
                            return FAILED_TO_REQUEST_ADS;
                        case 4:
                            return INTERNAL_ERROR;
                        case 5:
                            return INVALID_ARGUMENTS;
                        case 6:
                            return OVERLAY_AD_LOADING_FAILED;
                        case 7:
                            return OVERLAY_AD_PLAYING_FAILED;
                        case 8:
                            return PLAYLIST_NO_CONTENT_TRACKING;
                        case 9:
                            return UNKNOWN_AD_RESPONSE;
                        case 10:
                            return UNKNOWN_ERROR;
                        case 11:
                            return VAST_ASSET_NOT_FOUND;
                        case 12:
                            return VAST_LINEAR_ASSET_MISMATCH;
                        case 13:
                            return VAST_LOAD_TIMEOUT;
                        case 14:
                            return VAST_MALFORMED_RESPONSE;
                        case 15:
                            return VAST_MEDIA_LOAD_TIMEOUT;
                        case 16:
                            return VAST_NONLINEAR_ASSET_MISMATCH;
                        case 17:
                            return VAST_TOO_MANY_REDIRECTS;
                        case 18:
                            return VIDEO_PLAY_ERROR;
                        case 19:
                            return FAILED_LOADING_AD;
                        case 20:
                            return VIDEO_ELEMENT_USED;
                        case 21:
                            return VIDEO_ELEMENT_REQUIRED;
                        case 22:
                            return VAST_INVALID_URL;
                        case 23:
                            return REQUIRED_LISTENERS_NOT_ADDED;
                        case 24:
                            return PLAYLIST_MALFORMED_RESPONSE;
                        case 25:
                            return CONTENT_PLAYHEAD_MISSING;
                        case 26:
                            return IOS_RUNTIME_TOO_OLD;
                        case 27:
                            return API_ERROR;
                        case 28:
                            return ADSLOT_NOT_VISIBLE;
                        case 29:
                            return VAST_EMPTY_RESPONSE;
                        case 30:
                            return NO_ERROR_CODE;
                        case 31:
                            return COMPANION_REQUIRED_ERROR;
                        case 32:
                            return NONLINEAR_DIMENSIONS_ERROR;
                        case 33:
                            return UNSUPPORTED_LOCALE;
                        case 34:
                            return VAST_NO_ADS_AFTER_WRAPPER;
                        case 35:
                            return VAST_SCHEMA_VALIDATION_ERROR;
                        case 36:
                            return VAST_TRAFFICKING_ERROR;
                        case 37:
                            return VAST_UNEXPECTED_DURATION_ERROR;
                        case 38:
                            return VAST_UNEXPECTED_LINEARITY;
                        case 39:
                            return VAST_UNSUPPORTED_VERSION;
                        case 40:
                            return VAST_WRAPPER_ERROR;
                        case 41:
                            return SYSTEM_ERROR_IMA_SDK_INIT_FAIL_UNKNOWN_REASON;
                        case 42:
                            return SYSTEM_ERROR_IMA_SDK_INIT_FAIL_ADBLOCK;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return ErrorCodeVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            /* loaded from: classes2.dex */
            public enum Size implements Internal.EnumLite {
                UNKNOWN_SIZE(0),
                VIDEO_400X300(1),
                VIDEO_640X480(2);
                
                private static final Internal.EnumLiteMap<Size> internalValueMap = new Internal.EnumLiteMap<Size>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.Size.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public Size findValueByNumber(int number) {
                        return Size.forNumber(number);
                    }
                };
                private final int value;

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class SizeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new SizeVerifier();

                    private SizeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return Size.forNumber(number) != null;
                    }
                }

                Size(int value) {
                    this.value = value;
                }

                public static Size forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                return null;
                            }
                            return VIDEO_640X480;
                        }
                        return VIDEO_400X300;
                    }
                    return UNKNOWN_SIZE;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return SizeVerifier.INSTANCE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }
            }

            static {
                VideoAdEventInfo videoAdEventInfo = new VideoAdEventInfo();
                DEFAULT_INSTANCE = videoAdEventInfo;
                GeneratedMessageLite.registerDefaultInstance(VideoAdEventInfo.class, videoAdEventInfo);
            }

            private VideoAdEventInfo() {
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Parser<VideoAdEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setErrorCode(ErrorCode value) {
                this.errorCode_ = value.getNumber();
                this.bitField0_ |= 8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNetworkType(DownloadEventInfo.NetworkType value) {
                this.networkType_ = value.getNumber();
                this.bitField0_ |= 32;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRenderResult(RenderResult value) {
                this.renderResult_ = value.getNumber();
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponseLatencyMillis(long value) {
                this.bitField0_ |= 16;
                this.responseLatencyMillis_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSize(Size value) {
                this.size_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setUnitPlatform(AdUnitPlatform value) {
                this.unitPlatform_ = value.getNumber();
                this.bitField0_ |= 2;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new VideoAdEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\f\u0002\u0004\f\u0003\u0005\u0002\u0004\u0006\f\u0005", new Object[]{"bitField0_", "size_", Size.internalGetVerifier(), "unitPlatform_", AdUnitPlatform.internalGetVerifier(), "renderResult_", RenderResult.internalGetVerifier(), "errorCode_", ErrorCode.internalGetVerifier(), "responseLatencyMillis_", "networkType_", DownloadEventInfo.NetworkType.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<VideoAdEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (VideoAdEventInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface VideoAdEventInfoOrBuilder extends MessageLiteOrBuilder {
        }

        /* loaded from: classes2.dex */
        public static final class WoodstockSessionInfo extends GeneratedMessageLite<WoodstockSessionInfo, WoodstockSessionInfo.Builder> implements WoodstockSessionInfoOrBuilder {

            private static final WoodstockSessionInfo DEFAULT_INSTANCE;
            private static volatile Parser<WoodstockSessionInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<WoodstockSessionInfo, WoodstockSessionInfo.Builder> implements WoodstockSessionInfoOrBuilder {
                private Builder() {
                    super(WoodstockSessionInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            static {
                WoodstockSessionInfo woodstockSessionInfo = new WoodstockSessionInfo();
                DEFAULT_INSTANCE = woodstockSessionInfo;
                GeneratedMessageLite.registerDefaultInstance(WoodstockSessionInfo.class, woodstockSessionInfo);
            }

            private WoodstockSessionInfo() {
            }

            public static Parser<WoodstockSessionInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new WoodstockSessionInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<WoodstockSessionInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (WoodstockSessionInfo.class) {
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
        }

        /* loaded from: classes2.dex */
        public interface WoodstockSessionInfoOrBuilder extends MessageLiteOrBuilder {
        }

        static {
            PlaylogMusicClientExtension playlogMusicClientExtension = new PlaylogMusicClientExtension();
            DEFAULT_INSTANCE = playlogMusicClientExtension;
            GeneratedMessageLite.registerDefaultInstance(PlaylogMusicClientExtension.class, playlogMusicClientExtension);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PlaylogMusicClientExtension();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PlaylogMusicClientExtension> parser = PARSER;
                    if (parser == null) {
                        synchronized (PlaylogMusicClientExtension.class) {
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

        private PlaylogMusicClientExtension() {
        }

        /* loaded from: classes2.dex */
        public enum AudioPlayer implements Internal.EnumLite {
            UNKNOWN_AUDIO_PLAYER(0),
            FLASH_LOCKER(1),
            FLASH_SUBSCRIPTION(2),
            HTML5_LOCKER(3),
            HTML5_SUBSCRIPTION(4),
            ANDROID(5),
            IOS(6),
            WEB_CAST(7),
            WEB_CAST_V2(8),
            MSE(9),
            CAST_HTML5(10),
            CAST_MSE(11),
            TYLIUM_MSE(12),
            CAST_PLAYER_HTML5(13),
            ANDROID_WEAR(14),
            ANDROID_AUTO(15),
            SONOS_NATIVE(16),
            SONOS_CLOUD_QUEUE(17),
            ROKU(18),
            ANDROID_MEDIA_PLAYER(19),
            ANDROID_EXO_PLAYER(20),
            ANDROID_AUDIO_ADS_PLAYER(21),
            IOS_GPMAUDIOPLAYER(22),
            ANDROID_AAC_MEDIA_PLAYER(23);
            
            private static final Internal.EnumLiteMap<AudioPlayer> internalValueMap = new Internal.EnumLiteMap<AudioPlayer>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public AudioPlayer findValueByNumber(int number) {
                    return AudioPlayer.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static AudioPlayer forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN_AUDIO_PLAYER;
                    case 1:
                        return FLASH_LOCKER;
                    case 2:
                        return FLASH_SUBSCRIPTION;
                    case 3:
                        return HTML5_LOCKER;
                    case 4:
                        return HTML5_SUBSCRIPTION;
                    case 5:
                        return ANDROID;
                    case 6:
                        return IOS;
                    case 7:
                        return WEB_CAST;
                    case 8:
                        return WEB_CAST_V2;
                    case 9:
                        return MSE;
                    case 10:
                        return CAST_HTML5;
                    case 11:
                        return CAST_MSE;
                    case 12:
                        return TYLIUM_MSE;
                    case 13:
                        return CAST_PLAYER_HTML5;
                    case 14:
                        return ANDROID_WEAR;
                    case 15:
                        return ANDROID_AUTO;
                    case 16:
                        return SONOS_NATIVE;
                    case 17:
                        return SONOS_CLOUD_QUEUE;
                    case 18:
                        return ROKU;
                    case 19:
                        return ANDROID_MEDIA_PLAYER;
                    case 20:
                        return ANDROID_EXO_PLAYER;
                    case 21:
                        return ANDROID_AUDIO_ADS_PLAYER;
                    case 22:
                        return IOS_GPMAUDIOPLAYER;
                    case 23:
                        return ANDROID_AAC_MEDIA_PLAYER;
                    default:
                        return null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            AudioPlayer(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum Controller implements Internal.EnumLite {
            UNKNOWN_CONTROLLER(0),
            DEFAULT(1),
            WIDGET(2),
            NOTIFICATION_SHADE(3),
            LOCKSCREEN(4),
            CHROME_EXTENSION(5),
            ANDROID_AUTO_CONTROLLER(6),
            IOS_CARPLAY(7);
            
            private static final Internal.EnumLiteMap<Controller> internalValueMap = new Internal.EnumLiteMap<Controller>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Controller.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Controller findValueByNumber(int number) {
                    return Controller.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Controller forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN_CONTROLLER;
                    case 1:
                        return DEFAULT;
                    case 2:
                        return WIDGET;
                    case 3:
                        return NOTIFICATION_SHADE;
                    case 4:
                        return LOCKSCREEN;
                    case 5:
                        return CHROME_EXTENSION;
                    case 6:
                        return ANDROID_AUTO_CONTROLLER;
                    case 7:
                        return IOS_CARPLAY;
                    default:
                        return null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Controller(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum Storage implements Internal.EnumLite {
            UNKNOWN_STORAGE(0),
            CACHED(1),
            PINNED(2),
            STREAMED(3),
            SIDE_LOADED(4);
            
            private static final Internal.EnumLiteMap<Storage> internalValueMap = new Internal.EnumLiteMap<Storage>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Storage findValueByNumber(int number) {
                    return Storage.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Storage forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value != 3) {
                                if (value == 4) {
                                    return SIDE_LOADED;
                                }
                                return null;
                            }
                            return STREAMED;
                        }
                        return PINNED;
                    }
                    return CACHED;
                }
                return UNKNOWN_STORAGE;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return StorageVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class StorageVerifier implements Internal.EnumVerifier {

                static final Internal.EnumVerifier INSTANCE = new StorageVerifier();

                private StorageVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return Storage.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Storage(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum Section implements Internal.EnumLite {
            UNKNOWN_SECTION(0),
            LISTEN_NOW(1),
            MY_LIBRARY(2),
            PLAYLISTS(3),
            RADIO(4),
            EXPLORE(5),
            INSTANT_MIXES(6),
            SHOP(7),
            SEARCH(8),
            TOP_CHARTS(9),
            NEW_RELEASES(10),
            BROWSE_STATIONS(11),
            GIFT(12),
            THRILLER(13),
            FAMILY_UPSELL(14),
            RECENTS(15),
            OFFER(16);
            
            private static final Internal.EnumLiteMap<Section> internalValueMap = new Internal.EnumLiteMap<Section>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Section findValueByNumber(int number) {
                    return Section.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Section forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN_SECTION;
                    case 1:
                        return LISTEN_NOW;
                    case 2:
                        return MY_LIBRARY;
                    case 3:
                        return PLAYLISTS;
                    case 4:
                        return RADIO;
                    case 5:
                        return EXPLORE;
                    case 6:
                        return INSTANT_MIXES;
                    case 7:
                        return SHOP;
                    case 8:
                        return SEARCH;
                    case 9:
                        return TOP_CHARTS;
                    case 10:
                        return NEW_RELEASES;
                    case 11:
                        return BROWSE_STATIONS;
                    case 12:
                        return GIFT;
                    case 13:
                        return THRILLER;
                    case 14:
                        return FAMILY_UPSELL;
                    case 15:
                        return RECENTS;
                    case 16:
                        return OFFER;
                    default:
                        return null;
                }
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return SectionVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class SectionVerifier implements Internal.EnumVerifier {

                static final Internal.EnumVerifier INSTANCE = new SectionVerifier();

                private SectionVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return Section.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Section(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum Reason implements Internal.EnumLite {
            UNKNOWN_REASON(0),
            RECENTLY_PURCHASED(1),
            RECENTLY_ADDED_TO_LIBRARY(2),
            RECENTLY_PLAYED(3),
            RECOMMENDED_FOR_YOU(4),
            SUGGESTED_NEW_RELEASE(5),
            HAVENT_HEARD_THIS_IN_A_WHILE(6),
            PROMO(7),
            YOUTUBE(8);
            
            private static final Internal.EnumLiteMap<Reason> internalValueMap = new Internal.EnumLiteMap<Reason>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Reason findValueByNumber(int number) {
                    return Reason.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Reason forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN_REASON;
                    case 1:
                        return RECENTLY_PURCHASED;
                    case 2:
                        return RECENTLY_ADDED_TO_LIBRARY;
                    case 3:
                        return RECENTLY_PLAYED;
                    case 4:
                        return RECOMMENDED_FOR_YOU;
                    case 5:
                        return SUGGESTED_NEW_RELEASE;
                    case 6:
                        return HAVENT_HEARD_THIS_IN_A_WHILE;
                    case 7:
                        return PROMO;
                    case 8:
                        return YOUTUBE;
                    default:
                        return null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Reason(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum SignupFlowEntryPoint implements Internal.EnumLite {
            UNKNOWN_SIGNUP_FLOW_ENTRY_POINT(0),
            NEW_USER(1),
            FROM_SETTINGS(2),
            FROM_LISTEN_NOW(3),
            FROM_LINK(4),
            FROM_DRAWER(5),
            UPSELL_SETTINGS(6),
            UPSELL_LISTEN_NOW(7),
            UPSELL_DRAWER(8),
            UPSELL_SKIP_LIMIT(9),
            UPSELL_SKIP_LIMIT_2LEFT(10),
            UPSELL_SKIP_LIMIT_1LEFT(11),
            UPSELL_DOWNLOAD(12),
            UPSELL_DRAWER_DOWNLOAD(13),
            UPSELL_PREROLL_VIDEO(14),
            UPSELL_CHARTS(15),
            UPSELL_NEW_RELEASES(16),
            UPSELL_THUMBS_UP(17),
            UPSELL_SIGNED_OUT(18),
            UPSELL_SEARCH(19),
            UPSELL_SONG_AUDIO_ADS(20),
            UPSELL_PREVIOUS_SONG(21),
            UPSELL_DRX_AUDIO_ADS(22),
            UPSELL_EMPTY_STATE(23),
            UPSELL_DIALOG(24),
            UPSELL_AUDIO_AD_COMPANION(25),
            UPSELL_TOP_CHARTS_ICING_REFERRAL(26),
            UPSELL_NOW_PLAYING(27),
            UPSELL_SEARCH_RESULT(28),
            UPSELL_HOME_BANNER(29);
            
            private static final Internal.EnumLiteMap<SignupFlowEntryPoint> internalValueMap = new Internal.EnumLiteMap<SignupFlowEntryPoint>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public SignupFlowEntryPoint findValueByNumber(int number) {
                    return SignupFlowEntryPoint.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static SignupFlowEntryPoint forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN_SIGNUP_FLOW_ENTRY_POINT;
                    case 1:
                        return NEW_USER;
                    case 2:
                        return FROM_SETTINGS;
                    case 3:
                        return FROM_LISTEN_NOW;
                    case 4:
                        return FROM_LINK;
                    case 5:
                        return FROM_DRAWER;
                    case 6:
                        return UPSELL_SETTINGS;
                    case 7:
                        return UPSELL_LISTEN_NOW;
                    case 8:
                        return UPSELL_DRAWER;
                    case 9:
                        return UPSELL_SKIP_LIMIT;
                    case 10:
                        return UPSELL_SKIP_LIMIT_2LEFT;
                    case 11:
                        return UPSELL_SKIP_LIMIT_1LEFT;
                    case 12:
                        return UPSELL_DOWNLOAD;
                    case 13:
                        return UPSELL_DRAWER_DOWNLOAD;
                    case 14:
                        return UPSELL_PREROLL_VIDEO;
                    case 15:
                        return UPSELL_CHARTS;
                    case 16:
                        return UPSELL_NEW_RELEASES;
                    case 17:
                        return UPSELL_THUMBS_UP;
                    case 18:
                        return UPSELL_SIGNED_OUT;
                    case 19:
                        return UPSELL_SEARCH;
                    case 20:
                        return UPSELL_SONG_AUDIO_ADS;
                    case 21:
                        return UPSELL_PREVIOUS_SONG;
                    case 22:
                        return UPSELL_DRX_AUDIO_ADS;
                    case 23:
                        return UPSELL_EMPTY_STATE;
                    case 24:
                        return UPSELL_DIALOG;
                    case 25:
                        return UPSELL_AUDIO_AD_COMPANION;
                    case 26:
                        return UPSELL_TOP_CHARTS_ICING_REFERRAL;
                    case 27:
                        return UPSELL_NOW_PLAYING;
                    case 28:
                        return UPSELL_SEARCH_RESULT;
                    case 29:
                        return UPSELL_HOME_BANNER;
                    default:
                        return null;
                }
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return SignupFlowEntryPointVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class SignupFlowEntryPointVerifier implements Internal.EnumVerifier {

                static final Internal.EnumVerifier INSTANCE = new SignupFlowEntryPointVerifier();

                private SignupFlowEntryPointVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return SignupFlowEntryPoint.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            SignupFlowEntryPoint(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum UserServiceLevel implements Internal.EnumLite {
            UNKNOWN_USER_SERVICE_LEVEL(0),
            NONE(1),
            BASIC(2),
            ALL_ACCESS(3);
            
            private static final Internal.EnumLiteMap<UserServiceLevel> internalValueMap = new Internal.EnumLiteMap<UserServiceLevel>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.UserServiceLevel.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public UserServiceLevel findValueByNumber(int number) {
                    return UserServiceLevel.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static UserServiceLevel forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value == 3) {
                                return ALL_ACCESS;
                            }
                            return null;
                        }
                        return BASIC;
                    }
                    return NONE;
                }
                return UNKNOWN_USER_SERVICE_LEVEL;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            UserServiceLevel(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum RenderResult implements Internal.EnumLite {
            UNKNOWN_RENDER_RESULT(0),
            LOADED(1),
            FAIL_TO_LOAD(2),
            USER_ABORT(3),
            LOAD_TIMEOUT(4),
            PLAYBACK_ERROR(5),
            PLAYBACK_TIMEOUT(6),
            AD_NOT_READY(7),
            PLAYBACK_INTERRUPTED(8),
            PLAYED(9),
            IMA_SDK_INIT_FAILED(10);
            
            private static final Internal.EnumLiteMap<RenderResult> internalValueMap = new Internal.EnumLiteMap<RenderResult>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public RenderResult findValueByNumber(int number) {
                    return RenderResult.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static RenderResult forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN_RENDER_RESULT;
                    case 1:
                        return LOADED;
                    case 2:
                        return FAIL_TO_LOAD;
                    case 3:
                        return USER_ABORT;
                    case 4:
                        return LOAD_TIMEOUT;
                    case 5:
                        return PLAYBACK_ERROR;
                    case 6:
                        return PLAYBACK_TIMEOUT;
                    case 7:
                        return AD_NOT_READY;
                    case 8:
                        return PLAYBACK_INTERRUPTED;
                    case 9:
                        return PLAYED;
                    case 10:
                        return IMA_SDK_INIT_FAILED;
                    default:
                        return null;
                }
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return RenderResultVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class RenderResultVerifier implements Internal.EnumVerifier {

                static final Internal.EnumVerifier INSTANCE = new RenderResultVerifier();

                private RenderResultVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return RenderResult.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            RenderResult(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum AdUnitPlatform implements Internal.EnumLite {
            UNKNOWN_AD_UNIT_PLATFORM(0),
            DESKTOP(1),
            MOBILE(2),
            TABLET(3);
            
            private static final Internal.EnumLiteMap<AdUnitPlatform> internalValueMap = new Internal.EnumLiteMap<AdUnitPlatform>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AdUnitPlatform.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public AdUnitPlatform findValueByNumber(int number) {
                    return AdUnitPlatform.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static AdUnitPlatform forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value == 3) {
                                return TABLET;
                            }
                            return null;
                        }
                        return MOBILE;
                    }
                    return DESKTOP;
                }
                return UNKNOWN_AD_UNIT_PLATFORM;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return AdUnitPlatformVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class AdUnitPlatformVerifier implements Internal.EnumVerifier {

                static final Internal.EnumVerifier INSTANCE = new AdUnitPlatformVerifier();

                private AdUnitPlatformVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return AdUnitPlatform.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            AdUnitPlatform(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class ContainerId extends GeneratedMessageLite<ContainerId, ContainerId.Builder> implements ContainerIdOrBuilder {













            private static final ContainerId DEFAULT_INSTANCE;
            private static volatile Parser<ContainerId> PARSER;
            private int bitField0_;
            private RadioSeed radioSeed_;

            private ContainerId() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String trackId_;
            public void setTrackId(String value) {
                value.getClass();
                this.bitField0_ |= 1;
                this.trackId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String albumId_;
            public void setAlbumId(String value) {
                value.getClass();
                this.bitField0_ |= 2;
                this.albumId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRadioSeed(RadioSeed value) {
                value.getClass();
                this.radioSeed_ = value;
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String playlistId_;
            public void setPlaylistId(String value) {
                value.getClass();
                this.bitField0_ |= 8;
                this.playlistId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String genreId_;
            public void setGenreId(String value) {
                value.getClass();
                this.bitField0_ |= 16;
                this.genreId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String artistId_;
            public void setArtistId(String value) {
                value.getClass();
                this.bitField0_ |= 32;
                this.artistId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String situationId_;
            public void setSituationId(String value) {
                value.getClass();
                this.bitField0_ |= 64;
                this.situationId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String subSituationId_;
            public void setSubSituationId(String value) {
                value.getClass();
                this.bitField0_ |= 128;
                this.subSituationId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String browseCategoryId_;
            public void setBrowseCategoryId(String value) {
                value.getClass();
                this.bitField0_ |= 256;
                this.browseCategoryId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String videoId_;
            public void setVideoId(String value) {
                value.getClass();
                this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                this.videoId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String podcastSeriesId_;
            public void setPodcastSeriesId(String value) {
                value.getClass();
                this.bitField0_ |= 1024;
                this.podcastSeriesId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String podcastPodlistId_;
            public void setPodcastPodlistId(String value) {
                value.getClass();
                this.bitField0_ |= 2048;
                this.podcastPodlistId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String podcastEpisodeId_;
            public void setPodcastEpisodeId(String value) {
                value.getClass();
                this.bitField0_ |= 4096;
                this.podcastEpisodeId_ = value;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<ContainerId, ContainerId.Builder> implements ContainerIdOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(ContainerId.DEFAULT_INSTANCE);
                }

                public Builder setTrackId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setTrackId(value);
                    return this;
                }

                public Builder setAlbumId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setAlbumId(value);
                    return this;
                }

                public Builder setRadioSeed(RadioSeed value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setRadioSeed(value);
                    return this;
                }

                public Builder setRadioSeed(RadioSeed.Builder builderForValue) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setRadioSeed(builderForValue.build());
                    return this;
                }

                public Builder setPlaylistId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setPlaylistId(value);
                    return this;
                }

                public Builder setGenreId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setGenreId(value);
                    return this;
                }

                public Builder setArtistId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setArtistId(value);
                    return this;
                }

                public Builder setSituationId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setSituationId(value);
                    return this;
                }

                public Builder setSubSituationId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setSubSituationId(value);
                    return this;
                }

                public Builder setBrowseCategoryId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setBrowseCategoryId(value);
                    return this;
                }

                public Builder setVideoId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setVideoId(value);
                    return this;
                }

                public Builder setPodcastSeriesId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setPodcastSeriesId(value);
                    return this;
                }

                public Builder setPodcastPodlistId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setPodcastPodlistId(value);
                    return this;
                }

                public Builder setPodcastEpisodeId(String value) {
                    copyOnWrite();
                    ((ContainerId) this.instance).setPodcastEpisodeId(value);
                    return this;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new ContainerId();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\t\u0002\u0004\b\u0003\u0005\b\u0004\u0006\b\u0005\u0007\b\u0006\b\b\u0007\t\b\b\n\b\t\u000b\b\n\f\b\u000b\r\b\f", new Object[]{"bitField0_", "trackId_", "albumId_", "radioSeed_", "playlistId_", "genreId_", "artistId_", "situationId_", "subSituationId_", "browseCategoryId_", "videoId_", "podcastSeriesId_", "podcastPodlistId_", "podcastEpisodeId_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ContainerId> parser = PARSER;
                        if (parser == null) {
                            synchronized (ContainerId.class) {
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
                ContainerId containerId = new ContainerId();
                DEFAULT_INSTANCE = containerId;
                GeneratedMessageLite.registerDefaultInstance(ContainerId.class, containerId);
            }

            public static Parser<ContainerId> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }
        }

        /* loaded from: classes2.dex */
        public static final class Container extends GeneratedMessageLite<Container, Container.Builder> implements ContainerOrBuilder {

            private static final Container DEFAULT_INSTANCE;
            private static volatile Parser<Container> PARSER;

            public Container() {
            }

            /* loaded from: classes2.dex */
            public enum ContainerType implements Internal.EnumLite {
                UNKNOWN_CONTAINER_TYPE(0),
                TRACK(1),
                ALBUM(2),
                RADIO(3),
                PLAYLIST(4),
                GENRE(5),
                ARTIST(6),
                SEARCH_TRACKS(7),
                MY_LIBRARY(8),
                TOP_ALL_ACCESS_TRACKS(9),
                SITUATION(10),
                CURATED_RADIO(11),
                SUB_SITUATION(12),
                BROWSE_CATEGORY(13),
                VIDEO(14),
                EPHEMERAL_INSTANT_MIX(15),
                PODCAST_SERIES(16),
                PODCAST_PODLIST(17),
                PODCAST_EPISODE(18);
                
                private static final Internal.EnumLiteMap<ContainerType> internalValueMap = new Internal.EnumLiteMap<ContainerType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ContainerType findValueByNumber(int number) {
                        return ContainerType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static ContainerType forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_CONTAINER_TYPE;
                        case 1:
                            return TRACK;
                        case 2:
                            return ALBUM;
                        case 3:
                            return RADIO;
                        case 4:
                            return PLAYLIST;
                        case 5:
                            return GENRE;
                        case 6:
                            return ARTIST;
                        case 7:
                            return SEARCH_TRACKS;
                        case 8:
                            return MY_LIBRARY;
                        case 9:
                            return TOP_ALL_ACCESS_TRACKS;
                        case 10:
                            return SITUATION;
                        case 11:
                            return CURATED_RADIO;
                        case 12:
                            return SUB_SITUATION;
                        case 13:
                            return BROWSE_CATEGORY;
                        case 14:
                            return VIDEO;
                        case 15:
                            return EPHEMERAL_INSTANT_MIX;
                        case 16:
                            return PODCAST_SERIES;
                        case 17:
                            return PODCAST_PODLIST;
                        case 18:
                            return PODCAST_EPISODE;
                        default:
                            return null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                ContainerType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum PlaylistType implements Internal.EnumLite {
                UNKNOWN_PLAYLIST_TYPE(0),
                THUMBS_UP_PLAYLIST(1),
                RECENTLY_ADDED_PLAYLIST(2),
                STORE_PLAYLIST(3),
                FOLLOWED_PLAYLIST(4),
                SHARED_WITH_ME_PLAYLIST(5),
                USER_CREATED_PLAYLIST(6),
                SOUND_SEARCH_PLAYLIST(7),
                CACHED_MUSIC_PLAYLIST(8);
                
                private static final Internal.EnumLiteMap<PlaylistType> internalValueMap = new Internal.EnumLiteMap<PlaylistType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public PlaylistType findValueByNumber(int number) {
                        return PlaylistType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static PlaylistType forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_PLAYLIST_TYPE;
                        case 1:
                            return THUMBS_UP_PLAYLIST;
                        case 2:
                            return RECENTLY_ADDED_PLAYLIST;
                        case 3:
                            return STORE_PLAYLIST;
                        case 4:
                            return FOLLOWED_PLAYLIST;
                        case 5:
                            return SHARED_WITH_ME_PLAYLIST;
                        case 6:
                            return USER_CREATED_PLAYLIST;
                        case 7:
                            return SOUND_SEARCH_PLAYLIST;
                        case 8:
                            return CACHED_MUSIC_PLAYLIST;
                        default:
                            return null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                PlaylistType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum LibraryView implements Internal.EnumLite {
                UNKNOWN_LIBRARY_VIEW(0),
                ALL_SONGS(1),
                GENRE_VIEW(2),
                ARTIST_VIEW(3),
                ALBUM_VIEW(4),
                SONGS_SUBSCRIPTION(5),
                SONGS_UPLOADED_PURCHASED(6);
                
                private static final Internal.EnumLiteMap<LibraryView> internalValueMap = new Internal.EnumLiteMap<LibraryView>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.LibraryView.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public LibraryView findValueByNumber(int number) {
                        return LibraryView.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static LibraryView forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_LIBRARY_VIEW;
                        case 1:
                            return ALL_SONGS;
                        case 2:
                            return GENRE_VIEW;
                        case 3:
                            return ARTIST_VIEW;
                        case 4:
                            return ALBUM_VIEW;
                        case 5:
                            return SONGS_SUBSCRIPTION;
                        case 6:
                            return SONGS_UPLOADED_PURCHASED;
                        default:
                            return null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                LibraryView(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<Container, Container.Builder> implements ContainerOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(Container.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new Container();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Container> parser = PARSER;
                        if (parser == null) {
                            synchronized (Container.class) {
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
                Container container = new Container();
                DEFAULT_INSTANCE = container;
                GeneratedMessageLite.registerDefaultInstance(Container.class, container);
            }
        }

        /* loaded from: classes2.dex */
        public static final class RadioSeed extends GeneratedMessageLite<RadioSeed, RadioSeed.Builder> implements RadioSeedOrBuilder {








            private static final RadioSeed DEFAULT_INSTANCE;
            private static volatile Parser<RadioSeed> PARSER;
            private int bitField0_;
            private int seedType_;

            private RadioSeed() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSeedType(int value) {
                this.bitField0_ |= 1;
                this.seedType_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String genreId_;
            public void setGenreId(String value) {
                value.getClass();
                this.bitField0_ |= 2;
                this.genreId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String albumMetajamId_;
            public void setAlbumMetajamId(String value) {
                value.getClass();
                this.bitField0_ |= 4;
                this.albumMetajamId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String trackMetajamId_;
            public void setTrackMetajamId(String value) {
                value.getClass();
                this.bitField0_ |= 8;
                this.trackMetajamId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String artistMetajamId_;
            public void setArtistMetajamId(String value) {
                value.getClass();
                this.bitField0_ |= 16;
                this.artistMetajamId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String trackLockerId_;
            public void setTrackLockerId(String value) {
                value.getClass();
                this.bitField0_ |= 32;
                this.trackLockerId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String playlistId_;
            public void setPlaylistId(String value) {
                value.getClass();
                this.bitField0_ |= 64;
                this.playlistId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String curatedStationId_;
            public void setCuratedStationId(String value) {
                value.getClass();
                this.bitField0_ |= 128;
                this.curatedStationId_ = value;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<RadioSeed, RadioSeed.Builder> implements RadioSeedOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(RadioSeed.DEFAULT_INSTANCE);
                }

                public Builder setSeedType(int value) {
                    copyOnWrite();
                    ((RadioSeed) this.instance).setSeedType(value);
                    return this;
                }

                public Builder setGenreId(String value) {
                    copyOnWrite();
                    ((RadioSeed) this.instance).setGenreId(value);
                    return this;
                }

                public Builder setAlbumMetajamId(String value) {
                    copyOnWrite();
                    ((RadioSeed) this.instance).setAlbumMetajamId(value);
                    return this;
                }

                public Builder setTrackMetajamId(String value) {
                    copyOnWrite();
                    ((RadioSeed) this.instance).setTrackMetajamId(value);
                    return this;
                }

                public Builder setArtistMetajamId(String value) {
                    copyOnWrite();
                    ((RadioSeed) this.instance).setArtistMetajamId(value);
                    return this;
                }

                public Builder setTrackLockerId(String value) {
                    copyOnWrite();
                    ((RadioSeed) this.instance).setTrackLockerId(value);
                    return this;
                }

                public Builder setPlaylistId(String value) {
                    copyOnWrite();
                    ((RadioSeed) this.instance).setPlaylistId(value);
                    return this;
                }

                public Builder setCuratedStationId(String value) {
                    copyOnWrite();
                    ((RadioSeed) this.instance).setCuratedStationId(value);
                    return this;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new RadioSeed();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\b\u0002\u0004\b\u0003\u0005\b\u0004\u0006\b\u0005\u0007\b\u0006\b\b\u0007", new Object[]{"bitField0_", "seedType_", "genreId_", "albumMetajamId_", "trackMetajamId_", "artistMetajamId_", "trackLockerId_", "playlistId_", "curatedStationId_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<RadioSeed> parser = PARSER;
                        if (parser == null) {
                            synchronized (RadioSeed.class) {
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
                RadioSeed radioSeed = new RadioSeed();
                DEFAULT_INSTANCE = radioSeed;
                GeneratedMessageLite.registerDefaultInstance(RadioSeed.class, radioSeed);
            }
        }

        /* loaded from: classes2.dex */
        public static final class DetailPageInfo extends GeneratedMessageLite<DetailPageInfo, DetailPageInfo.Builder> implements DetailPageInfoOrBuilder {

            private static final DetailPageInfo DEFAULT_INSTANCE;
            private static volatile Parser<DetailPageInfo> PARSER;

            private DetailPageInfo() {
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<DetailPageInfo, DetailPageInfo.Builder> implements DetailPageInfoOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(DetailPageInfo.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new DetailPageInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<DetailPageInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (DetailPageInfo.class) {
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
                DetailPageInfo detailPageInfo = new DetailPageInfo();
                DEFAULT_INSTANCE = detailPageInfo;
                GeneratedMessageLite.registerDefaultInstance(DetailPageInfo.class, detailPageInfo);
            }

            public static Parser<DetailPageInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }
        }

        /* loaded from: classes2.dex */
        public static final class Card extends GeneratedMessageLite<Card, Card.Builder> implements CardOrBuilder {
            private static final Card DEFAULT_INSTANCE;
            private static volatile Parser<Card> PARSER;

            /* loaded from: classes2.dex */
            public interface CardsCollectionOrBuilder extends MessageLiteOrBuilder {
            }

            public Card() {
            }

            /* loaded from: classes2.dex */
            public enum Size implements Internal.EnumLite {
                UNKNOWN_CARD_SIZE(0),
                SMALL(1),
                MEDIUM(2),
                LARGE(3);
                
                private static final Internal.EnumLiteMap<Size> internalValueMap = new Internal.EnumLiteMap<Size>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.Size.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public Size findValueByNumber(int number) {
                        return Size.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static Size forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value == 3) {
                                    return LARGE;
                                }
                                return null;
                            }
                            return MEDIUM;
                        }
                        return SMALL;
                    }
                    return UNKNOWN_CARD_SIZE;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                Size(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public static final class CardsCollection extends GeneratedMessageLite<CardsCollection, CardsCollection.Builder> implements CardsCollectionOrBuilder {

                private static final CardsCollection DEFAULT_INSTANCE;
                private static volatile Parser<CardsCollection> PARSER;
                private int bitField0_;
                private String collectionType_ = "";
                private int position_;

                private CardsCollection() {
                }

                public String getCollectionType() {
                    return this.collectionType_;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setCollectionType(String value) {
                    value.getClass();
                    this.bitField0_ |= 1;
                    this.collectionType_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPosition(int value) {
                    this.bitField0_ |= 2;
                    this.position_ = value;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<CardsCollection, CardsCollection.Builder> implements CardsCollectionOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(CardsCollection.DEFAULT_INSTANCE);
                    }

                    public Builder setCollectionType(String value) {
                        copyOnWrite();
                        ((CardsCollection) this.instance).setCollectionType(value);
                        return this;
                    }

                    public Builder setPosition(int value) {
                        copyOnWrite();
                        ((CardsCollection) this.instance).setPosition(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new CardsCollection();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\u0004\u0001", new Object[]{"bitField0_", "collectionType_", "position_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<CardsCollection> parser = PARSER;
                            if (parser == null) {
                                synchronized (CardsCollection.class) {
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
                    CardsCollection cardsCollection = new CardsCollection();
                    DEFAULT_INSTANCE = cardsCollection;
                    GeneratedMessageLite.registerDefaultInstance(CardsCollection.class, cardsCollection);
                }

                public static Parser<CardsCollection> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<Card, Card.Builder> implements CardOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(Card.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new Card();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Card> parser = PARSER;
                        if (parser == null) {
                            synchronized (Card.class) {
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
                Card card = new Card();
                DEFAULT_INSTANCE = card;
                GeneratedMessageLite.registerDefaultInstance(Card.class, card);
            }
        }

        /* loaded from: classes2.dex */
        public static final class Intent extends GeneratedMessageLite<Intent, Intent.Builder> implements IntentOrBuilder {




            private static final Intent DEFAULT_INSTANCE;
            private static volatile Parser<Intent> PARSER;
            private int bitField0_;
            private int extraMediaFocus_;

            private Intent() {
            }

            /* loaded from: classes2.dex */
            public enum MediaFocus implements Internal.EnumLite {
                UNKNOWN(0),
                ANYTHING(1),
                GENRE(2),
                ARTIST(3),
                ALBUM(4),
                TRACK(5),
                PLAYLIST(6);
                
                private static final Internal.EnumLiteMap<MediaFocus> internalValueMap = new Internal.EnumLiteMap<MediaFocus>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.MediaFocus.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public MediaFocus findValueByNumber(int number) {
                        return MediaFocus.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static MediaFocus forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN;
                        case 1:
                            return ANYTHING;
                        case 2:
                            return GENRE;
                        case 3:
                            return ARTIST;
                        case 4:
                            return ALBUM;
                        case 5:
                            return TRACK;
                        case 6:
                            return PLAYLIST;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return MediaFocusVerifier.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class MediaFocusVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new MediaFocusVerifier();

                    private MediaFocusVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return MediaFocus.forNumber(number) != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                MediaFocus(int value) {
                    this.value = value;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String action_;
            public void setAction(String value) {
                value.getClass();
                this.bitField0_ |= 1;
                this.action_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String voiceQuery_;
            public void setVoiceQuery(String value) {
                value.getClass();
                this.bitField0_ |= 2;
                this.voiceQuery_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            private String voiceQueryDeepLink_;
            public void setVoiceQueryDeepLink(String value) {
                value.getClass();
                this.bitField0_ |= 4;
                this.voiceQueryDeepLink_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setExtraMediaFocus(MediaFocus value) {
                this.extraMediaFocus_ = value.getNumber();
                this.bitField0_ |= 8;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<Intent, Intent.Builder> implements IntentOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(Intent.DEFAULT_INSTANCE);
                }

                public Builder setAction(String value) {
                    copyOnWrite();
                    ((Intent) this.instance).setAction(value);
                    return this;
                }

                public Builder setVoiceQuery(String value) {
                    copyOnWrite();
                    ((Intent) this.instance).setVoiceQuery(value);
                    return this;
                }

                public Builder setVoiceQueryDeepLink(String value) {
                    copyOnWrite();
                    ((Intent) this.instance).setVoiceQueryDeepLink(value);
                    return this;
                }

                public Builder setExtraMediaFocus(MediaFocus value) {
                    copyOnWrite();
                    ((Intent) this.instance).setExtraMediaFocus(value);
                    return this;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new Intent();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\b\u0002\u0004\f\u0003", new Object[]{"bitField0_", "action_", "voiceQuery_", "voiceQueryDeepLink_", "extraMediaFocus_", MediaFocus.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Intent> parser = PARSER;
                        if (parser == null) {
                            synchronized (Intent.class) {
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
                Intent intent = new Intent();
                DEFAULT_INSTANCE = intent;
                GeneratedMessageLite.registerDefaultInstance(Intent.class, intent);
            }

            public static Parser<Intent> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }
        }

        /* loaded from: classes2.dex */
        public static final class PlayerEventInfo extends GeneratedMessageLite<PlayerEventInfo, PlayerEventInfo.Builder> implements PlayerEventInfoOrBuilder {
            private static final PlayerEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<PlayerEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public interface LoadingInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface PlayInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface PlaybackErrorInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface RatingInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface SeekInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface SideloadedTrackInfoOrBuilder extends MessageLiteOrBuilder {
            }

            public PlayerEventInfo() {
            }

            /* loaded from: classes2.dex */
            public enum PlayerEventType implements Internal.EnumLite {
                UNKNOWN_PLAYER_EVENT_TYPE(0),
                PLAY(1),
                STOP(2),
                SKIP_FORWARD(3),
                ERROR(4),
                SEEK(5),
                RATING(6),
                LOADING(7);
                
                private static final Internal.EnumLiteMap<PlayerEventType> internalValueMap = new Internal.EnumLiteMap<PlayerEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public PlayerEventType findValueByNumber(int number) {
                        return PlayerEventType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static PlayerEventType forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_PLAYER_EVENT_TYPE;
                        case 1:
                            return PLAY;
                        case 2:
                            return STOP;
                        case 3:
                            return SKIP_FORWARD;
                        case 4:
                            return ERROR;
                        case 5:
                            return SEEK;
                        case 6:
                            return RATING;
                        case 7:
                            return LOADING;
                        default:
                            return null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                PlayerEventType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public static final class SideloadedTrackInfo extends GeneratedMessageLite<SideloadedTrackInfo, SideloadedTrackInfo.Builder> implements SideloadedTrackInfoOrBuilder {
                private static final SideloadedTrackInfo DEFAULT_INSTANCE;
                private static volatile Parser<SideloadedTrackInfo> PARSER;
                private int bitField0_;
                private int matchStatus_;
                private int trackInfoCase_;
                private Object trackInfo_;

                /* loaded from: classes2.dex */
                public interface SideloadedMetadataOrBuilder extends MessageLiteOrBuilder {
                }

                private SideloadedTrackInfo() {
                }

                /* loaded from: classes2.dex */
                public enum MetajamMatchStatus implements Internal.EnumLite {
                    UNSYNCED(0);
                    
                    private static final Internal.EnumLiteMap<MetajamMatchStatus> internalValueMap = new Internal.EnumLiteMap<MetajamMatchStatus>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo.MetajamMatchStatus.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public MetajamMatchStatus findValueByNumber(int number) {
                            return MetajamMatchStatus.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static MetajamMatchStatus forNumber(int value) {
                        if (value == 0) {
                            return UNSYNCED;
                        }
                        return null;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return MetajamMatchStatusVerifier.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class MetajamMatchStatusVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new MetajamMatchStatusVerifier();

                        private MetajamMatchStatusVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return MetajamMatchStatus.forNumber(number) != null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    MetajamMatchStatus(int value) {
                        this.value = value;
                    }
                }

                /* loaded from: classes2.dex */
                public static final class SideloadedMetadata extends GeneratedMessageLite<SideloadedMetadata, SideloadedMetadata.Builder> implements SideloadedMetadataOrBuilder {




                    private static final SideloadedMetadata DEFAULT_INSTANCE;
                    private static volatile Parser<SideloadedMetadata> PARSER;
                    private int bitField0_;

                    private SideloadedMetadata() {
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    private String title_;
                    public void setTitle(String value) {
                        value.getClass();
                        this.bitField0_ |= 1;
                        this.title_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    private String album_;
                    public void setAlbum(String value) {
                        value.getClass();
                        this.bitField0_ |= 2;
                        this.album_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    private String artist_;
                    public void setArtist(String value) {
                        value.getClass();
                        this.bitField0_ |= 4;
                        this.artist_ = value;
                    }

                    public static Builder newBuilder() {
                        return DEFAULT_INSTANCE.createBuilder();
                    }

                    /* loaded from: classes2.dex */
                    public static final class Builder extends GeneratedMessageLite.Builder<SideloadedMetadata, SideloadedMetadata.Builder> implements SideloadedMetadataOrBuilder {
                        public com.google.protobuf.GeneratedMessageLite instance;

                        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                            this();
                        }

                        private Builder() {
                            super(SideloadedMetadata.DEFAULT_INSTANCE);
                        }

                        public Builder setTitle(String value) {
                            copyOnWrite();
                            ((SideloadedMetadata) this.instance).setTitle(value);
                            return this;
                        }

                        public Builder setAlbum(String value) {
                            copyOnWrite();
                            ((SideloadedMetadata) this.instance).setAlbum(value);
                            return this;
                        }

                        public Builder setArtist(String value) {
                            copyOnWrite();
                            ((SideloadedMetadata) this.instance).setArtist(value);
                            return this;
                        }
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                            case 1:
                                return new SideloadedMetadata();
                            case 2:
                                return new Builder(null);
                            case 3:
                                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\b\u0002", new Object[]{"bitField0_", "title_", "album_", "artist_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<SideloadedMetadata> parser = PARSER;
                                if (parser == null) {
                                    synchronized (SideloadedMetadata.class) {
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
                        SideloadedMetadata sideloadedMetadata = new SideloadedMetadata();
                        DEFAULT_INSTANCE = sideloadedMetadata;
                        GeneratedMessageLite.registerDefaultInstance(SideloadedMetadata.class, sideloadedMetadata);
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setMatchStatus(MetajamMatchStatus value) {
                    this.matchStatus_ = value.getNumber();
                    this.bitField0_ |= 2;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setSideloadedMetadata(SideloadedMetadata value) {
                    value.getClass();
                    this.trackInfo_ = value;
                    this.trackInfoCase_ = 3;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<SideloadedTrackInfo, SideloadedTrackInfo.Builder> implements SideloadedTrackInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(SideloadedTrackInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setMatchStatus(MetajamMatchStatus value) {
                        copyOnWrite();
                        ((SideloadedTrackInfo) this.instance).setMatchStatus(value);
                        return this;
                    }

                    public Builder setSideloadedMetadata(SideloadedMetadata.Builder builderForValue) {
                        copyOnWrite();
                        ((SideloadedTrackInfo) this.instance).setSideloadedMetadata(builderForValue.build());
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new SideloadedTrackInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0001\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002\f\u0001\u0003<\u0000", new Object[]{"trackInfo_", "trackInfoCase_", "bitField0_", "matchStatus_", MetajamMatchStatus.internalGetVerifier(), SideloadedMetadata.class});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<SideloadedTrackInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (SideloadedTrackInfo.class) {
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
                    SideloadedTrackInfo sideloadedTrackInfo = new SideloadedTrackInfo();
                    DEFAULT_INSTANCE = sideloadedTrackInfo;
                    GeneratedMessageLite.registerDefaultInstance(SideloadedTrackInfo.class, sideloadedTrackInfo);
                }

                public static Parser<SideloadedTrackInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class PlayInfo extends GeneratedMessageLite<PlayInfo, PlayInfo.Builder> implements PlayInfoOrBuilder {

                private static final PlayInfo DEFAULT_INSTANCE;
                private static volatile Parser<PlayInfo> PARSER;

                public PlayInfo() {
                }

                /* loaded from: classes2.dex */
                public enum PlaybackReason implements Internal.EnumLite {
                    UNKNOWN(0),
                    AUTO_NEXT(1),
                    AUTO_SKIP_ERROR(2),
                    USER_EXPLICIT(3),
                    USER_NEXT(4),
                    FIRST_IN_CONTAINER(5),
                    AUDIO_AD(6),
                    AUTOPLAY(8);
                    
                    private static final Internal.EnumLiteMap<PlaybackReason> internalValueMap = new Internal.EnumLiteMap<PlaybackReason>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public PlaybackReason findValueByNumber(int number) {
                            return PlaybackReason.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static PlaybackReason forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN;
                            case 1:
                                return AUTO_NEXT;
                            case 2:
                                return AUTO_SKIP_ERROR;
                            case 3:
                                return USER_EXPLICIT;
                            case 4:
                                return USER_NEXT;
                            case 5:
                                return FIRST_IN_CONTAINER;
                            case 6:
                                return AUDIO_AD;
                            case 7:
                            default:
                                return null;
                            case 8:
                                return AUTOPLAY;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    PlaybackReason(int value) {
                        this.value = value;
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<PlayInfo, PlayInfo.Builder> implements PlayInfoOrBuilder {
                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(PlayInfo.DEFAULT_INSTANCE);
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new PlayInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<PlayInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (PlayInfo.class) {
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
                    PlayInfo playInfo = new PlayInfo();
                    DEFAULT_INSTANCE = playInfo;
                    GeneratedMessageLite.registerDefaultInstance(PlayInfo.class, playInfo);
                }
            }

            /* loaded from: classes2.dex */
            public static final class SeekInfo extends GeneratedMessageLite<SeekInfo, SeekInfo.Builder> implements SeekInfoOrBuilder {

                private static final SeekInfo DEFAULT_INSTANCE;
                private static volatile Parser<SeekInfo> PARSER;
                private int bitField0_;
                private int newPlaybackPositionMillis_;
                private int playbackPositionMillis_;

                private SeekInfo() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPlaybackPositionMillis(int value) {
                    this.bitField0_ |= 1;
                    this.playbackPositionMillis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setNewPlaybackPositionMillis(int value) {
                    this.bitField0_ |= 2;
                    this.newPlaybackPositionMillis_ = value;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<SeekInfo, SeekInfo.Builder> implements SeekInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(SeekInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setPlaybackPositionMillis(int value) {
                        copyOnWrite();
                        ((SeekInfo) this.instance).setPlaybackPositionMillis(value);
                        return this;
                    }

                    public Builder setNewPlaybackPositionMillis(int value) {
                        copyOnWrite();
                        ((SeekInfo) this.instance).setNewPlaybackPositionMillis(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new SeekInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001", new Object[]{"bitField0_", "playbackPositionMillis_", "newPlaybackPositionMillis_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<SeekInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (SeekInfo.class) {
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
                    SeekInfo seekInfo = new SeekInfo();
                    DEFAULT_INSTANCE = seekInfo;
                    GeneratedMessageLite.registerDefaultInstance(SeekInfo.class, seekInfo);
                }

                public static Parser<SeekInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class PlaybackErrorInfo extends GeneratedMessageLite<PlaybackErrorInfo, PlaybackErrorInfo.Builder> implements PlaybackErrorInfoOrBuilder {


                private static final PlaybackErrorInfo DEFAULT_INSTANCE;
                private static volatile Parser<PlaybackErrorInfo> PARSER;
                private int bitField0_;
                private int networkSpeedKbps_;
                private int networkSubtype_;
                private int networkType_;
                private int playbackErrorCode_;
                private int playbackPositionMillis_;

                private PlaybackErrorInfo() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String failingUrl_;
                public void setFailingUrl(String value) {
                    value.getClass();
                    this.bitField0_ |= 1;
                    this.failingUrl_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPlaybackPositionMillis(int value) {
                    this.bitField0_ |= 2;
                    this.playbackPositionMillis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPlaybackErrorCode(PlayerError.Type value) {
                    this.playbackErrorCode_ = value.getNumber();
                    this.bitField0_ |= 8;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setNetworkSpeedKbps(int value) {
                    this.bitField0_ |= 256;
                    this.networkSpeedKbps_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setNetworkType(DownloadEventInfo.NetworkType value) {
                    this.networkType_ = value.getNumber();
                    this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setNetworkSubtype(DownloadEventInfo.NetworkSubtype value) {
                    this.networkSubtype_ = value.getNumber();
                    this.bitField0_ |= 1024;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<PlaybackErrorInfo, PlaybackErrorInfo.Builder> implements PlaybackErrorInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(PlaybackErrorInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setFailingUrl(String value) {
                        copyOnWrite();
                        ((PlaybackErrorInfo) this.instance).setFailingUrl(value);
                        return this;
                    }

                    public Builder setPlaybackPositionMillis(int value) {
                        copyOnWrite();
                        ((PlaybackErrorInfo) this.instance).setPlaybackPositionMillis(value);
                        return this;
                    }

                    public Builder setPlaybackErrorCode(PlayerError.Type value) {
                        copyOnWrite();
                        ((PlaybackErrorInfo) this.instance).setPlaybackErrorCode(value);
                        return this;
                    }

                    public Builder setNetworkSpeedKbps(int value) {
                        copyOnWrite();
                        ((PlaybackErrorInfo) this.instance).setNetworkSpeedKbps(value);
                        return this;
                    }

                    public Builder setNetworkType(DownloadEventInfo.NetworkType value) {
                        copyOnWrite();
                        ((PlaybackErrorInfo) this.instance).setNetworkType(value);
                        return this;
                    }

                    public Builder setNetworkSubtype(DownloadEventInfo.NetworkSubtype value) {
                        copyOnWrite();
                        ((PlaybackErrorInfo) this.instance).setNetworkSubtype(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new PlaybackErrorInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u000b\u0006\u0000\u0000\u0000\u0001\b\u0000\u0002\u0004\u0001\u0004\f\u0003\t\u0004\b\n\f\t\u000b\f\n", new Object[]{"bitField0_", "failingUrl_", "playbackPositionMillis_", "playbackErrorCode_", PlayerError.Type.internalGetVerifier(), "networkSpeedKbps_", "networkType_", DownloadEventInfo.NetworkType.internalGetVerifier(), "networkSubtype_", DownloadEventInfo.NetworkSubtype.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<PlaybackErrorInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (PlaybackErrorInfo.class) {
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
                    PlaybackErrorInfo playbackErrorInfo = new PlaybackErrorInfo();
                    DEFAULT_INSTANCE = playbackErrorInfo;
                    GeneratedMessageLite.registerDefaultInstance(PlaybackErrorInfo.class, playbackErrorInfo);
                }

                public static Parser<PlaybackErrorInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class RatingInfo extends GeneratedMessageLite<RatingInfo, RatingInfo.Builder> implements RatingInfoOrBuilder {

                private static final RatingInfo DEFAULT_INSTANCE;
                private static volatile Parser<RatingInfo> PARSER;

                private RatingInfo() {
                }

                /* loaded from: classes2.dex */
                public enum Rating implements Internal.EnumLite {
                    UNKNOWN(0),
                    ONE_STAR(1),
                    TWO_STARS(2),
                    THREE_STARS(3),
                    FOUR_STARS(4),
                    FIVE_STARS(5);
                    
                    private static final Internal.EnumLiteMap<Rating> internalValueMap = new Internal.EnumLiteMap<Rating>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public Rating findValueByNumber(int number) {
                            return Rating.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static Rating forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value != 2) {
                                    if (value != 3) {
                                        if (value != 4) {
                                            if (value == 5) {
                                                return FIVE_STARS;
                                            }
                                            return null;
                                        }
                                        return FOUR_STARS;
                                    }
                                    return THREE_STARS;
                                }
                                return TWO_STARS;
                            }
                            return ONE_STAR;
                        }
                        return UNKNOWN;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    Rating(int value) {
                        this.value = value;
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<RatingInfo, RatingInfo.Builder> implements RatingInfoOrBuilder {
                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(RatingInfo.DEFAULT_INSTANCE);
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new RatingInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<RatingInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (RatingInfo.class) {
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
                    RatingInfo ratingInfo = new RatingInfo();
                    DEFAULT_INSTANCE = ratingInfo;
                    GeneratedMessageLite.registerDefaultInstance(RatingInfo.class, ratingInfo);
                }
            }

            /* loaded from: classes2.dex */
            public static final class LoadingInfo extends GeneratedMessageLite<LoadingInfo, LoadingInfo.Builder> implements LoadingInfoOrBuilder {

                private static final LoadingInfo DEFAULT_INSTANCE;
                private static volatile Parser<LoadingInfo> PARSER;

                private LoadingInfo() {
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<LoadingInfo, LoadingInfo.Builder> implements LoadingInfoOrBuilder {
                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(LoadingInfo.DEFAULT_INSTANCE);
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new LoadingInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<LoadingInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (LoadingInfo.class) {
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
                    LoadingInfo loadingInfo = new LoadingInfo();
                    DEFAULT_INSTANCE = loadingInfo;
                    GeneratedMessageLite.registerDefaultInstance(LoadingInfo.class, loadingInfo);
                }

                public static Parser<LoadingInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<PlayerEventInfo, PlayerEventInfo.Builder> implements PlayerEventInfoOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(PlayerEventInfo.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new PlayerEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<PlayerEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (PlayerEventInfo.class) {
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
                PlayerEventInfo playerEventInfo = new PlayerEventInfo();
                DEFAULT_INSTANCE = playerEventInfo;
                GeneratedMessageLite.registerDefaultInstance(PlayerEventInfo.class, playerEventInfo);
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SkipForwardInfo extends ExtendableMessageNano<SkipForwardInfo> {
                public SkipForwardInfo clear() {
                    return this;
                }
                @Override
                public SkipForwardInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class StopInfo extends ExtendableMessageNano<StopInfo> {
                public StopInfo clear() {
                    return this;
                }
                @Override
                public StopInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class QueueEventInfo extends GeneratedMessageLite<QueueEventInfo, QueueEventInfo.Builder> implements QueueEventInfoOrBuilder {
            private static final QueueEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<QueueEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public interface StationGetFeedMaxInfoOrBuilder extends MessageLiteOrBuilder {
            }

            public QueueEventInfo() {
            }

            /* loaded from: classes2.dex */
            public enum QueueEventType implements Internal.EnumLite {
                UNKNOWN_QUEUE_EVENT_TYPE(0),
                SINGLE_TRACK_REMOVED(1),
                MULTIPLE_TRACKS_REMOVED(2),
                TRACKS_ADDED(3),
                STATION_REFRESHED(4),
                STATION_GET_FEED_MAX(5);
                
                private static final Internal.EnumLiteMap<QueueEventType> internalValueMap = new Internal.EnumLiteMap<QueueEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public QueueEventType findValueByNumber(int number) {
                        return QueueEventType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static QueueEventType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value != 4) {
                                        if (value == 5) {
                                            return STATION_GET_FEED_MAX;
                                        }
                                        return null;
                                    }
                                    return STATION_REFRESHED;
                                }
                                return TRACKS_ADDED;
                            }
                            return MULTIPLE_TRACKS_REMOVED;
                        }
                        return SINGLE_TRACK_REMOVED;
                    }
                    return UNKNOWN_QUEUE_EVENT_TYPE;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                QueueEventType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public static final class StationGetFeedMaxInfo extends GeneratedMessageLite<StationGetFeedMaxInfo, StationGetFeedMaxInfo.Builder> implements StationGetFeedMaxInfoOrBuilder {

                private static final StationGetFeedMaxInfo DEFAULT_INSTANCE;
                private static volatile Parser<StationGetFeedMaxInfo> PARSER;

                private StationGetFeedMaxInfo() {
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<StationGetFeedMaxInfo, StationGetFeedMaxInfo.Builder> implements StationGetFeedMaxInfoOrBuilder {
                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(StationGetFeedMaxInfo.DEFAULT_INSTANCE);
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new StationGetFeedMaxInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<StationGetFeedMaxInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (StationGetFeedMaxInfo.class) {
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
                    StationGetFeedMaxInfo stationGetFeedMaxInfo = new StationGetFeedMaxInfo();
                    DEFAULT_INSTANCE = stationGetFeedMaxInfo;
                    GeneratedMessageLite.registerDefaultInstance(StationGetFeedMaxInfo.class, stationGetFeedMaxInfo);
                }

                public static Parser<StationGetFeedMaxInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<QueueEventInfo, QueueEventInfo.Builder> implements QueueEventInfoOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(QueueEventInfo.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new QueueEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<QueueEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (QueueEventInfo.class) {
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
                QueueEventInfo queueEventInfo = new QueueEventInfo();
                DEFAULT_INSTANCE = queueEventInfo;
                GeneratedMessageLite.registerDefaultInstance(QueueEventInfo.class, queueEventInfo);
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class MultipleTracksRemovedInfo extends ExtendableMessageNano<MultipleTracksRemovedInfo> {
                public MultipleTracksRemovedInfo clear() {
                    return this;
                }
                @Override
                public MultipleTracksRemovedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SingleTrackRemovedInfo extends ExtendableMessageNano<SingleTrackRemovedInfo> {
                public SingleTrackRemovedInfo clear() {
                    return this;
                }
                @Override
                public SingleTrackRemovedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class StationRefreshedInfo extends ExtendableMessageNano<StationRefreshedInfo> {
                public StationRefreshedInfo clear() {
                    return this;
                }
                @Override
                public StationRefreshedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class TracksAddedInfo extends ExtendableMessageNano<TracksAddedInfo> {
                public TracksAddedInfo clear() {
                    return this;
                }
                @Override
                public TracksAddedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class NavigationEventInfo extends GeneratedMessageLite<NavigationEventInfo, NavigationEventInfo.Builder> implements NavigationEventInfoOrBuilder {
            private static final NavigationEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<NavigationEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public interface AutoplayEventInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface DurableDeepLinkInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface NavbarItemClickedInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface PlaylistInteractionInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface PreviewPlayerEventInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface SearchInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface SoundSearchInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface UpsellClickedInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface YouTubeVideoWatchedInfoOrBuilder extends MessageLiteOrBuilder {
            }

            public NavigationEventInfo() {
            }

            /* loaded from: classes2.dex */
            public enum NavigationEventType implements Internal.EnumLite {
                UNKNOWN_NAVIGATION_EVENT_TYPE(0),
                APP_STARTED(1),
                OPENED_LEFT_NAVBAR(2),
                NAVBAR_ITEM_CLICKED(3),
                MAIN_SECTION_PAGE_VIEW(4),
                LISTEN_NOW_CARDS_FETCH(5),
                WEB_RADIO_PAGE_VIEW(6),
                DEVICE_RADIO_PAGE_VIEW(7),
                EXPLORE_PAGE_VIEW(8),
                SEARCH(9),
                TOGGLED_ON_DEVICE(10),
                LISTEN_NOW_CARD_CLICKED(11),
                YOUTUBE_VIDEO_WATCHED(12),
                CARDS_IMPRESSION(13),
                CARD_CLICKED(14),
                SOUND_SEARCH(15),
                UPSELL_CLICKED(16),
                AUTOPLAY_EVENT(17),
                PREVIEW_PLAYER_EVENT(18),
                PLAYLIST_INTERACTION(19);
                
                private static final Internal.EnumLiteMap<NavigationEventType> internalValueMap = new Internal.EnumLiteMap<NavigationEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public NavigationEventType findValueByNumber(int number) {
                        return NavigationEventType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static NavigationEventType forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_NAVIGATION_EVENT_TYPE;
                        case 1:
                            return APP_STARTED;
                        case 2:
                            return OPENED_LEFT_NAVBAR;
                        case 3:
                            return NAVBAR_ITEM_CLICKED;
                        case 4:
                            return MAIN_SECTION_PAGE_VIEW;
                        case 5:
                            return LISTEN_NOW_CARDS_FETCH;
                        case 6:
                            return WEB_RADIO_PAGE_VIEW;
                        case 7:
                            return DEVICE_RADIO_PAGE_VIEW;
                        case 8:
                            return EXPLORE_PAGE_VIEW;
                        case 9:
                            return SEARCH;
                        case 10:
                            return TOGGLED_ON_DEVICE;
                        case 11:
                            return LISTEN_NOW_CARD_CLICKED;
                        case 12:
                            return YOUTUBE_VIDEO_WATCHED;
                        case 13:
                            return CARDS_IMPRESSION;
                        case 14:
                            return CARD_CLICKED;
                        case 15:
                            return SOUND_SEARCH;
                        case 16:
                            return UPSELL_CLICKED;
                        case 17:
                            return AUTOPLAY_EVENT;
                        case 18:
                            return PREVIEW_PLAYER_EVENT;
                        case 19:
                            return PLAYLIST_INTERACTION;
                        default:
                            return null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                NavigationEventType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum ClickedOption implements Internal.EnumLite {
                UNKNOWN_CLICKED_OPTION(0),
                PLAY_ICON(1),
                START_RADIO(2),
                SHUFFLE(3),
                SHUFFLE_ARTIST(4),
                PLAY_NEXT(5),
                ADD_TO_QUEUE(6),
                ADD_TO_PLAYLIST(7),
                DOWNLOAD(8),
                GO_TO_ARTIST(9),
                GO_TO_ALBUM(10),
                ADD_TO_MY_LIBRARY(11),
                REMOVE_FROM_MY_LIBRARY(12),
                SHARE(13),
                SUBSCRIBE_TO_PLAYLIST(14),
                EDIT_PLAYLIST(15),
                BUY(16),
                SHOP_ARTIST(17),
                WATCH_VIDEO(18),
                NOT_INTERESTED(19),
                DELETE(20),
                START_WS_INSTANT_MIX(21),
                EDIT_ALBUM(22),
                UNSUBSCRIBE_FROM_PLAYLIST(23),
                REMOVE_FROM_QUEUE(24);
                
                private static final Internal.EnumLiteMap<ClickedOption> internalValueMap = new Internal.EnumLiteMap<ClickedOption>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ClickedOption findValueByNumber(int number) {
                        return ClickedOption.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static ClickedOption forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_CLICKED_OPTION;
                        case 1:
                            return PLAY_ICON;
                        case 2:
                            return START_RADIO;
                        case 3:
                            return SHUFFLE;
                        case 4:
                            return SHUFFLE_ARTIST;
                        case 5:
                            return PLAY_NEXT;
                        case 6:
                            return ADD_TO_QUEUE;
                        case 7:
                            return ADD_TO_PLAYLIST;
                        case 8:
                            return DOWNLOAD;
                        case 9:
                            return GO_TO_ARTIST;
                        case 10:
                            return GO_TO_ALBUM;
                        case 11:
                            return ADD_TO_MY_LIBRARY;
                        case 12:
                            return REMOVE_FROM_MY_LIBRARY;
                        case 13:
                            return SHARE;
                        case 14:
                            return SUBSCRIBE_TO_PLAYLIST;
                        case 15:
                            return EDIT_PLAYLIST;
                        case 16:
                            return BUY;
                        case 17:
                            return SHOP_ARTIST;
                        case 18:
                            return WATCH_VIDEO;
                        case 19:
                            return NOT_INTERESTED;
                        case 20:
                            return DELETE;
                        case 21:
                            return START_WS_INSTANT_MIX;
                        case 22:
                            return EDIT_ALBUM;
                        case 23:
                            return UNSUBSCRIBE_FROM_PLAYLIST;
                        case 24:
                            return REMOVE_FROM_QUEUE;
                        default:
                            return null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                ClickedOption(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public static final class DurableDeepLinkInfo extends GeneratedMessageLite<DurableDeepLinkInfo, DurableDeepLinkInfo.Builder> implements DurableDeepLinkInfoOrBuilder {


                private static final DurableDeepLinkInfo DEFAULT_INSTANCE;
                private static volatile Parser<DurableDeepLinkInfo> PARSER;
                private int bitField0_;
                private boolean openedFromAppStore_;

                private DurableDeepLinkInfo() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setOpenedFromAppStore(boolean value) {
                    this.bitField0_ |= 1;
                    this.openedFromAppStore_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String invitationId_;
                public void setInvitationId(String value) {
                    value.getClass();
                    this.bitField0_ |= 2;
                    this.invitationId_ = value;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<DurableDeepLinkInfo, DurableDeepLinkInfo.Builder> implements DurableDeepLinkInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(DurableDeepLinkInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setOpenedFromAppStore(boolean value) {
                        copyOnWrite();
                        ((DurableDeepLinkInfo) this.instance).setOpenedFromAppStore(value);
                        return this;
                    }

                    public Builder setInvitationId(String value) {
                        copyOnWrite();
                        ((DurableDeepLinkInfo) this.instance).setInvitationId(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new DurableDeepLinkInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0000\u0002\b\u0001", new Object[]{"bitField0_", "openedFromAppStore_", "invitationId_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<DurableDeepLinkInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (DurableDeepLinkInfo.class) {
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
                    DurableDeepLinkInfo durableDeepLinkInfo = new DurableDeepLinkInfo();
                    DEFAULT_INSTANCE = durableDeepLinkInfo;
                    GeneratedMessageLite.registerDefaultInstance(DurableDeepLinkInfo.class, durableDeepLinkInfo);
                }

                public static Parser<DurableDeepLinkInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class NavbarItemClickedInfo extends GeneratedMessageLite<NavbarItemClickedInfo, NavbarItemClickedInfo.Builder> implements NavbarItemClickedInfoOrBuilder {

                private static final NavbarItemClickedInfo DEFAULT_INSTANCE;
                private static volatile Parser<NavbarItemClickedInfo> PARSER;
                private int bitField0_;
                private int section_;

                private NavbarItemClickedInfo() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setSection(Section value) {
                    this.section_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<NavbarItemClickedInfo, NavbarItemClickedInfo.Builder> implements NavbarItemClickedInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(NavbarItemClickedInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setSection(Section value) {
                        copyOnWrite();
                        ((NavbarItemClickedInfo) this.instance).setSection(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new NavbarItemClickedInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"bitField0_", "section_", Section.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<NavbarItemClickedInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (NavbarItemClickedInfo.class) {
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
                    NavbarItemClickedInfo navbarItemClickedInfo = new NavbarItemClickedInfo();
                    DEFAULT_INSTANCE = navbarItemClickedInfo;
                    GeneratedMessageLite.registerDefaultInstance(NavbarItemClickedInfo.class, navbarItemClickedInfo);
                }

                public static Parser<NavbarItemClickedInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class SearchInfo extends GeneratedMessageLite<SearchInfo, SearchInfo.Builder> implements SearchInfoOrBuilder {
                private static final SearchInfo DEFAULT_INSTANCE;
                private static volatile Parser<SearchInfo> PARSER;

                /* loaded from: classes2.dex */
                public interface ExplicitSearchQueryInfoOrBuilder extends MessageLiteOrBuilder {
                }

                /* loaded from: classes2.dex */
                public interface SuggestionInfoOrBuilder extends MessageLiteOrBuilder {
                }

                public SearchInfo() {
                }

                /* loaded from: classes2.dex */
                public enum SearchEventType implements Internal.EnumLite {
                    UNKNOWN_SEARCH_EVENT_TYPE(0),
                    EXPLICIT_SEARCH_QUERY(1),
                    SEARCH_SUGGESTION_CLICKED(2),
                    SEARCH_BAR_SELECTED(3),
                    TOP_CHARTS_ICING_REFERRAL(4),
                    SEARCH_RESULTS_SHOWN(5);
                    
                    private static final Internal.EnumLiteMap<SearchEventType> internalValueMap = new Internal.EnumLiteMap<SearchEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public SearchEventType findValueByNumber(int number) {
                            return SearchEventType.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static SearchEventType forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value != 2) {
                                    if (value != 3) {
                                        if (value != 4) {
                                            if (value == 5) {
                                                return SEARCH_RESULTS_SHOWN;
                                            }
                                            return null;
                                        }
                                        return TOP_CHARTS_ICING_REFERRAL;
                                    }
                                    return SEARCH_BAR_SELECTED;
                                }
                                return SEARCH_SUGGESTION_CLICKED;
                            }
                            return EXPLICIT_SEARCH_QUERY;
                        }
                        return UNKNOWN_SEARCH_EVENT_TYPE;
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    SearchEventType(int value) {
                        this.value = value;
                    }
                }

                /* loaded from: classes2.dex */
                public static final class ExplicitSearchQueryInfo extends GeneratedMessageLite<ExplicitSearchQueryInfo, ExplicitSearchQueryInfo.Builder> implements ExplicitSearchQueryInfoOrBuilder {


                    private static final ExplicitSearchQueryInfo DEFAULT_INSTANCE;
                    private static volatile Parser<ExplicitSearchQueryInfo> PARSER;
                    private int bitField0_;

                    private ExplicitSearchQueryInfo() {
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    private String explicitSearchQuery_;
                    public void setExplicitSearchQuery(String value) {
                        value.getClass();
                        this.bitField0_ |= 1;
                        this.explicitSearchQuery_ = value;
                    }

                    public static Builder newBuilder() {
                        return DEFAULT_INSTANCE.createBuilder();
                    }

                    /* loaded from: classes2.dex */
                    public static final class Builder extends GeneratedMessageLite.Builder<ExplicitSearchQueryInfo, ExplicitSearchQueryInfo.Builder> implements ExplicitSearchQueryInfoOrBuilder {
                        public com.google.protobuf.GeneratedMessageLite instance;

                        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                            this();
                        }

                        private Builder() {
                            super(ExplicitSearchQueryInfo.DEFAULT_INSTANCE);
                        }

                        public Builder setExplicitSearchQuery(String value) {
                            copyOnWrite();
                            ((ExplicitSearchQueryInfo) this.instance).setExplicitSearchQuery(value);
                            return this;
                        }
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                            case 1:
                                return new ExplicitSearchQueryInfo();
                            case 2:
                                return new Builder(null);
                            case 3:
                                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\b\u0000", new Object[]{"bitField0_", "explicitSearchQuery_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<ExplicitSearchQueryInfo> parser = PARSER;
                                if (parser == null) {
                                    synchronized (ExplicitSearchQueryInfo.class) {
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
                        ExplicitSearchQueryInfo explicitSearchQueryInfo = new ExplicitSearchQueryInfo();
                        DEFAULT_INSTANCE = explicitSearchQueryInfo;
                        GeneratedMessageLite.registerDefaultInstance(ExplicitSearchQueryInfo.class, explicitSearchQueryInfo);
                    }

                    public static Parser<ExplicitSearchQueryInfo> parser() {
                        return DEFAULT_INSTANCE.getParserForType();
                    }
                }

                /* loaded from: classes2.dex */
                public static final class SuggestionInfo extends GeneratedMessageLite<SuggestionInfo, SuggestionInfo.Builder> implements SuggestionInfoOrBuilder {

                    private static final SuggestionInfo DEFAULT_INSTANCE;
                    private static volatile Parser<SuggestionInfo> PARSER;

                    private SuggestionInfo() {
                    }

                    /* loaded from: classes2.dex */
                    public enum SuggestionSource implements Internal.EnumLite {
                        UNKNOWN_SUGGESTION_SOURCE(0),
                        HISTORY(1),
                        POPULAR_FROM_SERVER(2),
                        MY_LIBRARY(3);
                        
                        private static final Internal.EnumLiteMap<SuggestionSource> internalValueMap = new Internal.EnumLiteMap<SuggestionSource>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource.1
                            @Override // com.google.protobuf.Internal.EnumLiteMap
                            public SuggestionSource findValueByNumber(int number) {
                                return SuggestionSource.forNumber(number);
                            }
                        };
                        private final int value;

                        @Override // com.google.protobuf.Internal.EnumLite
                        public final int getNumber() {
                            return this.value;
                        }

                        public static SuggestionSource forNumber(int value) {
                            if (value != 0) {
                                if (value != 1) {
                                    if (value != 2) {
                                        if (value == 3) {
                                            return MY_LIBRARY;
                                        }
                                        return null;
                                    }
                                    return POPULAR_FROM_SERVER;
                                }
                                return HISTORY;
                            }
                            return UNKNOWN_SUGGESTION_SOURCE;
                        }

                        @Override // java.lang.Enum
                        public String toString() {
                            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                        }

                        SuggestionSource(int value) {
                            this.value = value;
                        }
                    }

                    /* loaded from: classes2.dex */
                    public enum SuggestionCategory implements Internal.EnumLite {
                        UNKNOWN_SUGGESTION_CATEGORY(0),
                        QUERY_SUGGESTION(1),
                        ENTITY_SUGGESTION(2);
                        
                        private static final Internal.EnumLiteMap<SuggestionCategory> internalValueMap = new Internal.EnumLiteMap<SuggestionCategory>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory.1
                            @Override // com.google.protobuf.Internal.EnumLiteMap
                            public SuggestionCategory findValueByNumber(int number) {
                                return SuggestionCategory.forNumber(number);
                            }
                        };
                        private final int value;

                        @Override // com.google.protobuf.Internal.EnumLite
                        public final int getNumber() {
                            return this.value;
                        }

                        public static SuggestionCategory forNumber(int value) {
                            if (value != 0) {
                                if (value != 1) {
                                    if (value == 2) {
                                        return ENTITY_SUGGESTION;
                                    }
                                    return null;
                                }
                                return QUERY_SUGGESTION;
                            }
                            return UNKNOWN_SUGGESTION_CATEGORY;
                        }

                        @Override // java.lang.Enum
                        public String toString() {
                            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                        }

                        SuggestionCategory(int value) {
                            this.value = value;
                        }
                    }

                    /* loaded from: classes2.dex */
                    public enum EntitySuggestionAction implements Internal.EnumLite {
                        UNKNOWN_ACTION(0),
                        DIRECT_CLICK(1),
                        PLAY(2);
                        
                        private static final Internal.EnumLiteMap<EntitySuggestionAction> internalValueMap = new Internal.EnumLiteMap<EntitySuggestionAction>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction.1
                            @Override // com.google.protobuf.Internal.EnumLiteMap
                            public EntitySuggestionAction findValueByNumber(int number) {
                                return EntitySuggestionAction.forNumber(number);
                            }
                        };
                        private final int value;

                        @Override // com.google.protobuf.Internal.EnumLite
                        public final int getNumber() {
                            return this.value;
                        }

                        public static EntitySuggestionAction forNumber(int value) {
                            if (value != 0) {
                                if (value != 1) {
                                    if (value == 2) {
                                        return PLAY;
                                    }
                                    return null;
                                }
                                return DIRECT_CLICK;
                            }
                            return UNKNOWN_ACTION;
                        }

                        @Override // java.lang.Enum
                        public String toString() {
                            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                        }

                        EntitySuggestionAction(int value) {
                            this.value = value;
                        }
                    }

                    /* loaded from: classes2.dex */
                    public static final class Builder extends GeneratedMessageLite.Builder<SuggestionInfo, SuggestionInfo.Builder> implements SuggestionInfoOrBuilder {
                        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                            this();
                        }

                        private Builder() {
                            super(SuggestionInfo.DEFAULT_INSTANCE);
                        }
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                            case 1:
                                return new SuggestionInfo();
                            case 2:
                                return new Builder(null);
                            case 3:
                                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<SuggestionInfo> parser = PARSER;
                                if (parser == null) {
                                    synchronized (SuggestionInfo.class) {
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
                        SuggestionInfo suggestionInfo = new SuggestionInfo();
                        DEFAULT_INSTANCE = suggestionInfo;
                        GeneratedMessageLite.registerDefaultInstance(SuggestionInfo.class, suggestionInfo);
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<SearchInfo, SearchInfo.Builder> implements SearchInfoOrBuilder {
                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(SearchInfo.DEFAULT_INSTANCE);
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new SearchInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<SearchInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (SearchInfo.class) {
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
                    SearchInfo searchInfo = new SearchInfo();
                    DEFAULT_INSTANCE = searchInfo;
                    GeneratedMessageLite.registerDefaultInstance(SearchInfo.class, searchInfo);
                }
            }

            /* loaded from: classes2.dex */
            public static final class YouTubeVideoWatchedInfo extends GeneratedMessageLite<YouTubeVideoWatchedInfo, YouTubeVideoWatchedInfo.Builder> implements YouTubeVideoWatchedInfoOrBuilder {


                private static final YouTubeVideoWatchedInfo DEFAULT_INSTANCE;
                private int bitField0_;
                private String videoId_ = "";

                private YouTubeVideoWatchedInfo() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setVideoId(String value) {
                    value.getClass();
                    this.bitField0_ |= 1;
                    this.videoId_ = value;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<YouTubeVideoWatchedInfo, YouTubeVideoWatchedInfo.Builder> implements YouTubeVideoWatchedInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(YouTubeVideoWatchedInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setVideoId(String value) {
                        copyOnWrite();
                        ((YouTubeVideoWatchedInfo) this.instance).setVideoId(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new YouTubeVideoWatchedInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\b\u0000", new Object[]{"bitField0_", "videoId_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<YouTubeVideoWatchedInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (YouTubeVideoWatchedInfo.class) {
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
                    YouTubeVideoWatchedInfo youTubeVideoWatchedInfo = new YouTubeVideoWatchedInfo();
                    DEFAULT_INSTANCE = youTubeVideoWatchedInfo;
                    GeneratedMessageLite.registerDefaultInstance(YouTubeVideoWatchedInfo.class, youTubeVideoWatchedInfo);
                }

                public static Parser<YouTubeVideoWatchedInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class SoundSearchInfo extends GeneratedMessageLite<SoundSearchInfo, SoundSearchInfo.Builder> implements SoundSearchInfoOrBuilder {

                private static final SoundSearchInfo DEFAULT_INSTANCE;
                private static volatile Parser<SoundSearchInfo> PARSER;
                private int bitField0_;
                private int outcome_;

                private SoundSearchInfo() {
                }

                /* loaded from: classes2.dex */
                public enum SoundSearchOutcome implements Internal.EnumLite {
                    UNKNOWN_SOUND_SEARCH_OUTCOME(0),
                    FAILED(1),
                    CANCELED(2),
                    COMPLETED_WITH_NO_MATCH(3),
                    COMPLETED_WITH_MATCH(4);
                    
                    private static final Internal.EnumLiteMap<SoundSearchOutcome> internalValueMap = new Internal.EnumLiteMap<SoundSearchOutcome>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.SoundSearchOutcome.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public SoundSearchOutcome findValueByNumber(int number) {
                            return SoundSearchOutcome.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static SoundSearchOutcome forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value != 2) {
                                    if (value != 3) {
                                        if (value == 4) {
                                            return COMPLETED_WITH_MATCH;
                                        }
                                        return null;
                                    }
                                    return COMPLETED_WITH_NO_MATCH;
                                }
                                return CANCELED;
                            }
                            return FAILED;
                        }
                        return UNKNOWN_SOUND_SEARCH_OUTCOME;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return SoundSearchOutcomeVerifier.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class SoundSearchOutcomeVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new SoundSearchOutcomeVerifier();

                        private SoundSearchOutcomeVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return SoundSearchOutcome.forNumber(number) != null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    SoundSearchOutcome(int value) {
                        this.value = value;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setOutcome(SoundSearchOutcome value) {
                    this.outcome_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<SoundSearchInfo, SoundSearchInfo.Builder> implements SoundSearchInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(SoundSearchInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setOutcome(SoundSearchOutcome value) {
                        copyOnWrite();
                        ((SoundSearchInfo) this.instance).setOutcome(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new SoundSearchInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"bitField0_", "outcome_", SoundSearchOutcome.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<SoundSearchInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (SoundSearchInfo.class) {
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
                    SoundSearchInfo soundSearchInfo = new SoundSearchInfo();
                    DEFAULT_INSTANCE = soundSearchInfo;
                    GeneratedMessageLite.registerDefaultInstance(SoundSearchInfo.class, soundSearchInfo);
                }

                public static Parser<SoundSearchInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class UpsellClickedInfo extends GeneratedMessageLite<UpsellClickedInfo, UpsellClickedInfo.Builder> implements UpsellClickedInfoOrBuilder {

                private static final UpsellClickedInfo DEFAULT_INSTANCE;
                private static volatile Parser<UpsellClickedInfo> PARSER;
                private int bitField0_;
                private int signupFlowEntryPoint_;
                private int upsellAction_;

                private UpsellClickedInfo() {
                }

                /* loaded from: classes2.dex */
                public enum UpsellAction implements Internal.EnumLite {
                    UNKNOWN_ACTION(0),
                    DISMISSED(1);
                    
                    private static final Internal.EnumLiteMap<UpsellAction> internalValueMap = new Internal.EnumLiteMap<UpsellAction>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo.UpsellAction.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public UpsellAction findValueByNumber(int number) {
                            return UpsellAction.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static UpsellAction forNumber(int value) {
                        if (value != 0) {
                            if (value == 1) {
                                return DISMISSED;
                            }
                            return null;
                        }
                        return UNKNOWN_ACTION;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return UpsellActionVerifier.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class UpsellActionVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new UpsellActionVerifier();

                        private UpsellActionVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return UpsellAction.forNumber(number) != null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    UpsellAction(int value) {
                        this.value = value;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setUpsellAction(UpsellAction value) {
                    this.upsellAction_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setSignupFlowEntryPoint(SignupFlowEntryPoint value) {
                    this.signupFlowEntryPoint_ = value.getNumber();
                    this.bitField0_ |= 2;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<UpsellClickedInfo, UpsellClickedInfo.Builder> implements UpsellClickedInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(UpsellClickedInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setUpsellAction(UpsellAction value) {
                        copyOnWrite();
                        ((UpsellClickedInfo) this.instance).setUpsellAction(value);
                        return this;
                    }

                    public Builder setSignupFlowEntryPoint(SignupFlowEntryPoint value) {
                        copyOnWrite();
                        ((UpsellClickedInfo) this.instance).setSignupFlowEntryPoint(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new UpsellClickedInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001", new Object[]{"bitField0_", "upsellAction_", UpsellAction.internalGetVerifier(), "signupFlowEntryPoint_", SignupFlowEntryPoint.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<UpsellClickedInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (UpsellClickedInfo.class) {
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
                    UpsellClickedInfo upsellClickedInfo = new UpsellClickedInfo();
                    DEFAULT_INSTANCE = upsellClickedInfo;
                    GeneratedMessageLite.registerDefaultInstance(UpsellClickedInfo.class, upsellClickedInfo);
                }

                public static Parser<UpsellClickedInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class AutoplayEventInfo extends GeneratedMessageLite<AutoplayEventInfo, AutoplayEventInfo.Builder> implements AutoplayEventInfoOrBuilder {

                private static final AutoplayEventInfo DEFAULT_INSTANCE;
                private static volatile Parser<AutoplayEventInfo> PARSER;

                private AutoplayEventInfo() {
                }

                /* loaded from: classes2.dex */
                public enum AutoplayEventType implements Internal.EnumLite {
                    UNKNOWN_AUTOPLAY_EVENT_TYPE(0),
                    AUTOPLAY_BAR_SHOWN(1),
                    AUTOPLAY_SETTINGS_CLICKED(2),
                    AUTOPLAY_PAUSE_BUTTON_CLICKED(3),
                    AUTOPLAY_PLAY_BUTTON_CLICKED(4),
                    AUTOPLAY_ENABLED(5),
                    AUTOPLAY_DISABLED(6);
                    
                    private static final Internal.EnumLiteMap<AutoplayEventType> internalValueMap = new Internal.EnumLiteMap<AutoplayEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AutoplayEventInfo.AutoplayEventType.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public AutoplayEventType findValueByNumber(int number) {
                            return AutoplayEventType.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static AutoplayEventType forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN_AUTOPLAY_EVENT_TYPE;
                            case 1:
                                return AUTOPLAY_BAR_SHOWN;
                            case 2:
                                return AUTOPLAY_SETTINGS_CLICKED;
                            case 3:
                                return AUTOPLAY_PAUSE_BUTTON_CLICKED;
                            case 4:
                                return AUTOPLAY_PLAY_BUTTON_CLICKED;
                            case 5:
                                return AUTOPLAY_ENABLED;
                            case 6:
                                return AUTOPLAY_DISABLED;
                            default:
                                return null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    AutoplayEventType(int value) {
                        this.value = value;
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<AutoplayEventInfo, AutoplayEventInfo.Builder> implements AutoplayEventInfoOrBuilder {
                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(AutoplayEventInfo.DEFAULT_INSTANCE);
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new AutoplayEventInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<AutoplayEventInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (AutoplayEventInfo.class) {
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
                    AutoplayEventInfo autoplayEventInfo = new AutoplayEventInfo();
                    DEFAULT_INSTANCE = autoplayEventInfo;
                    GeneratedMessageLite.registerDefaultInstance(AutoplayEventInfo.class, autoplayEventInfo);
                }
            }

            /* loaded from: classes2.dex */
            public static final class PreviewPlayerEventInfo extends GeneratedMessageLite<PreviewPlayerEventInfo, PreviewPlayerEventInfo.Builder> implements PreviewPlayerEventInfoOrBuilder {

                private static final PreviewPlayerEventInfo DEFAULT_INSTANCE;
                private static volatile Parser<PreviewPlayerEventInfo> PARSER;
                private int bitField0_;
                private int previewPlayerEventType_;

                private PreviewPlayerEventInfo() {
                }

                /* loaded from: classes2.dex */
                public enum PreviewPlayerEventType implements Internal.EnumLite {
                    UNKNOWN_PREVIEW_PLAYER_EVENT_TYPE(0),
                    PREVIEW_PLAYER_OPENED(1),
                    PREVIEW_PLAYER_APP_LOGO_CLICKED(2);
                    
                    private static final Internal.EnumLiteMap<PreviewPlayerEventType> internalValueMap = new Internal.EnumLiteMap<PreviewPlayerEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo.PreviewPlayerEventType.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public PreviewPlayerEventType findValueByNumber(int number) {
                            return PreviewPlayerEventType.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static PreviewPlayerEventType forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value == 2) {
                                    return PREVIEW_PLAYER_APP_LOGO_CLICKED;
                                }
                                return null;
                            }
                            return PREVIEW_PLAYER_OPENED;
                        }
                        return UNKNOWN_PREVIEW_PLAYER_EVENT_TYPE;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return PreviewPlayerEventTypeVerifier.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class PreviewPlayerEventTypeVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new PreviewPlayerEventTypeVerifier();

                        private PreviewPlayerEventTypeVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return PreviewPlayerEventType.forNumber(number) != null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    PreviewPlayerEventType(int value) {
                        this.value = value;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPreviewPlayerEventType(PreviewPlayerEventType value) {
                    this.previewPlayerEventType_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<PreviewPlayerEventInfo, PreviewPlayerEventInfo.Builder> implements PreviewPlayerEventInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(PreviewPlayerEventInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setPreviewPlayerEventType(PreviewPlayerEventType value) {
                        copyOnWrite();
                        ((PreviewPlayerEventInfo) this.instance).setPreviewPlayerEventType(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new PreviewPlayerEventInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"bitField0_", "previewPlayerEventType_", PreviewPlayerEventType.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<PreviewPlayerEventInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (PreviewPlayerEventInfo.class) {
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
                    PreviewPlayerEventInfo previewPlayerEventInfo = new PreviewPlayerEventInfo();
                    DEFAULT_INSTANCE = previewPlayerEventInfo;
                    GeneratedMessageLite.registerDefaultInstance(PreviewPlayerEventInfo.class, previewPlayerEventInfo);
                }

                public static Parser<PreviewPlayerEventInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class PlaylistInteractionInfo extends GeneratedMessageLite<PlaylistInteractionInfo, PlaylistInteractionInfo.Builder> implements PlaylistInteractionInfoOrBuilder {

                private static final PlaylistInteractionInfo DEFAULT_INSTANCE;
                private static volatile Parser<PlaylistInteractionInfo> PARSER;

                private PlaylistInteractionInfo() {
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<PlaylistInteractionInfo, PlaylistInteractionInfo.Builder> implements PlaylistInteractionInfoOrBuilder {
                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(PlaylistInteractionInfo.DEFAULT_INSTANCE);
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new PlaylistInteractionInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<PlaylistInteractionInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (PlaylistInteractionInfo.class) {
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
                    PlaylistInteractionInfo playlistInteractionInfo = new PlaylistInteractionInfo();
                    DEFAULT_INSTANCE = playlistInteractionInfo;
                    GeneratedMessageLite.registerDefaultInstance(PlaylistInteractionInfo.class, playlistInteractionInfo);
                }

                public static Parser<PlaylistInteractionInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<NavigationEventInfo, NavigationEventInfo.Builder> implements NavigationEventInfoOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(NavigationEventInfo.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new NavigationEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<NavigationEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (NavigationEventInfo.class) {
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
                NavigationEventInfo navigationEventInfo = new NavigationEventInfo();
                DEFAULT_INSTANCE = navigationEventInfo;
                GeneratedMessageLite.registerDefaultInstance(NavigationEventInfo.class, navigationEventInfo);
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class CardClickedInfo extends ExtendableMessageNano<CardClickedInfo> {
                public int cachedSize;

                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Card card;

                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption;

                public java.lang.Boolean directClick;

                public CardClickedInfo clear() {
                    return this;
                }

                @Override
                public CardClickedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class AppStartedInfo extends ExtendableMessageNano<AppStartedInfo> {
                public AppStartedInfo clear() {
                    return this;
                }
                @Override
                public AppStartedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class CardsImpressionInfo extends ExtendableMessageNano<CardsImpressionInfo> {
                public CardsImpressionInfo clear() {
                    return this;
                }
                @Override
                public CardsImpressionInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class ListenNowCardClickedInfo extends ExtendableMessageNano<ListenNowCardClickedInfo> {
                public ListenNowCardClickedInfo clear() {
                    return this;
                }
                @Override
                public ListenNowCardClickedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class ListenNowCardsFetchInfo extends ExtendableMessageNano<ListenNowCardsFetchInfo> {
                public ListenNowCardsFetchInfo clear() {
                    return this;
                }
                @Override
                public ListenNowCardsFetchInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class AppStartedInfo extends ExtendableMessageNano<AppStartedInfo> {
                public AppStartedInfo clear() {
                    return this;
                }
                @Override
                public AppStartedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }

        /* loaded from: classes2.dex */
        public static final class SignupEventInfo extends GeneratedMessageLite<SignupEventInfo, SignupEventInfo.Builder> implements SignupEventInfoOrBuilder {
            private static final SignupEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<SignupEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public interface CurrentOfferInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface DeviceSignupPageViewInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface OfferTemplateInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface SubscriptionCancellationInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface WebSignupPageViewInfoOrBuilder extends MessageLiteOrBuilder {
            }

            public SignupEventInfo() {
            }

            /* loaded from: classes2.dex */
            public enum SignupEventType implements Internal.EnumLite {
                UNKNOWN_SIGNUP_EVENT_TYPE(0),
                DEVICE_SIGNUP_PAGE_VIEW(1),
                WEB_SIGNUP_PAGE_VIEW(2),
                SUBSCRIPTION_CANCELLATION(3);
                
                private static final Internal.EnumLiteMap<SignupEventType> internalValueMap = new Internal.EnumLiteMap<SignupEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public SignupEventType findValueByNumber(int number) {
                        return SignupEventType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static SignupEventType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value == 3) {
                                    return SUBSCRIPTION_CANCELLATION;
                                }
                                return null;
                            }
                            return WEB_SIGNUP_PAGE_VIEW;
                        }
                        return DEVICE_SIGNUP_PAGE_VIEW;
                    }
                    return UNKNOWN_SIGNUP_EVENT_TYPE;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                SignupEventType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public static final class OfferTemplateInfo extends GeneratedMessageLite<OfferTemplateInfo, OfferTemplateInfo.Builder> implements OfferTemplateInfoOrBuilder {
                private static final OfferTemplateInfo DEFAULT_INSTANCE;
                private static volatile Parser<OfferTemplateInfo> PARSER;

                /* loaded from: classes2.dex */
                public interface OfferInfoOrBuilder extends MessageLiteOrBuilder {
                }

                public OfferTemplateInfo() {
                }

                /* loaded from: classes2.dex */
                public enum AcquireType implements Internal.EnumLite {
                    UNKNOWN_ACQUIRE_TYPE(0),
                    PURCHASE(1),
                    FOPLESS(2);
                    
                    private static final Internal.EnumLiteMap<AcquireType> internalValueMap = new Internal.EnumLiteMap<AcquireType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.AcquireType.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public AcquireType findValueByNumber(int number) {
                            return AcquireType.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static AcquireType forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value == 2) {
                                    return FOPLESS;
                                }
                                return null;
                            }
                            return PURCHASE;
                        }
                        return UNKNOWN_ACQUIRE_TYPE;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return AcquireTypeVerifier.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class AcquireTypeVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new AcquireTypeVerifier();

                        private AcquireTypeVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return AcquireType.forNumber(number) != null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    AcquireType(int value) {
                        this.value = value;
                    }
                }

                /* loaded from: classes2.dex */
                public enum LinkType implements Internal.EnumLite {
                    UNKNOWN_LINK_TYPE(0),
                    DECLINE(1),
                    ACQUIRE(2),
                    OFFER_TEMPLATE(3),
                    UNICORN(4),
                    HOMER(5),
                    CONTACT_SUPPORT(6);
                    
                    private static final Internal.EnumLiteMap<LinkType> internalValueMap = new Internal.EnumLiteMap<LinkType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public LinkType findValueByNumber(int number) {
                            return LinkType.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static LinkType forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN_LINK_TYPE;
                            case 1:
                                return DECLINE;
                            case 2:
                                return ACQUIRE;
                            case 3:
                                return OFFER_TEMPLATE;
                            case 4:
                                return UNICORN;
                            case 5:
                                return HOMER;
                            case 6:
                                return CONTACT_SUPPORT;
                            default:
                                return null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    LinkType(int value) {
                        this.value = value;
                    }
                }

                /* loaded from: classes2.dex */
                public enum TemplateType implements Internal.EnumLite {
                    UNKNOWN_TEMPLATE_TYPE(0),
                    INDIVIDUAL(1),
                    INDIVIDUAL_WITH_EXTRA(2),
                    DUAL_SHARED(3),
                    FAMILY(4),
                    ERROR(5),
                    LIST_WITH_ACTION_BUTTON(6);
                    
                    private static final Internal.EnumLiteMap<TemplateType> internalValueMap = new Internal.EnumLiteMap<TemplateType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public TemplateType findValueByNumber(int number) {
                            return TemplateType.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static TemplateType forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN_TEMPLATE_TYPE;
                            case 1:
                                return INDIVIDUAL;
                            case 2:
                                return INDIVIDUAL_WITH_EXTRA;
                            case 3:
                                return DUAL_SHARED;
                            case 4:
                                return FAMILY;
                            case 5:
                                return ERROR;
                            case 6:
                                return LIST_WITH_ACTION_BUTTON;
                            default:
                                return null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    TemplateType(int value) {
                        this.value = value;
                    }
                }

                /* loaded from: classes2.dex */
                public static final class OfferInfo extends GeneratedMessageLite<OfferInfo, OfferInfo.Builder> implements OfferInfoOrBuilder {



                    private static final OfferInfo DEFAULT_INSTANCE;
                    private int bitField0_;
                    private int type_;

                    private OfferInfo() {
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setType(AcquireType value) {
                        this.type_ = value.getNumber();
                        this.bitField0_ |= 1;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    private String backendDocid_;
                    public void setBackendDocid(String value) {
                        value.getClass();
                        this.bitField0_ |= 2;
                        this.backendDocid_ = value;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    private String offerId_;
                    public void setOfferId(String value) {
                        value.getClass();
                        this.bitField0_ |= 4;
                        this.offerId_ = value;
                    }

                    public static Builder newBuilder() {
                        return DEFAULT_INSTANCE.createBuilder();
                    }

                    /* loaded from: classes2.dex */
                    public static final class Builder extends GeneratedMessageLite.Builder<OfferInfo, OfferInfo.Builder> implements OfferInfoOrBuilder {
                        public com.google.protobuf.GeneratedMessageLite instance;

                        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                            this();
                        }

                        private Builder() {
                            super(OfferInfo.DEFAULT_INSTANCE);
                        }

                        public Builder setType(AcquireType value) {
                            copyOnWrite();
                            ((OfferInfo) this.instance).setType(value);
                            return this;
                        }

                        public Builder setBackendDocid(String value) {
                            copyOnWrite();
                            ((OfferInfo) this.instance).setBackendDocid(value);
                            return this;
                        }

                        public Builder setOfferId(String value) {
                            copyOnWrite();
                            ((OfferInfo) this.instance).setOfferId(value);
                            return this;
                        }
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                            case 1:
                                return new OfferInfo();
                            case 2:
                                return new Builder(null);
                            case 3:
                                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\b\u0001\u0003\b\u0002", new Object[]{"bitField0_", "type_", AcquireType.internalGetVerifier(), "backendDocid_", "offerId_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<OfferInfo> parser = PARSER;
                                if (parser == null) {
                                    synchronized (OfferInfo.class) {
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
                        OfferInfo offerInfo = new OfferInfo();
                        DEFAULT_INSTANCE = offerInfo;
                        GeneratedMessageLite.registerDefaultInstance(OfferInfo.class, offerInfo);
                    }

                    public static Parser<OfferInfo> parser() {
                        return DEFAULT_INSTANCE.getParserForType();
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<OfferTemplateInfo, OfferTemplateInfo.Builder> implements OfferTemplateInfoOrBuilder {
                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(OfferTemplateInfo.DEFAULT_INSTANCE);
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new OfferTemplateInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<OfferTemplateInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (OfferTemplateInfo.class) {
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
                    OfferTemplateInfo offerTemplateInfo = new OfferTemplateInfo();
                    DEFAULT_INSTANCE = offerTemplateInfo;
                    GeneratedMessageLite.registerDefaultInstance(OfferTemplateInfo.class, offerTemplateInfo);
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class OfferTemplateLinkInfo extends ExtendableMessageNano<OfferTemplateLinkInfo> {
                    public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferTemplateLinkInfo[] _emptyArray;

                    public int cachedSize;

                    public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo;

                    public java.lang.String templateLinkId;

                    public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType type;

                    public OfferTemplateLinkInfo clear() {
                        return this;
                    }

                    @Override
                    public OfferTemplateLinkInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                    }
            }

            /* loaded from: classes2.dex */
            public static final class DeviceSignupPageViewInfo extends GeneratedMessageLite<DeviceSignupPageViewInfo, DeviceSignupPageViewInfo.Builder> implements DeviceSignupPageViewInfoOrBuilder {

                private static final DeviceSignupPageViewInfo DEFAULT_INSTANCE;

                private DeviceSignupPageViewInfo() {
                }

                /* loaded from: classes2.dex */
                public enum DeviceSignupStep implements Internal.EnumLite {
                    UNKNOWN_DEVICE_SIGNUP_STEP(0),
                    SELECT_ACCOUNT(1),
                    TRY_PREMIUM(2),
                    ALL_ACCESS_ACTIVATED(3),
                    OTHER_WAYS_TO_PLAY(4),
                    IN_APP_BILLING(5),
                    FOPLESS_OFFER_ACTIVATED(6),
                    WOODSTOCK_INFO(7),
                    SIGNUP_LAUNCHED(8),
                    SIGNUP_FINISHED(9),
                    SIGNUP_OFFER_TEMPLATE_SHOWN(10),
                    SIGNUP_OFFER_LINK_CLICKED(11),
                    DROP_OUT_NO_FREE_RADIO(12),
                    DROP_OUT_TO_FREE_RADIO(13),
                    CLICK_FREE_RADIO_WELCOME(14);
                    
                    private static final Internal.EnumLiteMap<DeviceSignupStep> internalValueMap = new Internal.EnumLiteMap<DeviceSignupStep>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public DeviceSignupStep findValueByNumber(int number) {
                            return DeviceSignupStep.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static DeviceSignupStep forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN_DEVICE_SIGNUP_STEP;
                            case 1:
                                return SELECT_ACCOUNT;
                            case 2:
                                return TRY_PREMIUM;
                            case 3:
                                return ALL_ACCESS_ACTIVATED;
                            case 4:
                                return OTHER_WAYS_TO_PLAY;
                            case 5:
                                return IN_APP_BILLING;
                            case 6:
                                return FOPLESS_OFFER_ACTIVATED;
                            case 7:
                                return WOODSTOCK_INFO;
                            case 8:
                                return SIGNUP_LAUNCHED;
                            case 9:
                                return SIGNUP_FINISHED;
                            case 10:
                                return SIGNUP_OFFER_TEMPLATE_SHOWN;
                            case 11:
                                return SIGNUP_OFFER_LINK_CLICKED;
                            case 12:
                                return DROP_OUT_NO_FREE_RADIO;
                            case 13:
                                return DROP_OUT_TO_FREE_RADIO;
                            case 14:
                                return CLICK_FREE_RADIO_WELCOME;
                            default:
                                return null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    DeviceSignupStep(int value) {
                        this.value = value;
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<DeviceSignupPageViewInfo, DeviceSignupPageViewInfo.Builder> implements DeviceSignupPageViewInfoOrBuilder {
                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(DeviceSignupPageViewInfo.DEFAULT_INSTANCE);
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new DeviceSignupPageViewInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<DeviceSignupPageViewInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (DeviceSignupPageViewInfo.class) {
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
                    DeviceSignupPageViewInfo deviceSignupPageViewInfo = new DeviceSignupPageViewInfo();
                    DEFAULT_INSTANCE = deviceSignupPageViewInfo;
                    GeneratedMessageLite.registerDefaultInstance(DeviceSignupPageViewInfo.class, deviceSignupPageViewInfo);
                }
            }

            /* loaded from: classes2.dex */
            public static final class WebSignupPageViewInfo extends GeneratedMessageLite<WebSignupPageViewInfo, WebSignupPageViewInfo.Builder> implements WebSignupPageViewInfoOrBuilder {

                private static final WebSignupPageViewInfo DEFAULT_INSTANCE;

                private WebSignupPageViewInfo() {
                }

                /* loaded from: classes2.dex */
                public enum WebSignupStep implements Internal.EnumLite {
                    UNKNOWN_WEB_SIGNUP_STEP(0),
                    WELCOME(1),
                    UPGRADE(2),
                    START_PAYMENT_FLOW(3),
                    SETUP_BASIC(4),
                    ALL_ACCESS_ACTIVATED(5),
                    STANDARD_ACCOUNT_ACTIVATED(6),
                    WOODSTOCK_WELCOME_FINISHED(7),
                    SIGNUP_VIDEO_STARTED(8),
                    SIGNUP_VIDEO_FINISHED(9),
                    SIGNUP_OFFER_TEMPLATE_SHOWN(10),
                    SIGNUP_OFFER_LINK_CLICKED(11);
                    
                    private static final Internal.EnumLiteMap<WebSignupStep> internalValueMap = new Internal.EnumLiteMap<WebSignupStep>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.WebSignupPageViewInfo.WebSignupStep.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public WebSignupStep findValueByNumber(int number) {
                            return WebSignupStep.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static WebSignupStep forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN_WEB_SIGNUP_STEP;
                            case 1:
                                return WELCOME;
                            case 2:
                                return UPGRADE;
                            case 3:
                                return START_PAYMENT_FLOW;
                            case 4:
                                return SETUP_BASIC;
                            case 5:
                                return ALL_ACCESS_ACTIVATED;
                            case 6:
                                return STANDARD_ACCOUNT_ACTIVATED;
                            case 7:
                                return WOODSTOCK_WELCOME_FINISHED;
                            case 8:
                                return SIGNUP_VIDEO_STARTED;
                            case 9:
                                return SIGNUP_VIDEO_FINISHED;
                            case 10:
                                return SIGNUP_OFFER_TEMPLATE_SHOWN;
                            case 11:
                                return SIGNUP_OFFER_LINK_CLICKED;
                            default:
                                return null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    WebSignupStep(int value) {
                        this.value = value;
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<WebSignupPageViewInfo, WebSignupPageViewInfo.Builder> implements WebSignupPageViewInfoOrBuilder {
                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(WebSignupPageViewInfo.DEFAULT_INSTANCE);
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new WebSignupPageViewInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<WebSignupPageViewInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (WebSignupPageViewInfo.class) {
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
                    WebSignupPageViewInfo webSignupPageViewInfo = new WebSignupPageViewInfo();
                    DEFAULT_INSTANCE = webSignupPageViewInfo;
                    GeneratedMessageLite.registerDefaultInstance(WebSignupPageViewInfo.class, webSignupPageViewInfo);
                }
            }

            /* loaded from: classes2.dex */
            public static final class SubscriptionCancellationInfo extends GeneratedMessageLite<SubscriptionCancellationInfo, SubscriptionCancellationInfo.Builder> implements SubscriptionCancellationInfoOrBuilder {


                private static final SubscriptionCancellationInfo DEFAULT_INSTANCE;
                private static volatile Parser<SubscriptionCancellationInfo> PARSER;
                private int bitField0_;
                private int cancellationReason_;
                private String otherReasonForCancellation_ = "";

                private SubscriptionCancellationInfo() {
                }

                /* loaded from: classes2.dex */
                public enum CancellationReason implements Internal.EnumLite {
                    UNKNOWN_CANCELLATION_REASON(0),
                    WANT_TO_SAVE_MONEY(1),
                    CANT_FIND_LIKED_MUSIC(2),
                    CANT_FIND_FEATURES(3),
                    EXPERIENCE_TECHNICAL_ISSUES(4),
                    FREE_VERSION_ENOUGH(5),
                    HAVE_FAMILY_SUBSCRIPTION(6),
                    SWITCHING_TO_ANOTHER_APP(7),
                    PURCHASED_BY_MISTAKE(8),
                    OTHER(9);
                    
                    private static final Internal.EnumLiteMap<CancellationReason> internalValueMap = new Internal.EnumLiteMap<CancellationReason>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public CancellationReason findValueByNumber(int number) {
                            return CancellationReason.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static CancellationReason forNumber(int value) {
                        switch (value) {
                            case 0:
                                return UNKNOWN_CANCELLATION_REASON;
                            case 1:
                                return WANT_TO_SAVE_MONEY;
                            case 2:
                                return CANT_FIND_LIKED_MUSIC;
                            case 3:
                                return CANT_FIND_FEATURES;
                            case 4:
                                return EXPERIENCE_TECHNICAL_ISSUES;
                            case 5:
                                return FREE_VERSION_ENOUGH;
                            case 6:
                                return HAVE_FAMILY_SUBSCRIPTION;
                            case 7:
                                return SWITCHING_TO_ANOTHER_APP;
                            case 8:
                                return PURCHASED_BY_MISTAKE;
                            case 9:
                                return OTHER;
                            default:
                                return null;
                        }
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return CancellationReasonVerifier.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class CancellationReasonVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new CancellationReasonVerifier();

                        private CancellationReasonVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return CancellationReason.forNumber(number) != null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    CancellationReason(int value) {
                        this.value = value;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setCancellationReason(CancellationReason value) {
                    this.cancellationReason_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setOtherReasonForCancellation(String value) {
                    value.getClass();
                    this.bitField0_ |= 2;
                    this.otherReasonForCancellation_ = value;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<SubscriptionCancellationInfo, SubscriptionCancellationInfo.Builder> implements SubscriptionCancellationInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(SubscriptionCancellationInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setCancellationReason(CancellationReason value) {
                        copyOnWrite();
                        ((SubscriptionCancellationInfo) this.instance).setCancellationReason(value);
                        return this;
                    }

                    public Builder setOtherReasonForCancellation(String value) {
                        copyOnWrite();
                        ((SubscriptionCancellationInfo) this.instance).setOtherReasonForCancellation(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new SubscriptionCancellationInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\b\u0001", new Object[]{"bitField0_", "cancellationReason_", CancellationReason.internalGetVerifier(), "otherReasonForCancellation_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<SubscriptionCancellationInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (SubscriptionCancellationInfo.class) {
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
                    SubscriptionCancellationInfo subscriptionCancellationInfo = new SubscriptionCancellationInfo();
                    DEFAULT_INSTANCE = subscriptionCancellationInfo;
                    GeneratedMessageLite.registerDefaultInstance(SubscriptionCancellationInfo.class, subscriptionCancellationInfo);
                }

                public static Parser<SubscriptionCancellationInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class CurrentOfferInfo extends GeneratedMessageLite<CurrentOfferInfo, CurrentOfferInfo.Builder> implements CurrentOfferInfoOrBuilder {

                private static final CurrentOfferInfo DEFAULT_INSTANCE;
                private static volatile Parser<CurrentOfferInfo> PARSER;
                private int bitField0_;
                private int currentOfferType_;
                private int daysUntilExpiration_;

                private CurrentOfferInfo() {
                }

                /* loaded from: classes2.dex */
                public enum CurrentOfferType implements Internal.EnumLite {
                    UNKNOWN(0),
                    NONE(1),
                    FOPLESS(2),
                    GIFT(3),
                    FOPPED(4);
                    
                    private static final Internal.EnumLiteMap<CurrentOfferType> internalValueMap = new Internal.EnumLiteMap<CurrentOfferType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.CurrentOfferType.1
                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public CurrentOfferType findValueByNumber(int number) {
                            return CurrentOfferType.forNumber(number);
                        }
                    };
                    private final int value;

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    public static CurrentOfferType forNumber(int value) {
                        if (value != 0) {
                            if (value != 1) {
                                if (value != 2) {
                                    if (value != 3) {
                                        if (value == 4) {
                                            return FOPPED;
                                        }
                                        return null;
                                    }
                                    return GIFT;
                                }
                                return FOPLESS;
                            }
                            return NONE;
                        }
                        return UNKNOWN;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return CurrentOfferTypeVerifier.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* loaded from: classes2.dex */
                    public static final class CurrentOfferTypeVerifier implements Internal.EnumVerifier {

                        static final Internal.EnumVerifier INSTANCE = new CurrentOfferTypeVerifier();

                        private CurrentOfferTypeVerifier() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int number) {
                            return CurrentOfferType.forNumber(number) != null;
                        }
                    }

                    @Override // java.lang.Enum
                    public String toString() {
                        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                    }

                    CurrentOfferType(int value) {
                        this.value = value;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setCurrentOfferType(CurrentOfferType value) {
                    this.currentOfferType_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setDaysUntilExpiration(int value) {
                    this.bitField0_ |= 2;
                    this.daysUntilExpiration_ = value;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<CurrentOfferInfo, CurrentOfferInfo.Builder> implements CurrentOfferInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(CurrentOfferInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setCurrentOfferType(CurrentOfferType value) {
                        copyOnWrite();
                        ((CurrentOfferInfo) this.instance).setCurrentOfferType(value);
                        return this;
                    }

                    public Builder setDaysUntilExpiration(int value) {
                        copyOnWrite();
                        ((CurrentOfferInfo) this.instance).setDaysUntilExpiration(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new CurrentOfferInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\u0004\u0001", new Object[]{"bitField0_", "currentOfferType_", CurrentOfferType.internalGetVerifier(), "daysUntilExpiration_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<CurrentOfferInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (CurrentOfferInfo.class) {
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
                    CurrentOfferInfo currentOfferInfo = new CurrentOfferInfo();
                    DEFAULT_INSTANCE = currentOfferInfo;
                    GeneratedMessageLite.registerDefaultInstance(CurrentOfferInfo.class, currentOfferInfo);
                }

                public static Parser<CurrentOfferInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<SignupEventInfo, SignupEventInfo.Builder> implements SignupEventInfoOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(SignupEventInfo.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new SignupEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<SignupEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (SignupEventInfo.class) {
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
                SignupEventInfo signupEventInfo = new SignupEventInfo();
                DEFAULT_INSTANCE = signupEventInfo;
                GeneratedMessageLite.registerDefaultInstance(SignupEventInfo.class, signupEventInfo);
            }
        }

        /* loaded from: classes2.dex */
        public static final class UploadEventInfo extends GeneratedMessageLite<UploadEventInfo, UploadEventInfo.Builder> implements UploadEventInfoOrBuilder {

            private static final UploadEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<UploadEventInfo> PARSER;

            private UploadEventInfo() {
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<UploadEventInfo, UploadEventInfo.Builder> implements UploadEventInfoOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(UploadEventInfo.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new UploadEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<UploadEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (UploadEventInfo.class) {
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
                UploadEventInfo uploadEventInfo = new UploadEventInfo();
                DEFAULT_INSTANCE = uploadEventInfo;
                GeneratedMessageLite.registerDefaultInstance(UploadEventInfo.class, uploadEventInfo);
            }

            public static Parser<UploadEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }
        }

        /* loaded from: classes2.dex */
        public static final class DownloadEventInfo extends GeneratedMessageLite<DownloadEventInfo, DownloadEventInfo.Builder> implements DownloadEventInfoOrBuilder {
            public java.lang.String finalHttpUrl_;

            public java.lang.String httpRangeHeaderValue_;

            public java.lang.String initialHttpUrl_;



            private static final DownloadEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<DownloadEventInfo> PARSER;
            private int bitField0_;
            private long completeDownloadLatencyMillis_;
            private int downloadContentType_;
            private int downloadEventType_;
            private int downloadOwnerType_;
            private DownloadPacketLatencyInfo downloadPacketLatencyInfo_;
            private int downloadPriority_;
            private long downloadSeekMillis_;
            private long downloadSizeBytes_;
            private long firstByteLatencyMillis_;
            private int httpResponseCode_;
            private int networkSubtype_;
            private int networkType_;
            private int numAttempts_;
            private int totalWaitBeforeRetryingLatencyMillis_;
            private String trackId_ = "";
            private String trackRemoteId_ = "";

            /* loaded from: classes2.dex */
            public interface DownloadPacketLatencyInfoOrBuilder extends MessageLiteOrBuilder {
            }

            private DownloadEventInfo() {
            }

            /* loaded from: classes2.dex */
            public enum DownloadEventType implements Internal.EnumLite {
                UNKNOWN_EVENT_TYPE(0),
                HTTP_REQUEST(1),
                HTTP_RESPONSE(2),
                HTTP_ERROR(3),
                FINAL_STREAMING_HOST(4),
                FIRST_BUFFER_RECEIVED(5),
                DOWNLOAD_FINISHED(6),
                DOWNLOAD_SUCCEEDED(7),
                IO_EXCEPTION(8),
                SERVICE_UNAVAILABLE(9);
                
                private static final Internal.EnumLiteMap<DownloadEventType> internalValueMap = new Internal.EnumLiteMap<DownloadEventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadEventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public DownloadEventType findValueByNumber(int number) {
                        return DownloadEventType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static DownloadEventType forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_EVENT_TYPE;
                        case 1:
                            return HTTP_REQUEST;
                        case 2:
                            return HTTP_RESPONSE;
                        case 3:
                            return HTTP_ERROR;
                        case 4:
                            return FINAL_STREAMING_HOST;
                        case 5:
                            return FIRST_BUFFER_RECEIVED;
                        case 6:
                            return DOWNLOAD_FINISHED;
                        case 7:
                            return DOWNLOAD_SUCCEEDED;
                        case 8:
                            return IO_EXCEPTION;
                        case 9:
                            return SERVICE_UNAVAILABLE;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return DownloadEventTypeVerifier.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class DownloadEventTypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new DownloadEventTypeVerifier();

                    private DownloadEventTypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return DownloadEventType.forNumber(number) != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                DownloadEventType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum DownloadContentType implements Internal.EnumLite {
                UNKNOWN_CONTENT_TYPE(0),
                TRACK(1),
                ART(2);
                
                private static final Internal.EnumLiteMap<DownloadContentType> internalValueMap = new Internal.EnumLiteMap<DownloadContentType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadContentType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public DownloadContentType findValueByNumber(int number) {
                        return DownloadContentType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static DownloadContentType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value == 2) {
                                return ART;
                            }
                            return null;
                        }
                        return TRACK;
                    }
                    return UNKNOWN_CONTENT_TYPE;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return DownloadContentTypeVerifier.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class DownloadContentTypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new DownloadContentTypeVerifier();

                    private DownloadContentTypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return DownloadContentType.forNumber(number) != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                DownloadContentType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum NetworkType implements Internal.EnumLite {
                UNKNOWN_NETWORK_TYPE(0),
                BLUETOOTH(1),
                DUMMY(2),
                ETHERNET(3),
                MOBILE(4),
                MOBILE_DUN(5),
                MOBILE_HIPRI(6),
                MOBILE_MMS(7),
                MOBILE_SUPL(8),
                WIFI(9),
                WIMAX(10);
                
                private static final Internal.EnumLiteMap<NetworkType> internalValueMap = new Internal.EnumLiteMap<NetworkType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public NetworkType findValueByNumber(int number) {
                        return NetworkType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static NetworkType forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_NETWORK_TYPE;
                        case 1:
                            return BLUETOOTH;
                        case 2:
                            return DUMMY;
                        case 3:
                            return ETHERNET;
                        case 4:
                            return MOBILE;
                        case 5:
                            return MOBILE_DUN;
                        case 6:
                            return MOBILE_HIPRI;
                        case 7:
                            return MOBILE_MMS;
                        case 8:
                            return MOBILE_SUPL;
                        case 9:
                            return WIFI;
                        case 10:
                            return WIMAX;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return NetworkTypeVerifier.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class NetworkTypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new NetworkTypeVerifier();

                    private NetworkTypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return NetworkType.forNumber(number) != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                NetworkType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum NetworkSubtype implements Internal.EnumLite {
                UNKNOWN_NETWORK_SUBTYPE(0),
                RTT(1),
                CDMA(2),
                EDGE(3),
                EHRPD(4),
                EVDO_0(5),
                EVDO_A(6),
                EVDO_B(7),
                GPRS(8),
                HSDPA(9),
                HSPA(10),
                HSPAP(11),
                HSUPA(12),
                IDEN(13),
                LTE(14),
                UMTS(15);
                
                private static final Internal.EnumLiteMap<NetworkSubtype> internalValueMap = new Internal.EnumLiteMap<NetworkSubtype>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public NetworkSubtype findValueByNumber(int number) {
                        return NetworkSubtype.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static NetworkSubtype forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_NETWORK_SUBTYPE;
                        case 1:
                            return RTT;
                        case 2:
                            return CDMA;
                        case 3:
                            return EDGE;
                        case 4:
                            return EHRPD;
                        case 5:
                            return EVDO_0;
                        case 6:
                            return EVDO_A;
                        case 7:
                            return EVDO_B;
                        case 8:
                            return GPRS;
                        case 9:
                            return HSDPA;
                        case 10:
                            return HSPA;
                        case 11:
                            return HSPAP;
                        case 12:
                            return HSUPA;
                        case 13:
                            return IDEN;
                        case 14:
                            return LTE;
                        case 15:
                            return UMTS;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return NetworkSubtypeVerifier.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class NetworkSubtypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new NetworkSubtypeVerifier();

                    private NetworkSubtypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return NetworkSubtype.forNumber(number) != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                NetworkSubtype(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum DownloadOwnerType implements Internal.EnumLite {
                UNKNOWN_DOWNLOAD_OWNER_TYPE(0),
                MPLAYBACK(1),
                KEEP_ON(2),
                BACKGROUND_DOWNLOAD(3),
                AUTO_CACHE(4);
                
                private static final Internal.EnumLiteMap<DownloadOwnerType> internalValueMap = new Internal.EnumLiteMap<DownloadOwnerType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadOwnerType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public DownloadOwnerType findValueByNumber(int number) {
                        return DownloadOwnerType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static DownloadOwnerType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value == 4) {
                                        return AUTO_CACHE;
                                    }
                                    return null;
                                }
                                return BACKGROUND_DOWNLOAD;
                            }
                            return KEEP_ON;
                        }
                        return MPLAYBACK;
                    }
                    return UNKNOWN_DOWNLOAD_OWNER_TYPE;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return DownloadOwnerTypeVerifier.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class DownloadOwnerTypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new DownloadOwnerTypeVerifier();

                    private DownloadOwnerTypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return DownloadOwnerType.forNumber(number) != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                DownloadOwnerType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public static final class DownloadPacketLatencyInfo extends GeneratedMessageLite<DownloadPacketLatencyInfo, DownloadPacketLatencyInfo.Builder> implements DownloadPacketLatencyInfoOrBuilder {

                private static final DownloadPacketLatencyInfo DEFAULT_INSTANCE;
                private static volatile Parser<DownloadPacketLatencyInfo> PARSER;
                private int bitField0_;
                private int packetCount0To1Millis_;
                private int packetCount1024To2047Millis_;
                private int packetCount128To255Millis_;
                private int packetCount16384To32767Millis_;
                private int packetCount16To31Millis_;
                private int packetCount2048To4095Millis_;
                private int packetCount256To511Millis_;
                private int packetCount2To3Millis_;
                private int packetCount32768ToInfMillis_;
                private int packetCount32To63Millis_;
                private int packetCount4096To8191Millis_;
                private int packetCount4To7Millis_;
                private int packetCount512To1023Millis_;
                private int packetCount64To127Millis_;
                private int packetCount8192To16383Millis_;
                private int packetCount8To15Millis_;

                private DownloadPacketLatencyInfo() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount0To1Millis(int value) {
                    this.bitField0_ |= 1;
                    this.packetCount0To1Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount2To3Millis(int value) {
                    this.bitField0_ |= 2;
                    this.packetCount2To3Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount4To7Millis(int value) {
                    this.bitField0_ |= 4;
                    this.packetCount4To7Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount8To15Millis(int value) {
                    this.bitField0_ |= 8;
                    this.packetCount8To15Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount16To31Millis(int value) {
                    this.bitField0_ |= 16;
                    this.packetCount16To31Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount32To63Millis(int value) {
                    this.bitField0_ |= 32;
                    this.packetCount32To63Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount64To127Millis(int value) {
                    this.bitField0_ |= 64;
                    this.packetCount64To127Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount128To255Millis(int value) {
                    this.bitField0_ |= 128;
                    this.packetCount128To255Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount256To511Millis(int value) {
                    this.bitField0_ |= 256;
                    this.packetCount256To511Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount512To1023Millis(int value) {
                    this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                    this.packetCount512To1023Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount1024To2047Millis(int value) {
                    this.bitField0_ |= 1024;
                    this.packetCount1024To2047Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount2048To4095Millis(int value) {
                    this.bitField0_ |= 2048;
                    this.packetCount2048To4095Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount4096To8191Millis(int value) {
                    this.bitField0_ |= 4096;
                    this.packetCount4096To8191Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount8192To16383Millis(int value) {
                    this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
                    this.packetCount8192To16383Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount16384To32767Millis(int value) {
                    this.bitField0_ |= 16384;
                    this.packetCount16384To32767Millis_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setPacketCount32768ToInfMillis(int value) {
                    this.bitField0_ |= 32768;
                    this.packetCount32768ToInfMillis_ = value;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<DownloadPacketLatencyInfo, DownloadPacketLatencyInfo.Builder> implements DownloadPacketLatencyInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(DownloadPacketLatencyInfo.DEFAULT_INSTANCE);
                    }

                    public Builder setPacketCount0To1Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount0To1Millis(value);
                        return this;
                    }

                    public Builder setPacketCount2To3Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount2To3Millis(value);
                        return this;
                    }

                    public Builder setPacketCount4To7Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount4To7Millis(value);
                        return this;
                    }

                    public Builder setPacketCount8To15Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount8To15Millis(value);
                        return this;
                    }

                    public Builder setPacketCount16To31Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount16To31Millis(value);
                        return this;
                    }

                    public Builder setPacketCount32To63Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount32To63Millis(value);
                        return this;
                    }

                    public Builder setPacketCount64To127Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount64To127Millis(value);
                        return this;
                    }

                    public Builder setPacketCount128To255Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount128To255Millis(value);
                        return this;
                    }

                    public Builder setPacketCount256To511Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount256To511Millis(value);
                        return this;
                    }

                    public Builder setPacketCount512To1023Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount512To1023Millis(value);
                        return this;
                    }

                    public Builder setPacketCount1024To2047Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount1024To2047Millis(value);
                        return this;
                    }

                    public Builder setPacketCount2048To4095Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount2048To4095Millis(value);
                        return this;
                    }

                    public Builder setPacketCount4096To8191Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount4096To8191Millis(value);
                        return this;
                    }

                    public Builder setPacketCount8192To16383Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount8192To16383Millis(value);
                        return this;
                    }

                    public Builder setPacketCount16384To32767Millis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount16384To32767Millis(value);
                        return this;
                    }

                    public Builder setPacketCount32768ToInfMillis(int value) {
                        copyOnWrite();
                        ((DownloadPacketLatencyInfo) this.instance).setPacketCount32768ToInfMillis(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new DownloadPacketLatencyInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0010\u0000\u0001\u0001\u0010\u0010\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u0004\u0005\u0007\u0004\u0006\b\u0004\u0007\t\u0004\b\n\u0004\t\u000b\u0004\n\f\u0004\u000b\r\u0004\f\u000e\u0004\r\u000f\u0004\u000e\u0010\u0004\u000f", new Object[]{"bitField0_", "packetCount0To1Millis_", "packetCount2To3Millis_", "packetCount4To7Millis_", "packetCount8To15Millis_", "packetCount16To31Millis_", "packetCount32To63Millis_", "packetCount64To127Millis_", "packetCount128To255Millis_", "packetCount256To511Millis_", "packetCount512To1023Millis_", "packetCount1024To2047Millis_", "packetCount2048To4095Millis_", "packetCount4096To8191Millis_", "packetCount8192To16383Millis_", "packetCount16384To32767Millis_", "packetCount32768ToInfMillis_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<DownloadPacketLatencyInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (DownloadPacketLatencyInfo.class) {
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
                    DownloadPacketLatencyInfo downloadPacketLatencyInfo = new DownloadPacketLatencyInfo();
                    DEFAULT_INSTANCE = downloadPacketLatencyInfo;
                    GeneratedMessageLite.registerDefaultInstance(DownloadPacketLatencyInfo.class, downloadPacketLatencyInfo);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setDownloadEventType(DownloadEventType value) {
                this.downloadEventType_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setDownloadContentType(DownloadContentType value) {
                this.downloadContentType_ = value.getNumber();
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTrackId(String value) {
                value.getClass();
                this.bitField0_ |= 4;
                this.trackId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTrackRemoteId(String value) {
                value.getClass();
                this.bitField0_ |= 8;
                this.trackRemoteId_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setDownloadPriority(int value) {
                this.bitField0_ |= 32;
                this.downloadPriority_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setDownloadSeekMillis(long value) {
                this.bitField0_ |= 64;
                this.downloadSeekMillis_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setFirstByteLatencyMillis(long value) {
                this.bitField0_ |= 128;
                this.firstByteLatencyMillis_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setCompleteDownloadLatencyMillis(long value) {
                this.bitField0_ |= 256;
                this.completeDownloadLatencyMillis_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setDownloadPacketLatencyInfo(DownloadPacketLatencyInfo value) {
                value.getClass();
                this.downloadPacketLatencyInfo_ = value;
                this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTotalWaitBeforeRetryingLatencyMillis(int value) {
                this.bitField0_ |= 1024;
                this.totalWaitBeforeRetryingLatencyMillis_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNumAttempts(int value) {
                this.bitField0_ |= 2048;
                this.numAttempts_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNetworkType(NetworkType value) {
                this.networkType_ = value.getNumber();
                this.bitField0_ |= 4096;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNetworkSubtype(NetworkSubtype value) {
                this.networkSubtype_ = value.getNumber();
                this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setInitialHttpUrl(String value) {
                value.getClass();
                this.bitField0_ |= 16384;
                this.initialHttpUrl_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setFinalHttpUrl(String value) {
                value.getClass();
                this.bitField0_ |= 32768;
                this.finalHttpUrl_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setHttpRangeHeaderValue(String value) {
                value.getClass();
                this.bitField0_ |= 65536;
                this.httpRangeHeaderValue_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setHttpResponseCode(int value) {
                this.bitField0_ |= 131072;
                this.httpResponseCode_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setDownloadSizeBytes(long value) {
                this.bitField0_ |= 262144;
                this.downloadSizeBytes_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setDownloadOwnerType(DownloadOwnerType value) {
                this.downloadOwnerType_ = value.getNumber();
                this.bitField0_ |= 8388608;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<DownloadEventInfo, DownloadEventInfo.Builder> implements DownloadEventInfoOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(DownloadEventInfo.DEFAULT_INSTANCE);
                }

                public Builder setDownloadEventType(DownloadEventType value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setDownloadEventType(value);
                    return this;
                }

                public Builder setDownloadContentType(DownloadContentType value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setDownloadContentType(value);
                    return this;
                }

                public Builder setTrackId(String value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setTrackId(value);
                    return this;
                }

                public Builder setTrackRemoteId(String value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setTrackRemoteId(value);
                    return this;
                }

                public Builder setDownloadPriority(int value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setDownloadPriority(value);
                    return this;
                }

                public Builder setDownloadSeekMillis(long value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setDownloadSeekMillis(value);
                    return this;
                }

                public Builder setFirstByteLatencyMillis(long value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setFirstByteLatencyMillis(value);
                    return this;
                }

                public Builder setCompleteDownloadLatencyMillis(long value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setCompleteDownloadLatencyMillis(value);
                    return this;
                }

                public Builder setDownloadPacketLatencyInfo(DownloadPacketLatencyInfo value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setDownloadPacketLatencyInfo(value);
                    return this;
                }

                public Builder setTotalWaitBeforeRetryingLatencyMillis(int value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setTotalWaitBeforeRetryingLatencyMillis(value);
                    return this;
                }

                public Builder setNumAttempts(int value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setNumAttempts(value);
                    return this;
                }

                public Builder setNetworkType(NetworkType value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setNetworkType(value);
                    return this;
                }

                public Builder setNetworkSubtype(NetworkSubtype value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setNetworkSubtype(value);
                    return this;
                }

                public Builder setInitialHttpUrl(String value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setInitialHttpUrl(value);
                    return this;
                }

                public Builder setFinalHttpUrl(String value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setFinalHttpUrl(value);
                    return this;
                }

                public Builder setHttpRangeHeaderValue(String value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setHttpRangeHeaderValue(value);
                    return this;
                }

                public Builder setHttpResponseCode(int value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setHttpResponseCode(value);
                    return this;
                }

                public Builder setDownloadSizeBytes(long value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setDownloadSizeBytes(value);
                    return this;
                }

                public Builder setDownloadOwnerType(DownloadOwnerType value) {
                    copyOnWrite();
                    ((DownloadEventInfo) this.instance).setDownloadOwnerType(value);
                    return this;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new DownloadEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0013\u0000\u0001\u0001\u0019\u0013\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\b\u0002\u0004\b\u0003\u0006\u0004\u0005\u0007\u0002\u0006\b\u0002\u0007\t\u0002\b\n\f\f\u000b\f\r\f\b\u000e\r\b\u000f\u000e\b\u0010\u000f\u0004\u0011\u0010\u0002\u0012\u0015\f\u0017\u0017\t\t\u0018\u0004\n\u0019\u0004\u000b", new Object[]{"bitField0_", "downloadEventType_", DownloadEventType.internalGetVerifier(), "downloadContentType_", DownloadContentType.internalGetVerifier(), "trackId_", "trackRemoteId_", "downloadPriority_", "downloadSeekMillis_", "firstByteLatencyMillis_", "completeDownloadLatencyMillis_", "networkType_", NetworkType.internalGetVerifier(), "networkSubtype_", NetworkSubtype.internalGetVerifier(), "initialHttpUrl_", "finalHttpUrl_", "httpRangeHeaderValue_", "httpResponseCode_", "downloadSizeBytes_", "downloadOwnerType_", DownloadOwnerType.internalGetVerifier(), "downloadPacketLatencyInfo_", "totalWaitBeforeRetryingLatencyMillis_", "numAttempts_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<DownloadEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (DownloadEventInfo.class) {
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
                DownloadEventInfo downloadEventInfo = new DownloadEventInfo();
                DEFAULT_INSTANCE = downloadEventInfo;
                GeneratedMessageLite.registerDefaultInstance(DownloadEventInfo.class, downloadEventInfo);
            }

            public static Parser<DownloadEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }
        }

        /* loaded from: classes2.dex */
        public static final class TimingEventInfo extends GeneratedMessageLite<TimingEventInfo, TimingEventInfo.Builder> implements TimingEventInfoOrBuilder {

            private static final TimingEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<TimingEventInfo> PARSER;
            private int bitField0_;
            private int eventType_;
            private int timingType_;

            private TimingEventInfo() {
            }

            /* loaded from: classes2.dex */
            public enum EventType implements Internal.EnumLite {
                UNKNOWN_EVENT_TYPE(0),
                CAST_SENDER_CONNECT(1),
                CAST_SENDER_GET_CAST_TOKEN(2),
                CAST_SENDER_GET_QUEUE(3),
                CAST_SENDER_LAUNCH_OR_JOIN_APP(4),
                CAST_SENDER_LOAD(5),
                CAST_SENDER_PLAY(6),
                CAST_SENDER_RECEIVER_JOIN_SESSION(7),
                CAST_SENDER_SELECT_ROUTE(8),
                CAST_SENDER_SET_QUEUE_LOCAL(9),
                CAST_SENDER_SET_QUEUE_REMOTE(10),
                CAST_SENDER_SET_QUEUE_TOTAL(11),
                CAST_RECEIVER_MPLAY_REQUEST(12),
                CAST_RECEIVER_PLAYING_OR_READY(13),
                SKYJAMFE_FONT_DOWNLOAD_VIA_FONT_LOADER(14),
                UI_REQUEST_PLAYBACK(15),
                PLAYER_REQUEST_PLAYBACK(16),
                AUDIO_START(17),
                WEB_MSE_PLAY(18),
                SKYJAMFE_FONT_DOWNLOAD_VIA_WINDOW_PERFORMANCE(19),
                SKYJAMFE_STATIC_ASSET_CSS_DOWNLOAD(20),
                SKYJAMFE_STATIC_ASSET_CSS_DOWNLOAD_SW(21),
                SKYJAMFE_STATIC_ASSET_JS_DOWNLOAD(22),
                SKYJAMFE_STATIC_ASSET_JS_DOWNLOAD_SW(23);
                
                private static final Internal.EnumLiteMap<EventType> internalValueMap = new Internal.EnumLiteMap<EventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public EventType findValueByNumber(int number) {
                        return EventType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static EventType forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_EVENT_TYPE;
                        case 1:
                            return CAST_SENDER_CONNECT;
                        case 2:
                            return CAST_SENDER_GET_CAST_TOKEN;
                        case 3:
                            return CAST_SENDER_GET_QUEUE;
                        case 4:
                            return CAST_SENDER_LAUNCH_OR_JOIN_APP;
                        case 5:
                            return CAST_SENDER_LOAD;
                        case 6:
                            return CAST_SENDER_PLAY;
                        case 7:
                            return CAST_SENDER_RECEIVER_JOIN_SESSION;
                        case 8:
                            return CAST_SENDER_SELECT_ROUTE;
                        case 9:
                            return CAST_SENDER_SET_QUEUE_LOCAL;
                        case 10:
                            return CAST_SENDER_SET_QUEUE_REMOTE;
                        case 11:
                            return CAST_SENDER_SET_QUEUE_TOTAL;
                        case 12:
                            return CAST_RECEIVER_MPLAY_REQUEST;
                        case 13:
                            return CAST_RECEIVER_PLAYING_OR_READY;
                        case 14:
                            return SKYJAMFE_FONT_DOWNLOAD_VIA_FONT_LOADER;
                        case 15:
                            return UI_REQUEST_PLAYBACK;
                        case 16:
                            return PLAYER_REQUEST_PLAYBACK;
                        case 17:
                            return AUDIO_START;
                        case 18:
                            return WEB_MSE_PLAY;
                        case 19:
                            return SKYJAMFE_FONT_DOWNLOAD_VIA_WINDOW_PERFORMANCE;
                        case 20:
                            return SKYJAMFE_STATIC_ASSET_CSS_DOWNLOAD;
                        case 21:
                            return SKYJAMFE_STATIC_ASSET_CSS_DOWNLOAD_SW;
                        case 22:
                            return SKYJAMFE_STATIC_ASSET_JS_DOWNLOAD;
                        case 23:
                            return SKYJAMFE_STATIC_ASSET_JS_DOWNLOAD_SW;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return EventTypeVerifier.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class EventTypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new EventTypeVerifier();

                    private EventTypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return EventType.forNumber(number) != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                EventType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum TimingType implements Internal.EnumLite {
                UNKNOWN_TIMING_TYPE(0),
                BEFORE(1),
                AFTER(2),
                LATENCY(3);
                
                private static final Internal.EnumLiteMap<TimingType> internalValueMap = new Internal.EnumLiteMap<TimingType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public TimingType findValueByNumber(int number) {
                        return TimingType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static TimingType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value == 3) {
                                    return LATENCY;
                                }
                                return null;
                            }
                            return AFTER;
                        }
                        return BEFORE;
                    }
                    return UNKNOWN_TIMING_TYPE;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return TimingTypeVerifier.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class TimingTypeVerifier implements Internal.EnumVerifier {

                    static final Internal.EnumVerifier INSTANCE = new TimingTypeVerifier();

                    private TimingTypeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return TimingType.forNumber(number) != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                TimingType(int value) {
                    this.value = value;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEventType(EventType value) {
                this.eventType_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTimingType(TimingType value) {
                this.timingType_ = value.getNumber();
                this.bitField0_ |= 2;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<TimingEventInfo, TimingEventInfo.Builder> implements TimingEventInfoOrBuilder {
                public com.google.protobuf.GeneratedMessageLite instance;

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(TimingEventInfo.DEFAULT_INSTANCE);
                }

                public Builder setEventType(EventType value) {
                    copyOnWrite();
                    ((TimingEventInfo) this.instance).setEventType(value);
                    return this;
                }

                public Builder setTimingType(TimingType value) {
                    copyOnWrite();
                    ((TimingEventInfo) this.instance).setTimingType(value);
                    return this;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new TimingEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001", new Object[]{"bitField0_", "eventType_", EventType.internalGetVerifier(), "timingType_", TimingType.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<TimingEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (TimingEventInfo.class) {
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
                TimingEventInfo timingEventInfo = new TimingEventInfo();
                DEFAULT_INSTANCE = timingEventInfo;
                GeneratedMessageLite.registerDefaultInstance(TimingEventInfo.class, timingEventInfo);
            }

            public static Parser<TimingEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }
        }

        /* loaded from: classes2.dex */
        public static final class CastEventInfo extends GeneratedMessageLite<CastEventInfo, CastEventInfo.Builder> implements CastEventInfoOrBuilder {

            private static final CastEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<CastEventInfo> PARSER;

            private CastEventInfo() {
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<CastEventInfo, CastEventInfo.Builder> implements CastEventInfoOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(CastEventInfo.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new CastEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<CastEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (CastEventInfo.class) {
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
                CastEventInfo castEventInfo = new CastEventInfo();
                DEFAULT_INSTANCE = castEventInfo;
                GeneratedMessageLite.registerDefaultInstance(CastEventInfo.class, castEventInfo);
            }

            public static Parser<CastEventInfo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }
        }

        /* loaded from: classes2.dex */
        public static final class CastSenderEventInfo extends GeneratedMessageLite<CastSenderEventInfo, CastSenderEventInfo.Builder> implements CastSenderEventInfoOrBuilder {
            private static final CastSenderEventInfo DEFAULT_INSTANCE;
            private static volatile Parser<CastSenderEventInfo> PARSER;

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<CastSenderEventInfo, CastSenderEventInfo.Builder> implements CastSenderEventInfoOrBuilder {
                private Builder() {
                    super(CastSenderEventInfo.DEFAULT_INSTANCE);
                }

                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }
            }

            /* loaded from: classes2.dex */
            public interface RouteInfoOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public static final class SmartSpeakerStatus extends GeneratedMessageLite<SmartSpeakerStatus, SmartSpeakerStatus.Builder> implements SmartSpeakerStatusOrBuilder {

                public java.lang.String message_;

                private static final SmartSpeakerStatus DEFAULT_INSTANCE;
                private static volatile Parser<SmartSpeakerStatus> PARSER;
                private int bitField0_;
                private int code_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<SmartSpeakerStatus, SmartSpeakerStatus.Builder> implements SmartSpeakerStatusOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(SmartSpeakerStatus.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setCode(SmartSpeakerStatusCode value) {
                        copyOnWrite();
                        ((SmartSpeakerStatus) this.instance).setCode(value);
                        return this;
                    }

                    public Builder setMessage(String value) {
                        copyOnWrite();
                        ((SmartSpeakerStatus) this.instance).setMessage(value);
                        return this;
                    }
                }

                static {
                    SmartSpeakerStatus smartSpeakerStatus = new SmartSpeakerStatus();
                    DEFAULT_INSTANCE = smartSpeakerStatus;
                    GeneratedMessageLite.registerDefaultInstance(SmartSpeakerStatus.class, smartSpeakerStatus);
                }

                private SmartSpeakerStatus() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<SmartSpeakerStatus> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setCode(SmartSpeakerStatusCode value) {
                    this.code_ = value.getNumber();
                    this.bitField0_ |= 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setMessage(String value) {
                    value.getClass();
                    this.bitField0_ |= 2;
                    this.message_ = value;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new SmartSpeakerStatus();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\b\u0001", new Object[]{"bitField0_", "code_", SmartSpeakerStatusCode.internalGetVerifier(), "message_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<SmartSpeakerStatus> parser = PARSER;
                            if (parser == null) {
                                synchronized (SmartSpeakerStatus.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface SmartSpeakerStatusOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public interface StatusOrBuilder extends MessageLiteOrBuilder {
            }

            /* loaded from: classes2.dex */
            public static final class TrackInfo extends GeneratedMessageLite<TrackInfo, TrackInfo.Builder> implements TrackInfoOrBuilder {


                private static final TrackInfo DEFAULT_INSTANCE;
                private int bitField0_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<TrackInfo, TrackInfo.Builder> implements TrackInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(TrackInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setItemId(String value) {
                        copyOnWrite();
                        ((TrackInfo) this.instance).setItemId(value);
                        return this;
                    }
                }

                static {
                    TrackInfo trackInfo = new TrackInfo();
                    DEFAULT_INSTANCE = trackInfo;
                    GeneratedMessageLite.registerDefaultInstance(TrackInfo.class, trackInfo);
                }

                private TrackInfo() {
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<TrackInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String itemId_;
                public void setItemId(String value) {
                    value.getClass();
                    this.bitField0_ |= 4;
                    this.itemId_ = value;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new TrackInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003\b\u0002", new Object[]{"bitField0_", "itemId_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<TrackInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (TrackInfo.class) {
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
            }

            /* loaded from: classes2.dex */
            public interface TrackInfoOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                CastSenderEventInfo castSenderEventInfo = new CastSenderEventInfo();
                DEFAULT_INSTANCE = castSenderEventInfo;
                GeneratedMessageLite.registerDefaultInstance(CastSenderEventInfo.class, castSenderEventInfo);
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new CastSenderEventInfo();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<CastSenderEventInfo> parser = PARSER;
                        if (parser == null) {
                            synchronized (CastSenderEventInfo.class) {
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

            public CastSenderEventInfo() {
            }

            /* loaded from: classes2.dex */
            public enum SenderType implements Internal.EnumLite {
                UNKNOWN_SENDER_TYPE(0),
                ANDROID(1),
                IOS(2),
                WEB(3);
                
                private static final Internal.EnumLiteMap<SenderType> internalValueMap = new Internal.EnumLiteMap<SenderType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SenderType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public SenderType findValueByNumber(int number) {
                        return SenderType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static SenderType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value == 3) {
                                    return WEB;
                                }
                                return null;
                            }
                            return IOS;
                        }
                        return ANDROID;
                    }
                    return UNKNOWN_SENDER_TYPE;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                SenderType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum ReceiverType implements Internal.EnumLite {
                UNKNOWN_RECEIVER_TYPE(0),
                CHROMECAST(1),
                SMART_SPEAKER(2);
                
                private static final Internal.EnumLiteMap<ReceiverType> internalValueMap = new Internal.EnumLiteMap<ReceiverType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ReceiverType findValueByNumber(int number) {
                        return ReceiverType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static ReceiverType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value == 2) {
                                return SMART_SPEAKER;
                            }
                            return null;
                        }
                        return CHROMECAST;
                    }
                    return UNKNOWN_RECEIVER_TYPE;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                ReceiverType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum EventType implements Internal.EnumLite {
                UNKNOWN_EVENT_TYPE(0),
                CONNECT_TO_RECEIVER(1),
                LAUNCH_RECEIVER_APPLICATION(2),
                JOIN_RECEIVER_APPLICATION(3),
                JOIN_RECEIVER_SESSION(4),
                FORCE_CREATE_SESSION(5),
                CAST_TOKEN_FETCH(6),
                LOAD_QUEUE(7),
                REFRESH_QUEUE(8),
                RESET_QUEUE(9),
                PLAY(10),
                PAUSE(11),
                SEEK(12),
                SKIP_TO_ITEM(19),
                VOLUME_CHANGE(13),
                WOODSTOCK_SKIP(14),
                REMOTE_MEDIA_PLAYER_STATE_CHANGED(15),
                RECEIVER_APPLICATION_DISCONNECTED(16),
                LEAVE_RECEIVER_SESSION(17),
                TEAR_DOWN_SESSION(18),
                SMART_SPEAKER_GROUP_STATE_CHANGED(20);
                
                private static final Internal.EnumLiteMap<EventType> internalValueMap = new Internal.EnumLiteMap<EventType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public EventType findValueByNumber(int number) {
                        return EventType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static EventType forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_EVENT_TYPE;
                        case 1:
                            return CONNECT_TO_RECEIVER;
                        case 2:
                            return LAUNCH_RECEIVER_APPLICATION;
                        case 3:
                            return JOIN_RECEIVER_APPLICATION;
                        case 4:
                            return JOIN_RECEIVER_SESSION;
                        case 5:
                            return FORCE_CREATE_SESSION;
                        case 6:
                            return CAST_TOKEN_FETCH;
                        case 7:
                            return LOAD_QUEUE;
                        case 8:
                            return REFRESH_QUEUE;
                        case 9:
                            return RESET_QUEUE;
                        case 10:
                            return PLAY;
                        case 11:
                            return PAUSE;
                        case 12:
                            return SEEK;
                        case 13:
                            return VOLUME_CHANGE;
                        case 14:
                            return WOODSTOCK_SKIP;
                        case 15:
                            return REMOTE_MEDIA_PLAYER_STATE_CHANGED;
                        case 16:
                            return RECEIVER_APPLICATION_DISCONNECTED;
                        case 17:
                            return LEAVE_RECEIVER_SESSION;
                        case 18:
                            return TEAR_DOWN_SESSION;
                        case 19:
                            return SKIP_TO_ITEM;
                        case 20:
                            return SMART_SPEAKER_GROUP_STATE_CHANGED;
                        default:
                            return null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                EventType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum EventState implements Internal.EnumLite {
                UNKNOWN_EVENT_STATE(0),
                SENT(1),
                SUCCEEDED(2),
                FAILED(3),
                LOCAL_ERROR(4);
                
                private static final Internal.EnumLiteMap<EventState> internalValueMap = new Internal.EnumLiteMap<EventState>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public EventState findValueByNumber(int number) {
                        return EventState.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static EventState forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value != 3) {
                                    if (value == 4) {
                                        return LOCAL_ERROR;
                                    }
                                    return null;
                                }
                                return FAILED;
                            }
                            return SUCCEEDED;
                        }
                        return SENT;
                    }
                    return UNKNOWN_EVENT_STATE;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                EventState(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum PlayerState implements Internal.EnumLite {
                UNKNOWN_PLAYER_STATE(0),
                IDLE_REASON_CANCELED(1),
                IDLE_REASON_ERROR(2),
                IDLE_REASON_FINISHED(3),
                IDLE_REASON_INTERRUPTED(4),
                IDLE_REASON_NONE(5),
                BUFFERING(6),
                PLAYING(7),
                PAUSED(8),
                NEW_PLAYER_STATE(9);
                
                private static final Internal.EnumLiteMap<PlayerState> internalValueMap = new Internal.EnumLiteMap<PlayerState>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public PlayerState findValueByNumber(int number) {
                        return PlayerState.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static PlayerState forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_PLAYER_STATE;
                        case 1:
                            return IDLE_REASON_CANCELED;
                        case 2:
                            return IDLE_REASON_ERROR;
                        case 3:
                            return IDLE_REASON_FINISHED;
                        case 4:
                            return IDLE_REASON_INTERRUPTED;
                        case 5:
                            return IDLE_REASON_NONE;
                        case 6:
                            return BUFFERING;
                        case 7:
                            return PLAYING;
                        case 8:
                            return PAUSED;
                        case 9:
                            return NEW_PLAYER_STATE;
                        default:
                            return null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                PlayerState(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum LocalErrorType implements Internal.EnumLite {
                UNKNOWN_LOCAL_ERROR_TYPE(0),
                INVALID_API_CLIENT(1),
                JSON_EXCEPTION(2),
                UNINITIALIZED_API_CLIENT(3);
                
                private static final Internal.EnumLiteMap<LocalErrorType> internalValueMap = new Internal.EnumLiteMap<LocalErrorType>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public LocalErrorType findValueByNumber(int number) {
                        return LocalErrorType.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static LocalErrorType forNumber(int value) {
                    if (value != 0) {
                        if (value != 1) {
                            if (value != 2) {
                                if (value == 3) {
                                    return UNINITIALIZED_API_CLIENT;
                                }
                                return null;
                            }
                            return JSON_EXCEPTION;
                        }
                        return INVALID_API_CLIENT;
                    }
                    return UNKNOWN_LOCAL_ERROR_TYPE;
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                LocalErrorType(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public enum SmartSpeakerStatusCode implements Internal.EnumLite {
                UNKNOWN_SMART_SPEAKER_STATUS_CODE(0),
                UNRECOGNIZED_SMART_SPEAKER_STATUS(1),
                SOCKET_ERROR_PEER_DISCONNECTED(2),
                SOCKET_ERROR_IO(3),
                SOCKET_ERROR_TIMEOUT(4),
                SOCKET_ERROR_SSL(5),
                SOCKET_ERROR_PROTOCOL(6),
                SESSION_STATE_CONNECTED(7),
                ERROR_SESSION_EVICTED(8),
                ERROR_SESSION_MOVED(9),
                ERROR_SESSION_JOIN_FAILED(10),
                ERROR_SESSION_TERMINATED(11),
                ERROR_SESSION_IN_PROGRESS(12),
                GROUP_STATUS_MOVED(13),
                GROUP_STATUS_UPDATED(14),
                GROUP_STATUS_GONE(15);
                
                private static final Internal.EnumLiteMap<SmartSpeakerStatusCode> internalValueMap = new Internal.EnumLiteMap<SmartSpeakerStatusCode>() { // from class: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public SmartSpeakerStatusCode findValueByNumber(int number) {
                        return SmartSpeakerStatusCode.forNumber(number);
                    }
                };
                private final int value;

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                public static SmartSpeakerStatusCode forNumber(int value) {
                    switch (value) {
                        case 0:
                            return UNKNOWN_SMART_SPEAKER_STATUS_CODE;
                        case 1:
                            return UNRECOGNIZED_SMART_SPEAKER_STATUS;
                        case 2:
                            return SOCKET_ERROR_PEER_DISCONNECTED;
                        case 3:
                            return SOCKET_ERROR_IO;
                        case 4:
                            return SOCKET_ERROR_TIMEOUT;
                        case 5:
                            return SOCKET_ERROR_SSL;
                        case 6:
                            return SOCKET_ERROR_PROTOCOL;
                        case 7:
                            return SESSION_STATE_CONNECTED;
                        case 8:
                            return ERROR_SESSION_EVICTED;
                        case 9:
                            return ERROR_SESSION_MOVED;
                        case 10:
                            return ERROR_SESSION_JOIN_FAILED;
                        case 11:
                            return ERROR_SESSION_TERMINATED;
                        case 12:
                            return ERROR_SESSION_IN_PROGRESS;
                        case 13:
                            return GROUP_STATUS_MOVED;
                        case 14:
                            return GROUP_STATUS_UPDATED;
                        case 15:
                            return GROUP_STATUS_GONE;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return SmartSpeakerStatusCodeVerifier.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* loaded from: classes2.dex */
                public static final class SmartSpeakerStatusCodeVerifier implements Internal.EnumVerifier {
                    static final Internal.EnumVerifier INSTANCE = new SmartSpeakerStatusCodeVerifier();


                    private SmartSpeakerStatusCodeVerifier() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int number) {
                        return SmartSpeakerStatusCode.forNumber(number) != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
                }

                SmartSpeakerStatusCode(int value) {
                    this.value = value;
                }
            }

            /* loaded from: classes2.dex */
            public static final class Status extends GeneratedMessageLite<Status, Status.Builder> implements StatusOrBuilder {


                private static final Status DEFAULT_INSTANCE;
                private int bitField0_;
                private int code_;

                private Status() {
                }

                public int getCode() {
                    return this.code_;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setCode(int value) {
                    this.bitField0_ |= 1;
                    this.code_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String message_;
                public void setMessage(String value) {
                    value.getClass();
                    this.bitField0_ |= 2;
                    this.message_ = value;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<Status, Status.Builder> implements StatusOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    private Builder() {
                        super(Status.DEFAULT_INSTANCE);
                    }

                    public int getCode() {
                        return ((Status) this.instance).getCode();
                    }

                    public Builder setCode(int value) {
                        copyOnWrite();
                        ((Status) this.instance).setCode(value);
                        return this;
                    }

                    public Builder setMessage(String value) {
                        copyOnWrite();
                        ((Status) this.instance).setMessage(value);
                        return this;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new Status();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001", new Object[]{"bitField0_", "code_", "message_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Status> parser = PARSER;
                            if (parser == null) {
                                synchronized (Status.class) {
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
                    Status status = new Status();
                    DEFAULT_INSTANCE = status;
                    GeneratedMessageLite.registerDefaultInstance(Status.class, status);
                }

                public static Parser<Status> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }
            }

            /* loaded from: classes2.dex */
            public static final class RouteInfo extends GeneratedMessageLite<RouteInfo, RouteInfo.Builder> implements RouteInfoOrBuilder {






                private static final RouteInfo DEFAULT_INSTANCE;
                private int bitField0_;

                /* loaded from: classes2.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<RouteInfo, RouteInfo.Builder> implements RouteInfoOrBuilder {
                    public com.google.protobuf.GeneratedMessageLite instance;

                    private Builder() {
                        super(RouteInfo.DEFAULT_INSTANCE);
                    }

                    /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                        this();
                    }

                    public Builder setAppContext(String value) {
                        copyOnWrite();
                        ((RouteInfo) this.instance).setAppContext(value);
                        return this;
                    }

                    public Builder setAppId(String value) {
                        copyOnWrite();
                        ((RouteInfo) this.instance).setAppId(value);
                        return this;
                    }

                    public Builder setRouteId(String value) {
                        copyOnWrite();
                        ((RouteInfo) this.instance).setRouteId(value);
                        return this;
                    }

                    public Builder setRouteName(String value) {
                        copyOnWrite();
                        ((RouteInfo) this.instance).setRouteName(value);
                        return this;
                    }

                    public Builder setSessionId(String value) {
                        copyOnWrite();
                        ((RouteInfo) this.instance).setSessionId(value);
                        return this;
                    }
                }

                static {
                    RouteInfo routeInfo = new RouteInfo();
                    DEFAULT_INSTANCE = routeInfo;
                    GeneratedMessageLite.registerDefaultInstance(RouteInfo.class, routeInfo);
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Parser<RouteInfo> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String appContext_;
                public void setAppContext(String value) {
                    value.getClass();
                    this.bitField0_ |= 16;
                    this.appContext_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String appId_;
                public void setAppId(String value) {
                    value.getClass();
                    this.bitField0_ |= 8;
                    this.appId_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String sessionId_;
                public void setSessionId(String value) {
                    value.getClass();
                    this.bitField0_ |= 4;
                    this.sessionId_ = value;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                        case 1:
                            return new RouteInfo();
                        case 2:
                            return new Builder(null);
                        case 3:
                            return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\b\u0002\u0004\b\u0003\u0005\b\u0004", new Object[]{"bitField0_", "routeName_", "routeId_", "sessionId_", "appId_", "appContext_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<RouteInfo> parser = PARSER;
                            if (parser == null) {
                                synchronized (RouteInfo.class) {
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

                private RouteInfo() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String routeName_;
                public void setRouteName(String value) {
                    value.getClass();
                    this.bitField0_ |= 1;
                    this.routeName_ = value;
                }

                /* JADX INFO: Access modifiers changed from: private */
                private String routeId_;
                public void setRouteId(String value) {
                    value.getClass();
                    this.bitField0_ |= 2;
                    this.routeId_ = value;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        /* Phase01: decompiler dropped enum; rebuilt from dex */
        public enum AdEventInfo {
            audioAdEventInfo(0),
            cachedSize(1),
            displayAdEventInfo(2),
            oneof_ad_event_info_(3),
            videoAdEventInfo(4);
            private final int value;

            AdEventInfo(int value) {
                this.value = value;
            }

            public int getNumber() {
                return this.value;
            }

            public static AdEventInfo forNumber(int number) {
                for (AdEventInfo e : values()) {
                    if (e.getNumber() == number) {
                        return e;
                    }
                }
                return null;
            }
        }
    }

    /* renamed from: com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient$1  reason: invalid class name */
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
