package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class LiveOpsImageCard extends ExtendableMessageNano<LiveOpsImageCard> {
    public com.google.android.finsky.protos.nano.LiveOpsCommonInfo commonInfo;

    public com.google.wireless.android.finsky.proto2api.Common.Image eventImage;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;







    public LiveOpsImageCard() {
        clear();
    }

    public LiveOpsImageCard clear() {
        this.commonInfo = null;
        this.eventImage = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof LiveOpsImageCard) {
            LiveOpsImageCard liveOpsImageCard = (LiveOpsImageCard) o;
            LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
            if (liveOpsCommonInfo == null) {
                if (liveOpsImageCard.commonInfo != null) {
                    return false;
                }
            } else if (!liveOpsCommonInfo.equals(liveOpsImageCard.commonInfo)) {
                return false;
            }
            Common.Image image = this.eventImage;
            if (image == null) {
                if (liveOpsImageCard.eventImage != null) {
                    return false;
                }
            } else if (!image.equals(liveOpsImageCard.eventImage)) {
                return false;
            }
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                return liveOpsImageCard.unknownFieldData == null || liveOpsImageCard.unknownFieldData.isEmpty();
            }
            return this.unknownFieldData.equals(liveOpsImageCard.unknownFieldData);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (liveOpsCommonInfo == null ? 0 : liveOpsCommonInfo.hashCode());
        Common.Image image = this.eventImage;
        int hashCode3 = ((hashCode2 * 31) + (image == null ? 0 : image.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
        if (liveOpsCommonInfo != null) {
            output.writeMessage(1, liveOpsCommonInfo);
        }
        Common.Image image = this.eventImage;
        if (image != null) {
            output.writeMessageLite(2, image);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
        if (liveOpsCommonInfo != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, liveOpsCommonInfo);
        }
        Common.Image image = this.eventImage;
        if (image != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(2, image);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public LiveOpsImageCard mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.commonInfo == null) {
                    this.commonInfo = new LiveOpsCommonInfo();
                }
                input.readMessage(this.commonInfo);
            } else if (readTag != 18) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.eventImage;
                if (image2 != null) {
                    image = image2;
                }
                this.eventImage = image;
            }
        }
    }
}
