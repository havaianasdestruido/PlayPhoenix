package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class UserProfile {

    /* loaded from: classes.dex */
    public static final class UserProfileResponse extends ExtendableMessageNano<UserProfileResponse> {
        public com.google.protobuf.nano.FieldArray unknownFieldData;

        public com.google.android.finsky.protos.nano.DocV2 userProfile;


        public int cachedSize;







        public UserProfileResponse() {
            clear();
        }

        public UserProfileResponse clear() {
            this.userProfile = null;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof UserProfileResponse) {
                UserProfileResponse userProfileResponse = (UserProfileResponse) o;
                DocV2 docV2 = this.userProfile;
                if (docV2 == null) {
                    if (userProfileResponse.userProfile != null) {
                        return false;
                    }
                } else if (!docV2.equals(userProfileResponse.userProfile)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return userProfileResponse.unknownFieldData == null || userProfileResponse.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(userProfileResponse.unknownFieldData);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = 527 + getClass().getName().hashCode();
            DocV2 docV2 = this.userProfile;
            int i = 0;
            int hashCode2 = ((hashCode * 31) + (docV2 == null ? 0 : docV2.hashCode())) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode2 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            DocV2 docV2 = this.userProfile;
            if (docV2 != null) {
                output.writeMessage(1, docV2);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            DocV2 docV2 = this.userProfile;
            if (docV2 != null) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, docV2);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public UserProfileResponse mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                    if (this.userProfile == null) {
                        this.userProfile = new DocV2();
                    }
                    input.readMessage(this.userProfile);
                }
            }
        }
    }
}
