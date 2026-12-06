package com.google.android.music.playback2.players;

import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import com.google.android.music.download.stream2.StreamingContent;
import com.google.android.music.download.stream2.TailInputStream;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class ExoPlayerDataSource implements DataSource {
    private long mBytesRead;
    private InputStream mInputStream;
    private final StreamingContent mStreamingContent;

    public ExoPlayerDataSource(StreamingContent streamingContent) {
        this.mStreamingContent = streamingContent;
    }

    @Override // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec) {
        this.mBytesRead = 0L;
        this.mInputStream = new TailInputStream(this.mStreamingContent.getContext(), this.mStreamingContent, dataSpec.position);
        return dataSpec.length;
    }

    @Override // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] buffer, int offset, int readLength) throws IOException {
        Preconditions.checkNotNull(this.mInputStream, "ExoPlayer didn't open the data source");
        int read = this.mInputStream.read(buffer, offset, readLength);
        if (read == -1) {
            return -1;
        }
        this.mBytesRead += read;
        return read;
    }

    @Override // com.google.android.exoplayer.upstream.DataSource
    public void close() throws IOException {
        InputStream inputStream = this.mInputStream;
        if (inputStream != null) {
            inputStream.close();
            this.mInputStream = null;
        }
    }
}
