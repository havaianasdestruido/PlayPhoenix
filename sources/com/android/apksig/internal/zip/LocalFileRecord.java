package com.android.apksig.internal.zip;

import com.android.apksig.internal.util.ByteBufferSink;
import com.android.apksig.util.DataSink;
import com.android.apksig.util.DataSource;
import com.android.apksig.zip.ZipFormatException;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public class LocalFileRecord {
    private static final ByteBuffer EMPTY_BYTE_BUFFER = ByteBuffer.allocate(0);
    private final boolean mDataCompressed;
    private final long mDataSize;
    private final int mDataStartOffset;
    private final ByteBuffer mExtra;
    private final String mName;
    private final int mNameSizeBytes;
    private final long mSize;
    private final long mStartOffsetInArchive;
    private final long mUncompressedDataSize;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class InflateSinkAdapter implements DataSink, Closeable {
        private boolean mClosed;
        private final DataSink mDelegate;
        private Inflater mInflater;
        private byte[] mInputBuffer;
        private byte[] mOutputBuffer;
        private long mOutputByteCount;

        private InflateSinkAdapter(DataSink dataSink) {
            this.mInflater = new Inflater(true);
            this.mDelegate = dataSink;
        }

        private void checkNotClosed() {
            if (this.mClosed) {
                throw new IllegalStateException("Closed");
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.mClosed = true;
            this.mInputBuffer = null;
            this.mOutputBuffer = null;
            Inflater inflater = this.mInflater;
            if (inflater != null) {
                inflater.end();
                this.mInflater = null;
            }
        }

        @Override // com.android.apksig.util.DataSink
        public void consume(ByteBuffer byteBuffer) {
            checkNotClosed();
            if (byteBuffer.hasArray()) {
                consume(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
                byteBuffer.position(byteBuffer.limit());
                return;
            }
            if (this.mInputBuffer == null) {
                this.mInputBuffer = new byte[65536];
            }
            while (byteBuffer.hasRemaining()) {
                int min = Math.min(byteBuffer.remaining(), this.mInputBuffer.length);
                byteBuffer.get(this.mInputBuffer, 0, min);
                consume(this.mInputBuffer, 0, min);
            }
        }

        @Override // com.android.apksig.util.DataSink
        public void consume(byte[] bArr, int i, int i2) {
            checkNotClosed();
            this.mInflater.setInput(bArr, i, i2);
            if (this.mOutputBuffer == null) {
                this.mOutputBuffer = new byte[65536];
            }
            while (!this.mInflater.finished()) {
                try {
                    int inflate = this.mInflater.inflate(this.mOutputBuffer);
                    if (inflate == 0) {
                        return;
                    }
                    this.mDelegate.consume(this.mOutputBuffer, 0, inflate);
                    this.mOutputByteCount += inflate;
                } catch (DataFormatException e) {
                    throw new IOException("Failed to inflate data", e);
                }
            }
        }

        public long getOutputByteCount() {
            return this.mOutputByteCount;
        }
    }

    private LocalFileRecord(String str, int i, ByteBuffer byteBuffer, long j, long j2, int i2, long j3, boolean z, long j4) {
        this.mName = str;
        this.mNameSizeBytes = i;
        this.mExtra = byteBuffer;
        this.mStartOffsetInArchive = j;
        this.mSize = j2;
        this.mDataStartOffset = i2;
        this.mDataSize = j3;
        this.mDataCompressed = z;
        this.mUncompressedDataSize = j4;
    }

    private static LocalFileRecord getRecord(DataSource dataSource, CentralDirectoryRecord centralDirectoryRecord, long j, boolean z, boolean z2) {
        DataSource dataSource2;
        ByteBuffer byteBuffer;
        long j2;
        String name = centralDirectoryRecord.getName();
        int nameSizeBytes = centralDirectoryRecord.getNameSizeBytes();
        int i = nameSizeBytes + 30;
        long localFileHeaderOffset = centralDirectoryRecord.getLocalFileHeaderOffset();
        long j3 = i + localFileHeaderOffset;
        if (j3 <= j) {
            try {
                ByteBuffer byteBuffer2 = dataSource.getByteBuffer(localFileHeaderOffset, i);
                byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
                int i2 = byteBuffer2.getInt();
                if (i2 != 67324752) {
                    String hexString = Long.toHexString(i2 & 4294967295L);
                    throw new ZipFormatException(new StringBuilder(String.valueOf(name).length() + 56 + String.valueOf(hexString).length()).append("Not a Local File Header record for entry ").append(name).append(". Signature: 0x").append(hexString).toString());
                }
                int i3 = byteBuffer2.getShort(6) & 8;
                boolean z3 = i3 != 0;
                boolean z4 = (centralDirectoryRecord.getGpFlags() & 8) != 0;
                if (z3 == z4) {
                    long crc32 = centralDirectoryRecord.getCrc32();
                    long compressedSize = centralDirectoryRecord.getCompressedSize();
                    long uncompressedSize = centralDirectoryRecord.getUncompressedSize();
                    if (!z3) {
                        long unsignedInt32 = ZipUtils.getUnsignedInt32(byteBuffer2, 14);
                        if (unsignedInt32 != crc32) {
                            throw new ZipFormatException(new StringBuilder(String.valueOf(name).length() + 127).append("CRC-32 mismatch between Local File Header and Central Directory for entry ").append(name).append(". LFH: ").append(unsignedInt32).append(", CD: ").append(crc32).toString());
                        }
                        long unsignedInt322 = ZipUtils.getUnsignedInt32(byteBuffer2, 18);
                        if (unsignedInt322 != compressedSize) {
                            throw new ZipFormatException(new StringBuilder(String.valueOf(name).length() + 136).append("Compressed size mismatch between Local File Header and Central Directory for entry ").append(name).append(". LFH: ").append(unsignedInt322).append(", CD: ").append(compressedSize).toString());
                        }
                        long unsignedInt323 = ZipUtils.getUnsignedInt32(byteBuffer2, 22);
                        if (unsignedInt323 != uncompressedSize) {
                            throw new ZipFormatException(new StringBuilder(String.valueOf(name).length() + 138).append("Uncompressed size mismatch between Local File Header and Central Directory for entry ").append(name).append(". LFH: ").append(unsignedInt323).append(", CD: ").append(uncompressedSize).toString());
                        }
                    }
                    int unsignedInt16 = ZipUtils.getUnsignedInt16(byteBuffer2, 26);
                    if (unsignedInt16 <= nameSizeBytes) {
                        String name2 = CentralDirectoryRecord.getName(byteBuffer2, 30, unsignedInt16);
                        if (!name.equals(name2)) {
                            throw new ZipFormatException(new StringBuilder(String.valueOf(name2).length() + 78 + String.valueOf(name).length()).append("Name mismatch between Local File Header and Central Directory. LFH: \"").append(name2).append("\", CD: \"").append(name).append("\"").toString());
                        }
                        int unsignedInt162 = ZipUtils.getUnsignedInt16(byteBuffer2, 28);
                        long j4 = localFileHeaderOffset + 30 + unsignedInt16;
                        long j5 = unsignedInt162 + j4;
                        boolean z5 = centralDirectoryRecord.getCompressionMethod() != 0;
                        long j6 = z5 ? compressedSize : uncompressedSize;
                        long j7 = j5 + j6;
                        if (j7 <= j) {
                            ByteBuffer byteBuffer3 = EMPTY_BYTE_BUFFER;
                            if (!z || unsignedInt162 <= 0) {
                                dataSource2 = dataSource;
                                byteBuffer = byteBuffer3;
                            } else {
                                dataSource2 = dataSource;
                                byteBuffer = dataSource2.getByteBuffer(j4, unsignedInt162);
                            }
                            if (!z2 || i3 == 0) {
                                j2 = uncompressedSize;
                            } else {
                                long j8 = 12 + j7;
                                j2 = uncompressedSize;
                                if (j8 > j) {
                                    throw new ZipFormatException(new StringBuilder(String.valueOf(name).length() + 126).append("Data Descriptor of ").append(name).append(" overlaps with Central Directory. Data Descriptor end: ").append(j7).append(", CD start: ").append(j).toString());
                                }
                                ByteBuffer byteBuffer4 = dataSource2.getByteBuffer(j7, 4);
                                byteBuffer4.order(ByteOrder.LITTLE_ENDIAN);
                                if (byteBuffer4.getInt() == 134695760) {
                                    j8 += 4;
                                    if (j8 > j) {
                                        throw new ZipFormatException(new StringBuilder(String.valueOf(name).length() + 126).append("Data Descriptor of ").append(name).append(" overlaps with Central Directory. Data Descriptor end: ").append(j7).append(", CD start: ").append(j).toString());
                                    }
                                }
                                j7 = j8;
                            }
                            return new LocalFileRecord(name, nameSizeBytes, byteBuffer, localFileHeaderOffset, j7 - localFileHeaderOffset, unsignedInt16 + 30 + unsignedInt162, j6, z5, j2);
                        }
                        throw new ZipFormatException(new StringBuilder(String.valueOf(name).length() + 164).append("Local File Header data of ").append(name).append(" overlaps with Central Directory. LFH data start: ").append(j5).append(", LFH data end: ").append(j7).append(", CD start: ").append(j).toString());
                    }
                    throw new ZipFormatException(new StringBuilder(String.valueOf(name).length() + 118).append("Name mismatch between Local File Header and Central Directory for entry").append(name).append(". LFH: ").append(unsignedInt16).append(" bytes, CD: ").append(nameSizeBytes).append(" bytes").toString());
                }
                throw new ZipFormatException(new StringBuilder(String.valueOf(name).length() + 115).append("Data Descriptor presence mismatch between Local File Header and Central Directory for entry ").append(name).append(". LFH: ").append(z3).append(", CD: ").append(z4).toString());
            } catch (IOException e) {
                String valueOf = String.valueOf(name);
                throw new IOException(valueOf.length() != 0 ? "Failed to read Local File Header of ".concat(valueOf) : new String("Failed to read Local File Header of "), e);
            }
        }
        throw new ZipFormatException(new StringBuilder(String.valueOf(name).length() + 126).append("Local File Header of ").append(name).append(" extends beyond start of Central Directory. LFH end: ").append(j3).append(", CD start: ").append(j).toString());
    }

    public static byte[] getUncompressedData(DataSource dataSource, CentralDirectoryRecord centralDirectoryRecord, long j) {
        if (centralDirectoryRecord.getUncompressedSize() <= 2147483647L) {
            byte[] bArr = new byte[(int) centralDirectoryRecord.getUncompressedSize()];
            outputUncompressedData(dataSource, centralDirectoryRecord, j, new ByteBufferSink(ByteBuffer.wrap(bArr)));
            return bArr;
        }
        String name = centralDirectoryRecord.getName();
        throw new IOException(new StringBuilder(String.valueOf(name).length() + 32).append(name).append(" too large: ").append(centralDirectoryRecord.getUncompressedSize()).toString());
    }

    public static void outputUncompressedData(DataSource dataSource, CentralDirectoryRecord centralDirectoryRecord, long j, DataSink dataSink) {
        getRecord(dataSource, centralDirectoryRecord, j, false, false).outputUncompressedData(dataSource, dataSink);
    }

    public void outputUncompressedData(DataSource dataSource, DataSink dataSink) {
        long j = this.mStartOffsetInArchive + this.mDataStartOffset;
        try {
            if (!this.mDataCompressed) {
                dataSource.feed(j, this.mDataSize, dataSink);
                return;
            }
            try {
                InflateSinkAdapter inflateSinkAdapter = new InflateSinkAdapter(dataSink);
                dataSource.feed(j, this.mDataSize, inflateSinkAdapter);
                long outputByteCount = inflateSinkAdapter.getOutputByteCount();
                if (outputByteCount == this.mUncompressedDataSize) {
                    inflateSinkAdapter.close();
                } else {
                    String str = this.mName;
                    throw new ZipFormatException(new StringBuilder(String.valueOf(str).length() + 114).append("Unexpected size of uncompressed data of ").append(str).append(". Expected: ").append(this.mUncompressedDataSize).append(" bytes, actual: ").append(outputByteCount).append(" bytes").toString());
                }
            } catch (IOException e) {
                if (!(e.getCause() instanceof DataFormatException)) {
                    throw e;
                }
                String str2 = this.mName;
                throw new ZipFormatException(new StringBuilder(String.valueOf(str2).length() + 24).append("Data of entry ").append(str2).append(" malformed").toString(), e);
            }
        } catch (IOException e2) {
            String str3 = this.mDataCompressed ? "compressed" : "uncompressed";
            String str4 = this.mName;
            throw new IOException(new StringBuilder(String.valueOf(str3).length() + 30 + String.valueOf(str4).length()).append("Failed to read data of ").append(str3).append(" entry ").append(str4).toString(), e2);
        }
    }
}
