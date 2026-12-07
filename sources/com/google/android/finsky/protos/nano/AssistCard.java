package com.google.android.finsky.protos.nano;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.wireless.android.finsky.dfe.assist.cards.proto2api.Visibility;
import com.google.wireless.android.finsky.dfe.assist.dismissal.proto2api.DismissalOption;
import java.io.IOException;

/* loaded from: classes.dex */
public final class AssistCard extends ExtendableMessageNano<AssistCard> {
    public com.google.android.finsky.protos.nano.Action cardClickAction;

    public java.lang.String contentDescription_;

    public com.google.wireless.android.finsky.dfe.assist.dismissal.proto2api.DismissalOption dismissalOption;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public com.google.wireless.android.finsky.dfe.assist.cards.proto2api.Visibility visibility;

    public int bitField0_;

    public int cachedSize;









    public AssistCard() {
        clear();
    }

    public AssistCard clear() {
        this.bitField0_ = 0;
        this.visibility = null;
        this.dismissalOption = null;
        this.cardClickAction = null;
        this.contentDescription_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof AssistCard) {
            AssistCard assistCard = (AssistCard) o;
            Visibility visibility = this.visibility;
            if (visibility == null) {
                if (assistCard.visibility != null) {
                    return false;
                }
            } else if (!visibility.equals(assistCard.visibility)) {
                return false;
            }
            DismissalOption dismissalOption = this.dismissalOption;
            if (dismissalOption == null) {
                if (assistCard.dismissalOption != null) {
                    return false;
                }
            } else if (!dismissalOption.equals(assistCard.dismissalOption)) {
                return false;
            }
            Action action = this.cardClickAction;
            if (action == null) {
                if (assistCard.cardClickAction != null) {
                    return false;
                }
            } else if (!action.equals(assistCard.cardClickAction)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (assistCard.bitField0_ & 1) && this.contentDescription_.equals(assistCard.contentDescription_)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return assistCard.unknownFieldData == null || assistCard.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(assistCard.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Visibility visibility = this.visibility;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (visibility == null ? 0 : visibility.hashCode());
        DismissalOption dismissalOption = this.dismissalOption;
        int hashCode3 = (hashCode2 * 31) + (dismissalOption == null ? 0 : dismissalOption.hashCode());
        Action action = this.cardClickAction;
        int hashCode4 = ((((hashCode3 * 31) + (action == null ? 0 : action.hashCode())) * 31) + this.contentDescription_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode4 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Visibility visibility = this.visibility;
        if (visibility != null) {
            output.writeMessageLite(1, visibility);
        }
        DismissalOption dismissalOption = this.dismissalOption;
        if (dismissalOption != null) {
            output.writeMessageLite(2, dismissalOption);
        }
        Action action = this.cardClickAction;
        if (action != null) {
            output.writeMessage(3, action);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(4, this.contentDescription_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        Visibility visibility = this.visibility;
        if (visibility != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(1, visibility);
        }
        DismissalOption dismissalOption = this.dismissalOption;
        if (dismissalOption != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(2, dismissalOption);
        }
        Action action = this.cardClickAction;
        if (action != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, action);
        }
        if ((this.bitField0_ & 1) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(4, this.contentDescription_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public AssistCard mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                Visibility visibility = (Visibility) input.readMessageLite(Visibility.parser());
                Visibility visibility2 = this.visibility;
                if (visibility2 != null) {
                    visibility = visibility2;
                }
                this.visibility = visibility;
            } else if (readTag == 18) {
                DismissalOption dismissalOption = (DismissalOption) input.readMessageLite(DismissalOption.parser());
                DismissalOption dismissalOption2 = this.dismissalOption;
                if (dismissalOption2 != null) {
                    dismissalOption = dismissalOption2;
                }
                this.dismissalOption = dismissalOption;
            } else if (readTag == 26) {
                if (this.cardClickAction == null) {
                    this.cardClickAction = new Action();
                }
                input.readMessage(this.cardClickAction);
            } else if (readTag != 34) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.contentDescription_ = input.readString();
                this.bitField0_ |= 1;
            }
        }
    }
}
