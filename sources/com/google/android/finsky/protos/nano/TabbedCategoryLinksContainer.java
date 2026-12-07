package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class TabbedCategoryLinksContainer extends ExtendableMessageNano<TabbedCategoryLinksContainer> {
    public com.google.android.finsky.protos.nano.CategoryTabs[] categoryTabs;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;






    public TabbedCategoryLinksContainer() {
        clear();
    }

    public TabbedCategoryLinksContainer clear() {
        this.categoryTabs = CategoryTabs.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof TabbedCategoryLinksContainer) {
            TabbedCategoryLinksContainer tabbedCategoryLinksContainer = (TabbedCategoryLinksContainer) o;
            if (InternalNano.equals(this.categoryTabs, tabbedCategoryLinksContainer.categoryTabs)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return tabbedCategoryLinksContainer.unknownFieldData == null || tabbedCategoryLinksContainer.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(tabbedCategoryLinksContainer.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.categoryTabs)) * 31;
        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
            i = 0;
        } else {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        CategoryTabs[] categoryTabsArr = this.categoryTabs;
        if (categoryTabsArr != null && categoryTabsArr.length > 0) {
            int i = 0;
            while (true) {
                CategoryTabs[] categoryTabsArr2 = this.categoryTabs;
                if (i >= categoryTabsArr2.length) {
                    break;
                }
                CategoryTabs categoryTabs = categoryTabsArr2[i];
                if (categoryTabs != null) {
                    output.writeMessage(1, categoryTabs);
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
        CategoryTabs[] categoryTabsArr = this.categoryTabs;
        if (categoryTabsArr != null && categoryTabsArr.length > 0) {
            int i = 0;
            while (true) {
                CategoryTabs[] categoryTabsArr2 = this.categoryTabs;
                if (i >= categoryTabsArr2.length) {
                    break;
                }
                CategoryTabs categoryTabs = categoryTabsArr2[i];
                if (categoryTabs != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, categoryTabs);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public TabbedCategoryLinksContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag != 10) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                CategoryTabs[] categoryTabsArr = this.categoryTabs;
                int length = categoryTabsArr == null ? 0 : categoryTabsArr.length;
                int i = repeatedFieldArrayLength + length;
                CategoryTabs[] categoryTabsArr2 = new CategoryTabs[i];
                if (length != 0) {
                    System.arraycopy(this.categoryTabs, 0, categoryTabsArr2, 0, length);
                }
                while (length < i - 1) {
                    categoryTabsArr2[length] = new CategoryTabs();
                    input.readMessage(categoryTabsArr2[length]);
                    input.readTag();
                    length++;
                }
                categoryTabsArr2[length] = new CategoryTabs();
                input.readMessage(categoryTabsArr2[length]);
                this.categoryTabs = categoryTabsArr2;
            }
        }
    }
}
