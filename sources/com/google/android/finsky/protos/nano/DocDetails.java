package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.DocDetails;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import com.google.wireless.android.finsky.dfe.apps.proto2api.DeveloperDetails;
import com.google.wireless.android.finsky.dfe.apps.proto2api.SubscriptionDetails;
import com.google.wireless.android.finsky.dfe.books.proto2api.BookSeriesDetails;
import com.google.wireless.android.finsky.dfe.music.proto2api.AlbumDetails;
import com.google.wireless.android.finsky.dfe.music.proto2api.ArtistDetails;
import com.google.wireless.android.finsky.dfe.music.proto2api.SongDetails;
import com.google.wireless.android.finsky.dfe.newsstand.proto2api.MagazineDetails;
import com.google.wireless.android.finsky.dfe.video.proto2api.TvShowDetails;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class DocDetails {

    /* loaded from: classes.dex */
    public static final class DocumentDetails extends ExtendableMessageNano<DocumentDetails> {
        public com.google.wireless.android.finsky.dfe.music.proto2api.AlbumDetails albumDetails;

        public com.google.android.finsky.protos.nano.AppDetails appDetails;

        public com.google.wireless.android.finsky.dfe.music.proto2api.ArtistDetails artistDetails;

        public com.google.android.finsky.protos.nano.BookDetails bookDetails;

        public com.google.wireless.android.finsky.dfe.books.proto2api.BookSeriesDetails bookSeriesDetails;

        public com.google.wireless.android.finsky.dfe.apps.proto2api.DeveloperDetails developerDetails;

        public com.google.wireless.android.finsky.dfe.newsstand.proto2api.MagazineDetails magazineDetails;

        public DocDetails.PersonDetails personDetails;

        public com.google.wireless.android.finsky.dfe.music.proto2api.SongDetails songDetails;

        public com.google.wireless.android.finsky.dfe.apps.proto2api.SubscriptionDetails subscriptionDetails;

        public DocDetails.TalentDetails talentDetails;

        public com.google.android.finsky.protos.nano.TvEpisodeDetails tvEpisodeDetails;

        public com.google.android.finsky.protos.nano.TvSeasonDetails tvSeasonDetails;

        public com.google.wireless.android.finsky.dfe.video.proto2api.TvShowDetails tvShowDetails;

        public com.google.protobuf.nano.FieldArray unknownFieldData;

        public com.google.android.finsky.protos.nano.VideoDetails videoDetails;






        public int cachedSize;















        public DocumentDetails() {
            clear();
        }

        public DocumentDetails clear() {
            this.appDetails = null;
            this.albumDetails = null;
            this.artistDetails = null;
            this.songDetails = null;
            this.bookDetails = null;
            this.videoDetails = null;
            this.subscriptionDetails = null;
            this.magazineDetails = null;
            this.tvShowDetails = null;
            this.tvSeasonDetails = null;
            this.tvEpisodeDetails = null;
            this.personDetails = null;
            this.talentDetails = null;
            this.developerDetails = null;
            this.bookSeriesDetails = null;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof DocumentDetails) {
                DocumentDetails documentDetails = (DocumentDetails) o;
                AppDetails appDetails = this.appDetails;
                if (appDetails == null) {
                    if (documentDetails.appDetails != null) {
                        return false;
                    }
                } else if (!appDetails.equals(documentDetails.appDetails)) {
                    return false;
                }
                AlbumDetails albumDetails = this.albumDetails;
                if (albumDetails == null) {
                    if (documentDetails.albumDetails != null) {
                        return false;
                    }
                } else if (!albumDetails.equals(documentDetails.albumDetails)) {
                    return false;
                }
                ArtistDetails artistDetails = this.artistDetails;
                if (artistDetails == null) {
                    if (documentDetails.artistDetails != null) {
                        return false;
                    }
                } else if (!artistDetails.equals(documentDetails.artistDetails)) {
                    return false;
                }
                SongDetails songDetails = this.songDetails;
                if (songDetails == null) {
                    if (documentDetails.songDetails != null) {
                        return false;
                    }
                } else if (!songDetails.equals(documentDetails.songDetails)) {
                    return false;
                }
                BookDetails bookDetails = this.bookDetails;
                if (bookDetails == null) {
                    if (documentDetails.bookDetails != null) {
                        return false;
                    }
                } else if (!bookDetails.equals(documentDetails.bookDetails)) {
                    return false;
                }
                VideoDetails videoDetails = this.videoDetails;
                if (videoDetails == null) {
                    if (documentDetails.videoDetails != null) {
                        return false;
                    }
                } else if (!videoDetails.equals(documentDetails.videoDetails)) {
                    return false;
                }
                SubscriptionDetails subscriptionDetails = this.subscriptionDetails;
                if (subscriptionDetails == null) {
                    if (documentDetails.subscriptionDetails != null) {
                        return false;
                    }
                } else if (!subscriptionDetails.equals(documentDetails.subscriptionDetails)) {
                    return false;
                }
                MagazineDetails magazineDetails = this.magazineDetails;
                if (magazineDetails == null) {
                    if (documentDetails.magazineDetails != null) {
                        return false;
                    }
                } else if (!magazineDetails.equals(documentDetails.magazineDetails)) {
                    return false;
                }
                TvShowDetails tvShowDetails = this.tvShowDetails;
                if (tvShowDetails == null) {
                    if (documentDetails.tvShowDetails != null) {
                        return false;
                    }
                } else if (!tvShowDetails.equals(documentDetails.tvShowDetails)) {
                    return false;
                }
                TvSeasonDetails tvSeasonDetails = this.tvSeasonDetails;
                if (tvSeasonDetails == null) {
                    if (documentDetails.tvSeasonDetails != null) {
                        return false;
                    }
                } else if (!tvSeasonDetails.equals(documentDetails.tvSeasonDetails)) {
                    return false;
                }
                TvEpisodeDetails tvEpisodeDetails = this.tvEpisodeDetails;
                if (tvEpisodeDetails == null) {
                    if (documentDetails.tvEpisodeDetails != null) {
                        return false;
                    }
                } else if (!tvEpisodeDetails.equals(documentDetails.tvEpisodeDetails)) {
                    return false;
                }
                DocDetails.PersonDetails personDetails = this.personDetails;
                if (personDetails == null) {
                    if (documentDetails.personDetails != null) {
                        return false;
                    }
                } else if (!personDetails.equals(documentDetails.personDetails)) {
                    return false;
                }
                TalentDetails talentDetails = this.talentDetails;
                if (talentDetails == null) {
                    if (documentDetails.talentDetails != null) {
                        return false;
                    }
                } else if (!talentDetails.equals(documentDetails.talentDetails)) {
                    return false;
                }
                DeveloperDetails developerDetails = this.developerDetails;
                if (developerDetails == null) {
                    if (documentDetails.developerDetails != null) {
                        return false;
                    }
                } else if (!developerDetails.equals(documentDetails.developerDetails)) {
                    return false;
                }
                BookSeriesDetails bookSeriesDetails = this.bookSeriesDetails;
                if (bookSeriesDetails == null) {
                    if (documentDetails.bookSeriesDetails != null) {
                        return false;
                    }
                } else if (!bookSeriesDetails.equals(documentDetails.bookSeriesDetails)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return documentDetails.unknownFieldData == null || documentDetails.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(documentDetails.unknownFieldData);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = 527 + getClass().getName().hashCode();
            AppDetails appDetails = this.appDetails;
            int i = 0;
            int hashCode2 = (hashCode * 31) + (appDetails == null ? 0 : appDetails.hashCode());
            AlbumDetails albumDetails = this.albumDetails;
            int hashCode3 = (hashCode2 * 31) + (albumDetails == null ? 0 : albumDetails.hashCode());
            ArtistDetails artistDetails = this.artistDetails;
            int hashCode4 = (hashCode3 * 31) + (artistDetails == null ? 0 : artistDetails.hashCode());
            SongDetails songDetails = this.songDetails;
            int hashCode5 = (hashCode4 * 31) + (songDetails == null ? 0 : songDetails.hashCode());
            BookDetails bookDetails = this.bookDetails;
            int hashCode6 = (hashCode5 * 31) + (bookDetails == null ? 0 : bookDetails.hashCode());
            VideoDetails videoDetails = this.videoDetails;
            int hashCode7 = (hashCode6 * 31) + (videoDetails == null ? 0 : videoDetails.hashCode());
            SubscriptionDetails subscriptionDetails = this.subscriptionDetails;
            int hashCode8 = (hashCode7 * 31) + (subscriptionDetails == null ? 0 : subscriptionDetails.hashCode());
            MagazineDetails magazineDetails = this.magazineDetails;
            int hashCode9 = (hashCode8 * 31) + (magazineDetails == null ? 0 : magazineDetails.hashCode());
            TvShowDetails tvShowDetails = this.tvShowDetails;
            int hashCode10 = (hashCode9 * 31) + (tvShowDetails == null ? 0 : tvShowDetails.hashCode());
            TvSeasonDetails tvSeasonDetails = this.tvSeasonDetails;
            int hashCode11 = (hashCode10 * 31) + (tvSeasonDetails == null ? 0 : tvSeasonDetails.hashCode());
            TvEpisodeDetails tvEpisodeDetails = this.tvEpisodeDetails;
            int hashCode12 = (hashCode11 * 31) + (tvEpisodeDetails == null ? 0 : tvEpisodeDetails.hashCode());
            DocDetails.PersonDetails personDetails = this.personDetails;
            int hashCode13 = (hashCode12 * 31) + (personDetails == null ? 0 : personDetails.hashCode());
            TalentDetails talentDetails = this.talentDetails;
            int hashCode14 = (hashCode13 * 31) + (talentDetails == null ? 0 : talentDetails.hashCode());
            DeveloperDetails developerDetails = this.developerDetails;
            int hashCode15 = (hashCode14 * 31) + (developerDetails == null ? 0 : developerDetails.hashCode());
            BookSeriesDetails bookSeriesDetails = this.bookSeriesDetails;
            int hashCode16 = ((hashCode15 * 31) + (bookSeriesDetails == null ? 0 : bookSeriesDetails.hashCode())) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode16 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            AppDetails appDetails = this.appDetails;
            if (appDetails != null) {
                output.writeMessage(1, appDetails);
            }
            AlbumDetails albumDetails = this.albumDetails;
            if (albumDetails != null) {
                output.writeMessageLite(2, albumDetails);
            }
            ArtistDetails artistDetails = this.artistDetails;
            if (artistDetails != null) {
                output.writeMessageLite(3, artistDetails);
            }
            SongDetails songDetails = this.songDetails;
            if (songDetails != null) {
                output.writeMessageLite(4, songDetails);
            }
            BookDetails bookDetails = this.bookDetails;
            if (bookDetails != null) {
                output.writeMessage(5, bookDetails);
            }
            VideoDetails videoDetails = this.videoDetails;
            if (videoDetails != null) {
                output.writeMessage(6, videoDetails);
            }
            SubscriptionDetails subscriptionDetails = this.subscriptionDetails;
            if (subscriptionDetails != null) {
                output.writeMessageLite(7, subscriptionDetails);
            }
            MagazineDetails magazineDetails = this.magazineDetails;
            if (magazineDetails != null) {
                output.writeMessageLite(8, magazineDetails);
            }
            TvShowDetails tvShowDetails = this.tvShowDetails;
            if (tvShowDetails != null) {
                output.writeMessageLite(9, tvShowDetails);
            }
            TvSeasonDetails tvSeasonDetails = this.tvSeasonDetails;
            if (tvSeasonDetails != null) {
                output.writeMessage(10, tvSeasonDetails);
            }
            TvEpisodeDetails tvEpisodeDetails = this.tvEpisodeDetails;
            if (tvEpisodeDetails != null) {
                output.writeMessage(11, tvEpisodeDetails);
            }
            DocDetails.PersonDetails personDetails = this.personDetails;
            if (personDetails != null) {
                output.writeMessageLite(12, personDetails);
            }
            TalentDetails talentDetails = this.talentDetails;
            if (talentDetails != null) {
                output.writeMessage(13, talentDetails);
            }
            DeveloperDetails developerDetails = this.developerDetails;
            if (developerDetails != null) {
                output.writeMessageLite(14, developerDetails);
            }
            BookSeriesDetails bookSeriesDetails = this.bookSeriesDetails;
            if (bookSeriesDetails != null) {
                output.writeMessageLite(15, bookSeriesDetails);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            AppDetails appDetails = this.appDetails;
            if (appDetails != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, appDetails);
            }
            AlbumDetails albumDetails = this.albumDetails;
            if (albumDetails != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(2, albumDetails);
            }
            ArtistDetails artistDetails = this.artistDetails;
            if (artistDetails != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(3, artistDetails);
            }
            SongDetails songDetails = this.songDetails;
            if (songDetails != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(4, songDetails);
            }
            BookDetails bookDetails = this.bookDetails;
            if (bookDetails != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, bookDetails);
            }
            VideoDetails videoDetails = this.videoDetails;
            if (videoDetails != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, videoDetails);
            }
            SubscriptionDetails subscriptionDetails = this.subscriptionDetails;
            if (subscriptionDetails != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(7, subscriptionDetails);
            }
            MagazineDetails magazineDetails = this.magazineDetails;
            if (magazineDetails != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(8, magazineDetails);
            }
            TvShowDetails tvShowDetails = this.tvShowDetails;
            if (tvShowDetails != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(9, tvShowDetails);
            }
            TvSeasonDetails tvSeasonDetails = this.tvSeasonDetails;
            if (tvSeasonDetails != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(10, tvSeasonDetails);
            }
            TvEpisodeDetails tvEpisodeDetails = this.tvEpisodeDetails;
            if (tvEpisodeDetails != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(11, tvEpisodeDetails);
            }
            DocDetails.PersonDetails personDetails = this.personDetails;
            if (personDetails != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(12, personDetails);
            }
            TalentDetails talentDetails = this.talentDetails;
            if (talentDetails != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(13, talentDetails);
            }
            DeveloperDetails developerDetails = this.developerDetails;
            if (developerDetails != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(14, developerDetails);
            }
            BookSeriesDetails bookSeriesDetails = this.bookSeriesDetails;
            if (bookSeriesDetails != null) {
                return computeSerializedSize + CodedOutputStream.computeMessageSize(15, bookSeriesDetails);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public DocumentDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 10:
                        if (this.appDetails == null) {
                            this.appDetails = new AppDetails();
                        }
                        input.readMessage(this.appDetails);
                        break;
                    case 18:
                        AlbumDetails albumDetails = (AlbumDetails) input.readMessageLite(AlbumDetails.parser());
                        AlbumDetails albumDetails2 = this.albumDetails;
                        if (albumDetails2 != null) {
                            albumDetails = albumDetails2;
                        }
                        this.albumDetails = albumDetails;
                        break;
                    case 26:
                        ArtistDetails artistDetails = (ArtistDetails) input.readMessageLite(ArtistDetails.parser());
                        ArtistDetails artistDetails2 = this.artistDetails;
                        if (artistDetails2 != null) {
                            artistDetails = artistDetails2;
                        }
                        this.artistDetails = artistDetails;
                        break;
                    case 34:
                        SongDetails songDetails = (SongDetails) input.readMessageLite(SongDetails.parser());
                        SongDetails songDetails2 = this.songDetails;
                        if (songDetails2 != null) {
                            songDetails = songDetails2;
                        }
                        this.songDetails = songDetails;
                        break;
                    case 42:
                        if (this.bookDetails == null) {
                            this.bookDetails = new BookDetails();
                        }
                        input.readMessage(this.bookDetails);
                        break;
                    case 50:
                        if (this.videoDetails == null) {
                            this.videoDetails = new VideoDetails();
                        }
                        input.readMessage(this.videoDetails);
                        break;
                    case 58:
                        SubscriptionDetails subscriptionDetails = (SubscriptionDetails) input.readMessageLite(SubscriptionDetails.parser());
                        SubscriptionDetails subscriptionDetails2 = this.subscriptionDetails;
                        if (subscriptionDetails2 != null) {
                            subscriptionDetails = subscriptionDetails2;
                        }
                        this.subscriptionDetails = subscriptionDetails;
                        break;
                    case 66:
                        MagazineDetails magazineDetails = (MagazineDetails) input.readMessageLite(MagazineDetails.parser());
                        MagazineDetails magazineDetails2 = this.magazineDetails;
                        if (magazineDetails2 != null) {
                            magazineDetails = magazineDetails2;
                        }
                        this.magazineDetails = magazineDetails;
                        break;
                    case 74:
                        TvShowDetails tvShowDetails = (TvShowDetails) input.readMessageLite(TvShowDetails.parser());
                        TvShowDetails tvShowDetails2 = this.tvShowDetails;
                        if (tvShowDetails2 != null) {
                            tvShowDetails = tvShowDetails2;
                        }
                        this.tvShowDetails = tvShowDetails;
                        break;
                    case 82:
                        if (this.tvSeasonDetails == null) {
                            this.tvSeasonDetails = new TvSeasonDetails();
                        }
                        input.readMessage(this.tvSeasonDetails);
                        break;
                    case 90:
                        if (this.tvEpisodeDetails == null) {
                            this.tvEpisodeDetails = new TvEpisodeDetails();
                        }
                        input.readMessage(this.tvEpisodeDetails);
                        break;
                    case 98:
                        DocDetails.PersonDetails personDetails = (DocDetails.PersonDetails) input.readMessageLite(DocDetails.PersonDetails.parser());
                        DocDetails.PersonDetails personDetails2 = this.personDetails;
                        if (personDetails2 != null) {
                            personDetails = personDetails2;
                        }
                        this.personDetails = personDetails;
                        break;
                    case 106:
                        if (this.talentDetails == null) {
                            this.talentDetails = new TalentDetails();
                        }
                        input.readMessage(this.talentDetails);
                        break;
                    case 114:
                        DeveloperDetails developerDetails = (DeveloperDetails) input.readMessageLite(DeveloperDetails.parser());
                        DeveloperDetails developerDetails2 = this.developerDetails;
                        if (developerDetails2 != null) {
                            developerDetails = developerDetails2;
                        }
                        this.developerDetails = developerDetails;
                        break;
                    case 122:
                        BookSeriesDetails bookSeriesDetails = (BookSeriesDetails) input.readMessageLite(BookSeriesDetails.parser());
                        BookSeriesDetails bookSeriesDetails2 = this.bookSeriesDetails;
                        if (bookSeriesDetails2 != null) {
                            bookSeriesDetails = bookSeriesDetails2;
                        }
                        this.bookSeriesDetails = bookSeriesDetails;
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

    /* loaded from: classes.dex */
    public static final class TalentDetails extends ExtendableMessageNano<TalentDetails> {
        public DocDetails.TalentExternalLinks externalLinks;

        public java.lang.Integer primaryRoleId_;

        public com.google.protobuf.nano.FieldArray unknownFieldData;

        public int bitField0_;

        public int cachedSize;







        public TalentDetails() {
            clear();
        }

        public TalentDetails clear() {
            this.bitField0_ = 0;
            this.externalLinks = null;
            this.primaryRoleId_ = Common.TalentRole.Id.UNDEFINED == null ? null : Integer.valueOf(Common.TalentRole.Id.UNDEFINED.getNumber());
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof TalentDetails) {
                TalentDetails talentDetails = (TalentDetails) o;
                TalentExternalLinks talentExternalLinks = this.externalLinks;
                if (talentExternalLinks == null) {
                    if (talentDetails.externalLinks != null) {
                        return false;
                    }
                } else if (!talentExternalLinks.equals(talentDetails.externalLinks)) {
                    return false;
                }
                if ((this.bitField0_ & 1) == (talentDetails.bitField0_ & 1) && this.primaryRoleId_ == talentDetails.primaryRoleId_) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return talentDetails.unknownFieldData == null || talentDetails.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(talentDetails.unknownFieldData);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = 527 + getClass().getName().hashCode();
            TalentExternalLinks talentExternalLinks = this.externalLinks;
            int i = 0;
            int hashCode2 = (hashCode * 31) + (talentExternalLinks == null ? 0 : talentExternalLinks.hashCode());
            Integer num = this.primaryRoleId_;
            if (num != null) {
                hashCode2 = (hashCode2 * 31) + num.intValue();
            }
            int i2 = hashCode2 * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return i2 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            Integer num;
            TalentExternalLinks talentExternalLinks = this.externalLinks;
            if (talentExternalLinks != null) {
                output.writeMessage(1, talentExternalLinks);
            }
            if ((this.bitField0_ & 1) != 0 && (num = this.primaryRoleId_) != null) {
                output.writeInt32(2, num.intValue());
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            Integer num;
            int computeSerializedSize = super.computeSerializedSize();
            TalentExternalLinks talentExternalLinks = this.externalLinks;
            if (talentExternalLinks != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, talentExternalLinks);
            }
            if ((this.bitField0_ & 1) != 0 && (num = this.primaryRoleId_) != null) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, num.intValue());
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public TalentDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    if (this.externalLinks == null) {
                        this.externalLinks = new TalentExternalLinks();
                    }
                    input.readMessage(this.externalLinks);
                } else if (readTag != 16) {
                    if (!super.storeUnknownField(input, readTag)) {
                        return this;
                    }
                } else {
                    this.bitField0_ |= 1;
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
                            this.primaryRoleId_ = Integer.valueOf(readInt32);
                            this.bitField0_ |= 1;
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

    /* loaded from: classes.dex */
    public static final class TalentExternalLinks extends ExtendableMessageNano<TalentExternalLinks> {
        public com.google.android.finsky.protos.nano.Link googlePlusProfileUrl;

        public com.google.protobuf.nano.FieldArray unknownFieldData;

        public com.google.android.finsky.protos.nano.Link[] websiteUrl;

        public com.google.android.finsky.protos.nano.Link youtubeChannelUrl;

        public int cachedSize;








        public TalentExternalLinks() {
            clear();
        }

        public TalentExternalLinks clear() {
            this.websiteUrl = Link.emptyArray();
            this.googlePlusProfileUrl = null;
            this.youtubeChannelUrl = null;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof TalentExternalLinks) {
                TalentExternalLinks talentExternalLinks = (TalentExternalLinks) o;
                if (InternalNano.equals(this.websiteUrl, talentExternalLinks.websiteUrl)) {
                    Link link = this.googlePlusProfileUrl;
                    if (link == null) {
                        if (talentExternalLinks.googlePlusProfileUrl != null) {
                            return false;
                        }
                    } else if (!link.equals(talentExternalLinks.googlePlusProfileUrl)) {
                        return false;
                    }
                    Link link2 = this.youtubeChannelUrl;
                    if (link2 == null) {
                        if (talentExternalLinks.youtubeChannelUrl != null) {
                            return false;
                        }
                    } else if (!link2.equals(talentExternalLinks.youtubeChannelUrl)) {
                        return false;
                    }
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return talentExternalLinks.unknownFieldData == null || talentExternalLinks.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(talentExternalLinks.unknownFieldData);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = ((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.websiteUrl);
            Link link = this.googlePlusProfileUrl;
            int i = 0;
            int hashCode2 = (hashCode * 31) + (link == null ? 0 : link.hashCode());
            Link link2 = this.youtubeChannelUrl;
            int hashCode3 = ((hashCode2 * 31) + (link2 == null ? 0 : link2.hashCode())) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode3 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            Link[] linkArr = this.websiteUrl;
            if (linkArr != null && linkArr.length > 0) {
                int i = 0;
                while (true) {
                    Link[] linkArr2 = this.websiteUrl;
                    if (i >= linkArr2.length) {
                        break;
                    }
                    Link link = linkArr2[i];
                    if (link != null) {
                        output.writeMessage(1, link);
                    }
                    i++;
                }
            }
            Link link2 = this.googlePlusProfileUrl;
            if (link2 != null) {
                output.writeMessage(2, link2);
            }
            Link link3 = this.youtubeChannelUrl;
            if (link3 != null) {
                output.writeMessage(3, link3);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            Link[] linkArr = this.websiteUrl;
            if (linkArr != null && linkArr.length > 0) {
                int i = 0;
                while (true) {
                    Link[] linkArr2 = this.websiteUrl;
                    if (i >= linkArr2.length) {
                        break;
                    }
                    Link link = linkArr2[i];
                    if (link != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, link);
                    }
                    i++;
                }
            }
            Link link2 = this.googlePlusProfileUrl;
            if (link2 != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, link2);
            }
            Link link3 = this.youtubeChannelUrl;
            if (link3 != null) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, link3);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public TalentExternalLinks mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                    Link[] linkArr = this.websiteUrl;
                    int length = linkArr == null ? 0 : linkArr.length;
                    int i = repeatedFieldArrayLength + length;
                    Link[] linkArr2 = new Link[i];
                    if (length != 0) {
                        System.arraycopy(this.websiteUrl, 0, linkArr2, 0, length);
                    }
                    while (length < i - 1) {
                        linkArr2[length] = new Link();
                        input.readMessage(linkArr2[length]);
                        input.readTag();
                        length++;
                    }
                    linkArr2[length] = new Link();
                    input.readMessage(linkArr2[length]);
                    this.websiteUrl = linkArr2;
                } else if (readTag == 18) {
                    if (this.googlePlusProfileUrl == null) {
                        this.googlePlusProfileUrl = new Link();
                    }
                    input.readMessage(this.googlePlusProfileUrl);
                } else if (readTag != 26) {
                    if (!super.storeUnknownField(input, readTag)) {
                        return this;
                    }
                } else {
                    if (this.youtubeChannelUrl == null) {
                        this.youtubeChannelUrl = new Link();
                    }
                    input.readMessage(this.youtubeChannelUrl);
                }
            }
        }
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class PersonDetails extends ExtendableMessageNano<PersonDetails> {
        public PersonDetails clear() {
            return this;
        }

        @Override
        public PersonDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class ProductDetails extends ExtendableMessageNano<ProductDetails> {
        public ProductDetails clear() {
            return this;
        }

        @Override
        public ProductDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
