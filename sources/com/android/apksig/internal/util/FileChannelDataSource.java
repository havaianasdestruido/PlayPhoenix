package com.android.apksig.internal.util;

import com.android.apksig.util.DataSink;
import com.android.apksig.util.DataSource;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public class FileChannelDataSource implements DataSource {
    private final FileChannel mChannel;
    private final long mOffset;
    private final long mSize;

    public FileChannelDataSource(FileChannel fileChannel, long j, long j2) {
        if (j < 0) {
            throw new IndexOutOfBoundsException(new StringBuilder(28).append("offset: ").append(j2).toString());
        }
        if (j2 < 0) {
            throw new IndexOutOfBoundsException(new StringBuilder(26).append("size: ").append(j2).toString());
        }
        this.mChannel = fileChannel;
        this.mOffset = j;
        this.mSize = j2;
    }

    private static void checkChunkValid(long j, long j2, long j3) {
        if (j < 0) {
            throw new IndexOutOfBoundsException(new StringBuilder(28).append("offset: ").append(j).toString());
        }
        if (j2 < 0) {
            throw new IndexOutOfBoundsException(new StringBuilder(26).append("size: ").append(j2).toString());
        }
        if (j > j3) {
            throw new IndexOutOfBoundsException(new StringBuilder(66).append("offset (").append(j).append(") > source size (").append(j3).append(")").toString());
        }
        long j4 = j + j2;
        if (j4 < j) {
            throw new IndexOutOfBoundsException(new StringBuilder(68).append("offset (").append(j).append(") + size (").append(j2).append(") overflow").toString());
        }
        if (j4 > j3) {
            throw new IndexOutOfBoundsException(new StringBuilder(96).append("offset (").append(j).append(") + size (").append(j2).append(") > source size (").append(j3).append(")").toString());
        }
    }

    public void copyTo(long j, int i, ByteBuffer byteBuffer) {
        int read;
        checkChunkValid(j, i, size());
        if (i == 0) {
            return;
        }
        if (i > byteBuffer.remaining()) {
            throw new BufferOverflowException();
        }
        long j2 = this.mOffset + j;
        int limit = byteBuffer.limit();
        try {
            byteBuffer.limit(byteBuffer.position() + i);
            while (i > 0) {
                synchronized (this.mChannel) {
                    this.mChannel.position(j2);
                    read = this.mChannel.read(byteBuffer);
                }
                j2 += read;
                i -= read;
            }
        } finally {
            byteBuffer.limit(limit);
        }
    }

    @Override // com.android.apksig.util.DataSource
    public void feed(long j, long j2, DataSink dataSink) {
        checkChunkValid(j, j2, size());
        if (j2 == 0) {
            return;
        }
        long j3 = this.mOffset + j;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect((int) Math.min(j2, 1048576L));
        while (j2 > 0) {
            int min = (int) Math.min(j2, allocateDirect.capacity());
            allocateDirect.limit(min);
            synchronized (this.mChannel) {
                this.mChannel.position(j3);
                int i = min;
                while (i > 0) {
                    int read = this.mChannel.read(allocateDirect);
                    if (read < 0) {
                        throw new IOException("Unexpected EOF encountered");
                    }
                    i -= read;
                }
            }
            allocateDirect.flip();
            dataSink.consume(allocateDirect);
            allocateDirect.clear();
            long j4 = min;
            j3 += j4;
            j2 -= j4;
        }
    }

    @Override // com.android.apksig.util.DataSource
    public ByteBuffer getByteBuffer(long j, int i) {
        if (i >= 0) {
            ByteBuffer allocate = ByteBuffer.allocate(i);
            copyTo(j, i, allocate);
            allocate.flip();
            return allocate;
        }
        throw new IndexOutOfBoundsException(new StringBuilder(17).append("size: ").append(i).toString());
    }

    @Override // com.android.apksig.util.DataSource
    public long size() {
        long j = this.mSize;
        if (j == -1) {
            try {
                return this.mChannel.size();
            } catch (IOException e) {
                return 0L;
            }
        }
        return j;
    }

    @Override // com.android.apksig.util.DataSource
    public FileChannelDataSource slice(long j, long j2) {
        long size = size();
        checkChunkValid(j, j2, size);
        return (j == 0 && j2 == size) ? this : new FileChannelDataSource(this.mChannel, this.mOffset + j, j2);
    }
}
