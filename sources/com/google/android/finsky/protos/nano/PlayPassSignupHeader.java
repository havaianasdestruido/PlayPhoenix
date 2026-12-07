package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.PlayPassHeaderBenefitsSection;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Parser;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class PlayPassSignupHeader extends ExtendableMessageNano<PlayPassSignupHeader> {
    public com.google.android.finsky.protos.nano.PlayPassActionButton activationButton;

    public com.google.wireless.android.finsky.dfe.proto2api.PlayPassHeaderBenefitsSection[] benefitsSection;

    public java.lang.String[] descriptionHtml;

    public java.lang.String footerHtml_;

    public com.google.wireless.android.finsky.proto2api.Common.Image image;

    public com.google.wireless.android.finsky.dfe.proto2api.PlayPassHeaderBenefitsSection[] secondBenefitsSection;

    public com.google.android.finsky.protos.nano.PlayPassActionButton signupButton;

    public java.lang.String supplementalText_;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public com.google.wireless.android.finsky.proto2api.Common.Image video;



    public int bitField0_;

    public int cachedSize;














    private int oneof_button_ = -1;

    public PlayPassSignupHeader() {
        clear();
    }

    public PlayPassSignupHeader clear() {
        this.bitField0_ = 0;
        this.image = null;
        this.video = null;
        this.title_ = "";
        this.benefitsSection = new PlayPassHeaderBenefitsSection[0];
        this.descriptionHtml = WireFormatNano.EMPTY_STRING_ARRAY;
        this.supplementalText_ = "";
        this.oneof_button_ = -1;
        this.activationButton = null;
        this.oneof_button_ = -1;
        this.signupButton = null;
        this.secondBenefitsSection = new PlayPassHeaderBenefitsSection[0];
        this.footerHtml_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PlayPassSignupHeader) {
            PlayPassSignupHeader playPassSignupHeader = (PlayPassSignupHeader) o;
            Common.Image image = this.image;
            if (image == null) {
                if (playPassSignupHeader.image != null) {
                    return false;
                }
            } else if (!image.equals(playPassSignupHeader.image)) {
                return false;
            }
            Common.Image image2 = this.video;
            if (image2 == null) {
                if (playPassSignupHeader.video != null) {
                    return false;
                }
            } else if (!image2.equals(playPassSignupHeader.video)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (playPassSignupHeader.bitField0_ & 1) && this.title_.equals(playPassSignupHeader.title_) && InternalNano.equals(this.benefitsSection, playPassSignupHeader.benefitsSection) && InternalNano.equals(this.descriptionHtml, playPassSignupHeader.descriptionHtml) && (this.bitField0_ & 2) == (playPassSignupHeader.bitField0_ & 2) && this.supplementalText_.equals(playPassSignupHeader.supplementalText_)) {
                PlayPassActionButton playPassActionButton = this.activationButton;
                if (playPassActionButton == null) {
                    if (playPassSignupHeader.activationButton != null) {
                        return false;
                    }
                } else if (!playPassActionButton.equals(playPassSignupHeader.activationButton)) {
                    return false;
                }
                PlayPassActionButton playPassActionButton2 = this.signupButton;
                if (playPassActionButton2 == null) {
                    if (playPassSignupHeader.signupButton != null) {
                        return false;
                    }
                } else if (!playPassActionButton2.equals(playPassSignupHeader.signupButton)) {
                    return false;
                }
                if (InternalNano.equals(this.secondBenefitsSection, playPassSignupHeader.secondBenefitsSection) && (this.bitField0_ & 4) == (playPassSignupHeader.bitField0_ & 4) && this.footerHtml_.equals(playPassSignupHeader.footerHtml_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return playPassSignupHeader.unknownFieldData == null || playPassSignupHeader.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(playPassSignupHeader.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Common.Image image = this.image;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (image == null ? 0 : image.hashCode());
        Common.Image image2 = this.video;
        int hashCode3 = (((((((((hashCode2 * 31) + (image2 == null ? 0 : image2.hashCode())) * 31) + this.title_.hashCode()) * 31) + InternalNano.hashCode(this.benefitsSection)) * 31) + InternalNano.hashCode(this.descriptionHtml)) * 31) + this.supplementalText_.hashCode();
        PlayPassActionButton playPassActionButton = this.activationButton;
        if (this.oneof_button_ != 0) {
            playPassActionButton = null;
        }
        int hashCode4 = (hashCode3 * 31) + (playPassActionButton == null ? 0 : playPassActionButton.hashCode());
        PlayPassActionButton playPassActionButton2 = this.signupButton;
        if (this.oneof_button_ != 1) {
            playPassActionButton2 = null;
        }
        int hashCode5 = ((((((hashCode4 * 31) + (playPassActionButton2 == null ? 0 : playPassActionButton2.hashCode())) * 31) + InternalNano.hashCode(this.secondBenefitsSection)) * 31) + this.footerHtml_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode5 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Common.Image image = this.image;
        if (image != null) {
            output.writeMessageLite(1, image);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(2, this.title_);
        }
        String[] strArr = this.descriptionHtml;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.descriptionHtml;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    output.writeString(3, str);
                }
                i2++;
            }
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(4, this.supplementalText_);
        }
        if (this.oneof_button_ == 0) {
            output.writeMessage(6, this.activationButton);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(7, this.footerHtml_);
        }
        PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr = this.benefitsSection;
        if (playPassHeaderBenefitsSectionArr != null && playPassHeaderBenefitsSectionArr.length > 0) {
            int i3 = 0;
            while (true) {
                PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr2 = this.benefitsSection;
                if (i3 >= playPassHeaderBenefitsSectionArr2.length) {
                    break;
                }
                PlayPassHeaderBenefitsSection playPassHeaderBenefitsSection = playPassHeaderBenefitsSectionArr2[i3];
                if (playPassHeaderBenefitsSection != null) {
                    output.writeMessageLite(8, playPassHeaderBenefitsSection);
                }
                i3++;
            }
        }
        if (this.oneof_button_ == 1) {
            output.writeMessage(9, this.signupButton);
        }
        Common.Image image2 = this.video;
        if (image2 != null) {
            output.writeMessageLite(10, image2);
        }
        PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr3 = this.secondBenefitsSection;
        if (playPassHeaderBenefitsSectionArr3 != null && playPassHeaderBenefitsSectionArr3.length > 0) {
            while (true) {
                PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr4 = this.secondBenefitsSection;
                if (i >= playPassHeaderBenefitsSectionArr4.length) {
                    break;
                }
                PlayPassHeaderBenefitsSection playPassHeaderBenefitsSection2 = playPassHeaderBenefitsSectionArr4[i];
                if (playPassHeaderBenefitsSection2 != null) {
                    output.writeMessageLite(11, playPassHeaderBenefitsSection2);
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
        Common.Image image = this.image;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(1, image);
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.title_);
        }
        String[] strArr = this.descriptionHtml;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.descriptionHtml;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    i4++;
                    i3 += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                }
                i2++;
            }
            computeSerializedSize = computeSerializedSize + i3 + (i4 * 1);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.supplementalText_);
        }
        if (this.oneof_button_ == 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, this.activationButton);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, this.footerHtml_);
        }
        PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr = this.benefitsSection;
        if (playPassHeaderBenefitsSectionArr != null && playPassHeaderBenefitsSectionArr.length > 0) {
            int i5 = computeSerializedSize;
            int i6 = 0;
            while (true) {
                PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr2 = this.benefitsSection;
                if (i6 >= playPassHeaderBenefitsSectionArr2.length) {
                    break;
                }
                PlayPassHeaderBenefitsSection playPassHeaderBenefitsSection = playPassHeaderBenefitsSectionArr2[i6];
                if (playPassHeaderBenefitsSection != null) {
                    i5 += CodedOutputStream.computeMessageSize(8, playPassHeaderBenefitsSection);
                }
                i6++;
            }
            computeSerializedSize = i5;
        }
        if (this.oneof_button_ == 1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(9, this.signupButton);
        }
        Common.Image image2 = this.video;
        if (image2 != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(10, image2);
        }
        PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr3 = this.secondBenefitsSection;
        if (playPassHeaderBenefitsSectionArr3 != null && playPassHeaderBenefitsSectionArr3.length > 0) {
            while (true) {
                PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr4 = this.secondBenefitsSection;
                if (i >= playPassHeaderBenefitsSectionArr4.length) {
                    break;
                }
                PlayPassHeaderBenefitsSection playPassHeaderBenefitsSection2 = playPassHeaderBenefitsSectionArr4[i];
                if (playPassHeaderBenefitsSection2 != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(11, playPassHeaderBenefitsSection2);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public PlayPassSignupHeader mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                    Common.Image image2 = this.image;
                    if (image2 != null) {
                        image = image2;
                    }
                    this.image = image;
                    break;
                case 18:
                    this.title_ = input.readString();
                    this.bitField0_ |= 1;
                    break;
                case 26:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 26);
                    String[] strArr = this.descriptionHtml;
                    int length = strArr == null ? 0 : strArr.length;
                    int i = repeatedFieldArrayLength + length;
                    String[] strArr2 = new String[i];
                    if (length != 0) {
                        System.arraycopy(this.descriptionHtml, 0, strArr2, 0, length);
                    }
                    while (length < i - 1) {
                        strArr2[length] = input.readString();
                        input.readTag();
                        length++;
                    }
                    strArr2[length] = input.readString();
                    this.descriptionHtml = strArr2;
                    break;
                case 34:
                    this.supplementalText_ = input.readString();
                    this.bitField0_ |= 2;
                    break;
                case 50:
                    if (this.activationButton == null) {
                        this.activationButton = new PlayPassActionButton();
                    }
                    input.readMessage(this.activationButton);
                    this.oneof_button_ = 0;
                    break;
                case 58:
                    this.footerHtml_ = input.readString();
                    this.bitField0_ |= 4;
                    break;
                case 66:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(input, 66);
                    PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr = this.benefitsSection;
                    int length2 = playPassHeaderBenefitsSectionArr == null ? 0 : playPassHeaderBenefitsSectionArr.length;
                    int i2 = repeatedFieldArrayLength2 + length2;
                    PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr2 = new PlayPassHeaderBenefitsSection[i2];
                    if (length2 != 0) {
                        System.arraycopy(this.benefitsSection, 0, playPassHeaderBenefitsSectionArr2, 0, length2);
                    }
                    Parser<PlayPassHeaderBenefitsSection> parser = PlayPassHeaderBenefitsSection.parser();
                    while (length2 < i2 - 1) {
                        playPassHeaderBenefitsSectionArr2[length2] = (PlayPassHeaderBenefitsSection) input.readMessageLite(parser);
                        input.readTag();
                        length2++;
                    }
                    playPassHeaderBenefitsSectionArr2[length2] = (PlayPassHeaderBenefitsSection) input.readMessageLite(parser);
                    this.benefitsSection = playPassHeaderBenefitsSectionArr2;
                    break;
                case 74:
                    if (this.signupButton == null) {
                        this.signupButton = new PlayPassActionButton();
                    }
                    input.readMessage(this.signupButton);
                    this.oneof_button_ = 1;
                    break;
                case 82:
                    Common.Image image3 = (Common.Image) input.readMessageLite(Common.Image.parser());
                    Common.Image image4 = this.video;
                    if (image4 != null) {
                        image3 = image4;
                    }
                    this.video = image3;
                    break;
                case 90:
                    int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(input, 90);
                    PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr3 = this.secondBenefitsSection;
                    int length3 = playPassHeaderBenefitsSectionArr3 == null ? 0 : playPassHeaderBenefitsSectionArr3.length;
                    int i3 = repeatedFieldArrayLength3 + length3;
                    PlayPassHeaderBenefitsSection[] playPassHeaderBenefitsSectionArr4 = new PlayPassHeaderBenefitsSection[i3];
                    if (length3 != 0) {
                        System.arraycopy(this.secondBenefitsSection, 0, playPassHeaderBenefitsSectionArr4, 0, length3);
                    }
                    Parser<PlayPassHeaderBenefitsSection> parser2 = PlayPassHeaderBenefitsSection.parser();
                    while (length3 < i3 - 1) {
                        playPassHeaderBenefitsSectionArr4[length3] = (PlayPassHeaderBenefitsSection) input.readMessageLite(parser2);
                        input.readTag();
                        length3++;
                    }
                    playPassHeaderBenefitsSectionArr4[length3] = (PlayPassHeaderBenefitsSection) input.readMessageLite(parser2);
                    this.secondBenefitsSection = playPassHeaderBenefitsSectionArr4;
                    break;
                default:
                    if (super.storeUnknownField(input, readTag)) {
                        break;
                    } else {
                        return this;
                    }
            }
        }
    }
}
