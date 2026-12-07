package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class PlayPassCardContainer extends ExtendableMessageNano<PlayPassCardContainer> {
    public com.google.android.finsky.protos.nano.Link buttonLink;

    public com.google.wireless.android.finsky.proto2api.Common.Image image;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;


    public int cachedSize;







    public PlayPassCardContainer() {
        clear();
    }

    public PlayPassCardContainer clear() {
        this.bitField0_ = 0;
        this.image = null;
        this.title_ = "";
        this.buttonLink = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PlayPassCardContainer) {
            PlayPassCardContainer playPassCardContainer = (PlayPassCardContainer) o;
            Common.Image image = this.image;
            if (image == null) {
                if (playPassCardContainer.image != null) {
                    return false;
                }
            } else if (!image.equals(playPassCardContainer.image)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (playPassCardContainer.bitField0_ & 1) && this.title_.equals(playPassCardContainer.title_)) {
                Link link = this.buttonLink;
                if (link == null) {
                    if (playPassCardContainer.buttonLink != null) {
                        return false;
                    }
                } else if (!link.equals(playPassCardContainer.buttonLink)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return playPassCardContainer.unknownFieldData == null || playPassCardContainer.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(playPassCardContainer.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Common.Image image = this.image;
        int i = 0;
        int hashCode2 = (((hashCode * 31) + (image == null ? 0 : image.hashCode())) * 31) + this.title_.hashCode();
        Link link = this.buttonLink;
        int hashCode3 = ((hashCode2 * 31) + (link == null ? 0 : link.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Common.Image image = this.image;
        if (image != null) {
            output.writeMessageLite(1, image);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(2, this.title_);
        }
        Link link = this.buttonLink;
        if (link != null) {
            output.writeMessage(3, link);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        Common.Image image = this.image;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(1, image);
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.title_);
        }
        Link link = this.buttonLink;
        if (link != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, link);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public PlayPassCardContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.image;
                if (image2 != null) {
                    image = image2;
                }
                this.image = image;
            } else if (readTag == 18) {
                this.title_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.buttonLink == null) {
                    this.buttonLink = new Link();
                }
                input.readMessage(this.buttonLink);
            }
        }
    }
}
