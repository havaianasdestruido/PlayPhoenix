package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class NotificationsClusterContainer extends ExtendableMessageNano<NotificationsClusterContainer> {
    public com.google.android.finsky.protos.nano.NotificationCenterMessage[] notificationCenterMessage;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;






    public NotificationsClusterContainer() {
        clear();
    }

    public NotificationsClusterContainer clear() {
        this.notificationCenterMessage = NotificationCenterMessage.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof NotificationsClusterContainer) {
            NotificationsClusterContainer notificationsClusterContainer = (NotificationsClusterContainer) o;
            if (InternalNano.equals(this.notificationCenterMessage, notificationsClusterContainer.notificationCenterMessage)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return notificationsClusterContainer.unknownFieldData == null || notificationsClusterContainer.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(notificationsClusterContainer.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.notificationCenterMessage)) * 31;
        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
            i = 0;
        } else {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        NotificationCenterMessage[] notificationCenterMessageArr = this.notificationCenterMessage;
        if (notificationCenterMessageArr != null && notificationCenterMessageArr.length > 0) {
            int i = 0;
            while (true) {
                NotificationCenterMessage[] notificationCenterMessageArr2 = this.notificationCenterMessage;
                if (i >= notificationCenterMessageArr2.length) {
                    break;
                }
                NotificationCenterMessage notificationCenterMessage = notificationCenterMessageArr2[i];
                if (notificationCenterMessage != null) {
                    output.writeMessage(1, notificationCenterMessage);
                }
                i++;
            }
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        NotificationCenterMessage[] notificationCenterMessageArr = this.notificationCenterMessage;
        if (notificationCenterMessageArr != null && notificationCenterMessageArr.length > 0) {
            int i = 0;
            while (true) {
                NotificationCenterMessage[] notificationCenterMessageArr2 = this.notificationCenterMessage;
                if (i >= notificationCenterMessageArr2.length) {
                    break;
                }
                NotificationCenterMessage notificationCenterMessage = notificationCenterMessageArr2[i];
                if (notificationCenterMessage != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, notificationCenterMessage);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public NotificationsClusterContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag != 10) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                NotificationCenterMessage[] notificationCenterMessageArr = this.notificationCenterMessage;
                int length = notificationCenterMessageArr == null ? 0 : notificationCenterMessageArr.length;
                int i = repeatedFieldArrayLength + length;
                NotificationCenterMessage[] notificationCenterMessageArr2 = new NotificationCenterMessage[i];
                if (length != 0) {
                    System.arraycopy(this.notificationCenterMessage, 0, notificationCenterMessageArr2, 0, length);
                }
                while (length < i - 1) {
                    notificationCenterMessageArr2[length] = new NotificationCenterMessage();
                    input.readMessage(notificationCenterMessageArr2[length]);
                    input.readTag();
                    length++;
                }
                notificationCenterMessageArr2[length] = new NotificationCenterMessage();
                input.readMessage(notificationCenterMessageArr2[length]);
                this.notificationCenterMessage = notificationCenterMessageArr2;
            }
        }
    }
}
