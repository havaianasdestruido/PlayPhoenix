package com.google.android.music.download.stream2;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DownloadProgress;
import com.google.android.music.download.DownloadState;
import com.google.android.music.download.DownloadUtils;
import com.google.android.music.download.IDownloadProgressListener;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.TrackDownloadQueueManager;
import com.google.android.music.download.TrackDownloadRequest;
import com.google.android.music.download.TrackOwner;
import com.google.android.music.download.cache.FileLocation;
import com.google.android.music.download.cache.FilteredFileDeleter;
import com.google.android.music.download.cache.OutOfSpaceException;
import com.google.android.music.download.cache.TrackCacheManager;
import com.google.android.music.log.Log;
import com.google.android.music.mix.WoodstockManager;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.playback2.ChangeNotifier;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public class StreamingClient {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private TrackCacheManager mCacheManager;
    private final ChangeNotifier mChangeNotifier;
    private final Context mContext;
    private final TrackDownloadQueueManager mDownloadQueueManager;
    private final MusicPreferences mMusicPreferences;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private final StreamingClientState mStreamingClientState;
    private volatile StreamingHttpServer mStreamingHttpServer;
    private final WoodstockManager mWoodstockManager;
    private final FilteredFileDeleter mDeleteFilter = new FilteredFileDeleter() { // from class: com.google.android.music.download.stream2.StreamingClient.1
        @Override // com.google.android.music.download.cache.FilteredFileDeleter
        public Set<ContentIdentifier> getFilteredIds() {
            return StreamingClient.this.mStreamingClientState.getFilteredIdsFromDeletion();
        }

        @Override // com.google.android.music.download.cache.FilteredFileDeleter
        public boolean shouldFilterFile(File file) {
            return StreamingClient.this.mStreamingClientState.shouldFilterFromDeletion(file.getAbsolutePath());
        }
    };
    private AllowedStreams mAllowedStreams = new AllowedStreams() { // from class: com.google.android.music.download.stream2.StreamingClient.2
        @Override // com.google.android.music.download.stream2.AllowedStreams
        public StreamingContent findStreamByRequest(TrackDownloadRequest request) {
            return StreamingClient.this.mStreamingClientState.findStreamByRequest(request);
        }

        @Override // com.google.android.music.download.stream2.AllowedStreams
        public StreamingContent findStreamBySecureId(long secureId) {
            return StreamingClient.this.mStreamingClientState.findStreamBySecureId(secureId);
        }

        public String toString() {
            return StreamingClient.this.mStreamingClientState.toString();
        }
    };
    private final IDownloadProgressListener mDownloadProgressListener = new IDownloadProgressListener.Stub() { // from class: com.google.android.music.download.stream2.StreamingClient.3
        @Override // com.google.android.music.download.IDownloadProgressListener
        public void onDownloadProgress(DownloadProgress progress) throws RemoteException {
            if (StreamingClient.LOGV) {
                String valueOf = String.valueOf(progress);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
                sb.append("onDownloadProgress ");
                sb.append(valueOf);
                Log.d("StreamingClient", sb.toString());
            }
            if (progress.getState() == DownloadState.State.COMPLETED) {
                Log.i("StreamingClient", "Download completed");
            }
            StreamingClient.this.handleDownloadProgress((TrackDownloadProgress) progress);
        }
    };

    public StreamingClient(Context context, TrackCacheManager cacheManager, WoodstockManager woodstockManager, ChangeNotifier changeNotifier, TrackDownloadQueueManager downloadQueueManager, MusicPreferences preferences, NetworkConnectivityMonitor networkConnectivityMonitor) {
        Preconditions.checkNotNull(context, "Context is null");
        this.mContext = context;
        this.mStreamingClientState = new StreamingClientState(this.mContext);
        this.mCacheManager = cacheManager;
        cacheManager.registerDeleteFilter(this.mDeleteFilter);
        this.mWoodstockManager = woodstockManager;
        this.mChangeNotifier = changeNotifier;
        this.mDownloadQueueManager = downloadQueueManager;
        downloadQueueManager.setWoodstockManager(woodstockManager);
        this.mMusicPreferences = preferences;
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
    }

    public boolean isInitialized() {
        return this.mDownloadQueueManager != null;
    }

    public void destroy() {
        StreamingHttpServer streamingHttpServer = this.mStreamingHttpServer;
        if (streamingHttpServer != null) {
            streamingHttpServer.shutdown();
        }
    }

    void handleDownloadProgress(TrackDownloadProgress progress) {
        this.mChangeNotifier.notifyBufferingProgress(progress);
        this.mStreamingClientState.handleDownloadProgress(progress, this.mCacheManager);
    }

    public boolean isCurrentStreamingFullyBuffered() {
        return this.mStreamingClientState.isCurrentStreamingFullyBuffered();
    }

    public void currentStreamingPlayEnded() {
        this.mStreamingClientState.currentStreamingPlayEnded(this.mCacheManager);
        if (LOGV) {
            String valueOf = String.valueOf(this.mAllowedStreams);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("Streaming play ended. Allowed streams ");
            sb.append(valueOf);
            Log.d("StreamingClient", sb.toString());
        }
    }

    public StreamingContent streamCurrentTrack(PlayQueueItem playQueueItem, long seekMs, boolean fromUserAction) throws OutOfSpaceException {
        TrackDownloadRequest createDownloadRequest = createDownloadRequest(playQueueItem, TrackDownloadRequest.PRIORITY_STREAM, seekMs, fromUserAction);
        ArrayList arrayList = new ArrayList();
        arrayList.add(createDownloadRequest);
        StreamingContent createCurrentStreamingContent = this.mStreamingClientState.createCurrentStreamingContent(createDownloadRequest, this.mCacheManager);
        this.mDownloadQueueManager.download(arrayList, this.mDownloadProgressListener, 1);
        serveStream(createCurrentStreamingContent);
        return createCurrentStreamingContent;
    }

    public StreamingContent streamNextTrack(PlayQueueItem playQueueItem, boolean shouldReplaceExistingNext) throws OutOfSpaceException {
        StreamingContent enqueueNextStreamingContent;
        TrackDownloadRequest createDownloadRequest = createDownloadRequest(playQueueItem, TrackDownloadRequest.PRIORITY_PREFETCH1, 0L, false);
        if (LOGV) {
            String valueOf = String.valueOf(createDownloadRequest.getId());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("streamNextTrack, streamingRequestId = ");
            sb.append(valueOf);
            Log.i("StreamingClient", sb.toString());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(createDownloadRequest);
        this.mDownloadQueueManager.download(arrayList, this.mDownloadProgressListener, 2);
        if (shouldReplaceExistingNext) {
            enqueueNextStreamingContent = this.mStreamingClientState.replaceNextStreamingContent(createDownloadRequest, this.mCacheManager);
        } else {
            enqueueNextStreamingContent = this.mStreamingClientState.enqueueNextStreamingContent(createDownloadRequest, this.mCacheManager);
        }
        serveStream(enqueueNextStreamingContent);
        return enqueueNextStreamingContent;
    }

    public List<StreamingContent> prefetchTracks(List<PlayQueueItem> prefetchList) throws OutOfSpaceException {
        Preconditions.checkNotNull(prefetchList);
        Preconditions.checkArgument(!prefetchList.isEmpty());
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < prefetchList.size(); i++) {
            arrayList.add(createDownloadRequest(prefetchList.get(i), prefetchIndexToPriority(i), 0L, false));
        }
        this.mDownloadQueueManager.download(arrayList, this.mDownloadProgressListener, 2);
        return this.mStreamingClientState.createPrefetchStreamingContents(arrayList, this.mCacheManager);
    }

    public void cancelPrefetchTracks() {
        this.mDownloadQueueManager.cancelAndPurge(TrackOwner.MUSIC_PLAYBACK.ordinal(), 2);
    }

    private void serveStream(StreamingContent streamingContent) {
        StreamingHttpServer streamingHttpServer = this.mStreamingHttpServer;
        if (streamingHttpServer == null) {
            try {
                this.mStreamingHttpServer = new StreamingHttpServer(this.mContext, this.mAllowedStreams);
                streamingHttpServer = this.mStreamingHttpServer;
            } catch (IOException e) {
                Log.e("StreamingClient", "Failed to create streaming http server", e);
                return;
            }
        }
        if (streamingHttpServer == null) {
            Log.w("StreamingClient", "Failed to request to serve stream");
        } else {
            streamingHttpServer.serveStream(streamingContent);
        }
    }

    private TrackDownloadRequest createDownloadRequest(PlayQueueItem playQueueItem, int priority, long seekMs, boolean fromUserAction) throws OutOfSpaceException {
        int quality;
        FileLocation tempFileLocation;
        boolean z;
        boolean isCacheable = playQueueItem.getId().isCacheable();
        int i = !isCacheable ? 1 : 2;
        int requestedAudioQualityToLocalCopyQuality = DownloadUtils.requestedAudioQualityToLocalCopyQuality(DownloadUtils.getCurrentRequestedQuality(this.mMusicPreferences, this.mNetworkConnectivityMonitor));
        FileLocation existingFileLocation = this.mCacheManager.getExistingFileLocation(playQueueItem.getId(), TrackOwner.MUSIC_PLAYBACK.ordinal(), i);
        if (existingFileLocation == null) {
            quality = 0;
        } else {
            quality = existingFileLocation.getQuality();
        }
        if (existingFileLocation == null || (!existingFileLocation.getIsHighestFidelity() && quality < requestedAudioQualityToLocalCopyQuality)) {
            tempFileLocation = this.mCacheManager.getTempFileLocation(playQueueItem.getId(), TrackOwner.MUSIC_PLAYBACK.ordinal(), playQueueItem.getSize(), i, priority);
            z = false;
        } else {
            tempFileLocation = existingFileLocation;
            z = true;
        }
        if (tempFileLocation == null) {
            Log.w("StreamingClient", String.format("createDownloadRequest:%s", " file location is null"));
            throw new OutOfSpaceException(" file location is null");
        }
        TrackDownloadRequest trackDownloadRequest = new TrackDownloadRequest(playQueueItem.getId(), playQueueItem.getTitle(), playQueueItem.getSourceId(), playQueueItem.getSourceAccount(), priority, TrackOwner.MUSIC_PLAYBACK, seekMs, true, tempFileLocation, playQueueItem.getwEntryId(), fromUserAction, requestedAudioQualityToLocalCopyQuality, quality, z);
        if (LOGV) {
            String valueOf = String.valueOf(trackDownloadRequest.getId());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 112);
            sb.append("createDownloadRequest, isCacheable = ");
            sb.append(isCacheable);
            sb.append(", fromUserAction = ");
            sb.append(fromUserAction);
            sb.append(", priority = ");
            sb.append(priority);
            sb.append(", downloadRequestId = ");
            sb.append(valueOf);
            Log.i("StreamingClient", sb.toString());
        }
        return trackDownloadRequest;
    }

    private int prefetchIndexToPriority(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return TrackDownloadRequest.PRIORITY_PREFETCH4;
                }
                return TrackDownloadRequest.PRIORITY_PREFETCH4;
            }
            return TrackDownloadRequest.PRIORITY_PREFETCH3;
        }
        return TrackDownloadRequest.PRIORITY_PREFETCH2;
    }
}
