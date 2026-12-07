package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class NewsArticleContainer extends ExtendableMessageNano<NewsArticleContainer> {
    public com.google.android.finsky.protos.nano.CallToAction action;

    public java.lang.String newsstandArticleId_;

    public java.lang.String publishDateString_;

    public java.lang.String publisher_;

    public java.lang.String snippet_;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;










    public NewsArticleContainer() {
        clear();
    }

    public NewsArticleContainer clear() {
        this.bitField0_ = 0;
        this.title_ = "";
        this.snippet_ = "";
        this.action = null;
        this.publisher_ = "";
        this.publishDateString_ = "";
        this.newsstandArticleId_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof NewsArticleContainer) {
            NewsArticleContainer newsArticleContainer = (NewsArticleContainer) o;
            if ((this.bitField0_ & 1) == (newsArticleContainer.bitField0_ & 1) && this.title_.equals(newsArticleContainer.title_) && (this.bitField0_ & 2) == (newsArticleContainer.bitField0_ & 2) && this.snippet_.equals(newsArticleContainer.snippet_)) {
                CallToAction callToAction = this.action;
                if (callToAction == null) {
                    if (newsArticleContainer.action != null) {
                        return false;
                    }
                } else if (!callToAction.equals(newsArticleContainer.action)) {
                    return false;
                }
                if ((this.bitField0_ & 4) == (newsArticleContainer.bitField0_ & 4) && this.publisher_.equals(newsArticleContainer.publisher_) && (this.bitField0_ & 8) == (newsArticleContainer.bitField0_ & 8) && this.publishDateString_.equals(newsArticleContainer.publishDateString_) && (this.bitField0_ & 16) == (newsArticleContainer.bitField0_ & 16) && this.newsstandArticleId_.equals(newsArticleContainer.newsstandArticleId_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return newsArticleContainer.unknownFieldData == null || newsArticleContainer.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(newsArticleContainer.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((527 + getClass().getName().hashCode()) * 31) + this.title_.hashCode()) * 31) + this.snippet_.hashCode();
        CallToAction callToAction = this.action;
        int i = 0;
        int hashCode2 = ((((((((hashCode * 31) + (callToAction == null ? 0 : callToAction.hashCode())) * 31) + this.publisher_.hashCode()) * 31) + this.publishDateString_.hashCode()) * 31) + this.newsstandArticleId_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.title_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.snippet_);
        }
        CallToAction callToAction = this.action;
        if (callToAction != null) {
            output.writeMessage(3, callToAction);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(4, this.publisher_);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(5, this.publishDateString_);
        }
        if ((this.bitField0_ & 16) != 0) {
            output.writeString(6, this.newsstandArticleId_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.title_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.snippet_);
        }
        CallToAction callToAction = this.action;
        if (callToAction != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, callToAction);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.publisher_);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.publishDateString_);
        }
        if ((this.bitField0_ & 16) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(6, this.newsstandArticleId_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public NewsArticleContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.title_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                this.snippet_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                if (this.action == null) {
                    this.action = new CallToAction();
                }
                input.readMessage(this.action);
            } else if (readTag == 34) {
                this.publisher_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag == 42) {
                this.publishDateString_ = input.readString();
                this.bitField0_ |= 8;
            } else if (readTag != 50) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.newsstandArticleId_ = input.readString();
                this.bitField0_ |= 16;
            }
        }
    }
}
