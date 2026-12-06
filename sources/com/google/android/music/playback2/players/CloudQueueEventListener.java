package com.google.android.music.playback2.players;

import com.google.android.music.playback2.PlayQueueItem;

/* loaded from: classes2.dex */
public interface CloudQueueEventListener {
    void notifyCanSkip(boolean areSkipsAvailable);

    void notifyClearReconnectStateAndClearRouteInfo();

    void notifyDifferentAccountPrompt(String routeFriendlyName);

    void notifyIntentionToReconnect(String routeId, String sessionId, String routeName);

    void notifyMediaRouteDisconnected(String routeId);

    void notifySameAccountPrompt(String routeFriendlyName);

    void onAdditionalSenderConnected(String itemId, String routeId, String sessionId, String routeName);

    PlayQueueItem onCloudQueueTrackChanged(String itemId);

    void onFirstSenderConnected(String routeId, String sessionId, String routeName);

    void onQueueVersionChanged(long newVersion);

    void onSessionCompleted(long remotePlaybackPositionMillis, boolean wasWoodstockMode);

    void onVolumeChanged(int newVolume);
}
