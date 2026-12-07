package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class NotificationCenterMessageAction extends ExtendableMessageNano<NotificationCenterMessageAction> {
    public com.google.android.finsky.protos.nano.NotificationCenterMessageActionParams actionParams;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;






    public NotificationCenterMessageAction() {
        clear();
    }

    public NotificationCenterMessageAction clear() {
        this.bitField0_ = 0;
        this.title_ = "";
        this.actionParams = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof NotificationCenterMessageAction) {
            NotificationCenterMessageAction notificationCenterMessageAction = (NotificationCenterMessageAction) o;
            if ((this.bitField0_ & 1) == (notificationCenterMessageAction.bitField0_ & 1) && this.title_.equals(notificationCenterMessageAction.title_)) {
                NotificationCenterMessageActionParams notificationCenterMessageActionParams = this.actionParams;
                if (notificationCenterMessageActionParams == null) {
                    if (notificationCenterMessageAction.actionParams != null) {
                        return false;
                    }
                } else if (!notificationCenterMessageActionParams.equals(notificationCenterMessageAction.actionParams)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return notificationCenterMessageAction.unknownFieldData == null || notificationCenterMessageAction.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(notificationCenterMessageAction.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.title_.hashCode();
        NotificationCenterMessageActionParams notificationCenterMessageActionParams = this.actionParams;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (notificationCenterMessageActionParams == null ? 0 : notificationCenterMessageActionParams.hashCode())) * 31;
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
        NotificationCenterMessageActionParams notificationCenterMessageActionParams = this.actionParams;
        if (notificationCenterMessageActionParams != null) {
            output.writeMessage(2, notificationCenterMessageActionParams);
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
        NotificationCenterMessageActionParams notificationCenterMessageActionParams = this.actionParams;
        if (notificationCenterMessageActionParams != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, notificationCenterMessageActionParams);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public NotificationCenterMessageAction mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                if (this.actionParams == null) {
                    this.actionParams = new NotificationCenterMessageActionParams();
                }
                input.readMessage(this.actionParams);
            }
        }
    }
}
