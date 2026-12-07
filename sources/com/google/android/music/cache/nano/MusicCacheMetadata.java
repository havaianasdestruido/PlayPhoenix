package com.google.android.music.cache.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.MessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class MusicCacheMetadata {

    /* loaded from: classes.dex */
    public static final class CacheMetadata extends ExtendableMessageNano<CacheMetadata> {



        public int cachedSize;





        private int bitField0_ = 0;
        private int accountId_ = 0;
        private int buildVersion_ = 0;
        private long creationTime_ = 0;
        private long expirationMilliseconds_ = 0;

        public int getAccountId() {
            return this.accountId_;
        }

        public CacheMetadata setAccountId(int value) {
            this.bitField0_ |= 1;
            this.accountId_ = value;
            return this;
        }

        public int getBuildVersion() {
            return this.buildVersion_;
        }

        public CacheMetadata setBuildVersion(int value) {
            this.bitField0_ |= 2;
            this.buildVersion_ = value;
            return this;
        }

        public long getCreationTime() {
            return this.creationTime_;
        }

        public CacheMetadata setCreationTime(long value) {
            this.bitField0_ |= 4;
            this.creationTime_ = value;
            return this;
        }

        public long getExpirationMilliseconds() {
            return this.expirationMilliseconds_;
        }

        public CacheMetadata setExpirationMilliseconds(long value) {
            this.bitField0_ |= 8;
            this.expirationMilliseconds_ = value;
            return this;
        }

        public CacheMetadata() {
            this.cachedSize = -1;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                output.writeInt32(1, this.accountId_);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeInt32(2, this.buildVersion_);
            }
            if ((this.bitField0_ & 4) != 0) {
                output.writeInt64(3, this.creationTime_);
            }
            if ((this.bitField0_ & 8) != 0) {
                output.writeInt64(4, this.expirationMilliseconds_);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            if ((this.bitField0_ & 1) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, this.accountId_);
            }
            if ((this.bitField0_ & 2) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, this.buildVersion_);
            }
            if ((this.bitField0_ & 4) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(3, this.creationTime_);
            }
            if ((this.bitField0_ & 8) != 0) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(4, this.expirationMilliseconds_);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public CacheMetadata mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.accountId_ = input.readInt32();
                    this.bitField0_ |= 1;
                } else if (readTag == 16) {
                    this.buildVersion_ = input.readInt32();
                    this.bitField0_ |= 2;
                } else if (readTag == 24) {
                    this.creationTime_ = input.readInt64();
                    this.bitField0_ |= 4;
                } else if (readTag != 32) {
                    if (!super.storeUnknownField(input, readTag)) {
                        return this;
                    }
                } else {
                    this.expirationMilliseconds_ = input.readInt64();
                    this.bitField0_ |= 8;
                }
            }
        }

        public static CacheMetadata parseFrom(byte[] data) throws InvalidProtocolBufferNanoException {
            return (CacheMetadata) MessageNano.mergeFrom(new CacheMetadata(), data);
        }
    }
}
