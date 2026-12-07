package com.google.android.play.analytics.nano;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.wireless.android.play.logging.proto.ConnectionTypeProto;
import java.io.IOException;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes2.dex */
public abstract class PlaySystemHealthMetricProto {

    /* loaded from: classes2.dex */
    public static final class PlaySystemHealthMetric extends ExtendableMessageNano<PlaySystemHealthMetric> {
        public java.lang.Integer endConnectionType_;

        public logs.proto.wireless.performance.mobile.SystemHealthProto.SystemHealthMetric systemHealthMetric;

        public com.google.protobuf.nano.FieldArray unknownFieldData;

        public int bitField0_;

        public int cachedSize;







        public PlaySystemHealthMetric setEndConnectionType(ConnectionTypeProto.ConnectionType.Id value) {
            this.endConnectionType_ = value == null ? null : Integer.valueOf(value.getNumber());
            this.bitField0_ |= 1;
            return this;
        }

        public PlaySystemHealthMetric() {
            clear();
        }

        public PlaySystemHealthMetric clear() {
            this.bitField0_ = 0;
            this.systemHealthMetric = null;
            this.endConnectionType_ = ConnectionTypeProto.ConnectionType.Id.UNKNOWN == null ? null : Integer.valueOf(ConnectionTypeProto.ConnectionType.Id.UNKNOWN.getNumber());
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof PlaySystemHealthMetric) {
                PlaySystemHealthMetric playSystemHealthMetric = (PlaySystemHealthMetric) o;
                SystemHealthProto.SystemHealthMetric systemHealthMetric = this.systemHealthMetric;
                if (systemHealthMetric == null) {
                    if (playSystemHealthMetric.systemHealthMetric != null) {
                        return false;
                    }
                } else if (!systemHealthMetric.equals(playSystemHealthMetric.systemHealthMetric)) {
                    return false;
                }
                if ((this.bitField0_ & 1) == (playSystemHealthMetric.bitField0_ & 1) && this.endConnectionType_ == playSystemHealthMetric.endConnectionType_) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return playSystemHealthMetric.unknownFieldData == null || playSystemHealthMetric.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(playSystemHealthMetric.unknownFieldData);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = 527 + getClass().getName().hashCode();
            SystemHealthProto.SystemHealthMetric systemHealthMetric = this.systemHealthMetric;
            int i = 0;
            int hashCode2 = (hashCode * 31) + (systemHealthMetric == null ? 0 : systemHealthMetric.hashCode());
            Integer num = this.endConnectionType_;
            if (num != null) {
                hashCode2 = (hashCode2 * 31) + num.intValue();
            }
            int i2 = hashCode2 * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return i2 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            Integer num;
            SystemHealthProto.SystemHealthMetric systemHealthMetric = this.systemHealthMetric;
            if (systemHealthMetric != null) {
                output.writeMessageLite(1, systemHealthMetric);
            }
            if ((this.bitField0_ & 1) != 0 && (num = this.endConnectionType_) != null) {
                output.writeInt32(2, num.intValue());
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            Integer num;
            int computeSerializedSize = super.computeSerializedSize();
            SystemHealthProto.SystemHealthMetric systemHealthMetric = this.systemHealthMetric;
            if (systemHealthMetric != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(1, systemHealthMetric);
            }
            if ((this.bitField0_ & 1) != 0 && (num = this.endConnectionType_) != null) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, num.intValue());
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public PlaySystemHealthMetric mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    SystemHealthProto.SystemHealthMetric systemHealthMetric = (SystemHealthProto.SystemHealthMetric) input.readMessageLite(SystemHealthProto.SystemHealthMetric.parser());
                    SystemHealthProto.SystemHealthMetric systemHealthMetric2 = this.systemHealthMetric;
                    if (systemHealthMetric2 != null) {
                        systemHealthMetric = systemHealthMetric2.toBuilder().mergeFrom((SystemHealthProto.SystemHealthMetric.Builder) systemHealthMetric).build();
                    }
                    this.systemHealthMetric = systemHealthMetric;
                } else if (readTag != 16) {
                    if (!super.storeUnknownField(input, readTag)) {
                        return this;
                    }
                } else {
                    this.bitField0_ |= 1;
                    int position = input.getPosition();
                    int readInt32 = input.readInt32();
                    switch (readInt32) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            this.endConnectionType_ = Integer.valueOf(readInt32);
                            this.bitField0_ |= 1;
                            continue;
                        default:
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                            continue;
                    }
                }
            }
        }
    }
}
