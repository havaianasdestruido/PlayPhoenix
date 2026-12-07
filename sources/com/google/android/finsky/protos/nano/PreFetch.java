package com.google.android.finsky.protos.nano;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import com.google.wireless.android.finsky.dfe.PrefetchCacheKeyInfo;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class PreFetch extends ExtendableMessageNano<PreFetch> {
    private static volatile PreFetch[] _emptyArray;

    public java.lang.String etag_;

    public com.google.wireless.android.finsky.dfe.PrefetchCacheKeyInfo prefetchCacheKeyInfo;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public java.lang.String url_;


    public int bitField0_;

    public int cachedSize;


    public long firmCacheRpcTimeoutMs_;

    public long firmTtl_;


    public byte[] response_;

    public long softTtl_;

    public long ttl_;






    public static PreFetch[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new PreFetch[0];
                }
            }
        }
    }

    public String getUrl() {
        return this.url_;
    }

    public byte[] getResponse() {
        return this.response_;
    }

    public String getEtag() {
        return this.etag_;
    }

    public long getTtl() {
        return this.ttl_;
    }

    public long getSoftTtl() {
        return this.softTtl_;
    }

    public PreFetch() {
        clear();
    }

    public PreFetch clear() {
        this.bitField0_ = 0;
        this.url_ = "";
        this.prefetchCacheKeyInfo = null;
        this.response_ = WireFormatNano.EMPTY_BYTES;
        this.etag_ = "";
        this.ttl_ = 0L;
        this.softTtl_ = 0L;
        this.firmTtl_ = 0L;
        this.firmCacheRpcTimeoutMs_ = 0L;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PreFetch) {
            PreFetch preFetch = (PreFetch) o;
            if ((this.bitField0_ & 1) == (preFetch.bitField0_ & 1) && this.url_.equals(preFetch.url_)) {
                PrefetchCacheKeyInfo prefetchCacheKeyInfo = this.prefetchCacheKeyInfo;
                if (prefetchCacheKeyInfo == null) {
                    if (preFetch.prefetchCacheKeyInfo != null) {
                        return false;
                    }
                } else if (!prefetchCacheKeyInfo.equals(preFetch.prefetchCacheKeyInfo)) {
                    return false;
                }
                if ((this.bitField0_ & 2) == (preFetch.bitField0_ & 2) && Arrays.equals(this.response_, preFetch.response_) && (this.bitField0_ & 4) == (preFetch.bitField0_ & 4) && this.etag_.equals(preFetch.etag_)) {
                    int i = this.bitField0_;
                    int i2 = i & 8;
                    int i3 = preFetch.bitField0_;
                    if (i2 == (i3 & 8) && this.ttl_ == preFetch.ttl_ && (i & 16) == (i3 & 16) && this.softTtl_ == preFetch.softTtl_ && (i & 32) == (i3 & 32) && this.firmTtl_ == preFetch.firmTtl_ && (i & 64) == (i3 & 64) && this.firmCacheRpcTimeoutMs_ == preFetch.firmCacheRpcTimeoutMs_) {
                        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                            return preFetch.unknownFieldData == null || preFetch.unknownFieldData.isEmpty();
                        }
                        return this.unknownFieldData.equals(preFetch.unknownFieldData);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.url_.hashCode();
        PrefetchCacheKeyInfo prefetchCacheKeyInfo = this.prefetchCacheKeyInfo;
        int i = 0;
        int hashCode2 = (((hashCode * 31) + (prefetchCacheKeyInfo == null ? 0 : prefetchCacheKeyInfo.hashCode())) * 31) + Arrays.hashCode(this.response_);
        long j = this.ttl_;
        long j2 = this.softTtl_;
        long j3 = this.firmTtl_;
        long j4 = this.firmCacheRpcTimeoutMs_;
        int hashCode3 = ((((((((((hashCode2 * 31) + this.etag_.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.url_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeBytes(2, this.response_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(3, this.etag_);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeInt64(4, this.ttl_);
        }
        if ((this.bitField0_ & 16) != 0) {
            output.writeInt64(5, this.softTtl_);
        }
        if ((this.bitField0_ & 32) != 0) {
            output.writeInt64(6, this.firmTtl_);
        }
        if ((this.bitField0_ & 64) != 0) {
            output.writeInt64(7, this.firmCacheRpcTimeoutMs_);
        }
        PrefetchCacheKeyInfo prefetchCacheKeyInfo = this.prefetchCacheKeyInfo;
        if (prefetchCacheKeyInfo != null) {
            output.writeMessageLite(8, prefetchCacheKeyInfo);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.url_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.response_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.etag_);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, this.ttl_);
        }
        if ((this.bitField0_ & 16) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(5, this.softTtl_);
        }
        if ((this.bitField0_ & 32) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(6, this.firmTtl_);
        }
        if ((this.bitField0_ & 64) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(7, this.firmCacheRpcTimeoutMs_);
        }
        PrefetchCacheKeyInfo prefetchCacheKeyInfo = this.prefetchCacheKeyInfo;
        if (prefetchCacheKeyInfo != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(8, prefetchCacheKeyInfo);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public PreFetch mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.url_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                this.response_ = input.readBytes();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                this.etag_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag == 32) {
                this.ttl_ = input.readInt64();
                this.bitField0_ |= 8;
            } else if (readTag == 40) {
                this.softTtl_ = input.readInt64();
                this.bitField0_ |= 16;
            } else if (readTag == 48) {
                this.firmTtl_ = input.readInt64();
                this.bitField0_ |= 32;
            } else if (readTag == 56) {
                this.firmCacheRpcTimeoutMs_ = input.readInt64();
                this.bitField0_ |= 64;
            } else if (readTag != 66) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                PrefetchCacheKeyInfo prefetchCacheKeyInfo = (PrefetchCacheKeyInfo) input.readMessageLite(PrefetchCacheKeyInfo.parser());
                PrefetchCacheKeyInfo prefetchCacheKeyInfo2 = this.prefetchCacheKeyInfo;
                if (prefetchCacheKeyInfo2 != null) {
                    prefetchCacheKeyInfo = prefetchCacheKeyInfo2;
                }
                this.prefetchCacheKeyInfo = prefetchCacheKeyInfo;
            }
        }
    }
}
