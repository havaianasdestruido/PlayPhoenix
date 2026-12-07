package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class TopChartsNewEntrantContainer extends ExtendableMessageNano<TopChartsNewEntrantContainer> {
    public com.google.android.finsky.protos.nano.CallToAction action;

    public java.lang.String topChartDescription_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;






    public TopChartsNewEntrantContainer() {
        clear();
    }

    public TopChartsNewEntrantContainer clear() {
        this.bitField0_ = 0;
        this.topChartDescription_ = "";
        this.action = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof TopChartsNewEntrantContainer) {
            TopChartsNewEntrantContainer topChartsNewEntrantContainer = (TopChartsNewEntrantContainer) o;
            if ((this.bitField0_ & 1) == (topChartsNewEntrantContainer.bitField0_ & 1) && this.topChartDescription_.equals(topChartsNewEntrantContainer.topChartDescription_)) {
                CallToAction callToAction = this.action;
                if (callToAction == null) {
                    if (topChartsNewEntrantContainer.action != null) {
                        return false;
                    }
                } else if (!callToAction.equals(topChartsNewEntrantContainer.action)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return topChartsNewEntrantContainer.unknownFieldData == null || topChartsNewEntrantContainer.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(topChartsNewEntrantContainer.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.topChartDescription_.hashCode();
        CallToAction callToAction = this.action;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (callToAction == null ? 0 : callToAction.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.topChartDescription_);
        }
        CallToAction callToAction = this.action;
        if (callToAction != null) {
            output.writeMessage(2, callToAction);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.topChartDescription_);
        }
        CallToAction callToAction = this.action;
        if (callToAction != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, callToAction);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public TopChartsNewEntrantContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.topChartDescription_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag != 18) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                if (this.action == null) {
                    this.action = new CallToAction();
                }
                input.readMessage(this.action);
            }
        }
    }
}
