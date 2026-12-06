package com.google.android.music.download.stream2;

import android.content.Context;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class TailInputStream extends InputStream {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private final Context mContext;
    private StreamingInput mInput;
    private volatile long mStartReadPoint;
    private final StreamingContent mStreamingContent;
    private long mTotalRead = 0;
    private final AtomicBoolean isClosed = new AtomicBoolean(false);

    public TailInputStream(Context context, StreamingContent streamingContent, long startRangeByte) {
        if (LOGV) {
            String valueOf = String.valueOf(streamingContent);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
            sb.append("New TailInputStream for: ");
            sb.append(valueOf);
            Log.i("TailInputStream", sb.toString());
        }
        this.mContext = context;
        this.mStreamingContent = streamingContent;
        this.mStartReadPoint = startRangeByte;
    }

    public String toString() {
        return this.mStreamingContent.toString();
    }

    @Override // java.io.InputStream
    public int read() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public int read(byte[] b, int offset, int length) throws IOException {
        if (this.isClosed.get()) {
            if (LOGV) {
                Log.i("TailInputStream", String.format("read(%s) ret=-1 since we were closed", this.mStreamingContent));
            }
            return -1;
        }
        try {
            this.mStreamingContent.waitForData(this.mStartReadPoint + this.mTotalRead + 1);
            if (this.isClosed.get()) {
                if (LOGV) {
                    Log.i("TailInputStream", String.format("read(%s) ret=-1 since we were closed", this.mStreamingContent));
                }
                return -1;
            }
            int readFromFile = readFromFile(b, offset, length);
            if (readFromFile < 0 && (readFromFile = readFromFile(b, offset, length)) < 0 && this.mStreamingContent.isFinished()) {
                if (LOGV) {
                    Log.i("TailInputStream", String.format("read(%s): %s; ret=-1", this.mStreamingContent, Long.valueOf(this.mTotalRead)));
                }
                return -1;
            }
            return readFromFile;
        } catch (InterruptedException e) {
            if (LOGV) {
                Log.w("TailInputStream", String.format("TailInputStream for: %s interrupted", this.mStreamingContent));
            }
            return -1;
        }
    }

    private int readFromFile(byte[] b, int offset, int length) throws IOException {
        if (this.mInput == null) {
            StreamingInput streamingInput = this.mStreamingContent.getStreamingInput(this.mStartReadPoint + this.mTotalRead);
            this.mInput = streamingInput;
            if (streamingInput == null) {
                if (LOGV) {
                    Log.i("TailInputStream", String.format("read(%s) ret=-1 since the file location doesn't exist", this.mStreamingContent));
                    return -1;
                }
                return -1;
            }
        }
        int read = this.mInput.read(b, offset, length);
        if (read > 0) {
            this.mTotalRead += read;
        } else {
            this.mInput.close();
            this.mInput = null;
        }
        return read;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        StreamingInput streamingInput = this.mInput;
        if (streamingInput != null) {
            streamingInput.close();
            this.mInput = null;
        }
        synchronized (this.isClosed) {
            this.isClosed.set(true);
            this.isClosed.notifyAll();
        }
    }
}
