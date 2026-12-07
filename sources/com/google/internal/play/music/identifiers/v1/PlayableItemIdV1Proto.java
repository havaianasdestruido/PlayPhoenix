package com.google.internal.play.music.identifiers.v1;

import com.google.internal.play.music.identifiers.v1.ArtistIdV1Proto;
import com.google.internal.play.music.identifiers.v1.AudioIdV1Proto;
import com.google.internal.play.music.identifiers.v1.AudioListIdV1Proto;
import com.google.internal.play.music.identifiers.v1.RadioSeedIdV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class PlayableItemIdV1Proto {

    /* loaded from: classes2.dex */
    public interface PlayableItemIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class PlayableItemId extends GeneratedMessageLite<PlayableItemId, PlayableItemId.Builder> implements PlayableItemIdOrBuilder {
        private static final PlayableItemId DEFAULT_INSTANCE;
        private static volatile Parser<PlayableItemId> PARSER;
        private int typeCase_ = 0;
        private Object type_;

        private PlayableItemId() {
        }

        /* loaded from: classes2.dex */
        public enum TypeCase {
            AUDIO(1),
            AUDIO_LIST(2),
            RADIO_SEED(3),
            ARTIST(4),
            TYPE_NOT_SET(0);
            
            private final int value;

            TypeCase(int value) {
                this.value = value;
            }

            public static TypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value != 3) {
                                if (value == 4) {
                                    return ARTIST;
                                }
                                return null;
                            }
                            return RADIO_SEED;
                        }
                        return AUDIO_LIST;
                    }
                    return AUDIO;
                }
                return TYPE_NOT_SET;
            }
        }

        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        public AudioIdV1Proto.AudioId getAudio() {
            if (this.typeCase_ == 1) {
                return (AudioIdV1Proto.AudioId) this.type_;
            }
            return AudioIdV1Proto.AudioId.getDefaultInstance();
        }

        public AudioListIdV1Proto.AudioListId getAudioList() {
            if (this.typeCase_ == 2) {
                return (AudioListIdV1Proto.AudioListId) this.type_;
            }
            return AudioListIdV1Proto.AudioListId.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAudioList(AudioListIdV1Proto.AudioListId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 2;
        }

        public RadioSeedIdV1Proto.RadioSeedId getRadioSeed() {
            if (this.typeCase_ == 3) {
                return (RadioSeedIdV1Proto.RadioSeedId) this.type_;
            }
            return RadioSeedIdV1Proto.RadioSeedId.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRadioSeed(RadioSeedIdV1Proto.RadioSeedId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 3;
        }

        public ArtistIdV1Proto.ArtistId getArtist() {
            if (this.typeCase_ == 4) {
                return (ArtistIdV1Proto.ArtistId) this.type_;
            }
            return ArtistIdV1Proto.ArtistId.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setArtist(ArtistIdV1Proto.ArtistId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 4;
        }

        public static PlayableItemId parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return (PlayableItemId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PlayableItemId, PlayableItemId.Builder> implements PlayableItemIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PlayableItemId.DEFAULT_INSTANCE);
            }

            public Builder setAudioList(AudioListIdV1Proto.AudioListId.Builder builderForValue) {
                copyOnWrite();
                ((PlayableItemId) this.instance).setAudioList(builderForValue.build());
                return this;
            }

            public Builder setRadioSeed(RadioSeedIdV1Proto.RadioSeedId value) {
                copyOnWrite();
                ((PlayableItemId) this.instance).setRadioSeed(value);
                return this;
            }

            public Builder setArtist(ArtistIdV1Proto.ArtistId.Builder builderForValue) {
                copyOnWrite();
                ((PlayableItemId) this.instance).setArtist(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PlayableItemId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"type_", "typeCase_", AudioIdV1Proto.AudioId.class, AudioListIdV1Proto.AudioListId.class, RadioSeedIdV1Proto.RadioSeedId.class, ArtistIdV1Proto.ArtistId.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PlayableItemId> parser = PARSER;
                    if (parser == null) {
                        synchronized (PlayableItemId.class) {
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
            PlayableItemId playableItemId = new PlayableItemId();
            DEFAULT_INSTANCE = playableItemId;
            GeneratedMessageLite.registerDefaultInstance(PlayableItemId.class, playableItemId);
        }

        public static PlayableItemId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto$1  reason: invalid class name */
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
