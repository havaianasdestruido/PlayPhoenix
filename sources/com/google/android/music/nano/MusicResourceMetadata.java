package com.google.android.music.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.MessageNano;
import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class MusicResourceMetadata {

    /* loaded from: classes2.dex */
    public static final class ResourceMetadata extends ExtendableMessageNano<ResourceMetadata> {

        public int cachedSize;







        private int bitField0_ = 0;
        private boolean isExpired_ = false;
        private String version_ = "";

        public ResourceMetadata setIsExpired(boolean value) {
            this.bitField0_ |= 1;
            this.isExpired_ = value;
            return this;
        }

        public ResourceMetadata setVersion(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 2;
            this.version_ = value;
            return this;
        }

        public ResourceMetadata() {
            this.cachedSize = -1;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                output.writeBool(1, this.isExpired_);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeString(2, this.version_);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            if ((this.bitField0_ & 1) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, this.isExpired_);
            }
            if ((this.bitField0_ & 2) != 0) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(2, this.version_);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public ResourceMetadata mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.isExpired_ = input.readBool();
                    this.bitField0_ |= 1;
                } else if (readTag != 18) {
                    if (!super.storeUnknownField(input, readTag)) {
                        return this;
                    }
                } else {
                    this.version_ = input.readString();
                    this.bitField0_ |= 2;
                }
            }
        }

        public static ResourceMetadata parseFrom(byte[] data) throws InvalidProtocolBufferNanoException {
            return (ResourceMetadata) MessageNano.mergeFrom(new ResourceMetadata(), data);
        }
    }
}
