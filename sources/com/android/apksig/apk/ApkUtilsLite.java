package com.android.apksig.apk;

import com.android.apksig.internal.util.Pair;
import com.android.apksig.internal.zip.ZipUtils;
import com.android.apksig.util.DataSource;
import com.android.apksig.zip.ZipFormatException;
import com.android.apksig.zip.ZipSections;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class ApkUtilsLite {

    /* loaded from: classes.dex */
    public class ApkSigningBlock {
        private final DataSource mContents;
        private final long mStartOffsetInApk;

        public ApkSigningBlock(long j, DataSource dataSource) {
            this.mStartOffsetInApk = j;
            this.mContents = dataSource;
        }

        public DataSource getContents() {
            return this.mContents;
        }

        public long getStartOffset() {
            return this.mStartOffsetInApk;
        }
    }

    public static byte[] computeSha256DigestBytes(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not found", e);
        }
    }

    public static ApkSigningBlock findApkSigningBlock(DataSource dataSource, ZipSections zipSections) {
        long zipCentralDirectoryOffset = zipSections.getZipCentralDirectoryOffset();
        long zipCentralDirectorySizeBytes = zipSections.getZipCentralDirectorySizeBytes() + zipCentralDirectoryOffset;
        long zipEndOfCentralDirectoryOffset = zipSections.getZipEndOfCentralDirectoryOffset();
        if (zipCentralDirectorySizeBytes == zipEndOfCentralDirectoryOffset) {
            if (zipCentralDirectoryOffset >= 32) {
                ByteBuffer byteBuffer = dataSource.getByteBuffer((-24) + zipCentralDirectoryOffset, 24);
                byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
                if (byteBuffer.getLong(8) == 2334950737559900225L && byteBuffer.getLong(16) == 3617552046287187010L) {
                    long j = byteBuffer.getLong(0);
                    if (j < byteBuffer.capacity() || j > 2147483639) {
                        throw new ApkSigningBlockNotFoundException(new StringBuilder(57).append("APK Signing Block size out of range: ").append(j).toString());
                    }
                    long j2 = (int) (8 + j);
                    long j3 = zipCentralDirectoryOffset - j2;
                    if (j3 >= 0) {
                        ByteBuffer byteBuffer2 = dataSource.getByteBuffer(j3, 8);
                        byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
                        long j4 = byteBuffer2.getLong(0);
                        if (j4 == j) {
                            return new ApkSigningBlock(j3, dataSource.slice(j3, j2));
                        }
                        throw new ApkSigningBlockNotFoundException(new StringBuilder(103).append("APK Signing Block sizes in header and footer do not match: ").append(j4).append(" vs ").append(j).toString());
                    }
                    throw new ApkSigningBlockNotFoundException(new StringBuilder(59).append("APK Signing Block offset out of range: ").append(j3).toString());
                }
                throw new ApkSigningBlockNotFoundException("No APK Signing Block before ZIP Central Directory");
            }
            throw new ApkSigningBlockNotFoundException(new StringBuilder(87).append("APK too small for APK Signing Block. ZIP Central Directory offset: ").append(zipCentralDirectoryOffset).toString());
        }
        throw new ApkSigningBlockNotFoundException(new StringBuilder(141).append("ZIP Central Directory is not immediately followed by End of Central Directory. CD end: ").append(zipCentralDirectorySizeBytes).append(", EoCD start: ").append(zipEndOfCentralDirectoryOffset).toString());
    }

    public static ZipSections findZipSections(DataSource dataSource) {
        Pair<ByteBuffer, Long> findZipEndOfCentralDirectoryRecord = ZipUtils.findZipEndOfCentralDirectoryRecord(dataSource);
        if (findZipEndOfCentralDirectoryRecord != null) {
            ByteBuffer first = findZipEndOfCentralDirectoryRecord.getFirst();
            long longValue = findZipEndOfCentralDirectoryRecord.getSecond().longValue();
            first.order(ByteOrder.LITTLE_ENDIAN);
            long zipEocdCentralDirectoryOffset = ZipUtils.getZipEocdCentralDirectoryOffset(first);
            if (zipEocdCentralDirectoryOffset <= longValue) {
                long zipEocdCentralDirectorySizeBytes = ZipUtils.getZipEocdCentralDirectorySizeBytes(first);
                long j = zipEocdCentralDirectoryOffset + zipEocdCentralDirectorySizeBytes;
                if (j <= longValue) {
                    return new ZipSections(zipEocdCentralDirectoryOffset, zipEocdCentralDirectorySizeBytes, ZipUtils.getZipEocdCentralDirectoryTotalRecordCount(first), longValue, first);
                }
                throw new ZipFormatException(new StringBuilder(124).append("ZIP Central Directory overlaps with End of Central Directory. CD end: ").append(j).append(", EoCD start: ").append(longValue).toString());
            }
            throw new ZipFormatException(new StringBuilder(128).append("ZIP Central Directory start offset out of range: ").append(zipEocdCentralDirectoryOffset).append(". ZIP End of Central Directory offset: ").append(longValue).toString());
        }
        throw new ZipFormatException("ZIP End of Central Directory record not found");
    }
}
