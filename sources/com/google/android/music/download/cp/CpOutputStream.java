package com.google.android.music.download.cp;

import com.google.android.music.io.ChunkedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public class CpOutputStream implements ChunkedOutputStream {
    private final byte[] mBuffer;
    private final Cipher mCipher;
    private final byte[] mIvBuffer;
    private final SecretKeySpec mSecretKeySpec;
    private final OutputStream mSink;
    private boolean mWroteShortBlock;

    public CpOutputStream(OutputStream sink, byte[] secretKey) throws IOException {
        if (secretKey.length != 16) {
            throw new IllegalArgumentException("secretKey length must be 16");
        }
        this.mSink = sink;
        this.mCipher = CpUtils.getCipher();
        this.mSecretKeySpec = new SecretKeySpec(secretKey, "AES");
        this.mBuffer = new byte[1024];
        this.mIvBuffer = new byte[16];
        CpUtils.getRandom().nextBytes(this.mIvBuffer);
        CpUtils.writeMagicNumber(sink);
    }

    @Override // com.google.android.music.io.ChunkedOutputStream
    public int getChunkSize() {
        return 1008;
    }

    @Override // com.google.android.music.io.ChunkedOutputStream
    public void close() throws IOException {
        this.mSink.close();
    }

    @Override // com.google.android.music.io.ChunkedOutputStream
    public void flush() throws IOException {
        this.mSink.flush();
    }

    @Override // com.google.android.music.io.ChunkedOutputStream
    public void write(byte[] buffer, int offset, int length) throws IOException {
        if (this.mWroteShortBlock) {
            throw new IllegalStateException("Already wrote short block.");
        }
        if (length <= 0 || length > getChunkSize()) {
            StringBuilder sb = new StringBuilder(56);
            sb.append("length out of range 0 < length <= chunkSize: ");
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        try {
            this.mCipher.init(1, this.mSecretKeySpec, new IvParameterSpec(this.mIvBuffer));
            System.arraycopy(this.mIvBuffer, 0, this.mBuffer, 0, this.mIvBuffer.length);
            if (this.mCipher.doFinal(buffer, offset, length, this.mBuffer, 16) != length) {
                throw new IOException("Bad update length");
            }
            this.mSink.write(this.mBuffer, 0, length + 16);
            this.mWroteShortBlock = length < getChunkSize();
            updateIv();
        } catch (Exception e) {
            throw new IOException("Problem with cipher", e);
        }
    }

    private void updateIv() {
        for (int i = 0; i < 16; i++) {
            byte[] bArr = this.mIvBuffer;
            byte b = (byte) (bArr[i] + 1);
            bArr[i] = b;
            if (b != 0) {
                return;
            }
        }
    }
}
