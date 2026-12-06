package com.google.android.music.download.artwork;

/* loaded from: classes.dex */
public interface ArtMonitor {

    /* loaded from: classes.dex */
    public interface ArtChangeListener {
        void onArtChanged(String remoteLocation, int fulfilledSize);

        void onError(String remoteLocation, int fulfilledSize);
    }

    void registerArtChangeListener(String remoteLocation, ArtChangeListener listener);

    void startMonitoring();

    void stopMonitoring();

    void unregisterArtChangeListener(String remoteLocation, ArtChangeListener listener);
}
