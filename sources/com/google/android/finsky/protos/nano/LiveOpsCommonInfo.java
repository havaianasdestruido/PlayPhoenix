package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.LiveOpStatusDisplay;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Timestamp;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class LiveOpsCommonInfo extends ExtendableMessageNano<LiveOpsCommonInfo> {
    public com.google.android.finsky.protos.nano.Link cardBodyLink;

    public com.google.android.finsky.protos.nano.Link cardHeaderLink;

    public java.lang.String cardHeaderSubtitleOverride_;

    public java.lang.String eventDescription_;

    public com.google.protobuf.Timestamp eventEndTime;

    public java.lang.String eventId_;

    public com.google.protobuf.Timestamp eventStartTime;

    public com.google.wireless.android.finsky.proto2api.Common.Image eventTypeIcon;

    public java.lang.String eventTypeText_;

    public java.lang.String longEventDescription_;

    public java.lang.Integer statusDisplay_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;












    public boolean truncateEventDescription_;





    public LiveOpsCommonInfo() {
        clear();
    }

    public LiveOpsCommonInfo clear() {
        this.bitField0_ = 0;
        this.eventTypeIcon = null;
        this.eventTypeText_ = "";
        this.cardHeaderSubtitleOverride_ = "";
        this.eventStartTime = null;
        this.eventEndTime = null;
        this.eventDescription_ = "";
        this.cardHeaderLink = null;
        this.eventId_ = "";
        this.cardBodyLink = null;
        this.statusDisplay_ = LiveOpStatusDisplay.TYPE_UNKNOWN == null ? null : Integer.valueOf(LiveOpStatusDisplay.TYPE_UNKNOWN.getNumber());
        this.truncateEventDescription_ = false;
        this.longEventDescription_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof LiveOpsCommonInfo) {
            LiveOpsCommonInfo liveOpsCommonInfo = (LiveOpsCommonInfo) o;
            Common.Image image = this.eventTypeIcon;
            if (image == null) {
                if (liveOpsCommonInfo.eventTypeIcon != null) {
                    return false;
                }
            } else if (!image.equals(liveOpsCommonInfo.eventTypeIcon)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (liveOpsCommonInfo.bitField0_ & 1) && this.eventTypeText_.equals(liveOpsCommonInfo.eventTypeText_) && (this.bitField0_ & 2) == (liveOpsCommonInfo.bitField0_ & 2) && this.cardHeaderSubtitleOverride_.equals(liveOpsCommonInfo.cardHeaderSubtitleOverride_)) {
                Timestamp timestamp = this.eventStartTime;
                if (timestamp == null) {
                    if (liveOpsCommonInfo.eventStartTime != null) {
                        return false;
                    }
                } else if (!timestamp.equals(liveOpsCommonInfo.eventStartTime)) {
                    return false;
                }
                Timestamp timestamp2 = this.eventEndTime;
                if (timestamp2 == null) {
                    if (liveOpsCommonInfo.eventEndTime != null) {
                        return false;
                    }
                } else if (!timestamp2.equals(liveOpsCommonInfo.eventEndTime)) {
                    return false;
                }
                if ((this.bitField0_ & 4) == (liveOpsCommonInfo.bitField0_ & 4) && this.eventDescription_.equals(liveOpsCommonInfo.eventDescription_)) {
                    Link link = this.cardHeaderLink;
                    if (link == null) {
                        if (liveOpsCommonInfo.cardHeaderLink != null) {
                            return false;
                        }
                    } else if (!link.equals(liveOpsCommonInfo.cardHeaderLink)) {
                        return false;
                    }
                    if ((this.bitField0_ & 8) == (liveOpsCommonInfo.bitField0_ & 8) && this.eventId_.equals(liveOpsCommonInfo.eventId_)) {
                        Link link2 = this.cardBodyLink;
                        if (link2 == null) {
                            if (liveOpsCommonInfo.cardBodyLink != null) {
                                return false;
                            }
                        } else if (!link2.equals(liveOpsCommonInfo.cardBodyLink)) {
                            return false;
                        }
                        int i = this.bitField0_;
                        int i2 = i & 16;
                        int i3 = liveOpsCommonInfo.bitField0_;
                        if (i2 == (i3 & 16) && this.statusDisplay_ == liveOpsCommonInfo.statusDisplay_ && (i & 32) == (i3 & 32) && this.truncateEventDescription_ == liveOpsCommonInfo.truncateEventDescription_ && (i & 64) == (i3 & 64) && this.longEventDescription_.equals(liveOpsCommonInfo.longEventDescription_)) {
                            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                                return liveOpsCommonInfo.unknownFieldData == null || liveOpsCommonInfo.unknownFieldData.isEmpty();
                            }
                            return this.unknownFieldData.equals(liveOpsCommonInfo.unknownFieldData);
                        }
                        return false;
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
        int hashCode = 527 + getClass().getName().hashCode();
        Common.Image image = this.eventTypeIcon;
        int i = 0;
        int hashCode2 = (((((hashCode * 31) + (image == null ? 0 : image.hashCode())) * 31) + this.eventTypeText_.hashCode()) * 31) + this.cardHeaderSubtitleOverride_.hashCode();
        Timestamp timestamp = this.eventStartTime;
        int hashCode3 = (hashCode2 * 31) + (timestamp == null ? 0 : timestamp.hashCode());
        Timestamp timestamp2 = this.eventEndTime;
        int hashCode4 = (((hashCode3 * 31) + (timestamp2 == null ? 0 : timestamp2.hashCode())) * 31) + this.eventDescription_.hashCode();
        Link link = this.cardHeaderLink;
        int hashCode5 = (((hashCode4 * 31) + (link == null ? 0 : link.hashCode())) * 31) + this.eventId_.hashCode();
        Link link2 = this.cardBodyLink;
        int hashCode6 = (hashCode5 * 31) + (link2 == null ? 0 : link2.hashCode());
        Integer num = this.statusDisplay_;
        if (num != null) {
            hashCode6 = (hashCode6 * 31) + num.intValue();
        }
        int hashCode7 = ((((hashCode6 * 31) + (this.truncateEventDescription_ ? 1231 : 1237)) * 31) + this.longEventDescription_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode7 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        Common.Image image = this.eventTypeIcon;
        if (image != null) {
            output.writeMessageLite(1, image);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(2, this.eventTypeText_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(3, this.cardHeaderSubtitleOverride_);
        }
        Timestamp timestamp = this.eventStartTime;
        if (timestamp != null) {
            output.writeMessageLite(4, timestamp);
        }
        Timestamp timestamp2 = this.eventEndTime;
        if (timestamp2 != null) {
            output.writeMessageLite(5, timestamp2);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(6, this.eventDescription_);
        }
        Link link = this.cardHeaderLink;
        if (link != null) {
            output.writeMessage(7, link);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(8, this.eventId_);
        }
        Link link2 = this.cardBodyLink;
        if (link2 != null) {
            output.writeMessage(9, link2);
        }
        if ((this.bitField0_ & 16) != 0 && (num = this.statusDisplay_) != null) {
            output.writeInt32(10, num.intValue());
        }
        if ((this.bitField0_ & 32) != 0) {
            output.writeBool(11, this.truncateEventDescription_);
        }
        if ((this.bitField0_ & 64) != 0) {
            output.writeString(12, this.longEventDescription_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        Common.Image image = this.eventTypeIcon;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(1, image);
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.eventTypeText_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.cardHeaderSubtitleOverride_);
        }
        Timestamp timestamp = this.eventStartTime;
        if (timestamp != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(4, timestamp);
        }
        Timestamp timestamp2 = this.eventEndTime;
        if (timestamp2 != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(5, timestamp2);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.eventDescription_);
        }
        Link link = this.cardHeaderLink;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, link);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(8, this.eventId_);
        }
        Link link2 = this.cardBodyLink;
        if (link2 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(9, link2);
        }
        if ((this.bitField0_ & 16) != 0 && (num = this.statusDisplay_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, num.intValue());
        }
        if ((this.bitField0_ & 32) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(11, this.truncateEventDescription_);
        }
        if ((this.bitField0_ & 64) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(12, this.longEventDescription_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public LiveOpsCommonInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                    Common.Image image2 = this.eventTypeIcon;
                    if (image2 != null) {
                        image = image2;
                    }
                    this.eventTypeIcon = image;
                    break;
                case 18:
                    this.eventTypeText_ = input.readString();
                    this.bitField0_ |= 1;
                    break;
                case 26:
                    this.cardHeaderSubtitleOverride_ = input.readString();
                    this.bitField0_ |= 2;
                    break;
                case 34:
                    Timestamp timestamp = (Timestamp) input.readMessageLite(Timestamp.parser());
                    Timestamp timestamp2 = this.eventStartTime;
                    if (timestamp2 != null) {
                        timestamp = timestamp2;
                    }
                    this.eventStartTime = timestamp;
                    break;
                case 42:
                    Timestamp timestamp3 = (Timestamp) input.readMessageLite(Timestamp.parser());
                    Timestamp timestamp4 = this.eventEndTime;
                    if (timestamp4 != null) {
                        timestamp3 = timestamp4;
                    }
                    this.eventEndTime = timestamp3;
                    break;
                case 50:
                    this.eventDescription_ = input.readString();
                    this.bitField0_ |= 4;
                    break;
                case 58:
                    if (this.cardHeaderLink == null) {
                        this.cardHeaderLink = new Link();
                    }
                    input.readMessage(this.cardHeaderLink);
                    break;
                case 66:
                    this.eventId_ = input.readString();
                    this.bitField0_ |= 8;
                    break;
                case 74:
                    if (this.cardBodyLink == null) {
                        this.cardBodyLink = new Link();
                    }
                    input.readMessage(this.cardBodyLink);
                    break;
                case 80:
                    this.bitField0_ |= 16;
                    int position = input.getPosition();
                    int readInt32 = input.readInt32();
                    if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                        this.statusDisplay_ = Integer.valueOf(readInt32);
                        this.bitField0_ |= 16;
                        break;
                    } else {
                        input.rewindToPosition(position);
                        storeUnknownField(input, readTag);
                        break;
                    }
                case 88:
                    this.truncateEventDescription_ = input.readBool();
                    this.bitField0_ |= 32;
                    break;
                case 98:
                    this.longEventDescription_ = input.readString();
                    this.bitField0_ |= 64;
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
