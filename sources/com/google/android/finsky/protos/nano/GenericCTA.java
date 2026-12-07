package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class GenericCTA extends ExtendableMessageNano<GenericCTA> {
    public com.google.android.finsky.protos.nano.AssistCard assistCard;

    public com.google.android.finsky.protos.nano.AssistCardButton button;

    public java.lang.String buttonMessage_;

    public com.google.android.finsky.protos.nano.TextGroup buttonTextGroup;

    public com.google.android.finsky.protos.nano.AssistCardIcon icon;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;




    public int cachedSize;







    public GenericCTA() {
        clear();
    }

    public GenericCTA clear() {
        this.bitField0_ = 0;
        this.assistCard = null;
        this.title_ = "";
        this.icon = null;
        this.buttonMessage_ = "";
        this.button = null;
        this.buttonTextGroup = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof GenericCTA) {
            GenericCTA genericCTA = (GenericCTA) o;
            AssistCard assistCard = this.assistCard;
            if (assistCard == null) {
                if (genericCTA.assistCard != null) {
                    return false;
                }
            } else if (!assistCard.equals(genericCTA.assistCard)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (genericCTA.bitField0_ & 1) && this.title_.equals(genericCTA.title_)) {
                AssistCardIcon assistCardIcon = this.icon;
                if (assistCardIcon == null) {
                    if (genericCTA.icon != null) {
                        return false;
                    }
                } else if (!assistCardIcon.equals(genericCTA.icon)) {
                    return false;
                }
                if ((this.bitField0_ & 2) == (genericCTA.bitField0_ & 2) && this.buttonMessage_.equals(genericCTA.buttonMessage_)) {
                    AssistCardButton assistCardButton = this.button;
                    if (assistCardButton == null) {
                        if (genericCTA.button != null) {
                            return false;
                        }
                    } else if (!assistCardButton.equals(genericCTA.button)) {
                        return false;
                    }
                    TextGroup textGroup = this.buttonTextGroup;
                    if (textGroup == null) {
                        if (genericCTA.buttonTextGroup != null) {
                            return false;
                        }
                    } else if (!textGroup.equals(genericCTA.buttonTextGroup)) {
                        return false;
                    }
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return genericCTA.unknownFieldData == null || genericCTA.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(genericCTA.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        AssistCard assistCard = this.assistCard;
        int i = 0;
        int hashCode2 = (((hashCode * 31) + (assistCard == null ? 0 : assistCard.hashCode())) * 31) + this.title_.hashCode();
        AssistCardIcon assistCardIcon = this.icon;
        int hashCode3 = (((hashCode2 * 31) + (assistCardIcon == null ? 0 : assistCardIcon.hashCode())) * 31) + this.buttonMessage_.hashCode();
        AssistCardButton assistCardButton = this.button;
        int hashCode4 = (hashCode3 * 31) + (assistCardButton == null ? 0 : assistCardButton.hashCode());
        TextGroup textGroup = this.buttonTextGroup;
        int hashCode5 = ((hashCode4 * 31) + (textGroup == null ? 0 : textGroup.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode5 + i;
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
        AssistCardIcon assistCardIcon = this.icon;
        if (assistCardIcon != null) {
            output.writeMessage(3, assistCardIcon);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(4, this.buttonMessage_);
        }
        AssistCardButton assistCardButton = this.button;
        if (assistCardButton != null) {
            output.writeMessage(5, assistCardButton);
        }
        TextGroup textGroup = this.buttonTextGroup;
        if (textGroup != null) {
            output.writeMessage(6, textGroup);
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
        AssistCardIcon assistCardIcon = this.icon;
        if (assistCardIcon != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, assistCardIcon);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.buttonMessage_);
        }
        AssistCardButton assistCardButton = this.button;
        if (assistCardButton != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, assistCardButton);
        }
        TextGroup textGroup = this.buttonTextGroup;
        if (textGroup != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(6, textGroup);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public GenericCTA mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                if (this.icon == null) {
                    this.icon = new AssistCardIcon();
                }
                input.readMessage(this.icon);
            } else if (readTag == 34) {
                this.buttonMessage_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 42) {
                if (this.button == null) {
                    this.button = new AssistCardButton();
                }
                input.readMessage(this.button);
            } else if (readTag != 50) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.buttonTextGroup == null) {
                    this.buttonTextGroup = new TextGroup();
                }
                input.readMessage(this.buttonTextGroup);
            }
        }
    }
}
