package com.google.wireless.android.skyjam.proto.log.client.nano;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Parser;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;
import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class PlayMusicLogClient {

    /* loaded from: classes2.dex */
    public static abstract class PlaylogMusicClientExtension extends ExtendableMessageNano<PlaylogMusicClientExtension> {
        public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension DEFAULT_INSTANCE;

        public com.google.protobuf.Parser PARSER;






        /* loaded from: classes2.dex */
        public static final class Container extends ExtendableMessageNano<Container> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId containerId;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType containerType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Container.LibraryView libraryView;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType playlistType;

            public int cachedSize;







            public Boolean isWoodstock = null;

            public Container() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType containerType = this.containerType;
                if (containerType != null && containerType != null) {
                    output.writeInt32(1, containerType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId containerId = this.containerId;
                if (containerId != null) {
                    output.writeMessageLite(3, containerId);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType playlistType = this.playlistType;
                if (playlistType != null && playlistType != null) {
                    output.writeInt32(4, playlistType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Container.LibraryView libraryView = this.libraryView;
                if (libraryView != null && libraryView != null) {
                    output.writeInt32(5, libraryView.getNumber());
                }
                Boolean bool = this.isWoodstock;
                if (bool != null) {
                    output.writeBool(6, bool.booleanValue());
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType containerType = this.containerType;
                if (containerType != null && containerType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, containerType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId containerId = this.containerId;
                if (containerId != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(3, containerId);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType playlistType = this.playlistType;
                if (playlistType != null && playlistType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, playlistType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Container.LibraryView libraryView = this.libraryView;
                if (libraryView != null && libraryView != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, libraryView.getNumber());
                }
                Boolean bool = this.isWoodstock;
                if (bool != null) {
                    return computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(6, bool.booleanValue());
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public Container mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 8) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        switch (readInt32) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                                this.containerType = PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.forNumber(readInt32);
                                continue;
                            default:
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    } else if (readTag == 26) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId containerId = (PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId containerId2 = this.containerId;
                        if (containerId2 != null) {
                            containerId = containerId2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId.Builder) containerId).build();
                        }
                        this.containerId = containerId;
                    } else if (readTag == 32) {
                        int position2 = input.getPosition();
                        int readInt322 = input.readInt32();
                        switch (readInt322) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                this.playlistType = PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.forNumber(readInt322);
                                continue;
                            default:
                                input.rewindToPosition(position2);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    } else if (readTag == 40) {
                        int position3 = input.getPosition();
                        int readInt323 = input.readInt32();
                        switch (readInt323) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                this.libraryView = PlayMusicLogClient.PlaylogMusicClientExtension.Container.LibraryView.forNumber(readInt323);
                                continue;
                            default:
                                input.rewindToPosition(position3);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    } else if (readTag != 48) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        this.isWoodstock = Boolean.valueOf(input.readBool());
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum ContainerType {
                ALBUM(0),
                ARTIST(1),
                BROWSE_CATEGORY(2),
                CURATED_RADIO(3),
                EPHEMERAL_INSTANT_MIX(4),
                GENRE(5),
                MY_LIBRARY(6),
                PLAYLIST(7),
                PODCAST_EPISODE(8),
                PODCAST_PODLIST(9),
                PODCAST_SERIES(10),
                RADIO(11),
                SEARCH_TRACKS(12),
                SITUATION(13),
                SUB_SITUATION(14),
                TOP_ALL_ACCESS_TRACKS(15),
                TRACK(16),
                UNKNOWN_CONTAINER_TYPE(17),
                VIDEO(18);
                private final int value;

                ContainerType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static ContainerType forNumber(int number) {
                    for (ContainerType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum PlaylistType {
                CACHED_MUSIC_PLAYLIST(0),
                FOLLOWED_PLAYLIST(1),
                RECENTLY_ADDED_PLAYLIST(2),
                SHARED_WITH_ME_PLAYLIST(3),
                SOUND_SEARCH_PLAYLIST(4),
                STORE_PLAYLIST(5),
                THUMBS_UP_PLAYLIST(6),
                UNKNOWN_PLAYLIST_TYPE(7),
                USER_CREATED_PLAYLIST(8);
                private final int value;

                PlaylistType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static PlaylistType forNumber(int number) {
                    for (PlaylistType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum LibraryView {
                ALBUM_VIEW(0),
                ALL_SONGS(1),
                ARTIST_VIEW(2),
                GENRE_VIEW(3),
                SONGS_SUBSCRIPTION(4),
                SONGS_UPLOADED_PURCHASED(5),
                UNKNOWN_LIBRARY_VIEW(6);
                private final int value;

                LibraryView(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static LibraryView forNumber(int number) {
                    for (LibraryView e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class Card extends ExtendableMessageNano<Card> {
            private static volatile com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Card[] _emptyArray;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection collection;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo parentDetailPage;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Reason reason;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Section section;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Card.Size size;



            public int cachedSize;











            public Container container = null;
            public Integer position = null;
            public String distilledContextToken = null;
            public PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] targetDetailPages = new PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[0];

            public static Card[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (InternalNano.LAZY_INIT_LOCK) {
                        if (_emptyArray == null) {
                            _emptyArray = new Card[0];
                        }
                    }
                }
                return _emptyArray;
            }

            public Card() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                Container container = this.container;
                if (container != null) {
                    output.writeMessage(1, container);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Reason reason = this.reason;
                if (reason != null && reason != null) {
                    output.writeInt32(2, reason.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Card.Size size = this.size;
                if (size != null && size != null) {
                    output.writeInt32(3, size.getNumber());
                }
                Integer num = this.position;
                if (num != null) {
                    output.writeInt32(4, num.intValue());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection cardsCollection = this.collection;
                if (cardsCollection != null) {
                    output.writeMessageLite(5, cardsCollection);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Section section = this.section;
                if (section != null && section != null) {
                    output.writeInt32(6, section.getNumber());
                }
                String str = this.distilledContextToken;
                if (str != null) {
                    output.writeString(7, str);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr = this.targetDetailPages;
                if (detailPageInfoArr != null && detailPageInfoArr.length > 0) {
                    int i = 0;
                    while (true) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr2 = this.targetDetailPages;
                        if (i >= detailPageInfoArr2.length) {
                            break;
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo = detailPageInfoArr2[i];
                        if (detailPageInfo != null) {
                            output.writeMessageLite(11, detailPageInfo);
                        }
                        i++;
                    }
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo2 = this.parentDetailPage;
                if (detailPageInfo2 != null) {
                    output.writeMessageLite(12, detailPageInfo2);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                Container container = this.container;
                if (container != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, container);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Reason reason = this.reason;
                if (reason != null && reason != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, reason.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Card.Size size = this.size;
                if (size != null && size != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, size.getNumber());
                }
                Integer num = this.position;
                if (num != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, num.intValue());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection cardsCollection = this.collection;
                if (cardsCollection != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(5, cardsCollection);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Section section = this.section;
                if (section != null && section != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, section.getNumber());
                }
                String str = this.distilledContextToken;
                if (str != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, str);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr = this.targetDetailPages;
                if (detailPageInfoArr != null && detailPageInfoArr.length > 0) {
                    int i = 0;
                    while (true) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr2 = this.targetDetailPages;
                        if (i >= detailPageInfoArr2.length) {
                            break;
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo = detailPageInfoArr2[i];
                        if (detailPageInfo != null) {
                            computeSerializedSize += CodedOutputStream.computeMessageSize(11, detailPageInfo);
                        }
                        i++;
                    }
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo2 = this.parentDetailPage;
                if (detailPageInfo2 != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(12, detailPageInfo2);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public Card mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 10) {
                        if (this.container == null) {
                            this.container = new Container();
                        }
                        input.readMessage(this.container);
                    } else if (readTag == 16) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        switch (readInt32) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                this.reason = PlayMusicLogClient.PlaylogMusicClientExtension.Reason.forNumber(readInt32);
                                continue;
                            default:
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    } else if (readTag == 24) {
                        int position2 = input.getPosition();
                        int readInt322 = input.readInt32();
                        if (readInt322 == 0 || readInt322 == 1 || readInt322 == 2 || readInt322 == 3) {
                            this.size = PlayMusicLogClient.PlaylogMusicClientExtension.Card.Size.forNumber(readInt322);
                        } else {
                            input.rewindToPosition(position2);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 32) {
                        this.position = Integer.valueOf(input.readInt32());
                    } else if (readTag == 42) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection cardsCollection = (PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection cardsCollection2 = this.collection;
                        if (cardsCollection2 != null) {
                            cardsCollection = cardsCollection2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection.Builder) cardsCollection).build();
                        }
                        this.collection = cardsCollection;
                    } else if (readTag == 48) {
                        int position3 = input.getPosition();
                        int readInt323 = input.readInt32();
                        switch (readInt323) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                                this.section = PlayMusicLogClient.PlaylogMusicClientExtension.Section.forNumber(readInt323);
                                continue;
                            default:
                                input.rewindToPosition(position3);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    } else if (readTag == 58) {
                        this.distilledContextToken = input.readString();
                    } else if (readTag == 90) {
                        int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 90);
                        PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr = this.targetDetailPages;
                        int length = detailPageInfoArr == null ? 0 : detailPageInfoArr.length;
                        int i = repeatedFieldArrayLength + length;
                        PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr2 = new PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[i];
                        if (length != 0) {
                            System.arraycopy(this.targetDetailPages, 0, detailPageInfoArr2, 0, length);
                        }
                        Parser<PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo> parser = PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo.parser();
                        while (length < i - 1) {
                            detailPageInfoArr2[length] = (PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo) input.readMessageLite(parser);
                            input.readTag();
                            length++;
                        }
                        detailPageInfoArr2[length] = (PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo) input.readMessageLite(parser);
                        this.targetDetailPages = detailPageInfoArr2;
                    } else if (readTag != 98) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo2 = this.parentDetailPage;
                        if (detailPageInfo2 != null) {
                            detailPageInfo = detailPageInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo.Builder) detailPageInfo).build();
                        }
                        this.parentDetailPage = detailPageInfo;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class CardsCollectionOrBuilder extends ExtendableMessageNano<CardsCollectionOrBuilder> {
                public CardsCollectionOrBuilder clear() {
                    return this;
                }
                @Override
                public CardsCollectionOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum Size {
                LARGE(0),
                MEDIUM(1),
                SMALL(2),
                UNKNOWN_CARD_SIZE(3);
                private final int value;

                Size(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static Size forNumber(int number) {
                    for (Size e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class CardsCollection extends ExtendableMessageNano<CardsCollection> {
                public CardsCollection clear() {
                    return this;
                }
                @Override
                public CardsCollection mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class PlayerEventInfo extends ExtendableMessageNano<PlayerEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Controller controller;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo loadingInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo playbackErrorInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType playerEventType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo seekInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo trackSideloadedInfo;



            public int cachedSize;
















            public String trackMetajamId = null;
            public String trackLockerId = null;
            public Boolean isRemote = null;
            public PlayInfo playInfo = null;
            public StopInfo stopInfo = null;
            public SkipForwardInfo skipForwardInfo = null;
            public String playOnToken = null;
            public RatingInfo ratingInfo = null;
            public String buildLabel = null;
            public Boolean isPreview = null;

            /* loaded from: classes2.dex */
            public static final class PlayInfo extends ExtendableMessageNano<PlayInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason playbackReason;

                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Storage storage;

                public int cachedSize;









                public Boolean explicitPlay = null;
                public Container container = null;
                public Integer trackLengthPlayedSec = null;
                public Integer totalTrackLengthSec = null;
                public String distilledContextToken = null;

                public PlayInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Boolean bool = this.explicitPlay;
                    if (bool != null) {
                        output.writeBool(1, bool.booleanValue());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.Storage storage = this.storage;
                    if (storage != null && storage != null) {
                        output.writeInt32(2, storage.getNumber());
                    }
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(3, container);
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason playbackReason = this.playbackReason;
                    if (playbackReason != null && playbackReason != null) {
                        output.writeInt32(4, playbackReason.getNumber());
                    }
                    Integer num = this.trackLengthPlayedSec;
                    if (num != null) {
                        output.writeUInt32(5, num.intValue());
                    }
                    Integer num2 = this.totalTrackLengthSec;
                    if (num2 != null) {
                        output.writeUInt32(6, num2.intValue());
                    }
                    String str = this.distilledContextToken;
                    if (str != null) {
                        output.writeString(7, str);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Boolean bool = this.explicitPlay;
                    if (bool != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, bool.booleanValue());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.Storage storage = this.storage;
                    if (storage != null && storage != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, storage.getNumber());
                    }
                    Container container = this.container;
                    if (container != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, container);
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason playbackReason = this.playbackReason;
                    if (playbackReason != null && playbackReason != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, playbackReason.getNumber());
                    }
                    Integer num = this.trackLengthPlayedSec;
                    if (num != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(5, num.intValue());
                    }
                    Integer num2 = this.totalTrackLengthSec;
                    if (num2 != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(6, num2.intValue());
                    }
                    String str = this.distilledContextToken;
                    if (str != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(7, str);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public PlayInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 8) {
                            this.explicitPlay = Boolean.valueOf(input.readBool());
                        } else if (readTag == 16) {
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4) {
                                this.storage = PlayMusicLogClient.PlaylogMusicClientExtension.Storage.forNumber(readInt32);
                            } else {
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                            }
                        } else if (readTag == 26) {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        } else if (readTag == 32) {
                            int position2 = input.getPosition();
                            int readInt322 = input.readInt32();
                            switch (readInt322) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 8:
                                    this.playbackReason = PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason.forNumber(readInt322);
                                    continue;
                                case 7:
                                default:
                                    input.rewindToPosition(position2);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        } else if (readTag == 40) {
                            this.trackLengthPlayedSec = Integer.valueOf(input.readUInt32());
                        } else if (readTag == 48) {
                            this.totalTrackLengthSec = Integer.valueOf(input.readUInt32());
                        } else if (readTag != 58) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            this.distilledContextToken = input.readString();
                        }
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum PlaybackReason {
                    AUDIO_AD(0),
                    AUTOPLAY(1),
                    AUTO_NEXT(2),
                    AUTO_SKIP_ERROR(3),
                    FIRST_IN_CONTAINER(4),
                    UNKNOWN(5),
                    USER_EXPLICIT(6),
                    USER_NEXT(7);
                    private final int value;

                    PlaybackReason(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static PlaybackReason forNumber(int number) {
                        for (PlaybackReason e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class StopInfo extends ExtendableMessageNano<StopInfo> {
                public int cachedSize;







                public Boolean explicitStop = null;
                public Integer timePlayedSinceStartMillis = null;
                public Container container = null;
                public Integer playbackPositionSec = null;
                public Integer totalTrackLengthSec = null;

                public StopInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Boolean bool = this.explicitStop;
                    if (bool != null) {
                        output.writeBool(1, bool.booleanValue());
                    }
                    Integer num = this.timePlayedSinceStartMillis;
                    if (num != null) {
                        output.writeInt32(2, num.intValue());
                    }
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(3, container);
                    }
                    Integer num2 = this.playbackPositionSec;
                    if (num2 != null) {
                        output.writeUInt32(4, num2.intValue());
                    }
                    Integer num3 = this.totalTrackLengthSec;
                    if (num3 != null) {
                        output.writeUInt32(5, num3.intValue());
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Boolean bool = this.explicitStop;
                    if (bool != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, bool.booleanValue());
                    }
                    Integer num = this.timePlayedSinceStartMillis;
                    if (num != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, num.intValue());
                    }
                    Container container = this.container;
                    if (container != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, container);
                    }
                    Integer num2 = this.playbackPositionSec;
                    if (num2 != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(4, num2.intValue());
                    }
                    Integer num3 = this.totalTrackLengthSec;
                    if (num3 != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(5, num3.intValue());
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public StopInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 8) {
                            this.explicitStop = Boolean.valueOf(input.readBool());
                        } else if (readTag == 16) {
                            this.timePlayedSinceStartMillis = Integer.valueOf(input.readInt32());
                        } else if (readTag == 26) {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        } else if (readTag == 32) {
                            this.playbackPositionSec = Integer.valueOf(input.readUInt32());
                        } else if (readTag != 40) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            this.totalTrackLengthSec = Integer.valueOf(input.readUInt32());
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class SkipForwardInfo extends ExtendableMessageNano<SkipForwardInfo> {
                public int cachedSize;





                public Integer playbackPositionMillis = null;
                public Integer timePlayedSinceStartMillis = null;
                public Container container = null;

                public SkipForwardInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Integer num = this.playbackPositionMillis;
                    if (num != null) {
                        output.writeInt32(1, num.intValue());
                    }
                    Integer num2 = this.timePlayedSinceStartMillis;
                    if (num2 != null) {
                        output.writeInt32(2, num2.intValue());
                    }
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(3, container);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Integer num = this.playbackPositionMillis;
                    if (num != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, num.intValue());
                    }
                    Integer num2 = this.timePlayedSinceStartMillis;
                    if (num2 != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, num2.intValue());
                    }
                    Container container = this.container;
                    if (container != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, container);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public SkipForwardInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 8) {
                            this.playbackPositionMillis = Integer.valueOf(input.readInt32());
                        } else if (readTag == 16) {
                            this.timePlayedSinceStartMillis = Integer.valueOf(input.readInt32());
                        } else if (readTag != 26) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class RatingInfo extends ExtendableMessageNano<RatingInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating rating;

                public int cachedSize;




                public Container container = null;

                public RatingInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating rating = this.rating;
                    if (rating != null && rating != null) {
                        output.writeInt32(1, rating.getNumber());
                    }
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(2, container);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating rating = this.rating;
                    if (rating != null && rating != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, rating.getNumber());
                    }
                    Container container = this.container;
                    if (container != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, container);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public RatingInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 8) {
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4 || readInt32 == 5) {
                                this.rating = PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating.forNumber(readInt32);
                            } else {
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                            }
                        } else if (readTag != 18) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        }
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum Rating {
                    FIVE_STARS(0),
                    FOUR_STARS(1),
                    ONE_STAR(2),
                    THREE_STARS(3),
                    TWO_STARS(4),
                    UNKNOWN(5);
                    private final int value;

                    Rating(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static Rating forNumber(int number) {
                        for (Rating e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }

            public PlayerEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                String str = this.trackMetajamId;
                if (str != null) {
                    output.writeString(1, str);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer = this.audioPlayer;
                if (audioPlayer != null && audioPlayer != null) {
                    output.writeInt32(2, audioPlayer.getNumber());
                }
                Boolean bool = this.isRemote;
                if (bool != null) {
                    output.writeBool(3, bool.booleanValue());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Controller controller = this.controller;
                if (controller != null && controller != null) {
                    output.writeInt32(4, controller.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType playerEventType = this.playerEventType;
                if (playerEventType != null && playerEventType != null) {
                    output.writeInt32(5, playerEventType.getNumber());
                }
                PlayInfo playInfo = this.playInfo;
                if (playInfo != null) {
                    output.writeMessage(6, playInfo);
                }
                StopInfo stopInfo = this.stopInfo;
                if (stopInfo != null) {
                    output.writeMessage(7, stopInfo);
                }
                SkipForwardInfo skipForwardInfo = this.skipForwardInfo;
                if (skipForwardInfo != null) {
                    output.writeMessage(8, skipForwardInfo);
                }
                Boolean bool2 = this.isPreview;
                if (bool2 != null) {
                    output.writeBool(9, bool2.booleanValue());
                }
                String str2 = this.playOnToken;
                if (str2 != null) {
                    output.writeString(10, str2);
                }
                String str3 = this.trackLockerId;
                if (str3 != null) {
                    output.writeString(11, str3);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo seekInfo = this.seekInfo;
                if (seekInfo != null) {
                    output.writeMessageLite(12, seekInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo playbackErrorInfo = this.playbackErrorInfo;
                if (playbackErrorInfo != null) {
                    output.writeMessageLite(13, playbackErrorInfo);
                }
                RatingInfo ratingInfo = this.ratingInfo;
                if (ratingInfo != null) {
                    output.writeMessage(14, ratingInfo);
                }
                String str4 = this.buildLabel;
                if (str4 != null) {
                    output.writeString(15, str4);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo loadingInfo = this.loadingInfo;
                if (loadingInfo != null) {
                    output.writeMessageLite(16, loadingInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo sideloadedTrackInfo = this.trackSideloadedInfo;
                if (sideloadedTrackInfo != null) {
                    output.writeMessageLite(17, sideloadedTrackInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                String str = this.trackMetajamId;
                if (str != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, str);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer = this.audioPlayer;
                if (audioPlayer != null && audioPlayer != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, audioPlayer.getNumber());
                }
                Boolean bool = this.isRemote;
                if (bool != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(3, bool.booleanValue());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.Controller controller = this.controller;
                if (controller != null && controller != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, controller.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType playerEventType = this.playerEventType;
                if (playerEventType != null && playerEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, playerEventType.getNumber());
                }
                PlayInfo playInfo = this.playInfo;
                if (playInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, playInfo);
                }
                StopInfo stopInfo = this.stopInfo;
                if (stopInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, stopInfo);
                }
                SkipForwardInfo skipForwardInfo = this.skipForwardInfo;
                if (skipForwardInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(8, skipForwardInfo);
                }
                Boolean bool2 = this.isPreview;
                if (bool2 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(9, bool2.booleanValue());
                }
                String str2 = this.playOnToken;
                if (str2 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(10, str2);
                }
                String str3 = this.trackLockerId;
                if (str3 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(11, str3);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo seekInfo = this.seekInfo;
                if (seekInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(12, seekInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo playbackErrorInfo = this.playbackErrorInfo;
                if (playbackErrorInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(13, playbackErrorInfo);
                }
                RatingInfo ratingInfo = this.ratingInfo;
                if (ratingInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(14, ratingInfo);
                }
                String str4 = this.buildLabel;
                if (str4 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(15, str4);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo loadingInfo = this.loadingInfo;
                if (loadingInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(16, loadingInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo sideloadedTrackInfo = this.trackSideloadedInfo;
                if (sideloadedTrackInfo != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(17, sideloadedTrackInfo);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public PlayerEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    switch (readTag) {
                        case 0:
                            return this;
                        case 10:
                            this.trackMetajamId = input.readString();
                            break;
                        case 16:
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            switch (readInt32) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                    this.audioPlayer = PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.forNumber(readInt32);
                                    continue;
                                default:
                                    input.rewindToPosition(position);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        case 24:
                            this.isRemote = Boolean.valueOf(input.readBool());
                            break;
                        case 32:
                            int position2 = input.getPosition();
                            int readInt322 = input.readInt32();
                            switch (readInt322) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                    this.controller = PlayMusicLogClient.PlaylogMusicClientExtension.Controller.forNumber(readInt322);
                                    continue;
                                default:
                                    input.rewindToPosition(position2);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        case 40:
                            int position3 = input.getPosition();
                            int readInt323 = input.readInt32();
                            switch (readInt323) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                    this.playerEventType = PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType.forNumber(readInt323);
                                    continue;
                                default:
                                    input.rewindToPosition(position3);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        case 50:
                            if (this.playInfo == null) {
                                this.playInfo = new PlayInfo();
                            }
                            input.readMessage(this.playInfo);
                            break;
                        case 58:
                            if (this.stopInfo == null) {
                                this.stopInfo = new StopInfo();
                            }
                            input.readMessage(this.stopInfo);
                            break;
                        case 66:
                            if (this.skipForwardInfo == null) {
                                this.skipForwardInfo = new SkipForwardInfo();
                            }
                            input.readMessage(this.skipForwardInfo);
                            break;
                        case 72:
                            this.isPreview = Boolean.valueOf(input.readBool());
                            break;
                        case 82:
                            this.playOnToken = input.readString();
                            break;
                        case 90:
                            this.trackLockerId = input.readString();
                            break;
                        case 98:
                            PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo seekInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo seekInfo2 = this.seekInfo;
                            if (seekInfo2 != null) {
                                seekInfo = seekInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo.Builder) seekInfo).build();
                            }
                            this.seekInfo = seekInfo;
                            break;
                        case 106:
                            PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo playbackErrorInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo playbackErrorInfo2 = this.playbackErrorInfo;
                            if (playbackErrorInfo2 != null) {
                                playbackErrorInfo = playbackErrorInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo.Builder) playbackErrorInfo).build();
                            }
                            this.playbackErrorInfo = playbackErrorInfo;
                            break;
                        case 114:
                            if (this.ratingInfo == null) {
                                this.ratingInfo = new RatingInfo();
                            }
                            input.readMessage(this.ratingInfo);
                            break;
                        case 122:
                            this.buildLabel = input.readString();
                            break;
                        case 130:
                            PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo loadingInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo loadingInfo2 = this.loadingInfo;
                            if (loadingInfo2 != null) {
                                loadingInfo = loadingInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo.Builder) loadingInfo).build();
                            }
                            this.loadingInfo = loadingInfo;
                            break;
                        case 138:
                            PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo sideloadedTrackInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo sideloadedTrackInfo2 = this.trackSideloadedInfo;
                            if (sideloadedTrackInfo2 != null) {
                                sideloadedTrackInfo = sideloadedTrackInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo.Builder) sideloadedTrackInfo).build();
                            }
                            this.trackSideloadedInfo = sideloadedTrackInfo;
                            break;
                        default:
                            if (super.storeUnknownField(input, readTag)) {
                                break;
                            } else {
                                return this;
                            }
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SideloadedTrackInfo extends ExtendableMessageNano<SideloadedTrackInfo> {
                public SideloadedTrackInfo clear() {
                    return this;
                }

                @Override
                public SideloadedTrackInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum MetajamMatchStatus {
                    UNSYNCED(0);
                    private final int value;

                    MetajamMatchStatus(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static MetajamMatchStatus forNumber(int number) {
                        for (MetajamMatchStatus e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class MetajamMatchStatusVerifier extends ExtendableMessageNano<MetajamMatchStatusVerifier> {
                        public MetajamMatchStatusVerifier clear() {
                            return this;
                        }
                        @Override
                        public MetajamMatchStatusVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class SideloadedMetadataOrBuilder extends ExtendableMessageNano<SideloadedMetadataOrBuilder> {
                    public SideloadedMetadataOrBuilder clear() {
                        return this;
                    }
                    @Override
                    public SideloadedMetadataOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class SideloadedMetadata extends ExtendableMessageNano<SideloadedMetadata> {
                    public SideloadedMetadata clear() {
                        return this;
                    }
                    @Override
                    public SideloadedMetadata mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class Builder extends ExtendableMessageNano<Builder> {
                        public Builder clear() {
                            return this;
                        }
                        @Override
                        public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class LoadingInfoOrBuilder extends ExtendableMessageNano<LoadingInfoOrBuilder> {
                public LoadingInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public LoadingInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class PlayInfoOrBuilder extends ExtendableMessageNano<PlayInfoOrBuilder> {
                public PlayInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public PlayInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class PlaybackErrorInfoOrBuilder extends ExtendableMessageNano<PlaybackErrorInfoOrBuilder> {
                public PlaybackErrorInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public PlaybackErrorInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum PlayerEventType {
                ERROR(0),
                LOADING(1),
                PLAY(2),
                RATING(3),
                SEEK(4),
                SKIP_FORWARD(5),
                STOP(6),
                UNKNOWN_PLAYER_EVENT_TYPE(7);
                private final int value;

                PlayerEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static PlayerEventType forNumber(int number) {
                    for (PlayerEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class RatingInfoOrBuilder extends ExtendableMessageNano<RatingInfoOrBuilder> {
                public RatingInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public RatingInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SeekInfoOrBuilder extends ExtendableMessageNano<SeekInfoOrBuilder> {
                public SeekInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public SeekInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SideloadedTrackInfoOrBuilder extends ExtendableMessageNano<SideloadedTrackInfoOrBuilder> {
                public SideloadedTrackInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public SideloadedTrackInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class LoadingInfo extends ExtendableMessageNano<LoadingInfo> {
                public LoadingInfo clear() {
                    return this;
                }
                @Override
                public LoadingInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class PlaybackErrorInfo extends ExtendableMessageNano<PlaybackErrorInfo> {
                public PlaybackErrorInfo clear() {
                    return this;
                }
                @Override
                public PlaybackErrorInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SeekInfo extends ExtendableMessageNano<SeekInfo> {
                public SeekInfo clear() {
                    return this;
                }
                @Override
                public SeekInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class QueueEventInfo extends ExtendableMessageNano<QueueEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType queueEventType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo stationGetFeedMaxInfo;

            public int cachedSize;







            public SingleTrackRemovedInfo singleTrackRemovedInfo = null;
            public MultipleTracksRemovedInfo multipleTracksRemovedInfo = null;
            public TracksAddedInfo tracksAddedInfo = null;
            public StationRefreshedInfo stationRefreshedInfo = null;

            /* loaded from: classes2.dex */
            public static final class SingleTrackRemovedInfo extends ExtendableMessageNano<SingleTrackRemovedInfo> {
                public int cachedSize;




                public String removedTrackId = null;
                public Container container = null;

                public SingleTrackRemovedInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    String str = this.removedTrackId;
                    if (str != null) {
                        output.writeString(1, str);
                    }
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(2, container);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    String str = this.removedTrackId;
                    if (str != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, str);
                    }
                    Container container = this.container;
                    if (container != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, container);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public SingleTrackRemovedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 10) {
                            this.removedTrackId = input.readString();
                        } else if (readTag != 18) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class MultipleTracksRemovedInfo extends ExtendableMessageNano<MultipleTracksRemovedInfo> {
                public int cachedSize;




                public Integer numTracksRemoved = null;
                public Container container = null;

                public MultipleTracksRemovedInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Integer num = this.numTracksRemoved;
                    if (num != null) {
                        output.writeInt32(1, num.intValue());
                    }
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(2, container);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Integer num = this.numTracksRemoved;
                    if (num != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, num.intValue());
                    }
                    Container container = this.container;
                    if (container != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, container);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public MultipleTracksRemovedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 8) {
                            this.numTracksRemoved = Integer.valueOf(input.readInt32());
                        } else if (readTag != 18) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class TracksAddedInfo extends ExtendableMessageNano<TracksAddedInfo> {
                public int cachedSize;





                public Container container = null;
                public Boolean explicitAdd = null;
                public String[] radioTrackId = WireFormatNano.EMPTY_STRING_ARRAY;

                public TracksAddedInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(1, container);
                    }
                    Boolean bool = this.explicitAdd;
                    if (bool != null) {
                        output.writeBool(2, bool.booleanValue());
                    }
                    String[] strArr = this.radioTrackId;
                    if (strArr != null && strArr.length > 0) {
                        int i = 0;
                        while (true) {
                            String[] strArr2 = this.radioTrackId;
                            if (i >= strArr2.length) {
                                break;
                            }
                            String str = strArr2[i];
                            if (str != null) {
                                output.writeString(3, str);
                            }
                            i++;
                        }
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Container container = this.container;
                    if (container != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, container);
                    }
                    Boolean bool = this.explicitAdd;
                    if (bool != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(2, bool.booleanValue());
                    }
                    String[] strArr = this.radioTrackId;
                    if (strArr != null && strArr.length > 0) {
                        int i = 0;
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            String[] strArr2 = this.radioTrackId;
                            if (i < strArr2.length) {
                                String str = strArr2[i];
                                if (str != null) {
                                    i3++;
                                    i2 += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                                }
                                i++;
                            } else {
                                return computeSerializedSize + i2 + (i3 * 1);
                            }
                        }
                    } else {
                        return computeSerializedSize;
                    }
                }

                @Override // com.google.protobuf.nano.MessageNano
                public TracksAddedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 10) {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        } else if (readTag == 16) {
                            this.explicitAdd = Boolean.valueOf(input.readBool());
                        } else if (readTag != 26) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 26);
                            String[] strArr = this.radioTrackId;
                            int length = strArr == null ? 0 : strArr.length;
                            int i = repeatedFieldArrayLength + length;
                            String[] strArr2 = new String[i];
                            if (length != 0) {
                                System.arraycopy(this.radioTrackId, 0, strArr2, 0, length);
                            }
                            while (length < i - 1) {
                                strArr2[length] = input.readString();
                                input.readTag();
                                length++;
                            }
                            strArr2[length] = input.readString();
                            this.radioTrackId = strArr2;
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class StationRefreshedInfo extends ExtendableMessageNano<StationRefreshedInfo> {
                public int cachedSize;



                public Container container = null;

                public StationRefreshedInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(1, container);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Container container = this.container;
                    if (container != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, container);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public StationRefreshedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag != 10) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        }
                    }
                }
            }

            public QueueEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType queueEventType = this.queueEventType;
                if (queueEventType != null && queueEventType != null) {
                    output.writeInt32(1, queueEventType.getNumber());
                }
                SingleTrackRemovedInfo singleTrackRemovedInfo = this.singleTrackRemovedInfo;
                if (singleTrackRemovedInfo != null) {
                    output.writeMessage(2, singleTrackRemovedInfo);
                }
                MultipleTracksRemovedInfo multipleTracksRemovedInfo = this.multipleTracksRemovedInfo;
                if (multipleTracksRemovedInfo != null) {
                    output.writeMessage(3, multipleTracksRemovedInfo);
                }
                TracksAddedInfo tracksAddedInfo = this.tracksAddedInfo;
                if (tracksAddedInfo != null) {
                    output.writeMessage(4, tracksAddedInfo);
                }
                StationRefreshedInfo stationRefreshedInfo = this.stationRefreshedInfo;
                if (stationRefreshedInfo != null) {
                    output.writeMessage(5, stationRefreshedInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo stationGetFeedMaxInfo = this.stationGetFeedMaxInfo;
                if (stationGetFeedMaxInfo != null) {
                    output.writeMessageLite(6, stationGetFeedMaxInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType queueEventType = this.queueEventType;
                if (queueEventType != null && queueEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, queueEventType.getNumber());
                }
                SingleTrackRemovedInfo singleTrackRemovedInfo = this.singleTrackRemovedInfo;
                if (singleTrackRemovedInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, singleTrackRemovedInfo);
                }
                MultipleTracksRemovedInfo multipleTracksRemovedInfo = this.multipleTracksRemovedInfo;
                if (multipleTracksRemovedInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, multipleTracksRemovedInfo);
                }
                TracksAddedInfo tracksAddedInfo = this.tracksAddedInfo;
                if (tracksAddedInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, tracksAddedInfo);
                }
                StationRefreshedInfo stationRefreshedInfo = this.stationRefreshedInfo;
                if (stationRefreshedInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, stationRefreshedInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo stationGetFeedMaxInfo = this.stationGetFeedMaxInfo;
                if (stationGetFeedMaxInfo != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(6, stationGetFeedMaxInfo);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public QueueEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 8) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4 || readInt32 == 5) {
                            this.queueEventType = PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 18) {
                        if (this.singleTrackRemovedInfo == null) {
                            this.singleTrackRemovedInfo = new SingleTrackRemovedInfo();
                        }
                        input.readMessage(this.singleTrackRemovedInfo);
                    } else if (readTag == 26) {
                        if (this.multipleTracksRemovedInfo == null) {
                            this.multipleTracksRemovedInfo = new MultipleTracksRemovedInfo();
                        }
                        input.readMessage(this.multipleTracksRemovedInfo);
                    } else if (readTag == 34) {
                        if (this.tracksAddedInfo == null) {
                            this.tracksAddedInfo = new TracksAddedInfo();
                        }
                        input.readMessage(this.tracksAddedInfo);
                    } else if (readTag == 42) {
                        if (this.stationRefreshedInfo == null) {
                            this.stationRefreshedInfo = new StationRefreshedInfo();
                        }
                        input.readMessage(this.stationRefreshedInfo);
                    } else if (readTag != 50) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo stationGetFeedMaxInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo stationGetFeedMaxInfo2 = this.stationGetFeedMaxInfo;
                        if (stationGetFeedMaxInfo2 != null) {
                            stationGetFeedMaxInfo = stationGetFeedMaxInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo.Builder) stationGetFeedMaxInfo).build();
                        }
                        this.stationGetFeedMaxInfo = stationGetFeedMaxInfo;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum QueueEventType {
                MULTIPLE_TRACKS_REMOVED(0),
                SINGLE_TRACK_REMOVED(1),
                STATION_GET_FEED_MAX(2),
                STATION_REFRESHED(3),
                TRACKS_ADDED(4),
                UNKNOWN_QUEUE_EVENT_TYPE(5);
                private final int value;

                QueueEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static QueueEventType forNumber(int number) {
                    for (QueueEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class StationGetFeedMaxInfoOrBuilder extends ExtendableMessageNano<StationGetFeedMaxInfoOrBuilder> {
                public StationGetFeedMaxInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public StationGetFeedMaxInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class StationGetFeedMaxInfo extends ExtendableMessageNano<StationGetFeedMaxInfo> {
                public StationGetFeedMaxInfo clear() {
                    return this;
                }
                @Override
                public StationGetFeedMaxInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class NavigationEventInfo extends ExtendableMessageNano<NavigationEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo navbarItemClickedInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType navigationEventType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo playlistInteractionInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo previewPlayerEventInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo soundSearchInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo upsellClickedInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo youtubeVideoWatchedInfo;



            public int cachedSize;













            public AppStartedInfo appStartedInfo = null;
            public ListenNowCardsFetchInfo listenNowCardsFetchInfo = null;
            public SearchInfo searchInfo = null;
            public ListenNowCardClickedInfo listenNowCardClickedInfo = null;
            public CardsImpressionInfo cardsImpressionInfo = null;
            public CardClickedInfo cardClickedInfo = null;
            public AutoplayEventInfo autoplayEventInfo = null;

            /* loaded from: classes2.dex */
            public static final class AppStartedInfo extends ExtendableMessageNano<AppStartedInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo durableDeepLinkInfo;

                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.Intent intent;

                public int cachedSize;






                public String url = null;
                public Boolean firstAppStart = null;

                public AppStartedInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    String str = this.url;
                    if (str != null) {
                        output.writeString(1, str);
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.Intent intent = this.intent;
                    if (intent != null) {
                        output.writeMessageLite(2, intent);
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo durableDeepLinkInfo = this.durableDeepLinkInfo;
                    if (durableDeepLinkInfo != null) {
                        output.writeMessageLite(3, durableDeepLinkInfo);
                    }
                    Boolean bool = this.firstAppStart;
                    if (bool != null) {
                        output.writeBool(4, bool.booleanValue());
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    String str = this.url;
                    if (str != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, str);
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.Intent intent = this.intent;
                    if (intent != null) {
                        computeSerializedSize += CodedOutputStream.computeMessageSize(2, intent);
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo durableDeepLinkInfo = this.durableDeepLinkInfo;
                    if (durableDeepLinkInfo != null) {
                        computeSerializedSize += CodedOutputStream.computeMessageSize(3, durableDeepLinkInfo);
                    }
                    Boolean bool = this.firstAppStart;
                    if (bool != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(4, bool.booleanValue());
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public AppStartedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 10) {
                            this.url = input.readString();
                        } else if (readTag == 18) {
                            PlayMusicLogClient.PlaylogMusicClientExtension.Intent intent = (PlayMusicLogClient.PlaylogMusicClientExtension.Intent) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.Intent.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.Intent intent2 = this.intent;
                            if (intent2 != null) {
                                intent = intent2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.Intent.Builder) intent).build();
                            }
                            this.intent = intent;
                        } else if (readTag == 26) {
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo durableDeepLinkInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo durableDeepLinkInfo2 = this.durableDeepLinkInfo;
                            if (durableDeepLinkInfo2 != null) {
                                durableDeepLinkInfo = durableDeepLinkInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo.Builder) durableDeepLinkInfo).build();
                            }
                            this.durableDeepLinkInfo = durableDeepLinkInfo;
                        } else if (readTag != 32) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            this.firstAppStart = Boolean.valueOf(input.readBool());
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class ListenNowCardsFetchInfo extends ExtendableMessageNano<ListenNowCardsFetchInfo> {
                public int cachedSize;




                public Card[] card = Card.emptyArray();
                public Boolean continuous = null;

                public ListenNowCardsFetchInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Card[] cardArr = this.card;
                    if (cardArr != null && cardArr.length > 0) {
                        int i = 0;
                        while (true) {
                            Card[] cardArr2 = this.card;
                            if (i >= cardArr2.length) {
                                break;
                            }
                            Card card = cardArr2[i];
                            if (card != null) {
                                output.writeMessage(1, card);
                            }
                            i++;
                        }
                    }
                    Boolean bool = this.continuous;
                    if (bool != null) {
                        output.writeBool(2, bool.booleanValue());
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Card[] cardArr = this.card;
                    if (cardArr != null && cardArr.length > 0) {
                        int i = 0;
                        while (true) {
                            Card[] cardArr2 = this.card;
                            if (i >= cardArr2.length) {
                                break;
                            }
                            Card card = cardArr2[i];
                            if (card != null) {
                                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, card);
                            }
                            i++;
                        }
                    }
                    Boolean bool = this.continuous;
                    if (bool != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(2, bool.booleanValue());
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public ListenNowCardsFetchInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 10) {
                            int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                            Card[] cardArr = this.card;
                            int length = cardArr == null ? 0 : cardArr.length;
                            int i = repeatedFieldArrayLength + length;
                            Card[] cardArr2 = new Card[i];
                            if (length != 0) {
                                System.arraycopy(this.card, 0, cardArr2, 0, length);
                            }
                            while (length < i - 1) {
                                cardArr2[length] = new Card();
                                input.readMessage(cardArr2[length]);
                                input.readTag();
                                length++;
                            }
                            cardArr2[length] = new Card();
                            input.readMessage(cardArr2[length]);
                            this.card = cardArr2;
                        } else if (readTag != 16) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            this.continuous = Boolean.valueOf(input.readBool());
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class SearchInfo extends ExtendableMessageNano<SearchInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo explicitSearchQueryInfo;

                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType searchEventType;

                public int cachedSize;






                public String searchQuery = null;
                public Integer searchResultCount = null;
                public SuggestionInfo suggestionClickedInfo = null;

                /* loaded from: classes2.dex */
                public static final class SuggestionInfo extends ExtendableMessageNano<SuggestionInfo> {
                    public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction entitySuggestionAction;

                    public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory suggestionCategory;

                    public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource suggestionSource;

                    public int cachedSize;









                    public String originalQuery = null;
                    public String suggestedQuery = null;
                    public Integer suggestionPos = null;
                    public Card clickedCard = null;

                    public SuggestionInfo() {
                        this.cachedSize = -1;
                    }

                    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                        String str = this.originalQuery;
                        if (str != null) {
                            output.writeString(1, str);
                        }
                        String str2 = this.suggestedQuery;
                        if (str2 != null) {
                            output.writeString(2, str2);
                        }
                        Integer num = this.suggestionPos;
                        if (num != null) {
                            output.writeInt32(3, num.intValue());
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource suggestionSource = this.suggestionSource;
                        if (suggestionSource != null && suggestionSource != null) {
                            output.writeInt32(4, suggestionSource.getNumber());
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory suggestionCategory = this.suggestionCategory;
                        if (suggestionCategory != null && suggestionCategory != null) {
                            output.writeInt32(5, suggestionCategory.getNumber());
                        }
                        Card card = this.clickedCard;
                        if (card != null) {
                            output.writeMessage(6, card);
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction entitySuggestionAction = this.entitySuggestionAction;
                        if (entitySuggestionAction != null && entitySuggestionAction != null) {
                            output.writeInt32(7, entitySuggestionAction.getNumber());
                        }
                        super.writeTo(output);
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                    public int computeSerializedSize() {
                        int computeSerializedSize = super.computeSerializedSize();
                        String str = this.originalQuery;
                        if (str != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, str);
                        }
                        String str2 = this.suggestedQuery;
                        if (str2 != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, str2);
                        }
                        Integer num = this.suggestionPos;
                        if (num != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, num.intValue());
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource suggestionSource = this.suggestionSource;
                        if (suggestionSource != null && suggestionSource != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, suggestionSource.getNumber());
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory suggestionCategory = this.suggestionCategory;
                        if (suggestionCategory != null && suggestionCategory != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, suggestionCategory.getNumber());
                        }
                        Card card = this.clickedCard;
                        if (card != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, card);
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction entitySuggestionAction = this.entitySuggestionAction;
                        if (entitySuggestionAction != null && entitySuggestionAction != null) {
                            return computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(7, entitySuggestionAction.getNumber());
                        }
                        return computeSerializedSize;
                    }

                    @Override // com.google.protobuf.nano.MessageNano
                    public SuggestionInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        while (true) {
                            int readTag = input.readTag();
                            if (readTag == 0) {
                                return this;
                            }
                            if (readTag == 10) {
                                this.originalQuery = input.readString();
                            } else if (readTag == 18) {
                                this.suggestedQuery = input.readString();
                            } else if (readTag == 24) {
                                this.suggestionPos = Integer.valueOf(input.readInt32());
                            } else if (readTag == 32) {
                                int position = input.getPosition();
                                int readInt32 = input.readInt32();
                                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                                    this.suggestionSource = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource.forNumber(readInt32);
                                } else {
                                    input.rewindToPosition(position);
                                    storeUnknownField(input, readTag);
                                }
                            } else if (readTag == 40) {
                                int position2 = input.getPosition();
                                int readInt322 = input.readInt32();
                                if (readInt322 == 0 || readInt322 == 1 || readInt322 == 2) {
                                    this.suggestionCategory = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory.forNumber(readInt322);
                                } else {
                                    input.rewindToPosition(position2);
                                    storeUnknownField(input, readTag);
                                }
                            } else if (readTag == 50) {
                                if (this.clickedCard == null) {
                                    this.clickedCard = new Card();
                                }
                                input.readMessage(this.clickedCard);
                            } else if (readTag != 56) {
                                if (!super.storeUnknownField(input, readTag)) {
                                    return this;
                                }
                            } else {
                                int position3 = input.getPosition();
                                int readInt323 = input.readInt32();
                                if (readInt323 == 0 || readInt323 == 1 || readInt323 == 2) {
                                    this.entitySuggestionAction = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction.forNumber(readInt323);
                                } else {
                                    input.rewindToPosition(position3);
                                    storeUnknownField(input, readTag);
                                }
                            }
                        }
                    }
                    /* Phase01: decompiler dropped enum; rebuilt from dex */
                    public enum EntitySuggestionAction {
                        DIRECT_CLICK(0),
                        PLAY(1),
                        UNKNOWN_ACTION(2);
                        private final int value;

                        EntitySuggestionAction(int value) {
                            this.value = value;
                        }

                        public int getNumber() {
                            return this.value;
                        }

                        public static EntitySuggestionAction forNumber(int number) {
                            for (EntitySuggestionAction e : values()) {
                                if (e.getNumber() == number) {
                                    return e;
                                }
                            }
                            return null;
                        }
                    }
                    /* Phase01: decompiler dropped enum; rebuilt from dex */
                    public enum SuggestionSource {
                        HISTORY(0),
                        MY_LIBRARY(1),
                        POPULAR_FROM_SERVER(2),
                        UNKNOWN_SUGGESTION_SOURCE(3);
                        private final int value;

                        SuggestionSource(int value) {
                            this.value = value;
                        }

                        public int getNumber() {
                            return this.value;
                        }

                        public static SuggestionSource forNumber(int number) {
                            for (SuggestionSource e : values()) {
                                if (e.getNumber() == number) {
                                    return e;
                                }
                            }
                            return null;
                        }
                    }
                    /* Phase01: decompiler dropped enum; rebuilt from dex */
                    public enum SuggestionCategory {
                        ENTITY_SUGGESTION(0),
                        QUERY_SUGGESTION(1),
                        UNKNOWN_SUGGESTION_CATEGORY(2);
                        private final int value;

                        SuggestionCategory(int value) {
                            this.value = value;
                        }

                        public int getNumber() {
                            return this.value;
                        }

                        public static SuggestionCategory forNumber(int number) {
                            for (SuggestionCategory e : values()) {
                                if (e.getNumber() == number) {
                                    return e;
                                }
                            }
                            return null;
                        }
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class Builder extends ExtendableMessageNano<Builder> {
                        public Builder clear() {
                            return this;
                        }
                        @Override
                        public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }

                public SearchInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    String str = this.searchQuery;
                    if (str != null) {
                        output.writeString(1, str);
                    }
                    Integer num = this.searchResultCount;
                    if (num != null) {
                        output.writeInt32(2, num.intValue());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType searchEventType = this.searchEventType;
                    if (searchEventType != null && searchEventType != null) {
                        output.writeInt32(3, searchEventType.getNumber());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo explicitSearchQueryInfo = this.explicitSearchQueryInfo;
                    if (explicitSearchQueryInfo != null) {
                        output.writeMessageLite(4, explicitSearchQueryInfo);
                    }
                    SuggestionInfo suggestionInfo = this.suggestionClickedInfo;
                    if (suggestionInfo != null) {
                        output.writeMessage(5, suggestionInfo);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    String str = this.searchQuery;
                    if (str != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, str);
                    }
                    Integer num = this.searchResultCount;
                    if (num != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, num.intValue());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType searchEventType = this.searchEventType;
                    if (searchEventType != null && searchEventType != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, searchEventType.getNumber());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo explicitSearchQueryInfo = this.explicitSearchQueryInfo;
                    if (explicitSearchQueryInfo != null) {
                        computeSerializedSize += CodedOutputStream.computeMessageSize(4, explicitSearchQueryInfo);
                    }
                    SuggestionInfo suggestionInfo = this.suggestionClickedInfo;
                    if (suggestionInfo != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(5, suggestionInfo);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public SearchInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 10) {
                            this.searchQuery = input.readString();
                        } else if (readTag == 16) {
                            this.searchResultCount = Integer.valueOf(input.readInt32());
                        } else if (readTag == 24) {
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4 || readInt32 == 5) {
                                this.searchEventType = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType.forNumber(readInt32);
                            } else {
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                            }
                        } else if (readTag == 34) {
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo explicitSearchQueryInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo explicitSearchQueryInfo2 = this.explicitSearchQueryInfo;
                            if (explicitSearchQueryInfo2 != null) {
                                explicitSearchQueryInfo = explicitSearchQueryInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo.Builder) explicitSearchQueryInfo).build();
                            }
                            this.explicitSearchQueryInfo = explicitSearchQueryInfo;
                        } else if (readTag != 42) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.suggestionClickedInfo == null) {
                                this.suggestionClickedInfo = new SuggestionInfo();
                            }
                            input.readMessage(this.suggestionClickedInfo);
                        }
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum SearchEventType {
                    EXPLICIT_SEARCH_QUERY(0),
                    SEARCH_BAR_SELECTED(1),
                    SEARCH_RESULTS_SHOWN(2),
                    SEARCH_SUGGESTION_CLICKED(3),
                    TOP_CHARTS_ICING_REFERRAL(4),
                    UNKNOWN_SEARCH_EVENT_TYPE(5);
                    private final int value;

                    SearchEventType(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static SearchEventType forNumber(int number) {
                        for (SearchEventType e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class ExplicitSearchQueryInfoOrBuilder extends ExtendableMessageNano<ExplicitSearchQueryInfoOrBuilder> {
                    public ExplicitSearchQueryInfoOrBuilder clear() {
                        return this;
                    }
                    @Override
                    public ExplicitSearchQueryInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class SuggestionInfoOrBuilder extends ExtendableMessageNano<SuggestionInfoOrBuilder> {
                    public SuggestionInfoOrBuilder clear() {
                        return this;
                    }
                    @Override
                    public SuggestionInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class ExplicitSearchQueryInfo extends ExtendableMessageNano<ExplicitSearchQueryInfo> {
                    public ExplicitSearchQueryInfo clear() {
                        return this;
                    }
                    @Override
                    public ExplicitSearchQueryInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class Builder extends ExtendableMessageNano<Builder> {
                        public Builder clear() {
                            return this;
                        }
                        @Override
                        public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class ListenNowCardClickedInfo extends ExtendableMessageNano<ListenNowCardClickedInfo> {
                public int cachedSize;



                public Card card = null;

                public ListenNowCardClickedInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Card card = this.card;
                    if (card != null) {
                        output.writeMessage(1, card);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Card card = this.card;
                    if (card != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, card);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public ListenNowCardClickedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag != 10) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.card == null) {
                                this.card = new Card();
                            }
                            input.readMessage(this.card);
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class CardsImpressionInfo extends ExtendableMessageNano<CardsImpressionInfo> {
                public int cachedSize;




                public Card[] card = Card.emptyArray();
                public Boolean continuous = null;

                public CardsImpressionInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Card[] cardArr = this.card;
                    if (cardArr != null && cardArr.length > 0) {
                        int i = 0;
                        while (true) {
                            Card[] cardArr2 = this.card;
                            if (i >= cardArr2.length) {
                                break;
                            }
                            Card card = cardArr2[i];
                            if (card != null) {
                                output.writeMessage(1, card);
                            }
                            i++;
                        }
                    }
                    Boolean bool = this.continuous;
                    if (bool != null) {
                        output.writeBool(2, bool.booleanValue());
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Card[] cardArr = this.card;
                    if (cardArr != null && cardArr.length > 0) {
                        int i = 0;
                        while (true) {
                            Card[] cardArr2 = this.card;
                            if (i >= cardArr2.length) {
                                break;
                            }
                            Card card = cardArr2[i];
                            if (card != null) {
                                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, card);
                            }
                            i++;
                        }
                    }
                    Boolean bool = this.continuous;
                    if (bool != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(2, bool.booleanValue());
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public CardsImpressionInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 10) {
                            int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                            Card[] cardArr = this.card;
                            int length = cardArr == null ? 0 : cardArr.length;
                            int i = repeatedFieldArrayLength + length;
                            Card[] cardArr2 = new Card[i];
                            if (length != 0) {
                                System.arraycopy(this.card, 0, cardArr2, 0, length);
                            }
                            while (length < i - 1) {
                                cardArr2[length] = new Card();
                                input.readMessage(cardArr2[length]);
                                input.readTag();
                                length++;
                            }
                            cardArr2[length] = new Card();
                            input.readMessage(cardArr2[length]);
                            this.card = cardArr2;
                        } else if (readTag != 16) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            this.continuous = Boolean.valueOf(input.readBool());
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class CardClickedInfo extends ExtendableMessageNano<CardClickedInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption;

                public int cachedSize;





                public Card card = null;
                public Boolean directClick = null;

                public CardClickedInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Card card = this.card;
                    if (card != null) {
                        output.writeMessage(1, card);
                    }
                    Boolean bool = this.directClick;
                    if (bool != null) {
                        output.writeBool(2, bool.booleanValue());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption = this.clickedOption;
                    if (clickedOption != null && clickedOption != null) {
                        output.writeInt32(3, clickedOption.getNumber());
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Card card = this.card;
                    if (card != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, card);
                    }
                    Boolean bool = this.directClick;
                    if (bool != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(2, bool.booleanValue());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption = this.clickedOption;
                    if (clickedOption != null && clickedOption != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(3, clickedOption.getNumber());
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public CardClickedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 10) {
                            if (this.card == null) {
                                this.card = new Card();
                            }
                            input.readMessage(this.card);
                        } else if (readTag == 16) {
                            this.directClick = Boolean.valueOf(input.readBool());
                        } else if (readTag != 24) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            switch (readInt32) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                    this.clickedOption = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.forNumber(readInt32);
                                    continue;
                                default:
                                    input.rewindToPosition(position);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class AutoplayEventInfo extends ExtendableMessageNano<AutoplayEventInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AutoplayEventInfo.AutoplayEventType autoplayEventType;


                public int cachedSize;




                public String metajamId = null;
                public Container container = null;

                public AutoplayEventInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AutoplayEventInfo.AutoplayEventType autoplayEventType = this.autoplayEventType;
                    if (autoplayEventType != null && autoplayEventType != null) {
                        output.writeInt32(1, autoplayEventType.getNumber());
                    }
                    String str = this.metajamId;
                    if (str != null) {
                        output.writeString(2, str);
                    }
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(3, container);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AutoplayEventInfo.AutoplayEventType autoplayEventType = this.autoplayEventType;
                    if (autoplayEventType != null && autoplayEventType != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, autoplayEventType.getNumber());
                    }
                    String str = this.metajamId;
                    if (str != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, str);
                    }
                    Container container = this.container;
                    if (container != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, container);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public AutoplayEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 8) {
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            switch (readInt32) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    this.autoplayEventType = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AutoplayEventInfo.AutoplayEventType.forNumber(readInt32);
                                    continue;
                                default:
                                    input.rewindToPosition(position);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        } else if (readTag == 18) {
                            this.metajamId = input.readString();
                        } else if (readTag != 26) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        }
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum AutoplayEventType {
                    AUTOPLAY_BAR_SHOWN(0),
                    AUTOPLAY_DISABLED(1),
                    AUTOPLAY_ENABLED(2),
                    AUTOPLAY_PAUSE_BUTTON_CLICKED(3),
                    AUTOPLAY_PLAY_BUTTON_CLICKED(4),
                    AUTOPLAY_SETTINGS_CLICKED(5),
                    UNKNOWN_AUTOPLAY_EVENT_TYPE(6);
                    private final int value;

                    AutoplayEventType(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static AutoplayEventType forNumber(int number) {
                        for (AutoplayEventType e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }

            public NavigationEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType navigationEventType = this.navigationEventType;
                if (navigationEventType != null && navigationEventType != null) {
                    output.writeInt32(1, navigationEventType.getNumber());
                }
                AppStartedInfo appStartedInfo = this.appStartedInfo;
                if (appStartedInfo != null) {
                    output.writeMessage(2, appStartedInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo navbarItemClickedInfo = this.navbarItemClickedInfo;
                if (navbarItemClickedInfo != null) {
                    output.writeMessageLite(4, navbarItemClickedInfo);
                }
                ListenNowCardsFetchInfo listenNowCardsFetchInfo = this.listenNowCardsFetchInfo;
                if (listenNowCardsFetchInfo != null) {
                    output.writeMessage(6, listenNowCardsFetchInfo);
                }
                SearchInfo searchInfo = this.searchInfo;
                if (searchInfo != null) {
                    output.writeMessage(10, searchInfo);
                }
                ListenNowCardClickedInfo listenNowCardClickedInfo = this.listenNowCardClickedInfo;
                if (listenNowCardClickedInfo != null) {
                    output.writeMessage(12, listenNowCardClickedInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo youTubeVideoWatchedInfo = this.youtubeVideoWatchedInfo;
                if (youTubeVideoWatchedInfo != null) {
                    output.writeMessageLite(13, youTubeVideoWatchedInfo);
                }
                CardsImpressionInfo cardsImpressionInfo = this.cardsImpressionInfo;
                if (cardsImpressionInfo != null) {
                    output.writeMessage(14, cardsImpressionInfo);
                }
                CardClickedInfo cardClickedInfo = this.cardClickedInfo;
                if (cardClickedInfo != null) {
                    output.writeMessage(15, cardClickedInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo soundSearchInfo = this.soundSearchInfo;
                if (soundSearchInfo != null) {
                    output.writeMessageLite(16, soundSearchInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo upsellClickedInfo = this.upsellClickedInfo;
                if (upsellClickedInfo != null) {
                    output.writeMessageLite(17, upsellClickedInfo);
                }
                AutoplayEventInfo autoplayEventInfo = this.autoplayEventInfo;
                if (autoplayEventInfo != null) {
                    output.writeMessage(18, autoplayEventInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo previewPlayerEventInfo = this.previewPlayerEventInfo;
                if (previewPlayerEventInfo != null) {
                    output.writeMessageLite(19, previewPlayerEventInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo playlistInteractionInfo = this.playlistInteractionInfo;
                if (playlistInteractionInfo != null) {
                    output.writeMessageLite(20, playlistInteractionInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType navigationEventType = this.navigationEventType;
                if (navigationEventType != null && navigationEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, navigationEventType.getNumber());
                }
                AppStartedInfo appStartedInfo = this.appStartedInfo;
                if (appStartedInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, appStartedInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo navbarItemClickedInfo = this.navbarItemClickedInfo;
                if (navbarItemClickedInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(4, navbarItemClickedInfo);
                }
                ListenNowCardsFetchInfo listenNowCardsFetchInfo = this.listenNowCardsFetchInfo;
                if (listenNowCardsFetchInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, listenNowCardsFetchInfo);
                }
                SearchInfo searchInfo = this.searchInfo;
                if (searchInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(10, searchInfo);
                }
                ListenNowCardClickedInfo listenNowCardClickedInfo = this.listenNowCardClickedInfo;
                if (listenNowCardClickedInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(12, listenNowCardClickedInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo youTubeVideoWatchedInfo = this.youtubeVideoWatchedInfo;
                if (youTubeVideoWatchedInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(13, youTubeVideoWatchedInfo);
                }
                CardsImpressionInfo cardsImpressionInfo = this.cardsImpressionInfo;
                if (cardsImpressionInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(14, cardsImpressionInfo);
                }
                CardClickedInfo cardClickedInfo = this.cardClickedInfo;
                if (cardClickedInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(15, cardClickedInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo soundSearchInfo = this.soundSearchInfo;
                if (soundSearchInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(16, soundSearchInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo upsellClickedInfo = this.upsellClickedInfo;
                if (upsellClickedInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(17, upsellClickedInfo);
                }
                AutoplayEventInfo autoplayEventInfo = this.autoplayEventInfo;
                if (autoplayEventInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(18, autoplayEventInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo previewPlayerEventInfo = this.previewPlayerEventInfo;
                if (previewPlayerEventInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(19, previewPlayerEventInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo playlistInteractionInfo = this.playlistInteractionInfo;
                if (playlistInteractionInfo != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(20, playlistInteractionInfo);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public NavigationEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    switch (readTag) {
                        case 0:
                            return this;
                        case 8:
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            switch (readInt32) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                    this.navigationEventType = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.forNumber(readInt32);
                                    continue;
                                default:
                                    input.rewindToPosition(position);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        case 18:
                            if (this.appStartedInfo == null) {
                                this.appStartedInfo = new AppStartedInfo();
                            }
                            input.readMessage(this.appStartedInfo);
                            break;
                        case 34:
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo navbarItemClickedInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo navbarItemClickedInfo2 = this.navbarItemClickedInfo;
                            if (navbarItemClickedInfo2 != null) {
                                navbarItemClickedInfo = navbarItemClickedInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo.Builder) navbarItemClickedInfo).build();
                            }
                            this.navbarItemClickedInfo = navbarItemClickedInfo;
                            break;
                        case 50:
                            if (this.listenNowCardsFetchInfo == null) {
                                this.listenNowCardsFetchInfo = new ListenNowCardsFetchInfo();
                            }
                            input.readMessage(this.listenNowCardsFetchInfo);
                            break;
                        case 82:
                            if (this.searchInfo == null) {
                                this.searchInfo = new SearchInfo();
                            }
                            input.readMessage(this.searchInfo);
                            break;
                        case 98:
                            if (this.listenNowCardClickedInfo == null) {
                                this.listenNowCardClickedInfo = new ListenNowCardClickedInfo();
                            }
                            input.readMessage(this.listenNowCardClickedInfo);
                            break;
                        case 106:
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo youTubeVideoWatchedInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo youTubeVideoWatchedInfo2 = this.youtubeVideoWatchedInfo;
                            if (youTubeVideoWatchedInfo2 != null) {
                                youTubeVideoWatchedInfo = youTubeVideoWatchedInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo.Builder) youTubeVideoWatchedInfo).build();
                            }
                            this.youtubeVideoWatchedInfo = youTubeVideoWatchedInfo;
                            break;
                        case 114:
                            if (this.cardsImpressionInfo == null) {
                                this.cardsImpressionInfo = new CardsImpressionInfo();
                            }
                            input.readMessage(this.cardsImpressionInfo);
                            break;
                        case 122:
                            if (this.cardClickedInfo == null) {
                                this.cardClickedInfo = new CardClickedInfo();
                            }
                            input.readMessage(this.cardClickedInfo);
                            break;
                        case 130:
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo soundSearchInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo soundSearchInfo2 = this.soundSearchInfo;
                            if (soundSearchInfo2 != null) {
                                soundSearchInfo = soundSearchInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.Builder) soundSearchInfo).build();
                            }
                            this.soundSearchInfo = soundSearchInfo;
                            break;
                        case 138:
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo upsellClickedInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo upsellClickedInfo2 = this.upsellClickedInfo;
                            if (upsellClickedInfo2 != null) {
                                upsellClickedInfo = upsellClickedInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo.Builder) upsellClickedInfo).build();
                            }
                            this.upsellClickedInfo = upsellClickedInfo;
                            break;
                        case 146:
                            if (this.autoplayEventInfo == null) {
                                this.autoplayEventInfo = new AutoplayEventInfo();
                            }
                            input.readMessage(this.autoplayEventInfo);
                            break;
                        case 154:
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo previewPlayerEventInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo previewPlayerEventInfo2 = this.previewPlayerEventInfo;
                            if (previewPlayerEventInfo2 != null) {
                                previewPlayerEventInfo = previewPlayerEventInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo.Builder) previewPlayerEventInfo).build();
                            }
                            this.previewPlayerEventInfo = previewPlayerEventInfo;
                            break;
                        case 162:
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo playlistInteractionInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo playlistInteractionInfo2 = this.playlistInteractionInfo;
                            if (playlistInteractionInfo2 != null) {
                                playlistInteractionInfo = playlistInteractionInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo.Builder) playlistInteractionInfo).build();
                            }
                            this.playlistInteractionInfo = playlistInteractionInfo;
                            break;
                        default:
                            if (super.storeUnknownField(input, readTag)) {
                                break;
                            } else {
                                return this;
                            }
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SoundSearchInfo extends ExtendableMessageNano<SoundSearchInfo> {
                public SoundSearchInfo clear() {
                    return this;
                }

                @Override
                public SoundSearchInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum SoundSearchOutcome {
                    CANCELED(0),
                    COMPLETED_WITH_MATCH(1),
                    COMPLETED_WITH_NO_MATCH(2),
                    FAILED(3),
                    UNKNOWN_SOUND_SEARCH_OUTCOME(4);
                    private final int value;

                    SoundSearchOutcome(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static SoundSearchOutcome forNumber(int number) {
                        for (SoundSearchOutcome e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class SoundSearchOutcomeVerifier extends ExtendableMessageNano<SoundSearchOutcomeVerifier> {
                        public SoundSearchOutcomeVerifier clear() {
                            return this;
                        }
                        @Override
                        public SoundSearchOutcomeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum ClickedOption {
                ADD_TO_MY_LIBRARY(0),
                ADD_TO_PLAYLIST(1),
                ADD_TO_QUEUE(2),
                BUY(3),
                DELETE(4),
                DOWNLOAD(5),
                EDIT_ALBUM(6),
                EDIT_PLAYLIST(7),
                GO_TO_ALBUM(8),
                GO_TO_ARTIST(9),
                NOT_INTERESTED(10),
                PLAY_ICON(11),
                PLAY_NEXT(12),
                REMOVE_FROM_MY_LIBRARY(13),
                REMOVE_FROM_QUEUE(14),
                SHARE(15),
                SHOP_ARTIST(16),
                SHUFFLE(17),
                SHUFFLE_ARTIST(18),
                START_RADIO(19),
                START_WS_INSTANT_MIX(20),
                SUBSCRIBE_TO_PLAYLIST(21),
                UNKNOWN_CLICKED_OPTION(22),
                UNSUBSCRIBE_FROM_PLAYLIST(23),
                WATCH_VIDEO(24);
                private final int value;

                ClickedOption(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static ClickedOption forNumber(int number) {
                    for (ClickedOption e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum NavigationEventType {
                APP_STARTED(0),
                AUTOPLAY_EVENT(1),
                CARDS_IMPRESSION(2),
                CARD_CLICKED(3),
                DEVICE_RADIO_PAGE_VIEW(4),
                EXPLORE_PAGE_VIEW(5),
                LISTEN_NOW_CARDS_FETCH(6),
                LISTEN_NOW_CARD_CLICKED(7),
                MAIN_SECTION_PAGE_VIEW(8),
                NAVBAR_ITEM_CLICKED(9),
                OPENED_LEFT_NAVBAR(10),
                PLAYLIST_INTERACTION(11),
                PREVIEW_PLAYER_EVENT(12),
                SEARCH(13),
                SOUND_SEARCH(14),
                TOGGLED_ON_DEVICE(15),
                UNKNOWN_NAVIGATION_EVENT_TYPE(16),
                UPSELL_CLICKED(17),
                WEB_RADIO_PAGE_VIEW(18),
                YOUTUBE_VIDEO_WATCHED(19);
                private final int value;

                NavigationEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static NavigationEventType forNumber(int number) {
                    for (NavigationEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class UpsellClickedInfo extends ExtendableMessageNano<UpsellClickedInfo> {
                public UpsellClickedInfo clear() {
                    return this;
                }

                @Override
                public UpsellClickedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum UpsellAction {
                    DISMISSED(0),
                    UNKNOWN_ACTION(1);
                    private final int value;

                    UpsellAction(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static UpsellAction forNumber(int number) {
                        for (UpsellAction e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class UpsellActionVerifier extends ExtendableMessageNano<UpsellActionVerifier> {
                        public UpsellActionVerifier clear() {
                            return this;
                        }
                        @Override
                        public UpsellActionVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class AutoplayEventInfoOrBuilder extends ExtendableMessageNano<AutoplayEventInfoOrBuilder> {
                public AutoplayEventInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public AutoplayEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class DurableDeepLinkInfoOrBuilder extends ExtendableMessageNano<DurableDeepLinkInfoOrBuilder> {
                public DurableDeepLinkInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public DurableDeepLinkInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class NavbarItemClickedInfoOrBuilder extends ExtendableMessageNano<NavbarItemClickedInfoOrBuilder> {
                public NavbarItemClickedInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public NavbarItemClickedInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class PlaylistInteractionInfoOrBuilder extends ExtendableMessageNano<PlaylistInteractionInfoOrBuilder> {
                public PlaylistInteractionInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public PlaylistInteractionInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class PreviewPlayerEventInfoOrBuilder extends ExtendableMessageNano<PreviewPlayerEventInfoOrBuilder> {
                public PreviewPlayerEventInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public PreviewPlayerEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SearchInfoOrBuilder extends ExtendableMessageNano<SearchInfoOrBuilder> {
                public SearchInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public SearchInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SoundSearchInfoOrBuilder extends ExtendableMessageNano<SoundSearchInfoOrBuilder> {
                public SoundSearchInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public SoundSearchInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class UpsellClickedInfoOrBuilder extends ExtendableMessageNano<UpsellClickedInfoOrBuilder> {
                public UpsellClickedInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public UpsellClickedInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class YouTubeVideoWatchedInfoOrBuilder extends ExtendableMessageNano<YouTubeVideoWatchedInfoOrBuilder> {
                public YouTubeVideoWatchedInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public YouTubeVideoWatchedInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class DurableDeepLinkInfo extends ExtendableMessageNano<DurableDeepLinkInfo> {
                public DurableDeepLinkInfo clear() {
                    return this;
                }
                @Override
                public DurableDeepLinkInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class NavbarItemClickedInfo extends ExtendableMessageNano<NavbarItemClickedInfo> {
                public NavbarItemClickedInfo clear() {
                    return this;
                }
                @Override
                public NavbarItemClickedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class PlaylistInteractionInfo extends ExtendableMessageNano<PlaylistInteractionInfo> {
                public PlaylistInteractionInfo clear() {
                    return this;
                }
                @Override
                public PlaylistInteractionInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class PreviewPlayerEventInfo extends ExtendableMessageNano<PreviewPlayerEventInfo> {
                public PreviewPlayerEventInfo clear() {
                    return this;
                }
                @Override
                public PreviewPlayerEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum PreviewPlayerEventType {
                    PREVIEW_PLAYER_APP_LOGO_CLICKED(0),
                    PREVIEW_PLAYER_OPENED(1),
                    UNKNOWN_PREVIEW_PLAYER_EVENT_TYPE(2);
                    private final int value;

                    PreviewPlayerEventType(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static PreviewPlayerEventType forNumber(int number) {
                        for (PreviewPlayerEventType e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class PreviewPlayerEventTypeVerifier extends ExtendableMessageNano<PreviewPlayerEventTypeVerifier> {
                        public PreviewPlayerEventTypeVerifier clear() {
                            return this;
                        }
                        @Override
                        public PreviewPlayerEventTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class YouTubeVideoWatchedInfo extends ExtendableMessageNano<YouTubeVideoWatchedInfo> {
                public YouTubeVideoWatchedInfo clear() {
                    return this;
                }
                @Override
                public YouTubeVideoWatchedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class SignupEventInfo extends ExtendableMessageNano<SignupEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo currentOfferInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType signupEventType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo subscriptionCancellationInfo;

            public int cachedSize;






            public DeviceSignupPageViewInfo deviceSignupPageViewInfo = null;
            public WebSignupPageViewInfo webSignupPageViewInfo = null;

            /* loaded from: classes2.dex */
            public static final class OfferTemplateInfo extends ExtendableMessageNano<OfferTemplateInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType type;

                public int cachedSize;




                public String id = null;
                public OfferTemplateLinkInfo[] link = OfferTemplateLinkInfo.emptyArray();

                /* loaded from: classes2.dex */
                public static final class OfferTemplateLinkInfo extends ExtendableMessageNano<OfferTemplateLinkInfo> {
                    private static volatile com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferTemplateLinkInfo[] _emptyArray;

                    public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo;

                    public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType type;


                    public int cachedSize;





                    public String templateLinkId = null;

                    public static OfferTemplateLinkInfo[] emptyArray() {
                        if (_emptyArray == null) {
                            synchronized (InternalNano.LAZY_INIT_LOCK) {
                                if (_emptyArray == null) {
                                    _emptyArray = new OfferTemplateLinkInfo[0];
                                }
                            }
                        }
                        return _emptyArray;
                    }

                    public OfferTemplateLinkInfo() {
                        this.cachedSize = -1;
                    }

                    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                        PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType linkType = this.type;
                        if (linkType != null && linkType != null) {
                            output.writeInt32(1, linkType.getNumber());
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo = this.offerInfo;
                        if (offerInfo != null) {
                            output.writeMessageLite(2, offerInfo);
                        }
                        String str = this.templateLinkId;
                        if (str != null) {
                            output.writeString(3, str);
                        }
                        super.writeTo(output);
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                    public int computeSerializedSize() {
                        int computeSerializedSize = super.computeSerializedSize();
                        PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType linkType = this.type;
                        if (linkType != null && linkType != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, linkType.getNumber());
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo = this.offerInfo;
                        if (offerInfo != null) {
                            computeSerializedSize += CodedOutputStream.computeMessageSize(2, offerInfo);
                        }
                        String str = this.templateLinkId;
                        if (str != null) {
                            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(3, str);
                        }
                        return computeSerializedSize;
                    }

                    @Override // com.google.protobuf.nano.MessageNano
                    public OfferTemplateLinkInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        while (true) {
                            int readTag = input.readTag();
                            if (readTag == 0) {
                                return this;
                            }
                            if (readTag == 8) {
                                int position = input.getPosition();
                                int readInt32 = input.readInt32();
                                switch (readInt32) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                        this.type = PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType.forNumber(readInt32);
                                        continue;
                                    default:
                                        input.rewindToPosition(position);
                                        storeUnknownField(input, readTag);
                                        continue;
                                }
                            } else if (readTag == 18) {
                                PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo.parser());
                                PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo2 = this.offerInfo;
                                if (offerInfo2 != null) {
                                    offerInfo = offerInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo.Builder) offerInfo).build();
                                }
                                this.offerInfo = offerInfo;
                            } else if (readTag != 26) {
                                if (!super.storeUnknownField(input, readTag)) {
                                    return this;
                                }
                            } else {
                                this.templateLinkId = input.readString();
                            }
                        }
                    }
                }

                public OfferTemplateInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    String str = this.id;
                    if (str != null) {
                        output.writeString(1, str);
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType templateType = this.type;
                    if (templateType != null && templateType != null) {
                        output.writeInt32(2, templateType.getNumber());
                    }
                    OfferTemplateLinkInfo[] offerTemplateLinkInfoArr = this.link;
                    if (offerTemplateLinkInfoArr != null && offerTemplateLinkInfoArr.length > 0) {
                        int i = 0;
                        while (true) {
                            OfferTemplateLinkInfo[] offerTemplateLinkInfoArr2 = this.link;
                            if (i >= offerTemplateLinkInfoArr2.length) {
                                break;
                            }
                            OfferTemplateLinkInfo offerTemplateLinkInfo = offerTemplateLinkInfoArr2[i];
                            if (offerTemplateLinkInfo != null) {
                                output.writeMessage(3, offerTemplateLinkInfo);
                            }
                            i++;
                        }
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    String str = this.id;
                    if (str != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, str);
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType templateType = this.type;
                    if (templateType != null && templateType != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, templateType.getNumber());
                    }
                    OfferTemplateLinkInfo[] offerTemplateLinkInfoArr = this.link;
                    if (offerTemplateLinkInfoArr != null && offerTemplateLinkInfoArr.length > 0) {
                        int i = 0;
                        while (true) {
                            OfferTemplateLinkInfo[] offerTemplateLinkInfoArr2 = this.link;
                            if (i >= offerTemplateLinkInfoArr2.length) {
                                break;
                            }
                            OfferTemplateLinkInfo offerTemplateLinkInfo = offerTemplateLinkInfoArr2[i];
                            if (offerTemplateLinkInfo != null) {
                                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, offerTemplateLinkInfo);
                            }
                            i++;
                        }
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public OfferTemplateInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 10) {
                            this.id = input.readString();
                        } else if (readTag == 16) {
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            switch (readInt32) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    this.type = PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType.forNumber(readInt32);
                                    continue;
                                default:
                                    input.rewindToPosition(position);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        } else if (readTag != 26) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 26);
                            OfferTemplateLinkInfo[] offerTemplateLinkInfoArr = this.link;
                            int length = offerTemplateLinkInfoArr == null ? 0 : offerTemplateLinkInfoArr.length;
                            int i = repeatedFieldArrayLength + length;
                            OfferTemplateLinkInfo[] offerTemplateLinkInfoArr2 = new OfferTemplateLinkInfo[i];
                            if (length != 0) {
                                System.arraycopy(this.link, 0, offerTemplateLinkInfoArr2, 0, length);
                            }
                            while (length < i - 1) {
                                offerTemplateLinkInfoArr2[length] = new OfferTemplateLinkInfo();
                                input.readMessage(offerTemplateLinkInfoArr2[length]);
                                input.readTag();
                                length++;
                            }
                            offerTemplateLinkInfoArr2[length] = new OfferTemplateLinkInfo();
                            input.readMessage(offerTemplateLinkInfoArr2[length]);
                            this.link = offerTemplateLinkInfoArr2;
                        }
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum TemplateType {
                    DUAL_SHARED(0),
                    ERROR(1),
                    FAMILY(2),
                    INDIVIDUAL(3),
                    INDIVIDUAL_WITH_EXTRA(4),
                    LIST_WITH_ACTION_BUTTON(5),
                    UNKNOWN_TEMPLATE_TYPE(6);
                    private final int value;

                    TemplateType(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static TemplateType forNumber(int number) {
                        for (TemplateType e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum LinkType {
                    ACQUIRE(0),
                    CONTACT_SUPPORT(1),
                    DECLINE(2),
                    HOMER(3),
                    OFFER_TEMPLATE(4),
                    UNICORN(5),
                    UNKNOWN_LINK_TYPE(6);
                    private final int value;

                    LinkType(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static LinkType forNumber(int number) {
                        for (LinkType e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum AcquireType {
                    FOPLESS(0),
                    PURCHASE(1),
                    UNKNOWN_ACQUIRE_TYPE(2);
                    private final int value;

                    AcquireType(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static AcquireType forNumber(int number) {
                        for (AcquireType e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class AcquireTypeVerifier extends ExtendableMessageNano<AcquireTypeVerifier> {
                        public AcquireTypeVerifier clear() {
                            return this;
                        }
                        @Override
                        public AcquireTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class OfferInfoOrBuilder extends ExtendableMessageNano<OfferInfoOrBuilder> {
                    public OfferInfoOrBuilder clear() {
                        return this;
                    }
                    @Override
                    public OfferInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class OfferInfo extends ExtendableMessageNano<OfferInfo> {
                    public OfferInfo clear() {
                        return this;
                    }
                    @Override
                    public OfferInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class Builder extends ExtendableMessageNano<Builder> {
                        public Builder clear() {
                            return this;
                        }
                        @Override
                        public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class DeviceSignupPageViewInfo extends ExtendableMessageNano<DeviceSignupPageViewInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep deviceSignupStep;

                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint;


                public int cachedSize;






                public OfferTemplateInfo signupOfferTemplateInfo = null;
                public OfferTemplateInfo.OfferTemplateLinkInfo signupOfferLinkInfo = null;

                public DeviceSignupPageViewInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint = this.signupFlowEntryPoint;
                    if (signupFlowEntryPoint != null && signupFlowEntryPoint != null) {
                        output.writeInt32(1, signupFlowEntryPoint.getNumber());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep deviceSignupStep = this.deviceSignupStep;
                    if (deviceSignupStep != null && deviceSignupStep != null) {
                        output.writeInt32(2, deviceSignupStep.getNumber());
                    }
                    OfferTemplateInfo offerTemplateInfo = this.signupOfferTemplateInfo;
                    if (offerTemplateInfo != null) {
                        output.writeMessage(3, offerTemplateInfo);
                    }
                    OfferTemplateInfo.OfferTemplateLinkInfo offerTemplateLinkInfo = this.signupOfferLinkInfo;
                    if (offerTemplateLinkInfo != null) {
                        output.writeMessage(4, offerTemplateLinkInfo);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint = this.signupFlowEntryPoint;
                    if (signupFlowEntryPoint != null && signupFlowEntryPoint != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, signupFlowEntryPoint.getNumber());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep deviceSignupStep = this.deviceSignupStep;
                    if (deviceSignupStep != null && deviceSignupStep != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, deviceSignupStep.getNumber());
                    }
                    OfferTemplateInfo offerTemplateInfo = this.signupOfferTemplateInfo;
                    if (offerTemplateInfo != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, offerTemplateInfo);
                    }
                    OfferTemplateInfo.OfferTemplateLinkInfo offerTemplateLinkInfo = this.signupOfferLinkInfo;
                    if (offerTemplateLinkInfo != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(4, offerTemplateLinkInfo);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public DeviceSignupPageViewInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 8) {
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            switch (readInt32) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                    this.signupFlowEntryPoint = PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint.forNumber(readInt32);
                                    continue;
                                default:
                                    input.rewindToPosition(position);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        } else if (readTag == 16) {
                            int position2 = input.getPosition();
                            int readInt322 = input.readInt32();
                            switch (readInt322) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                    this.deviceSignupStep = PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.forNumber(readInt322);
                                    continue;
                                default:
                                    input.rewindToPosition(position2);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        } else if (readTag == 26) {
                            if (this.signupOfferTemplateInfo == null) {
                                this.signupOfferTemplateInfo = new OfferTemplateInfo();
                            }
                            input.readMessage(this.signupOfferTemplateInfo);
                        } else if (readTag != 34) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.signupOfferLinkInfo == null) {
                                this.signupOfferLinkInfo = new OfferTemplateInfo.OfferTemplateLinkInfo();
                            }
                            input.readMessage(this.signupOfferLinkInfo);
                        }
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum DeviceSignupStep {
                    ALL_ACCESS_ACTIVATED(0),
                    CLICK_FREE_RADIO_WELCOME(1),
                    DROP_OUT_NO_FREE_RADIO(2),
                    DROP_OUT_TO_FREE_RADIO(3),
                    FOPLESS_OFFER_ACTIVATED(4),
                    IN_APP_BILLING(5),
                    OTHER_WAYS_TO_PLAY(6),
                    SELECT_ACCOUNT(7),
                    SIGNUP_FINISHED(8),
                    SIGNUP_LAUNCHED(9),
                    SIGNUP_OFFER_LINK_CLICKED(10),
                    SIGNUP_OFFER_TEMPLATE_SHOWN(11),
                    TRY_PREMIUM(12),
                    UNKNOWN_DEVICE_SIGNUP_STEP(13),
                    WOODSTOCK_INFO(14);
                    private final int value;

                    DeviceSignupStep(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static DeviceSignupStep forNumber(int number) {
                        for (DeviceSignupStep e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class WebSignupPageViewInfo extends ExtendableMessageNano<WebSignupPageViewInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint;


                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.WebSignupPageViewInfo.WebSignupStep webSignupStep;

                public int cachedSize;






                public OfferTemplateInfo signupOfferTemplateInfo = null;
                public OfferTemplateInfo.OfferTemplateLinkInfo signupOfferLinkInfo = null;

                public WebSignupPageViewInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint = this.signupFlowEntryPoint;
                    if (signupFlowEntryPoint != null && signupFlowEntryPoint != null) {
                        output.writeInt32(1, signupFlowEntryPoint.getNumber());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.WebSignupPageViewInfo.WebSignupStep webSignupStep = this.webSignupStep;
                    if (webSignupStep != null && webSignupStep != null) {
                        output.writeInt32(2, webSignupStep.getNumber());
                    }
                    OfferTemplateInfo offerTemplateInfo = this.signupOfferTemplateInfo;
                    if (offerTemplateInfo != null) {
                        output.writeMessage(3, offerTemplateInfo);
                    }
                    OfferTemplateInfo.OfferTemplateLinkInfo offerTemplateLinkInfo = this.signupOfferLinkInfo;
                    if (offerTemplateLinkInfo != null) {
                        output.writeMessage(4, offerTemplateLinkInfo);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint = this.signupFlowEntryPoint;
                    if (signupFlowEntryPoint != null && signupFlowEntryPoint != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, signupFlowEntryPoint.getNumber());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.WebSignupPageViewInfo.WebSignupStep webSignupStep = this.webSignupStep;
                    if (webSignupStep != null && webSignupStep != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, webSignupStep.getNumber());
                    }
                    OfferTemplateInfo offerTemplateInfo = this.signupOfferTemplateInfo;
                    if (offerTemplateInfo != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, offerTemplateInfo);
                    }
                    OfferTemplateInfo.OfferTemplateLinkInfo offerTemplateLinkInfo = this.signupOfferLinkInfo;
                    if (offerTemplateLinkInfo != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(4, offerTemplateLinkInfo);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public WebSignupPageViewInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 8) {
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            switch (readInt32) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                    this.signupFlowEntryPoint = PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint.forNumber(readInt32);
                                    continue;
                                default:
                                    input.rewindToPosition(position);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        } else if (readTag == 16) {
                            int position2 = input.getPosition();
                            int readInt322 = input.readInt32();
                            switch (readInt322) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                    this.webSignupStep = PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.WebSignupPageViewInfo.WebSignupStep.forNumber(readInt322);
                                    continue;
                                default:
                                    input.rewindToPosition(position2);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        } else if (readTag == 26) {
                            if (this.signupOfferTemplateInfo == null) {
                                this.signupOfferTemplateInfo = new OfferTemplateInfo();
                            }
                            input.readMessage(this.signupOfferTemplateInfo);
                        } else if (readTag != 34) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.signupOfferLinkInfo == null) {
                                this.signupOfferLinkInfo = new OfferTemplateInfo.OfferTemplateLinkInfo();
                            }
                            input.readMessage(this.signupOfferLinkInfo);
                        }
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum WebSignupStep {
                    ALL_ACCESS_ACTIVATED(0),
                    SETUP_BASIC(1),
                    SIGNUP_OFFER_LINK_CLICKED(2),
                    SIGNUP_OFFER_TEMPLATE_SHOWN(3),
                    SIGNUP_VIDEO_FINISHED(4),
                    SIGNUP_VIDEO_STARTED(5),
                    STANDARD_ACCOUNT_ACTIVATED(6),
                    START_PAYMENT_FLOW(7),
                    UNKNOWN_WEB_SIGNUP_STEP(8),
                    UPGRADE(9),
                    WELCOME(10),
                    WOODSTOCK_WELCOME_FINISHED(11);
                    private final int value;

                    WebSignupStep(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static WebSignupStep forNumber(int number) {
                        for (WebSignupStep e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }

            public SignupEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType signupEventType = this.signupEventType;
                if (signupEventType != null && signupEventType != null) {
                    output.writeInt32(1, signupEventType.getNumber());
                }
                DeviceSignupPageViewInfo deviceSignupPageViewInfo = this.deviceSignupPageViewInfo;
                if (deviceSignupPageViewInfo != null) {
                    output.writeMessage(2, deviceSignupPageViewInfo);
                }
                WebSignupPageViewInfo webSignupPageViewInfo = this.webSignupPageViewInfo;
                if (webSignupPageViewInfo != null) {
                    output.writeMessage(3, webSignupPageViewInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo subscriptionCancellationInfo = this.subscriptionCancellationInfo;
                if (subscriptionCancellationInfo != null) {
                    output.writeMessageLite(4, subscriptionCancellationInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo currentOfferInfo = this.currentOfferInfo;
                if (currentOfferInfo != null) {
                    output.writeMessageLite(5, currentOfferInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType signupEventType = this.signupEventType;
                if (signupEventType != null && signupEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, signupEventType.getNumber());
                }
                DeviceSignupPageViewInfo deviceSignupPageViewInfo = this.deviceSignupPageViewInfo;
                if (deviceSignupPageViewInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, deviceSignupPageViewInfo);
                }
                WebSignupPageViewInfo webSignupPageViewInfo = this.webSignupPageViewInfo;
                if (webSignupPageViewInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, webSignupPageViewInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo subscriptionCancellationInfo = this.subscriptionCancellationInfo;
                if (subscriptionCancellationInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(4, subscriptionCancellationInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo currentOfferInfo = this.currentOfferInfo;
                if (currentOfferInfo != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(5, currentOfferInfo);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public SignupEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 8) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                            this.signupEventType = PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 18) {
                        if (this.deviceSignupPageViewInfo == null) {
                            this.deviceSignupPageViewInfo = new DeviceSignupPageViewInfo();
                        }
                        input.readMessage(this.deviceSignupPageViewInfo);
                    } else if (readTag == 26) {
                        if (this.webSignupPageViewInfo == null) {
                            this.webSignupPageViewInfo = new WebSignupPageViewInfo();
                        }
                        input.readMessage(this.webSignupPageViewInfo);
                    } else if (readTag == 34) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo subscriptionCancellationInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo subscriptionCancellationInfo2 = this.subscriptionCancellationInfo;
                        if (subscriptionCancellationInfo2 != null) {
                            subscriptionCancellationInfo = subscriptionCancellationInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.Builder) subscriptionCancellationInfo).build();
                        }
                        this.subscriptionCancellationInfo = subscriptionCancellationInfo;
                    } else if (readTag != 42) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo currentOfferInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo currentOfferInfo2 = this.currentOfferInfo;
                        if (currentOfferInfo2 != null) {
                            currentOfferInfo = currentOfferInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.Builder) currentOfferInfo).build();
                        }
                        this.currentOfferInfo = currentOfferInfo;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum SignupEventType {
                DEVICE_SIGNUP_PAGE_VIEW(0),
                SUBSCRIPTION_CANCELLATION(1),
                UNKNOWN_SIGNUP_EVENT_TYPE(2),
                WEB_SIGNUP_PAGE_VIEW(3);
                private final int value;

                SignupEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static SignupEventType forNumber(int number) {
                    for (SignupEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SubscriptionCancellationInfo extends ExtendableMessageNano<SubscriptionCancellationInfo> {
                public SubscriptionCancellationInfo clear() {
                    return this;
                }

                @Override
                public SubscriptionCancellationInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum CancellationReason {
                    CANT_FIND_FEATURES(0),
                    CANT_FIND_LIKED_MUSIC(1),
                    EXPERIENCE_TECHNICAL_ISSUES(2),
                    FREE_VERSION_ENOUGH(3),
                    HAVE_FAMILY_SUBSCRIPTION(4),
                    OTHER(5),
                    PURCHASED_BY_MISTAKE(6),
                    SWITCHING_TO_ANOTHER_APP(7),
                    UNKNOWN_CANCELLATION_REASON(8),
                    WANT_TO_SAVE_MONEY(9);
                    private final int value;

                    CancellationReason(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static CancellationReason forNumber(int number) {
                        for (CancellationReason e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class CancellationReasonVerifier extends ExtendableMessageNano<CancellationReasonVerifier> {
                        public CancellationReasonVerifier clear() {
                            return this;
                        }
                        @Override
                        public CancellationReasonVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class CurrentOfferInfo extends ExtendableMessageNano<CurrentOfferInfo> {
                public CurrentOfferInfo clear() {
                    return this;
                }

                @Override
                public CurrentOfferInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum CurrentOfferType {
                    FOPLESS(0),
                    FOPPED(1),
                    GIFT(2),
                    NONE(3),
                    UNKNOWN(4);
                    private final int value;

                    CurrentOfferType(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static CurrentOfferType forNumber(int number) {
                        for (CurrentOfferType e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class CurrentOfferTypeVerifier extends ExtendableMessageNano<CurrentOfferTypeVerifier> {
                        public CurrentOfferTypeVerifier clear() {
                            return this;
                        }
                        @Override
                        public CurrentOfferTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class CurrentOfferInfoOrBuilder extends ExtendableMessageNano<CurrentOfferInfoOrBuilder> {
                public CurrentOfferInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public CurrentOfferInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class DeviceSignupPageViewInfoOrBuilder extends ExtendableMessageNano<DeviceSignupPageViewInfoOrBuilder> {
                public DeviceSignupPageViewInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public DeviceSignupPageViewInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class OfferTemplateInfoOrBuilder extends ExtendableMessageNano<OfferTemplateInfoOrBuilder> {
                public OfferTemplateInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public OfferTemplateInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SubscriptionCancellationInfoOrBuilder extends ExtendableMessageNano<SubscriptionCancellationInfoOrBuilder> {
                public SubscriptionCancellationInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public SubscriptionCancellationInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class WebSignupPageViewInfoOrBuilder extends ExtendableMessageNano<WebSignupPageViewInfoOrBuilder> {
                public WebSignupPageViewInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public WebSignupPageViewInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class CastSenderEventInfo extends ExtendableMessageNano<CastSenderEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status castApiStatus;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status connectionResult;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState eventState;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType localErrorType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status playbackError;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState playerState;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType receiverType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus smartSpeakerResponse;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo;


            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status castTokenServerResponse;









            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SenderType senderType;


            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status smartSpeakerStatus;















            public int cachedSize;




















            public Integer version = null;
            public Integer connectionSuspendedCause = null;
            public String newPlayerStateValue = null;
            public String unrecognizedSmartSpeakerStatusCode = null;

            public CastSenderEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                Integer num = this.version;
                if (num != null) {
                    output.writeInt32(1, num.intValue());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SenderType senderType = this.senderType;
                if (senderType != null && senderType != null) {
                    output.writeInt32(2, senderType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType receiverType = this.receiverType;
                if (receiverType != null && receiverType != null) {
                    output.writeInt32(3, receiverType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType = this.eventType;
                if (eventType != null && eventType != null) {
                    output.writeInt32(4, eventType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState eventState = this.eventState;
                if (eventState != null && eventState != null) {
                    output.writeInt32(5, eventState.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status = this.castApiStatus;
                if (status != null) {
                    output.writeMessageLite(6, status);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status2 = this.smartSpeakerStatus;
                if (status2 != null) {
                    output.writeMessageLite(7, status2);
                }
                Integer num2 = this.connectionSuspendedCause;
                if (num2 != null) {
                    output.writeInt32(8, num2.intValue());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status3 = this.connectionResult;
                if (status3 != null) {
                    output.writeMessageLite(9, status3);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status4 = this.castTokenServerResponse;
                if (status4 != null) {
                    output.writeMessageLite(10, status4);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState playerState = this.playerState;
                if (playerState != null && playerState != null) {
                    output.writeInt32(11, playerState.getNumber());
                }
                String str = this.newPlayerStateValue;
                if (str != null) {
                    output.writeString(12, str);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType localErrorType = this.localErrorType;
                if (localErrorType != null && localErrorType != null) {
                    output.writeInt32(13, localErrorType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo = this.routeInfo;
                if (routeInfo != null) {
                    output.writeMessageLite(14, routeInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo = this.trackInfo;
                if (trackInfo != null) {
                    output.writeMessageLite(15, trackInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus smartSpeakerStatus = this.smartSpeakerResponse;
                if (smartSpeakerStatus != null) {
                    output.writeMessageLite(16, smartSpeakerStatus);
                }
                String str2 = this.unrecognizedSmartSpeakerStatusCode;
                if (str2 != null) {
                    output.writeString(17, str2);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status5 = this.playbackError;
                if (status5 != null) {
                    output.writeMessageLite(18, status5);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                Integer num = this.version;
                if (num != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, num.intValue());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SenderType senderType = this.senderType;
                if (senderType != null && senderType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, senderType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType receiverType = this.receiverType;
                if (receiverType != null && receiverType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, receiverType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType = this.eventType;
                if (eventType != null && eventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, eventType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState eventState = this.eventState;
                if (eventState != null && eventState != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, eventState.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status = this.castApiStatus;
                if (status != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(6, status);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status2 = this.smartSpeakerStatus;
                if (status2 != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(7, status2);
                }
                Integer num2 = this.connectionSuspendedCause;
                if (num2 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, num2.intValue());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status3 = this.connectionResult;
                if (status3 != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(9, status3);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status4 = this.castTokenServerResponse;
                if (status4 != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(10, status4);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState playerState = this.playerState;
                if (playerState != null && playerState != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(11, playerState.getNumber());
                }
                String str = this.newPlayerStateValue;
                if (str != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(12, str);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType localErrorType = this.localErrorType;
                if (localErrorType != null && localErrorType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(13, localErrorType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo = this.routeInfo;
                if (routeInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(14, routeInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo = this.trackInfo;
                if (trackInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(15, trackInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus smartSpeakerStatus = this.smartSpeakerResponse;
                if (smartSpeakerStatus != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(16, smartSpeakerStatus);
                }
                String str2 = this.unrecognizedSmartSpeakerStatusCode;
                if (str2 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(17, str2);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status5 = this.playbackError;
                if (status5 != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(18, status5);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public CastSenderEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    switch (readTag) {
                        case 0:
                            return this;
                        case 8:
                            this.version = Integer.valueOf(input.readInt32());
                            break;
                        case 16:
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                                this.senderType = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SenderType.forNumber(readInt32);
                                break;
                            } else {
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                                break;
                            }
                        case 24:
                            int position2 = input.getPosition();
                            int readInt322 = input.readInt32();
                            if (readInt322 == 0 || readInt322 == 1 || readInt322 == 2) {
                                this.receiverType = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType.forNumber(readInt322);
                                break;
                            } else {
                                input.rewindToPosition(position2);
                                storeUnknownField(input, readTag);
                                break;
                            }
                        case 32:
                            int position3 = input.getPosition();
                            int readInt323 = input.readInt32();
                            switch (readInt323) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                    this.eventType = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.forNumber(readInt323);
                                    continue;
                                default:
                                    input.rewindToPosition(position3);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        case 40:
                            int position4 = input.getPosition();
                            int readInt324 = input.readInt32();
                            if (readInt324 == 0 || readInt324 == 1 || readInt324 == 2 || readInt324 == 3 || readInt324 == 4) {
                                this.eventState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.forNumber(readInt324);
                                break;
                            } else {
                                input.rewindToPosition(position4);
                                storeUnknownField(input, readTag);
                                break;
                            }
                        case 50:
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status = (PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status2 = this.castApiStatus;
                            if (status2 != null) {
                                status = status2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder) status).build();
                            }
                            this.castApiStatus = status;
                            break;
                        case 58:
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status3 = (PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status4 = this.smartSpeakerStatus;
                            if (status4 != null) {
                                status3 = status4.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder) status3).build();
                            }
                            this.smartSpeakerStatus = status3;
                            break;
                        case 64:
                            this.connectionSuspendedCause = Integer.valueOf(input.readInt32());
                            break;
                        case 74:
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status5 = (PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status6 = this.connectionResult;
                            if (status6 != null) {
                                status5 = status6.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder) status5).build();
                            }
                            this.connectionResult = status5;
                            break;
                        case 82:
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status7 = (PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status8 = this.castTokenServerResponse;
                            if (status8 != null) {
                                status7 = status8.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder) status7).build();
                            }
                            this.castTokenServerResponse = status7;
                            break;
                        case 88:
                            int position5 = input.getPosition();
                            int readInt325 = input.readInt32();
                            switch (readInt325) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                    this.playerState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.forNumber(readInt325);
                                    continue;
                                default:
                                    input.rewindToPosition(position5);
                                    storeUnknownField(input, readTag);
                                    continue;
                            }
                        case 98:
                            this.newPlayerStateValue = input.readString();
                            break;
                        case 104:
                            int position6 = input.getPosition();
                            int readInt326 = input.readInt32();
                            if (readInt326 == 0 || readInt326 == 1 || readInt326 == 2 || readInt326 == 3) {
                                this.localErrorType = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.forNumber(readInt326);
                                break;
                            } else {
                                input.rewindToPosition(position6);
                                storeUnknownField(input, readTag);
                                break;
                            }
                        case 114:
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo2 = this.routeInfo;
                            if (routeInfo2 != null) {
                                routeInfo = routeInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo.Builder) routeInfo).build();
                            }
                            this.routeInfo = routeInfo;
                            break;
                        case 122:
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo2 = this.trackInfo;
                            if (trackInfo2 != null) {
                                trackInfo = trackInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo.Builder) trackInfo).build();
                            }
                            this.trackInfo = trackInfo;
                            break;
                        case 130:
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus smartSpeakerStatus = (PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus smartSpeakerStatus2 = this.smartSpeakerResponse;
                            if (smartSpeakerStatus2 != null) {
                                smartSpeakerStatus = smartSpeakerStatus2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.Builder) smartSpeakerStatus).build();
                            }
                            this.smartSpeakerResponse = smartSpeakerStatus;
                            break;
                        case 138:
                            this.unrecognizedSmartSpeakerStatusCode = input.readString();
                            break;
                        case 146:
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status9 = (PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status10 = this.playbackError;
                            if (status10 != null) {
                                status9 = status10.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder) status9).build();
                            }
                            this.playbackError = status9;
                            break;
                        default:
                            if (super.storeUnknownField(input, readTag)) {
                                break;
                            } else {
                                return this;
                            }
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum SenderType {
                ANDROID(0),
                IOS(1),
                UNKNOWN_SENDER_TYPE(2),
                WEB(3);
                private final int value;

                SenderType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static SenderType forNumber(int number) {
                    for (SenderType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum EventState {
                FAILED(0),
                LOCAL_ERROR(1),
                SENT(2),
                SUCCEEDED(3),
                UNKNOWN_EVENT_STATE(4);
                private final int value;

                EventState(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static EventState forNumber(int number) {
                    for (EventState e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum EventType {
                CAST_TOKEN_FETCH(0),
                CONNECT_TO_RECEIVER(1),
                FORCE_CREATE_SESSION(2),
                JOIN_RECEIVER_APPLICATION(3),
                JOIN_RECEIVER_SESSION(4),
                LAUNCH_RECEIVER_APPLICATION(5),
                LEAVE_RECEIVER_SESSION(6),
                LOAD_QUEUE(7),
                PAUSE(8),
                PLAY(9),
                RECEIVER_APPLICATION_DISCONNECTED(10),
                REFRESH_QUEUE(11),
                REMOTE_MEDIA_PLAYER_STATE_CHANGED(12),
                RESET_QUEUE(13),
                SEEK(14),
                SKIP_TO_ITEM(15),
                SMART_SPEAKER_GROUP_STATE_CHANGED(16),
                TEAR_DOWN_SESSION(17),
                UNKNOWN_EVENT_TYPE(18),
                VOLUME_CHANGE(19),
                WOODSTOCK_SKIP(20);
                private final int value;

                EventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static EventType forNumber(int number) {
                    for (EventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum LocalErrorType {
                INVALID_API_CLIENT(0),
                JSON_EXCEPTION(1),
                UNINITIALIZED_API_CLIENT(2),
                UNKNOWN_LOCAL_ERROR_TYPE(3);
                private final int value;

                LocalErrorType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static LocalErrorType forNumber(int number) {
                    for (LocalErrorType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum PlayerState {
                BUFFERING(0),
                IDLE_REASON_CANCELED(1),
                IDLE_REASON_ERROR(2),
                IDLE_REASON_FINISHED(3),
                IDLE_REASON_INTERRUPTED(4),
                IDLE_REASON_NONE(5),
                NEW_PLAYER_STATE(6),
                PAUSED(7),
                PLAYING(8),
                UNKNOWN_PLAYER_STATE(9);
                private final int value;

                PlayerState(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static PlayerState forNumber(int number) {
                    for (PlayerState e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum ReceiverType {
                CHROMECAST(0),
                SMART_SPEAKER(1),
                UNKNOWN_RECEIVER_TYPE(2);
                private final int value;

                ReceiverType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static ReceiverType forNumber(int number) {
                    for (ReceiverType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class RouteInfoOrBuilder extends ExtendableMessageNano<RouteInfoOrBuilder> {
                public RouteInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public RouteInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum SmartSpeakerStatusCode {
                ERROR_SESSION_EVICTED(0),
                ERROR_SESSION_IN_PROGRESS(1),
                ERROR_SESSION_JOIN_FAILED(2),
                ERROR_SESSION_MOVED(3),
                ERROR_SESSION_TERMINATED(4),
                GROUP_STATUS_GONE(5),
                GROUP_STATUS_MOVED(6),
                GROUP_STATUS_UPDATED(7),
                SESSION_STATE_CONNECTED(8),
                SOCKET_ERROR_IO(9),
                SOCKET_ERROR_PEER_DISCONNECTED(10),
                SOCKET_ERROR_PROTOCOL(11),
                SOCKET_ERROR_SSL(12),
                SOCKET_ERROR_TIMEOUT(13),
                UNKNOWN_SMART_SPEAKER_STATUS_CODE(14),
                UNRECOGNIZED_SMART_SPEAKER_STATUS(15);
                private final int value;

                SmartSpeakerStatusCode(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static SmartSpeakerStatusCode forNumber(int number) {
                    for (SmartSpeakerStatusCode e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class SmartSpeakerStatusCodeVerifier extends ExtendableMessageNano<SmartSpeakerStatusCodeVerifier> {
                    public SmartSpeakerStatusCodeVerifier clear() {
                        return this;
                    }
                    @Override
                    public SmartSpeakerStatusCodeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SmartSpeakerStatusOrBuilder extends ExtendableMessageNano<SmartSpeakerStatusOrBuilder> {
                public SmartSpeakerStatusOrBuilder clear() {
                    return this;
                }
                @Override
                public SmartSpeakerStatusOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class StatusOrBuilder extends ExtendableMessageNano<StatusOrBuilder> {
                public StatusOrBuilder clear() {
                    return this;
                }
                @Override
                public StatusOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class TrackInfoOrBuilder extends ExtendableMessageNano<TrackInfoOrBuilder> {
                public TrackInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public TrackInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class RouteInfo extends ExtendableMessageNano<RouteInfo> {
                public static Builder newBuilder() {
                    return new Builder();
                }
                public String routeName;
                public RouteInfo clear() {
                    return this;
                }
                @Override
                public RouteInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder setRouteName(String routeName) {
                        return this;
                    }
                    public RouteInfo build() {
                        return new RouteInfo();
                    }
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class SmartSpeakerStatus extends ExtendableMessageNano<SmartSpeakerStatus> {
                public static Builder newBuilder() {
                    return new Builder();
                }
                public String message;
                public SmartSpeakerStatusCode code;
                public SmartSpeakerStatus clear() {
                    return this;
                }
                @Override
                public SmartSpeakerStatus mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder setMessage(String message) {
                        return this;
                    }
                    public Builder setCode(SmartSpeakerStatusCode code) {
                        return this;
                    }
                    public SmartSpeakerStatus build() {
                        return new SmartSpeakerStatus();
                    }
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Status extends ExtendableMessageNano<Status> {
                public static Builder newBuilder() {
                    return new Builder();
                }
                public int code;
                public String message;
                public Status clear() {
                    return this;
                }
                @Override
                public Status mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public int code;
                    public Builder setCode(int code) {
                        return this;
                    }
                    public Builder setMessage(String message) {
                        return this;
                    }
                    public int getCode() {
                        return this.code;
                    }
                    public Status build() {
                        return new Status();
                    }
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class TrackInfo extends ExtendableMessageNano<TrackInfo> {
                public TrackInfo clear() {
                    return this;
                }
                @Override
                public TrackInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class AdEventInfo extends ExtendableMessageNano<AdEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo audioAdEventInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo displayAdEventInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo videoAdEventInfo;


            public int cachedSize;


            public int oneof_ad_event_info_;




            public AdEventInfo setDisplayAdEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo value) {
                if (value == null) {
                    if (this.oneof_ad_event_info_ == 0) {
                        this.oneof_ad_event_info_ = -1;
                    }
                    this.displayAdEventInfo = null;
                    return this;
                }
                this.oneof_ad_event_info_ = -1;
                this.oneof_ad_event_info_ = 0;
                this.displayAdEventInfo = value;
                return this;
            }

            public AdEventInfo setVideoAdEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo value) {
                if (value == null) {
                    if (this.oneof_ad_event_info_ == 1) {
                        this.oneof_ad_event_info_ = -1;
                    }
                    this.videoAdEventInfo = null;
                    return this;
                }
                this.oneof_ad_event_info_ = -1;
                this.oneof_ad_event_info_ = 1;
                this.videoAdEventInfo = value;
                return this;
            }

            public AdEventInfo setAudioAdEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo value) {
                if (value == null) {
                    if (this.oneof_ad_event_info_ == 2) {
                        this.oneof_ad_event_info_ = -1;
                    }
                    this.audioAdEventInfo = null;
                    return this;
                }
                this.oneof_ad_event_info_ = -1;
                this.oneof_ad_event_info_ = 2;
                this.audioAdEventInfo = value;
                return this;
            }

            public AdEventInfo() {
                this.oneof_ad_event_info_ = -1;
                this.oneof_ad_event_info_ = -1;
                this.oneof_ad_event_info_ = -1;
                this.oneof_ad_event_info_ = -1;
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                if (this.oneof_ad_event_info_ == 0) {
                    output.writeMessageLite(1, this.displayAdEventInfo);
                }
                if (this.oneof_ad_event_info_ == 1) {
                    output.writeMessageLite(2, this.videoAdEventInfo);
                }
                if (this.oneof_ad_event_info_ == 2) {
                    output.writeMessageLite(3, this.audioAdEventInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                if (this.oneof_ad_event_info_ == 0) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(1, this.displayAdEventInfo);
                }
                if (this.oneof_ad_event_info_ == 1) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(2, this.videoAdEventInfo);
                }
                if (this.oneof_ad_event_info_ == 2) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(3, this.audioAdEventInfo);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public AdEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 10) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo displayAdEventInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo displayAdEventInfo2 = this.displayAdEventInfo;
                        if (displayAdEventInfo2 != null) {
                            displayAdEventInfo = displayAdEventInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.Builder) displayAdEventInfo).build();
                        }
                        this.displayAdEventInfo = displayAdEventInfo;
                        this.oneof_ad_event_info_ = 0;
                    } else if (readTag == 18) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo videoAdEventInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo videoAdEventInfo2 = this.videoAdEventInfo;
                        if (videoAdEventInfo2 != null) {
                            videoAdEventInfo = videoAdEventInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.Builder) videoAdEventInfo).build();
                        }
                        this.videoAdEventInfo = videoAdEventInfo;
                        this.oneof_ad_event_info_ = 1;
                    } else if (readTag != 26) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo audioAdEventInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo audioAdEventInfo2 = this.audioAdEventInfo;
                        if (audioAdEventInfo2 != null) {
                            audioAdEventInfo = audioAdEventInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo.Builder) audioAdEventInfo).build();
                        }
                        this.audioAdEventInfo = audioAdEventInfo;
                        this.oneof_ad_event_info_ = 2;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class ActivityEventInfo extends ExtendableMessageNano<ActivityEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped activityEventDropped;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventType activityEventType;



            public int cachedSize;



            public ActivityEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventType activityEventType = this.activityEventType;
                if (activityEventType != null && activityEventType != null) {
                    output.writeInt32(1, activityEventType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped activityEventDropped = this.activityEventDropped;
                if (activityEventDropped != null) {
                    output.writeMessageLite(2, activityEventDropped);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventType activityEventType = this.activityEventType;
                if (activityEventType != null && activityEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, activityEventType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped activityEventDropped = this.activityEventDropped;
                if (activityEventDropped != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(2, activityEventDropped);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public ActivityEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 8) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1) {
                            this.activityEventType = PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag != 18) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped activityEventDropped = (PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped activityEventDropped2 = this.activityEventDropped;
                        if (activityEventDropped2 != null) {
                            activityEventDropped = activityEventDropped2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped.Builder) activityEventDropped).build();
                        }
                        this.activityEventDropped = activityEventDropped;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum EventType {
                CANCELLATION(0),
                MULTI_PLAY(1),
                PLAY(2),
                RATING(3),
                SKIP(4),
                UNKNOWN_EVENT_TYPE(5);
                private final int value;

                EventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static EventType forNumber(int number) {
                    for (EventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
                public static final class EventTypeVerifier extends ExtendableMessageNano<EventTypeVerifier> {
                    public EventTypeVerifier clear() {
                        return this;
                    }
                    @Override
                    public EventTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum ActivityEventType {
                ACTIVITY_EVENT_DROPPED(0),
                UNKNOWN_ACTIVITY_EVENT_TYPE(1);
                private final int value;

                ActivityEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static ActivityEventType forNumber(int number) {
                    for (ActivityEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class ActivityEventDroppedOrBuilder extends ExtendableMessageNano<ActivityEventDroppedOrBuilder> {
                public ActivityEventDroppedOrBuilder clear() {
                    return this;
                }
                @Override
                public ActivityEventDroppedOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class ActivityEventDropped extends ExtendableMessageNano<ActivityEventDropped> {
                public ActivityEventDropped clear() {
                    return this;
                }
                @Override
                public ActivityEventDropped mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class DebugEventInfo extends ExtendableMessageNano<DebugEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo androidDebugEventInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.DebugEventType debugEventType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo errorInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo memorySnapshotInfo;


            public int cachedSize;






            public DebugEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo memorySnapshotInfo = this.memorySnapshotInfo;
                if (memorySnapshotInfo != null) {
                    output.writeMessageLite(1, memorySnapshotInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.DebugEventType debugEventType = this.debugEventType;
                if (debugEventType != null && debugEventType != null) {
                    output.writeInt32(2, debugEventType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo androidDebugEventInfo = this.androidDebugEventInfo;
                if (androidDebugEventInfo != null) {
                    output.writeMessageLite(3, androidDebugEventInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo errorInfo = this.errorInfo;
                if (errorInfo != null) {
                    output.writeMessageLite(4, errorInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo memorySnapshotInfo = this.memorySnapshotInfo;
                if (memorySnapshotInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(1, memorySnapshotInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.DebugEventType debugEventType = this.debugEventType;
                if (debugEventType != null && debugEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, debugEventType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo androidDebugEventInfo = this.androidDebugEventInfo;
                if (androidDebugEventInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(3, androidDebugEventInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo errorInfo = this.errorInfo;
                if (errorInfo != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(4, errorInfo);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public DebugEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 10) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo memorySnapshotInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo memorySnapshotInfo2 = this.memorySnapshotInfo;
                        if (memorySnapshotInfo2 != null) {
                            memorySnapshotInfo = memorySnapshotInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo.Builder) memorySnapshotInfo).build();
                        }
                        this.memorySnapshotInfo = memorySnapshotInfo;
                    } else if (readTag == 16) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                            this.debugEventType = PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.DebugEventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 26) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo androidDebugEventInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo androidDebugEventInfo2 = this.androidDebugEventInfo;
                        if (androidDebugEventInfo2 != null) {
                            androidDebugEventInfo = androidDebugEventInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.Builder) androidDebugEventInfo).build();
                        }
                        this.androidDebugEventInfo = androidDebugEventInfo;
                    } else if (readTag != 34) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo errorInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo errorInfo2 = this.errorInfo;
                        if (errorInfo2 != null) {
                            errorInfo = errorInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo.Builder) errorInfo).build();
                        }
                        this.errorInfo = errorInfo;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum DebugEventType {
                ANDROID_DEBUG_EVENT(0),
                ERROR(1),
                MEMORY_SNAPSHOT(2),
                UNKNOWN_DEBUG_EVENT_TYPE(3);
                private final int value;

                DebugEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static DebugEventType forNumber(int number) {
                    for (DebugEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class ErrorInfoOrBuilder extends ExtendableMessageNano<ErrorInfoOrBuilder> {
                public ErrorInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public ErrorInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class ErrorInfo extends ExtendableMessageNano<ErrorInfo> {
                public ErrorInfo clear() {
                    return this;
                }
                @Override
                public ErrorInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class GcmEventInfo extends ExtendableMessageNano<GcmEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType eventType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo operationInfo;

            public int cachedSize;





            public GcmEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType eventType = this.eventType;
                if (eventType != null && eventType != null) {
                    output.writeInt32(1, eventType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo operationInfo = this.operationInfo;
                if (operationInfo != null) {
                    output.writeMessageLite(2, operationInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType eventType = this.eventType;
                if (eventType != null && eventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, eventType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo operationInfo = this.operationInfo;
                if (operationInfo != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(2, operationInfo);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public GcmEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 8) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                            this.eventType = PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag != 18) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo operationInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo operationInfo2 = this.operationInfo;
                        if (operationInfo2 != null) {
                            operationInfo = operationInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.Builder) operationInfo).build();
                        }
                        this.operationInfo = operationInfo;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum EventType {
                REGISTRATION(0),
                UNKNOWN_EVENT(1),
                UNREGISTRATION(2);
                private final int value;

                EventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static EventType forNumber(int number) {
                    for (EventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class OperationInfoOrBuilder extends ExtendableMessageNano<OperationInfoOrBuilder> {
                public OperationInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public OperationInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class OperationInfo extends ExtendableMessageNano<OperationInfo> {
                public OperationInfo clear() {
                    return this;
                }
                @Override
                public OperationInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum GcmResult {
                    FAILED_TO_GENERATE_INSTANCE_ID(0),
                    GCM_OPERATION_FAILED(1),
                    SUCCESS(2),
                    UNKNOWN_GCM_RESULT(3);
                    private final int value;

                    GcmResult(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static GcmResult forNumber(int number) {
                        for (GcmResult e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class GcmResultVerifier extends ExtendableMessageNano<GcmResultVerifier> {
                        public GcmResultVerifier clear() {
                            return this;
                        }
                        @Override
                        public GcmResultVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum InitiatingEvent {
                    ACCOUNT_SWITCHED(0),
                    APPLICATION_STARTED(1),
                    INSTANCE_ID_INVALIDATED(2),
                    PACKAGE_REPLACED(3),
                    UNKNOWN_EVENT(4);
                    private final int value;

                    InitiatingEvent(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static InitiatingEvent forNumber(int number) {
                        for (InitiatingEvent e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class InitiatingEventVerifier extends ExtendableMessageNano<InitiatingEventVerifier> {
                        public InitiatingEventVerifier clear() {
                            return this;
                        }
                        @Override
                        public InitiatingEventVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class NotificationEventInfo extends ExtendableMessageNano<NotificationEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo dismissedInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo fetchedNotificationInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State state;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.Type type;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo unsupportedNotificationInfo;

            public int cachedSize;








            public String notificationId = null;
            public ClickedInfo clickedInfo = null;

            /* loaded from: classes2.dex */
            public static final class ClickedInfo extends ExtendableMessageNano<ClickedInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction clickAction;

                public int cachedSize;




                public String pcampaignId = null;

                public ClickedInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction clickAction = this.clickAction;
                    if (clickAction != null) {
                        output.writeMessageLite(1, clickAction);
                    }
                    String str = this.pcampaignId;
                    if (str != null) {
                        output.writeString(2, str);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction clickAction = this.clickAction;
                    if (clickAction != null) {
                        computeSerializedSize += CodedOutputStream.computeMessageSize(1, clickAction);
                    }
                    String str = this.pcampaignId;
                    if (str != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(2, str);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public ClickedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 10) {
                            PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction clickAction = (PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction clickAction2 = this.clickAction;
                            if (clickAction2 != null) {
                                clickAction = clickAction2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction.Builder) clickAction).build();
                            }
                            this.clickAction = clickAction;
                        } else if (readTag != 18) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            this.pcampaignId = input.readString();
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class ClickAction extends ExtendableMessageNano<ClickAction> {
                    public ClickAction clear() {
                        return this;
                    }

                    @Override
                    public ClickAction mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                    /* Phase01: decompiler dropped enum; rebuilt from dex */
                    public enum ClickActionType {
                        EXTERNAL_LINK(0),
                        LINK(1),
                        UNKNOWN_ACTION(2);
                        private final int value;

                        ClickActionType(int value) {
                            this.value = value;
                        }

                        public int getNumber() {
                            return this.value;
                        }

                        public static ClickActionType forNumber(int number) {
                            for (ClickActionType e : values()) {
                                if (e.getNumber() == number) {
                                    return e;
                                }
                            }
                            return null;
                        }
                        /* Phase01: decompiler dropped this nested proto message; structural stub */
                        public static final class ClickActionTypeVerifier extends ExtendableMessageNano<ClickActionTypeVerifier> {
                            public ClickActionTypeVerifier clear() {
                                return this;
                            }
                            @Override
                            public ClickActionTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                                return this;
                            }
                        }
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class Builder extends ExtendableMessageNano<Builder> {
                        public Builder clear() {
                            return this;
                        }
                        @Override
                        public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                    }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class ClickActionDetailsOrBuilder extends ExtendableMessageNano<ClickActionDetailsOrBuilder> {
                    public ClickActionDetailsOrBuilder clear() {
                        return this;
                    }
                    @Override
                    public ClickActionDetailsOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class ClickActionOrBuilder extends ExtendableMessageNano<ClickActionOrBuilder> {
                    public ClickActionOrBuilder clear() {
                        return this;
                    }
                    @Override
                    public ClickActionOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class ClickActionDetails extends ExtendableMessageNano<ClickActionDetails> {
                    public ClickActionDetails clear() {
                        return this;
                    }
                    @Override
                    public ClickActionDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class Builder extends ExtendableMessageNano<Builder> {
                        public Builder clear() {
                            return this;
                        }
                        @Override
                        public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
            }

            public NotificationEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                String str = this.notificationId;
                if (str != null) {
                    output.writeString(1, str);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.Type type = this.type;
                if (type != null && type != null) {
                    output.writeInt32(2, type.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State state = this.state;
                if (state != null && state != null) {
                    output.writeInt32(3, state.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo fetchedNotificationInfo = this.fetchedNotificationInfo;
                if (fetchedNotificationInfo != null) {
                    output.writeMessageLite(4, fetchedNotificationInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo unsupportedNotificationInfo = this.unsupportedNotificationInfo;
                if (unsupportedNotificationInfo != null) {
                    output.writeMessageLite(5, unsupportedNotificationInfo);
                }
                ClickedInfo clickedInfo = this.clickedInfo;
                if (clickedInfo != null) {
                    output.writeMessage(6, clickedInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo dismissedInfo = this.dismissedInfo;
                if (dismissedInfo != null) {
                    output.writeMessageLite(7, dismissedInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                String str = this.notificationId;
                if (str != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, str);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.Type type = this.type;
                if (type != null && type != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, type.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State state = this.state;
                if (state != null && state != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, state.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo fetchedNotificationInfo = this.fetchedNotificationInfo;
                if (fetchedNotificationInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(4, fetchedNotificationInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo unsupportedNotificationInfo = this.unsupportedNotificationInfo;
                if (unsupportedNotificationInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(5, unsupportedNotificationInfo);
                }
                ClickedInfo clickedInfo = this.clickedInfo;
                if (clickedInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, clickedInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo dismissedInfo = this.dismissedInfo;
                if (dismissedInfo != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(7, dismissedInfo);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public NotificationEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 10) {
                        this.notificationId = input.readString();
                    } else if (readTag == 16) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        switch (readInt32) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                this.type = PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.Type.forNumber(readInt32);
                                continue;
                            default:
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    } else if (readTag == 24) {
                        int position2 = input.getPosition();
                        int readInt322 = input.readInt32();
                        switch (readInt322) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                this.state = PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State.forNumber(readInt322);
                                continue;
                            default:
                                input.rewindToPosition(position2);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    } else if (readTag == 34) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo fetchedNotificationInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo fetchedNotificationInfo2 = this.fetchedNotificationInfo;
                        if (fetchedNotificationInfo2 != null) {
                            fetchedNotificationInfo = fetchedNotificationInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo.Builder) fetchedNotificationInfo).build();
                        }
                        this.fetchedNotificationInfo = fetchedNotificationInfo;
                    } else if (readTag == 42) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo unsupportedNotificationInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo unsupportedNotificationInfo2 = this.unsupportedNotificationInfo;
                        if (unsupportedNotificationInfo2 != null) {
                            unsupportedNotificationInfo = unsupportedNotificationInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo.Builder) unsupportedNotificationInfo).build();
                        }
                        this.unsupportedNotificationInfo = unsupportedNotificationInfo;
                    } else if (readTag == 50) {
                        if (this.clickedInfo == null) {
                            this.clickedInfo = new ClickedInfo();
                        }
                        input.readMessage(this.clickedInfo);
                    } else if (readTag != 58) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo dismissedInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo dismissedInfo2 = this.dismissedInfo;
                        if (dismissedInfo2 != null) {
                            dismissedInfo = dismissedInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.Builder) dismissedInfo).build();
                        }
                        this.dismissedInfo = dismissedInfo;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum Type {
                APP_UPDATE(0),
                EE_PROMO(1),
                FOPLESS_EXPIRING(2),
                GENERIC(3),
                PAYMENT_DECLINED(4),
                UNKNOWN_TYPE(5),
                WELCOME(6);
                private final int value;

                Type(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static Type forNumber(int number) {
                    for (Type e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class ClickedInfoOrBuilder extends ExtendableMessageNano<ClickedInfoOrBuilder> {
                public ClickedInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public ClickedInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class DismissedInfoOrBuilder extends ExtendableMessageNano<DismissedInfoOrBuilder> {
                public DismissedInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public DismissedInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class FetchedNotificationInfoOrBuilder extends ExtendableMessageNano<FetchedNotificationInfoOrBuilder> {
                public FetchedNotificationInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public FetchedNotificationInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum State {
                CLICKED(0),
                DISMISSED(1),
                FETCHED_NOTIFICATION(2),
                RECEIVED_LIGHT_TICKLE(3),
                SCHEDULED_TO_BE_SHOWN(4),
                SHOWN(5),
                UNKNOWN_STATE(6),
                UNSUPPORTED_NOTIFICATION(7);
                private final int value;

                State(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static State forNumber(int number) {
                    for (State e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class UnsupportedNotificationInfoOrBuilder extends ExtendableMessageNano<UnsupportedNotificationInfoOrBuilder> {
                public UnsupportedNotificationInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public UnsupportedNotificationInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class DismissedInfo extends ExtendableMessageNano<DismissedInfo> {
                public DismissedInfo clear() {
                    return this;
                }
                @Override
                public DismissedInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum DismissedReason {
                    CLICKED(0),
                    DISMISSED(1),
                    DISMISSED_REMOTELY(2),
                    SETTINGS_OPT_OUT(3),
                    UNKNOWN_DISMISSED_REASON(4);
                    private final int value;

                    DismissedReason(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static DismissedReason forNumber(int number) {
                        for (DismissedReason e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class DismissedReasonVerifier extends ExtendableMessageNano<DismissedReasonVerifier> {
                        public DismissedReasonVerifier clear() {
                            return this;
                        }
                        @Override
                        public DismissedReasonVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class FetchedNotificationInfo extends ExtendableMessageNano<FetchedNotificationInfo> {
                public FetchedNotificationInfo clear() {
                    return this;
                }
                @Override
                public FetchedNotificationInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum UnavailableReason {
                    APP_VERSION_NOT_SUPPORTED(0),
                    CONTROL_GROUP(1),
                    DUPLICATED_NOTIFICATION(2),
                    EXPIRED(3),
                    IN_FREE_TRIAL(4),
                    IN_SUBSCRIPTION_NOW(5),
                    NOT_EXPIRING_SOON(6),
                    NOT_FOP_DECLINED(7),
                    NOT_IN_TARGET_LIST(8),
                    NOT_WOODSTOCK_ELIGIBLE(9),
                    SUBSCRIPTION_ACCOUNT_EXISTS(10),
                    SUBSCRIPTION_NOT_FREE_TRIAL(11),
                    SUBSCRIPTION_ORDER_NOT_ON_HOLD(12),
                    UNKNOWN_NOTIFICATION_ID(13),
                    UNKNOWN_REASON(14),
                    UNSUPPORTED_DEVICE_TYPE(15),
                    UNSUPPORTED_LOCALE(16);
                    private final int value;

                    UnavailableReason(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static UnavailableReason forNumber(int number) {
                        for (UnavailableReason e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class UnavailableReasonVerifier extends ExtendableMessageNano<UnavailableReasonVerifier> {
                        public UnavailableReasonVerifier clear() {
                            return this;
                        }
                        @Override
                        public UnavailableReasonVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class UnsupportedNotificationInfo extends ExtendableMessageNano<UnsupportedNotificationInfo> {
                public UnsupportedNotificationInfo clear() {
                    return this;
                }
                @Override
                public UnsupportedNotificationInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum Reason {
                    EXPIRED(0),
                    UNKNOWN_REASON(1),
                    UNSUPPORTED_CLICK_ACTION(2),
                    USER_OPT_OUT(3);
                    private final int value;

                    Reason(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static Reason forNumber(int number) {
                        for (Reason e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class ReasonVerifier extends ExtendableMessageNano<ReasonVerifier> {
                        public ReasonVerifier clear() {
                            return this;
                        }
                        @Override
                        public ReasonVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class PinningEventInfo extends ExtendableMessageNano<PinningEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.EventType eventType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails pinningStatusDetails;

            public int cachedSize;





            public PinDetails pinDetails = null;
            public UnpinDetails unpinDetails = null;

            /* loaded from: classes2.dex */
            public static final class PinDetails extends ExtendableMessageNano<PinDetails> {
                public int cachedSize;



                public Container container = null;

                public PinDetails() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(1, container);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Container container = this.container;
                    if (container != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, container);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public PinDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag != 10) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        }
                    }
                }
            }

            /* loaded from: classes2.dex */
            public static final class UnpinDetails extends ExtendableMessageNano<UnpinDetails> {
                public int cachedSize;



                public Container container = null;

                public UnpinDetails() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(1, container);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Container container = this.container;
                    if (container != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, container);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public UnpinDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag != 10) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.container == null) {
                                this.container = new Container();
                            }
                            input.readMessage(this.container);
                        }
                    }
                }
            }

            public PinningEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.EventType eventType = this.eventType;
                if (eventType != null && eventType != null) {
                    output.writeInt32(1, eventType.getNumber());
                }
                PinDetails pinDetails = this.pinDetails;
                if (pinDetails != null) {
                    output.writeMessage(2, pinDetails);
                }
                UnpinDetails unpinDetails = this.unpinDetails;
                if (unpinDetails != null) {
                    output.writeMessage(3, unpinDetails);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails pinningStatusDetails = this.pinningStatusDetails;
                if (pinningStatusDetails != null) {
                    output.writeMessageLite(4, pinningStatusDetails);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.EventType eventType = this.eventType;
                if (eventType != null && eventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, eventType.getNumber());
                }
                PinDetails pinDetails = this.pinDetails;
                if (pinDetails != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, pinDetails);
                }
                UnpinDetails unpinDetails = this.unpinDetails;
                if (unpinDetails != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, unpinDetails);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails pinningStatusDetails = this.pinningStatusDetails;
                if (pinningStatusDetails != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(4, pinningStatusDetails);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public PinningEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 8) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4) {
                            this.eventType = PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.EventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 18) {
                        if (this.pinDetails == null) {
                            this.pinDetails = new PinDetails();
                        }
                        input.readMessage(this.pinDetails);
                    } else if (readTag == 26) {
                        if (this.unpinDetails == null) {
                            this.unpinDetails = new UnpinDetails();
                        }
                        input.readMessage(this.unpinDetails);
                    } else if (readTag != 34) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails pinningStatusDetails = (PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails pinningStatusDetails2 = this.pinningStatusDetails;
                        if (pinningStatusDetails2 != null) {
                            pinningStatusDetails = pinningStatusDetails2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails.Builder) pinningStatusDetails).build();
                        }
                        this.pinningStatusDetails = pinningStatusDetails;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum EventType {
                PINNING_STATUS(0),
                PIN_CONTAINER(1),
                UNKNOWN_EVENT_TYPE(2),
                UNPIN_ALL_CONTAINERS(3),
                UNPIN_CONTAINER(4);
                private final int value;

                EventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static EventType forNumber(int number) {
                    for (EventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class PinningStatusDetailsOrBuilder extends ExtendableMessageNano<PinningStatusDetailsOrBuilder> {
                public PinningStatusDetailsOrBuilder clear() {
                    return this;
                }
                @Override
                public PinningStatusDetailsOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class PinningStatusDetails extends ExtendableMessageNano<PinningStatusDetails> {
                public PinningStatusDetails clear() {
                    return this;
                }
                @Override
                public PinningStatusDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class LatencyEventInfo extends ExtendableMessageNano<LatencyEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType latencyEventType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency webAppStartLatency;




            public int cachedSize;



            public AudioAdSessionLatency audioAdSessionLatency = null;

            /* loaded from: classes2.dex */
            public static final class AudioAdSessionLatency extends ExtendableMessageNano<AudioAdSessionLatency> {


                public int cachedSize;



                public Timestamps timestamps = null;
                public Context context = null;

                /* loaded from: classes2.dex */
                public static final class Timestamps extends ExtendableMessageNano<Timestamps> {






                    public int cachedSize;







                    public Long previousTrackEndMillis = null;
                    public Long playbackControlAcquireMillis = null;
                    public Long adStartMillis = null;
                    public Long adEndMillis = null;
                    public Long playbackControlReleaseMillis = null;
                    public Long nextTrackPrepareBeginMillis = null;
                    public Long nextTrackStartMillis = null;

                    public Timestamps() {
                        this.cachedSize = -1;
                    }

                    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                        Long l = this.previousTrackEndMillis;
                        if (l != null) {
                            output.writeInt64(1, l.longValue());
                        }
                        Long l2 = this.playbackControlAcquireMillis;
                        if (l2 != null) {
                            output.writeInt64(2, l2.longValue());
                        }
                        Long l3 = this.adStartMillis;
                        if (l3 != null) {
                            output.writeInt64(3, l3.longValue());
                        }
                        Long l4 = this.adEndMillis;
                        if (l4 != null) {
                            output.writeInt64(4, l4.longValue());
                        }
                        Long l5 = this.playbackControlReleaseMillis;
                        if (l5 != null) {
                            output.writeInt64(5, l5.longValue());
                        }
                        Long l6 = this.nextTrackPrepareBeginMillis;
                        if (l6 != null) {
                            output.writeInt64(6, l6.longValue());
                        }
                        Long l7 = this.nextTrackStartMillis;
                        if (l7 != null) {
                            output.writeInt64(7, l7.longValue());
                        }
                        super.writeTo(output);
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                    public int computeSerializedSize() {
                        int computeSerializedSize = super.computeSerializedSize();
                        Long l = this.previousTrackEndMillis;
                        if (l != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, l.longValue());
                        }
                        Long l2 = this.playbackControlAcquireMillis;
                        if (l2 != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(2, l2.longValue());
                        }
                        Long l3 = this.adStartMillis;
                        if (l3 != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(3, l3.longValue());
                        }
                        Long l4 = this.adEndMillis;
                        if (l4 != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, l4.longValue());
                        }
                        Long l5 = this.playbackControlReleaseMillis;
                        if (l5 != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(5, l5.longValue());
                        }
                        Long l6 = this.nextTrackPrepareBeginMillis;
                        if (l6 != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(6, l6.longValue());
                        }
                        Long l7 = this.nextTrackStartMillis;
                        if (l7 != null) {
                            return computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(7, l7.longValue());
                        }
                        return computeSerializedSize;
                    }

                    @Override // com.google.protobuf.nano.MessageNano
                    public Timestamps mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        while (true) {
                            int readTag = input.readTag();
                            if (readTag == 0) {
                                return this;
                            }
                            if (readTag == 8) {
                                this.previousTrackEndMillis = Long.valueOf(input.readInt64());
                            } else if (readTag == 16) {
                                this.playbackControlAcquireMillis = Long.valueOf(input.readInt64());
                            } else if (readTag == 24) {
                                this.adStartMillis = Long.valueOf(input.readInt64());
                            } else if (readTag == 32) {
                                this.adEndMillis = Long.valueOf(input.readInt64());
                            } else if (readTag == 40) {
                                this.playbackControlReleaseMillis = Long.valueOf(input.readInt64());
                            } else if (readTag == 48) {
                                this.nextTrackPrepareBeginMillis = Long.valueOf(input.readInt64());
                            } else if (readTag != 56) {
                                if (!super.storeUnknownField(input, readTag)) {
                                    return this;
                                }
                            } else {
                                this.nextTrackStartMillis = Long.valueOf(input.readInt64());
                            }
                        }
                    }
                }

                /* loaded from: classes2.dex */
                public static final class Context extends ExtendableMessageNano<Context> {
                    public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AudioAdSessionLatency.Context.AndroidMusicPlaybackMode androidMusicPlaybackMode;

                    public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult;






                    public int cachedSize;




                    public Context() {
                        this.cachedSize = -1;
                    }

                    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                        PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult = this.renderResult;
                        if (renderResult != null && renderResult != null) {
                            output.writeInt32(1, renderResult.getNumber());
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AudioAdSessionLatency.Context.AndroidMusicPlaybackMode androidMusicPlaybackMode = this.androidMusicPlaybackMode;
                        if (androidMusicPlaybackMode != null && androidMusicPlaybackMode != null) {
                            output.writeInt32(2, androidMusicPlaybackMode.getNumber());
                        }
                        super.writeTo(output);
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                    public int computeSerializedSize() {
                        int computeSerializedSize = super.computeSerializedSize();
                        PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult = this.renderResult;
                        if (renderResult != null && renderResult != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, renderResult.getNumber());
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AudioAdSessionLatency.Context.AndroidMusicPlaybackMode androidMusicPlaybackMode = this.androidMusicPlaybackMode;
                        if (androidMusicPlaybackMode != null && androidMusicPlaybackMode != null) {
                            return computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, androidMusicPlaybackMode.getNumber());
                        }
                        return computeSerializedSize;
                    }

                    @Override // com.google.protobuf.nano.MessageNano
                    public Context mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        while (true) {
                            int readTag = input.readTag();
                            if (readTag == 0) {
                                return this;
                            }
                            if (readTag == 8) {
                                int position = input.getPosition();
                                int readInt32 = input.readInt32();
                                switch (readInt32) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                        this.renderResult = PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.forNumber(readInt32);
                                        continue;
                                    default:
                                        input.rewindToPosition(position);
                                        storeUnknownField(input, readTag);
                                        continue;
                                }
                            } else if (readTag != 16) {
                                if (!super.storeUnknownField(input, readTag)) {
                                    return this;
                                }
                            } else {
                                int position2 = input.getPosition();
                                int readInt322 = input.readInt32();
                                if (readInt322 == 0 || readInt322 == 1 || readInt322 == 2) {
                                    this.androidMusicPlaybackMode = PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AudioAdSessionLatency.Context.AndroidMusicPlaybackMode.forNumber(readInt322);
                                } else {
                                    input.rewindToPosition(position2);
                                    storeUnknownField(input, readTag);
                                }
                            }
                        }
                    }
                    /* Phase01: decompiler dropped enum; rebuilt from dex */
                    public enum AndroidMusicPlaybackMode {
                        V1(0),
                        V2_EXO_PLAYER_CONTROLLER(1),
                        V2_MEDIA_PLAYER_CONTROLLER(2);
                        private final int value;

                        AndroidMusicPlaybackMode(int value) {
                            this.value = value;
                        }

                        public int getNumber() {
                            return this.value;
                        }

                        public static AndroidMusicPlaybackMode forNumber(int number) {
                            for (AndroidMusicPlaybackMode e : values()) {
                                if (e.getNumber() == number) {
                                    return e;
                                }
                            }
                            return null;
                        }
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class Builder extends ExtendableMessageNano<Builder> {
                        public Builder clear() {
                            return this;
                        }
                        @Override
                        public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }

                public AudioAdSessionLatency() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    Timestamps timestamps = this.timestamps;
                    if (timestamps != null) {
                        output.writeMessage(1, timestamps);
                    }
                    Context context = this.context;
                    if (context != null) {
                        output.writeMessage(2, context);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    Timestamps timestamps = this.timestamps;
                    if (timestamps != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, timestamps);
                    }
                    Context context = this.context;
                    if (context != null) {
                        return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, context);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public AudioAdSessionLatency mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 10) {
                            if (this.timestamps == null) {
                                this.timestamps = new Timestamps();
                            }
                            input.readMessage(this.timestamps);
                        } else if (readTag != 18) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            if (this.context == null) {
                                this.context = new Context();
                            }
                            input.readMessage(this.context);
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class ContextOrBuilder extends ExtendableMessageNano<ContextOrBuilder> {
                    public ContextOrBuilder clear() {
                        return this;
                    }
                    @Override
                    public ContextOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }

            public LatencyEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType latencyEventType = this.latencyEventType;
                if (latencyEventType != null && latencyEventType != null) {
                    output.writeInt32(1, latencyEventType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency = this.androidListenNowLauncherStartupLatency;
                if (androidListenNowLauncherStartupLatency != null) {
                    output.writeMessageLite(2, androidListenNowLauncherStartupLatency);
                }
                AudioAdSessionLatency audioAdSessionLatency = this.audioAdSessionLatency;
                if (audioAdSessionLatency != null) {
                    output.writeMessage(3, audioAdSessionLatency);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency = this.androidAdaptiveHomeLauncherStartupLatency;
                if (androidAdaptiveHomeLauncherStartupLatency != null) {
                    output.writeMessageLite(4, androidAdaptiveHomeLauncherStartupLatency);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency webAppStartLatency = this.webAppStartLatency;
                if (webAppStartLatency != null) {
                    output.writeMessageLite(5, webAppStartLatency);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType latencyEventType = this.latencyEventType;
                if (latencyEventType != null && latencyEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, latencyEventType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency = this.androidListenNowLauncherStartupLatency;
                if (androidListenNowLauncherStartupLatency != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(2, androidListenNowLauncherStartupLatency);
                }
                AudioAdSessionLatency audioAdSessionLatency = this.audioAdSessionLatency;
                if (audioAdSessionLatency != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, audioAdSessionLatency);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency = this.androidAdaptiveHomeLauncherStartupLatency;
                if (androidAdaptiveHomeLauncherStartupLatency != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(4, androidAdaptiveHomeLauncherStartupLatency);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency webAppStartLatency = this.webAppStartLatency;
                if (webAppStartLatency != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(5, webAppStartLatency);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public LatencyEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 8) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4) {
                            this.latencyEventType = PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 18) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency = (PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency2 = this.androidListenNowLauncherStartupLatency;
                        if (androidListenNowLauncherStartupLatency2 != null) {
                            androidListenNowLauncherStartupLatency = androidListenNowLauncherStartupLatency2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency.Builder) androidListenNowLauncherStartupLatency).build();
                        }
                        this.androidListenNowLauncherStartupLatency = androidListenNowLauncherStartupLatency;
                    } else if (readTag == 26) {
                        if (this.audioAdSessionLatency == null) {
                            this.audioAdSessionLatency = new AudioAdSessionLatency();
                        }
                        input.readMessage(this.audioAdSessionLatency);
                    } else if (readTag == 34) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency = (PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency2 = this.androidAdaptiveHomeLauncherStartupLatency;
                        if (androidAdaptiveHomeLauncherStartupLatency2 != null) {
                            androidAdaptiveHomeLauncherStartupLatency = androidAdaptiveHomeLauncherStartupLatency2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency.Builder) androidAdaptiveHomeLauncherStartupLatency).build();
                        }
                        this.androidAdaptiveHomeLauncherStartupLatency = androidAdaptiveHomeLauncherStartupLatency;
                    } else if (readTag != 42) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency webAppStartLatency = (PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency webAppStartLatency2 = this.webAppStartLatency;
                        if (webAppStartLatency2 != null) {
                            webAppStartLatency = webAppStartLatency2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency.Builder) webAppStartLatency).build();
                        }
                        this.webAppStartLatency = webAppStartLatency;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum LatencyEventType {
                ANDROID_ADAPTIVE_HOME_LAUNCHER_STARTUP(0),
                ANDROID_LISTEN_NOW_LAUNCHER_STARTUP(1),
                AUDIO_AD_SESSION(2),
                UNKNOWN_LATENCY_EVENT_TYPE(3),
                WEB_APP_START(4);
                private final int value;

                LatencyEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static LatencyEventType forNumber(int number) {
                    for (LatencyEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class AndroidAdaptiveHomeLauncherStartupLatencyOrBuilder extends ExtendableMessageNano<AndroidAdaptiveHomeLauncherStartupLatencyOrBuilder> {
                public AndroidAdaptiveHomeLauncherStartupLatencyOrBuilder clear() {
                    return this;
                }
                @Override
                public AndroidAdaptiveHomeLauncherStartupLatencyOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class AndroidListenNowLauncherStartupLatencyOrBuilder extends ExtendableMessageNano<AndroidListenNowLauncherStartupLatencyOrBuilder> {
                public AndroidListenNowLauncherStartupLatencyOrBuilder clear() {
                    return this;
                }
                @Override
                public AndroidListenNowLauncherStartupLatencyOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class AudioAdSessionLatencyOrBuilder extends ExtendableMessageNano<AudioAdSessionLatencyOrBuilder> {
                public AudioAdSessionLatencyOrBuilder clear() {
                    return this;
                }
                @Override
                public AudioAdSessionLatencyOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class WebAppStartLatencyOrBuilder extends ExtendableMessageNano<WebAppStartLatencyOrBuilder> {
                public WebAppStartLatencyOrBuilder clear() {
                    return this;
                }
                @Override
                public WebAppStartLatencyOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class AndroidAdaptiveHomeLauncherStartupLatency extends ExtendableMessageNano<AndroidAdaptiveHomeLauncherStartupLatency> {
                public AndroidAdaptiveHomeLauncherStartupLatency clear() {
                    return this;
                }
                @Override
                public AndroidAdaptiveHomeLauncherStartupLatency mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class TimestampsOrBuilder extends ExtendableMessageNano<TimestampsOrBuilder> {
                    public TimestampsOrBuilder clear() {
                        return this;
                    }
                    @Override
                    public TimestampsOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Timestamps extends ExtendableMessageNano<Timestamps> {
                    public Timestamps clear() {
                        return this;
                    }
                    @Override
                    public Timestamps mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class Builder extends ExtendableMessageNano<Builder> {
                        public Builder clear() {
                            return this;
                        }
                        @Override
                        public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class AndroidListenNowLauncherStartupLatency extends ExtendableMessageNano<AndroidListenNowLauncherStartupLatency> {
                public AndroidListenNowLauncherStartupLatency clear() {
                    return this;
                }
                @Override
                public AndroidListenNowLauncherStartupLatency mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class TimestampsOrBuilder extends ExtendableMessageNano<TimestampsOrBuilder> {
                    public TimestampsOrBuilder clear() {
                        return this;
                    }
                    @Override
                    public TimestampsOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Timestamps extends ExtendableMessageNano<Timestamps> {
                    public Timestamps clear() {
                        return this;
                    }
                    @Override
                    public Timestamps mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class Builder extends ExtendableMessageNano<Builder> {
                        public Builder clear() {
                            return this;
                        }
                        @Override
                        public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class WebAppStartLatency extends ExtendableMessageNano<WebAppStartLatency> {
                public WebAppStartLatency clear() {
                    return this;
                }
                @Override
                public WebAppStartLatency mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class InnerjamEventInfo extends ExtendableMessageNano<InnerjamEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType innerjamEventType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback internalFeedback;

            public int cachedSize;







            public String innerjamPageSessionId = null;
            public String logToken = null;
            public String distilledContextToken = null;

            public InnerjamEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType innerjamEventType = this.innerjamEventType;
                if (innerjamEventType != null && innerjamEventType != null) {
                    output.writeInt32(1, innerjamEventType.getNumber());
                }
                String str = this.innerjamPageSessionId;
                if (str != null) {
                    output.writeString(2, str);
                }
                String str2 = this.logToken;
                if (str2 != null) {
                    output.writeString(3, str2);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback internalFeedback = this.internalFeedback;
                if (internalFeedback != null) {
                    output.writeMessageLite(4, internalFeedback);
                }
                String str3 = this.distilledContextToken;
                if (str3 != null) {
                    output.writeString(5, str3);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType innerjamEventType = this.innerjamEventType;
                if (innerjamEventType != null && innerjamEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, innerjamEventType.getNumber());
                }
                String str = this.innerjamPageSessionId;
                if (str != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, str);
                }
                String str2 = this.logToken;
                if (str2 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, str2);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback internalFeedback = this.internalFeedback;
                if (internalFeedback != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(4, internalFeedback);
                }
                String str3 = this.distilledContextToken;
                if (str3 != null) {
                    return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(5, str3);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public InnerjamEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 8) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4) {
                            this.innerjamEventType = PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 18) {
                        this.innerjamPageSessionId = input.readString();
                    } else if (readTag == 26) {
                        this.logToken = input.readString();
                    } else if (readTag == 34) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback internalFeedback = (PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback internalFeedback2 = this.internalFeedback;
                        if (internalFeedback2 != null) {
                            internalFeedback = internalFeedback2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback.Builder) internalFeedback).build();
                        }
                        this.internalFeedback = internalFeedback;
                    } else if (readTag != 42) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        this.distilledContextToken = input.readString();
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum InnerjamEventType {
                INNERJAM_CLICK(0),
                INNERJAM_DISMISS(1),
                INNERJAM_IMPRESSION(2),
                INTERNAL_FEEDBACK(3),
                UNKNOWN_INNERJAM_EVENT_TYPE(4);
                private final int value;

                InnerjamEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static InnerjamEventType forNumber(int number) {
                    for (InnerjamEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class InternalFeedbackOrBuilder extends ExtendableMessageNano<InternalFeedbackOrBuilder> {
                public InternalFeedbackOrBuilder clear() {
                    return this;
                }
                @Override
                public InternalFeedbackOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class InternalFeedback extends ExtendableMessageNano<InternalFeedback> {
                public InternalFeedback clear() {
                    return this;
                }
                @Override
                public InternalFeedback mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class SyncEventInfo extends ExtendableMessageNano<SyncEventInfo> {

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType syncType;

            public int cachedSize;





            public Boolean onePushEnabled = null;
            public PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[0];

            public SyncEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType syncType = this.syncType;
                if (syncType != null && syncType != null) {
                    output.writeInt32(1, syncType.getNumber());
                }
                Boolean bool = this.onePushEnabled;
                if (bool != null) {
                    output.writeBool(2, bool.booleanValue());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr = this.feedSyncInfo;
                if (feedSyncInfoArr != null && feedSyncInfoArr.length > 0) {
                    int i = 0;
                    while (true) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr2 = this.feedSyncInfo;
                        if (i >= feedSyncInfoArr2.length) {
                            break;
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo feedSyncInfo = feedSyncInfoArr2[i];
                        if (feedSyncInfo != null) {
                            output.writeMessageLite(3, feedSyncInfo);
                        }
                        i++;
                    }
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType syncType = this.syncType;
                if (syncType != null && syncType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, syncType.getNumber());
                }
                Boolean bool = this.onePushEnabled;
                if (bool != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(2, bool.booleanValue());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr = this.feedSyncInfo;
                if (feedSyncInfoArr != null && feedSyncInfoArr.length > 0) {
                    int i = 0;
                    while (true) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr2 = this.feedSyncInfo;
                        if (i >= feedSyncInfoArr2.length) {
                            break;
                        }
                        PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo feedSyncInfo = feedSyncInfoArr2[i];
                        if (feedSyncInfo != null) {
                            computeSerializedSize += CodedOutputStream.computeMessageSize(3, feedSyncInfo);
                        }
                        i++;
                    }
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public SyncEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 8) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4) {
                            this.syncType = PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 16) {
                        this.onePushEnabled = Boolean.valueOf(input.readBool());
                    } else if (readTag != 26) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 26);
                        PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr = this.feedSyncInfo;
                        int length = feedSyncInfoArr == null ? 0 : feedSyncInfoArr.length;
                        int i = repeatedFieldArrayLength + length;
                        PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr2 = new PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[i];
                        if (length != 0) {
                            System.arraycopy(this.feedSyncInfo, 0, feedSyncInfoArr2, 0, length);
                        }
                        Parser<PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo> parser = PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo.parser();
                        while (length < i - 1) {
                            feedSyncInfoArr2[length] = (PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo) input.readMessageLite(parser);
                            input.readTag();
                            length++;
                        }
                        feedSyncInfoArr2[length] = (PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo) input.readMessageLite(parser);
                        this.feedSyncInfo = feedSyncInfoArr2;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class FeedSyncInfo extends ExtendableMessageNano<FeedSyncInfo> {
                public FeedSyncInfo clear() {
                    return this;
                }

                @Override
                public FeedSyncInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum Feed {
                    BLACKLIST_ITEMS(0),
                    CLOUD_QUEUE_UPDATE(1),
                    CONFIG(2),
                    PLAYLISTS(3),
                    PLAYLIST_ENTRIES(4),
                    PLAYLIST_SOUND_SEARCH(5),
                    PODCAST_EPISODE(6),
                    PODCAST_SERIES(7),
                    RADIO_STATIONS(8),
                    TRACKS(9),
                    UNKNOWN_FEED(10);
                    private final int value;

                    Feed(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static Feed forNumber(int number) {
                        for (Feed e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class FeedVerifier extends ExtendableMessageNano<FeedVerifier> {
                        public FeedVerifier clear() {
                            return this;
                        }
                        @Override
                        public FeedVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum SyncType {
                APP_START(0),
                SCHEDULED_FULL_SYNC(1),
                SYNC_TICKLE_INITIATED(2),
                UNKNOWN_SYNC_TYPE(3),
                USER_INITIATED_FULL_SYNC(4);
                private final int value;

                SyncType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static SyncType forNumber(int number) {
                    for (SyncType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class FeedSyncInfoOrBuilder extends ExtendableMessageNano<FeedSyncInfoOrBuilder> {
                public FeedSyncInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public FeedSyncInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class AndroidGpmApiUseInfo extends ExtendableMessageNano<AndroidGpmApiUseInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType androidGpmApiUseType;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo callingPackageInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo contentProviderEventInfo;

            public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo mediaSessionEventInfo;


            public int cachedSize;





            public MediaBrowserEventInfo mediaBrowserEventInfo = null;

            /* loaded from: classes2.dex */
            public static final class MediaBrowserEventInfo extends ExtendableMessageNano<MediaBrowserEventInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo browseTreeInfo;

                public com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType mediaBrowserEventType;


                public int cachedSize;




                public MediaBrowserEventInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType mediaBrowserEventType = this.mediaBrowserEventType;
                    if (mediaBrowserEventType != null && mediaBrowserEventType != null) {
                        output.writeInt32(1, mediaBrowserEventType.getNumber());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo browseTreeInfo = this.browseTreeInfo;
                    if (browseTreeInfo != null) {
                        output.writeMessageLite(2, browseTreeInfo);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType mediaBrowserEventType = this.mediaBrowserEventType;
                    if (mediaBrowserEventType != null && mediaBrowserEventType != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, mediaBrowserEventType.getNumber());
                    }
                    PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo browseTreeInfo = this.browseTreeInfo;
                    if (browseTreeInfo != null) {
                        return computeSerializedSize + CodedOutputStream.computeMessageSize(2, browseTreeInfo);
                    }
                    return computeSerializedSize;
                }

                @Override // com.google.protobuf.nano.MessageNano
                public MediaBrowserEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    while (true) {
                        int readTag = input.readTag();
                        if (readTag == 0) {
                            return this;
                        }
                        if (readTag == 8) {
                            int position = input.getPosition();
                            int readInt32 = input.readInt32();
                            if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                                this.mediaBrowserEventType = PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType.forNumber(readInt32);
                            } else {
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                            }
                        } else if (readTag != 18) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo browseTreeInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo.parser());
                            PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo browseTreeInfo2 = this.browseTreeInfo;
                            if (browseTreeInfo2 != null) {
                                browseTreeInfo = browseTreeInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo.Builder) browseTreeInfo).build();
                            }
                            this.browseTreeInfo = browseTreeInfo;
                        }
                    }
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum MediaBrowserEventType {
                    CONNECT(0),
                    GET_ROOT(1),
                    MEDIA_BROWSER_ACCESS_DENIED(2),
                    UNKNOWN_MEDIA_BROWSER_EVENT_TYPE(3);
                    private final int value;

                    MediaBrowserEventType(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static MediaBrowserEventType forNumber(int number) {
                        for (MediaBrowserEventType e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class BrowseTreeInfoOrBuilder extends ExtendableMessageNano<BrowseTreeInfoOrBuilder> {
                    public BrowseTreeInfoOrBuilder clear() {
                        return this;
                    }
                    @Override
                    public BrowseTreeInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class BrowseTreeInfo extends ExtendableMessageNano<BrowseTreeInfo> {
                    public BrowseTreeInfo clear() {
                        return this;
                    }
                    @Override
                    public BrowseTreeInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class Builder extends ExtendableMessageNano<Builder> {
                        public Builder clear() {
                            return this;
                        }
                        @Override
                        public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }

            public AndroidGpmApiUseInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType androidGpmApiUseType = this.androidGpmApiUseType;
                if (androidGpmApiUseType != null && androidGpmApiUseType != null) {
                    output.writeInt32(1, androidGpmApiUseType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo callingPackageInfo = this.callingPackageInfo;
                if (callingPackageInfo != null) {
                    output.writeMessageLite(2, callingPackageInfo);
                }
                MediaBrowserEventInfo mediaBrowserEventInfo = this.mediaBrowserEventInfo;
                if (mediaBrowserEventInfo != null) {
                    output.writeMessage(3, mediaBrowserEventInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo mediaSessionEventInfo = this.mediaSessionEventInfo;
                if (mediaSessionEventInfo != null) {
                    output.writeMessageLite(4, mediaSessionEventInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo contentProviderEventInfo = this.contentProviderEventInfo;
                if (contentProviderEventInfo != null) {
                    output.writeMessageLite(5, contentProviderEventInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType androidGpmApiUseType = this.androidGpmApiUseType;
                if (androidGpmApiUseType != null && androidGpmApiUseType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, androidGpmApiUseType.getNumber());
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo callingPackageInfo = this.callingPackageInfo;
                if (callingPackageInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(2, callingPackageInfo);
                }
                MediaBrowserEventInfo mediaBrowserEventInfo = this.mediaBrowserEventInfo;
                if (mediaBrowserEventInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, mediaBrowserEventInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo mediaSessionEventInfo = this.mediaSessionEventInfo;
                if (mediaSessionEventInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(4, mediaSessionEventInfo);
                }
                PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo contentProviderEventInfo = this.contentProviderEventInfo;
                if (contentProviderEventInfo != null) {
                    return computeSerializedSize + CodedOutputStream.computeMessageSize(5, contentProviderEventInfo);
                }
                return computeSerializedSize;
            }

            @Override // com.google.protobuf.nano.MessageNano
            public AndroidGpmApiUseInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                while (true) {
                    int readTag = input.readTag();
                    if (readTag == 0) {
                        return this;
                    }
                    if (readTag == 8) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                            this.androidGpmApiUseType = PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 18) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo callingPackageInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo callingPackageInfo2 = this.callingPackageInfo;
                        if (callingPackageInfo2 != null) {
                            callingPackageInfo = callingPackageInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.Builder) callingPackageInfo).build();
                        }
                        this.callingPackageInfo = callingPackageInfo;
                    } else if (readTag == 26) {
                        if (this.mediaBrowserEventInfo == null) {
                            this.mediaBrowserEventInfo = new MediaBrowserEventInfo();
                        }
                        input.readMessage(this.mediaBrowserEventInfo);
                    } else if (readTag == 34) {
                        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo mediaSessionEventInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo mediaSessionEventInfo2 = this.mediaSessionEventInfo;
                        if (mediaSessionEventInfo2 != null) {
                            mediaSessionEventInfo = mediaSessionEventInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.Builder) mediaSessionEventInfo).build();
                        }
                        this.mediaSessionEventInfo = mediaSessionEventInfo;
                    } else if (readTag != 42) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo contentProviderEventInfo = (PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo) input.readMessageLite(PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.parser());
                        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo contentProviderEventInfo2 = this.contentProviderEventInfo;
                        if (contentProviderEventInfo2 != null) {
                            contentProviderEventInfo = contentProviderEventInfo2.toBuilder().mergeFrom((PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.Builder) contentProviderEventInfo).build();
                        }
                        this.contentProviderEventInfo = contentProviderEventInfo;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class CallingPackageInfo extends ExtendableMessageNano<CallingPackageInfo> {
                public CallingPackageInfo clear() {
                    return this;
                }

                @Override
                public CallingPackageInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum CallingPackageId {
                    ANDROID_AUTO(0),
                    ANDROID_AUTO_EMBEDDED(1),
                    ANDROID_AUTO_MEDIA_SIMULATOR(2),
                    ANDROID_AUTO_TEAMFOOD(3),
                    ANDROID_WEAR(4),
                    BLUETOOTH(5),
                    GOOGLE_HOME(6),
                    GPM(7),
                    GPM_EXPERIMENTAL(8),
                    GSA(9),
                    MUSIX_MATCH(10),
                    RUNTASTIC(11),
                    RUNTASTIC_PRO_APP(12),
                    SAMSUNG_CAR_MODE(13),
                    SAMSUNG_S_HEALTH(14),
                    SAMSUNG_S_VOICE(15),
                    UNKNOWN_CALLING_PACKAGE(16);
                    private final int value;

                    CallingPackageId(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static CallingPackageId forNumber(int number) {
                        for (CallingPackageId e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class CallingPackageIdVerifier extends ExtendableMessageNano<CallingPackageIdVerifier> {
                        public CallingPackageIdVerifier clear() {
                            return this;
                        }
                        @Override
                        public CallingPackageIdVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
                }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum AndroidGpmApiUseType {
                CONTENT_PROVIDER(0),
                MEDIA_BROWSER(1),
                MEDIA_SESSION(2),
                UNKNOWN_ANDROID_GPM_API_USE_TYPE(3);
                private final int value;

                AndroidGpmApiUseType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static AndroidGpmApiUseType forNumber(int number) {
                    for (AndroidGpmApiUseType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class CallingPackageInfoOrBuilder extends ExtendableMessageNano<CallingPackageInfoOrBuilder> {
                public CallingPackageInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public CallingPackageInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class ContentProviderEventInfoOrBuilder extends ExtendableMessageNano<ContentProviderEventInfoOrBuilder> {
                public ContentProviderEventInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public ContentProviderEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class MediaBrowserEventInfoOrBuilder extends ExtendableMessageNano<MediaBrowserEventInfoOrBuilder> {
                public MediaBrowserEventInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public MediaBrowserEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class MediaSessionEventInfoOrBuilder extends ExtendableMessageNano<MediaSessionEventInfoOrBuilder> {
                public MediaSessionEventInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public MediaSessionEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class ContentProviderEventInfo extends ExtendableMessageNano<ContentProviderEventInfo> {
                public ContentProviderEventInfo clear() {
                    return this;
                }
                @Override
                public ContentProviderEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum ContentProviderEventType {
                    GET_ACCOUNTS(0),
                    GET_PREFERENCES(1),
                    SET_ACCOUNT(2),
                    SET_PREFERENCES(3),
                    UNKNOWN(4),
                    WHITELIST_ACCESS_DENIED(5);
                    private final int value;

                    ContentProviderEventType(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static ContentProviderEventType forNumber(int number) {
                        for (ContentProviderEventType e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class ContentProviderEventTypeVerifier extends ExtendableMessageNano<ContentProviderEventTypeVerifier> {
                        public ContentProviderEventTypeVerifier clear() {
                            return this;
                        }
                        @Override
                        public ContentProviderEventTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class MediaSessionEventInfo extends ExtendableMessageNano<MediaSessionEventInfo> {
                public MediaSessionEventInfo clear() {
                    return this;
                }
                @Override
                public MediaSessionEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped enum; rebuilt from dex */
                public enum MediaSessionEventType {
                    DESELECT_FOR_DOWNLOAD(0),
                    MEDIA_SESSION_ACCESS_DENIED(1),
                    PLAY_FROM_MEDIA_ID(2),
                    PLAY_FROM_SEARCH(3),
                    PODCAST_BACK(4),
                    PODCAST_FWD(5),
                    SAMSUNG_AVRCP(6),
                    SELECT_FOR_DOWNLOAD(7),
                    START_RADIO(8),
                    THUMBS_DOWN(9),
                    THUMBS_UP(10),
                    TOGGLE_SHUFFLE(11),
                    UNKNOWN_CUSTOM_ACTION(12),
                    UNKNOWN_MEDIA_SESSION_EVENT_TYPE(13);
                    private final int value;

                    MediaSessionEventType(int value) {
                        this.value = value;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    public static MediaSessionEventType forNumber(int number) {
                        for (MediaSessionEventType e : values()) {
                            if (e.getNumber() == number) {
                                return e;
                            }
                        }
                        return null;
                    }
                    /* Phase01: decompiler dropped this nested proto message; structural stub */
                    public static final class MediaSessionEventTypeVerifier extends ExtendableMessageNano<MediaSessionEventTypeVerifier> {
                        public MediaSessionEventTypeVerifier clear() {
                            return this;
                        }
                        @Override
                        public MediaSessionEventTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                            return this;
                        }
                    }
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
        }
        /* Phase01: decompiler dropped enum; rebuilt from dex */
        public enum Section {
            BROWSE_STATIONS(0),
            EXPLORE(1),
            FAMILY_UPSELL(2),
            GIFT(3),
            INSTANT_MIXES(4),
            LISTEN_NOW(5),
            MY_LIBRARY(6),
            NEW_RELEASES(7),
            OFFER(8),
            PLAYLISTS(9),
            RADIO(10),
            RECENTS(11),
            SEARCH(12),
            SHOP(13),
            THRILLER(14),
            TOP_CHARTS(15),
            UNKNOWN_SECTION(16);
            private final int value;

            Section(int value) {
                this.value = value;
            }

            public int getNumber() {
                return this.value;
            }

            public static Section forNumber(int number) {
                for (Section e : values()) {
                    if (e.getNumber() == number) {
                        return e;
                    }
                }
                return null;
            }
        }
        /* Phase01: decompiler dropped enum; rebuilt from dex */
        public enum AudioPlayer {
            ANDROID(0),
            ANDROID_AAC_MEDIA_PLAYER(1),
            ANDROID_AUDIO_ADS_PLAYER(2),
            ANDROID_AUTO(3),
            ANDROID_EXO_PLAYER(4),
            ANDROID_MEDIA_PLAYER(5),
            ANDROID_WEAR(6),
            CAST_HTML5(7),
            CAST_MSE(8),
            CAST_PLAYER_HTML5(9),
            FLASH_LOCKER(10),
            FLASH_SUBSCRIPTION(11),
            HTML5_LOCKER(12),
            HTML5_SUBSCRIPTION(13),
            IOS(14),
            IOS_GPMAUDIOPLAYER(15),
            MSE(16),
            ROKU(17),
            SONOS_CLOUD_QUEUE(18),
            SONOS_NATIVE(19),
            TYLIUM_MSE(20),
            UNKNOWN_AUDIO_PLAYER(21),
            WEB_CAST(22),
            WEB_CAST_V2(23);
            private final int value;

            AudioPlayer(int value) {
                this.value = value;
            }

            public int getNumber() {
                return this.value;
            }

            public static AudioPlayer forNumber(int number) {
                for (AudioPlayer e : values()) {
                    if (e.getNumber() == number) {
                        return e;
                    }
                }
                return null;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class DownloadEventInfo extends ExtendableMessageNano<DownloadEventInfo> {
            public DownloadEventInfo clear() {
                return this;
            }

            @Override
            public DownloadEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum DownloadContentType {
                ART(0),
                TRACK(1),
                UNKNOWN_CONTENT_TYPE(2);
                private final int value;

                DownloadContentType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static DownloadContentType forNumber(int number) {
                    for (DownloadContentType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class DownloadContentTypeVerifier extends ExtendableMessageNano<DownloadContentTypeVerifier> {
                    public DownloadContentTypeVerifier clear() {
                        return this;
                    }
                    @Override
                    public DownloadContentTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum DownloadEventType {
                DOWNLOAD_FINISHED(0),
                DOWNLOAD_SUCCEEDED(1),
                FINAL_STREAMING_HOST(2),
                FIRST_BUFFER_RECEIVED(3),
                HTTP_ERROR(4),
                HTTP_REQUEST(5),
                HTTP_RESPONSE(6),
                IO_EXCEPTION(7),
                SERVICE_UNAVAILABLE(8),
                UNKNOWN_EVENT_TYPE(9);
                private final int value;

                DownloadEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static DownloadEventType forNumber(int number) {
                    for (DownloadEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class DownloadEventTypeVerifier extends ExtendableMessageNano<DownloadEventTypeVerifier> {
                    public DownloadEventTypeVerifier clear() {
                        return this;
                    }
                    @Override
                    public DownloadEventTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum DownloadOwnerType {
                AUTO_CACHE(0),
                BACKGROUND_DOWNLOAD(1),
                KEEP_ON(2),
                MPLAYBACK(3),
                UNKNOWN_DOWNLOAD_OWNER_TYPE(4);
                private final int value;

                DownloadOwnerType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static DownloadOwnerType forNumber(int number) {
                    for (DownloadOwnerType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class DownloadOwnerTypeVerifier extends ExtendableMessageNano<DownloadOwnerTypeVerifier> {
                    public DownloadOwnerTypeVerifier clear() {
                        return this;
                    }
                    @Override
                    public DownloadOwnerTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class DownloadPacketLatencyInfoOrBuilder extends ExtendableMessageNano<DownloadPacketLatencyInfoOrBuilder> {
                public DownloadPacketLatencyInfoOrBuilder clear() {
                    return this;
                }
                @Override
                public DownloadPacketLatencyInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum NetworkSubtype {
                CDMA(0),
                EDGE(1),
                EHRPD(2),
                EVDO_0(3),
                EVDO_A(4),
                EVDO_B(5),
                GPRS(6),
                HSDPA(7),
                HSPA(8),
                HSPAP(9),
                HSUPA(10),
                IDEN(11),
                LTE(12),
                RTT(13),
                UMTS(14),
                UNKNOWN_NETWORK_SUBTYPE(15);
                private final int value;

                NetworkSubtype(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static NetworkSubtype forNumber(int number) {
                    for (NetworkSubtype e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class NetworkSubtypeVerifier extends ExtendableMessageNano<NetworkSubtypeVerifier> {
                    public NetworkSubtypeVerifier clear() {
                        return this;
                    }
                    @Override
                    public NetworkSubtypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum NetworkType {
                BLUETOOTH(0),
                DUMMY(1),
                ETHERNET(2),
                MOBILE(3),
                MOBILE_DUN(4),
                MOBILE_HIPRI(5),
                MOBILE_MMS(6),
                MOBILE_SUPL(7),
                UNKNOWN_NETWORK_TYPE(8),
                WIFI(9),
                WIMAX(10);
                private final int value;

                NetworkType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static NetworkType forNumber(int number) {
                    for (NetworkType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class NetworkTypeVerifier extends ExtendableMessageNano<NetworkTypeVerifier> {
                    public NetworkTypeVerifier clear() {
                        return this;
                    }
                    @Override
                    public NetworkTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class DownloadPacketLatencyInfo extends ExtendableMessageNano<DownloadPacketLatencyInfo> {
                public DownloadPacketLatencyInfo clear() {
                    return this;
                }
                @Override
                public DownloadPacketLatencyInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class Builder extends ExtendableMessageNano<Builder> {
                    public Builder clear() {
                        return this;
                    }
                    @Override
                    public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            }
        /* Phase01: decompiler dropped enum; rebuilt from dex */
        public enum SignupFlowEntryPoint {
            FROM_DRAWER(0),
            FROM_LINK(1),
            FROM_LISTEN_NOW(2),
            FROM_SETTINGS(3),
            NEW_USER(4),
            UNKNOWN_SIGNUP_FLOW_ENTRY_POINT(5),
            UPSELL_AUDIO_AD_COMPANION(6),
            UPSELL_CHARTS(7),
            UPSELL_DIALOG(8),
            UPSELL_DOWNLOAD(9),
            UPSELL_DRAWER(10),
            UPSELL_DRAWER_DOWNLOAD(11),
            UPSELL_DRX_AUDIO_ADS(12),
            UPSELL_EMPTY_STATE(13),
            UPSELL_HOME_BANNER(14),
            UPSELL_LISTEN_NOW(15),
            UPSELL_NEW_RELEASES(16),
            UPSELL_NOW_PLAYING(17),
            UPSELL_PREROLL_VIDEO(18),
            UPSELL_PREVIOUS_SONG(19),
            UPSELL_SEARCH(20),
            UPSELL_SEARCH_RESULT(21),
            UPSELL_SETTINGS(22),
            UPSELL_SIGNED_OUT(23),
            UPSELL_SKIP_LIMIT(24),
            UPSELL_SKIP_LIMIT_1LEFT(25),
            UPSELL_SKIP_LIMIT_2LEFT(26),
            UPSELL_SONG_AUDIO_ADS(27),
            UPSELL_THUMBS_UP(28),
            UPSELL_TOP_CHARTS_ICING_REFERRAL(29);
            private final int value;

            SignupFlowEntryPoint(int value) {
                this.value = value;
            }

            public int getNumber() {
                return this.value;
            }

            public static SignupFlowEntryPoint forNumber(int number) {
                for (SignupFlowEntryPoint e : values()) {
                    if (e.getNumber() == number) {
                        return e;
                    }
                }
                return null;
            }
        }
            public static final class SignupFlowEntryPointVerifier extends ExtendableMessageNano<SignupFlowEntryPointVerifier> {
                public SignupFlowEntryPointVerifier clear() {
                    return this;
                }
                @Override
                public SignupFlowEntryPointVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        /* Phase01: decompiler dropped enum; rebuilt from dex */
        public enum Storage {
            CACHED(0),
            PINNED(1),
            SIDE_LOADED(2),
            STREAMED(3),
            UNKNOWN_STORAGE(4);
            private final int value;

            Storage(int value) {
                this.value = value;
            }

            public int getNumber() {
                return this.value;
            }

            public static Storage forNumber(int number) {
                for (Storage e : values()) {
                    if (e.getNumber() == number) {
                        return e;
                    }
                }
                return null;
            }
        }
            public static final class StorageVerifier extends ExtendableMessageNano<StorageVerifier> {
                public StorageVerifier clear() {
                    return this;
                }
                @Override
                public StorageVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        /* Phase01: decompiler dropped enum; rebuilt from dex */
        public enum Reason {
            HAVENT_HEARD_THIS_IN_A_WHILE(0),
            PROMO(1),
            RECENTLY_ADDED_TO_LIBRARY(2),
            RECENTLY_PLAYED(3),
            RECENTLY_PURCHASED(4),
            RECOMMENDED_FOR_YOU(5),
            SUGGESTED_NEW_RELEASE(6),
            UNKNOWN_REASON(7),
            YOUTUBE(8);
            private final int value;

            Reason(int value) {
                this.value = value;
            }

            public int getNumber() {
                return this.value;
            }

            public static Reason forNumber(int number) {
                for (Reason e : values()) {
                    if (e.getNumber() == number) {
                        return e;
                    }
                }
                return null;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class DetailPageInfo extends ExtendableMessageNano<DetailPageInfo> {
            public DetailPageInfo clear() {
                return this;
            }

            @Override
            public DetailPageInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class DisplayAdEventInfo extends ExtendableMessageNano<DisplayAdEventInfo> {
            public DisplayAdEventInfo clear() {
                return this;
            }

            @Override
            public DisplayAdEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum ErrorCode {
                ERROR_CODE_INTERNAL_ERROR(0),
                ERROR_CODE_INVALID_REQUEST(1),
                ERROR_CODE_NETWORK_ERROR(2),
                ERROR_CODE_NO_FILL(3),
                NO_ERROR_CODE(4),
                UNKNOWN_ERROR_CODE(5);
                private final int value;

                ErrorCode(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static ErrorCode forNumber(int number) {
                    for (ErrorCode e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class ErrorCodeVerifier extends ExtendableMessageNano<ErrorCodeVerifier> {
                    public ErrorCodeVerifier clear() {
                        return this;
                    }
                    @Override
                    public ErrorCodeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum Size {
                BANNER(0),
                FULL_BANNER(1),
                LEADERBOARD(2),
                MEDIUM_RECTANGLE(3),
                UNKNOWN_SIZE(4);
                private final int value;

                Size(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static Size forNumber(int number) {
                    for (Size e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class SizeVerifier extends ExtendableMessageNano<SizeVerifier> {
                    public SizeVerifier clear() {
                        return this;
                    }
                    @Override
                    public SizeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            }
        /* Phase01: decompiler dropped enum; rebuilt from dex */
        public enum RenderResult {
            AD_NOT_READY(0),
            FAIL_TO_LOAD(1),
            IMA_SDK_INIT_FAILED(2),
            LOADED(3),
            LOAD_TIMEOUT(4),
            PLAYBACK_ERROR(5),
            PLAYBACK_INTERRUPTED(6),
            PLAYBACK_TIMEOUT(7),
            PLAYED(8),
            UNKNOWN_RENDER_RESULT(9),
            USER_ABORT(10);
            private final int value;

            RenderResult(int value) {
                this.value = value;
            }

            public int getNumber() {
                return this.value;
            }

            public static RenderResult forNumber(int number) {
                for (RenderResult e : values()) {
                    if (e.getNumber() == number) {
                        return e;
                    }
                }
                return null;
            }
        }
            public static final class RenderResultVerifier extends ExtendableMessageNano<RenderResultVerifier> {
                public RenderResultVerifier clear() {
                    return this;
                }
                @Override
                public RenderResultVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class AudioAdEventInfo extends ExtendableMessageNano<AudioAdEventInfo> {
            public AudioAdEventInfo clear() {
                return this;
            }

            @Override
            public AudioAdEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class Intent extends ExtendableMessageNano<Intent> {
            public Intent clear() {
                return this;
            }

            @Override
            public Intent mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum MediaFocus {
                ALBUM(0),
                ANYTHING(1),
                ARTIST(2),
                GENRE(3),
                PLAYLIST(4),
                TRACK(5),
                UNKNOWN(6);
                private final int value;

                MediaFocus(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static MediaFocus forNumber(int number) {
                    for (MediaFocus e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class MediaFocusVerifier extends ExtendableMessageNano<MediaFocusVerifier> {
                    public MediaFocusVerifier clear() {
                        return this;
                    }
                    @Override
                    public MediaFocusVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class MemorySnapshotInfo extends ExtendableMessageNano<MemorySnapshotInfo> {
            public MemorySnapshotInfo clear() {
                return this;
            }

            @Override
            public MemorySnapshotInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class RadioSeed extends ExtendableMessageNano<RadioSeed> {
            public RadioSeed clear() {
                return this;
            }

            @Override
            public RadioSeed mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class InnerjamRequestTriggerInfo extends ExtendableMessageNano<InnerjamRequestTriggerInfo> {
            public InnerjamRequestTriggerInfo clear() {
                return this;
            }

            @Override
            public InnerjamRequestTriggerInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum BypassReason {
                EXPIRED_DATA_ALLOWED(0),
                TRIGGER_THROTTLED(1),
                TTL_NOT_EXPIRED(2),
                UNKNOWN_BYPASS_REASON(3);
                private final int value;

                BypassReason(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static BypassReason forNumber(int number) {
                    for (BypassReason e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class BypassReasonVerifier extends ExtendableMessageNano<BypassReasonVerifier> {
                    public BypassReasonVerifier clear() {
                        return this;
                    }
                    @Override
                    public BypassReasonVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum TriggerResult {
                ERROR(0),
                NEW_CONTENT_RECEIVED(1),
                NO_NEW_CONTENT(2),
                TRIGGER_BYPASSED(3),
                UNKNOWN_RESULT(4);
                private final int value;

                TriggerResult(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static TriggerResult forNumber(int number) {
                    for (TriggerResult e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class TriggerResultVerifier extends ExtendableMessageNano<TriggerResultVerifier> {
                    public TriggerResultVerifier clear() {
                        return this;
                    }
                    @Override
                    public TriggerResultVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum TriggerType {
                AUTO_RELOAD_CONTENT_INVALIDATED(0),
                AUTO_RELOAD_EXPIRED_DATA_AUTOMATICALLY_REPLACED(1),
                AUTO_RELOAD_EXPIRED_DATA_DETECTED(2),
                CONTEXT_FENCE(3),
                INVALIDATION_TICKLE(4),
                IOS_BACKGROUND_FETCH(5),
                PAGE_VIEW(6),
                PERIODIC_POLL(7),
                PREFLIGHT_REQUEST(8),
                UNKNOWN_TRIGGER_TYPE(9),
                USER_CLICKED_SHOW_LATEST(10),
                USER_REFRESH(11);
                private final int value;

                TriggerType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static TriggerType forNumber(int number) {
                    for (TriggerType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class TriggerTypeVerifier extends ExtendableMessageNano<TriggerTypeVerifier> {
                    public TriggerTypeVerifier clear() {
                        return this;
                    }
                    @Override
                    public TriggerTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class VideoAdEventInfo extends ExtendableMessageNano<VideoAdEventInfo> {
            public VideoAdEventInfo clear() {
                return this;
            }

            @Override
            public VideoAdEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum ErrorCode {
                ADSLOT_NOT_VISIBLE(0),
                ADS_REQUEST_NETWORK_ERROR(1),
                API_ERROR(2),
                COMPANION_AD_LOADING_FAILED(3),
                COMPANION_REQUIRED_ERROR(4),
                CONTENT_PLAYHEAD_MISSING(5),
                FAILED_LOADING_AD(6),
                FAILED_TO_REQUEST_ADS(7),
                INTERNAL_ERROR(8),
                INVALID_ARGUMENTS(9),
                IOS_RUNTIME_TOO_OLD(10),
                NONLINEAR_DIMENSIONS_ERROR(11),
                NO_ERROR_CODE(12),
                OVERLAY_AD_LOADING_FAILED(13),
                OVERLAY_AD_PLAYING_FAILED(14),
                PLAYLIST_MALFORMED_RESPONSE(15),
                PLAYLIST_NO_CONTENT_TRACKING(16),
                REQUIRED_LISTENERS_NOT_ADDED(17),
                SYSTEM_ERROR_IMA_SDK_INIT_FAIL_ADBLOCK(18),
                SYSTEM_ERROR_IMA_SDK_INIT_FAIL_UNKNOWN_REASON(19),
                UNKNOWN_AD_RESPONSE(20),
                UNKNOWN_ERROR(21),
                UNKNOWN_ERROR_CODE(22),
                UNSUPPORTED_LOCALE(23),
                VAST_ASSET_NOT_FOUND(24),
                VAST_EMPTY_RESPONSE(25),
                VAST_INVALID_URL(26),
                VAST_LINEAR_ASSET_MISMATCH(27),
                VAST_LOAD_TIMEOUT(28),
                VAST_MALFORMED_RESPONSE(29),
                VAST_MEDIA_LOAD_TIMEOUT(30),
                VAST_NONLINEAR_ASSET_MISMATCH(31),
                VAST_NO_ADS_AFTER_WRAPPER(32),
                VAST_SCHEMA_VALIDATION_ERROR(33),
                VAST_TOO_MANY_REDIRECTS(34),
                VAST_TRAFFICKING_ERROR(35),
                VAST_UNEXPECTED_DURATION_ERROR(36),
                VAST_UNEXPECTED_LINEARITY(37),
                VAST_UNSUPPORTED_VERSION(38),
                VAST_WRAPPER_ERROR(39),
                VIDEO_ELEMENT_REQUIRED(40),
                VIDEO_ELEMENT_USED(41),
                VIDEO_PLAY_ERROR(42);
                private final int value;

                ErrorCode(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static ErrorCode forNumber(int number) {
                    for (ErrorCode e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class ErrorCodeVerifier extends ExtendableMessageNano<ErrorCodeVerifier> {
                    public ErrorCodeVerifier clear() {
                        return this;
                    }
                    @Override
                    public ErrorCodeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum Size {
                UNKNOWN_SIZE(0),
                VIDEO_400X300(1),
                VIDEO_640X480(2);
                private final int value;

                Size(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static Size forNumber(int number) {
                    for (Size e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class SizeVerifier extends ExtendableMessageNano<SizeVerifier> {
                    public SizeVerifier clear() {
                        return this;
                    }
                    @Override
                    public SizeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
            }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class TimingEventInfo extends ExtendableMessageNano<TimingEventInfo> {
            public TimingEventInfo clear() {
                return this;
            }
            @Override
            public TimingEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum EventType {
                AUDIO_START(0),
                CAST_RECEIVER_MPLAY_REQUEST(1),
                CAST_RECEIVER_PLAYING_OR_READY(2),
                CAST_SENDER_CONNECT(3),
                CAST_SENDER_GET_CAST_TOKEN(4),
                CAST_SENDER_GET_QUEUE(5),
                CAST_SENDER_LAUNCH_OR_JOIN_APP(6),
                CAST_SENDER_LOAD(7),
                CAST_SENDER_PLAY(8),
                CAST_SENDER_RECEIVER_JOIN_SESSION(9),
                CAST_SENDER_SELECT_ROUTE(10),
                CAST_SENDER_SET_QUEUE_LOCAL(11),
                CAST_SENDER_SET_QUEUE_REMOTE(12),
                CAST_SENDER_SET_QUEUE_TOTAL(13),
                PLAYER_REQUEST_PLAYBACK(14),
                SKYJAMFE_FONT_DOWNLOAD_VIA_FONT_LOADER(15),
                SKYJAMFE_FONT_DOWNLOAD_VIA_WINDOW_PERFORMANCE(16),
                SKYJAMFE_STATIC_ASSET_CSS_DOWNLOAD(17),
                SKYJAMFE_STATIC_ASSET_CSS_DOWNLOAD_SW(18),
                SKYJAMFE_STATIC_ASSET_JS_DOWNLOAD(19),
                SKYJAMFE_STATIC_ASSET_JS_DOWNLOAD_SW(20),
                UI_REQUEST_PLAYBACK(21),
                UNKNOWN_EVENT_TYPE(22),
                WEB_MSE_PLAY(23);
                private final int value;

                EventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static EventType forNumber(int number) {
                    for (EventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum TimingType {
                AFTER(0),
                BEFORE(1),
                LATENCY(2),
                UNKNOWN_TIMING_TYPE(3);
                private final int value;

                TimingType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static TimingType forNumber(int number) {
                    for (TimingType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class ActivityEventInfoOrBuilder extends ExtendableMessageNano<ActivityEventInfoOrBuilder> {
            public ActivityEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public ActivityEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped enum; rebuilt from dex */
        public enum AdUnitPlatform {
            DESKTOP(0),
            MOBILE(1),
            TABLET(2),
            UNKNOWN_AD_UNIT_PLATFORM(3);
            private final int value;

            AdUnitPlatform(int value) {
                this.value = value;
            }

            public int getNumber() {
                return this.value;
            }

            public static AdUnitPlatform forNumber(int number) {
                for (AdUnitPlatform e : values()) {
                    if (e.getNumber() == number) {
                        return e;
                    }
                }
                return null;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class AdUnitPlatformVerifier extends ExtendableMessageNano<AdUnitPlatformVerifier> {
                public AdUnitPlatformVerifier clear() {
                    return this;
                }
                @Override
                public AdUnitPlatformVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class AndroidDebugEventInfoOrBuilder extends ExtendableMessageNano<AndroidDebugEventInfoOrBuilder> {
            public AndroidDebugEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public AndroidDebugEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class AndroidGpmApiUseInfoOrBuilder extends ExtendableMessageNano<AndroidGpmApiUseInfoOrBuilder> {
            public AndroidGpmApiUseInfoOrBuilder clear() {
                return this;
            }
            @Override
            public AndroidGpmApiUseInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class AudioAdEventInfoOrBuilder extends ExtendableMessageNano<AudioAdEventInfoOrBuilder> {
            public AudioAdEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public AudioAdEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class CardOrBuilder extends ExtendableMessageNano<CardOrBuilder> {
            public CardOrBuilder clear() {
                return this;
            }
            @Override
            public CardOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class CastEventInfoOrBuilder extends ExtendableMessageNano<CastEventInfoOrBuilder> {
            public CastEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public CastEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class CastSenderEventInfoOrBuilder extends ExtendableMessageNano<CastSenderEventInfoOrBuilder> {
            public CastSenderEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public CastSenderEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class CastUserActionEventInfoOrBuilder extends ExtendableMessageNano<CastUserActionEventInfoOrBuilder> {
            public CastUserActionEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public CastUserActionEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class ContainerIdOrBuilder extends ExtendableMessageNano<ContainerIdOrBuilder> {
            public ContainerIdOrBuilder clear() {
                return this;
            }
            @Override
            public ContainerIdOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class ContainerOrBuilder extends ExtendableMessageNano<ContainerOrBuilder> {
            public ContainerOrBuilder clear() {
                return this;
            }
            @Override
            public ContainerOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped enum; rebuilt from dex */
        public enum Controller {
            ANDROID_AUTO_CONTROLLER(0),
            CHROME_EXTENSION(1),
            DEFAULT(2),
            IOS_CARPLAY(3),
            LOCKSCREEN(4),
            NOTIFICATION_SHADE(5),
            UNKNOWN_CONTROLLER(6),
            WIDGET(7);
            private final int value;

            Controller(int value) {
                this.value = value;
            }

            public int getNumber() {
                return this.value;
            }

            public static Controller forNumber(int number) {
                for (Controller e : values()) {
                    if (e.getNumber() == number) {
                        return e;
                    }
                }
                return null;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class DatabaseResetEventInfoOrBuilder extends ExtendableMessageNano<DatabaseResetEventInfoOrBuilder> {
            public DatabaseResetEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public DatabaseResetEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class DebugEventInfoOrBuilder extends ExtendableMessageNano<DebugEventInfoOrBuilder> {
            public DebugEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public DebugEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class DetailPageInfoOrBuilder extends ExtendableMessageNano<DetailPageInfoOrBuilder> {
            public DetailPageInfoOrBuilder clear() {
                return this;
            }
            @Override
            public DetailPageInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class DisplayAdEventInfoOrBuilder extends ExtendableMessageNano<DisplayAdEventInfoOrBuilder> {
            public DisplayAdEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public DisplayAdEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class DownloadEventInfoOrBuilder extends ExtendableMessageNano<DownloadEventInfoOrBuilder> {
            public DownloadEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public DownloadEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class GcmEventInfoOrBuilder extends ExtendableMessageNano<GcmEventInfoOrBuilder> {
            public GcmEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public GcmEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class GiftEventInfoOrBuilder extends ExtendableMessageNano<GiftEventInfoOrBuilder> {
            public GiftEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public GiftEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class InnerjamEventInfoOrBuilder extends ExtendableMessageNano<InnerjamEventInfoOrBuilder> {
            public InnerjamEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public InnerjamEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class InnerjamRequestTriggerInfoOrBuilder extends ExtendableMessageNano<InnerjamRequestTriggerInfoOrBuilder> {
            public InnerjamRequestTriggerInfoOrBuilder clear() {
                return this;
            }
            @Override
            public InnerjamRequestTriggerInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class IntentOrBuilder extends ExtendableMessageNano<IntentOrBuilder> {
            public IntentOrBuilder clear() {
                return this;
            }
            @Override
            public IntentOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class LatencyEventInfoOrBuilder extends ExtendableMessageNano<LatencyEventInfoOrBuilder> {
            public LatencyEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public LatencyEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class MediaStoreMismatchRecoveryEventInfoOrBuilder extends ExtendableMessageNano<MediaStoreMismatchRecoveryEventInfoOrBuilder> {
            public MediaStoreMismatchRecoveryEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public MediaStoreMismatchRecoveryEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class MemorySnapshotInfoOrBuilder extends ExtendableMessageNano<MemorySnapshotInfoOrBuilder> {
            public MemorySnapshotInfoOrBuilder clear() {
                return this;
            }
            @Override
            public MemorySnapshotInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class NavigationEventInfoOrBuilder extends ExtendableMessageNano<NavigationEventInfoOrBuilder> {
            public NavigationEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public NavigationEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class NotificationEventInfoOrBuilder extends ExtendableMessageNano<NotificationEventInfoOrBuilder> {
            public NotificationEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public NotificationEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class PinningEventInfoOrBuilder extends ExtendableMessageNano<PinningEventInfoOrBuilder> {
            public PinningEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public PinningEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class PlaybackLatencyEventInfoOrBuilder extends ExtendableMessageNano<PlaybackLatencyEventInfoOrBuilder> {
            public PlaybackLatencyEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public PlaybackLatencyEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class PlayerEventInfoOrBuilder extends ExtendableMessageNano<PlayerEventInfoOrBuilder> {
            public PlayerEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public PlayerEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class QueueEventInfoOrBuilder extends ExtendableMessageNano<QueueEventInfoOrBuilder> {
            public QueueEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public QueueEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class RadioSeedOrBuilder extends ExtendableMessageNano<RadioSeedOrBuilder> {
            public RadioSeedOrBuilder clear() {
                return this;
            }
            @Override
            public RadioSeedOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class SignupEventInfoOrBuilder extends ExtendableMessageNano<SignupEventInfoOrBuilder> {
            public SignupEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public SignupEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class SyncEventInfoOrBuilder extends ExtendableMessageNano<SyncEventInfoOrBuilder> {
            public SyncEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public SyncEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class TimingEventInfoOrBuilder extends ExtendableMessageNano<TimingEventInfoOrBuilder> {
            public TimingEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public TimingEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class UploadEventInfoOrBuilder extends ExtendableMessageNano<UploadEventInfoOrBuilder> {
            public UploadEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public UploadEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped enum; rebuilt from dex */
        public enum UserServiceLevel {
            ALL_ACCESS(0),
            BASIC(1),
            NONE(2),
            UNKNOWN_USER_SERVICE_LEVEL(3);
            private final int value;

            UserServiceLevel(int value) {
                this.value = value;
            }

            public int getNumber() {
                return this.value;
            }

            public static UserServiceLevel forNumber(int number) {
                for (UserServiceLevel e : values()) {
                    if (e.getNumber() == number) {
                        return e;
                    }
                }
                return null;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class VideoAdEventInfoOrBuilder extends ExtendableMessageNano<VideoAdEventInfoOrBuilder> {
            public VideoAdEventInfoOrBuilder clear() {
                return this;
            }
            @Override
            public VideoAdEventInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class WoodstockSessionInfoOrBuilder extends ExtendableMessageNano<WoodstockSessionInfoOrBuilder> {
            public WoodstockSessionInfoOrBuilder clear() {
                return this;
            }
            @Override
            public WoodstockSessionInfoOrBuilder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class AndroidDebugEventInfo extends ExtendableMessageNano<AndroidDebugEventInfo> {
            public AndroidDebugEventInfo clear() {
                return this;
            }
            @Override
            public AndroidDebugEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum AndroidDebugEventType {
                GSA_GPM_ACCOUNT_SKEW(0),
                SHARED_PLAYLIST_FREQUENT_UPDATE(1),
                STORAGE_PERMISSIONS_PLAYBACK_ERROR(2),
                SUBSCRIPTION_STATE_SKEW(3),
                UNKNOWN_ANDROID_DEBUG_EVENT_TYPE(4);
                private final int value;

                AndroidDebugEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static AndroidDebugEventType forNumber(int number) {
                    for (AndroidDebugEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class AndroidDebugEventTypeVerifier extends ExtendableMessageNano<AndroidDebugEventTypeVerifier> {
                    public AndroidDebugEventTypeVerifier clear() {
                        return this;
                    }
                    @Override
                    public AndroidDebugEventTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class Builder extends ExtendableMessageNano<Builder> {
            public Builder clear() {
                return this;
            }
            @Override
            public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class CastEventInfo extends ExtendableMessageNano<CastEventInfo> {
            public CastEventInfo clear() {
                return this;
            }
            @Override
            public CastEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class CastUserActionEventInfo extends ExtendableMessageNano<CastUserActionEventInfo> {
            public CastUserActionEventInfo clear() {
                return this;
            }
            @Override
            public CastUserActionEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class ContainerId extends ExtendableMessageNano<ContainerId> {
            public ContainerId clear() {
                return this;
            }
            @Override
            public ContainerId mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class DatabaseResetEventInfo extends ExtendableMessageNano<DatabaseResetEventInfo> {
            public DatabaseResetEventInfo clear() {
                return this;
            }
            @Override
            public DatabaseResetEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class GiftEventInfo extends ExtendableMessageNano<GiftEventInfo> {
            public GiftEventInfo clear() {
                return this;
            }
            @Override
            public GiftEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class MediaStoreMismatchRecoveryEventInfo extends ExtendableMessageNano<MediaStoreMismatchRecoveryEventInfo> {
            public MediaStoreMismatchRecoveryEventInfo clear() {
                return this;
            }
            @Override
            public MediaStoreMismatchRecoveryEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum RecoveryResult {
                FAIL_IMPORTED_LESS_THAN_AVAILABLE(0),
                SUCCESSFUL(1),
                UNKNOWN_RESULT(2);
                private final int value;

                RecoveryResult(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static RecoveryResult forNumber(int number) {
                    for (RecoveryResult e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class RecoveryResultVerifier extends ExtendableMessageNano<RecoveryResultVerifier> {
                    public RecoveryResultVerifier clear() {
                        return this;
                    }
                    @Override
                    public RecoveryResultVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class PlaybackLatencyEventInfo extends ExtendableMessageNano<PlaybackLatencyEventInfo> {
            public PlaybackLatencyEventInfo clear() {
                return this;
            }
            @Override
            public PlaybackLatencyEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped enum; rebuilt from dex */
            public enum PlaybackLatencyEventType {
                ANDROID_EXO_PLAYER_CONTROLLER_SET_DATA_SOURCE_TO_START(0),
                ANDROID_LAMP_SET_DATA_SOURCE_TO_START(1),
                ANDROID_MEDIA_PLAYER_CONTROLLER_SET_DATA_SOURCE_TO_START(2),
                BOTGUARD_EVALUATION(3),
                DOWNLOAD_REDIRECTS(4),
                DOWNLOAD_STREAM_AUTH_REQUEST(5),
                DOWNLOAD_STREAM_TIME_TO_FIRST_BYTE(6),
                DROIDGUARD_EVALUATION(7),
                UNKNOWN_EVENT_TYPE(8),
                WEB_MSE_PLAY_REQUEST_TO_START(9);
                private final int value;

                PlaybackLatencyEventType(int value) {
                    this.value = value;
                }

                public int getNumber() {
                    return this.value;
                }

                public static PlaybackLatencyEventType forNumber(int number) {
                    for (PlaybackLatencyEventType e : values()) {
                        if (e.getNumber() == number) {
                            return e;
                        }
                    }
                    return null;
                }
                /* Phase01: decompiler dropped this nested proto message; structural stub */
                public static final class PlaybackLatencyEventTypeVerifier extends ExtendableMessageNano<PlaybackLatencyEventTypeVerifier> {
                    public PlaybackLatencyEventTypeVerifier clear() {
                        return this;
                    }
                    @Override
                    public PlaybackLatencyEventTypeVerifier mergeFrom(CodedInputByteBufferNano input) throws IOException {
                        return this;
                    }
                }
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class UploadEventInfo extends ExtendableMessageNano<UploadEventInfo> {
            public UploadEventInfo clear() {
                return this;
            }
            @Override
            public UploadEventInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class WoodstockSessionInfo extends ExtendableMessageNano<WoodstockSessionInfo> {
            public WoodstockSessionInfo clear() {
                return this;
            }
            @Override
            public WoodstockSessionInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            /* Phase01: decompiler dropped this nested proto message; structural stub */
            public static final class Builder extends ExtendableMessageNano<Builder> {
                public Builder clear() {
                    return this;
                }
                @Override
                public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                    return this;
                }
            }
        }
    }
}
