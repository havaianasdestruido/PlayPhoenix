package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ReEngagementInfo extends ExtendableMessageNano<ReEngagementInfo> {
    public com.google.android.finsky.protos.nano.Link appDeepLink;

    public com.google.wireless.android.finsky.proto2api.Common.Image image;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int cachedSize;






    public ReEngagementInfo() {
        clear();
    }

    public ReEngagementInfo clear() {
        this.image = null;
        this.appDeepLink = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ReEngagementInfo) {
            ReEngagementInfo reEngagementInfo = (ReEngagementInfo) o;
            Common.Image image = this.image;
            if (image == null) {
                if (reEngagementInfo.image != null) {
                    return false;
                }
            } else if (!image.equals(reEngagementInfo.image)) {
                return false;
            }
            Link link = this.appDeepLink;
            if (link == null) {
                if (reEngagementInfo.appDeepLink != null) {
                    return false;
                }
            } else if (!link.equals(reEngagementInfo.appDeepLink)) {
                return false;
            }
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                return reEngagementInfo.unknownFieldData == null || reEngagementInfo.unknownFieldData.isEmpty();
            }
            return this.unknownFieldData.equals(reEngagementInfo.unknownFieldData);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Common.Image image = this.image;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (image == null ? 0 : image.hashCode());
        Link link = this.appDeepLink;
        int hashCode3 = ((hashCode2 * 31) + (link == null ? 0 : link.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Common.Image image = this.image;
        if (image != null) {
            output.writeMessageLite(1, image);
        }
        Link link = this.appDeepLink;
        if (link != null) {
            output.writeMessage(2, link);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        Common.Image image = this.image;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(1, image);
        }
        Link link = this.appDeepLink;
        if (link != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, link);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public ReEngagementInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.image;
                if (image2 != null) {
                    image = image2;
                }
                this.image = image;
            } else if (readTag != 18) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.appDeepLink == null) {
                    this.appDeepLink = new Link();
                }
                input.readMessage(this.appDeepLink);
            }
        }
    }
}
