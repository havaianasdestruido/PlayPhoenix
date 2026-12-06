package com.google.android.music.download;

import android.content.Context;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.cache.InternalCacheManager;
import com.google.android.music.mix.WoodstockManager;
import com.google.android.music.net.NetworkBandwidthMonitor;
import com.google.android.music.net.NetworkConnectivityManager;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.net.NetworkPolicyMonitor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class TrackDownloadQueueManagerImpl extends SerialDownloadQueueManager<TrackDownloadRequest, TrackDownloadTask> implements TrackDownloadQueueManager {
    private WoodstockManager mWoodstockManager;

    public TrackDownloadQueueManagerImpl(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, NetworkBandwidthMonitor networkBandwidthMonitor, NetworkPolicyMonitor networkPolicyMonitor, NetworkConnectivityManager networkConnectivityManager, InternalCacheManager<TrackDownloadRequest, TrackDownloadProgress> cacheManager) {
        super(context, networkConnectivityMonitor, networkBandwidthMonitor, networkPolicyMonitor, networkConnectivityManager, cacheManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.BaseDownloadQueueManager
    public TrackDownloadTask createDownloadTask(TrackDownloadRequest request, IDownloadProgressListener progressListener, InternalCacheManager cacheManager, int taskNumber) {
        return new TrackDownloadTask(getContext(), request, progressListener, getMusicPreferences(), getHttpClient(), getNetworkConnectivityMonitor(), getNetworkBandwidthMonitor(), getNetworkPolicyMonitor(), cacheManager, this.mWoodstockManager, taskNumber);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.BaseDownloadQueueManager
    public DownloadRequest.Owner getOwnerFromInt(int ownerOrdinal) {
        return TrackOwner.values()[ownerOrdinal];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.BaseDownloadQueueManager
    public DownloadProgress createDownloadProgress(TrackDownloadRequest request, DownloadState state) {
        return new TrackDownloadProgress(request, state, request.getSeekMillis());
    }

    @Override // com.google.android.music.download.TrackDownloadQueueManager
    public void setWoodstockManager(WoodstockManager woodstockManager) {
        this.mWoodstockManager = woodstockManager;
    }
}
