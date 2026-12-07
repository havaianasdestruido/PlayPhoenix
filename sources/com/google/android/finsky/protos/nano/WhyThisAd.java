package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.WhyThisAdDialogBody;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class WhyThisAd extends ExtendableMessageNano<WhyThisAd> {
    public com.google.android.finsky.protos.nano.Link adSettingsUrl;

    public com.google.wireless.android.finsky.dfe.proto2api.WhyThisAdDialogBody body;

    public java.lang.String dialogBody_;

    public java.lang.String dialogNegativeActionTitle_;

    public java.lang.String dialogPositiveActionTitle_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public java.lang.String whyThisAdTitle_;


    public int bitField0_;


    public int cachedSize;









    public WhyThisAd() {
        clear();
    }

    public WhyThisAd clear() {
        this.bitField0_ = 0;
        this.whyThisAdTitle_ = "";
        this.dialogBody_ = "";
        this.dialogNegativeActionTitle_ = "";
        this.adSettingsUrl = null;
        this.dialogPositiveActionTitle_ = "";
        this.body = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof WhyThisAd) {
            WhyThisAd whyThisAd = (WhyThisAd) o;
            if ((this.bitField0_ & 1) == (whyThisAd.bitField0_ & 1) && this.whyThisAdTitle_.equals(whyThisAd.whyThisAdTitle_) && (this.bitField0_ & 2) == (whyThisAd.bitField0_ & 2) && this.dialogBody_.equals(whyThisAd.dialogBody_) && (this.bitField0_ & 4) == (whyThisAd.bitField0_ & 4) && this.dialogNegativeActionTitle_.equals(whyThisAd.dialogNegativeActionTitle_)) {
                Link link = this.adSettingsUrl;
                if (link == null) {
                    if (whyThisAd.adSettingsUrl != null) {
                        return false;
                    }
                } else if (!link.equals(whyThisAd.adSettingsUrl)) {
                    return false;
                }
                if ((this.bitField0_ & 8) == (whyThisAd.bitField0_ & 8) && this.dialogPositiveActionTitle_.equals(whyThisAd.dialogPositiveActionTitle_)) {
                    WhyThisAdDialogBody whyThisAdDialogBody = this.body;
                    if (whyThisAdDialogBody == null) {
                        if (whyThisAd.body != null) {
                            return false;
                        }
                    } else if (!whyThisAdDialogBody.equals(whyThisAd.body)) {
                        return false;
                    }
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return whyThisAd.unknownFieldData == null || whyThisAd.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(whyThisAd.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((527 + getClass().getName().hashCode()) * 31) + this.whyThisAdTitle_.hashCode()) * 31) + this.dialogBody_.hashCode()) * 31) + this.dialogNegativeActionTitle_.hashCode();
        Link link = this.adSettingsUrl;
        int i = 0;
        int hashCode2 = (((hashCode * 31) + (link == null ? 0 : link.hashCode())) * 31) + this.dialogPositiveActionTitle_.hashCode();
        WhyThisAdDialogBody whyThisAdDialogBody = this.body;
        int hashCode3 = ((hashCode2 * 31) + (whyThisAdDialogBody == null ? 0 : whyThisAdDialogBody.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.whyThisAdTitle_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.dialogBody_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(3, this.dialogNegativeActionTitle_);
        }
        Link link = this.adSettingsUrl;
        if (link != null) {
            output.writeMessage(4, link);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(5, this.dialogPositiveActionTitle_);
        }
        WhyThisAdDialogBody whyThisAdDialogBody = this.body;
        if (whyThisAdDialogBody != null) {
            output.writeMessageLite(6, whyThisAdDialogBody);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.whyThisAdTitle_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.dialogBody_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.dialogNegativeActionTitle_);
        }
        Link link = this.adSettingsUrl;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, link);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.dialogPositiveActionTitle_);
        }
        WhyThisAdDialogBody whyThisAdDialogBody = this.body;
        if (whyThisAdDialogBody != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(6, whyThisAdDialogBody);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public WhyThisAd mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.whyThisAdTitle_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                this.dialogBody_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                this.dialogNegativeActionTitle_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag == 34) {
                if (this.adSettingsUrl == null) {
                    this.adSettingsUrl = new Link();
                }
                input.readMessage(this.adSettingsUrl);
            } else if (readTag == 42) {
                this.dialogPositiveActionTitle_ = input.readString();
                this.bitField0_ |= 8;
            } else if (readTag != 50) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                WhyThisAdDialogBody whyThisAdDialogBody = (WhyThisAdDialogBody) input.readMessageLite(WhyThisAdDialogBody.parser());
                WhyThisAdDialogBody whyThisAdDialogBody2 = this.body;
                if (whyThisAdDialogBody2 != null) {
                    whyThisAdDialogBody = whyThisAdDialogBody2;
                }
                this.body = whyThisAdDialogBody;
            }
        }
    }
}
