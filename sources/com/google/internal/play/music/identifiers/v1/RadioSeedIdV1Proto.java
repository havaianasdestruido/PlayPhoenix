package com.google.internal.play.music.identifiers.v1;

import com.google.internal.play.music.identifiers.v1.AlbumReleaseIdV1Proto;
import com.google.internal.play.music.identifiers.v1.ArtistIdV1Proto;
import com.google.internal.play.music.identifiers.v1.AudioListIdV1Proto;
import com.google.internal.play.music.identifiers.v1.GenreIdV1Proto;
import com.google.internal.play.music.identifiers.v1.TrackIdV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class RadioSeedIdV1Proto {

    /* loaded from: classes2.dex */
    public interface FeelingLuckySeedIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface RadioSeedIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class RadioSeedId extends GeneratedMessageLite<RadioSeedId, RadioSeedId.Builder> implements RadioSeedIdOrBuilder {
        private static final RadioSeedId DEFAULT_INSTANCE;
        private static volatile Parser<RadioSeedId> PARSER;
        private int typeCase_ = 0;
        private Object type_;

        private RadioSeedId() {
        }

        /* loaded from: classes2.dex */
        public enum TypeCase {
            ALBUM_RELEASE(1),
            ARTIST(2),
            CURATED(4),
            FEELING_LUCKY(5),
            GENRE(6),
            LOCKER_PLAYLIST(7),
            TRACK(8),
            TYPE_NOT_SET(0);
            
            private final int value;

            TypeCase(int value) {
                this.value = value;
            }

            public static TypeCase forNumber(int value) {
                switch (value) {
                    case 0:
                        return TYPE_NOT_SET;
                    case 1:
                        return ALBUM_RELEASE;
                    case 2:
                        return ARTIST;
                    case 3:
                    default:
                        return null;
                    case 4:
                        return CURATED;
                    case 5:
                        return FEELING_LUCKY;
                    case 6:
                        return GENRE;
                    case 7:
                        return LOCKER_PLAYLIST;
                    case 8:
                        return TRACK;
                }
            }
        }

        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        public AlbumReleaseIdV1Proto.AlbumReleaseId getAlbumRelease() {
            if (this.typeCase_ == 1) {
                return (AlbumReleaseIdV1Proto.AlbumReleaseId) this.type_;
            }
            return AlbumReleaseIdV1Proto.AlbumReleaseId.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlbumRelease(AlbumReleaseIdV1Proto.AlbumReleaseId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 1;
        }

        public ArtistIdV1Proto.ArtistId getArtist() {
            if (this.typeCase_ == 2) {
                return (ArtistIdV1Proto.ArtistId) this.type_;
            }
            return ArtistIdV1Proto.ArtistId.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setArtist(ArtistIdV1Proto.ArtistId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 2;
        }

        public AudioListIdV1Proto.CuratedPlaylistId getCurated() {
            if (this.typeCase_ == 4) {
                return (AudioListIdV1Proto.CuratedPlaylistId) this.type_;
            }
            return AudioListIdV1Proto.CuratedPlaylistId.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurated(AudioListIdV1Proto.CuratedPlaylistId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeelingLucky(FeelingLuckySeedId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 5;
        }

        public GenreIdV1Proto.GenreId getGenre() {
            if (this.typeCase_ == 6) {
                return (GenreIdV1Proto.GenreId) this.type_;
            }
            return GenreIdV1Proto.GenreId.getDefaultInstance();
        }

        public AudioListIdV1Proto.LockerPlaylistId getLockerPlaylist() {
            if (this.typeCase_ == 7) {
                return (AudioListIdV1Proto.LockerPlaylistId) this.type_;
            }
            return AudioListIdV1Proto.LockerPlaylistId.getDefaultInstance();
        }

        public TrackIdV1Proto.TrackId getTrack() {
            if (this.typeCase_ == 8) {
                return (TrackIdV1Proto.TrackId) this.type_;
            }
            return TrackIdV1Proto.TrackId.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTrack(TrackIdV1Proto.TrackId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 8;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<RadioSeedId, RadioSeedId.Builder> implements RadioSeedIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(RadioSeedId.DEFAULT_INSTANCE);
            }

            public Builder setAlbumRelease(AlbumReleaseIdV1Proto.AlbumReleaseId.Builder builderForValue) {
                copyOnWrite();
                ((RadioSeedId) this.instance).setAlbumRelease(builderForValue.build());
                return this;
            }

            public Builder setArtist(ArtistIdV1Proto.ArtistId.Builder builderForValue) {
                copyOnWrite();
                ((RadioSeedId) this.instance).setArtist(builderForValue.build());
                return this;
            }

            public Builder setCurated(AudioListIdV1Proto.CuratedPlaylistId.Builder builderForValue) {
                copyOnWrite();
                ((RadioSeedId) this.instance).setCurated(builderForValue.build());
                return this;
            }

            public Builder setFeelingLucky(FeelingLuckySeedId.Builder builderForValue) {
                copyOnWrite();
                ((RadioSeedId) this.instance).setFeelingLucky(builderForValue.build());
                return this;
            }

            public Builder setTrack(TrackIdV1Proto.TrackId.Builder builderForValue) {
                copyOnWrite();
                ((RadioSeedId) this.instance).setTrack(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new RadioSeedId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\b\u0007\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000", new Object[]{"type_", "typeCase_", AlbumReleaseIdV1Proto.AlbumReleaseId.class, ArtistIdV1Proto.ArtistId.class, AudioListIdV1Proto.CuratedPlaylistId.class, FeelingLuckySeedId.class, GenreIdV1Proto.GenreId.class, AudioListIdV1Proto.LockerPlaylistId.class, TrackIdV1Proto.TrackId.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RadioSeedId> parser = PARSER;
                    if (parser == null) {
                        synchronized (RadioSeedId.class) {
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
            RadioSeedId radioSeedId = new RadioSeedId();
            DEFAULT_INSTANCE = radioSeedId;
            GeneratedMessageLite.registerDefaultInstance(RadioSeedId.class, radioSeedId);
        }

        public static RadioSeedId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.identifiers.v1.RadioSeedIdV1Proto$1  reason: invalid class name */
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
    public static final class FeelingLuckySeedId extends GeneratedMessageLite<FeelingLuckySeedId, FeelingLuckySeedId.Builder> implements FeelingLuckySeedIdOrBuilder {
        private static final FeelingLuckySeedId DEFAULT_INSTANCE;
        private static volatile Parser<FeelingLuckySeedId> PARSER;
        private int feelingLucky_;

        private FeelingLuckySeedId() {
        }

        /* loaded from: classes2.dex */
        public enum FeelingLucky implements Internal.EnumLite {
            FEELING_LUCKY_UNSPECIFIED(0),
            IFL(1),
            UNRECOGNIZED(-1);
            
            private static final Internal.EnumLiteMap<FeelingLucky> internalValueMap = new Internal.EnumLiteMap<FeelingLucky>() { // from class: com.google.internal.play.music.identifiers.v1.RadioSeedIdV1Proto.FeelingLuckySeedId.FeelingLucky.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public FeelingLucky findValueByNumber(int number) {
                    return FeelingLucky.forNumber(number);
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

            public static FeelingLucky forNumber(int value) {
                if (value != 0) {
                    if (value == 1) {
                        return IFL;
                    }
                    return null;
                }
                return FEELING_LUCKY_UNSPECIFIED;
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

            FeelingLucky(int value) {
                this.value = value;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeelingLucky(FeelingLucky value) {
            this.feelingLucky_ = value.getNumber();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FeelingLuckySeedId, FeelingLuckySeedId.Builder> implements FeelingLuckySeedIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FeelingLuckySeedId.DEFAULT_INSTANCE);
            }

            public Builder setFeelingLucky(FeelingLucky value) {
                copyOnWrite();
                ((FeelingLuckySeedId) this.instance).setFeelingLucky(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FeelingLuckySeedId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"feelingLucky_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FeelingLuckySeedId> parser = PARSER;
                    if (parser == null) {
                        synchronized (FeelingLuckySeedId.class) {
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
            FeelingLuckySeedId feelingLuckySeedId = new FeelingLuckySeedId();
            DEFAULT_INSTANCE = feelingLuckySeedId;
            GeneratedMessageLite.registerDefaultInstance(FeelingLuckySeedId.class, feelingLuckySeedId);
        }
    }
}
