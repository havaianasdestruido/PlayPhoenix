package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class TopChartRankingInfo extends ExtendableMessageNano<TopChartRankingInfo> {
    public com.google.android.finsky.protos.nano.Link chartPageLink;

    public java.lang.String rankingIconText_;

    public java.lang.String rankingText_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;








    public TopChartRankingInfo() {
        clear();
    }

    public TopChartRankingInfo clear() {
        this.bitField0_ = 0;
        this.rankingText_ = "";
        this.chartPageLink = null;
        this.rankingIconText_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof TopChartRankingInfo) {
            TopChartRankingInfo topChartRankingInfo = (TopChartRankingInfo) o;
            if ((this.bitField0_ & 1) == (topChartRankingInfo.bitField0_ & 1) && this.rankingText_.equals(topChartRankingInfo.rankingText_)) {
                Link link = this.chartPageLink;
                if (link == null) {
                    if (topChartRankingInfo.chartPageLink != null) {
                        return false;
                    }
                } else if (!link.equals(topChartRankingInfo.chartPageLink)) {
                    return false;
                }
                if ((this.bitField0_ & 2) == (topChartRankingInfo.bitField0_ & 2) && this.rankingIconText_.equals(topChartRankingInfo.rankingIconText_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return topChartRankingInfo.unknownFieldData == null || topChartRankingInfo.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(topChartRankingInfo.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.rankingText_.hashCode();
        Link link = this.chartPageLink;
        int i = 0;
        int hashCode2 = ((((hashCode * 31) + (link == null ? 0 : link.hashCode())) * 31) + this.rankingIconText_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.rankingText_);
        }
        Link link = this.chartPageLink;
        if (link != null) {
            output.writeMessage(2, link);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(3, this.rankingIconText_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.rankingText_);
        }
        Link link = this.chartPageLink;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, link);
        }
        if ((this.bitField0_ & 2) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(3, this.rankingIconText_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public TopChartRankingInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.rankingText_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                if (this.chartPageLink == null) {
                    this.chartPageLink = new Link();
                }
                input.readMessage(this.chartPageLink);
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.rankingIconText_ = input.readString();
                this.bitField0_ |= 2;
            }
        }
    }
}
