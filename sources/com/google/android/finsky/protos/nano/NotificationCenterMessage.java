package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.NotificationCenterMessageState;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class NotificationCenterMessage extends ExtendableMessageNano<NotificationCenterMessage> {
    private static volatile NotificationCenterMessage[] _emptyArray;

    public com.google.android.finsky.protos.nano.NotificationCenterMessageData data;

    public java.lang.Integer state_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;


    public long sentTimestampMs_;






    public static NotificationCenterMessage[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new NotificationCenterMessage[0];
                }
            }
        }
    }

    public NotificationCenterMessage() {
        clear();
    }

    public NotificationCenterMessage clear() {
        this.bitField0_ = 0;
        this.data = null;
        this.sentTimestampMs_ = 0L;
        this.state_ = NotificationCenterMessageState.UNKNOWN_NOTIFICATION_CENTER_STATE == null ? null : Integer.valueOf(NotificationCenterMessageState.UNKNOWN_NOTIFICATION_CENTER_STATE.getNumber());
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof NotificationCenterMessage) {
            NotificationCenterMessage notificationCenterMessage = (NotificationCenterMessage) o;
            NotificationCenterMessageData notificationCenterMessageData = this.data;
            if (notificationCenterMessageData == null) {
                if (notificationCenterMessage.data != null) {
                    return false;
                }
            } else if (!notificationCenterMessageData.equals(notificationCenterMessage.data)) {
                return false;
            }
            int i = this.bitField0_;
            int i2 = i & 1;
            int i3 = notificationCenterMessage.bitField0_;
            if (i2 == (i3 & 1) && this.sentTimestampMs_ == notificationCenterMessage.sentTimestampMs_ && (i & 2) == (i3 & 2) && this.state_ == notificationCenterMessage.state_) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return notificationCenterMessage.unknownFieldData == null || notificationCenterMessage.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(notificationCenterMessage.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        NotificationCenterMessageData notificationCenterMessageData = this.data;
        int i = hashCode * 31;
        int i2 = 0;
        int hashCode2 = notificationCenterMessageData == null ? 0 : notificationCenterMessageData.hashCode();
        long j = this.sentTimestampMs_;
        int i3 = ((i + hashCode2) * 31) + ((int) (j ^ (j >>> 32)));
        Integer num = this.state_;
        if (num != null) {
            i3 = (i3 * 31) + num.intValue();
        }
        int i4 = i3 * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i2 = this.unknownFieldData.hashCode();
        }
        return i4 + i2;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        NotificationCenterMessageData notificationCenterMessageData = this.data;
        if (notificationCenterMessageData != null) {
            output.writeMessage(1, notificationCenterMessageData);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeInt64(2, this.sentTimestampMs_);
        }
        if ((this.bitField0_ & 2) != 0 && (num = this.state_) != null) {
            output.writeInt32(3, num.intValue());
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        NotificationCenterMessageData notificationCenterMessageData = this.data;
        if (notificationCenterMessageData != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, notificationCenterMessageData);
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(2, this.sentTimestampMs_);
        }
        if ((this.bitField0_ & 2) != 0 && (num = this.state_) != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(3, num.intValue());
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public NotificationCenterMessage mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.data == null) {
                    this.data = new NotificationCenterMessageData();
                }
                input.readMessage(this.data);
            } else if (readTag == 16) {
                this.sentTimestampMs_ = input.readInt64();
                this.bitField0_ |= 1;
            } else if (readTag != 24) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.bitField0_ |= 2;
                int position = input.getPosition();
                int readInt32 = input.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                    this.state_ = Integer.valueOf(readInt32);
                    this.bitField0_ |= 2;
                } else {
                    input.rewindToPosition(position);
                    storeUnknownField(input, readTag);
                }
            }
        }
    }
}
