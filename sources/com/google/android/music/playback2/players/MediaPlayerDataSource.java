package com.google.android.music.playback2.players;

import android.content.Context;
import android.media.MediaDataSource;
import com.google.android.music.Factory;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.stream2.StreamingContent;
import com.google.android.music.download.stream2.TailInputStream;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.players.MediaPlayerController;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.FeedbackBucketType;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.SilentFeedbackType;
import com.google.common.io.Closeables;
import java.io.IOException;

/* loaded from: classes2.dex */
public class MediaPlayerDataSource extends MediaDataSource {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private Context mContext;
    private StreamingContent mStreamingContent;
    private TailInputStream mTailInputStream;
    private String mTrackTitle;
    private long mNextExpectedPosition = 0;
    private LoggableHandler mHandler = new LoggableHandler("MediaPlayerDataSource", 5);
    private long mLastReturnedDataSize = -1;

    public MediaPlayerDataSource(Context context, StreamingContent streamingContent) {
        this.mStreamingContent = streamingContent;
        this.mContext = context;
        this.mTrackTitle = streamingContent.getDownloadRequest().getTrackTitle();
        String valueOf = String.valueOf(this.mTrackTitle);
        logi(valueOf.length() != 0 ? "MediaDataSource is created for track ".concat(valueOf) : new String("MediaDataSource is created for track "));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        String valueOf = String.valueOf(this.mTrackTitle);
        logi(valueOf.length() != 0 ? "MediaDataSource close is called for track ".concat(valueOf) : new String("MediaDataSource close is called for track "));
        Closeables.close(this.mTailInputStream, false);
        this.mHandler.quitSafely();
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if ("audio/mp4".equalsIgnoreCase(this.mStreamingContent.getContentType())) {
            TrackDownloadProgress downloadProgress = this.mStreamingContent.getDownloadProgress();
            if (downloadProgress == null) {
                Log.e("MediaPlayerDataSource", "DownloadProgress is null. -1 is returned in getSize call.");
                return -1L;
            } else if (!downloadProgress.isDownloadByteLengthEstimated() || ConfigUtils.useEstimatedFileSizeForAAC()) {
                this.mLastReturnedDataSize = downloadProgress.getDownloadByteLength();
                return downloadProgress.getDownloadByteLength();
            }
        }
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long position, byte[] buffer, int offset, int size) throws IOException {
        if (this.mTailInputStream == null || this.mNextExpectedPosition != position) {
            Closeables.close(this.mTailInputStream, true);
            this.mNextExpectedPosition = position;
            Context context = this.mContext;
            StreamingContent streamingContent = this.mStreamingContent;
            this.mTailInputStream = new TailInputStream(context, streamingContent, streamingContent.getStartReadPoint() + position);
            logi(String.format("Creating new TailInputStream with position =%s for track =%s ", Long.valueOf(position), this.mTrackTitle));
        }
        int read = this.mTailInputStream.read(buffer, offset, size);
        this.mNextExpectedPosition += size;
        if (read <= 0) {
            long j = this.mLastReturnedDataSize;
            if (j != -1 && position > j) {
                if (position / 2 > j) {
                    Factory.getSilentFeedbackHandler(this.mContext).reportError(SilentFeedbackType.LARGE_OUT_OF_BOUND_MEDIA_DATA_READ, FeedbackBucketType.OTHER_REPORT);
                } else {
                    Factory.getSilentFeedbackHandler(this.mContext).reportError(SilentFeedbackType.OUT_OF_BOUND_MEDIA_DATA_READ, FeedbackBucketType.OTHER_REPORT);
                }
            }
        }
        return read;
    }

    private void logi(String msg) {
        if (LOGV) {
            Log.i("MediaPlayerDataSource", msg);
        }
    }

    public void prepareAsync(final MediaPlayerWrapper player, final MediaPlayerController.OnDataSourceError callback) {
        final long id = player.getId();
        this.mHandler.post(new Runnable() { // from class: com.google.android.music.playback2.players.MediaPlayerDataSource.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MediaPlayerDataSource.this.mStreamingContent.initialize();
                    if (MediaPlayerDataSource.this.mStreamingContent.getContentType() != null) {
                        try {
                            if (id == player.getId()) {
                                player.prepareAsync();
                            }
                        } catch (Exception e) {
                            if (id == player.getId()) {
                                callback.onError(e);
                            }
                        }
                    }
                } catch (InterruptedException e2) {
                    Log.e("MediaPlayerDataSource", "InterruptedException : ", e2);
                }
            }
        });
    }
}
