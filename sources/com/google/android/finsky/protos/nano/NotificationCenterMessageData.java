package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.NotificationCenterMessageIcon;
import com.google.wireless.android.finsky.dfe.proto2api.NotificationCenterMessageNotInterestedAction;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class NotificationCenterMessageData extends ExtendableMessageNano<NotificationCenterMessageData> {
    public java.lang.String content_;

    public java.lang.Integer icon_;

    public com.google.android.finsky.protos.nano.NotificationCenterMessageActionParams landingPageActionParams;

    public com.google.wireless.android.finsky.proto2api.Common.Image largeIcon;

    public com.google.wireless.android.finsky.dfe.proto2api.NotificationCenterMessageNotInterestedAction notInterestedAction;

    public java.lang.String notificationId_;

    public com.google.android.finsky.protos.nano.NotificationCenterMessageAction primaryAction;

    public com.google.android.finsky.protos.nano.NotificationCenterMessageAction secondaryAction;

    public java.lang.String tickerText_;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;









    public byte[] serverLogsCookie_;







    public NotificationCenterMessageData() {
        clear();
    }

    public NotificationCenterMessageData clear() {
        this.bitField0_ = 0;
        this.notificationId_ = "";
        this.icon_ = NotificationCenterMessageIcon.UNKNOWN_NOTIFICATION_CENTER_MESSAGE_ICON == null ? null : Integer.valueOf(NotificationCenterMessageIcon.UNKNOWN_NOTIFICATION_CENTER_MESSAGE_ICON.getNumber());
        this.largeIcon = null;
        this.title_ = "";
        this.content_ = "";
        this.tickerText_ = "";
        this.landingPageActionParams = null;
        this.primaryAction = null;
        this.secondaryAction = null;
        this.notInterestedAction = null;
        this.serverLogsCookie_ = WireFormatNano.EMPTY_BYTES;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof NotificationCenterMessageData) {
            NotificationCenterMessageData notificationCenterMessageData = (NotificationCenterMessageData) o;
            if ((this.bitField0_ & 1) == (notificationCenterMessageData.bitField0_ & 1) && this.notificationId_.equals(notificationCenterMessageData.notificationId_) && (this.bitField0_ & 2) == (notificationCenterMessageData.bitField0_ & 2) && this.icon_ == notificationCenterMessageData.icon_) {
                Common.Image image = this.largeIcon;
                if (image == null) {
                    if (notificationCenterMessageData.largeIcon != null) {
                        return false;
                    }
                } else if (!image.equals(notificationCenterMessageData.largeIcon)) {
                    return false;
                }
                if ((this.bitField0_ & 4) == (notificationCenterMessageData.bitField0_ & 4) && this.title_.equals(notificationCenterMessageData.title_) && (this.bitField0_ & 8) == (notificationCenterMessageData.bitField0_ & 8) && this.content_.equals(notificationCenterMessageData.content_) && (this.bitField0_ & 16) == (notificationCenterMessageData.bitField0_ & 16) && this.tickerText_.equals(notificationCenterMessageData.tickerText_)) {
                    NotificationCenterMessageActionParams notificationCenterMessageActionParams = this.landingPageActionParams;
                    if (notificationCenterMessageActionParams == null) {
                        if (notificationCenterMessageData.landingPageActionParams != null) {
                            return false;
                        }
                    } else if (!notificationCenterMessageActionParams.equals(notificationCenterMessageData.landingPageActionParams)) {
                        return false;
                    }
                    NotificationCenterMessageAction notificationCenterMessageAction = this.primaryAction;
                    if (notificationCenterMessageAction == null) {
                        if (notificationCenterMessageData.primaryAction != null) {
                            return false;
                        }
                    } else if (!notificationCenterMessageAction.equals(notificationCenterMessageData.primaryAction)) {
                        return false;
                    }
                    NotificationCenterMessageAction notificationCenterMessageAction2 = this.secondaryAction;
                    if (notificationCenterMessageAction2 == null) {
                        if (notificationCenterMessageData.secondaryAction != null) {
                            return false;
                        }
                    } else if (!notificationCenterMessageAction2.equals(notificationCenterMessageData.secondaryAction)) {
                        return false;
                    }
                    NotificationCenterMessageNotInterestedAction notificationCenterMessageNotInterestedAction = this.notInterestedAction;
                    if (notificationCenterMessageNotInterestedAction == null) {
                        if (notificationCenterMessageData.notInterestedAction != null) {
                            return false;
                        }
                    } else if (!notificationCenterMessageNotInterestedAction.equals(notificationCenterMessageData.notInterestedAction)) {
                        return false;
                    }
                    if ((this.bitField0_ & 32) == (notificationCenterMessageData.bitField0_ & 32) && Arrays.equals(this.serverLogsCookie_, notificationCenterMessageData.serverLogsCookie_)) {
                        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                            return notificationCenterMessageData.unknownFieldData == null || notificationCenterMessageData.unknownFieldData.isEmpty();
                        }
                        return this.unknownFieldData.equals(notificationCenterMessageData.unknownFieldData);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.notificationId_.hashCode();
        Integer num = this.icon_;
        if (num != null) {
            hashCode = (hashCode * 31) + num.intValue();
        }
        Common.Image image = this.largeIcon;
        int i = 0;
        int hashCode2 = (((((((hashCode * 31) + (image == null ? 0 : image.hashCode())) * 31) + this.title_.hashCode()) * 31) + this.content_.hashCode()) * 31) + this.tickerText_.hashCode();
        NotificationCenterMessageActionParams notificationCenterMessageActionParams = this.landingPageActionParams;
        int hashCode3 = (hashCode2 * 31) + (notificationCenterMessageActionParams == null ? 0 : notificationCenterMessageActionParams.hashCode());
        NotificationCenterMessageAction notificationCenterMessageAction = this.primaryAction;
        int hashCode4 = (hashCode3 * 31) + (notificationCenterMessageAction == null ? 0 : notificationCenterMessageAction.hashCode());
        NotificationCenterMessageAction notificationCenterMessageAction2 = this.secondaryAction;
        int hashCode5 = (hashCode4 * 31) + (notificationCenterMessageAction2 == null ? 0 : notificationCenterMessageAction2.hashCode());
        NotificationCenterMessageNotInterestedAction notificationCenterMessageNotInterestedAction = this.notInterestedAction;
        int hashCode6 = ((((hashCode5 * 31) + (notificationCenterMessageNotInterestedAction == null ? 0 : notificationCenterMessageNotInterestedAction.hashCode())) * 31) + Arrays.hashCode(this.serverLogsCookie_)) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode6 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.notificationId_);
        }
        if ((this.bitField0_ & 2) != 0 && (num = this.icon_) != null) {
            output.writeInt32(2, num.intValue());
        }
        Common.Image image = this.largeIcon;
        if (image != null) {
            output.writeMessageLite(3, image);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(4, this.title_);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(5, this.content_);
        }
        if ((this.bitField0_ & 16) != 0) {
            output.writeString(6, this.tickerText_);
        }
        NotificationCenterMessageActionParams notificationCenterMessageActionParams = this.landingPageActionParams;
        if (notificationCenterMessageActionParams != null) {
            output.writeMessage(7, notificationCenterMessageActionParams);
        }
        NotificationCenterMessageAction notificationCenterMessageAction = this.primaryAction;
        if (notificationCenterMessageAction != null) {
            output.writeMessage(8, notificationCenterMessageAction);
        }
        NotificationCenterMessageAction notificationCenterMessageAction2 = this.secondaryAction;
        if (notificationCenterMessageAction2 != null) {
            output.writeMessage(9, notificationCenterMessageAction2);
        }
        if ((this.bitField0_ & 32) != 0) {
            output.writeBytes(10, this.serverLogsCookie_);
        }
        NotificationCenterMessageNotInterestedAction notificationCenterMessageNotInterestedAction = this.notInterestedAction;
        if (notificationCenterMessageNotInterestedAction != null) {
            output.writeMessageLite(11, notificationCenterMessageNotInterestedAction);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.notificationId_);
        }
        if ((this.bitField0_ & 2) != 0 && (num = this.icon_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, num.intValue());
        }
        Common.Image image = this.largeIcon;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(3, image);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.title_);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.content_);
        }
        if ((this.bitField0_ & 16) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.tickerText_);
        }
        NotificationCenterMessageActionParams notificationCenterMessageActionParams = this.landingPageActionParams;
        if (notificationCenterMessageActionParams != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, notificationCenterMessageActionParams);
        }
        NotificationCenterMessageAction notificationCenterMessageAction = this.primaryAction;
        if (notificationCenterMessageAction != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(8, notificationCenterMessageAction);
        }
        NotificationCenterMessageAction notificationCenterMessageAction2 = this.secondaryAction;
        if (notificationCenterMessageAction2 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(9, notificationCenterMessageAction2);
        }
        if ((this.bitField0_ & 32) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(10, this.serverLogsCookie_);
        }
        NotificationCenterMessageNotInterestedAction notificationCenterMessageNotInterestedAction = this.notInterestedAction;
        if (notificationCenterMessageNotInterestedAction != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(11, notificationCenterMessageNotInterestedAction);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public NotificationCenterMessageData mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    this.notificationId_ = input.readString();
                    this.bitField0_ |= 1;
                    break;
                case 16:
                    this.bitField0_ |= 2;
                    int position = input.getPosition();
                    int readInt32 = input.readInt32();
                    if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                        this.icon_ = Integer.valueOf(readInt32);
                        this.bitField0_ |= 2;
                        break;
                    } else {
                        input.rewindToPosition(position);
                        storeUnknownField(input, readTag);
                        break;
                    }
                case 26:
                    Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                    Common.Image image2 = this.largeIcon;
                    if (image2 != null) {
                        image = image2;
                    }
                    this.largeIcon = image;
                    break;
                case 34:
                    this.title_ = input.readString();
                    this.bitField0_ |= 4;
                    break;
                case 42:
                    this.content_ = input.readString();
                    this.bitField0_ |= 8;
                    break;
                case 50:
                    this.tickerText_ = input.readString();
                    this.bitField0_ |= 16;
                    break;
                case 58:
                    if (this.landingPageActionParams == null) {
                        this.landingPageActionParams = new NotificationCenterMessageActionParams();
                    }
                    input.readMessage(this.landingPageActionParams);
                    break;
                case 66:
                    if (this.primaryAction == null) {
                        this.primaryAction = new NotificationCenterMessageAction();
                    }
                    input.readMessage(this.primaryAction);
                    break;
                case 74:
                    if (this.secondaryAction == null) {
                        this.secondaryAction = new NotificationCenterMessageAction();
                    }
                    input.readMessage(this.secondaryAction);
                    break;
                case 82:
                    this.serverLogsCookie_ = input.readBytes();
                    this.bitField0_ |= 32;
                    break;
                case 90:
                    NotificationCenterMessageNotInterestedAction notificationCenterMessageNotInterestedAction = (NotificationCenterMessageNotInterestedAction) input.readMessageLite(NotificationCenterMessageNotInterestedAction.parser());
                    NotificationCenterMessageNotInterestedAction notificationCenterMessageNotInterestedAction2 = this.notInterestedAction;
                    if (notificationCenterMessageNotInterestedAction2 != null) {
                        notificationCenterMessageNotInterestedAction = notificationCenterMessageNotInterestedAction2;
                    }
                    this.notInterestedAction = notificationCenterMessageNotInterestedAction;
                    break;
                default:
                    if (super.storeUnknownField(input, readTag)) {
                        break;
                    } else {
                        return this;
                    }
            }
        }
    }
}
