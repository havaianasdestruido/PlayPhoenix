package com.google.android.music.download;

import android.content.Context;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.artwork.ArtDownloadProgress;
import com.google.android.music.download.artwork.ArtDownloadRequest;
import com.google.android.music.download.artwork.ArtOwner;
import com.google.android.music.download.cache.InternalCacheManager;
import com.google.android.music.net.NetworkBandwidthMonitor;
import com.google.android.music.net.NetworkConnectivityManager;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.net.NetworkPolicyMonitor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ArtDownloadQueueManager extends ParallelDownloadQueueManager<ArtDownloadRequest, ArtDownloadTask> {
    public ArtDownloadQueueManager(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, NetworkBandwidthMonitor networkBandwidthMonitor, NetworkPolicyMonitor networkPolicyMonitor, NetworkConnectivityManager networkConnectivityManager, InternalCacheManager<ArtDownloadRequest, ArtDownloadProgress> cacheManager) {
        super(context, networkConnectivityMonitor, networkBandwidthMonitor, networkPolicyMonitor, 5, 5, networkConnectivityManager, cacheManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.BaseDownloadQueueManager
    public ArtDownloadTask createDownloadTask(ArtDownloadRequest request, IDownloadProgressListener progressListener, InternalCacheManager cacheManager, int taskNumber) {
        return new ArtDownloadTask(getContext(), request, progressListener, getNetworkConnectivityMonitor(), getNetworkBandwidthMonitor(), getNetworkPolicyMonitor(), cacheManager, taskNumber);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.BaseDownloadQueueManager
    public DownloadRequest.Owner getOwnerFromInt(int ownerOrdinal) {
        return ArtOwner.values()[ownerOrdinal];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.BaseDownloadQueueManager
    public DownloadProgress createDownloadProgress(ArtDownloadRequest request, DownloadState state) {
        return new ArtDownloadProgress(request, state, request.getBucketedSize(), request.getBucketedSize());
    }
}
