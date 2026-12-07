package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class CategoryLink extends ExtendableMessageNano<CategoryLink> {
    private static volatile CategoryLink[] _emptyArray;

    public com.google.wireless.android.finsky.proto2api.Common.Image image;

    public com.google.android.finsky.protos.nano.Link link;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;



    public byte[] serverLogsCookie_;






    public static CategoryLink[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new CategoryLink[0];
                }
            }
        }
    }

    public CategoryLink() {
        clear();
    }

    public CategoryLink clear() {
        this.bitField0_ = 0;
        this.title_ = "";
        this.image = null;
        this.link = null;
        this.serverLogsCookie_ = WireFormatNano.EMPTY_BYTES;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CategoryLink) {
            CategoryLink categoryLink = (CategoryLink) o;
            if ((this.bitField0_ & 1) == (categoryLink.bitField0_ & 1) && this.title_.equals(categoryLink.title_)) {
                Common.Image image = this.image;
                if (image == null) {
                    if (categoryLink.image != null) {
                        return false;
                    }
                } else if (!image.equals(categoryLink.image)) {
                    return false;
                }
                Link link = this.link;
                if (link == null) {
                    if (categoryLink.link != null) {
                        return false;
                    }
                } else if (!link.equals(categoryLink.link)) {
                    return false;
                }
                if ((this.bitField0_ & 2) == (categoryLink.bitField0_ & 2) && Arrays.equals(this.serverLogsCookie_, categoryLink.serverLogsCookie_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return categoryLink.unknownFieldData == null || categoryLink.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(categoryLink.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.title_.hashCode();
        Common.Image image = this.image;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (image == null ? 0 : image.hashCode());
        Link link = this.link;
        int hashCode3 = ((((hashCode2 * 31) + (link == null ? 0 : link.hashCode())) * 31) + Arrays.hashCode(this.serverLogsCookie_)) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.title_);
        }
        Common.Image image = this.image;
        if (image != null) {
            output.writeMessageLite(2, image);
        }
        Link link = this.link;
        if (link != null) {
            output.writeMessage(3, link);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeBytes(4, this.serverLogsCookie_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.title_);
        }
        Common.Image image = this.image;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(2, image);
        }
        Link link = this.link;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, link);
        }
        if ((this.bitField0_ & 2) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(4, this.serverLogsCookie_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public CategoryLink mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.title_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.image;
                if (image2 != null) {
                    image = image2;
                }
                this.image = image;
            } else if (readTag == 26) {
                if (this.link == null) {
                    this.link = new Link();
                }
                input.readMessage(this.link);
            } else if (readTag != 34) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.serverLogsCookie_ = input.readBytes();
                this.bitField0_ |= 2;
            }
        }
    }
}
