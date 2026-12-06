package com.google.android.music.download.stream2;

import com.google.android.music.log.Log;
import com.google.common.io.Closeables;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.AbstractHttpEntity;

/* loaded from: classes2.dex */
public class InputStreamEntity extends AbstractHttpEntity {
    private boolean mConsumed = false;
    private final String mDebugPrefix;
    private InputStream mReadStream;

    public InputStreamEntity(String debugprefix, InputStream is) {
        this.mDebugPrefix = debugprefix;
        this.mReadStream = is;
    }

    public void writeTo(OutputStream outstream) throws IOException {
        try {
            outstream.flush();
            byte[] bArr = new byte[2048];
            long j = 0;
            while (true) {
                int read = this.mReadStream.read(bArr);
                if (read >= 0) {
                    outstream.write(bArr, 0, read);
                    j += read;
                } else {
                    outstream.flush();
                    String str = this.mDebugPrefix;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 39);
                    sb.append("Finished writeTo(");
                    sb.append(str);
                    sb.append(") ");
                    sb.append(j);
                    Log.i("InputStreamEntity", sb.toString());
                    this.mConsumed = true;
                    Closeables.close(this.mReadStream, false);
                    return;
                }
            }
        } catch (Throwable th) {
            Closeables.close(this.mReadStream, true);
            throw th;
        }
    }

    public void consumeContent() {
        throw new UnsupportedOperationException();
    }

    public InputStream getContent() {
        return this.mReadStream;
    }

    public boolean isRepeatable() {
        return false;
    }

    public boolean isStreaming() {
        return !this.mConsumed;
    }

    public long getContentLength() {
        return -1L;
    }
}
