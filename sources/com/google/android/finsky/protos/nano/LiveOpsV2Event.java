package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class LiveOpsV2Event extends ExtendableMessageNano<LiveOpsV2Event> {
    public com.google.android.finsky.protos.nano.LiveOpsImageCard imageCard;

    public com.google.android.finsky.protos.nano.LiveOpsNoMediaCard noMediaCard;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public com.google.android.finsky.protos.nano.LiveOpsVideoCard videoCard;

    public int cachedSize;









    private int oneof_card_ = -1;

    public LiveOpsV2Event() {
        clear();
    }

    public LiveOpsV2Event clear() {
        this.oneof_card_ = -1;
        this.noMediaCard = null;
        this.oneof_card_ = -1;
        this.imageCard = null;
        this.oneof_card_ = -1;
        this.videoCard = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof LiveOpsV2Event) {
            LiveOpsV2Event liveOpsV2Event = (LiveOpsV2Event) o;
            LiveOpsNoMediaCard liveOpsNoMediaCard = this.noMediaCard;
            if (liveOpsNoMediaCard == null) {
                if (liveOpsV2Event.noMediaCard != null) {
                    return false;
                }
            } else if (!liveOpsNoMediaCard.equals(liveOpsV2Event.noMediaCard)) {
                return false;
            }
            LiveOpsImageCard liveOpsImageCard = this.imageCard;
            if (liveOpsImageCard == null) {
                if (liveOpsV2Event.imageCard != null) {
                    return false;
                }
            } else if (!liveOpsImageCard.equals(liveOpsV2Event.imageCard)) {
                return false;
            }
            LiveOpsVideoCard liveOpsVideoCard = this.videoCard;
            if (liveOpsVideoCard == null) {
                if (liveOpsV2Event.videoCard != null) {
                    return false;
                }
            } else if (!liveOpsVideoCard.equals(liveOpsV2Event.videoCard)) {
                return false;
            }
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                return liveOpsV2Event.unknownFieldData == null || liveOpsV2Event.unknownFieldData.isEmpty();
            }
            return this.unknownFieldData.equals(liveOpsV2Event.unknownFieldData);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        LiveOpsNoMediaCard liveOpsNoMediaCard = this.noMediaCard;
        if (this.oneof_card_ != 0) {
            liveOpsNoMediaCard = null;
        }
        int i = 0;
        int hashCode2 = (hashCode * 31) + (liveOpsNoMediaCard == null ? 0 : liveOpsNoMediaCard.hashCode());
        LiveOpsImageCard liveOpsImageCard = this.imageCard;
        if (this.oneof_card_ != 1) {
            liveOpsImageCard = null;
        }
        int hashCode3 = (hashCode2 * 31) + (liveOpsImageCard == null ? 0 : liveOpsImageCard.hashCode());
        LiveOpsVideoCard liveOpsVideoCard = this.videoCard;
        if (this.oneof_card_ != 2) {
            liveOpsVideoCard = null;
        }
        int hashCode4 = ((hashCode3 * 31) + (liveOpsVideoCard == null ? 0 : liveOpsVideoCard.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode4 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if (this.oneof_card_ == 0) {
            output.writeMessage(1, this.noMediaCard);
        }
        if (this.oneof_card_ == 1) {
            output.writeMessage(2, this.imageCard);
        }
        if (this.oneof_card_ == 2) {
            output.writeMessage(3, this.videoCard);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if (this.oneof_card_ == 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, this.noMediaCard);
        }
        if (this.oneof_card_ == 1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, this.imageCard);
        }
        if (this.oneof_card_ == 2) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, this.videoCard);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public LiveOpsV2Event mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.noMediaCard == null) {
                    this.noMediaCard = new LiveOpsNoMediaCard();
                }
                input.readMessage(this.noMediaCard);
                this.oneof_card_ = 0;
            } else if (readTag == 18) {
                if (this.imageCard == null) {
                    this.imageCard = new LiveOpsImageCard();
                }
                input.readMessage(this.imageCard);
                this.oneof_card_ = 1;
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.videoCard == null) {
                    this.videoCard = new LiveOpsVideoCard();
                }
                input.readMessage(this.videoCard);
                this.oneof_card_ = 2;
            }
        }
    }
}
