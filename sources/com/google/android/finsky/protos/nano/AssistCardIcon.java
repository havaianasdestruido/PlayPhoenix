package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class AssistCardIcon extends ExtendableMessageNano<AssistCardIcon> {
    private static volatile AssistCardIcon[] _emptyArray;

    public com.google.android.finsky.protos.nano.Action clickAction;

    public java.lang.String contentDescription_;

    public com.google.wireless.android.finsky.proto2api.Common.Image image;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;








    public static AssistCardIcon[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new AssistCardIcon[0];
                }
            }
        }
    }

    public AssistCardIcon() {
        clear();
    }

    public AssistCardIcon clear() {
        this.bitField0_ = 0;
        this.image = null;
        this.clickAction = null;
        this.contentDescription_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof AssistCardIcon) {
            AssistCardIcon assistCardIcon = (AssistCardIcon) o;
            Common.Image image = this.image;
            if (image == null) {
                if (assistCardIcon.image != null) {
                    return false;
                }
            } else if (!image.equals(assistCardIcon.image)) {
                return false;
            }
            Action action = this.clickAction;
            if (action == null) {
                if (assistCardIcon.clickAction != null) {
                    return false;
                }
            } else if (!action.equals(assistCardIcon.clickAction)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (assistCardIcon.bitField0_ & 1) && this.contentDescription_.equals(assistCardIcon.contentDescription_)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return assistCardIcon.unknownFieldData == null || assistCardIcon.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(assistCardIcon.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Common.Image image = this.image;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (image == null ? 0 : image.hashCode());
        Action action = this.clickAction;
        int hashCode3 = ((((hashCode2 * 31) + (action == null ? 0 : action.hashCode())) * 31) + this.contentDescription_.hashCode()) * 31;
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
        Action action = this.clickAction;
        if (action != null) {
            output.writeMessage(2, action);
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
        Common.Image image = this.image;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(1, image);
        }
        Action action = this.clickAction;
        if (action != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, action);
        }
        if ((this.bitField0_ & 1) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(3, this.contentDescription_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public AssistCardIcon mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                if (this.clickAction == null) {
                    this.clickAction = new Action();
                }
                input.readMessage(this.clickAction);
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
