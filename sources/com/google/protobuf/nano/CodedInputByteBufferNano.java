package com.google.protobuf.nano;

import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class CodedInputByteBufferNano {
    private final byte[] buffer;
    private int bufferPos;
    private final int bufferSize;
    private int bufferSizeAfterLimit;
    private final int bufferStart;
    private CodedInputStream codedInputStream;
    private int lastTag;
    private int maybeLimitedBufferSize;
    private int recursionDepth;
    private int currentLimit = Integer.MAX_VALUE;
    private int recursionLimit = 64;
    private int sizeLimit = 67108864;

    public static CodedInputByteBufferNano newInstance(final byte[] buf) {
        return newInstance(buf, 0, buf.length);
    }

    public static CodedInputByteBufferNano newInstance(final byte[] buf, final int off, final int len) {
        return new CodedInputByteBufferNano(buf, off, len);
    }

    public int readTag() throws IOException {
        if (isAtEnd()) {
            this.lastTag = 0;
            return 0;
        }
        int readRawVarint32 = readRawVarint32();
        this.lastTag = readRawVarint32;
        if (readRawVarint32 == 0) {
            throw InvalidProtocolBufferNanoException.invalidTag();
        }
        return readRawVarint32;
    }

    public void checkLastTagWas(final int value) throws InvalidProtocolBufferNanoException {
        if (this.lastTag != value) {
            throw InvalidProtocolBufferNanoException.invalidEndTag();
        }
    }

    public boolean skipField(final int tag) throws IOException {
        int tagWireType = WireFormatNano.getTagWireType(tag);
        if (tagWireType == 0) {
            readInt32();
            return true;
        } else if (tagWireType == 1) {
            readRawLittleEndian64();
            return true;
        } else if (tagWireType == 2) {
            skipRawBytes(readRawVarint32());
            return true;
        } else if (tagWireType == 3) {
            skipMessage();
            checkLastTagWas(WireFormatNano.makeTag(WireFormatNano.getTagFieldNumber(tag), 4));
            return true;
        } else if (tagWireType != 4) {
            if (tagWireType == 5) {
                readRawLittleEndian32();
                return true;
            }
            throw InvalidProtocolBufferNanoException.invalidWireType();
        } else {
            return false;
        }
    }

    public void skipMessage() throws IOException {
        int readTag;
        do {
            readTag = readTag();
            if (readTag == 0) {
                return;
            }
        } while (skipField(readTag));
    }

    public long readUInt64() throws IOException {
        return readRawVarint64();
    }

    public long readInt64() throws IOException {
        return readRawVarint64();
    }

    public int readInt32() throws IOException {
        return readRawVarint32();
    }

    public boolean readBool() throws IOException {
        return readRawVarint32() != 0;
    }

    public String readString() throws IOException {
        int readRawVarint32 = readRawVarint32();
        if (readRawVarint32 < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        if (readRawVarint32 > this.maybeLimitedBufferSize - this.bufferPos) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        String str = new String(this.buffer, this.bufferPos, readRawVarint32, InternalNano.UTF_8);
        this.bufferPos += readRawVarint32;
        return str;
    }

    public void readGroup(final MessageNano msg, final int fieldNumber) throws IOException {
        int i = this.recursionDepth;
        if (i >= this.recursionLimit) {
            throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
        }
        this.recursionDepth = i + 1;
        msg.mergeFrom(this);
        checkLastTagWas(WireFormatNano.makeTag(fieldNumber, 4));
        this.recursionDepth--;
    }

    public void readMessage(final MessageNano msg) throws IOException {
        int readRawVarint32 = readRawVarint32();
        if (this.recursionDepth >= this.recursionLimit) {
            throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
        }
        int pushLimit = pushLimit(readRawVarint32);
        this.recursionDepth++;
        msg.mergeFrom(this);
        checkLastTagWas(0);
        this.recursionDepth--;
        popLimit(pushLimit);
    }

    public byte[] readBytes() throws IOException {
        int readRawVarint32 = readRawVarint32();
        if (readRawVarint32 < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        if (readRawVarint32 == 0) {
            return WireFormatNano.EMPTY_BYTES;
        }
        int i = this.maybeLimitedBufferSize;
        int i2 = this.bufferPos;
        if (readRawVarint32 > i - i2) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        byte[] bArr = new byte[readRawVarint32];
        System.arraycopy(this.buffer, i2, bArr, 0, readRawVarint32);
        this.bufferPos += readRawVarint32;
        return bArr;
    }

    public int readUInt32() throws IOException {
        return readRawVarint32();
    }

    public long readSInt64() throws IOException {
        return decodeZigZag64(readRawVarint64());
    }

    public int readRawVarint32() throws IOException {
        byte readRawByte = readRawByte();
        if (readRawByte >= 0) {
            return readRawByte;
        }
        int i = readRawByte & Byte.MAX_VALUE;
        byte readRawByte2 = readRawByte();
        if (readRawByte2 >= 0) {
            return i | (readRawByte2 << 7);
        }
        int i2 = i | ((readRawByte2 & Byte.MAX_VALUE) << 7);
        byte readRawByte3 = readRawByte();
        if (readRawByte3 >= 0) {
            return i2 | (readRawByte3 << 14);
        }
        int i3 = i2 | ((readRawByte3 & Byte.MAX_VALUE) << 14);
        byte readRawByte4 = readRawByte();
        if (readRawByte4 >= 0) {
            return i3 | (readRawByte4 << 21);
        }
        int i4 = i3 | ((readRawByte4 & Byte.MAX_VALUE) << 21);
        byte readRawByte5 = readRawByte();
        int i5 = i4 | (readRawByte5 << 28);
        if (readRawByte5 < 0) {
            for (int i6 = 0; i6 < 5; i6++) {
                if (readRawByte() >= 0) {
                    return i5;
                }
            }
            throw InvalidProtocolBufferNanoException.malformedVarint();
        }
        return i5;
    }

    public long readRawVarint64() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte readRawByte = readRawByte();
            j |= (readRawByte & Byte.MAX_VALUE) << i;
            if ((readRawByte & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferNanoException.malformedVarint();
    }

    public int readRawLittleEndian32() throws IOException {
        return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
    }

    public long readRawLittleEndian64() throws IOException {
        byte readRawByte = readRawByte();
        byte readRawByte2 = readRawByte();
        return ((readRawByte2 & 255) << 8) | (readRawByte & 255) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24) | ((readRawByte() & 255) << 32) | ((readRawByte() & 255) << 40) | ((readRawByte() & 255) << 48) | ((readRawByte() & 255) << 56);
    }

    public static long decodeZigZag64(final long n) {
        return (-(n & 1)) ^ (n >>> 1);
    }

    private CodedInputByteBufferNano(final byte[] buffer, final int off, final int len) {
        this.buffer = buffer;
        this.bufferStart = off;
        int i = len + off;
        this.maybeLimitedBufferSize = i;
        this.bufferSize = i;
        this.bufferPos = off;
    }

    private CodedInputStream getCodedInputStream() throws IOException {
        if (this.codedInputStream == null) {
            this.codedInputStream = CodedInputStream.newInstance(this.buffer, this.bufferStart, this.bufferSize);
        }
        int totalBytesRead = this.codedInputStream.getTotalBytesRead();
        int i = this.bufferPos - this.bufferStart;
        if (totalBytesRead > i) {
            throw new IOException(String.format("CodedInputStream read ahead of CodedInputByteBufferNano: %s > %s", Integer.valueOf(totalBytesRead), Integer.valueOf(i)));
        }
        this.codedInputStream.skipRawBytes(i - totalBytesRead);
        this.codedInputStream.setRecursionLimit(this.recursionLimit - this.recursionDepth);
        return this.codedInputStream;
    }

    public <T extends GeneratedMessageLite<T, ?>> T readMessageLite(Parser<T> parser) throws IOException {
        try {
            T t = (T) getCodedInputStream().readMessage(parser, com.google.protobuf.GeneratedExtensionRegistryLoader.load(com.google.protobuf.ExtensionRegistryLite.class));
            skipField(this.lastTag);
            return t;
        } catch (InvalidProtocolBufferException e) {
            throw new InvalidProtocolBufferNanoException("", e);
        }
    }

    public <T extends GeneratedMessageLite<T, ?>> T readGroupLite(final Parser<T> parser, final int fieldNumber) throws IOException {
        try {
            T t = (T) getCodedInputStream().readGroup(fieldNumber, parser, com.google.protobuf.GeneratedExtensionRegistryLoader.load(com.google.protobuf.ExtensionRegistryLite.class));
            skipField(this.lastTag);
            return t;
        } catch (InvalidProtocolBufferException e) {
            throw new InvalidProtocolBufferNanoException("", e);
        }
    }

    public int pushLimit(int byteLimit) throws InvalidProtocolBufferNanoException {
        if (byteLimit < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i = byteLimit + this.bufferPos;
        int i2 = this.currentLimit;
        if (i > i2) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.currentLimit = i;
        recomputeBufferSizeAfterLimit();
        return i2;
    }

    private void recomputeBufferSizeAfterLimit() {
        int i = this.maybeLimitedBufferSize + this.bufferSizeAfterLimit;
        this.maybeLimitedBufferSize = i;
        int i2 = this.currentLimit;
        if (i > i2) {
            int i3 = i - i2;
            this.bufferSizeAfterLimit = i3;
            this.maybeLimitedBufferSize = i - i3;
            return;
        }
        this.bufferSizeAfterLimit = 0;
    }

    public void popLimit(final int oldLimit) {
        this.currentLimit = oldLimit;
        recomputeBufferSizeAfterLimit();
    }

    public int getBytesUntilLimit() {
        int i = this.currentLimit;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.bufferPos;
    }

    public boolean isAtEnd() {
        return this.bufferPos == this.maybeLimitedBufferSize;
    }

    public int getPosition() {
        return this.bufferPos - this.bufferStart;
    }

    public byte[] getData(int offset, int length) {
        if (length == 0) {
            return WireFormatNano.EMPTY_BYTES;
        }
        byte[] bArr = new byte[length];
        System.arraycopy(this.buffer, this.bufferStart + offset, bArr, 0, length);
        return bArr;
    }

    public void rewindToPosition(int position) {
        rewindToPositionAndTag(position, this.lastTag);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void rewindToPositionAndTag(int position, int tag) {
        int i = this.bufferPos;
        int i2 = this.bufferStart;
        if (position > i - i2) {
            StringBuilder sb = new StringBuilder(50);
            sb.append("Position ");
            sb.append(position);
            sb.append(" is beyond current ");
            sb.append(this.bufferPos - this.bufferStart);
            throw new IllegalArgumentException(sb.toString());
        } else if (position < 0) {
            StringBuilder sb2 = new StringBuilder(24);
            sb2.append("Bad position ");
            sb2.append(position);
            throw new IllegalArgumentException(sb2.toString());
        } else {
            this.bufferPos = i2 + position;
            this.lastTag = tag;
        }
    }

    public byte readRawByte() throws IOException {
        int i = this.bufferPos;
        if (i == this.maybeLimitedBufferSize) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        byte[] bArr = this.buffer;
        this.bufferPos = i + 1;
        return bArr[i];
    }

    public void skipRawBytes(final int size) throws IOException {
        if (size < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i = this.bufferPos;
        int i2 = i + size;
        int i3 = this.currentLimit;
        if (i2 > i3) {
            skipRawBytes(i3 - i);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        } else if (size <= this.maybeLimitedBufferSize - i) {
            this.bufferPos = i + size;
        } else {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
    }
}
