package com.google.android.music.playback2;

import com.google.android.music.download.TrackDownloadProgress;

/* loaded from: classes2.dex */
public interface ChangeNotifier {
    void notifyArtLoaded();

    void notifyBufferingProgress(TrackDownloadProgress progress);

    void notifyRadioStart(boolean success);

    void notifyRatingChanged();

    void notifyRepeatModeChanged();

    void notifyShuffleModeChanged();

    void notifySkipsDisabled();

    void notifyTrackChanged();
}
