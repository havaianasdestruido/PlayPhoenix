package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SubscriptionIcon extends ExtendableMessageNano<SubscriptionIcon> {
    public java.lang.String contentDescription_;

    public com.google.wireless.android.finsky.proto2api.Common.Image icon;

    public com.google.android.finsky.protos.nano.Link link;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;








    public SubscriptionIcon() {
        clear();
    }

    public SubscriptionIcon clear() {
        this.bitField0_ = 0;
        this.icon = null;
        this.link = null;
        this.contentDescription_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubscriptionIcon) {
            SubscriptionIcon subscriptionIcon = (SubscriptionIcon) o;
            Common.Image image = this.icon;
            if (image == null) {
                if (subscriptionIcon.icon != null) {
                    return false;
                }
            } else if (!image.equals(subscriptionIcon.icon)) {
                return false;
            }
            Link link = this.link;
            if (link == null) {
                if (subscriptionIcon.link != null) {
                    return false;
                }
            } else if (!link.equals(subscriptionIcon.link)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (subscriptionIcon.bitField0_ & 1) && this.contentDescription_.equals(subscriptionIcon.contentDescription_)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return subscriptionIcon.unknownFieldData == null || subscriptionIcon.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(subscriptionIcon.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Common.Image image = this.icon;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (image == null ? 0 : image.hashCode());
        Link link = this.link;
        int hashCode3 = ((((hashCode2 * 31) + (link == null ? 0 : link.hashCode())) * 31) + this.contentDescription_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Common.Image image = this.icon;
        if (image != null) {
            output.writeMessageLite(1, image);
        }
        Link link = this.link;
        if (link != null) {
            output.writeMessage(2, link);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(3, this.contentDescription_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        Common.Image image = this.icon;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(1, image);
        }
        Link link = this.link;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, link);
        }
        if ((this.bitField0_ & 1) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(3, this.contentDescription_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SubscriptionIcon mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.icon;
                if (image2 != null) {
                    image = image2;
                }
                this.icon = image;
            } else if (readTag == 18) {
                if (this.link == null) {
                    this.link = new Link();
                }
                input.readMessage(this.link);
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.contentDescription_ = input.readString();
                this.bitField0_ |= 1;
            }
        }
    }
}
