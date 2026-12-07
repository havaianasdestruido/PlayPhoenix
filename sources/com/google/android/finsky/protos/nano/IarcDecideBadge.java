package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class IarcDecideBadge extends ExtendableMessageNano<IarcDecideBadge> {
    public java.lang.String contentDescriptionHtml_;

    public java.lang.String genericDescriptionHtml_;

    public java.lang.String interactiveElementsHtml_;

    public com.google.wireless.android.finsky.proto2api.Common.Image standardImage;

    public com.google.android.finsky.protos.nano.Link supportInformation;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;










    public IarcDecideBadge() {
        clear();
    }

    public IarcDecideBadge clear() {
        this.bitField0_ = 0;
        this.standardImage = null;
        this.contentDescriptionHtml_ = "";
        this.interactiveElementsHtml_ = "";
        this.genericDescriptionHtml_ = "";
        this.supportInformation = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof IarcDecideBadge) {
            IarcDecideBadge iarcDecideBadge = (IarcDecideBadge) o;
            Common.Image image = this.standardImage;
            if (image == null) {
                if (iarcDecideBadge.standardImage != null) {
                    return false;
                }
            } else if (!image.equals(iarcDecideBadge.standardImage)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (iarcDecideBadge.bitField0_ & 1) && this.contentDescriptionHtml_.equals(iarcDecideBadge.contentDescriptionHtml_) && (this.bitField0_ & 2) == (iarcDecideBadge.bitField0_ & 2) && this.interactiveElementsHtml_.equals(iarcDecideBadge.interactiveElementsHtml_) && (this.bitField0_ & 4) == (iarcDecideBadge.bitField0_ & 4) && this.genericDescriptionHtml_.equals(iarcDecideBadge.genericDescriptionHtml_)) {
                Link link = this.supportInformation;
                if (link == null) {
                    if (iarcDecideBadge.supportInformation != null) {
                        return false;
                    }
                } else if (!link.equals(iarcDecideBadge.supportInformation)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return iarcDecideBadge.unknownFieldData == null || iarcDecideBadge.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(iarcDecideBadge.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Common.Image image = this.standardImage;
        int i = 0;
        int hashCode2 = (((((((hashCode * 31) + (image == null ? 0 : image.hashCode())) * 31) + this.contentDescriptionHtml_.hashCode()) * 31) + this.interactiveElementsHtml_.hashCode()) * 31) + this.genericDescriptionHtml_.hashCode();
        Link link = this.supportInformation;
        int hashCode3 = ((hashCode2 * 31) + (link == null ? 0 : link.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Common.Image image = this.standardImage;
        if (image != null) {
            output.writeMessageLite(1, image);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(2, this.contentDescriptionHtml_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(3, this.interactiveElementsHtml_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(4, this.genericDescriptionHtml_);
        }
        Link link = this.supportInformation;
        if (link != null) {
            output.writeMessage(5, link);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        Common.Image image = this.standardImage;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(1, image);
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.contentDescriptionHtml_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.interactiveElementsHtml_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.genericDescriptionHtml_);
        }
        Link link = this.supportInformation;
        if (link != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(5, link);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public IarcDecideBadge mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.standardImage;
                if (image2 != null) {
                    image = image2;
                }
                this.standardImage = image;
            } else if (readTag == 18) {
                this.contentDescriptionHtml_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 26) {
                this.interactiveElementsHtml_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 34) {
                this.genericDescriptionHtml_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag != 42) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.supportInformation == null) {
                    this.supportInformation = new Link();
                }
                input.readMessage(this.supportInformation);
            }
        }
    }
}
