package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class OverflowLink extends ExtendableMessageNano<OverflowLink> {
    private static volatile OverflowLink[] _emptyArray;

    public com.google.android.finsky.protos.nano.Link link;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;







    public static OverflowLink[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new OverflowLink[0];
                }
            }
        }
    }

    public OverflowLink() {
        clear();
    }

    public OverflowLink clear() {
        this.bitField0_ = 0;
        this.title_ = "";
        this.link = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof OverflowLink) {
            OverflowLink overflowLink = (OverflowLink) o;
            if ((this.bitField0_ & 1) == (overflowLink.bitField0_ & 1) && this.title_.equals(overflowLink.title_)) {
                Link link = this.link;
                if (link == null) {
                    if (overflowLink.link != null) {
                        return false;
                    }
                } else if (!link.equals(overflowLink.link)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return overflowLink.unknownFieldData == null || overflowLink.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(overflowLink.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.title_.hashCode();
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
            output.writeString(1, this.title_);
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
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.title_);
        }
        Link link = this.link;
        if (link != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, link);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public OverflowLink mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.title_ = input.readString();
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
