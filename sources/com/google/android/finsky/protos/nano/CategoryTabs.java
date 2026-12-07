package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class CategoryTabs extends ExtendableMessageNano<CategoryTabs> {
    private static volatile CategoryTabs[] _emptyArray;

    public com.google.android.finsky.protos.nano.CategoryLink[] categoryLink;

    public java.lang.String tabTitle_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;


    public byte[] serverLogsCookie_;






    public static CategoryTabs[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new CategoryTabs[0];
                }
            }
        }
    }

    public CategoryTabs() {
        clear();
    }

    public CategoryTabs clear() {
        this.bitField0_ = 0;
        this.tabTitle_ = "";
        this.categoryLink = CategoryLink.emptyArray();
        this.serverLogsCookie_ = WireFormatNano.EMPTY_BYTES;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CategoryTabs) {
            CategoryTabs categoryTabs = (CategoryTabs) o;
            if ((this.bitField0_ & 1) == (categoryTabs.bitField0_ & 1) && this.tabTitle_.equals(categoryTabs.tabTitle_) && InternalNano.equals(this.categoryLink, categoryTabs.categoryLink) && (this.bitField0_ & 2) == (categoryTabs.bitField0_ & 2) && Arrays.equals(this.serverLogsCookie_, categoryTabs.serverLogsCookie_)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return categoryTabs.unknownFieldData == null || categoryTabs.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(categoryTabs.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((((((527 + getClass().getName().hashCode()) * 31) + this.tabTitle_.hashCode()) * 31) + InternalNano.hashCode(this.categoryLink)) * 31) + Arrays.hashCode(this.serverLogsCookie_)) * 31;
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
            output.writeString(1, this.tabTitle_);
        }
        CategoryLink[] categoryLinkArr = this.categoryLink;
        if (categoryLinkArr != null && categoryLinkArr.length > 0) {
            int i = 0;
            while (true) {
                CategoryLink[] categoryLinkArr2 = this.categoryLink;
                if (i >= categoryLinkArr2.length) {
                    break;
                }
                CategoryLink categoryLink = categoryLinkArr2[i];
                if (categoryLink != null) {
                    output.writeMessage(2, categoryLink);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeBytes(3, this.serverLogsCookie_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.tabTitle_);
        }
        CategoryLink[] categoryLinkArr = this.categoryLink;
        if (categoryLinkArr != null && categoryLinkArr.length > 0) {
            int i = 0;
            while (true) {
                CategoryLink[] categoryLinkArr2 = this.categoryLink;
                if (i >= categoryLinkArr2.length) {
                    break;
                }
                CategoryLink categoryLink = categoryLinkArr2[i];
                if (categoryLink != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, categoryLink);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 2) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(3, this.serverLogsCookie_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public CategoryTabs mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.tabTitle_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 18);
                CategoryLink[] categoryLinkArr = this.categoryLink;
                int length = categoryLinkArr == null ? 0 : categoryLinkArr.length;
                int i = repeatedFieldArrayLength + length;
                CategoryLink[] categoryLinkArr2 = new CategoryLink[i];
                if (length != 0) {
                    System.arraycopy(this.categoryLink, 0, categoryLinkArr2, 0, length);
                }
                while (length < i - 1) {
                    categoryLinkArr2[length] = new CategoryLink();
                    input.readMessage(categoryLinkArr2[length]);
                    input.readTag();
                    length++;
                }
                categoryLinkArr2[length] = new CategoryLink();
                input.readMessage(categoryLinkArr2[length]);
                this.categoryLink = categoryLinkArr2;
            } else if (readTag != 26) {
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
