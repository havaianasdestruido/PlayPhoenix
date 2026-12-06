package com.google.android.music.ui.ads;

import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
class ContentTargetingInfoProvider {
    private Set<Listener> mListeners = new HashSet();
    private PlaybackClientInterface mPlaybackClient;

    /* loaded from: classes2.dex */
    public interface Listener {
        void onInfoAvailable();
    }

    /* loaded from: classes2.dex */
    public static abstract class StationAndCategoryInfo {
        public abstract String getContentCategory();

        public abstract String getStationId();

        public static StationAndCategoryInfo create(String stationId, String contentCategory) {
            return new AutoValue_ContentTargetingInfoProvider_StationAndCategoryInfo(stationId, contentCategory);
        }
    }

    public ContentTargetingInfoProvider(PlaybackClientInterface playbackClient) {
        this.mPlaybackClient = playbackClient;
    }

    public void initAsync() {
        for (Listener listener : this.mListeners) {
            listener.onInfoAvailable();
        }
    }

    public StationAndCategoryInfo getStationAndCategoryInfo() {
        ContainerStartContext startContext = this.mPlaybackClient.getPlaybackState().getStartContext();
        if (startContext == null) {
            return null;
        }
        return StationAndCategoryInfo.create(startContext.getStationId(), startContext.getContentCategory());
    }

    public void addListener(Listener listener) {
        this.mListeners.add(listener);
    }

    public void removeListener(Listener listener) {
        this.mListeners.remove(listener);
    }
}
