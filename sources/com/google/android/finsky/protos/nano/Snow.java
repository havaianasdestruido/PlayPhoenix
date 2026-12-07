package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class Snow extends ExtendableMessageNano<Snow> {
    public java.lang.String clickUrl_;

    public java.lang.String snowBadgeText_;

    public java.lang.String snowText_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public com.google.android.finsky.protos.nano.WhyThisAd whyThisAd;

    public int badgeColor_;

    public int bitField0_;

    public int cachedSize;


    public boolean hideBadge_;








    public Snow() {
        clear();
    }

    public Snow clear() {
        this.bitField0_ = 0;
        this.clickUrl_ = "";
        this.snowText_ = "";
        this.snowBadgeText_ = "";
        this.badgeColor_ = 0;
        this.hideBadge_ = false;
        this.whyThisAd = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Snow) {
            Snow snow = (Snow) o;
            if ((this.bitField0_ & 1) == (snow.bitField0_ & 1) && this.clickUrl_.equals(snow.clickUrl_) && (this.bitField0_ & 2) == (snow.bitField0_ & 2) && this.snowText_.equals(snow.snowText_) && (this.bitField0_ & 4) == (snow.bitField0_ & 4) && this.snowBadgeText_.equals(snow.snowBadgeText_)) {
                int i = this.bitField0_;
                int i2 = i & 8;
                int i3 = snow.bitField0_;
                if (i2 == (i3 & 8) && this.badgeColor_ == snow.badgeColor_ && (i & 16) == (i3 & 16) && this.hideBadge_ == snow.hideBadge_) {
                    WhyThisAd whyThisAd = this.whyThisAd;
                    if (whyThisAd == null) {
                        if (snow.whyThisAd != null) {
                            return false;
                        }
                    } else if (!whyThisAd.equals(snow.whyThisAd)) {
                        return false;
                    }
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return snow.unknownFieldData == null || snow.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(snow.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((527 + getClass().getName().hashCode()) * 31) + this.clickUrl_.hashCode()) * 31) + this.snowText_.hashCode()) * 31) + this.snowBadgeText_.hashCode()) * 31) + this.badgeColor_) * 31) + (this.hideBadge_ ? 1231 : 1237);
        WhyThisAd whyThisAd = this.whyThisAd;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (whyThisAd == null ? 0 : whyThisAd.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.clickUrl_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.snowText_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(3, this.snowBadgeText_);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeInt32(4, this.badgeColor_);
        }
        if ((this.bitField0_ & 16) != 0) {
            output.writeBool(5, this.hideBadge_);
        }
        WhyThisAd whyThisAd = this.whyThisAd;
        if (whyThisAd != null) {
            output.writeMessage(6, whyThisAd);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.clickUrl_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.snowText_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.snowBadgeText_);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, this.badgeColor_);
        }
        if ((this.bitField0_ & 16) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(5, this.hideBadge_);
        }
        WhyThisAd whyThisAd = this.whyThisAd;
        if (whyThisAd != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(6, whyThisAd);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public Snow mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.clickUrl_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                this.snowText_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                this.snowBadgeText_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag == 32) {
                this.badgeColor_ = input.readInt32();
                this.bitField0_ |= 8;
            } else if (readTag == 40) {
                this.hideBadge_ = input.readBool();
                this.bitField0_ |= 16;
            } else if (readTag != 50) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.whyThisAd == null) {
                    this.whyThisAd = new WhyThisAd();
                }
                input.readMessage(this.whyThisAd);
            }
        }
    }
}
