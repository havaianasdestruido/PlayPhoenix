package com.google.android.music.download.artwork;

import android.content.Context;
import android.os.RemoteException;
import android.support.v4.util.LruCache;
import android.support.v4.util.SimpleArrayMap;
import com.google.android.music.Factory;
import com.google.android.music.download.ArtContentIdentifier;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DownloadProgress;
import com.google.android.music.download.DownloadQueueManager;
import com.google.android.music.download.DownloadState;
import com.google.android.music.download.IDownloadProgressListener;
import com.google.android.music.download.cache.ArtCacheManager;
import com.google.android.music.download.cache.FileLocation;
import com.google.android.music.download.cache.FilteredFileDeleter;
import com.google.android.music.log.Log;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async2.MusicExecutors;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class ArtDownloader {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private final Set<String> mActiveLowMemRequests;
    private final SimpleArrayMap<String, ArtDownloadRequest> mActiveRequests;
    private final ArtCacheManager mArtCacheManager;
    private final NetworkConnectivityMonitor mConnectivityMonitor;
    final FilteredFileDeleter mDeleteFilter;
    private final IDownloadProgressListener mDownloadProgressListener;
    private final DownloadQueueManager<ArtDownloadRequest> mDownloadQueueManager;
    private ExecutorService mExecutorService;
    private final Set<OnArtDownloadedListener> mListeners;
    private final LruCache<String, LowMemoryArtInfo> mLowMemCache;

    /* loaded from: classes.dex */
    public interface OnArtDownloadedListener {
        void onArtDownloadFailed(String remoteUrl, int fulfilledSize);

        void onArtDownloaded(String remoteUrl, int fulfilledSize);
    }

    public ArtDownloader(Context context, ArtCacheManager artCacheManager, DownloadQueueManager<ArtDownloadRequest> downloadQueueManager) {
        this(context, artCacheManager, downloadQueueManager, Factory.getNetworkConnectivityMonitor(context), MusicExecutors.newSingleThreadExecutorService(new ThreadFactoryBuilder().setNameFormat("ArtDownloaderWorker #%d").build()));
    }

    ArtDownloader(Context context, ArtCacheManager artCacheManager, DownloadQueueManager<ArtDownloadRequest> downloadQueueManager, NetworkConnectivityMonitor connectivityMonitor, ExecutorService executorService) {
        this.mListeners = Collections.synchronizedSet(new HashSet());
        this.mActiveRequests = new SimpleArrayMap<>();
        this.mActiveLowMemRequests = new HashSet();
        this.mLowMemCache = new LruCache<String, LowMemoryArtInfo>(4194304) { // from class: com.google.android.music.download.artwork.ArtDownloader.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v4.util.LruCache
            public int sizeOf(String key, LowMemoryArtInfo value) {
                return value.mFileSize;
            }
        };
        this.mDeleteFilter = new FilteredFileDeleter() { // from class: com.google.android.music.download.artwork.ArtDownloader.2
            @Override // com.google.android.music.download.cache.FilteredFileDeleter
            public Set<ContentIdentifier> getFilteredIds() {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.android.music.download.cache.FilteredFileDeleter
            public boolean shouldFilterFile(File file) {
                ArrayList arrayList;
                synchronized (ArtDownloader.this.mActiveRequests) {
                    arrayList = new ArrayList(ArtDownloader.this.mActiveRequests.size());
                    for (int i = 0; i < ArtDownloader.this.mActiveRequests.size(); i++) {
                        arrayList.add(((ArtDownloadRequest) ArtDownloader.this.mActiveRequests.valueAt(i)).getFileLocation().getFullPath().getAbsolutePath());
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((String) arrayList.get(i2)).equals(file.getAbsolutePath())) {
                        return true;
                    }
                }
                for (LowMemoryArtInfo lowMemoryArtInfo : ArtDownloader.this.mLowMemCache.snapshot().values()) {
                    if (lowMemoryArtInfo.mFile.getAbsolutePath().equals(file.getAbsolutePath())) {
                        return true;
                    }
                }
                return false;
            }
        };
        this.mDownloadProgressListener = new IDownloadProgressListener.Stub() { // from class: com.google.android.music.download.artwork.ArtDownloader.4
            @Override // com.google.android.music.download.IDownloadProgressListener
            public void onDownloadProgress(final DownloadProgress progress) throws RemoteException {
                int i = AnonymousClass5.$SwitchMap$com$google$android$music$download$DownloadState$State[progress.getState().ordinal()];
                if (i == 1 || i == 2) {
                    ArtDownloader.this.mExecutorService.submit(new Runnable() { // from class: com.google.android.music.download.artwork.ArtDownloader.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ArtDownloader.this.handleUpdateProgress((ArtDownloadProgress) progress);
                        }
                    });
                }
            }
        };
        MusicUtils.assertMainProcess(context, "Can only be created in main process");
        this.mArtCacheManager = artCacheManager;
        this.mDownloadQueueManager = downloadQueueManager;
        this.mConnectivityMonitor = connectivityMonitor;
        artCacheManager.registerDeleteFilter(this.mDeleteFilter);
        this.mExecutorService = executorService;
    }

    public LowMemoryArtInfo getLowMemoryArtInfo(String remoteUrl) {
        return this.mLowMemCache.get(remoteUrl);
    }

    private boolean isInLowMemoryCache(String remoteUrl, int bucketedSize) {
        LowMemoryArtInfo lowMemoryArtInfo = this.mLowMemCache.get(remoteUrl);
        return lowMemoryArtInfo != null && MusicPreferences.getBucketedArtSize(bucketedSize) <= lowMemoryArtInfo.mBucketedSize;
    }

    public void download(final String remoteUrl, final int requestedSize, final boolean prefetch) {
        this.mExecutorService.submit(new Runnable() { // from class: com.google.android.music.download.artwork.ArtDownloader.3
            @Override // java.lang.Runnable
            public void run() {
                ArtDownloader.this.handleDownload(remoteUrl, requestedSize, prefetch);
            }
        });
    }

    private void removeRequest(String url, ArtDownloadRequest request) {
        if (LOGV) {
            String valueOf = String.valueOf(request);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
            sb.append("Removing request: ");
            sb.append(valueOf);
            Log.v("ArtDownloader", sb.toString());
        }
        synchronized (this.mActiveRequests) {
            if (request != this.mActiveRequests.remove(url)) {
                String valueOf2 = String.valueOf(request);
                String valueOf3 = String.valueOf(this.mActiveRequests);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 48 + String.valueOf(valueOf3).length());
                sb2.append("Failed to remove request from mActiveRequests: ");
                sb2.append(valueOf2);
                sb2.append(" ");
                sb2.append(valueOf3);
                Log.wtf(sb2.toString(), new Throwable());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.download.artwork.ArtDownloader$5  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$download$DownloadState$State;

        static {
            int[] iArr = new int[DownloadState.State.values().length];
            $SwitchMap$com$google$android$music$download$DownloadState$State = iArr;
            try {
                iArr[DownloadState.State.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$download$DownloadState$State[DownloadState.State.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private ArtDownloadRequest getRequestFromProgress(ArtDownloadProgress progress) {
        ArtDownloadRequest artDownloadRequest;
        String remoteUrl = progress.getRemoteUrl();
        synchronized (this.mActiveRequests) {
            artDownloadRequest = this.mActiveRequests.get(remoteUrl);
        }
        if (artDownloadRequest == null) {
            if (LOGV) {
                String valueOf = String.valueOf(progress);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28);
                sb.append("Got stale progress request: ");
                sb.append(valueOf);
                Log.v("ArtDownloader", sb.toString());
            }
            return null;
        } else if (!artDownloadRequest.isMyProgress(progress)) {
            if (LOGV) {
                String valueOf2 = String.valueOf(artDownloadRequest);
                String valueOf3 = String.valueOf(progress);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 45 + String.valueOf(valueOf3).length());
                sb2.append("Found request is not mine: request=");
                sb2.append(valueOf2);
                sb2.append(" progress=");
                sb2.append(valueOf3);
                Log.v("ArtDownloader", sb2.toString());
            }
            return null;
        } else {
            if (LOGV) {
                String valueOf4 = String.valueOf(artDownloadRequest);
                String valueOf5 = String.valueOf(progress);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf4).length() + 28 + String.valueOf(valueOf5).length());
                sb3.append("Found request=");
                sb3.append(valueOf4);
                sb3.append(" for progress=");
                sb3.append(valueOf5);
                Log.v("ArtDownloader", sb3.toString());
            }
            return artDownloadRequest;
        }
    }

    private ArtDownloadRequest createArtDownloadRequest(ArtContentIdentifier identifier, boolean isPrefetch) {
        int i;
        FileLocation fileLocation;
        ArtCacheManager artCacheManager = this.mArtCacheManager;
        int i2 = ArtOwner.ART_OWNER.toInt();
        if (isPrefetch) {
            i = 100;
        } else {
            i = 1;
        }
        FileLocation tempFileLocation = artCacheManager.getTempFileLocation(identifier, i2, 10485760L, 2, i);
        if (tempFileLocation != null) {
            fileLocation = tempFileLocation;
        } else {
            FileLocation fileLocationLowMemory = this.mArtCacheManager.getFileLocationLowMemory(identifier, ArtOwner.ART_OWNER.toInt(), 10485760L, 2);
            if (fileLocationLowMemory == null) {
                if (LOGV) {
                    String valueOf = String.valueOf(identifier.getRemoteUrl());
                    Log.w("ArtDownloader", valueOf.length() != 0 ? "Failed obtaining temp file location for download: ".concat(valueOf) : new String("Failed obtaining temp file location for download: "));
                    return null;
                }
                return null;
            }
            this.mActiveLowMemRequests.add(identifier.getRemoteUrl());
            fileLocation = fileLocationLowMemory;
        }
        return new ArtDownloadRequest(identifier, isPrefetch ? 100 : 1, ArtOwner.ART_OWNER, true, fileLocation, !isPrefetch, identifier.getRemoteUrl(), identifier.getBucketedSize());
    }

    public void dump(PrintWriter writer) {
        writer.println("ArtDownloader:");
        synchronized (this.mActiveRequests) {
            String valueOf = String.valueOf(this.mActiveRequests);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 16);
            sb.append("mActiveRequests=");
            sb.append(valueOf);
            writer.println(sb.toString());
        }
        String valueOf2 = String.valueOf(this.mListeners);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 11);
        sb2.append("mListeners=");
        sb2.append(valueOf2);
        writer.println(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void registerListener(OnArtDownloadedListener listener) {
        Preconditions.checkNotNull(listener);
        if (!this.mListeners.add(listener)) {
            throw new IllegalArgumentException("Listener already registered");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void unregisterListener(OnArtDownloadedListener listener) {
        Preconditions.checkNotNull(listener);
        if (!this.mListeners.remove(listener)) {
            throw new IllegalArgumentException("Listener not registered");
        }
    }

    private void notifyArtDownloadSucceeded(String remoteUrl, int fulfilledSize) {
        synchronized (this.mListeners) {
            for (OnArtDownloadedListener onArtDownloadedListener : this.mListeners) {
                onArtDownloadedListener.onArtDownloaded(remoteUrl, fulfilledSize);
            }
        }
    }

    private void notifyArtDownloadFailed(String remoteUrl, int fulfilledSize) {
        synchronized (this.mListeners) {
            for (OnArtDownloadedListener onArtDownloadedListener : this.mListeners) {
                onArtDownloadedListener.onArtDownloadFailed(remoteUrl, fulfilledSize);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDownload(final String remoteUrl, int requestedSize, boolean isPrefetch) {
        ArtDownloadRequest artDownloadRequest;
        if (LOGV) {
            String valueOf = String.valueOf(remoteUrl);
            Log.v("ArtDownloader", valueOf.length() != 0 ? "Attempting to create ArtDownloadRequest for ".concat(valueOf) : new String("Attempting to create ArtDownloadRequest for "));
        }
        ArtContentIdentifier artContentIdentifier = new ArtContentIdentifier(remoteUrl, requestedSize, ContentIdentifier.Domain.DEFAULT);
        int max = Math.max(requestedSize, MusicPreferences.getBucketedArtSize(requestedSize));
        if (this.mArtCacheManager.getExistingFileLocation(artContentIdentifier, ArtOwner.ART_OWNER.toInt(), 2) != null || isInLowMemoryCache(remoteUrl, MusicPreferences.getBucketedArtSize(artContentIdentifier.getBucketedSize()))) {
            notifyArtDownloadSucceeded(remoteUrl, max);
        } else if (!this.mConnectivityMonitor.isConnected()) {
            if (LOGV) {
                String valueOf2 = String.valueOf(remoteUrl);
                Log.v("ArtDownloader", valueOf2.length() != 0 ? "No connection; failed to download ".concat(valueOf2) : new String("No connection; failed to download "));
            }
            notifyArtDownloadFailed(remoteUrl, max);
        } else {
            ArtDownloadRequest createArtDownloadRequest = createArtDownloadRequest(artContentIdentifier, isPrefetch);
            if (createArtDownloadRequest == null) {
                if (LOGV) {
                    String valueOf3 = String.valueOf(remoteUrl);
                    Log.v("ArtDownloader", valueOf3.length() != 0 ? "Failed to create ArtDownloadRequest for ".concat(valueOf3) : new String("Failed to create ArtDownloadRequest for "));
                }
                notifyArtDownloadFailed(remoteUrl, max);
                return;
            }
            if (LOGV) {
                String valueOf4 = String.valueOf(createArtDownloadRequest);
                StringBuilder sb = new StringBuilder(String.valueOf(remoteUrl).length() + 32 + String.valueOf(valueOf4).length());
                sb.append("Created ArtDownloadRequest for ");
                sb.append(remoteUrl);
                sb.append(" ");
                sb.append(valueOf4);
                Log.v("ArtDownloader", sb.toString());
            }
            synchronized (this.mActiveRequests) {
                artDownloadRequest = this.mActiveRequests.get(remoteUrl);
            }
            if (artDownloadRequest != null) {
                if (artDownloadRequest.canFulfillRequest(createArtDownloadRequest)) {
                    if (LOGV) {
                        String valueOf5 = String.valueOf(createArtDownloadRequest);
                        String valueOf6 = String.valueOf(artDownloadRequest);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf5).length() + 66 + String.valueOf(valueOf6).length());
                        sb2.append("Not downloading, a suitable request already exists: new=");
                        sb2.append(valueOf5);
                        sb2.append(" existing=");
                        sb2.append(valueOf6);
                        Log.v("ArtDownloader", sb2.toString());
                        return;
                    }
                    return;
                } else if (createArtDownloadRequest.canFulfillRequest(artDownloadRequest)) {
                    String valueOf7 = String.valueOf(artDownloadRequest);
                    String valueOf8 = String.valueOf(createArtDownloadRequest);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf7).length() + 51 + String.valueOf(valueOf8).length());
                    sb3.append("Replacing existing request with new: existing=");
                    sb3.append(valueOf7);
                    sb3.append(" new=");
                    sb3.append(valueOf8);
                    Log.v("ArtDownloader", sb3.toString());
                    this.mDownloadQueueManager.removeRequest(artDownloadRequest);
                    removeRequest(remoteUrl, artDownloadRequest);
                } else {
                    throw new IllegalStateException();
                }
            }
            synchronized (this.mActiveRequests) {
                if (this.mActiveRequests.put(remoteUrl, createArtDownloadRequest) != null) {
                    String valueOf9 = String.valueOf(createArtDownloadRequest);
                    StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf9).length() + 25);
                    sb4.append("Entry already exists for ");
                    sb4.append(valueOf9);
                    throw new IllegalStateException(sb4.toString());
                }
            }
            if (LOGV) {
                String valueOf10 = String.valueOf(createArtDownloadRequest);
                StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf10).length() + 42);
                sb5.append("Submitting to the download queue manager: ");
                sb5.append(valueOf10);
                Log.v("ArtDownloader", sb5.toString());
            }
            this.mDownloadQueueManager.download(Collections.singletonList(createArtDownloadRequest), this.mDownloadProgressListener, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUpdateProgress(ArtDownloadProgress progress) {
        if (LOGV) {
            String valueOf = String.valueOf(progress);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 4);
            sb.append("Got ");
            sb.append(valueOf);
            Log.v("ArtDownloader", sb.toString());
        }
        String remoteUrl = progress.getRemoteUrl();
        DownloadState.State state = progress.getState();
        ArtDownloadRequest requestFromProgress = getRequestFromProgress(progress);
        if (requestFromProgress == null) {
            return;
        }
        int max = Math.max(requestFromProgress.getBucketedSize(), progress.getRequestSizeFulfilled());
        try {
            int i = AnonymousClass5.$SwitchMap$com$google$android$music$download$DownloadState$State[state.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.mArtCacheManager.requestDelete(requestFromProgress);
                } else {
                    String valueOf2 = String.valueOf(progress);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 65);
                    sb2.append("handleUpdateProgress should only be called for completed/failed: ");
                    sb2.append(valueOf2);
                    throw new IllegalArgumentException(sb2.toString());
                }
            } else if (this.mActiveLowMemRequests.contains(remoteUrl)) {
                boolean r6 = false;
                if (isInLowMemoryCache(remoteUrl, requestFromProgress.getBucketedSize()) || insertIntoLowMemCache(requestFromProgress)) {
                    r6 = true;
                }
            } else {
                r6 = this.mArtCacheManager.storeInCache(requestFromProgress, progress) != null;
                if (LOGV) {
                    String valueOf3 = String.valueOf(requestFromProgress);
                    String valueOf4 = String.valueOf(progress);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 43 + String.valueOf(valueOf4).length());
                    sb3.append("Result of storing request=");
                    sb3.append(valueOf3);
                    sb3.append(" progress=");
                    sb3.append(valueOf4);
                    sb3.append(": ");
                    sb3.append(r6);
                    Log.v("ArtDownloader", sb3.toString());
                }
            }
            removeRequest(remoteUrl, requestFromProgress);
            this.mActiveLowMemRequests.remove(remoteUrl);
            if (r6) {
                notifyArtDownloadSucceeded(remoteUrl, max);
                return;
            }
            if (LOGV) {
                String valueOf5 = String.valueOf(progress);
                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf5).length() + 23);
                sb4.append("Failed to download art ");
                sb4.append(valueOf5);
                Log.e("ArtDownloader", sb4.toString());
            }
            this.mLowMemCache.remove(remoteUrl);
            notifyArtDownloadFailed(remoteUrl, max);
        } catch (Throwable th) {
            removeRequest(remoteUrl, requestFromProgress);
            this.mActiveLowMemRequests.remove(remoteUrl);
            if (0 != 0) {
                notifyArtDownloadSucceeded(remoteUrl, max);
            } else {
                if (LOGV) {
                    String valueOf6 = String.valueOf(progress);
                    StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf6).length() + 23);
                    sb5.append("Failed to download art ");
                    sb5.append(valueOf6);
                    Log.e("ArtDownloader", sb5.toString());
                }
                this.mLowMemCache.remove(remoteUrl);
                notifyArtDownloadFailed(remoteUrl, max);
            }
            throw th;
        }
    }

    private boolean insertIntoLowMemCache(ArtDownloadRequest request) {
        File fullPath = request.getFileLocation().getFullPath();
        if (fullPath.length() == 0 || fullPath.length() > 4194304) {
            return false;
        }
        this.mLowMemCache.put(request.getRemoteUrl(), new LowMemoryArtInfo(fullPath, request.getBucketedSize()));
        return true;
    }

    /* loaded from: classes.dex */
    public static class LowMemoryArtInfo {
        private final int mBucketedSize;
        private final File mFile;
        private final int mFileSize;

        public LowMemoryArtInfo(File file, int bucketedSize) {
            this.mFile = file;
            this.mBucketedSize = bucketedSize;
            this.mFileSize = (int) file.length();
        }

        public File getFile() {
            return this.mFile;
        }

        public int getBucketedSize() {
            return this.mBucketedSize;
        }
    }
}
