package com.google.android.finsky.protos.nano;

import android.support.v4.app.NotificationCompat;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.wireless.android.finsky.dfe.books.BookSeriesSubscriptionDetails;
import com.google.wireless.android.finsky.dfe.books.proto2api.BookCommonProtos;
import com.google.wireless.android.finsky.dfe.books.proto2api.OrsonDetails;
import java.io.IOException;

/* loaded from: classes.dex */
public final class BookDetails extends ExtendableMessageNano<BookDetails> {
    public java.lang.String aboutTheAuthor_;

    public com.google.android.finsky.protos.nano.AlsoAvailableAsLink alsoAvailableAsLink;

    public java.lang.String alternateFormatReviewSummaryUrl_;

    public com.google.wireless.android.finsky.dfe.books.BookSeriesSubscriptionDetails bookSeriesSubscriptionDetails;

    public java.lang.Integer bookType_;

    public java.lang.String conciseTitle_;

    public java.lang.String formatInfo_;

    public java.lang.String isbn_;

    public com.google.wireless.android.finsky.dfe.books.proto2api.OrsonDetails orsonDetails;

    public java.lang.String publicationDate_;

    public java.lang.String publisher_;

    public java.lang.String relatedReviewsUrl_;

    public java.lang.String seriesLine_;

    public java.lang.String seriesTitle_;

    public java.lang.String shortTitle_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;




    public int bitField0_;



    public int cachedSize;




    public int numberOfPages_;












    public BookDetails() {
        clear();
    }

