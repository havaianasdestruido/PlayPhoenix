package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.TextLine;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TextLine extends ExtendableMessageNano<TextLine> {
    private static volatile TextLine[] _emptyArray;

    public java.lang.Integer lineSize_;

    public com.google.android.finsky.protos.nano.Link linkClickTarget;

    public java.lang.String linkTextHtml_;

    public java.lang.String messageTextHtml_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;





    public byte[] serverLogsCookie_;





    public static TextLine[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new TextLine[0];
                }
            }
        }
    }

    public TextLine() {
        clear();
    }

    public TextLine clear() {
        this.bitField0_ = 0;
        this.messageTextHtml_ = "";
        this.linkTextHtml_ = "";
        this.lineSize_ = TextLine.LineSize.UNKNOWN == null ? null : Integer.valueOf(TextLine.LineSize.UNKNOWN.getNumber());
        this.linkClickTarget = null;
        this.serverLogsCookie_ = WireFormatNano.EMPTY_BYTES;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof TextLine) {
            TextLine textLine = (TextLine) o;
            if ((this.bitField0_ & 1) == (textLine.bitField0_ & 1) && this.messageTextHtml_.equals(textLine.messageTextHtml_) && (this.bitField0_ & 2) == (textLine.bitField0_ & 2) && this.linkTextHtml_.equals(textLine.linkTextHtml_) && (this.bitField0_ & 4) == (textLine.bitField0_ & 4) && this.lineSize_ == textLine.lineSize_) {
                Link link = this.linkClickTarget;
                if (link == null) {
                    if (textLine.linkClickTarget != null) {
                        return false;
                    }
                } else if (!link.equals(textLine.linkClickTarget)) {
                    return false;
                }
                if ((this.bitField0_ & 8) == (textLine.bitField0_ & 8) && Arrays.equals(this.serverLogsCookie_, textLine.serverLogsCookie_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return textLine.unknownFieldData == null || textLine.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(textLine.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((527 + getClass().getName().hashCode()) * 31) + this.messageTextHtml_.hashCode()) * 31) + this.linkTextHtml_.hashCode();
        Integer num = this.lineSize_;
        if (num != null) {
            hashCode = (hashCode * 31) + num.intValue();
        }
        Link link = this.linkClickTarget;
        int i = 0;
        int hashCode2 = ((((hashCode * 31) + (link == null ? 0 : link.hashCode())) * 31) + Arrays.hashCode(this.serverLogsCookie_)) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(3, this.messageTextHtml_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(4, this.linkTextHtml_);
        }
        if ((this.bitField0_ & 4) != 0 && (num = this.lineSize_) != null) {
            output.writeInt32(5, num.intValue());
        }
        Link link = this.linkClickTarget;
        if (link != null) {
            output.writeMessage(6, link);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeBytes(7, this.serverLogsCookie_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.messageTextHtml_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.linkTextHtml_);
        }
        if ((this.bitField0_ & 4) != 0 && (num = this.lineSize_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, num.intValue());
        }
        Link link = this.linkClickTarget;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, link);
        }
        if ((this.bitField0_ & 8) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(7, this.serverLogsCookie_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public TextLine mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 26) {
                this.messageTextHtml_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 34) {
                this.linkTextHtml_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 40) {
                this.bitField0_ |= 4;
                int position = input.getPosition();
                int readInt32 = input.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                    this.lineSize_ = Integer.valueOf(readInt32);
                    this.bitField0_ |= 4;
                } else {
                    input.rewindToPosition(position);
                    storeUnknownField(input, readTag);
                }
            } else if (readTag == 50) {
                if (this.linkClickTarget == null) {
                    this.linkClickTarget = new Link();
                }
                input.readMessage(this.linkClickTarget);
            } else if (readTag != 58) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.serverLogsCookie_ = input.readBytes();
                this.bitField0_ |= 8;
            }
        }
    }
    public static final class LineSize {
        public static final LineSize UNKNOWN = new LineSize();
        public int getNumber() {
            return 0;
        }
    }
}
