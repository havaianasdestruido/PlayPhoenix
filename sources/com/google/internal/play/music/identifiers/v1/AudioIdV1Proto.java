package com.google.internal.play.music.identifiers.v1;

import com.google.internal.play.music.identifiers.v1.PodcastEpisodeIdV1Proto;
import com.google.internal.play.music.identifiers.v1.TrackIdV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class AudioIdV1Proto {

    /* loaded from: classes2.dex */
    public interface AudioIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class AudioId extends GeneratedMessageLite<AudioId, AudioId.Builder> implements AudioIdOrBuilder {
        private static final AudioId DEFAULT_INSTANCE;
        private static volatile Parser<AudioId> PARSER;
        private int typeCase_ = 0;
        private Object type_;

        private AudioId() {
        }

        /* loaded from: classes2.dex */
        public enum TypeCase {
            TRACK(1),
            PODCAST_EPISODE(2),
            TYPE_NOT_SET(0);
            
            private final int value;

            TypeCase(int value) {
                this.value = value;
            }

            public static TypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value == 2) {
                            return PODCAST_EPISODE;
                        }
                        return null;
                    }
                    return TRACK;
                }
                return TYPE_NOT_SET;
            }
        }

        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        public TrackIdV1Proto.TrackId getTrack() {
            if (this.typeCase_ == 1) {
                return (TrackIdV1Proto.TrackId) this.type_;
            }
            return TrackIdV1Proto.TrackId.getDefaultInstance();
        }

        public PodcastEpisodeIdV1Proto.PodcastEpisodeId getPodcastEpisode() {
            if (this.typeCase_ == 2) {
                return (PodcastEpisodeIdV1Proto.PodcastEpisodeId) this.type_;
            }
            return PodcastEpisodeIdV1Proto.PodcastEpisodeId.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<AudioId, AudioId.Builder> implements AudioIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(AudioId.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new AudioId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"type_", "typeCase_", TrackIdV1Proto.TrackId.class, PodcastEpisodeIdV1Proto.PodcastEpisodeId.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AudioId> parser = PARSER;
                    if (parser == null) {
                        synchronized (AudioId.class) {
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
            AudioId audioId = new AudioId();
            DEFAULT_INSTANCE = audioId;
            GeneratedMessageLite.registerDefaultInstance(AudioId.class, audioId);
        }

        public static AudioId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.identifiers.v1.AudioIdV1Proto$1  reason: invalid class name */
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
