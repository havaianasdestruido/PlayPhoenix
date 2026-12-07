package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class LiveOpsNoMediaCard extends ExtendableMessageNano<LiveOpsNoMediaCard> {
    public com.google.android.finsky.protos.nano.LiveOpsCommonInfo commonInfo;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;






    public LiveOpsNoMediaCard() {
        clear();
    }

    public LiveOpsNoMediaCard clear() {
        this.commonInfo = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof LiveOpsNoMediaCard) {
            LiveOpsNoMediaCard liveOpsNoMediaCard = (LiveOpsNoMediaCard) o;
            LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
            if (liveOpsCommonInfo == null) {
                if (liveOpsNoMediaCard.commonInfo != null) {
                    return false;
                }
            } else if (!liveOpsCommonInfo.equals(liveOpsNoMediaCard.commonInfo)) {
                return false;
            }
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                return liveOpsNoMediaCard.unknownFieldData == null || liveOpsNoMediaCard.unknownFieldData.isEmpty();
            }
            return this.unknownFieldData.equals(liveOpsNoMediaCard.unknownFieldData);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (liveOpsCommonInfo == null ? 0 : liveOpsCommonInfo.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
        if (liveOpsCommonInfo != null) {
            output.writeMessage(1, liveOpsCommonInfo);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        LiveOpsCommonInfo liveOpsCommonInfo = this.commonInfo;
        if (liveOpsCommonInfo != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, liveOpsCommonInfo);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public LiveOpsNoMediaCard mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                if (this.commonInfo == null) {
                    this.commonInfo = new LiveOpsCommonInfo();
                }
                input.readMessage(this.commonInfo);
            }
        }
    }
}
