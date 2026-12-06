package com.google.android.music.wear;

import android.os.ParcelFileDescriptor;
import com.google.android.music.wear.WearUiDataProvider;
import java.io.InputStream;

/* loaded from: classes2.dex */
public interface WearMusicDataProvider extends WearSyncAvailability, WearUiDataProvider {
    ParcelFileDescriptor getArtworkFile(long artworkId);

    InputStream getDecryptedInputStream(long trackId);

    boolean isTrackEligibleForSync(long trackId);

    void logPlayEvent(long trackId, WearUiDataProvider.PlaybackMode playbackMode, WearMediaList mediaList, boolean isExplicit, long eventTimeMs);

    void markSongPlayed(long trackId, WearUiDataProvider.PlaybackMode playbackMode, WearMediaList mediaList, long eventTimeMs, long playbackDurationMs, long trackDurationMs);

    void updateTrackRating(long trackId, int rating, long ratingTimestampUs);
}
