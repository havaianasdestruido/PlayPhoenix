package com.google.android.exoplayer.extractor;

import com.google.android.exoplayer.SampleHolder;
import com.google.android.exoplayer.upstream.Allocation;
import com.google.android.exoplayer.upstream.Allocator;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes.dex */
final class RollingSampleBuffer {
    private final int allocationLength;
    private final Allocator allocator;
    private Allocation lastAllocation;
    private int lastAllocationOffset;
    private long totalBytesDropped;
    private long totalBytesWritten;
    private final InfoQueue infoQueue = new InfoQueue();
    private final LinkedBlockingDeque<Allocation> dataQueue = new LinkedBlockingDeque<>();
    private final SampleExtrasHolder extrasHolder = new SampleExtrasHolder();
    private final ParsableByteArray scratch = new ParsableByteArray(32);

    public RollingSampleBuffer(Allocator allocator) {
        this.allocator = allocator;
        this.allocationLength = allocator.getIndividualAllocationLength();
        this.lastAllocationOffset = this.allocationLength;
    }

    public void clear() {
        this.infoQueue.clear();
        Allocator allocator = this.allocator;
        LinkedBlockingDeque<Allocation> linkedBlockingDeque = this.dataQueue;
        allocator.release((Allocation[]) linkedBlockingDeque.toArray(new Allocation[linkedBlockingDeque.size()]));
        this.dataQueue.clear();
        this.totalBytesDropped = 0L;
        this.totalBytesWritten = 0L;
        this.lastAllocation = null;
        this.lastAllocationOffset = this.allocationLength;
    }

    public boolean peekSample(SampleHolder holder) {
        return this.infoQueue.peekSample(holder, this.extrasHolder);
    }

    public void skipSample() {
        dropDownstreamTo(this.infoQueue.moveToNextSample());
    }

    public boolean skipToKeyframeBefore(long timeUs) {
        long skipToKeyframeBefore = this.infoQueue.skipToKeyframeBefore(timeUs);
        if (skipToKeyframeBefore == -1) {
            return false;
        }
        dropDownstreamTo(skipToKeyframeBefore);
        return true;
    }

    public boolean readSample(SampleHolder sampleHolder) {
        if (!this.infoQueue.peekSample(sampleHolder, this.extrasHolder)) {
            return false;
        }
        if (sampleHolder.isEncrypted()) {
            readEncryptionData(sampleHolder, this.extrasHolder);
        }
        sampleHolder.ensureSpaceForWrite(sampleHolder.size);
        readData(this.extrasHolder.offset, sampleHolder.data, sampleHolder.size);
        dropDownstreamTo(this.infoQueue.moveToNextSample());
        return true;
    }

