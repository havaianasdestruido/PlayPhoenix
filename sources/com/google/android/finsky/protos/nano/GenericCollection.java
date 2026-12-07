package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class GenericCollection extends ExtendableMessageNano<GenericCollection> {
    public com.google.android.finsky.protos.nano.AssistCard assistCard;

    public com.google.android.finsky.protos.nano.AssistCardButton button;

    public com.google.android.finsky.protos.nano.AssistCardIcon[] icons;

    public com.google.android.finsky.protos.nano.TextGroup messageTextGroup;

    public java.lang.String message_;

    public com.google.android.finsky.protos.nano.Action moreIconAction;

    public com.google.android.finsky.protos.nano.AssistCardButton secondaryButton;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;


    public int cachedSize;











    public GenericCollection() {
        clear();
    }

    public GenericCollection clear() {
        this.bitField0_ = 0;
        this.assistCard = null;
        this.title_ = "";
        this.message_ = "";
        this.icons = AssistCardIcon.emptyArray();
        this.button = null;
        this.secondaryButton = null;
        this.messageTextGroup = null;
        this.moreIconAction = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof GenericCollection) {
            GenericCollection genericCollection = (GenericCollection) o;
            AssistCard assistCard = this.assistCard;
            if (assistCard == null) {
                if (genericCollection.assistCard != null) {
                    return false;
                }
            } else if (!assistCard.equals(genericCollection.assistCard)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (genericCollection.bitField0_ & 1) && this.title_.equals(genericCollection.title_) && (this.bitField0_ & 2) == (genericCollection.bitField0_ & 2) && this.message_.equals(genericCollection.message_) && InternalNano.equals(this.icons, genericCollection.icons)) {
                AssistCardButton assistCardButton = this.button;
                if (assistCardButton == null) {
                    if (genericCollection.button != null) {
                        return false;
                    }
                } else if (!assistCardButton.equals(genericCollection.button)) {
                    return false;
                }
                AssistCardButton assistCardButton2 = this.secondaryButton;
                if (assistCardButton2 == null) {
                    if (genericCollection.secondaryButton != null) {
                        return false;
                    }
                } else if (!assistCardButton2.equals(genericCollection.secondaryButton)) {
                    return false;
                }
                TextGroup textGroup = this.messageTextGroup;
                if (textGroup == null) {
                    if (genericCollection.messageTextGroup != null) {
                        return false;
                    }
                } else if (!textGroup.equals(genericCollection.messageTextGroup)) {
                    return false;
                }
                Action action = this.moreIconAction;
                if (action == null) {
                    if (genericCollection.moreIconAction != null) {
                        return false;
                    }
                } else if (!action.equals(genericCollection.moreIconAction)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return genericCollection.unknownFieldData == null || genericCollection.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(genericCollection.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        AssistCard assistCard = this.assistCard;
        int i = 0;
        int hashCode2 = (((((((hashCode * 31) + (assistCard == null ? 0 : assistCard.hashCode())) * 31) + this.title_.hashCode()) * 31) + this.message_.hashCode()) * 31) + InternalNano.hashCode(this.icons);
        AssistCardButton assistCardButton = this.button;
        int hashCode3 = (hashCode2 * 31) + (assistCardButton == null ? 0 : assistCardButton.hashCode());
        AssistCardButton assistCardButton2 = this.secondaryButton;
        int hashCode4 = (hashCode3 * 31) + (assistCardButton2 == null ? 0 : assistCardButton2.hashCode());
        TextGroup textGroup = this.messageTextGroup;
        int hashCode5 = (hashCode4 * 31) + (textGroup == null ? 0 : textGroup.hashCode());
        Action action = this.moreIconAction;
        int hashCode6 = ((hashCode5 * 31) + (action == null ? 0 : action.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode6 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        AssistCard assistCard = this.assistCard;
        if (assistCard != null) {
            output.writeMessage(1, assistCard);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(2, this.title_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(3, this.message_);
        }
        AssistCardIcon[] assistCardIconArr = this.icons;
        if (assistCardIconArr != null && assistCardIconArr.length > 0) {
            int i = 0;
            while (true) {
                AssistCardIcon[] assistCardIconArr2 = this.icons;
                if (i >= assistCardIconArr2.length) {
                    break;
                }
                AssistCardIcon assistCardIcon = assistCardIconArr2[i];
                if (assistCardIcon != null) {
                    output.writeMessage(4, assistCardIcon);
                }
                i++;
            }
        }
        AssistCardButton assistCardButton = this.button;
        if (assistCardButton != null) {
            output.writeMessage(5, assistCardButton);
        }
        TextGroup textGroup = this.messageTextGroup;
        if (textGroup != null) {
            output.writeMessage(6, textGroup);
        }
        Action action = this.moreIconAction;
        if (action != null) {
            output.writeMessage(7, action);
        }
        AssistCardButton assistCardButton2 = this.secondaryButton;
        if (assistCardButton2 != null) {
            output.writeMessage(8, assistCardButton2);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        AssistCard assistCard = this.assistCard;
        if (assistCard != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, assistCard);
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.title_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.message_);
        }
        AssistCardIcon[] assistCardIconArr = this.icons;
        if (assistCardIconArr != null && assistCardIconArr.length > 0) {
            int i = 0;
            while (true) {
                AssistCardIcon[] assistCardIconArr2 = this.icons;
                if (i >= assistCardIconArr2.length) {
                    break;
                }
                AssistCardIcon assistCardIcon = assistCardIconArr2[i];
                if (assistCardIcon != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, assistCardIcon);
                }
                i++;
            }
        }
        AssistCardButton assistCardButton = this.button;
        if (assistCardButton != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, assistCardButton);
        }
        TextGroup textGroup = this.messageTextGroup;
        if (textGroup != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, textGroup);
        }
        Action action = this.moreIconAction;
        if (action != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, action);
        }
        AssistCardButton assistCardButton2 = this.secondaryButton;
        if (assistCardButton2 != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(8, assistCardButton2);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public GenericCollection mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.assistCard == null) {
                    this.assistCard = new AssistCard();
                }
                input.readMessage(this.assistCard);
            } else if (readTag == 18) {
                this.title_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 26) {
                this.message_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 34) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 34);
                AssistCardIcon[] assistCardIconArr = this.icons;
                int length = assistCardIconArr == null ? 0 : assistCardIconArr.length;
                int i = repeatedFieldArrayLength + length;
                AssistCardIcon[] assistCardIconArr2 = new AssistCardIcon[i];
                if (length != 0) {
                    System.arraycopy(this.icons, 0, assistCardIconArr2, 0, length);
                }
                while (length < i - 1) {
                    assistCardIconArr2[length] = new AssistCardIcon();
                    input.readMessage(assistCardIconArr2[length]);
                    input.readTag();
                    length++;
                }
                assistCardIconArr2[length] = new AssistCardIcon();
                input.readMessage(assistCardIconArr2[length]);
                this.icons = assistCardIconArr2;
            } else if (readTag == 42) {
                if (this.button == null) {
                    this.button = new AssistCardButton();
                }
                input.readMessage(this.button);
            } else if (readTag == 50) {
                if (this.messageTextGroup == null) {
                    this.messageTextGroup = new TextGroup();
                }
                input.readMessage(this.messageTextGroup);
            } else if (readTag == 58) {
                if (this.moreIconAction == null) {
                    this.moreIconAction = new Action();
                }
                input.readMessage(this.moreIconAction);
            } else if (readTag != 66) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.secondaryButton == null) {
                    this.secondaryButton = new AssistCardButton();
                }
                input.readMessage(this.secondaryButton);
            }
        }
    }
}
