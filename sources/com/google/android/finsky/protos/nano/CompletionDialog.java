package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class CompletionDialog extends ExtendableMessageNano<CompletionDialog> {
    public com.google.wireless.android.finsky.proto2api.Common.Image headerImage;

    public java.lang.String headerTitle_;

    public com.google.android.finsky.protos.nano.Link link;

    public java.lang.String linkText_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;









    public CompletionDialog() {
        clear();
    }

    public CompletionDialog clear() {
        this.bitField0_ = 0;
        this.headerTitle_ = "";
        this.headerImage = null;
        this.linkText_ = "";
        this.link = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CompletionDialog) {
            CompletionDialog completionDialog = (CompletionDialog) o;
            if ((this.bitField0_ & 1) == (completionDialog.bitField0_ & 1) && this.headerTitle_.equals(completionDialog.headerTitle_)) {
                Common.Image image = this.headerImage;
                if (image == null) {
                    if (completionDialog.headerImage != null) {
                        return false;
                    }
                } else if (!image.equals(completionDialog.headerImage)) {
                    return false;
                }
                if ((this.bitField0_ & 2) == (completionDialog.bitField0_ & 2) && this.linkText_.equals(completionDialog.linkText_)) {
                    Link link = this.link;
                    if (link == null) {
                        if (completionDialog.link != null) {
                            return false;
                        }
                    } else if (!link.equals(completionDialog.link)) {
                        return false;
                    }
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return completionDialog.unknownFieldData == null || completionDialog.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(completionDialog.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.headerTitle_.hashCode();
        Common.Image image = this.headerImage;
        int i = 0;
        int hashCode2 = (((hashCode * 31) + (image == null ? 0 : image.hashCode())) * 31) + this.linkText_.hashCode();
        Link link = this.link;
        int hashCode3 = ((hashCode2 * 31) + (link == null ? 0 : link.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.headerTitle_);
        }
        Common.Image image = this.headerImage;
        if (image != null) {
            output.writeMessageLite(2, image);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(3, this.linkText_);
        }
        Link link = this.link;
        if (link != null) {
            output.writeMessage(4, link);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.headerTitle_);
        }
        Common.Image image = this.headerImage;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(2, image);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.linkText_);
        }
        Link link = this.link;
        if (link != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(4, link);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public CompletionDialog mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.headerTitle_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.headerImage;
                if (image2 != null) {
                    image = image2;
                }
                this.headerImage = image;
            } else if (readTag == 26) {
                this.linkText_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag != 34) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.link == null) {
                    this.link = new Link();
                }
                input.readMessage(this.link);
            }
        }
    }
}
