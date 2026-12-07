package com.google.wireless.android.skyjam.proto.log.client.nano;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Parser;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class PlayMusicLogClient {

    /* loaded from: classes2.dex */
    public static abstract class PlaylogMusicClientExtension extends ExtendableMessageNano<PlaylogMusicClientExtension> {

        /* loaded from: classes2.dex */
        public static final class Container extends ExtendableMessageNano<Container> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId containerId;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType containerType;
            public Boolean isWoodstock = null;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.LibraryView libraryView;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType playlistType;

            public Container() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType containerType = this.containerType;
                if (containerType != null && containerType != null) {
                    output.writeInt32(1, containerType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId containerId = this.containerId;
                if (containerId != null) {
                    output.writeMessageLite(3, containerId);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType playlistType = this.playlistType;
                if (playlistType != null && playlistType != null) {
                    output.writeInt32(4, playlistType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.LibraryView libraryView = this.libraryView;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType containerType = this.containerType;
                if (containerType != null && containerType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, containerType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId containerId = this.containerId;
                if (containerId != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(3, containerId);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType playlistType = this.playlistType;
                if (playlistType != null && playlistType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, playlistType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.LibraryView libraryView = this.libraryView;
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
                                this.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.forNumber(readInt32);
                                continue;
                            default:
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    } else if (readTag == 26) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId containerId = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId containerId2 = this.containerId;
                        if (containerId2 != null) {
                            containerId = containerId2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId.Builder) containerId).build();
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
                                this.playlistType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.forNumber(readInt322);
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
                                this.libraryView = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.LibraryView.forNumber(readInt323);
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
        }

        /* loaded from: classes2.dex */
        public static final class Card extends ExtendableMessageNano<Card> {
            private static volatile Card[] _emptyArray;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection collection;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo parentDetailPage;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason reason;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section section;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.Size size;
            public Container container = null;
            public Integer position = null;
            public String distilledContextToken = null;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] targetDetailPages = new com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[0];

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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason reason = this.reason;
                if (reason != null && reason != null) {
                    output.writeInt32(2, reason.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.Size size = this.size;
                if (size != null && size != null) {
                    output.writeInt32(3, size.getNumber());
                }
                Integer num = this.position;
                if (num != null) {
                    output.writeInt32(4, num.intValue());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection cardsCollection = this.collection;
                if (cardsCollection != null) {
                    output.writeMessageLite(5, cardsCollection);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section section = this.section;
                if (section != null && section != null) {
                    output.writeInt32(6, section.getNumber());
                }
                String str = this.distilledContextToken;
                if (str != null) {
                    output.writeString(7, str);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr = this.targetDetailPages;
                if (detailPageInfoArr != null && detailPageInfoArr.length > 0) {
                    int i = 0;
                    while (true) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr2 = this.targetDetailPages;
                        if (i >= detailPageInfoArr2.length) {
                            break;
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo = detailPageInfoArr2[i];
                        if (detailPageInfo != null) {
                            output.writeMessageLite(11, detailPageInfo);
                        }
                        i++;
                    }
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo2 = this.parentDetailPage;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason reason = this.reason;
                if (reason != null && reason != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, reason.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.Size size = this.size;
                if (size != null && size != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, size.getNumber());
                }
                Integer num = this.position;
                if (num != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, num.intValue());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection cardsCollection = this.collection;
                if (cardsCollection != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(5, cardsCollection);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section section = this.section;
                if (section != null && section != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, section.getNumber());
                }
                String str = this.distilledContextToken;
                if (str != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, str);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr = this.targetDetailPages;
                if (detailPageInfoArr != null && detailPageInfoArr.length > 0) {
                    int i = 0;
                    while (true) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr2 = this.targetDetailPages;
                        if (i >= detailPageInfoArr2.length) {
                            break;
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo = detailPageInfoArr2[i];
                        if (detailPageInfo != null) {
                            computeSerializedSize += CodedOutputStream.computeMessageSize(11, detailPageInfo);
                        }
                        i++;
                    }
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo2 = this.parentDetailPage;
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
                                this.reason = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason.forNumber(readInt32);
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
                            this.size = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.Size.forNumber(readInt322);
                        } else {
                            input.rewindToPosition(position2);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 32) {
                        this.position = Integer.valueOf(input.readInt32());
                    } else if (readTag == 42) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection cardsCollection = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection cardsCollection2 = this.collection;
                        if (cardsCollection2 != null) {
                            cardsCollection = cardsCollection2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection.Builder) cardsCollection).build();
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
                                this.section = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section.forNumber(readInt323);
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr = this.targetDetailPages;
                        int length = detailPageInfoArr == null ? 0 : detailPageInfoArr.length;
                        int i = repeatedFieldArrayLength + length;
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[] detailPageInfoArr2 = new com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo[i];
                        if (length != 0) {
                            System.arraycopy(this.targetDetailPages, 0, detailPageInfoArr2, 0, length);
                        }
                        Parser<com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo> parser = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo.parser();
                        while (length < i - 1) {
                            detailPageInfoArr2[length] = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo) input.readMessageLite(parser);
                            input.readTag();
                            length++;
                        }
                        detailPageInfoArr2[length] = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo) input.readMessageLite(parser);
                        this.targetDetailPages = detailPageInfoArr2;
                    } else if (readTag != 98) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo detailPageInfo2 = this.parentDetailPage;
                        if (detailPageInfo2 != null) {
                            detailPageInfo = detailPageInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DetailPageInfo.Builder) detailPageInfo).build();
                        }
                        this.parentDetailPage = detailPageInfo;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class PlayerEventInfo extends ExtendableMessageNano<PlayerEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Controller controller;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo loadingInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo playbackErrorInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType playerEventType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo seekInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo trackSideloadedInfo;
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
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason playbackReason;
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage storage;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage storage = this.storage;
                    if (storage != null && storage != null) {
                        output.writeInt32(2, storage.getNumber());
                    }
                    Container container = this.container;
                    if (container != null) {
                        output.writeMessage(3, container);
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason playbackReason = this.playbackReason;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage storage = this.storage;
                    if (storage != null && storage != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, storage.getNumber());
                    }
                    Container container = this.container;
                    if (container != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, container);
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason playbackReason = this.playbackReason;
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
                                this.storage = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage.forNumber(readInt32);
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
                                    this.playbackReason = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason.forNumber(readInt322);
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
            }

            /* loaded from: classes2.dex */
            public static final class StopInfo extends ExtendableMessageNano<StopInfo> {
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
                public Container container = null;
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating rating;

                public RatingInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating rating = this.rating;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating rating = this.rating;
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
                                this.rating = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating.forNumber(readInt32);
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer = this.audioPlayer;
                if (audioPlayer != null && audioPlayer != null) {
                    output.writeInt32(2, audioPlayer.getNumber());
                }
                Boolean bool = this.isRemote;
                if (bool != null) {
                    output.writeBool(3, bool.booleanValue());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Controller controller = this.controller;
                if (controller != null && controller != null) {
                    output.writeInt32(4, controller.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType playerEventType = this.playerEventType;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo seekInfo = this.seekInfo;
                if (seekInfo != null) {
                    output.writeMessageLite(12, seekInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo playbackErrorInfo = this.playbackErrorInfo;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo loadingInfo = this.loadingInfo;
                if (loadingInfo != null) {
                    output.writeMessageLite(16, loadingInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo sideloadedTrackInfo = this.trackSideloadedInfo;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer = this.audioPlayer;
                if (audioPlayer != null && audioPlayer != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, audioPlayer.getNumber());
                }
                Boolean bool = this.isRemote;
                if (bool != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(3, bool.booleanValue());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Controller controller = this.controller;
                if (controller != null && controller != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, controller.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType playerEventType = this.playerEventType;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo seekInfo = this.seekInfo;
                if (seekInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(12, seekInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo playbackErrorInfo = this.playbackErrorInfo;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo loadingInfo = this.loadingInfo;
                if (loadingInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(16, loadingInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo sideloadedTrackInfo = this.trackSideloadedInfo;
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
                                    this.audioPlayer = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.forNumber(readInt32);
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
                                    this.controller = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Controller.forNumber(readInt322);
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
                                    this.playerEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType.forNumber(readInt323);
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
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo seekInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo seekInfo2 = this.seekInfo;
                            if (seekInfo2 != null) {
                                seekInfo = seekInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo.Builder) seekInfo).build();
                            }
                            this.seekInfo = seekInfo;
                            break;
                        case 106:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo playbackErrorInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo playbackErrorInfo2 = this.playbackErrorInfo;
                            if (playbackErrorInfo2 != null) {
                                playbackErrorInfo = playbackErrorInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo.Builder) playbackErrorInfo).build();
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
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo loadingInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo loadingInfo2 = this.loadingInfo;
                            if (loadingInfo2 != null) {
                                loadingInfo = loadingInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.LoadingInfo.Builder) loadingInfo).build();
                            }
                            this.loadingInfo = loadingInfo;
                            break;
                        case 138:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo sideloadedTrackInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo sideloadedTrackInfo2 = this.trackSideloadedInfo;
                            if (sideloadedTrackInfo2 != null) {
                                sideloadedTrackInfo = sideloadedTrackInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo.Builder) sideloadedTrackInfo).build();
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
        }

        /* loaded from: classes2.dex */
        public static final class QueueEventInfo extends ExtendableMessageNano<QueueEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType queueEventType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo stationGetFeedMaxInfo;
            public SingleTrackRemovedInfo singleTrackRemovedInfo = null;
            public MultipleTracksRemovedInfo multipleTracksRemovedInfo = null;
            public TracksAddedInfo tracksAddedInfo = null;
            public StationRefreshedInfo stationRefreshedInfo = null;

            /* loaded from: classes2.dex */
            public static final class SingleTrackRemovedInfo extends ExtendableMessageNano<SingleTrackRemovedInfo> {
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType queueEventType = this.queueEventType;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo stationGetFeedMaxInfo = this.stationGetFeedMaxInfo;
                if (stationGetFeedMaxInfo != null) {
                    output.writeMessageLite(6, stationGetFeedMaxInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType queueEventType = this.queueEventType;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo stationGetFeedMaxInfo = this.stationGetFeedMaxInfo;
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
                            this.queueEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType.forNumber(readInt32);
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo stationGetFeedMaxInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo stationGetFeedMaxInfo2 = this.stationGetFeedMaxInfo;
                        if (stationGetFeedMaxInfo2 != null) {
                            stationGetFeedMaxInfo = stationGetFeedMaxInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationGetFeedMaxInfo.Builder) stationGetFeedMaxInfo).build();
                        }
                        this.stationGetFeedMaxInfo = stationGetFeedMaxInfo;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class NavigationEventInfo extends ExtendableMessageNano<NavigationEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo navbarItemClickedInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType navigationEventType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo playlistInteractionInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo previewPlayerEventInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo soundSearchInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo upsellClickedInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo youtubeVideoWatchedInfo;
            public AppStartedInfo appStartedInfo = null;
            public ListenNowCardsFetchInfo listenNowCardsFetchInfo = null;
            public SearchInfo searchInfo = null;
            public ListenNowCardClickedInfo listenNowCardClickedInfo = null;
            public CardsImpressionInfo cardsImpressionInfo = null;
            public CardClickedInfo cardClickedInfo = null;
            public AutoplayEventInfo autoplayEventInfo = null;

            /* loaded from: classes2.dex */
            public static final class AppStartedInfo extends ExtendableMessageNano<AppStartedInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo durableDeepLinkInfo;
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent intent;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent intent = this.intent;
                    if (intent != null) {
                        output.writeMessageLite(2, intent);
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo durableDeepLinkInfo = this.durableDeepLinkInfo;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent intent = this.intent;
                    if (intent != null) {
                        computeSerializedSize += CodedOutputStream.computeMessageSize(2, intent);
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo durableDeepLinkInfo = this.durableDeepLinkInfo;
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
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent intent = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent intent2 = this.intent;
                            if (intent2 != null) {
                                intent = intent2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.Builder) intent).build();
                            }
                            this.intent = intent;
                        } else if (readTag == 26) {
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo durableDeepLinkInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo durableDeepLinkInfo2 = this.durableDeepLinkInfo;
                            if (durableDeepLinkInfo2 != null) {
                                durableDeepLinkInfo = durableDeepLinkInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo.Builder) durableDeepLinkInfo).build();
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
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo explicitSearchQueryInfo;
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType searchEventType;
                public String searchQuery = null;
                public Integer searchResultCount = null;
                public SuggestionInfo suggestionClickedInfo = null;

                /* loaded from: classes2.dex */
                public static final class SuggestionInfo extends ExtendableMessageNano<SuggestionInfo> {
                    public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction entitySuggestionAction;
                    public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory suggestionCategory;
                    public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource suggestionSource;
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource suggestionSource = this.suggestionSource;
                        if (suggestionSource != null && suggestionSource != null) {
                            output.writeInt32(4, suggestionSource.getNumber());
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory suggestionCategory = this.suggestionCategory;
                        if (suggestionCategory != null && suggestionCategory != null) {
                            output.writeInt32(5, suggestionCategory.getNumber());
                        }
                        Card card = this.clickedCard;
                        if (card != null) {
                            output.writeMessage(6, card);
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction entitySuggestionAction = this.entitySuggestionAction;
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource suggestionSource = this.suggestionSource;
                        if (suggestionSource != null && suggestionSource != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, suggestionSource.getNumber());
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory suggestionCategory = this.suggestionCategory;
                        if (suggestionCategory != null && suggestionCategory != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, suggestionCategory.getNumber());
                        }
                        Card card = this.clickedCard;
                        if (card != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, card);
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction entitySuggestionAction = this.entitySuggestionAction;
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
                                    this.suggestionSource = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource.forNumber(readInt32);
                                } else {
                                    input.rewindToPosition(position);
                                    storeUnknownField(input, readTag);
                                }
                            } else if (readTag == 40) {
                                int position2 = input.getPosition();
                                int readInt322 = input.readInt32();
                                if (readInt322 == 0 || readInt322 == 1 || readInt322 == 2) {
                                    this.suggestionCategory = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory.forNumber(readInt322);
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
                                    this.entitySuggestionAction = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction.forNumber(readInt323);
                                } else {
                                    input.rewindToPosition(position3);
                                    storeUnknownField(input, readTag);
                                }
                            }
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType searchEventType = this.searchEventType;
                    if (searchEventType != null && searchEventType != null) {
                        output.writeInt32(3, searchEventType.getNumber());
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo explicitSearchQueryInfo = this.explicitSearchQueryInfo;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType searchEventType = this.searchEventType;
                    if (searchEventType != null && searchEventType != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, searchEventType.getNumber());
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo explicitSearchQueryInfo = this.explicitSearchQueryInfo;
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
                                this.searchEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType.forNumber(readInt32);
                            } else {
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                            }
                        } else if (readTag == 34) {
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo explicitSearchQueryInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo explicitSearchQueryInfo2 = this.explicitSearchQueryInfo;
                            if (explicitSearchQueryInfo2 != null) {
                                explicitSearchQueryInfo = explicitSearchQueryInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo.Builder) explicitSearchQueryInfo).build();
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
            }

            /* loaded from: classes2.dex */
            public static final class ListenNowCardClickedInfo extends ExtendableMessageNano<ListenNowCardClickedInfo> {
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
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption = this.clickedOption;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption = this.clickedOption;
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
                                    this.clickedOption = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.forNumber(readInt32);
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
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AutoplayEventInfo.AutoplayEventType autoplayEventType;
                public String metajamId = null;
                public Container container = null;

                public AutoplayEventInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AutoplayEventInfo.AutoplayEventType autoplayEventType = this.autoplayEventType;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AutoplayEventInfo.AutoplayEventType autoplayEventType = this.autoplayEventType;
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
                                    this.autoplayEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AutoplayEventInfo.AutoplayEventType.forNumber(readInt32);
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
            }

            public NavigationEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType navigationEventType = this.navigationEventType;
                if (navigationEventType != null && navigationEventType != null) {
                    output.writeInt32(1, navigationEventType.getNumber());
                }
                AppStartedInfo appStartedInfo = this.appStartedInfo;
                if (appStartedInfo != null) {
                    output.writeMessage(2, appStartedInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo navbarItemClickedInfo = this.navbarItemClickedInfo;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo youTubeVideoWatchedInfo = this.youtubeVideoWatchedInfo;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo soundSearchInfo = this.soundSearchInfo;
                if (soundSearchInfo != null) {
                    output.writeMessageLite(16, soundSearchInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo upsellClickedInfo = this.upsellClickedInfo;
                if (upsellClickedInfo != null) {
                    output.writeMessageLite(17, upsellClickedInfo);
                }
                AutoplayEventInfo autoplayEventInfo = this.autoplayEventInfo;
                if (autoplayEventInfo != null) {
                    output.writeMessage(18, autoplayEventInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo previewPlayerEventInfo = this.previewPlayerEventInfo;
                if (previewPlayerEventInfo != null) {
                    output.writeMessageLite(19, previewPlayerEventInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo playlistInteractionInfo = this.playlistInteractionInfo;
                if (playlistInteractionInfo != null) {
                    output.writeMessageLite(20, playlistInteractionInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType navigationEventType = this.navigationEventType;
                if (navigationEventType != null && navigationEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, navigationEventType.getNumber());
                }
                AppStartedInfo appStartedInfo = this.appStartedInfo;
                if (appStartedInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, appStartedInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo navbarItemClickedInfo = this.navbarItemClickedInfo;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo youTubeVideoWatchedInfo = this.youtubeVideoWatchedInfo;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo soundSearchInfo = this.soundSearchInfo;
                if (soundSearchInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(16, soundSearchInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo upsellClickedInfo = this.upsellClickedInfo;
                if (upsellClickedInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(17, upsellClickedInfo);
                }
                AutoplayEventInfo autoplayEventInfo = this.autoplayEventInfo;
                if (autoplayEventInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(18, autoplayEventInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo previewPlayerEventInfo = this.previewPlayerEventInfo;
                if (previewPlayerEventInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(19, previewPlayerEventInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo playlistInteractionInfo = this.playlistInteractionInfo;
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
                                    this.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.forNumber(readInt32);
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
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo navbarItemClickedInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo navbarItemClickedInfo2 = this.navbarItemClickedInfo;
                            if (navbarItemClickedInfo2 != null) {
                                navbarItemClickedInfo = navbarItemClickedInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo.Builder) navbarItemClickedInfo).build();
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
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo youTubeVideoWatchedInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo youTubeVideoWatchedInfo2 = this.youtubeVideoWatchedInfo;
                            if (youTubeVideoWatchedInfo2 != null) {
                                youTubeVideoWatchedInfo = youTubeVideoWatchedInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo.Builder) youTubeVideoWatchedInfo).build();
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
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo soundSearchInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo soundSearchInfo2 = this.soundSearchInfo;
                            if (soundSearchInfo2 != null) {
                                soundSearchInfo = soundSearchInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.Builder) soundSearchInfo).build();
                            }
                            this.soundSearchInfo = soundSearchInfo;
                            break;
                        case 138:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo upsellClickedInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo upsellClickedInfo2 = this.upsellClickedInfo;
                            if (upsellClickedInfo2 != null) {
                                upsellClickedInfo = upsellClickedInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo.Builder) upsellClickedInfo).build();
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
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo previewPlayerEventInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo previewPlayerEventInfo2 = this.previewPlayerEventInfo;
                            if (previewPlayerEventInfo2 != null) {
                                previewPlayerEventInfo = previewPlayerEventInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo.Builder) previewPlayerEventInfo).build();
                            }
                            this.previewPlayerEventInfo = previewPlayerEventInfo;
                            break;
                        case 162:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo playlistInteractionInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo playlistInteractionInfo2 = this.playlistInteractionInfo;
                            if (playlistInteractionInfo2 != null) {
                                playlistInteractionInfo = playlistInteractionInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PlaylistInteractionInfo.Builder) playlistInteractionInfo).build();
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
        }

        /* loaded from: classes2.dex */
        public static final class SignupEventInfo extends ExtendableMessageNano<SignupEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo currentOfferInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType signupEventType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo subscriptionCancellationInfo;
            public DeviceSignupPageViewInfo deviceSignupPageViewInfo = null;
            public WebSignupPageViewInfo webSignupPageViewInfo = null;

            /* loaded from: classes2.dex */
            public static final class OfferTemplateInfo extends ExtendableMessageNano<OfferTemplateInfo> {
                public String id = null;
                public OfferTemplateLinkInfo[] link = OfferTemplateLinkInfo.emptyArray();
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType type;

                /* loaded from: classes2.dex */
                public static final class OfferTemplateLinkInfo extends ExtendableMessageNano<OfferTemplateLinkInfo> {
                    private static volatile OfferTemplateLinkInfo[] _emptyArray;
                    public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo;
                    public String templateLinkId = null;
                    public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType type;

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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType linkType = this.type;
                        if (linkType != null && linkType != null) {
                            output.writeInt32(1, linkType.getNumber());
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo = this.offerInfo;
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType linkType = this.type;
                        if (linkType != null && linkType != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, linkType.getNumber());
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo = this.offerInfo;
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
                                        this.type = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType.forNumber(readInt32);
                                        continue;
                                    default:
                                        input.rewindToPosition(position);
                                        storeUnknownField(input, readTag);
                                        continue;
                                }
                            } else if (readTag == 18) {
                                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo.parser());
                                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo offerInfo2 = this.offerInfo;
                                if (offerInfo2 != null) {
                                    offerInfo = offerInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo.Builder) offerInfo).build();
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType templateType = this.type;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType templateType = this.type;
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
                                    this.type = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType.forNumber(readInt32);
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
            }

            /* loaded from: classes2.dex */
            public static final class DeviceSignupPageViewInfo extends ExtendableMessageNano<DeviceSignupPageViewInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep deviceSignupStep;
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint;
                public OfferTemplateInfo signupOfferTemplateInfo = null;
                public OfferTemplateInfo.OfferTemplateLinkInfo signupOfferLinkInfo = null;

                public DeviceSignupPageViewInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint = this.signupFlowEntryPoint;
                    if (signupFlowEntryPoint != null && signupFlowEntryPoint != null) {
                        output.writeInt32(1, signupFlowEntryPoint.getNumber());
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep deviceSignupStep = this.deviceSignupStep;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint = this.signupFlowEntryPoint;
                    if (signupFlowEntryPoint != null && signupFlowEntryPoint != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, signupFlowEntryPoint.getNumber());
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep deviceSignupStep = this.deviceSignupStep;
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
                                    this.signupFlowEntryPoint = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint.forNumber(readInt32);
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
                                    this.deviceSignupStep = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.forNumber(readInt322);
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
            }

            /* loaded from: classes2.dex */
            public static final class WebSignupPageViewInfo extends ExtendableMessageNano<WebSignupPageViewInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint;
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.WebSignupPageViewInfo.WebSignupStep webSignupStep;
                public OfferTemplateInfo signupOfferTemplateInfo = null;
                public OfferTemplateInfo.OfferTemplateLinkInfo signupOfferLinkInfo = null;

                public WebSignupPageViewInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint = this.signupFlowEntryPoint;
                    if (signupFlowEntryPoint != null && signupFlowEntryPoint != null) {
                        output.writeInt32(1, signupFlowEntryPoint.getNumber());
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.WebSignupPageViewInfo.WebSignupStep webSignupStep = this.webSignupStep;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint = this.signupFlowEntryPoint;
                    if (signupFlowEntryPoint != null && signupFlowEntryPoint != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, signupFlowEntryPoint.getNumber());
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.WebSignupPageViewInfo.WebSignupStep webSignupStep = this.webSignupStep;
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
                                    this.signupFlowEntryPoint = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint.forNumber(readInt32);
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
                                    this.webSignupStep = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.WebSignupPageViewInfo.WebSignupStep.forNumber(readInt322);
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
            }

            public SignupEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType signupEventType = this.signupEventType;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo subscriptionCancellationInfo = this.subscriptionCancellationInfo;
                if (subscriptionCancellationInfo != null) {
                    output.writeMessageLite(4, subscriptionCancellationInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo currentOfferInfo = this.currentOfferInfo;
                if (currentOfferInfo != null) {
                    output.writeMessageLite(5, currentOfferInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType signupEventType = this.signupEventType;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo subscriptionCancellationInfo = this.subscriptionCancellationInfo;
                if (subscriptionCancellationInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(4, subscriptionCancellationInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo currentOfferInfo = this.currentOfferInfo;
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
                            this.signupEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType.forNumber(readInt32);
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo subscriptionCancellationInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo subscriptionCancellationInfo2 = this.subscriptionCancellationInfo;
                        if (subscriptionCancellationInfo2 != null) {
                            subscriptionCancellationInfo = subscriptionCancellationInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.Builder) subscriptionCancellationInfo).build();
                        }
                        this.subscriptionCancellationInfo = subscriptionCancellationInfo;
                    } else if (readTag != 42) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo currentOfferInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo currentOfferInfo2 = this.currentOfferInfo;
                        if (currentOfferInfo2 != null) {
                            currentOfferInfo = currentOfferInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.Builder) currentOfferInfo).build();
                        }
                        this.currentOfferInfo = currentOfferInfo;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class CastSenderEventInfo extends ExtendableMessageNano<CastSenderEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status castApiStatus;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status castTokenServerResponse;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status connectionResult;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState eventState;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType localErrorType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status playbackError;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState playerState;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType receiverType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SenderType senderType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus smartSpeakerResponse;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status smartSpeakerStatus;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SenderType senderType = this.senderType;
                if (senderType != null && senderType != null) {
                    output.writeInt32(2, senderType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType receiverType = this.receiverType;
                if (receiverType != null && receiverType != null) {
                    output.writeInt32(3, receiverType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType = this.eventType;
                if (eventType != null && eventType != null) {
                    output.writeInt32(4, eventType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState eventState = this.eventState;
                if (eventState != null && eventState != null) {
                    output.writeInt32(5, eventState.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status = this.castApiStatus;
                if (status != null) {
                    output.writeMessageLite(6, status);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status2 = this.smartSpeakerStatus;
                if (status2 != null) {
                    output.writeMessageLite(7, status2);
                }
                Integer num2 = this.connectionSuspendedCause;
                if (num2 != null) {
                    output.writeInt32(8, num2.intValue());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status3 = this.connectionResult;
                if (status3 != null) {
                    output.writeMessageLite(9, status3);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status4 = this.castTokenServerResponse;
                if (status4 != null) {
                    output.writeMessageLite(10, status4);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState playerState = this.playerState;
                if (playerState != null && playerState != null) {
                    output.writeInt32(11, playerState.getNumber());
                }
                String str = this.newPlayerStateValue;
                if (str != null) {
                    output.writeString(12, str);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType localErrorType = this.localErrorType;
                if (localErrorType != null && localErrorType != null) {
                    output.writeInt32(13, localErrorType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo = this.routeInfo;
                if (routeInfo != null) {
                    output.writeMessageLite(14, routeInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo = this.trackInfo;
                if (trackInfo != null) {
                    output.writeMessageLite(15, trackInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus smartSpeakerStatus = this.smartSpeakerResponse;
                if (smartSpeakerStatus != null) {
                    output.writeMessageLite(16, smartSpeakerStatus);
                }
                String str2 = this.unrecognizedSmartSpeakerStatusCode;
                if (str2 != null) {
                    output.writeString(17, str2);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status5 = this.playbackError;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SenderType senderType = this.senderType;
                if (senderType != null && senderType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, senderType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType receiverType = this.receiverType;
                if (receiverType != null && receiverType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, receiverType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType = this.eventType;
                if (eventType != null && eventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, eventType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState eventState = this.eventState;
                if (eventState != null && eventState != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, eventState.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status = this.castApiStatus;
                if (status != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(6, status);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status2 = this.smartSpeakerStatus;
                if (status2 != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(7, status2);
                }
                Integer num2 = this.connectionSuspendedCause;
                if (num2 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, num2.intValue());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status3 = this.connectionResult;
                if (status3 != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(9, status3);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status4 = this.castTokenServerResponse;
                if (status4 != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(10, status4);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState playerState = this.playerState;
                if (playerState != null && playerState != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(11, playerState.getNumber());
                }
                String str = this.newPlayerStateValue;
                if (str != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(12, str);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType localErrorType = this.localErrorType;
                if (localErrorType != null && localErrorType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(13, localErrorType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo = this.routeInfo;
                if (routeInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(14, routeInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo = this.trackInfo;
                if (trackInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(15, trackInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus smartSpeakerStatus = this.smartSpeakerResponse;
                if (smartSpeakerStatus != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(16, smartSpeakerStatus);
                }
                String str2 = this.unrecognizedSmartSpeakerStatusCode;
                if (str2 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(17, str2);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status5 = this.playbackError;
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
                                this.senderType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SenderType.forNumber(readInt32);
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
                                this.receiverType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType.forNumber(readInt322);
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
                                    this.eventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.forNumber(readInt323);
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
                                this.eventState = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.forNumber(readInt324);
                                break;
                            } else {
                                input.rewindToPosition(position4);
                                storeUnknownField(input, readTag);
                                break;
                            }
                        case 50:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status2 = this.castApiStatus;
                            if (status2 != null) {
                                status = status2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder) status).build();
                            }
                            this.castApiStatus = status;
                            break;
                        case 58:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status3 = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status4 = this.smartSpeakerStatus;
                            if (status4 != null) {
                                status3 = status4.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder) status3).build();
                            }
                            this.smartSpeakerStatus = status3;
                            break;
                        case 64:
                            this.connectionSuspendedCause = Integer.valueOf(input.readInt32());
                            break;
                        case 74:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status5 = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status6 = this.connectionResult;
                            if (status6 != null) {
                                status5 = status6.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder) status5).build();
                            }
                            this.connectionResult = status5;
                            break;
                        case 82:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status7 = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status8 = this.castTokenServerResponse;
                            if (status8 != null) {
                                status7 = status8.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder) status7).build();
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
                                    this.playerState = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.forNumber(readInt325);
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
                                this.localErrorType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.forNumber(readInt326);
                                break;
                            } else {
                                input.rewindToPosition(position6);
                                storeUnknownField(input, readTag);
                                break;
                            }
                        case 114:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo2 = this.routeInfo;
                            if (routeInfo2 != null) {
                                routeInfo = routeInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo.Builder) routeInfo).build();
                            }
                            this.routeInfo = routeInfo;
                            break;
                        case 122:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo2 = this.trackInfo;
                            if (trackInfo2 != null) {
                                trackInfo = trackInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo.Builder) trackInfo).build();
                            }
                            this.trackInfo = trackInfo;
                            break;
                        case 130:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus smartSpeakerStatus = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus smartSpeakerStatus2 = this.smartSpeakerResponse;
                            if (smartSpeakerStatus2 != null) {
                                smartSpeakerStatus = smartSpeakerStatus2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.Builder) smartSpeakerStatus).build();
                            }
                            this.smartSpeakerResponse = smartSpeakerStatus;
                            break;
                        case 138:
                            this.unrecognizedSmartSpeakerStatusCode = input.readString();
                            break;
                        case 146:
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status9 = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status10 = this.playbackError;
                            if (status10 != null) {
                                status9 = status10.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder) status9).build();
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
        }

        /* loaded from: classes2.dex */
        public static final class AdEventInfo extends ExtendableMessageNano<AdEventInfo> {
            private com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo audioAdEventInfo;
            private com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo displayAdEventInfo;
            private int oneof_ad_event_info_;
            private com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo videoAdEventInfo;

            public AdEventInfo setDisplayAdEventInfo(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo value) {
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

            public AdEventInfo setVideoAdEventInfo(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo value) {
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

            public AdEventInfo setAudioAdEventInfo(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo value) {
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo displayAdEventInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo displayAdEventInfo2 = this.displayAdEventInfo;
                        if (displayAdEventInfo2 != null) {
                            displayAdEventInfo = displayAdEventInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.Builder) displayAdEventInfo).build();
                        }
                        this.displayAdEventInfo = displayAdEventInfo;
                        this.oneof_ad_event_info_ = 0;
                    } else if (readTag == 18) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo videoAdEventInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo videoAdEventInfo2 = this.videoAdEventInfo;
                        if (videoAdEventInfo2 != null) {
                            videoAdEventInfo = videoAdEventInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.Builder) videoAdEventInfo).build();
                        }
                        this.videoAdEventInfo = videoAdEventInfo;
                        this.oneof_ad_event_info_ = 1;
                    } else if (readTag != 26) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo audioAdEventInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo audioAdEventInfo2 = this.audioAdEventInfo;
                        if (audioAdEventInfo2 != null) {
                            audioAdEventInfo = audioAdEventInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo.Builder) audioAdEventInfo).build();
                        }
                        this.audioAdEventInfo = audioAdEventInfo;
                        this.oneof_ad_event_info_ = 2;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class ActivityEventInfo extends ExtendableMessageNano<ActivityEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped activityEventDropped;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventType activityEventType;

            public ActivityEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventType activityEventType = this.activityEventType;
                if (activityEventType != null && activityEventType != null) {
                    output.writeInt32(1, activityEventType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped activityEventDropped = this.activityEventDropped;
                if (activityEventDropped != null) {
                    output.writeMessageLite(2, activityEventDropped);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventType activityEventType = this.activityEventType;
                if (activityEventType != null && activityEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, activityEventType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped activityEventDropped = this.activityEventDropped;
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
                            this.activityEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag != 18) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped activityEventDropped = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped activityEventDropped2 = this.activityEventDropped;
                        if (activityEventDropped2 != null) {
                            activityEventDropped = activityEventDropped2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped.Builder) activityEventDropped).build();
                        }
                        this.activityEventDropped = activityEventDropped;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class DebugEventInfo extends ExtendableMessageNano<DebugEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo androidDebugEventInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.DebugEventType debugEventType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo errorInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo memorySnapshotInfo;

            public DebugEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo memorySnapshotInfo = this.memorySnapshotInfo;
                if (memorySnapshotInfo != null) {
                    output.writeMessageLite(1, memorySnapshotInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.DebugEventType debugEventType = this.debugEventType;
                if (debugEventType != null && debugEventType != null) {
                    output.writeInt32(2, debugEventType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo androidDebugEventInfo = this.androidDebugEventInfo;
                if (androidDebugEventInfo != null) {
                    output.writeMessageLite(3, androidDebugEventInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo errorInfo = this.errorInfo;
                if (errorInfo != null) {
                    output.writeMessageLite(4, errorInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo memorySnapshotInfo = this.memorySnapshotInfo;
                if (memorySnapshotInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(1, memorySnapshotInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.DebugEventType debugEventType = this.debugEventType;
                if (debugEventType != null && debugEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, debugEventType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo androidDebugEventInfo = this.androidDebugEventInfo;
                if (androidDebugEventInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(3, androidDebugEventInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo errorInfo = this.errorInfo;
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo memorySnapshotInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo memorySnapshotInfo2 = this.memorySnapshotInfo;
                        if (memorySnapshotInfo2 != null) {
                            memorySnapshotInfo = memorySnapshotInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MemorySnapshotInfo.Builder) memorySnapshotInfo).build();
                        }
                        this.memorySnapshotInfo = memorySnapshotInfo;
                    } else if (readTag == 16) {
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                            this.debugEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.DebugEventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 26) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo androidDebugEventInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo androidDebugEventInfo2 = this.androidDebugEventInfo;
                        if (androidDebugEventInfo2 != null) {
                            androidDebugEventInfo = androidDebugEventInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.Builder) androidDebugEventInfo).build();
                        }
                        this.androidDebugEventInfo = androidDebugEventInfo;
                    } else if (readTag != 34) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo errorInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo errorInfo2 = this.errorInfo;
                        if (errorInfo2 != null) {
                            errorInfo = errorInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.ErrorInfo.Builder) errorInfo).build();
                        }
                        this.errorInfo = errorInfo;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class GcmEventInfo extends ExtendableMessageNano<GcmEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType eventType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo operationInfo;

            public GcmEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType eventType = this.eventType;
                if (eventType != null && eventType != null) {
                    output.writeInt32(1, eventType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo operationInfo = this.operationInfo;
                if (operationInfo != null) {
                    output.writeMessageLite(2, operationInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType eventType = this.eventType;
                if (eventType != null && eventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, eventType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo operationInfo = this.operationInfo;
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
                            this.eventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag != 18) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo operationInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo operationInfo2 = this.operationInfo;
                        if (operationInfo2 != null) {
                            operationInfo = operationInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.Builder) operationInfo).build();
                        }
                        this.operationInfo = operationInfo;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class NotificationEventInfo extends ExtendableMessageNano<NotificationEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo dismissedInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo fetchedNotificationInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State state;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.Type type;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo unsupportedNotificationInfo;
            public String notificationId = null;
            public ClickedInfo clickedInfo = null;

            /* loaded from: classes2.dex */
            public static final class ClickedInfo extends ExtendableMessageNano<ClickedInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction clickAction;
                public String pcampaignId = null;

                public ClickedInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction clickAction = this.clickAction;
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
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction clickAction = this.clickAction;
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
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction clickAction = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction clickAction2 = this.clickAction;
                            if (clickAction2 != null) {
                                clickAction = clickAction2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction.Builder) clickAction).build();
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.Type type = this.type;
                if (type != null && type != null) {
                    output.writeInt32(2, type.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State state = this.state;
                if (state != null && state != null) {
                    output.writeInt32(3, state.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo fetchedNotificationInfo = this.fetchedNotificationInfo;
                if (fetchedNotificationInfo != null) {
                    output.writeMessageLite(4, fetchedNotificationInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo unsupportedNotificationInfo = this.unsupportedNotificationInfo;
                if (unsupportedNotificationInfo != null) {
                    output.writeMessageLite(5, unsupportedNotificationInfo);
                }
                ClickedInfo clickedInfo = this.clickedInfo;
                if (clickedInfo != null) {
                    output.writeMessage(6, clickedInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo dismissedInfo = this.dismissedInfo;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.Type type = this.type;
                if (type != null && type != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, type.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State state = this.state;
                if (state != null && state != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, state.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo fetchedNotificationInfo = this.fetchedNotificationInfo;
                if (fetchedNotificationInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(4, fetchedNotificationInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo unsupportedNotificationInfo = this.unsupportedNotificationInfo;
                if (unsupportedNotificationInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(5, unsupportedNotificationInfo);
                }
                ClickedInfo clickedInfo = this.clickedInfo;
                if (clickedInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, clickedInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo dismissedInfo = this.dismissedInfo;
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
                                this.type = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.Type.forNumber(readInt32);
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
                                this.state = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State.forNumber(readInt322);
                                continue;
                            default:
                                input.rewindToPosition(position2);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    } else if (readTag == 34) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo fetchedNotificationInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo fetchedNotificationInfo2 = this.fetchedNotificationInfo;
                        if (fetchedNotificationInfo2 != null) {
                            fetchedNotificationInfo = fetchedNotificationInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo.Builder) fetchedNotificationInfo).build();
                        }
                        this.fetchedNotificationInfo = fetchedNotificationInfo;
                    } else if (readTag == 42) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo unsupportedNotificationInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo unsupportedNotificationInfo2 = this.unsupportedNotificationInfo;
                        if (unsupportedNotificationInfo2 != null) {
                            unsupportedNotificationInfo = unsupportedNotificationInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo.Builder) unsupportedNotificationInfo).build();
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo dismissedInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo dismissedInfo2 = this.dismissedInfo;
                        if (dismissedInfo2 != null) {
                            dismissedInfo = dismissedInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.Builder) dismissedInfo).build();
                        }
                        this.dismissedInfo = dismissedInfo;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class PinningEventInfo extends ExtendableMessageNano<PinningEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.EventType eventType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails pinningStatusDetails;
            public PinDetails pinDetails = null;
            public UnpinDetails unpinDetails = null;

            /* loaded from: classes2.dex */
            public static final class PinDetails extends ExtendableMessageNano<PinDetails> {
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.EventType eventType = this.eventType;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails pinningStatusDetails = this.pinningStatusDetails;
                if (pinningStatusDetails != null) {
                    output.writeMessageLite(4, pinningStatusDetails);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.EventType eventType = this.eventType;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails pinningStatusDetails = this.pinningStatusDetails;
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
                            this.eventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.EventType.forNumber(readInt32);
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails pinningStatusDetails = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails pinningStatusDetails2 = this.pinningStatusDetails;
                        if (pinningStatusDetails2 != null) {
                            pinningStatusDetails = pinningStatusDetails2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PinningEventInfo.PinningStatusDetails.Builder) pinningStatusDetails).build();
                        }
                        this.pinningStatusDetails = pinningStatusDetails;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class LatencyEventInfo extends ExtendableMessageNano<LatencyEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency;
            public AudioAdSessionLatency audioAdSessionLatency = null;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType latencyEventType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency webAppStartLatency;

            /* loaded from: classes2.dex */
            public static final class AudioAdSessionLatency extends ExtendableMessageNano<AudioAdSessionLatency> {
                public Timestamps timestamps = null;
                public Context context = null;

                /* loaded from: classes2.dex */
                public static final class Timestamps extends ExtendableMessageNano<Timestamps> {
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
                    public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AudioAdSessionLatency.Context.AndroidMusicPlaybackMode androidMusicPlaybackMode;
                    public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult;

                    public Context() {
                        this.cachedSize = -1;
                    }

                    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult = this.renderResult;
                        if (renderResult != null && renderResult != null) {
                            output.writeInt32(1, renderResult.getNumber());
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AudioAdSessionLatency.Context.AndroidMusicPlaybackMode androidMusicPlaybackMode = this.androidMusicPlaybackMode;
                        if (androidMusicPlaybackMode != null && androidMusicPlaybackMode != null) {
                            output.writeInt32(2, androidMusicPlaybackMode.getNumber());
                        }
                        super.writeTo(output);
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                    public int computeSerializedSize() {
                        int computeSerializedSize = super.computeSerializedSize();
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult = this.renderResult;
                        if (renderResult != null && renderResult != null) {
                            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, renderResult.getNumber());
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AudioAdSessionLatency.Context.AndroidMusicPlaybackMode androidMusicPlaybackMode = this.androidMusicPlaybackMode;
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
                                        this.renderResult = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.forNumber(readInt32);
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
                                    this.androidMusicPlaybackMode = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AudioAdSessionLatency.Context.AndroidMusicPlaybackMode.forNumber(readInt322);
                                } else {
                                    input.rewindToPosition(position2);
                                    storeUnknownField(input, readTag);
                                }
                            }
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
            }

            public LatencyEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType latencyEventType = this.latencyEventType;
                if (latencyEventType != null && latencyEventType != null) {
                    output.writeInt32(1, latencyEventType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency = this.androidListenNowLauncherStartupLatency;
                if (androidListenNowLauncherStartupLatency != null) {
                    output.writeMessageLite(2, androidListenNowLauncherStartupLatency);
                }
                AudioAdSessionLatency audioAdSessionLatency = this.audioAdSessionLatency;
                if (audioAdSessionLatency != null) {
                    output.writeMessage(3, audioAdSessionLatency);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency = this.androidAdaptiveHomeLauncherStartupLatency;
                if (androidAdaptiveHomeLauncherStartupLatency != null) {
                    output.writeMessageLite(4, androidAdaptiveHomeLauncherStartupLatency);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency webAppStartLatency = this.webAppStartLatency;
                if (webAppStartLatency != null) {
                    output.writeMessageLite(5, webAppStartLatency);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType latencyEventType = this.latencyEventType;
                if (latencyEventType != null && latencyEventType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, latencyEventType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency = this.androidListenNowLauncherStartupLatency;
                if (androidListenNowLauncherStartupLatency != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(2, androidListenNowLauncherStartupLatency);
                }
                AudioAdSessionLatency audioAdSessionLatency = this.audioAdSessionLatency;
                if (audioAdSessionLatency != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, audioAdSessionLatency);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency = this.androidAdaptiveHomeLauncherStartupLatency;
                if (androidAdaptiveHomeLauncherStartupLatency != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(4, androidAdaptiveHomeLauncherStartupLatency);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency webAppStartLatency = this.webAppStartLatency;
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
                            this.latencyEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 18) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency androidListenNowLauncherStartupLatency2 = this.androidListenNowLauncherStartupLatency;
                        if (androidListenNowLauncherStartupLatency2 != null) {
                            androidListenNowLauncherStartupLatency = androidListenNowLauncherStartupLatency2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency.Builder) androidListenNowLauncherStartupLatency).build();
                        }
                        this.androidListenNowLauncherStartupLatency = androidListenNowLauncherStartupLatency;
                    } else if (readTag == 26) {
                        if (this.audioAdSessionLatency == null) {
                            this.audioAdSessionLatency = new AudioAdSessionLatency();
                        }
                        input.readMessage(this.audioAdSessionLatency);
                    } else if (readTag == 34) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency androidAdaptiveHomeLauncherStartupLatency2 = this.androidAdaptiveHomeLauncherStartupLatency;
                        if (androidAdaptiveHomeLauncherStartupLatency2 != null) {
                            androidAdaptiveHomeLauncherStartupLatency = androidAdaptiveHomeLauncherStartupLatency2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency.Builder) androidAdaptiveHomeLauncherStartupLatency).build();
                        }
                        this.androidAdaptiveHomeLauncherStartupLatency = androidAdaptiveHomeLauncherStartupLatency;
                    } else if (readTag != 42) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency webAppStartLatency = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency webAppStartLatency2 = this.webAppStartLatency;
                        if (webAppStartLatency2 != null) {
                            webAppStartLatency = webAppStartLatency2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.WebAppStartLatency.Builder) webAppStartLatency).build();
                        }
                        this.webAppStartLatency = webAppStartLatency;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class InnerjamEventInfo extends ExtendableMessageNano<InnerjamEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType innerjamEventType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback internalFeedback;
            public String innerjamPageSessionId = null;
            public String logToken = null;
            public String distilledContextToken = null;

            public InnerjamEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType innerjamEventType = this.innerjamEventType;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback internalFeedback = this.internalFeedback;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType innerjamEventType = this.innerjamEventType;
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback internalFeedback = this.internalFeedback;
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
                            this.innerjamEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 18) {
                        this.innerjamPageSessionId = input.readString();
                    } else if (readTag == 26) {
                        this.logToken = input.readString();
                    } else if (readTag == 34) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback internalFeedback = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback internalFeedback2 = this.internalFeedback;
                        if (internalFeedback2 != null) {
                            internalFeedback = internalFeedback2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InternalFeedback.Builder) internalFeedback).build();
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
        }

        /* loaded from: classes2.dex */
        public static final class SyncEventInfo extends ExtendableMessageNano<SyncEventInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType syncType;
            public Boolean onePushEnabled = null;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfo = new com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[0];

            public SyncEventInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType syncType = this.syncType;
                if (syncType != null && syncType != null) {
                    output.writeInt32(1, syncType.getNumber());
                }
                Boolean bool = this.onePushEnabled;
                if (bool != null) {
                    output.writeBool(2, bool.booleanValue());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr = this.feedSyncInfo;
                if (feedSyncInfoArr != null && feedSyncInfoArr.length > 0) {
                    int i = 0;
                    while (true) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr2 = this.feedSyncInfo;
                        if (i >= feedSyncInfoArr2.length) {
                            break;
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo feedSyncInfo = feedSyncInfoArr2[i];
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
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType syncType = this.syncType;
                if (syncType != null && syncType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, syncType.getNumber());
                }
                Boolean bool = this.onePushEnabled;
                if (bool != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(2, bool.booleanValue());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr = this.feedSyncInfo;
                if (feedSyncInfoArr != null && feedSyncInfoArr.length > 0) {
                    int i = 0;
                    while (true) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr2 = this.feedSyncInfo;
                        if (i >= feedSyncInfoArr2.length) {
                            break;
                        }
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo feedSyncInfo = feedSyncInfoArr2[i];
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
                            this.syncType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType.forNumber(readInt32);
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
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr = this.feedSyncInfo;
                        int length = feedSyncInfoArr == null ? 0 : feedSyncInfoArr.length;
                        int i = repeatedFieldArrayLength + length;
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArr2 = new com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[i];
                        if (length != 0) {
                            System.arraycopy(this.feedSyncInfo, 0, feedSyncInfoArr2, 0, length);
                        }
                        Parser<com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo> parser = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo.parser();
                        while (length < i - 1) {
                            feedSyncInfoArr2[length] = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo) input.readMessageLite(parser);
                            input.readTag();
                            length++;
                        }
                        feedSyncInfoArr2[length] = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo) input.readMessageLite(parser);
                        this.feedSyncInfo = feedSyncInfoArr2;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class AndroidGpmApiUseInfo extends ExtendableMessageNano<AndroidGpmApiUseInfo> {
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType androidGpmApiUseType;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo callingPackageInfo;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo contentProviderEventInfo;
            public MediaBrowserEventInfo mediaBrowserEventInfo = null;
            public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo mediaSessionEventInfo;

            /* loaded from: classes2.dex */
            public static final class MediaBrowserEventInfo extends ExtendableMessageNano<MediaBrowserEventInfo> {
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo browseTreeInfo;
                public com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType mediaBrowserEventType;

                public MediaBrowserEventInfo() {
                    this.cachedSize = -1;
                }

                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType mediaBrowserEventType = this.mediaBrowserEventType;
                    if (mediaBrowserEventType != null && mediaBrowserEventType != null) {
                        output.writeInt32(1, mediaBrowserEventType.getNumber());
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo browseTreeInfo = this.browseTreeInfo;
                    if (browseTreeInfo != null) {
                        output.writeMessageLite(2, browseTreeInfo);
                    }
                    super.writeTo(output);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
                public int computeSerializedSize() {
                    int computeSerializedSize = super.computeSerializedSize();
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType mediaBrowserEventType = this.mediaBrowserEventType;
                    if (mediaBrowserEventType != null && mediaBrowserEventType != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, mediaBrowserEventType.getNumber());
                    }
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo browseTreeInfo = this.browseTreeInfo;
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
                                this.mediaBrowserEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType.forNumber(readInt32);
                            } else {
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                            }
                        } else if (readTag != 18) {
                            if (!super.storeUnknownField(input, readTag)) {
                                return this;
                            }
                        } else {
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo browseTreeInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo.parser());
                            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo browseTreeInfo2 = this.browseTreeInfo;
                            if (browseTreeInfo2 != null) {
                                browseTreeInfo = browseTreeInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo.Builder) browseTreeInfo).build();
                            }
                            this.browseTreeInfo = browseTreeInfo;
                        }
                    }
                }
            }

            public AndroidGpmApiUseInfo() {
                this.cachedSize = -1;
            }

            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public void writeTo(CodedOutputByteBufferNano output) throws IOException {
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType androidGpmApiUseType = this.androidGpmApiUseType;
                if (androidGpmApiUseType != null && androidGpmApiUseType != null) {
                    output.writeInt32(1, androidGpmApiUseType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo callingPackageInfo = this.callingPackageInfo;
                if (callingPackageInfo != null) {
                    output.writeMessageLite(2, callingPackageInfo);
                }
                MediaBrowserEventInfo mediaBrowserEventInfo = this.mediaBrowserEventInfo;
                if (mediaBrowserEventInfo != null) {
                    output.writeMessage(3, mediaBrowserEventInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo mediaSessionEventInfo = this.mediaSessionEventInfo;
                if (mediaSessionEventInfo != null) {
                    output.writeMessageLite(4, mediaSessionEventInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo contentProviderEventInfo = this.contentProviderEventInfo;
                if (contentProviderEventInfo != null) {
                    output.writeMessageLite(5, contentProviderEventInfo);
                }
                super.writeTo(output);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
            public int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType androidGpmApiUseType = this.androidGpmApiUseType;
                if (androidGpmApiUseType != null && androidGpmApiUseType != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, androidGpmApiUseType.getNumber());
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo callingPackageInfo = this.callingPackageInfo;
                if (callingPackageInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(2, callingPackageInfo);
                }
                MediaBrowserEventInfo mediaBrowserEventInfo = this.mediaBrowserEventInfo;
                if (mediaBrowserEventInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, mediaBrowserEventInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo mediaSessionEventInfo = this.mediaSessionEventInfo;
                if (mediaSessionEventInfo != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(4, mediaSessionEventInfo);
                }
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo contentProviderEventInfo = this.contentProviderEventInfo;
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
                            this.androidGpmApiUseType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType.forNumber(readInt32);
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                        }
                    } else if (readTag == 18) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo callingPackageInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo callingPackageInfo2 = this.callingPackageInfo;
                        if (callingPackageInfo2 != null) {
                            callingPackageInfo = callingPackageInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.Builder) callingPackageInfo).build();
                        }
                        this.callingPackageInfo = callingPackageInfo;
                    } else if (readTag == 26) {
                        if (this.mediaBrowserEventInfo == null) {
                            this.mediaBrowserEventInfo = new MediaBrowserEventInfo();
                        }
                        input.readMessage(this.mediaBrowserEventInfo);
                    } else if (readTag == 34) {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo mediaSessionEventInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo mediaSessionEventInfo2 = this.mediaSessionEventInfo;
                        if (mediaSessionEventInfo2 != null) {
                            mediaSessionEventInfo = mediaSessionEventInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.Builder) mediaSessionEventInfo).build();
                        }
                        this.mediaSessionEventInfo = mediaSessionEventInfo;
                    } else if (readTag != 42) {
                        if (!super.storeUnknownField(input, readTag)) {
                            return this;
                        }
                    } else {
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo contentProviderEventInfo = (com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo) input.readMessageLite(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.parser());
                        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo contentProviderEventInfo2 = this.contentProviderEventInfo;
                        if (contentProviderEventInfo2 != null) {
                            contentProviderEventInfo = contentProviderEventInfo2.toBuilder().mergeFrom((com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.Builder) contentProviderEventInfo).build();
                        }
                        this.contentProviderEventInfo = contentProviderEventInfo;
                    }
                }
            }
        }
    }
}
