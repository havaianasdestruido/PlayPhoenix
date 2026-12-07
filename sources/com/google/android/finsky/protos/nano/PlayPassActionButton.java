package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class PlayPassActionButton extends ExtendableMessageNano<PlayPassActionButton> {
    public java.lang.String actionButtonDescription_;

    public com.google.android.finsky.protos.nano.Link actionButtonLink;

    public java.lang.String actionButtonText_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;




    public int bitField0_;

    public int cachedSize;





    public PlayPassActionButton() {
        clear();
    }

    public PlayPassActionButton clear() {
        this.bitField0_ = 0;
        this.actionButtonText_ = "";
        this.actionButtonLink = null;
        this.actionButtonDescription_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PlayPassActionButton) {
            PlayPassActionButton playPassActionButton = (PlayPassActionButton) o;
            if ((this.bitField0_ & 1) == (playPassActionButton.bitField0_ & 1) && this.actionButtonText_.equals(playPassActionButton.actionButtonText_)) {
                Link link = this.actionButtonLink;
                if (link == null) {
                    if (playPassActionButton.actionButtonLink != null) {
                        return false;
                    }
                } else if (!link.equals(playPassActionButton.actionButtonLink)) {
                    return false;
                }
                if ((this.bitField0_ & 2) == (playPassActionButton.bitField0_ & 2) && this.actionButtonDescription_.equals(playPassActionButton.actionButtonDescription_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return playPassActionButton.unknownFieldData == null || playPassActionButton.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(playPassActionButton.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.actionButtonText_.hashCode();
        Link link = this.actionButtonLink;
        int i = 0;
        int hashCode2 = ((((hashCode * 31) + (link == null ? 0 : link.hashCode())) * 31) + this.actionButtonDescription_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.actionButtonText_);
        }
        Link link = this.actionButtonLink;
        if (link != null) {
            output.writeMessage(2, link);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(3, this.actionButtonDescription_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.actionButtonText_);
        }
        Link link = this.actionButtonLink;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, link);
        }
        if ((this.bitField0_ & 2) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(3, this.actionButtonDescription_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public PlayPassActionButton mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.actionButtonText_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                if (this.actionButtonLink == null) {
                    this.actionButtonLink = new Link();
                }
                input.readMessage(this.actionButtonLink);
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.actionButtonDescription_ = input.readString();
                this.bitField0_ |= 2;
            }
        }
    }
}
