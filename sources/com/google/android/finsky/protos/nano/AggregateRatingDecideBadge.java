package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class AggregateRatingDecideBadge extends ExtendableMessageNano<AggregateRatingDecideBadge> {
    public com.google.android.finsky.protos.nano.Link allReviewsLink;

    public java.lang.String reviewsUrl_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;






    public AggregateRatingDecideBadge() {
        clear();
    }

    public AggregateRatingDecideBadge clear() {
        this.bitField0_ = 0;
        this.reviewsUrl_ = "";
        this.allReviewsLink = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof AggregateRatingDecideBadge) {
            AggregateRatingDecideBadge aggregateRatingDecideBadge = (AggregateRatingDecideBadge) o;
            if ((this.bitField0_ & 1) == (aggregateRatingDecideBadge.bitField0_ & 1) && this.reviewsUrl_.equals(aggregateRatingDecideBadge.reviewsUrl_)) {
                Link link = this.allReviewsLink;
                if (link == null) {
                    if (aggregateRatingDecideBadge.allReviewsLink != null) {
                        return false;
                    }
                } else if (!link.equals(aggregateRatingDecideBadge.allReviewsLink)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return aggregateRatingDecideBadge.unknownFieldData == null || aggregateRatingDecideBadge.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(aggregateRatingDecideBadge.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.reviewsUrl_.hashCode();
        Link link = this.allReviewsLink;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (link == null ? 0 : link.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.reviewsUrl_);
        }
        Link link = this.allReviewsLink;
        if (link != null) {
            output.writeMessage(2, link);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.reviewsUrl_);
        }
        Link link = this.allReviewsLink;
        if (link != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, link);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public AggregateRatingDecideBadge mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.reviewsUrl_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag != 18) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.allReviewsLink == null) {
                    this.allReviewsLink = new Link();
                }
                input.readMessage(this.allReviewsLink);
            }
        }
    }
}
