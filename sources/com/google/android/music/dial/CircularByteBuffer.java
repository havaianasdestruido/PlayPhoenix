package com.google.android.music.dial;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SocketChannel;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.MalformedInputException;
import java.nio.charset.UnmappableCharacterException;
import java.nio.charset.UnsupportedCharsetException;

/* loaded from: classes.dex */
class CircularByteBuffer {
    private final ByteBuffer[] mBuffer1;
    private final ByteBuffer[] mBuffer2;
    private final byte[] mData;
    private boolean mEmpty;
    private int mReadMark;
    private int mReadPos;
    private int mWritePos;

    public CircularByteBuffer(int capacity) {
        if (capacity < 1) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("invalid capacity ");
            sb.append(capacity);
            sb.append("; must be > 0");
            throw new IllegalArgumentException(sb.toString());
        }
        this.mData = new byte[capacity];
        this.mBuffer1 = new ByteBuffer[1];
        this.mBuffer2 = new ByteBuffer[2];
        this.mReadMark = -1;
        this.mEmpty = true;
    }

    public boolean readBytes(byte[] data, byte[] mask) {
        return readBytes(data, 0, data.length, mask);
    }

    public boolean readBytes(byte[] data, int offset, int count, byte[] mask) {
        if (availableToRead() < count) {
            return false;
        }
        int min = Math.min(count, readExtent());
        System.arraycopy(this.mData, this.mReadPos, data, offset, min);
        bumpReadPos(min);
        int i = count - min;
        if (i > 0) {
            System.arraycopy(this.mData, this.mReadPos, data, offset + min, i);
            bumpReadPos(i);
        }
        if (mask != null) {
            for (int i2 = 0; i2 < count; i2++) {
                data[i2] = (byte) (data[i2] ^ mask[i2 % mask.length]);
            }
            return true;
        }
        return true;
    }

    public Byte readByte() {
        if (availableToRead() < 1) {
            return null;
        }
        return Byte.valueOf(readNextByteUnchecked());
    }

    public ByteBuffer[] getReadableRegions() {
        if (isEmpty()) {
            return null;
        }
        if (isFull()) {
            int i = this.mReadPos;
            if (i == 0) {
                ByteBuffer[] byteBufferArr = this.mBuffer1;
                byte[] bArr = this.mData;
                byteBufferArr[0] = ByteBuffer.wrap(bArr, 0, bArr.length);
                return byteBufferArr;
            }
            ByteBuffer[] byteBufferArr2 = this.mBuffer2;
            byte[] bArr2 = this.mData;
            byteBufferArr2[0] = ByteBuffer.wrap(bArr2, i, bArr2.length - i);
            byteBufferArr2[1] = ByteBuffer.wrap(this.mData, 0, this.mWritePos);
            return byteBufferArr2;
        }
        int i2 = this.mReadPos;
        int i3 = this.mWritePos;
        if (i2 < i3) {
            ByteBuffer[] byteBufferArr3 = this.mBuffer1;
            byteBufferArr3[0] = ByteBuffer.wrap(this.mData, i2, i3 - i2);
            return byteBufferArr3;
        } else if (i3 == 0) {
            ByteBuffer[] byteBufferArr4 = this.mBuffer1;
            byte[] bArr3 = this.mData;
            byteBufferArr4[0] = ByteBuffer.wrap(bArr3, i2, bArr3.length - i2);
            return byteBufferArr4;
        } else {
            ByteBuffer[] byteBufferArr5 = this.mBuffer2;
            byte[] bArr4 = this.mData;
            byteBufferArr5[0] = ByteBuffer.wrap(bArr4, i2, bArr4.length - i2);
            byteBufferArr5[1] = ByteBuffer.wrap(this.mData, 0, this.mWritePos);
            return byteBufferArr5;
        }
    }

    public void updateReadPos(int count) {
        if (count < 0 || count > this.mData.length) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Invalid value for count: ");
            sb.append(count);
            throw new IllegalArgumentException(sb.toString());
        } else if (count > 0) {
            bumpReadPos(count);
        }
    }

    public int writeToSocketChannel(SocketChannel channel) throws IOException {
        ByteBuffer[] readableRegions = getReadableRegions();
        if (readableRegions == null) {
            return 0;
        }
        int write = (int) channel.write(readableRegions);
        if (write > 0) {
            bumpReadPos(write);
            return write;
        }
        throw new ClosedChannelException();
    }

    public boolean skipBytes(int count) {
        if (count > availableToRead()) {
            return false;
        }
        bumpReadPos(count);
        return true;
    }

    public boolean writeBytes(byte[] data, byte[] mask) {
        return writeBytes(data, 0, data.length, mask);
    }

    public boolean writeBytes(byte[] data, int offset, int count, byte[] mask) {
        int i = 0;
        if (availableToWrite() < count) {
            return false;
        }
        int min = Math.min(count, writeExtent());
        System.arraycopy(data, offset, this.mData, this.mWritePos, min);
        if (mask != null) {
            int i2 = this.mWritePos;
            while (i < min) {
                byte[] bArr = this.mData;
                bArr[i2] = (byte) (bArr[i2] ^ mask[i % mask.length]);
                i2++;
                i++;
            }
        }
        bumpWritePos(min);
        int i3 = offset + min;
        int i4 = count - min;
        if (i4 > 0) {
            System.arraycopy(data, i3, this.mData, this.mWritePos, i4);
            if (mask != null) {
                int i5 = this.mWritePos;
                while (i < count) {
                    byte[] bArr2 = this.mData;
                    bArr2[i5] = (byte) (bArr2[i5] ^ mask[i % mask.length]);
                    i5++;
                    i++;
                }
            }
            bumpWritePos(i4);
        }
        return true;
    }

    public boolean writeByte(byte value) {
        if (availableToWrite() < 1) {
            return false;
        }
        writeNextByteUnchecked(value);
        return true;
    }

    public ByteBuffer[] getWritableRegions() {
        if (isFull()) {
            return null;
        }
        if (isEmpty()) {
            int i = this.mReadPos;
            if (i == 0) {
                ByteBuffer[] byteBufferArr = this.mBuffer1;
                byte[] bArr = this.mData;
                byteBufferArr[0] = ByteBuffer.wrap(bArr, 0, bArr.length);
                return byteBufferArr;
            }
            ByteBuffer[] byteBufferArr2 = this.mBuffer2;
            byte[] bArr2 = this.mData;
            byteBufferArr2[0] = ByteBuffer.wrap(bArr2, i, bArr2.length - i);
            byteBufferArr2[1] = ByteBuffer.wrap(this.mData, 0, this.mWritePos);
            return byteBufferArr2;
        }
        int i2 = this.mWritePos;
        int i3 = this.mReadPos;
        if (i2 < i3) {
            ByteBuffer[] byteBufferArr3 = this.mBuffer1;
            byteBufferArr3[0] = ByteBuffer.wrap(this.mData, i2, i3 - i2);
            return byteBufferArr3;
        } else if (i3 == 0) {
            ByteBuffer[] byteBufferArr4 = this.mBuffer1;
            byte[] bArr3 = this.mData;
            byteBufferArr4[0] = ByteBuffer.wrap(bArr3, i2, bArr3.length - i2);
            return byteBufferArr4;
        } else {
            ByteBuffer[] byteBufferArr5 = this.mBuffer2;
            byte[] bArr4 = this.mData;
            byteBufferArr5[0] = ByteBuffer.wrap(bArr4, i2, bArr4.length - i2);
            byteBufferArr5[1] = ByteBuffer.wrap(this.mData, 0, this.mReadPos);
            return byteBufferArr5;
        }
    }

    public void updateWritePos(int count) {
        if (count < 0 || count > this.mData.length) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Invalid value for count: ");
            sb.append(count);
            throw new IllegalArgumentException(sb.toString());
        } else if (count > 0) {
            bumpWritePos(count);
        }
    }

    public int readFromSocketChannel(SocketChannel channel) throws IOException {
        ByteBuffer[] writableRegions = getWritableRegions();
        if (writableRegions == null) {
            return 0;
        }
        int read = (int) channel.read(writableRegions);
        if (read > 0) {
            bumpWritePos(read);
            return read;
        }
        throw new ClosedChannelException();
    }

    public void clear() {
        this.mWritePos = 0;
        this.mReadPos = 0;
        this.mReadMark = -1;
        this.mEmpty = true;
    }

    public void markReadPosition() {
        this.mReadMark = this.mReadPos;
    }

    public void clearReadPosition() {
        this.mReadMark = -1;
        if (this.mEmpty) {
            this.mWritePos = 0;
            this.mReadPos = 0;
        }
    }

    public void rewindReadPosition() {
        int i = this.mReadMark;
        if (i != -1) {
            if (this.mReadPos != i) {
                this.mReadPos = i;
                this.mEmpty = false;
            }
            this.mReadMark = -1;
        }
    }

    public int availableToWrite() {
        if (this.mEmpty) {
            return this.mData.length;
        }
        int i = this.mWritePos;
        int i2 = this.mReadPos;
        if (i < i2) {
            return i2 - i;
        }
        return (this.mData.length - i) + i2;
    }

    public int availableToRead() {
        if (this.mEmpty) {
            return 0;
        }
        int i = this.mReadPos;
        int i2 = this.mWritePos;
        if (i < i2) {
            return i2 - i;
        }
        return (this.mData.length - i) + i2;
    }

    public boolean isEmpty() {
        return this.mEmpty;
    }

    public boolean isFull() {
        return !this.mEmpty && this.mReadPos == this.mWritePos;
    }

    private int readExtent() {
        if (this.mEmpty) {
            return 0;
        }
        int i = this.mReadPos;
        int i2 = this.mWritePos;
        if (i < i2) {
            return i2 - i;
        }
        return this.mData.length - i;
    }

    private int writeExtent() {
        if (this.mEmpty) {
            return this.mData.length;
        }
        int i = this.mWritePos;
        int i2 = this.mReadPos;
        if (i < i2) {
            return i2 - i;
        }
        return this.mData.length - i;
    }

    private void bumpReadPos(int count) {
        int i = this.mReadPos + count;
        this.mReadPos = i;
        byte[] bArr = this.mData;
        if (i >= bArr.length) {
            this.mReadPos = i - bArr.length;
        }
        if (this.mReadPos == this.mWritePos) {
            if (this.mReadMark == -1) {
                clear();
            } else {
                this.mEmpty = true;
            }
        }
    }

    private void bumpWritePos(int count) {
        int i = this.mWritePos + count;
        this.mWritePos = i;
        byte[] bArr = this.mData;
        if (i >= bArr.length) {
            this.mWritePos = i - bArr.length;
        }
        this.mEmpty = false;
        this.mReadMark = -1;
    }

    private byte readNextByteUnchecked() {
        byte b = this.mData[this.mReadPos];
        bumpReadPos(1);
        return b;
    }

    private void writeNextByteUnchecked(byte b) {
        this.mData[this.mWritePos] = b;
        bumpWritePos(1);
    }

    public int peekBytes(byte[] data) {
        if (availableToRead() < data.length) {
            return -1;
        }
        int i = this.mReadPos;
        int availableToRead = availableToRead() - (data.length - 1);
        int i2 = i;
        int i3 = 0;
        boolean z = false;
        while (i3 < availableToRead) {
            boolean z2 = z;
            int i4 = 0;
            while (true) {
                if (i4 >= data.length) {
                    z = z2;
                    break;
                }
                byte[] bArr = this.mData;
                if (bArr[(i2 + i4) % bArr.length] == data[i4]) {
                    i4++;
                    z2 = true;
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                break;
            }
            i2++;
            if (i2 == this.mData.length) {
                i2 = 0;
            }
            i3++;
        }
        if (z) {
            return i3 + data.length;
        }
        return -1;
    }

    public String readString(int byteCount, byte[] mask, CharsetDecoder decoder) throws UnsupportedEncodingException, DataFormatException {
        if (availableToRead() < byteCount) {
            return null;
        }
        int readExtent = readExtent();
        if (readExtent >= byteCount) {
            if (mask != null) {
                int i = this.mReadPos;
                for (int i2 = 0; i2 < byteCount; i2++) {
                    byte[] bArr = this.mData;
                    bArr[i] = (byte) (bArr[i] ^ mask[i2 % mask.length]);
                    i++;
                }
            }
            String decodeString = decodeString(this.mData, this.mReadPos, byteCount, decoder);
            bumpReadPos(byteCount);
            return decodeString;
        }
        byte[] bArr2 = new byte[byteCount];
        System.arraycopy(this.mData, this.mReadPos, bArr2, 0, readExtent);
        bumpReadPos(readExtent);
        int i3 = byteCount - readExtent;
        System.arraycopy(this.mData, this.mReadPos, bArr2, readExtent, i3);
        bumpReadPos(i3);
        if (mask != null) {
            for (int i4 = 0; i4 < byteCount; i4++) {
                bArr2[i4] = (byte) (bArr2[i4] ^ mask[i4 % mask.length]);
            }
        }
        return decodeString(bArr2, 0, byteCount, decoder);
    }

    private String decodeString(byte[] data, int offset, int length, CharsetDecoder decoder) throws UnsupportedEncodingException, DataFormatException {
        decoder.reset();
        try {
            ByteBuffer wrap = ByteBuffer.wrap(data, offset, length);
            decoder.onMalformedInput(CodingErrorAction.REPORT);
            decoder.onUnmappableCharacter(CodingErrorAction.REPORT);
            CharBuffer decode = decoder.decode(wrap);
            if (wrap.hasRemaining()) {
                throw new DataFormatException("unexpected data after end of string");
            }
            return decode.toString();
        } catch (IllegalStateException e) {
            throw new DataFormatException(e);
        } catch (MalformedInputException e2) {
            throw new DataFormatException(e2);
        } catch (UnmappableCharacterException e3) {
            throw new DataFormatException(e3);
        } catch (CharacterCodingException e4) {
            throw new DataFormatException(e4);
        } catch (IllegalCharsetNameException e5) {
            throw new UnsupportedEncodingException(e5.toString());
        } catch (UnsupportedCharsetException e6) {
            throw new UnsupportedEncodingException(e6.toString());
        }
    }

    public Integer readShort() {
        if (availableToRead() < 2) {
            return null;
        }
        return Integer.valueOf(((readNextByteUnchecked() & 255) << 8) | (readNextByteUnchecked() & 255));
    }

    public Long readLong() {
        if (availableToRead() < 8) {
            return null;
        }
        return Long.valueOf(((readNextByteUnchecked() & 255) << 8) | ((readNextByteUnchecked() & 255) << 56) | ((readNextByteUnchecked() & 255) << 48) | ((readNextByteUnchecked() & 255) << 40) | ((readNextByteUnchecked() & 255) << 32) | ((readNextByteUnchecked() & 255) << 24) | ((readNextByteUnchecked() & 255) << 16) | (readNextByteUnchecked() & 255));
    }

    public boolean writeShort(int value) {
        if (availableToWrite() < 2) {
            return false;
        }
        writeNextByteUnchecked((byte) ((value >> 8) & 255));
        writeNextByteUnchecked((byte) (value & 255));
        return true;
    }

    public boolean writeLong(long value) {
        if (availableToWrite() < 8) {
            return false;
        }
        writeNextByteUnchecked((byte) ((value >> 56) & 255));
        writeNextByteUnchecked((byte) ((value >> 48) & 255));
        writeNextByteUnchecked((byte) ((value >> 40) & 255));
        writeNextByteUnchecked((byte) ((value >> 32) & 255));
        writeNextByteUnchecked((byte) ((value >> 24) & 255));
        writeNextByteUnchecked((byte) ((value >> 16) & 255));
        writeNextByteUnchecked((byte) ((value >> 8) & 255));
        writeNextByteUnchecked((byte) (value & 255));
        return true;
    }
}
