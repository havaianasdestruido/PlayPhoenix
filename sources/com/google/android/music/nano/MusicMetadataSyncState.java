package com.google.android.music.nano;

import android.support.v4.app.NotificationCompat;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.MessageNano;
import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class MusicMetadataSyncState {

    /* loaded from: classes2.dex */
    public static final class ClientSyncState extends ExtendableMessageNano<ClientSyncState> {

        public int cachedSize;














        private int bitField0_ = 0;
        private int remoteAccount_ = 0;
        private long remoteTrackVersion_ = 0;
        private long remotePlaylistVersion_ = 0;
        private long remotePlentryVersion_ = 0;
        private String etagTrack_ = "";
        private String etagPlaylist_ = "";
        private String etagPlaylistEntry_ = "";
        private long remoteRadioStationVersion_ = 0;
        private long remoteBlacklistItemVersion_ = 0;
        private String remotePodcastEpisodeToken_ = "";
        private String remotePodcastSeriesToken_ = "";

        public int getRemoteAccount() {
            return this.remoteAccount_;
        }

        public boolean hasRemoteAccount() {
            return (this.bitField0_ & 1) != 0;
        }

        public ClientSyncState setRemoteAccount(int value) {
            this.bitField0_ |= 1;
            this.remoteAccount_ = value;
            return this;
        }

        public long getRemoteTrackVersion() {
            return this.remoteTrackVersion_;
        }

        public boolean hasRemoteTrackVersion() {
            return (this.bitField0_ & 2) != 0;
        }

        public ClientSyncState setRemoteTrackVersion(long value) {
            this.bitField0_ |= 2;
            this.remoteTrackVersion_ = value;
            return this;
        }

        public long getRemotePlaylistVersion() {
            return this.remotePlaylistVersion_;
        }

        public boolean hasRemotePlaylistVersion() {
            return (this.bitField0_ & 4) != 0;
        }

        public ClientSyncState setRemotePlaylistVersion(long value) {
            this.bitField0_ |= 4;
            this.remotePlaylistVersion_ = value;
            return this;
        }

        public long getRemotePlentryVersion() {
            return this.remotePlentryVersion_;
        }

        public boolean hasRemotePlentryVersion() {
            return (this.bitField0_ & 8) != 0;
        }

        public ClientSyncState setRemotePlentryVersion(long value) {
            this.bitField0_ |= 8;
            this.remotePlentryVersion_ = value;
            return this;
        }

        public String getEtagTrack() {
            return this.etagTrack_;
        }

        public boolean hasEtagTrack() {
            return (this.bitField0_ & 16) != 0;
        }

        public ClientSyncState clearEtagTrack() {
            this.etagTrack_ = "";
            this.bitField0_ &= -17;
            return this;
        }

        public ClientSyncState setEtagTrack(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 16;
            this.etagTrack_ = value;
            return this;
        }

        public String getEtagPlaylist() {
            return this.etagPlaylist_;
        }

        public boolean hasEtagPlaylist() {
            return (this.bitField0_ & 32) != 0;
        }

        public ClientSyncState clearEtagPlaylist() {
            this.etagPlaylist_ = "";
            this.bitField0_ &= -33;
            return this;
        }

        public ClientSyncState setEtagPlaylist(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 32;
            this.etagPlaylist_ = value;
            return this;
        }

        public String getEtagPlaylistEntry() {
            return this.etagPlaylistEntry_;
        }

        public boolean hasEtagPlaylistEntry() {
            return (this.bitField0_ & 64) != 0;
        }

        public ClientSyncState clearEtagPlaylistEntry() {
            this.etagPlaylistEntry_ = "";
            this.bitField0_ &= -65;
            return this;
        }

        public ClientSyncState setEtagPlaylistEntry(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 64;
            this.etagPlaylistEntry_ = value;
            return this;
        }

        public long getRemoteRadioStationVersion() {
            return this.remoteRadioStationVersion_;
        }

        public boolean hasRemoteRadioStationVersion() {
            return (this.bitField0_ & 128) != 0;
        }

        public ClientSyncState setRemoteRadioStationVersion(long value) {
            this.bitField0_ |= 128;
            this.remoteRadioStationVersion_ = value;
            return this;
        }

        public long getRemoteBlacklistItemVersion() {
            return this.remoteBlacklistItemVersion_;
        }

        public boolean hasRemoteBlacklistItemVersion() {
            return (this.bitField0_ & 256) != 0;
        }

        public ClientSyncState setRemoteBlacklistItemVersion(long value) {
            this.bitField0_ |= 256;
            this.remoteBlacklistItemVersion_ = value;
            return this;
        }

        public String getRemotePodcastEpisodeToken() {
            return this.remotePodcastEpisodeToken_;
        }

        public boolean hasRemotePodcastEpisodeToken() {
            return (this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0;
        }

        public ClientSyncState clearRemotePodcastEpisodeToken() {
            this.remotePodcastEpisodeToken_ = "";
            this.bitField0_ &= -513;
            return this;
        }

        public ClientSyncState setRemotePodcastEpisodeToken(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
            this.remotePodcastEpisodeToken_ = value;
            return this;
        }

        public String getRemotePodcastSeriesToken() {
            return this.remotePodcastSeriesToken_;
        }

        public boolean hasRemotePodcastSeriesToken() {
            return (this.bitField0_ & 1024) != 0;
        }

        public ClientSyncState clearRemotePodcastSeriesToken() {
            this.remotePodcastSeriesToken_ = "";
            this.bitField0_ &= -1025;
            return this;
        }

        public ClientSyncState setRemotePodcastSeriesToken(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 1024;
            this.remotePodcastSeriesToken_ = value;
            return this;
        }

        public ClientSyncState() {
            this.cachedSize = -1;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                output.writeInt32(1, this.remoteAccount_);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeInt64(2, this.remoteTrackVersion_);
            }
            if ((this.bitField0_ & 4) != 0) {
                output.writeInt64(3, this.remotePlaylistVersion_);
            }
            if ((this.bitField0_ & 8) != 0) {
                output.writeInt64(4, this.remotePlentryVersion_);
            }
            if ((this.bitField0_ & 16) != 0) {
                output.writeString(5, this.etagTrack_);
            }
            if ((this.bitField0_ & 32) != 0) {
                output.writeString(6, this.etagPlaylist_);
            }
            if ((this.bitField0_ & 64) != 0) {
                output.writeString(7, this.etagPlaylistEntry_);
            }
            if ((this.bitField0_ & 128) != 0) {
                output.writeInt64(8, this.remoteRadioStationVersion_);
            }
            if ((this.bitField0_ & 256) != 0) {
                output.writeInt64(9, this.remoteBlacklistItemVersion_);
            }
            if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
                output.writeString(10, this.remotePodcastEpisodeToken_);
            }
            if ((this.bitField0_ & 1024) != 0) {
                output.writeString(11, this.remotePodcastSeriesToken_);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            if ((this.bitField0_ & 1) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, this.remoteAccount_);
            }
            if ((this.bitField0_ & 2) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(2, this.remoteTrackVersion_);
            }
            if ((this.bitField0_ & 4) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(3, this.remotePlaylistVersion_);
            }
            if ((this.bitField0_ & 8) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, this.remotePlentryVersion_);
            }
            if ((this.bitField0_ & 16) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.etagTrack_);
            }
            if ((this.bitField0_ & 32) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.etagPlaylist_);
            }
            if ((this.bitField0_ & 64) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, this.etagPlaylistEntry_);
            }
            if ((this.bitField0_ & 128) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(8, this.remoteRadioStationVersion_);
            }
            if ((this.bitField0_ & 256) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(9, this.remoteBlacklistItemVersion_);
            }
            if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(10, this.remotePodcastEpisodeToken_);
            }
            if ((this.bitField0_ & 1024) != 0) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(11, this.remotePodcastSeriesToken_);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public ClientSyncState mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.remoteAccount_ = input.readInt32();
                        this.bitField0_ |= 1;
                        break;
                    case 16:
                        this.remoteTrackVersion_ = input.readInt64();
                        this.bitField0_ |= 2;
                        break;
                    case 24:
                        this.remotePlaylistVersion_ = input.readInt64();
                        this.bitField0_ |= 4;
                        break;
                    case 32:
                        this.remotePlentryVersion_ = input.readInt64();
                        this.bitField0_ |= 8;
                        break;
                    case 42:
                        this.etagTrack_ = input.readString();
                        this.bitField0_ |= 16;
                        break;
                    case 50:
                        this.etagPlaylist_ = input.readString();
                        this.bitField0_ |= 32;
                        break;
                    case 58:
                        this.etagPlaylistEntry_ = input.readString();
                        this.bitField0_ |= 64;
                        break;
                    case 64:
                        this.remoteRadioStationVersion_ = input.readInt64();
                        this.bitField0_ |= 128;
                        break;
                    case 72:
                        this.remoteBlacklistItemVersion_ = input.readInt64();
                        this.bitField0_ |= 256;
                        break;
                    case 82:
                        this.remotePodcastEpisodeToken_ = input.readString();
                        this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                        break;
                    case 90:
                        this.remotePodcastSeriesToken_ = input.readString();
                        this.bitField0_ |= 1024;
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

        public static ClientSyncState parseFrom(byte[] data) throws InvalidProtocolBufferNanoException {
            return (ClientSyncState) MessageNano.mergeFrom(new ClientSyncState(), data);
        }
    }
}
