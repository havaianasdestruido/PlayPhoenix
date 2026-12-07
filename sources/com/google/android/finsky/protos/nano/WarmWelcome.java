package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class WarmWelcome extends ExtendableMessageNano<WarmWelcome> {
    public com.google.android.finsky.protos.nano.CallToAction[] action;

    public com.google.android.finsky.protos.nano.CallToAction closeAction;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;



    public boolean useLightBackground_;




    public WarmWelcome() {
        clear();
    }

    public WarmWelcome clear() {
        this.bitField0_ = 0;
        this.action = CallToAction.emptyArray();
        this.useLightBackground_ = false;
        this.closeAction = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof WarmWelcome) {
            WarmWelcome warmWelcome = (WarmWelcome) o;
            if (InternalNano.equals(this.action, warmWelcome.action) && (this.bitField0_ & 1) == (warmWelcome.bitField0_ & 1) && this.useLightBackground_ == warmWelcome.useLightBackground_) {
                CallToAction callToAction = this.closeAction;
                if (callToAction == null) {
                    if (warmWelcome.closeAction != null) {
                        return false;
                    }
                } else if (!callToAction.equals(warmWelcome.closeAction)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return warmWelcome.unknownFieldData == null || warmWelcome.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(warmWelcome.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.action)) * 31) + (this.useLightBackground_ ? 1231 : 1237);
        CallToAction callToAction = this.closeAction;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (callToAction == null ? 0 : callToAction.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        CallToAction[] callToActionArr = this.action;
        if (callToActionArr != null && callToActionArr.length > 0) {
            int i = 0;
            while (true) {
                CallToAction[] callToActionArr2 = this.action;
                if (i >= callToActionArr2.length) {
                    break;
                }
                CallToAction callToAction = callToActionArr2[i];
                if (callToAction != null) {
                    output.writeMessage(1, callToAction);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeBool(2, this.useLightBackground_);
        }
        CallToAction callToAction2 = this.closeAction;
        if (callToAction2 != null) {
            output.writeMessage(3, callToAction2);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        CallToAction[] callToActionArr = this.action;
        if (callToActionArr != null && callToActionArr.length > 0) {
            int i = 0;
            while (true) {
                CallToAction[] callToActionArr2 = this.action;
                if (i >= callToActionArr2.length) {
                    break;
                }
                CallToAction callToAction = callToActionArr2[i];
                if (callToAction != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, callToAction);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(2, this.useLightBackground_);
        }
        CallToAction callToAction2 = this.closeAction;
        if (callToAction2 != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, callToAction2);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public WarmWelcome mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                CallToAction[] callToActionArr = this.action;
                int length = callToActionArr == null ? 0 : callToActionArr.length;
                int i = repeatedFieldArrayLength + length;
                CallToAction[] callToActionArr2 = new CallToAction[i];
                if (length != 0) {
                    System.arraycopy(this.action, 0, callToActionArr2, 0, length);
                }
                while (length < i - 1) {
                    callToActionArr2[length] = new CallToAction();
                    input.readMessage(callToActionArr2[length]);
                    input.readTag();
                    length++;
                }
                callToActionArr2[length] = new CallToAction();
                input.readMessage(callToActionArr2[length]);
                this.action = callToActionArr2;
            } else if (readTag == 16) {
                this.useLightBackground_ = input.readBool();
                this.bitField0_ |= 1;
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.closeAction == null) {
                    this.closeAction = new CallToAction();
                }
                input.readMessage(this.closeAction);
            }
        }
    }
}