    private void readEncryptionData(SampleHolder sampleHolder, SampleExtrasHolder extrasHolder) {
        int i;
        long j = extrasHolder.offset;
        readData(j, this.scratch.data, 1);
        long j2 = j + 1;
        byte b = this.scratch.data[0];
        boolean z = (b & 128) != 0;
        int i2 = b & Byte.MAX_VALUE;
        if (sampleHolder.cryptoInfo.iv == null) {
            sampleHolder.cryptoInfo.iv = new byte[16];
        }
        readData(j2, sampleHolder.cryptoInfo.iv, i2);
        long j3 = j2 + i2;
        if (z) {
            readData(j3, this.scratch.data, 2);
            j3 += 2;
            this.scratch.setPosition(0);
            i = this.scratch.readUnsignedShort();
        } else {
            i = 1;
        }
        int[] iArr = sampleHolder.cryptoInfo.numBytesOfClearData;
        int[] iArr2 = (iArr == null || iArr.length < i) ? new int[i] : iArr;
        int[] iArr3 = sampleHolder.cryptoInfo.numBytesOfEncryptedData;
        int[] iArr4 = (iArr3 == null || iArr3.length < i) ? new int[i] : iArr3;
        if (z) {
            int i3 = i * 6;
            ensureCapacity(this.scratch, i3);
            readData(j3, this.scratch.data, i3);
            j3 += i3;
            this.scratch.setPosition(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr2[i4] = this.scratch.readUnsignedShort();
                iArr4[i4] = this.scratch.readUnsignedIntToInt();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = sampleHolder.size - ((int) (j3 - extrasHolder.offset));
        }
        sampleHolder.cryptoInfo.set(i, iArr2, iArr4, extrasHolder.encryptionKeyId, sampleHolder.cryptoInfo.iv, 1);
        int i5 = (int) (j3 - extrasHolder.offset);
        extrasHolder.offset += i5;
        sampleHolder.size -= i5;
    }

    private void readData(long absolutePosition, ByteBuffer target, int length) {
        while (length > 0) {
            dropDownstreamTo(absolutePosition);
            int i = (int) (absolutePosition - this.totalBytesDropped);
            int min = Math.min(length, this.allocationLength - i);
            Allocation peek = this.dataQueue.peek();
            target.put(peek.data, peek.translateOffset(i), min);
            absolutePosition += min;
            length -= min;
        }
    }

    private void readData(long absolutePosition, byte[] target, int length) {
        int i = 0;
        while (i < length) {
            dropDownstreamTo(absolutePosition);
            int i2 = (int) (absolutePosition - this.totalBytesDropped);
            int min = Math.min(length - i, this.allocationLength - i2);
            Allocation peek = this.dataQueue.peek();
            System.arraycopy(peek.data, peek.translateOffset(i2), target, i, min);
            absolutePosition += min;
            i += min;
        }
    }

    private void dropDownstreamTo(long absolutePosition) {
        int i = ((int) (absolutePosition - this.totalBytesDropped)) / this.allocationLength;
        for (int i2 = 0; i2 < i; i2++) {
            this.allocator.release(this.dataQueue.remove());
            this.totalBytesDropped += this.allocationLength;
        }
    }

    private static void ensureCapacity(ParsableByteArray byteArray, int limit) {
        if (byteArray.limit() < limit) {
            byteArray.reset(new byte[limit], limit);
        }
    }

    public long getWritePosition() {
        return this.totalBytesWritten;
    }

    public int appendData(ExtractorInput input, int length, boolean allowEndOfInput) throws IOException, InterruptedException {
        int read = input.read(this.lastAllocation.data, this.lastAllocation.translateOffset(this.lastAllocationOffset), prepareForAppend(length));
        if (read == -1) {
            if (allowEndOfInput) {
                return -1;
            }
            throw new EOFException();
        }
        this.lastAllocationOffset += read;
        this.totalBytesWritten += read;
        return read;
    }

    public void appendData(ParsableByteArray buffer, int length) {
        while (length > 0) {
            int prepareForAppend = prepareForAppend(length);
            buffer.readBytes(this.lastAllocation.data, this.lastAllocation.translateOffset(this.lastAllocationOffset), prepareForAppend);
            this.lastAllocationOffset += prepareForAppend;
            this.totalBytesWritten += prepareForAppend;
            length -= prepareForAppend;
        }
    }

    public void commitSample(long sampleTimeUs, int flags, long position, int size, byte[] encryptionKey) {
        this.infoQueue.commitSample(sampleTimeUs, flags, position, size, encryptionKey);
    }

    private int prepareForAppend(int length) {
        if (this.lastAllocationOffset == this.allocationLength) {
            this.lastAllocationOffset = 0;
            Allocation allocate = this.allocator.allocate();
            this.lastAllocation = allocate;
            this.dataQueue.add(allocate);
        }
        return Math.min(length, this.allocationLength - this.lastAllocationOffset);
    }

    /* loaded from: classes.dex */
    private static final class InfoQueue {
        private int absoluteReadIndex;
        private int queueSize;
        private int relativeReadIndex;
        private int relativeWriteIndex;
        private int capacity = 1000;
        private long[] offsets = new long[1000];
        private long[] timesUs = new long[1000];
        private int[] flags = new int[1000];
        private int[] sizes = new int[1000];
        private byte[][] encryptionKeys = new byte[1000][];

        public void clear() {
            this.absoluteReadIndex = 0;
            this.relativeReadIndex = 0;
            this.relativeWriteIndex = 0;
            this.queueSize = 0;
        }

        public synchronized boolean peekSample(SampleHolder holder, SampleExtrasHolder extrasHolder) {
            if (this.queueSize == 0) {
                return false;
            }
            holder.timeUs = this.timesUs[this.relativeReadIndex];
            holder.size = this.sizes[this.relativeReadIndex];
            holder.flags = this.flags[this.relativeReadIndex];
            extrasHolder.offset = this.offsets[this.relativeReadIndex];
            extrasHolder.encryptionKeyId = this.encryptionKeys[this.relativeReadIndex];
            return true;
        }

        public synchronized long moveToNextSample() {
            int i;
            this.queueSize--;
            i = this.relativeReadIndex;
            int i2 = i + 1;
            this.relativeReadIndex = i2;
            this.absoluteReadIndex++;
            if (i2 == this.capacity) {
                this.relativeReadIndex = 0;
            }
            return this.queueSize > 0 ? this.offsets[this.relativeReadIndex] : this.sizes[i] + this.offsets[i];
        }

        public synchronized long skipToKeyframeBefore(long timeUs) {
            if (this.queueSize != 0 && timeUs >= this.timesUs[this.relativeReadIndex]) {
                if (timeUs > this.timesUs[(this.relativeWriteIndex == 0 ? this.capacity : this.relativeWriteIndex) - 1]) {
                    return -1L;
                }
                int i = this.relativeReadIndex;
                int i2 = -1;
                int i3 = 0;
                while (i != this.relativeWriteIndex && this.timesUs[i] <= timeUs) {
                    if ((this.flags[i] & 1) != 0) {
                        i2 = i3;
                    }
                    i = (i + 1) % this.capacity;
                    i3++;
                }
                if (i2 == -1) {
                    return -1L;
                }
                this.queueSize -= i2;
                int i4 = (this.relativeReadIndex + i2) % this.capacity;
                this.relativeReadIndex = i4;
                this.absoluteReadIndex += i2;
                return this.offsets[i4];
            }
            return -1L;
        }

        public synchronized void commitSample(long timeUs, int sampleFlags, long offset, int size, byte[] encryptionKey) {
            this.timesUs[this.relativeWriteIndex] = timeUs;
            this.offsets[this.relativeWriteIndex] = offset;
            this.sizes[this.relativeWriteIndex] = size;
            this.flags[this.relativeWriteIndex] = sampleFlags;
            this.encryptionKeys[this.relativeWriteIndex] = encryptionKey;
            int i = this.queueSize + 1;
            this.queueSize = i;
            if (i == this.capacity) {
                int i2 = this.capacity + 1000;
                long[] jArr = new long[i2];
                long[] jArr2 = new long[i2];
                int[] iArr = new int[i2];
                int[] iArr2 = new int[i2];
                byte[][] bArr = new byte[i2][];
                int i3 = this.capacity - this.relativeReadIndex;
                System.arraycopy(this.offsets, this.relativeReadIndex, jArr, 0, i3);
                System.arraycopy(this.timesUs, this.relativeReadIndex, jArr2, 0, i3);
                System.arraycopy(this.flags, this.relativeReadIndex, iArr, 0, i3);
                System.arraycopy(this.sizes, this.relativeReadIndex, iArr2, 0, i3);
                System.arraycopy(this.encryptionKeys, this.relativeReadIndex, bArr, 0, i3);
                int i4 = this.relativeReadIndex;
                System.arraycopy(this.offsets, 0, jArr, i3, i4);
                System.arraycopy(this.timesUs, 0, jArr2, i3, i4);
                System.arraycopy(this.flags, 0, iArr, i3, i4);
                System.arraycopy(this.sizes, 0, iArr2, i3, i4);
                System.arraycopy(this.encryptionKeys, 0, bArr, i3, i4);
                this.offsets = jArr;
                this.timesUs = jArr2;
                this.flags = iArr;
                this.sizes = iArr2;
                this.encryptionKeys = bArr;
                this.relativeReadIndex = 0;
                this.relativeWriteIndex = this.capacity;
                this.queueSize = this.capacity;
                this.capacity = i2;
            } else {
                int i5 = this.relativeWriteIndex + 1;
                this.relativeWriteIndex = i5;
                if (i5 == this.capacity) {
                    this.relativeWriteIndex = 0;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class SampleExtrasHolder {
        public byte[] encryptionKeyId;
        public long offset;

        private SampleExtrasHolder() {
        }
    }
}
