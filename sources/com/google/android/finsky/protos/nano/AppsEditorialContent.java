package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class AppsEditorialContent extends ExtendableMessageNano<AppsEditorialContent> {
    public com.google.android.finsky.protos.nano.Link editorialLink;

    public java.lang.String editorialParagraph_;

    public com.google.wireless.android.finsky.proto2api.Common.Image editorsChoiceBackgroundImage;

    public com.google.wireless.android.finsky.proto2api.Common.Image editorsChoiceBadgeImage;

    public java.lang.String[] keyPoint;

    public java.lang.String subtitle_;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;












    public AppsEditorialContent() {
        clear();
    }

    public AppsEditorialContent clear() {
        this.bitField0_ = 0;
        this.keyPoint = WireFormatNano.EMPTY_STRING_ARRAY;
        this.editorialParagraph_ = "";
        this.editorialLink = null;
        this.title_ = "";
        this.subtitle_ = "";
        this.editorsChoiceBadgeImage = null;
        this.editorsChoiceBackgroundImage = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof AppsEditorialContent) {
            AppsEditorialContent appsEditorialContent = (AppsEditorialContent) o;
            if (InternalNano.equals(this.keyPoint, appsEditorialContent.keyPoint) && (this.bitField0_ & 1) == (appsEditorialContent.bitField0_ & 1) && this.editorialParagraph_.equals(appsEditorialContent.editorialParagraph_)) {
                Link link = this.editorialLink;
                if (link == null) {
                    if (appsEditorialContent.editorialLink != null) {
                        return false;
                    }
                } else if (!link.equals(appsEditorialContent.editorialLink)) {
                    return false;
                }
                if ((this.bitField0_ & 2) == (appsEditorialContent.bitField0_ & 2) && this.title_.equals(appsEditorialContent.title_) && (this.bitField0_ & 4) == (appsEditorialContent.bitField0_ & 4) && this.subtitle_.equals(appsEditorialContent.subtitle_)) {
                    Common.Image image = this.editorsChoiceBadgeImage;
                    if (image == null) {
                        if (appsEditorialContent.editorsChoiceBadgeImage != null) {
                            return false;
                        }
                    } else if (!image.equals(appsEditorialContent.editorsChoiceBadgeImage)) {
                        return false;
                    }
                    Common.Image image2 = this.editorsChoiceBackgroundImage;
                    if (image2 == null) {
                        if (appsEditorialContent.editorsChoiceBackgroundImage != null) {
                            return false;
                        }
                    } else if (!image2.equals(appsEditorialContent.editorsChoiceBackgroundImage)) {
                        return false;
                    }
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return appsEditorialContent.unknownFieldData == null || appsEditorialContent.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(appsEditorialContent.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.keyPoint)) * 31) + this.editorialParagraph_.hashCode();
        Link link = this.editorialLink;
        int i = 0;
        int hashCode2 = (((((hashCode * 31) + (link == null ? 0 : link.hashCode())) * 31) + this.title_.hashCode()) * 31) + this.subtitle_.hashCode();
        Common.Image image = this.editorsChoiceBadgeImage;
        int hashCode3 = (hashCode2 * 31) + (image == null ? 0 : image.hashCode());
        Common.Image image2 = this.editorsChoiceBackgroundImage;
        int hashCode4 = ((hashCode3 * 31) + (image2 == null ? 0 : image2.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode4 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        String[] strArr = this.keyPoint;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.keyPoint;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    output.writeString(1, str);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(2, this.editorialParagraph_);
        }
        Link link = this.editorialLink;
        if (link != null) {
            output.writeMessage(3, link);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(4, this.title_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(5, this.subtitle_);
        }
        Common.Image image = this.editorsChoiceBadgeImage;
        if (image != null) {
            output.writeMessageLite(6, image);
        }
        Common.Image image2 = this.editorsChoiceBackgroundImage;
        if (image2 != null) {
            output.writeMessageLite(7, image2);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        String[] strArr = this.keyPoint;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.keyPoint;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    i3++;
                    i2 += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                }
                i++;
            }
            computeSerializedSize = computeSerializedSize + i2 + (i3 * 1);
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.editorialParagraph_);
        }
        Link link = this.editorialLink;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, link);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.title_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.subtitle_);
        }
        Common.Image image = this.editorsChoiceBadgeImage;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(6, image);
        }
        Common.Image image2 = this.editorsChoiceBackgroundImage;
        if (image2 != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(7, image2);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public AppsEditorialContent mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                String[] strArr = this.keyPoint;
                int length = strArr == null ? 0 : strArr.length;
                int i = repeatedFieldArrayLength + length;
                String[] strArr2 = new String[i];
                if (length != 0) {
                    System.arraycopy(this.keyPoint, 0, strArr2, 0, length);
                }
                while (length < i - 1) {
                    strArr2[length] = input.readString();
                    input.readTag();
                    length++;
                }
                strArr2[length] = input.readString();
                this.keyPoint = strArr2;
            } else if (readTag == 18) {
                this.editorialParagraph_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 26) {
                if (this.editorialLink == null) {
                    this.editorialLink = new Link();
                }
                input.readMessage(this.editorialLink);
            } else if (readTag == 34) {
                this.title_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 42) {
                this.subtitle_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag == 50) {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.editorsChoiceBadgeImage;
                if (image2 != null) {
                    image = image2;
                }
                this.editorsChoiceBadgeImage = image;
            } else if (readTag != 58) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                Common.Image image3 = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image4 = this.editorsChoiceBackgroundImage;
                if (image4 != null) {
                    image3 = image4;
                }
                this.editorsChoiceBackgroundImage = image3;
            }
        }
    }
}
