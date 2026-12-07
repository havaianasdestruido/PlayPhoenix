package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class TvEpisodeDetails extends ExtendableMessageNano<TvEpisodeDetails> {
    public java.lang.String duration_;

    public java.lang.String parentDetailsUrl_;

    public java.lang.String releaseDate_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public com.google.android.finsky.protos.nano.WatchAction[] watchAction;

    public int bitField0_;

    public int cachedSize;


    public int episodeIndex_;








    public TvEpisodeDetails() {
        clear();
    }

    public TvEpisodeDetails clear() {
        this.bitField0_ = 0;
        this.parentDetailsUrl_ = "";
        this.episodeIndex_ = 0;
        this.releaseDate_ = "";
        this.watchAction = WatchAction.emptyArray();
        this.duration_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof TvEpisodeDetails) {
            TvEpisodeDetails tvEpisodeDetails = (TvEpisodeDetails) o;
            if ((this.bitField0_ & 1) == (tvEpisodeDetails.bitField0_ & 1) && this.parentDetailsUrl_.equals(tvEpisodeDetails.parentDetailsUrl_)) {
                int i = this.bitField0_;
                int i2 = i & 2;
                int i3 = tvEpisodeDetails.bitField0_;
                if (i2 == (i3 & 2) && this.episodeIndex_ == tvEpisodeDetails.episodeIndex_ && (i & 4) == (i3 & 4) && this.releaseDate_.equals(tvEpisodeDetails.releaseDate_) && InternalNano.equals(this.watchAction, tvEpisodeDetails.watchAction) && (this.bitField0_ & 8) == (tvEpisodeDetails.bitField0_ & 8) && this.duration_.equals(tvEpisodeDetails.duration_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return tvEpisodeDetails.unknownFieldData == null || tvEpisodeDetails.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(tvEpisodeDetails.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((((((((((527 + getClass().getName().hashCode()) * 31) + this.parentDetailsUrl_.hashCode()) * 31) + this.episodeIndex_) * 31) + this.releaseDate_.hashCode()) * 31) + InternalNano.hashCode(this.watchAction)) * 31) + this.duration_.hashCode()) * 31;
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
            output.writeString(1, this.parentDetailsUrl_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeInt32(2, this.episodeIndex_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(3, this.releaseDate_);
        }
        WatchAction[] watchActionArr = this.watchAction;
        if (watchActionArr != null && watchActionArr.length > 0) {
            int i = 0;
            while (true) {
                WatchAction[] watchActionArr2 = this.watchAction;
                if (i >= watchActionArr2.length) {
                    break;
                }
                WatchAction watchAction = watchActionArr2[i];
                if (watchAction != null) {
                    output.writeMessage(4, watchAction);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(5, this.duration_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.parentDetailsUrl_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, this.episodeIndex_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.releaseDate_);
        }
        WatchAction[] watchActionArr = this.watchAction;
        if (watchActionArr != null && watchActionArr.length > 0) {
            int i = 0;
            while (true) {
                WatchAction[] watchActionArr2 = this.watchAction;
                if (i >= watchActionArr2.length) {
                    break;
                }
                WatchAction watchAction = watchActionArr2[i];
                if (watchAction != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, watchAction);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 8) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(5, this.duration_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public TvEpisodeDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.parentDetailsUrl_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 16) {
                this.episodeIndex_ = input.readInt32();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                this.releaseDate_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag == 34) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 34);
                WatchAction[] watchActionArr = this.watchAction;
                int length = watchActionArr == null ? 0 : watchActionArr.length;
                int i = repeatedFieldArrayLength + length;
                WatchAction[] watchActionArr2 = new WatchAction[i];
                if (length != 0) {
                    System.arraycopy(this.watchAction, 0, watchActionArr2, 0, length);
                }
                while (length < i - 1) {
                    watchActionArr2[length] = new WatchAction();
                    input.readMessage(watchActionArr2[length]);
                    input.readTag();
                    length++;
                }
                watchActionArr2[length] = new WatchAction();
                input.readMessage(watchActionArr2[length]);
                this.watchAction = watchActionArr2;
            } else if (readTag != 42) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.duration_ = input.readString();
                this.bitField0_ |= 8;
            }
        }
    }
}
