package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class AlsoAvailableAsLink extends ExtendableMessageNano<AlsoAvailableAsLink> {
    public java.lang.String anchorHtml_;

    public com.google.android.finsky.protos.nano.Link link;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;






    public AlsoAvailableAsLink() {
        clear();
    }

    public AlsoAvailableAsLink clear() {
        this.bitField0_ = 0;
        this.anchorHtml_ = "";
        this.link = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof AlsoAvailableAsLink) {
            AlsoAvailableAsLink alsoAvailableAsLink = (AlsoAvailableAsLink) o;
            if ((this.bitField0_ & 1) == (alsoAvailableAsLink.bitField0_ & 1) && this.anchorHtml_.equals(alsoAvailableAsLink.anchorHtml_)) {
                Link link = this.link;
                if (link == null) {
                    if (alsoAvailableAsLink.link != null) {
                        return false;
                    }
                } else if (!link.equals(alsoAvailableAsLink.link)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return alsoAvailableAsLink.unknownFieldData == null || alsoAvailableAsLink.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(alsoAvailableAsLink.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.anchorHtml_.hashCode();
        Link link = this.link;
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
            output.writeString(1, this.anchorHtml_);
        }
        Link link = this.link;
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
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.anchorHtml_);
        }
        Link link = this.link;
        if (link != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, link);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public AlsoAvailableAsLink mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.anchorHtml_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag != 18) {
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
