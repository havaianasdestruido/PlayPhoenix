package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.wireless.android.finsky.dfe.video.proto2api.WatchAction;
import java.io.IOException;

/* loaded from: classes.dex */
public final class WatchAction extends ExtendableMessageNano<WatchAction> {
    private static volatile WatchAction[] _emptyArray;

    public java.lang.String appId_;

    public java.lang.String contentAvailabilityMessage_;

    public java.lang.String distributorTitle_;

    public com.google.wireless.android.finsky.proto2api.Common.Image icon;

    public com.google.android.finsky.protos.nano.Link link;

    public com.google.wireless.android.finsky.proto2api.Common.Image logo;

    public java.lang.String offerMessage_;

    public java.lang.Integer restriction_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public java.lang.String uri_;



    public long availabilityEndDateSecond_;

    public int bitField0_;

    public int cachedSize;













    public static WatchAction[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new WatchAction[0];
                }
            }
        }
    }

    public WatchAction() {
        clear();
    }

    public WatchAction clear() {
        this.bitField0_ = 0;
        this.appId_ = "";
        this.uri_ = "";
        this.restriction_ = WatchAction.WatchRestriction.UNKNOWN == null ? null : Integer.valueOf(WatchAction.WatchRestriction.UNKNOWN.getNumber());
        this.availabilityEndDateSecond_ = 0L;
        this.link = null;
        this.icon = null;
        this.logo = null;
        this.distributorTitle_ = "";
        this.contentAvailabilityMessage_ = "";
        this.offerMessage_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof WatchAction) {
            WatchAction watchAction = (WatchAction) o;
            if ((this.bitField0_ & 1) == (watchAction.bitField0_ & 1) && this.appId_.equals(watchAction.appId_) && (this.bitField0_ & 2) == (watchAction.bitField0_ & 2) && this.uri_.equals(watchAction.uri_)) {
                int i = this.bitField0_;
                int i2 = i & 4;
                int i3 = watchAction.bitField0_;
                if (i2 == (i3 & 4) && this.restriction_ == watchAction.restriction_ && (i & 8) == (i3 & 8) && this.availabilityEndDateSecond_ == watchAction.availabilityEndDateSecond_) {
                    Link link = this.link;
                    if (link == null) {
                        if (watchAction.link != null) {
                            return false;
                        }
                    } else if (!link.equals(watchAction.link)) {
                        return false;
                    }
                    Common.Image image = this.icon;
                    if (image == null) {
                        if (watchAction.icon != null) {
                            return false;
                        }
                    } else if (!image.equals(watchAction.icon)) {
                        return false;
                    }
                    Common.Image image2 = this.logo;
                    if (image2 == null) {
                        if (watchAction.logo != null) {
                            return false;
                        }
                    } else if (!image2.equals(watchAction.logo)) {
                        return false;
                    }
                    if ((this.bitField0_ & 16) == (watchAction.bitField0_ & 16) && this.distributorTitle_.equals(watchAction.distributorTitle_) && (this.bitField0_ & 32) == (watchAction.bitField0_ & 32) && this.contentAvailabilityMessage_.equals(watchAction.contentAvailabilityMessage_) && (this.bitField0_ & 64) == (watchAction.bitField0_ & 64) && this.offerMessage_.equals(watchAction.offerMessage_)) {
                        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                            return watchAction.unknownFieldData == null || watchAction.unknownFieldData.isEmpty();
                        }
                        return this.unknownFieldData.equals(watchAction.unknownFieldData);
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
        int hashCode = ((((527 + getClass().getName().hashCode()) * 31) + this.appId_.hashCode()) * 31) + this.uri_.hashCode();
        Integer num = this.restriction_;
        if (num != null) {
            hashCode = (hashCode * 31) + num.intValue();
        }
        long j = this.availabilityEndDateSecond_;
        Link link = this.link;
        int i = ((hashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        int i2 = 0;
        int hashCode2 = i + (link == null ? 0 : link.hashCode());
        Common.Image image = this.icon;
        int hashCode3 = (hashCode2 * 31) + (image == null ? 0 : image.hashCode());
        Common.Image image2 = this.logo;
        int hashCode4 = ((((((((hashCode3 * 31) + (image2 == null ? 0 : image2.hashCode())) * 31) + this.distributorTitle_.hashCode()) * 31) + this.contentAvailabilityMessage_.hashCode()) * 31) + this.offerMessage_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i2 = this.unknownFieldData.hashCode();
        }
        return hashCode4 + i2;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.appId_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.uri_);
        }
        if ((this.bitField0_ & 4) != 0 && (num = this.restriction_) != null) {
            output.writeInt32(3, num.intValue());
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeInt64(4, this.availabilityEndDateSecond_);
        }
        Link link = this.link;
        if (link != null) {
            output.writeMessage(5, link);
        }
        Common.Image image = this.icon;
        if (image != null) {
            output.writeMessageLite(6, image);
        }
        Common.Image image2 = this.logo;
        if (image2 != null) {
            output.writeMessageLite(7, image2);
        }
        if ((this.bitField0_ & 16) != 0) {
            output.writeString(8, this.distributorTitle_);
        }
        if ((this.bitField0_ & 32) != 0) {
            output.writeString(9, this.contentAvailabilityMessage_);
        }
        if ((this.bitField0_ & 64) != 0) {
            output.writeString(10, this.offerMessage_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.appId_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.uri_);
        }
        if ((this.bitField0_ & 4) != 0 && (num = this.restriction_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, num.intValue());
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, this.availabilityEndDateSecond_);
        }
        Link link = this.link;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, link);
        }
        Common.Image image = this.icon;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(6, image);
        }
        Common.Image image2 = this.logo;
        if (image2 != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(7, image2);
        }
        if ((this.bitField0_ & 16) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(8, this.distributorTitle_);
        }
        if ((this.bitField0_ & 32) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(9, this.contentAvailabilityMessage_);
        }
        if ((this.bitField0_ & 64) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(10, this.offerMessage_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public WatchAction mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    this.appId_ = input.readString();
                    this.bitField0_ |= 1;
                    break;
                case 18:
                    this.uri_ = input.readString();
                    this.bitField0_ |= 2;
                    break;
                case 24:
                    this.bitField0_ |= 4;
                    int position = input.getPosition();
                    int readInt32 = input.readInt32();
                    if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                        this.restriction_ = Integer.valueOf(readInt32);
                        this.bitField0_ |= 4;
                        break;
                    } else {
                        input.rewindToPosition(position);
                        storeUnknownField(input, readTag);
                        break;
                    }
                case 32:
                    this.availabilityEndDateSecond_ = input.readInt64();
                    this.bitField0_ |= 8;
                    break;
                case 42:
                    if (this.link == null) {
                        this.link = new Link();
                    }
                    input.readMessage(this.link);
                    break;
                case 50:
                    Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                    Common.Image image2 = this.icon;
                    if (image2 != null) {
                        image = image2;
                    }
                    this.icon = image;
                    break;
                case 58:
                    Common.Image image3 = (Common.Image) input.readMessageLite(Common.Image.parser());
                    Common.Image image4 = this.logo;
                    if (image4 != null) {
                        image3 = image4;
                    }
                    this.logo = image3;
                    break;
                case 66:
                    this.distributorTitle_ = input.readString();
                    this.bitField0_ |= 16;
                    break;
                case 74:
                    this.contentAvailabilityMessage_ = input.readString();
                    this.bitField0_ |= 32;
                    break;
                case 82:
                    this.offerMessage_ = input.readString();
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
    public static final class WatchRestriction {
        public static final WatchRestriction UNKNOWN = new WatchRestriction();
        public int getNumber() {
            return 0;
        }
    }
}
