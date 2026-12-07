package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class LiveOpsVideoCard extends ExtendableMessageNano<LiveOpsVideoCard> {
    public com.google.android.finsky.protos.nano.LiveOpsCommonInfo commonInfo;

    public com.google.wireless.android.finsky.proto2api.Common.Image eventVideo;

    public com.google.wireless.android.finsky.proto2api.Common.Image eventVideoThumbnail;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;








    public LiveOpsVideoCard() {
        clear();
    }

    public LiveOpsVideoCard clear() {
        this.commonInfo = null;
        this.eventVideo = null;
        this.eventVideoThumbnail = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof LiveOpsVideoCard) {
            LiveOpsVideoCard liveOpsVideoCard = (LiveOpsVideoCard) o;
            LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
            if (liveOpsCommonInfo == null) {
                if (liveOpsVideoCard.commonInfo != null) {
                    return false;
                }
            } else if (!liveOpsCommonInfo.equals(liveOpsVideoCard.commonInfo)) {
                return false;
            }
            Common.Image image = this.eventVideo;
            if (image == null) {
                if (liveOpsVideoCard.eventVideo != null) {
                    return false;
                }
            } else if (!image.equals(liveOpsVideoCard.eventVideo)) {
                return false;
            }
            Common.Image image2 = this.eventVideoThumbnail;
            if (image2 == null) {
                if (liveOpsVideoCard.eventVideoThumbnail != null) {
                    return false;
                }
            } else if (!image2.equals(liveOpsVideoCard.eventVideoThumbnail)) {
                return false;
            }
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                return liveOpsVideoCard.unknownFieldData == null || liveOpsVideoCard.unknownFieldData.isEmpty();
            }
            return this.unknownFieldData.equals(liveOpsVideoCard.unknownFieldData);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (liveOpsCommonInfo == null ? 0 : liveOpsCommonInfo.hashCode());
        Common.Image image = this.eventVideo;
        int hashCode3 = (hashCode2 * 31) + (image == null ? 0 : image.hashCode());
        Common.Image image2 = this.eventVideoThumbnail;
        int hashCode4 = ((hashCode3 * 31) + (image2 == null ? 0 : image2.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode4 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
        if (liveOpsCommonInfo != null) {
            output.writeMessage(1, liveOpsCommonInfo);
        }
        Common.Image image = this.eventVideo;
        if (image != null) {
            output.writeMessageLite(2, image);
        }
        Common.Image image2 = this.eventVideoThumbnail;
        if (image2 != null) {
            output.writeMessageLite(3, image2);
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
        Common.Image image = this.eventVideo;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(2, image);
        }
        Common.Image image2 = this.eventVideoThumbnail;
        if (image2 != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(3, image2);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public LiveOpsVideoCard mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
            } else if (readTag == 18) {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.eventVideo;
                if (image2 != null) {
                    image = image2;
                }
                this.eventVideo = image;
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                Common.Image image3 = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image4 = this.eventVideoThumbnail;
                if (image4 != null) {
                    image3 = image4;
                }
                this.eventVideoThumbnail = image3;
            }
        }
    }
}
