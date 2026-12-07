package com.google.android.libraries.performance.primes.hprof;

import com.google.android.libraries.performance.primes.hprof.Hprofs;
import com.google.android.libraries.performance.primes.hprof.collect.IntIntMap;
import com.google.android.libraries.stitch.util.Preconditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class ParseContext {
    private final ByteBuffer buffer;
    private final ByteBuffer duplicate;
    private final int idSize;
    private final IntIntMap rootTagSizes;
    private final int[] typeSizes;

    public ParseContext(ByteBuffer buffer) {
        buffer.rewind();
        buffer.order(ByteOrder.BIG_ENDIAN);
        this.buffer = buffer;
        this.duplicate = buffer.duplicate();
        do {
        } while (buffer.get() != 0);
        int i = buffer.getInt();
        this.idSize = i;
        Preconditions.checkState(i > 0);
        buffer.getLong();
        this.typeSizes = Hprofs.getTypesSizes(this.idSize);
        this.rootTagSizes = IntIntMap.getDefaultInstance();
        Hprofs.addRootTagSizes(this.idSize, new Hprofs.RootTagSizeMapper() { // from class: com.google.android.libraries.performance.primes.hprof.ParseContext$$Lambda$0
            private final ParseContext arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = ParseContext.this;
            }

            @Override // com.google.android.libraries.performance.primes.hprof.Hprofs.RootTagSizeMapper
            public void addRootSize(int i2, int i3) {
                this.arg$1.lambda$new$0$ParseContext(i2, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$ParseContext(int i, int i2) {
        this.rootTagSizes.putIfAbsent(i, i2);
    }

    public static ParseContext prepareContext(File hprofFile) throws IOException {
        FileInputStream fileInputStream;
        Throwable th;
        FileChannel fileChannel;
        try {
            fileInputStream = new FileInputStream(hprofFile);
            try {
                fileChannel = fileInputStream.getChannel();
            } catch (Throwable th2) {
                th = th2;
                fileChannel = null;
            }
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
            fileChannel = null;
        }
        try {
            ParseContext parseContext = new ParseContext(fileChannel.map(FileChannel.MapMode.READ_ONLY, 0L, fileChannel.size()));
            if (fileChannel != null) {
                fileChannel.close();
            }
            fileInputStream.close();
            return parseContext;
        } catch (Throwable th4) {
            th = th4;
            if (fileChannel != null) {
                fileChannel.close();
            }
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            if (th instanceof RuntimeException) { throw (RuntimeException) th; } if (th instanceof Error) { throw (Error) th; } throw new RuntimeException(th);
        }
    }

    public ByteBuffer getBuffer() {
        return this.buffer;
    }

    public int getIdSize() {
        return this.idSize;
    }

    public String readString(int stringPosition) {
        Preconditions.checkArgument(stringPosition >= 0);
        int i = this.duplicate.getInt(stringPosition);
        int i2 = this.idSize;
        byte[] bArr = new byte[i - i2];
        this.duplicate.position(stringPosition + 4 + i2);
        this.duplicate.get(bArr);
        return new String(bArr, Charset.defaultCharset());
    }

    public int getStringLength(int stringPosition) {
        return this.buffer.getInt(stringPosition) - this.idSize;
    }

    public int getStringBytesPos(int stringPosition) {
        return stringPosition + 4 + this.idSize;
    }

    public int getTypeSize(int type) {
        int i = this.typeSizes[type];
        Preconditions.checkState(i > 0);
        return i;
    }

    public boolean isRootTag(int tag) {
        return this.rootTagSizes.containsKey(tag);
    }

    public int getRootTagSize(int rootTag) {
        return this.rootTagSizes.get(rootTag);
    }

    public void skipBytes(int numBytes) {
        Preconditions.checkArgument(numBytes >= 0);
        int position = this.buffer.position() + numBytes;
        if (position > this.buffer.limit()) {
            throw new BufferUnderflowException();
        }
        this.buffer.position(position);
    }

    public int readId() {
        int i = this.idSize;
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    return this.buffer.getInt();
                }
                throw new IllegalStateException();
            }
            return this.buffer.getShort();
        }
        return this.buffer.get();
    }

    public int readId(int position) {
        int i = this.idSize;
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    return this.buffer.getInt(position);
                }
                throw new IllegalStateException();
            }
            return this.buffer.getShort(position);
        }
        return this.buffer.get(position);
    }

    public byte readByte(int position) {
        return this.buffer.get(position);
    }

    public int readInt(int position) {
        return this.buffer.getInt(position);
    }

    public boolean isObjectType(int type) {
        return type == 2;
    }
}
