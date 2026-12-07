package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class UserSettingsConsistencyTokens extends ExtendableMessageNano<UserSettingsConsistencyTokens> {
    private static volatile ConsistencyTokenInfo[] _emptyArray;
    public com.google.android.finsky.protos.nano.UserSettingsConsistencyTokens.ConsistencyTokenInfo[] consistencyTokenInfo;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;




    /* loaded from: classes.dex */
    public static final class ConsistencyTokenInfo extends ExtendableMessageNano<ConsistencyTokenInfo> {

        public java.lang.String consistencyToken_;

        public java.lang.String requestHeader_;

        public com.google.protobuf.nano.FieldArray unknownFieldData;


        public int bitField0_;

        public int cachedSize;







        public static ConsistencyTokenInfo[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    if (_emptyArray == null) {
                        _emptyArray = new ConsistencyTokenInfo[0];
                    }
                }
            }
        }

        public ConsistencyTokenInfo() {
            clear();
        }

        public ConsistencyTokenInfo clear() {
            this.bitField0_ = 0;
            this.requestHeader_ = "";
            this.consistencyToken_ = "";
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof ConsistencyTokenInfo) {
                ConsistencyTokenInfo consistencyTokenInfo = (ConsistencyTokenInfo) o;
                if ((this.bitField0_ & 1) == (consistencyTokenInfo.bitField0_ & 1) && this.requestHeader_.equals(consistencyTokenInfo.requestHeader_) && (this.bitField0_ & 2) == (consistencyTokenInfo.bitField0_ & 2) && this.consistencyToken_.equals(consistencyTokenInfo.consistencyToken_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return consistencyTokenInfo.unknownFieldData == null || consistencyTokenInfo.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(consistencyTokenInfo.unknownFieldData);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int hashCode = (((((527 + getClass().getName().hashCode()) * 31) + this.requestHeader_.hashCode()) * 31) + this.consistencyToken_.hashCode()) * 31;
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                i = 0;
            } else {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                output.writeString(1, this.requestHeader_);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeString(2, this.consistencyToken_);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            if ((this.bitField0_ & 1) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.requestHeader_);
            }
            if ((this.bitField0_ & 2) != 0) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(2, this.consistencyToken_);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public ConsistencyTokenInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    this.requestHeader_ = input.readString();
                    this.bitField0_ |= 1;
                } else if (readTag != 18) {
                    if (!super.storeUnknownField(input, readTag)) {
                        return this;
                    }
                } else {
                    this.consistencyToken_ = input.readString();
                    this.bitField0_ |= 2;
                }
            }
        }
    }

    public UserSettingsConsistencyTokens() {
        clear();
    }

    public UserSettingsConsistencyTokens clear() {
        this.consistencyTokenInfo = ConsistencyTokenInfo.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof UserSettingsConsistencyTokens) {
            UserSettingsConsistencyTokens userSettingsConsistencyTokens = (UserSettingsConsistencyTokens) o;
            if (InternalNano.equals(this.consistencyTokenInfo, userSettingsConsistencyTokens.consistencyTokenInfo)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return userSettingsConsistencyTokens.unknownFieldData == null || userSettingsConsistencyTokens.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(userSettingsConsistencyTokens.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.consistencyTokenInfo)) * 31;
        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
            i = 0;
        } else {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        ConsistencyTokenInfo[] consistencyTokenInfoArr = this.consistencyTokenInfo;
        if (consistencyTokenInfoArr != null && consistencyTokenInfoArr.length > 0) {
            int i = 0;
            while (true) {
                ConsistencyTokenInfo[] consistencyTokenInfoArr2 = this.consistencyTokenInfo;
                if (i >= consistencyTokenInfoArr2.length) {
                    break;
                }
                ConsistencyTokenInfo consistencyTokenInfo = consistencyTokenInfoArr2[i];
                if (consistencyTokenInfo != null) {
                    output.writeMessage(1, consistencyTokenInfo);
                }
                i++;
            }
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        ConsistencyTokenInfo[] consistencyTokenInfoArr = this.consistencyTokenInfo;
        if (consistencyTokenInfoArr != null && consistencyTokenInfoArr.length > 0) {
            int i = 0;
            while (true) {
                ConsistencyTokenInfo[] consistencyTokenInfoArr2 = this.consistencyTokenInfo;
                if (i >= consistencyTokenInfoArr2.length) {
                    break;
                }
                ConsistencyTokenInfo consistencyTokenInfo = consistencyTokenInfoArr2[i];
                if (consistencyTokenInfo != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, consistencyTokenInfo);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public UserSettingsConsistencyTokens mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                ConsistencyTokenInfo[] consistencyTokenInfoArr = this.consistencyTokenInfo;
                int length = consistencyTokenInfoArr == null ? 0 : consistencyTokenInfoArr.length;
                int i = repeatedFieldArrayLength + length;
                ConsistencyTokenInfo[] consistencyTokenInfoArr2 = new ConsistencyTokenInfo[i];
                if (length != 0) {
                    System.arraycopy(this.consistencyTokenInfo, 0, consistencyTokenInfoArr2, 0, length);
                }
                while (length < i - 1) {
                    consistencyTokenInfoArr2[length] = new ConsistencyTokenInfo();
                    input.readMessage(consistencyTokenInfoArr2[length]);
                    input.readTag();
                    length++;
                }
                consistencyTokenInfoArr2[length] = new ConsistencyTokenInfo();
                input.readMessage(consistencyTokenInfoArr2[length]);
                this.consistencyTokenInfo = consistencyTokenInfoArr2;
            }
        }
    }
}
