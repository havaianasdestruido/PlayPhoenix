package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class PrimetimeMerchThemedContainer extends ExtendableMessageNano<PrimetimeMerchThemedContainer> {
    public com.google.android.finsky.protos.nano.PrimetimeMerchThemedContainer.CallToAction callToAction;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;



    public boolean useDarkTheme_;


    /* loaded from: classes.dex */
    public static final class CallToAction extends ExtendableMessageNano<CallToAction> {
        public java.lang.String actionText_;

        public com.google.android.finsky.protos.nano.Link link;

        public com.google.protobuf.nano.FieldArray unknownFieldData;


        public int bitField0_;

        public int cachedSize;






        public CallToAction() {
            clear();
        }

        public CallToAction clear() {
            this.bitField0_ = 0;
            this.actionText_ = "";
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
                if ((this.bitField0_ & 1) == (callToAction.bitField0_ & 1) && this.actionText_.equals(callToAction.actionText_)) {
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

        public int hashCode() {
            int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.actionText_.hashCode();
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
                output.writeString(1, this.actionText_);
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
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.actionText_);
            }
            Link link = this.link;
            if (link != null) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, link);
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
                if (readTag == 10) {
                    this.actionText_ = input.readString();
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

    public PrimetimeMerchThemedContainer() {
        clear();
    }

    public PrimetimeMerchThemedContainer clear() {
        this.bitField0_ = 0;
        this.useDarkTheme_ = false;
        this.callToAction = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PrimetimeMerchThemedContainer) {
            PrimetimeMerchThemedContainer primetimeMerchThemedContainer = (PrimetimeMerchThemedContainer) o;
            if ((this.bitField0_ & 1) == (primetimeMerchThemedContainer.bitField0_ & 1) && this.useDarkTheme_ == primetimeMerchThemedContainer.useDarkTheme_) {
                CallToAction callToAction = this.callToAction;
                if (callToAction == null) {
                    if (primetimeMerchThemedContainer.callToAction != null) {
                        return false;
                    }
                } else if (!callToAction.equals(primetimeMerchThemedContainer.callToAction)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return primetimeMerchThemedContainer.unknownFieldData == null || primetimeMerchThemedContainer.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(primetimeMerchThemedContainer.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + (this.useDarkTheme_ ? 1231 : 1237);
        CallToAction callToAction = this.callToAction;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (callToAction == null ? 0 : callToAction.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeBool(1, this.useDarkTheme_);
        }
        CallToAction callToAction = this.callToAction;
        if (callToAction != null) {
            output.writeMessage(2, callToAction);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, this.useDarkTheme_);
        }
        CallToAction callToAction = this.callToAction;
        if (callToAction != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, callToAction);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public PrimetimeMerchThemedContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.useDarkTheme_ = input.readBool();
                this.bitField0_ |= 1;
            } else if (readTag != 18) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.callToAction == null) {
                    this.callToAction = new CallToAction();
                }
                input.readMessage(this.callToAction);
            }
        }
    }
}
