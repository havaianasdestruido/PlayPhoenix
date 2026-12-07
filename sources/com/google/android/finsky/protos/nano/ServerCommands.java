package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ServerCommands extends ExtendableMessageNano<ServerCommands> {
    public java.lang.String displayErrorMessage_;

    public java.lang.String logErrorStacktrace_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public com.google.android.finsky.protos.nano.UserSettingDirtyData[] userSettingDirtyData;

    public int bitField0_;

    public int cachedSize;

    public boolean clearCache_;








    public boolean getClearCache() {
        return this.clearCache_;
    }

    public String getDisplayErrorMessage() {
        return this.displayErrorMessage_;
    }

    public boolean hasDisplayErrorMessage() {
        return (this.bitField0_ & 2) != 0;
    }

    public String getLogErrorStacktrace() {
        return this.logErrorStacktrace_;
    }

    public boolean hasLogErrorStacktrace() {
        return (this.bitField0_ & 4) != 0;
    }

    public ServerCommands() {
        clear();
    }

    public ServerCommands clear() {
        this.bitField0_ = 0;
        this.clearCache_ = false;
        this.displayErrorMessage_ = "";
        this.logErrorStacktrace_ = "";
        this.userSettingDirtyData = UserSettingDirtyData.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ServerCommands) {
            ServerCommands serverCommands = (ServerCommands) o;
            int i = this.bitField0_;
            int i2 = i & 1;
            int i3 = serverCommands.bitField0_;
            if (i2 == (i3 & 1) && this.clearCache_ == serverCommands.clearCache_ && (i & 2) == (i3 & 2) && this.displayErrorMessage_.equals(serverCommands.displayErrorMessage_) && (this.bitField0_ & 4) == (serverCommands.bitField0_ & 4) && this.logErrorStacktrace_.equals(serverCommands.logErrorStacktrace_) && InternalNano.equals(this.userSettingDirtyData, serverCommands.userSettingDirtyData)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return serverCommands.unknownFieldData == null || serverCommands.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(serverCommands.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((((((((527 + getClass().getName().hashCode()) * 31) + (this.clearCache_ ? 1231 : 1237)) * 31) + this.displayErrorMessage_.hashCode()) * 31) + this.logErrorStacktrace_.hashCode()) * 31) + InternalNano.hashCode(this.userSettingDirtyData)) * 31;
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
            output.writeBool(1, this.clearCache_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.displayErrorMessage_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(3, this.logErrorStacktrace_);
        }
        UserSettingDirtyData[] userSettingDirtyDataArr = this.userSettingDirtyData;
        if (userSettingDirtyDataArr != null && userSettingDirtyDataArr.length > 0) {
            int i = 0;
            while (true) {
                UserSettingDirtyData[] userSettingDirtyDataArr2 = this.userSettingDirtyData;
                if (i >= userSettingDirtyDataArr2.length) {
                    break;
                }
                UserSettingDirtyData userSettingDirtyData = userSettingDirtyDataArr2[i];
                if (userSettingDirtyData != null) {
                    output.writeMessage(4, userSettingDirtyData);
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
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, this.clearCache_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.displayErrorMessage_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.logErrorStacktrace_);
        }
        UserSettingDirtyData[] userSettingDirtyDataArr = this.userSettingDirtyData;
        if (userSettingDirtyDataArr != null && userSettingDirtyDataArr.length > 0) {
            int i = 0;
            while (true) {
                UserSettingDirtyData[] userSettingDirtyDataArr2 = this.userSettingDirtyData;
                if (i >= userSettingDirtyDataArr2.length) {
                    break;
                }
                UserSettingDirtyData userSettingDirtyData = userSettingDirtyDataArr2[i];
                if (userSettingDirtyData != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, userSettingDirtyData);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public ServerCommands mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.clearCache_ = input.readBool();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                this.displayErrorMessage_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                this.logErrorStacktrace_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag != 34) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 34);
                UserSettingDirtyData[] userSettingDirtyDataArr = this.userSettingDirtyData;
                int length = userSettingDirtyDataArr == null ? 0 : userSettingDirtyDataArr.length;
                int i = repeatedFieldArrayLength + length;
                UserSettingDirtyData[] userSettingDirtyDataArr2 = new UserSettingDirtyData[i];
                if (length != 0) {
                    System.arraycopy(this.userSettingDirtyData, 0, userSettingDirtyDataArr2, 0, length);
                }
                while (length < i - 1) {
                    userSettingDirtyDataArr2[length] = new UserSettingDirtyData();
                    input.readMessage(userSettingDirtyDataArr2[length]);
                    input.readTag();
                    length++;
                }
                userSettingDirtyDataArr2[length] = new UserSettingDirtyData();
                input.readMessage(userSettingDirtyDataArr2[length]);
                this.userSettingDirtyData = userSettingDirtyDataArr2;
            }
        }
    }
}
