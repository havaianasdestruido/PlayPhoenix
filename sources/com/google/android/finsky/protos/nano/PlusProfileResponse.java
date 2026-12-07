package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.OBSOLETE_PlusProfile;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class PlusProfileResponse extends ExtendableMessageNano<PlusProfileResponse> {
    public com.google.android.finsky.protos.nano.DocV2 partialUserProfile;

    public com.google.wireless.android.finsky.dfe.proto2api.OBSOLETE_PlusProfile plusProfile;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;

    public boolean isGplusUser_;








    public PlusProfileResponse() {
        clear();
    }

    public PlusProfileResponse clear() {
        this.bitField0_ = 0;
        this.partialUserProfile = null;
        this.isGplusUser_ = true;
        this.plusProfile = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PlusProfileResponse) {
            PlusProfileResponse plusProfileResponse = (PlusProfileResponse) o;
            DocV2 docV2 = this.partialUserProfile;
            if (docV2 == null) {
                if (plusProfileResponse.partialUserProfile != null) {
                    return false;
                }
            } else if (!docV2.equals(plusProfileResponse.partialUserProfile)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (plusProfileResponse.bitField0_ & 1) && this.isGplusUser_ == plusProfileResponse.isGplusUser_) {
                OBSOLETE_PlusProfile oBSOLETE_PlusProfile = this.plusProfile;
                if (oBSOLETE_PlusProfile == null) {
                    if (plusProfileResponse.plusProfile != null) {
                        return false;
                    }
                } else if (!oBSOLETE_PlusProfile.equals(plusProfileResponse.plusProfile)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return plusProfileResponse.unknownFieldData == null || plusProfileResponse.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(plusProfileResponse.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        DocV2 docV2 = this.partialUserProfile;
        int i = 0;
        int hashCode2 = (((hashCode * 31) + (docV2 == null ? 0 : docV2.hashCode())) * 31) + (this.isGplusUser_ ? 1231 : 1237);
        OBSOLETE_PlusProfile oBSOLETE_PlusProfile = this.plusProfile;
        int hashCode3 = ((hashCode2 * 31) + (oBSOLETE_PlusProfile == null ? 0 : oBSOLETE_PlusProfile.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        OBSOLETE_PlusProfile oBSOLETE_PlusProfile = this.plusProfile;
        if (oBSOLETE_PlusProfile != null) {
            output.writeMessageLite(1, oBSOLETE_PlusProfile);
        }
        DocV2 docV2 = this.partialUserProfile;
        if (docV2 != null) {
            output.writeMessage(2, docV2);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeBool(3, this.isGplusUser_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        OBSOLETE_PlusProfile oBSOLETE_PlusProfile = this.plusProfile;
        if (oBSOLETE_PlusProfile != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(1, oBSOLETE_PlusProfile);
        }
        DocV2 docV2 = this.partialUserProfile;
        if (docV2 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, docV2);
        }
        if ((this.bitField0_ & 1) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(3, this.isGplusUser_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public PlusProfileResponse mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                OBSOLETE_PlusProfile oBSOLETE_PlusProfile = (OBSOLETE_PlusProfile) input.readMessageLite(OBSOLETE_PlusProfile.parser());
                OBSOLETE_PlusProfile oBSOLETE_PlusProfile2 = this.plusProfile;
                if (oBSOLETE_PlusProfile2 != null) {
                    oBSOLETE_PlusProfile = oBSOLETE_PlusProfile2;
                }
                this.plusProfile = oBSOLETE_PlusProfile;
            } else if (readTag == 18) {
                if (this.partialUserProfile == null) {
                    this.partialUserProfile = new DocV2();
                }
                input.readMessage(this.partialUserProfile);
            } else if (readTag != 24) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.isGplusUser_ = input.readBool();
                this.bitField0_ |= 1;
            }
        }
    }
}
