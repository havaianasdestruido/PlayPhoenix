package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.UserSettingDirtyData;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class UserSettingDirtyData extends ExtendableMessageNano<UserSettingDirtyData> {
    private static volatile UserSettingDirtyData[] _emptyArray;

    public com.google.android.finsky.protos.nano.UserSettingsConsistencyTokens consistencyTokens;

    public java.lang.Integer type_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;







    public static UserSettingDirtyData[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new UserSettingDirtyData[0];
                }
            }
        }
    }

    public UserSettingDirtyData() {
        clear();
    }

    public UserSettingDirtyData clear() {
        this.bitField0_ = 0;
        this.type_ = UserSettingDirtyData.Type.UNDEFINED == null ? null : Integer.valueOf(UserSettingDirtyData.Type.UNDEFINED.getNumber());
        this.consistencyTokens = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof UserSettingDirtyData) {
            UserSettingDirtyData userSettingDirtyData = (UserSettingDirtyData) o;
            if ((this.bitField0_ & 1) == (userSettingDirtyData.bitField0_ & 1) && this.type_ == userSettingDirtyData.type_) {
                UserSettingsConsistencyTokens userSettingsConsistencyTokens = this.consistencyTokens;
                if (userSettingsConsistencyTokens == null) {
                    if (userSettingDirtyData.consistencyTokens != null) {
                        return false;
                    }
                } else if (!userSettingsConsistencyTokens.equals(userSettingDirtyData.consistencyTokens)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return userSettingDirtyData.unknownFieldData == null || userSettingDirtyData.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(userSettingDirtyData.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Integer num = this.type_;
        if (num != null) {
            hashCode = (hashCode * 31) + num.intValue();
        }
        UserSettingsConsistencyTokens userSettingsConsistencyTokens = this.consistencyTokens;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (userSettingsConsistencyTokens == null ? 0 : userSettingsConsistencyTokens.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        if ((this.bitField0_ & 1) != 0 && (num = this.type_) != null) {
            output.writeInt32(1, num.intValue());
        }
        UserSettingsConsistencyTokens userSettingsConsistencyTokens = this.consistencyTokens;
        if (userSettingsConsistencyTokens != null) {
            output.writeMessage(2, userSettingsConsistencyTokens);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0 && (num = this.type_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, num.intValue());
        }
        UserSettingsConsistencyTokens userSettingsConsistencyTokens = this.consistencyTokens;
        if (userSettingsConsistencyTokens != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, userSettingsConsistencyTokens);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public UserSettingDirtyData mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.bitField0_ |= 1;
                int position = input.getPosition();
                int readInt32 = input.readInt32();
                switch (readInt32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                        this.type_ = Integer.valueOf(readInt32);
                        this.bitField0_ |= 1;
                        continue;
                    default:
                        input.rewindToPosition(position);
                        storeUnknownField(input, readTag);
                        continue;
                }
            } else if (readTag != 18) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.consistencyTokens == null) {
                    this.consistencyTokens = new UserSettingsConsistencyTokens();
                }
                input.readMessage(this.consistencyTokens);
            }
        }
    }
    public static final class Type {
        public static final Type UNDEFINED = new Type();
        public int getNumber() {
            return 0;
        }
    }
}
