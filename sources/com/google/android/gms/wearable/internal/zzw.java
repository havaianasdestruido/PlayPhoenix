package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.ChannelIOException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class zzw extends InputStream {
    private volatile zzr dA;
    private final InputStream dz;

    public zzw(InputStream inputStream) {
        this.dz = (InputStream) com.google.android.gms.common.internal.zzac.zzC(inputStream);
    }

    private int zzzM(int i) throws ChannelIOException {
        zzr zzrVar;
        if (i != -1 || (zzrVar = this.dA) == null) {
            return i;
        }
        throw new ChannelIOException("Channel closed unexpectedly before stream was finished", zzrVar.ds, zzrVar.dt);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.dz.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.dz.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.dz.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.dz.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return zzzM(this.dz.read());
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return zzzM(this.dz.read(bArr));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return zzzM(this.dz.read(bArr, i, i2));
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.dz.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        return this.dz.skip(j);
    }

    void zza(zzr zzrVar) {
        this.dA = (zzr) com.google.android.gms.common.internal.zzac.zzC(zzrVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzad zzacj() {
        return new zzad() { // from class: com.google.android.gms.wearable.internal.zzw.1
            @Override // com.google.android.gms.wearable.internal.zzad
            public void zzb(zzr zzrVar) {
                zzw.this.zza(zzrVar);
            }
        };
    }
}
