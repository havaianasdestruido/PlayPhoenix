package com.google.android.music.playback2.client;

import com.google.android.music.download.TrackDownloadProgress;

/* loaded from: classes2.dex */
public interface BufferProgressListener {
    void onBufferingProgress(TrackDownloadProgress progress);

    void reset(boolean fullyBuffered, long trackDurationMs);
}
