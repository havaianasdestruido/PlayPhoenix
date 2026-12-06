package com.google.android.music.download;

import com.google.android.music.mix.WoodstockManager;

/* loaded from: classes.dex */
public interface TrackDownloadQueueManager extends DownloadQueueManager<TrackDownloadRequest> {
    void setWoodstockManager(WoodstockManager woodstockManager);
}
