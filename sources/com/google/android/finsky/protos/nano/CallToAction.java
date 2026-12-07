package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class CallToAction extends ExtendableMessageNano<CallToAction> {
    private static volatile CallToAction[] _emptyArray;

    public com.google.wireless.android.finsky.proto2api.Common.Image buttonIcon;

    public java.lang.String buttonText_;

    public java.lang.String dismissalUrl_;

    public com.google.android.finsky.protos.nano.Link link;

    public java.lang.Integer type_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;



    public int cachedSize;








    public static CallToAction[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new CallToAction[0];
                }
            }
        }
    }

    public CallToAction() {
        clear();
    }

    public CallToAction clear() {
        this.bitField0_ = 0;
        this.type_ = Common.CallToActionType.Id.DISMISSAL == null ? null : Integer.valueOf(Common.CallToActionType.Id.DISMISSAL.getNumber());
        this.buttonText_ = "";
        this.buttonIcon = null;
        this.dismissalUrl_ = "";
        this.link = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CallToAction) {
            CallToAction callToAction = (CallToAction) o;
            int i = this.bitField0_;
            int i2 = i & 1;
            int i3 = callToAction.bitField0_;
            if (i2 == (i3 & 1) && this.type_ == callToAction.type_ && (i & 2) == (i3 & 2) && this.buttonText_.equals(callToAction.buttonText_)) {
                Common.Image image = this.buttonIcon;
                if (image == null) {
                    if (callToAction.buttonIcon != null) {
                        return false;
                    }
                } else if (!image.equals(callToAction.buttonIcon)) {
                    return false;
                }
                if ((this.bitField0_ & 4) == (callToAction.bitField0_ & 4) && this.dismissalUrl_.equals(callToAction.dismissalUrl_)) {
                    Link link = this.link;
                    if (link == null) {
                        if (callToAction.link != null) {
                            return false;
                        }
                    } else if (!link.equals(callToAction.link)) {
                        return false;
                    }
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return callToAction.unknownFieldData == null || callToAction.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(callToAction.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Integer num = this.type_;
        if (num != null) {
            hashCode = (hashCode * 31) + num.intValue();
        }
        int hashCode2 = (hashCode * 31) + this.buttonText_.hashCode();
        Common.Image image = this.buttonIcon;
        int i = 0;
        int hashCode3 = (((hashCode2 * 31) + (image == null ? 0 : image.hashCode())) * 31) + this.dismissalUrl_.hashCode();
        Link link = this.link;
        int hashCode4 = ((hashCode3 * 31) + (link == null ? 0 : link.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode4 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        if ((this.bitField0_ & 1) != 0 && (num = this.type_) != null) {
            output.writeInt32(1, num.intValue());
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.buttonText_);
        }
        Common.Image image = this.buttonIcon;
        if (image != null) {
            output.writeMessageLite(3, image);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(4, this.dismissalUrl_);
        }
        Link link = this.link;
        if (link != null) {
            output.writeMessage(5, link);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0 && (num = this.type_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, num.intValue());
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.buttonText_);
        }
        Common.Image image = this.buttonIcon;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(3, image);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.dismissalUrl_);
        }
        Link link = this.link;
        if (link != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(5, link);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public CallToAction mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.bitField0_ |= 1;
                int position = input.getPosition();
                int readInt32 = input.readInt32();
                if (readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                    this.type_ = Integer.valueOf(readInt32);
                    this.bitField0_ |= 1;
                } else {
                    input.rewindToPosition(position);
                    storeUnknownField(input, readTag);
                }
            } else if (readTag == 18) {
                this.buttonText_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.buttonIcon;
                if (image2 != null) {
                    image = image2;
                }
                this.buttonIcon = image;
            } else if (readTag == 34) {
                this.dismissalUrl_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag != 42) {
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
