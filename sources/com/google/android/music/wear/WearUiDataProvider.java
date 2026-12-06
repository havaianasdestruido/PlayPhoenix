package com.google.android.music.wear;

import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public interface WearUiDataProvider {

    /* loaded from: classes2.dex */
    public enum PlaybackMode {
        COLLECTION,
        PLAY_ALL
    }

    List<WearMediaList> getEligibleMediaLists();

    Set<String> getOptInNodesForSideloadedMediaList(WearMediaList list);

    Set<String> getOptOutNodesForMediaList(WearMediaList list);

    int getSupportedTrackCount(WearMediaList mediaList, Set<Integer> supportedFileTypes);

    WearTrack getTrackById(long musicId);

    List<WearTrack> getTracks(WearMediaList mediaList);

    boolean isNautilusStatusStale();

    boolean isWearSyncEnabled();

    void setSyncToWearEnabledForList(String nodeId, WearMediaList list, boolean sync);
}
