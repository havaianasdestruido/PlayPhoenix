package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ActionBanner extends ExtendableMessageNano<ActionBanner> {
    public com.google.android.finsky.protos.nano.CallToAction[] action;

    public com.google.android.finsky.protos.nano.DocV2 primaryFace;

    public com.google.android.finsky.protos.nano.DocV2[] secondaryFace;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int cachedSize;







    public ActionBanner() {
        clear();
    }

    public ActionBanner clear() {
        this.action = CallToAction.emptyArray();
        this.primaryFace = null;
        this.secondaryFace = DocV2.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ActionBanner) {
            ActionBanner actionBanner = (ActionBanner) o;
            if (InternalNano.equals(this.action, actionBanner.action)) {
                DocV2 docV2 = this.primaryFace;
                if (docV2 == null) {
                    if (actionBanner.primaryFace != null) {
                        return false;
                    }
                } else if (!docV2.equals(actionBanner.primaryFace)) {
                    return false;
                }
                if (InternalNano.equals(this.secondaryFace, actionBanner.secondaryFace)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return actionBanner.unknownFieldData == null || actionBanner.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(actionBanner.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.action);
        DocV2 docV2 = this.primaryFace;
        int i = 0;
        int hashCode2 = ((((hashCode * 31) + (docV2 == null ? 0 : docV2.hashCode())) * 31) + InternalNano.hashCode(this.secondaryFace)) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        CallToAction[] callToActionArr = this.action;
        int i = 0;
        if (callToActionArr != null && callToActionArr.length > 0) {
            int i2 = 0;
            while (true) {
                CallToAction[] callToActionArr2 = this.action;
                if (i2 >= callToActionArr2.length) {
                    break;
                }
                CallToAction callToAction = callToActionArr2[i2];
                if (callToAction != null) {
                    output.writeMessage(1, callToAction);
                }
                i2++;
            }
        }
        DocV2 docV2 = this.primaryFace;
        if (docV2 != null) {
            output.writeMessage(2, docV2);
        }
        DocV2[] docV2Arr = this.secondaryFace;
        if (docV2Arr != null && docV2Arr.length > 0) {
            while (true) {
                DocV2[] docV2Arr2 = this.secondaryFace;
                if (i >= docV2Arr2.length) {
                    break;
                }
                DocV2 docV22 = docV2Arr2[i];
                if (docV22 != null) {
                    output.writeMessage(4, docV22);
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
        CallToAction[] callToActionArr = this.action;
        int i = 0;
        if (callToActionArr != null && callToActionArr.length > 0) {
            int i2 = computeSerializedSize;
            int i3 = 0;
            while (true) {
                CallToAction[] callToActionArr2 = this.action;
                if (i3 >= callToActionArr2.length) {
                    break;
                }
                CallToAction callToAction = callToActionArr2[i3];
                if (callToAction != null) {
                    i2 += CodedOutputByteBufferNano.computeMessageSize(1, callToAction);
                }
                i3++;
            }
            computeSerializedSize = i2;
        }
        DocV2 docV2 = this.primaryFace;
        if (docV2 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, docV2);
        }
        DocV2[] docV2Arr = this.secondaryFace;
        if (docV2Arr != null && docV2Arr.length > 0) {
            while (true) {
                DocV2[] docV2Arr2 = this.secondaryFace;
                if (i >= docV2Arr2.length) {
                    break;
                }
                DocV2 docV22 = docV2Arr2[i];
                if (docV22 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, docV22);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public ActionBanner mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                CallToAction[] callToActionArr = this.action;
                int length = callToActionArr == null ? 0 : callToActionArr.length;
                int i = repeatedFieldArrayLength + length;
                CallToAction[] callToActionArr2 = new CallToAction[i];
                if (length != 0) {
                    System.arraycopy(this.action, 0, callToActionArr2, 0, length);
                }
                while (length < i - 1) {
                    callToActionArr2[length] = new CallToAction();
                    input.readMessage(callToActionArr2[length]);
                    input.readTag();
                    length++;
                }
                callToActionArr2[length] = new CallToAction();
                input.readMessage(callToActionArr2[length]);
                this.action = callToActionArr2;
            } else if (readTag == 18) {
                if (this.primaryFace == null) {
                    this.primaryFace = new DocV2();
                }
                input.readMessage(this.primaryFace);
            } else if (readTag != 34) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(input, 34);
                DocV2[] docV2Arr = this.secondaryFace;
                int length2 = docV2Arr == null ? 0 : docV2Arr.length;
                int i2 = repeatedFieldArrayLength2 + length2;
                DocV2[] docV2Arr2 = new DocV2[i2];
                if (length2 != 0) {
                    System.arraycopy(this.secondaryFace, 0, docV2Arr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    docV2Arr2[length2] = new DocV2();
                    input.readMessage(docV2Arr2[length2]);
                    input.readTag();
                    length2++;
                }
                docV2Arr2[length2] = new DocV2();
                input.readMessage(docV2Arr2[length2]);
                this.secondaryFace = docV2Arr2;
            }
        }
    }
}