    public BookDetails clear() {
        this.bitField0_ = 0;
        this.publisher_ = "";
        this.publicationDate_ = "";
        this.isbn_ = "";
        this.numberOfPages_ = 0;
        this.aboutTheAuthor_ = "";
        this.bookType_ = BookCommonProtos.BookType.UNKNOWN_BOOK_TYPE == null ? null : Integer.valueOf(BookCommonProtos.BookType.UNKNOWN_BOOK_TYPE.getNumber());
        this.seriesLine_ = "";
        this.conciseTitle_ = "";
        this.shortTitle_ = "";
        this.seriesTitle_ = "";
        this.alsoAvailableAsLink = null;
        this.formatInfo_ = "";
        this.orsonDetails = null;
        this.relatedReviewsUrl_ = "";
        this.alternateFormatReviewSummaryUrl_ = "";
        this.bookSeriesSubscriptionDetails = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof BookDetails) {
            BookDetails bookDetails = (BookDetails) o;
            if ((this.bitField0_ & 1) == (bookDetails.bitField0_ & 1) && this.publisher_.equals(bookDetails.publisher_) && (this.bitField0_ & 2) == (bookDetails.bitField0_ & 2) && this.publicationDate_.equals(bookDetails.publicationDate_) && (this.bitField0_ & 4) == (bookDetails.bitField0_ & 4) && this.isbn_.equals(bookDetails.isbn_)) {
                int i = this.bitField0_;
                int i2 = i & 8;
                int i3 = bookDetails.bitField0_;
                if (i2 == (i3 & 8) && this.numberOfPages_ == bookDetails.numberOfPages_ && (i & 16) == (i3 & 16) && this.aboutTheAuthor_.equals(bookDetails.aboutTheAuthor_)) {
                    int i4 = this.bitField0_;
                    int i5 = i4 & 32;
                    int i6 = bookDetails.bitField0_;
                    if (i5 == (i6 & 32) && this.bookType_ == bookDetails.bookType_ && (i4 & 64) == (i6 & 64) && this.seriesLine_.equals(bookDetails.seriesLine_) && (this.bitField0_ & 128) == (bookDetails.bitField0_ & 128) && this.conciseTitle_.equals(bookDetails.conciseTitle_) && (this.bitField0_ & 256) == (bookDetails.bitField0_ & 256) && this.shortTitle_.equals(bookDetails.shortTitle_) && (this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) == (bookDetails.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) && this.seriesTitle_.equals(bookDetails.seriesTitle_)) {
                        AlsoAvailableAsLink alsoAvailableAsLink = this.alsoAvailableAsLink;
                        if (alsoAvailableAsLink == null) {
                            if (bookDetails.alsoAvailableAsLink != null) {
                                return false;
                            }
                        } else if (!alsoAvailableAsLink.equals(bookDetails.alsoAvailableAsLink)) {
                            return false;
                        }
                        if ((this.bitField0_ & 1024) == (bookDetails.bitField0_ & 1024) && this.formatInfo_.equals(bookDetails.formatInfo_)) {
                            OrsonDetails orsonDetails = this.orsonDetails;
                            if (orsonDetails == null) {
                                if (bookDetails.orsonDetails != null) {
                                    return false;
                                }
                            } else if (!orsonDetails.equals(bookDetails.orsonDetails)) {
                                return false;
                            }
                            if ((this.bitField0_ & 2048) == (bookDetails.bitField0_ & 2048) && this.relatedReviewsUrl_.equals(bookDetails.relatedReviewsUrl_) && (this.bitField0_ & 4096) == (bookDetails.bitField0_ & 4096) && this.alternateFormatReviewSummaryUrl_.equals(bookDetails.alternateFormatReviewSummaryUrl_)) {
                                BookSeriesSubscriptionDetails bookSeriesSubscriptionDetails = this.bookSeriesSubscriptionDetails;
                                if (bookSeriesSubscriptionDetails == null) {
                                    if (bookDetails.bookSeriesSubscriptionDetails != null) {
                                        return false;
                                    }
                                } else if (!bookSeriesSubscriptionDetails.equals(bookDetails.bookSeriesSubscriptionDetails)) {
                                    return false;
                                }
                                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                                    return bookDetails.unknownFieldData == null || bookDetails.unknownFieldData.isEmpty();
                                }
                                return this.unknownFieldData.equals(bookDetails.unknownFieldData);
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((527 + getClass().getName().hashCode()) * 31) + this.publisher_.hashCode()) * 31) + this.publicationDate_.hashCode()) * 31) + this.isbn_.hashCode()) * 31) + this.numberOfPages_) * 31) + this.aboutTheAuthor_.hashCode();
        Integer num = this.bookType_;
        if (num != null) {
            hashCode = (hashCode * 31) + num.intValue();
        }
        int hashCode2 = (((((((hashCode * 31) + this.seriesLine_.hashCode()) * 31) + this.conciseTitle_.hashCode()) * 31) + this.shortTitle_.hashCode()) * 31) + this.seriesTitle_.hashCode();
        AlsoAvailableAsLink alsoAvailableAsLink = this.alsoAvailableAsLink;
        int i = 0;
        int hashCode3 = (((hashCode2 * 31) + (alsoAvailableAsLink == null ? 0 : alsoAvailableAsLink.hashCode())) * 31) + this.formatInfo_.hashCode();
        OrsonDetails orsonDetails = this.orsonDetails;
        int hashCode4 = (((((hashCode3 * 31) + (orsonDetails == null ? 0 : orsonDetails.hashCode())) * 31) + this.relatedReviewsUrl_.hashCode()) * 31) + this.alternateFormatReviewSummaryUrl_.hashCode();
        BookSeriesSubscriptionDetails bookSeriesSubscriptionDetails = this.bookSeriesSubscriptionDetails;
        int hashCode5 = ((hashCode4 * 31) + (bookSeriesSubscriptionDetails == null ? 0 : bookSeriesSubscriptionDetails.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode5 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(4, this.publisher_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(5, this.publicationDate_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(6, this.isbn_);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeInt32(7, this.numberOfPages_);
        }
        if ((this.bitField0_ & 16) != 0) {
            output.writeString(17, this.aboutTheAuthor_);
        }
        if ((this.bitField0_ & 32) != 0 && (num = this.bookType_) != null) {
            output.writeInt32(27, num.intValue());
        }
        if ((this.bitField0_ & 64) != 0) {
            output.writeString(28, this.seriesLine_);
        }
        if ((this.bitField0_ & 128) != 0) {
            output.writeString(29, this.conciseTitle_);
        }
        if ((this.bitField0_ & 256) != 0) {
            output.writeString(30, this.shortTitle_);
        }
        if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
            output.writeString(31, this.seriesTitle_);
        }
        AlsoAvailableAsLink alsoAvailableAsLink = this.alsoAvailableAsLink;
        if (alsoAvailableAsLink != null) {
            output.writeMessage(32, alsoAvailableAsLink);
        }
        if ((this.bitField0_ & 1024) != 0) {
            output.writeString(33, this.formatInfo_);
        }
        OrsonDetails orsonDetails = this.orsonDetails;
        if (orsonDetails != null) {
            output.writeMessageLite(34, orsonDetails);
        }
        if ((this.bitField0_ & 2048) != 0) {
            output.writeString(35, this.relatedReviewsUrl_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            output.writeString(36, this.alternateFormatReviewSummaryUrl_);
        }
        BookSeriesSubscriptionDetails bookSeriesSubscriptionDetails = this.bookSeriesSubscriptionDetails;
        if (bookSeriesSubscriptionDetails != null) {
            output.writeMessageLite(37, bookSeriesSubscriptionDetails);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.publisher_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.publicationDate_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.isbn_);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, this.numberOfPages_);
        }
        if ((this.bitField0_ & 16) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(17, this.aboutTheAuthor_);
        }
        if ((this.bitField0_ & 32) != 0 && (num = this.bookType_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(27, num.intValue());
        }
        if ((this.bitField0_ & 64) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(28, this.seriesLine_);
        }
        if ((this.bitField0_ & 128) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(29, this.conciseTitle_);
        }
        if ((this.bitField0_ & 256) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(30, this.shortTitle_);
        }
        if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(31, this.seriesTitle_);
        }
        AlsoAvailableAsLink alsoAvailableAsLink = this.alsoAvailableAsLink;
        if (alsoAvailableAsLink != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(32, alsoAvailableAsLink);
        }
        if ((this.bitField0_ & 1024) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(33, this.formatInfo_);
        }
        OrsonDetails orsonDetails = this.orsonDetails;
        if (orsonDetails != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(34, orsonDetails);
        }
        if ((this.bitField0_ & 2048) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(35, this.relatedReviewsUrl_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(36, this.alternateFormatReviewSummaryUrl_);
        }
        BookSeriesSubscriptionDetails bookSeriesSubscriptionDetails = this.bookSeriesSubscriptionDetails;
        if (bookSeriesSubscriptionDetails != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(37, bookSeriesSubscriptionDetails);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public BookDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 34:
                    this.publisher_ = input.readString();
                    this.bitField0_ |= 1;
                    break;
                case 42:
                    this.publicationDate_ = input.readString();
                    this.bitField0_ |= 2;
                    break;
                case 50:
                    this.isbn_ = input.readString();
                    this.bitField0_ |= 4;
                    break;
                case 56:
                    this.numberOfPages_ = input.readInt32();
                    this.bitField0_ |= 8;
                    break;
                case 138:
                    this.aboutTheAuthor_ = input.readString();
                    this.bitField0_ |= 16;
                    break;
                case 216:
                    this.bitField0_ |= 32;
                    int position = input.getPosition();
                    int readInt32 = input.readInt32();
                    if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4) {
                        this.bookType_ = Integer.valueOf(readInt32);
                        this.bitField0_ |= 32;
                        break;
                    } else {
                        input.rewindToPosition(position);
                        storeUnknownField(input, readTag);
                        break;
                    }
                case 226:
                    this.seriesLine_ = input.readString();
                    this.bitField0_ |= 64;
                    break;
                case 234:
                    this.conciseTitle_ = input.readString();
                    this.bitField0_ |= 128;
                    break;
                case 242:
                    this.shortTitle_ = input.readString();
                    this.bitField0_ |= 256;
                    break;
                case 250:
                    this.seriesTitle_ = input.readString();
                    this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                    break;
                case 258:
                    if (this.alsoAvailableAsLink == null) {
                        this.alsoAvailableAsLink = new AlsoAvailableAsLink();
                    }
                    input.readMessage(this.alsoAvailableAsLink);
                    break;
                case 266:
                    this.formatInfo_ = input.readString();
                    this.bitField0_ |= 1024;
                    break;
                case 274:
                    OrsonDetails orsonDetails = (OrsonDetails) input.readMessageLite(OrsonDetails.parser());
                    OrsonDetails orsonDetails2 = this.orsonDetails;
                    if (orsonDetails2 != null) {
                        orsonDetails = orsonDetails2;
                    }
                    this.orsonDetails = orsonDetails;
                    break;
                case 282:
                    this.relatedReviewsUrl_ = input.readString();
                    this.bitField0_ |= 2048;
                    break;
                case 290:
                    this.alternateFormatReviewSummaryUrl_ = input.readString();
                    this.bitField0_ |= 4096;
                    break;
                case 298:
                    BookSeriesSubscriptionDetails bookSeriesSubscriptionDetails = (BookSeriesSubscriptionDetails) input.readMessageLite(BookSeriesSubscriptionDetails.parser());
                    BookSeriesSubscriptionDetails bookSeriesSubscriptionDetails2 = this.bookSeriesSubscriptionDetails;
                    if (bookSeriesSubscriptionDetails2 != null) {
                        bookSeriesSubscriptionDetails = bookSeriesSubscriptionDetails2;
                    }
                    this.bookSeriesSubscriptionDetails = bookSeriesSubscriptionDetails;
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
