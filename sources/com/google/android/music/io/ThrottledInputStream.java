package com.google.android.music.io;

import android.os.SystemClock;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;

/* loaded from: classes2.dex */
public class ThrottledInputStream extends FilterInputStream {
    private long mFirstThrottledReadTime;
    private final double mMaxRateBytesPerMillisecond;
    private long mTotalBytesRead;
    private final long mUnthrottledBytesRequested;

    public ThrottledInputStream(InputStream inputStream, int maxKbps, long unthrottledBytes) {
        super(inputStream);
        double d = maxKbps;
        Double.isNaN(d);
        this.mMaxRateBytesPerMillisecond = d / 8.0d;
        this.mUnthrottledBytesRequested = unthrottledBytes;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read != -1) {
            this.mTotalBytesRead++;
            delayIfNeeded();
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] b, int offset, int length) throws IOException {
        boolean z = false;
        if (length == 0) {
            return 0;
        }
        if (length < 0) {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Length cannot be negative: ");
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = length - i;
            int read = super.read(b, offset + i, i2);
            if (read == 0) {
                StringBuilder sb2 = new StringBuilder(65);
                sb2.append("InputStream.read() returned zero when asked for ");
                sb2.append(i2);
                sb2.append(" bytes");
                throw new RuntimeException(sb2.toString());
            } else if (read < 0) {
                z = true;
                break;
            } else {
                i += read;
            }
        }
        this.mTotalBytesRead += i;
        if (z) {
            if (i == 0) {
                return -1;
            }
            return i;
        }
        delayIfNeeded();
        return i;
    }

    private void delayIfNeeded() throws InterruptedIOException {
        if (this.mTotalBytesRead <= this.mUnthrottledBytesRequested) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.mFirstThrottledReadTime == 0) {
            this.mFirstThrottledReadTime = uptimeMillis;
        }
        double d = this.mTotalBytesRead - this.mUnthrottledBytesRequested;
        double d2 = this.mMaxRateBytesPerMillisecond;
        Double.isNaN(d);
        double d3 = d / d2;
        double d4 = this.mFirstThrottledReadTime;
        Double.isNaN(d4);
        long round = Math.round(d4 + d3) - uptimeMillis;
        if (round >= 10) {
            try {
                Thread.sleep(round <= 1000 ? round : 1000L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("Interrupted while throttling");
            }
        }
    }
}
