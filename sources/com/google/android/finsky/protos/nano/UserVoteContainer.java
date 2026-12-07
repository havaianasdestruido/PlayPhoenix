package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.UserVoteContainerState;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Timestamp;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class UserVoteContainer extends ExtendableMessageNano<UserVoteContainer> {
    public com.google.android.finsky.protos.nano.CompletionDialog completionDialog;

    public com.google.protobuf.Timestamp endTime;

    public java.lang.String pageDocid_;

    public java.lang.Integer state_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;



    public int numVotesLeft_;







    public UserVoteContainer() {
        clear();
    }

    public UserVoteContainer clear() {
        this.bitField0_ = 0;
        this.state_ = UserVoteContainerState.UNKNOWN_VOTE_CONTAINER_STATE == null ? null : Integer.valueOf(UserVoteContainerState.UNKNOWN_VOTE_CONTAINER_STATE.getNumber());
        this.numVotesLeft_ = 0;
        this.endTime = null;
        this.completionDialog = null;
        this.pageDocid_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof UserVoteContainer) {
            UserVoteContainer userVoteContainer = (UserVoteContainer) o;
            int i = this.bitField0_;
            int i2 = i & 1;
            int i3 = userVoteContainer.bitField0_;
            if (i2 == (i3 & 1) && this.state_ == userVoteContainer.state_ && (i & 2) == (i3 & 2) && this.numVotesLeft_ == userVoteContainer.numVotesLeft_) {
                Timestamp timestamp = this.endTime;
                if (timestamp == null) {
                    if (userVoteContainer.endTime != null) {
                        return false;
                    }
                } else if (!timestamp.equals(userVoteContainer.endTime)) {
                    return false;
                }
                CompletionDialog completionDialog = this.completionDialog;
                if (completionDialog == null) {
                    if (userVoteContainer.completionDialog != null) {
                        return false;
                    }
                } else if (!completionDialog.equals(userVoteContainer.completionDialog)) {
                    return false;
                }
                if ((this.bitField0_ & 4) == (userVoteContainer.bitField0_ & 4) && this.pageDocid_.equals(userVoteContainer.pageDocid_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return userVoteContainer.unknownFieldData == null || userVoteContainer.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(userVoteContainer.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Integer num = this.state_;
        if (num != null) {
            hashCode = (hashCode * 31) + num.intValue();
        }
        int i = (hashCode * 31) + this.numVotesLeft_;
        Timestamp timestamp = this.endTime;
        int i2 = 0;
        int hashCode2 = (i * 31) + (timestamp == null ? 0 : timestamp.hashCode());
        CompletionDialog completionDialog = this.completionDialog;
        int hashCode3 = ((((hashCode2 * 31) + (completionDialog == null ? 0 : completionDialog.hashCode())) * 31) + this.pageDocid_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i2 = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i2;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        if ((this.bitField0_ & 1) != 0 && (num = this.state_) != null) {
            output.writeInt32(1, num.intValue());
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeInt32(2, this.numVotesLeft_);
        }
        Timestamp timestamp = this.endTime;
        if (timestamp != null) {
            output.writeMessageLite(3, timestamp);
        }
        CompletionDialog completionDialog = this.completionDialog;
        if (completionDialog != null) {
            output.writeMessage(4, completionDialog);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(5, this.pageDocid_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0 && (num = this.state_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, num.intValue());
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, this.numVotesLeft_);
        }
        Timestamp timestamp = this.endTime;
        if (timestamp != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(3, timestamp);
        }
        CompletionDialog completionDialog = this.completionDialog;
        if (completionDialog != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, completionDialog);
        }
        if ((this.bitField0_ & 4) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(5, this.pageDocid_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public UserVoteContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.bitField0_ |= 1;
                int position = input.getPosition();
                int readInt32 = input.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                    this.state_ = Integer.valueOf(readInt32);
                    this.bitField0_ |= 1;
                } else {
                    input.rewindToPosition(position);
                    storeUnknownField(input, readTag);
                }
            } else if (readTag == 16) {
                this.numVotesLeft_ = input.readInt32();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                Timestamp timestamp = (Timestamp) input.readMessageLite(Timestamp.parser());
                Timestamp timestamp2 = this.endTime;
                if (timestamp2 != null) {
                    timestamp = timestamp2;
                }
                this.endTime = timestamp;
            } else if (readTag == 34) {
                if (this.completionDialog == null) {
                    this.completionDialog = new CompletionDialog();
                }
                input.readMessage(this.completionDialog);
            } else if (readTag != 42) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.pageDocid_ = input.readString();
                this.bitField0_ |= 4;
            }
        }
    }
}
