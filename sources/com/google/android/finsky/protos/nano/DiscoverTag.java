package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class DiscoverTag extends ExtendableMessageNano<DiscoverTag> {
    private static volatile DiscoverTag[] _emptyArray;

    public com.google.android.finsky.protos.nano.Link tagLink;

    public java.lang.String titleText_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;

    public byte[] serverLogsCookie_;







    public static DiscoverTag[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new DiscoverTag[0];
                }
            }
        }
    }

    public DiscoverTag() {
        clear();
    }

    public DiscoverTag clear() {
        this.bitField0_ = 0;
        this.titleText_ = "";
        this.tagLink = null;
        this.serverLogsCookie_ = WireFormatNano.EMPTY_BYTES;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof DiscoverTag) {
            DiscoverTag discoverTag = (DiscoverTag) o;
            if ((this.bitField0_ & 1) == (discoverTag.bitField0_ & 1) && this.titleText_.equals(discoverTag.titleText_)) {
                Link link = this.tagLink;
                if (link == null) {
                    if (discoverTag.tagLink != null) {
                        return false;
                    }
                } else if (!link.equals(discoverTag.tagLink)) {
                    return false;
                }
                if ((this.bitField0_ & 2) == (discoverTag.bitField0_ & 2) && Arrays.equals(this.serverLogsCookie_, discoverTag.serverLogsCookie_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return discoverTag.unknownFieldData == null || discoverTag.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(discoverTag.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.titleText_.hashCode();
        Link link = this.tagLink;
        int i = 0;
        int hashCode2 = ((((hashCode * 31) + (link == null ? 0 : link.hashCode())) * 31) + Arrays.hashCode(this.serverLogsCookie_)) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.titleText_);
        }
        Link link = this.tagLink;
        if (link != null) {
            output.writeMessage(2, link);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeBytes(3, this.serverLogsCookie_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.titleText_);
        }
        Link link = this.tagLink;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, link);
        }
        if ((this.bitField0_ & 2) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(3, this.serverLogsCookie_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public DiscoverTag mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.titleText_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                if (this.tagLink == null) {
                    this.tagLink = new Link();
                }
                input.readMessage(this.tagLink);
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.serverLogsCookie_ = input.readBytes();
                this.bitField0_ |= 2;
            }
        }
    }
}
