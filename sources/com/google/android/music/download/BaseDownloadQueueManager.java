package com.google.android.music.download;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.RemoteException;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.DownloadState;
import com.google.android.music.download.DownloadTask;
import com.google.android.music.download.IDownloadProgressListener;
import com.google.android.music.download.cache.FileLocation;
import com.google.android.music.download.cache.InternalCacheManager;
import com.google.android.music.log.Log;
import com.google.android.music.net.NetworkBandwidthMonitor;
import com.google.android.music.net.NetworkConnectivityManager;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
abstract class BaseDownloadQueueManager<RequestType extends DownloadRequest, TaskType extends DownloadTask> implements DownloadQueueManager<RequestType> {
    private final FailedDownloadBlacklister mBlacklister;
    private final InternalCacheManager<RequestType, ? extends DownloadProgress> mCacheManager;
    private final Context mContext;
    private final MusicHttpClient mHttpClient;
    private final MusicPreferences mMusicPreferences;
    private final NetworkBandwidthMonitor mNetworkBandwidthMonitor;
    private final NetworkConnectivityManager mNetworkConnectivityManager;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private final NetworkPolicyMonitor mNetworkPolicyMonitor;
    private final WifiManager.WifiLock mWifiLock;
    private final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private volatile boolean mShutdown = false;
    private final AtomicInteger mSubmissionOrder = new AtomicInteger(0);

    protected abstract void addTasks(List<TaskType> tasks, int purgePolicy);

    protected abstract DownloadProgress createDownloadProgress(RequestType request, DownloadState state);

    protected abstract TaskType createDownloadTask(RequestType request, IDownloadProgressListener progressListener, InternalCacheManager cacheManager, int taskNumber);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract DownloadRequest.Owner getOwnerFromInt(int ownerOrdinal);

    public BaseDownloadQueueManager(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, NetworkBandwidthMonitor networkBandwidthMonitor, NetworkPolicyMonitor networkPolicyMonitor, NetworkConnectivityManager networkConnectivityManager, InternalCacheManager<RequestType, ? extends DownloadProgress> cacheManager) {
        this.mContext = context;
        this.mHttpClient = Factory.getSharedMusicHttpClient(context);
        this.mMusicPreferences = MusicPreferences.getMusicPreferences(context, this);
        this.mCacheManager = cacheManager;
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        this.mNetworkBandwidthMonitor = networkBandwidthMonitor;
        this.mNetworkPolicyMonitor = networkPolicyMonitor;
        this.mNetworkConnectivityManager = networkConnectivityManager;
        this.mWifiLock = ((WifiManager) context.getSystemService("wifi")).createWifiLock(3, "DownloadQueueManager");
        this.mBlacklister = new FailedDownloadBlacklister(Gservices.getInt(this.mContext.getContentResolver(), "music_max_allowed_download_failures_before_blacklisting", 10), Gservices.getLong(this.mContext.getContentResolver(), "music_download_blacklist_ttl_sec", 3600L) * 1000);
    }

    @Override // com.google.android.music.download.DownloadQueueManager
    public void download(List<DownloadRequest> requests, final IDownloadProgressListener progressListener, int purgePolicy) {
        final IDownloadProgressListener.Stub stub = new IDownloadProgressListener.Stub() { // from class: com.google.android.music.download.BaseDownloadQueueManager.1
            @Override // com.google.android.music.download.IDownloadProgressListener
            public void onDownloadProgress(DownloadProgress progress) throws RemoteException {
                if (progress.getState() == DownloadState.State.FAILED) {
                    BaseDownloadQueueManager.this.mBlacklister.markAsFailed(progress.getId());
                }
                progressListener.onDownloadProgress(progress);
            }
        };
        List<RequestType> convertListType = convertListType(requests);
        List<TaskType> arrayList = new ArrayList<>();
        for (final RequestType requesttype : convertListType) {
            if (!this.mBlacklister.isDownloadAllowed(requesttype.getId())) {
                String valueOf = String.valueOf(requesttype);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
                sb.append("Blocking download due to blacklist: ");
                sb.append(valueOf);
                Log.e("DownloadQueueManager", sb.toString());
                AsyncWorkers.getBackendServiceWorker().post(new Runnable() { // from class: com.google.android.music.download.BaseDownloadQueueManager.2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            DownloadState downloadState = new DownloadState();
                            downloadState.setFailedState(23);
                            stub.onDownloadProgress(BaseDownloadQueueManager.this.createDownloadProgress(requesttype, downloadState));
                        } catch (RemoteException e) {
                            Log.e("DownloadQueueManager", "Got RemoteException notifying listener", e);
                        }
                    }
                });
            } else if (!this.mCacheManager.isInCache(requesttype)) {
                TaskType createDownloadTask = createDownloadTask(requesttype, stub, this.mCacheManager, this.mSubmissionOrder.incrementAndGet());
                if (this.LOGV) {
                    String valueOf2 = String.valueOf(requesttype);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 25);
                    sb2.append("Adding task for request: ");
                    sb2.append(valueOf2);
                    Log.v("DownloadQueueManager", sb2.toString());
                }
                arrayList.add(createDownloadTask);
            } else {
                if (this.LOGV) {
                    String valueOf3 = String.valueOf(requesttype);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 32);
                    sb3.append("No download needed for request: ");
                    sb3.append(valueOf3);
                    Log.v("DownloadQueueManager", sb3.toString());
                }
                AsyncWorkers.getBackendServiceWorker().post(new Runnable() { // from class: com.google.android.music.download.BaseDownloadQueueManager.3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            FileLocation existingFileLocation = BaseDownloadQueueManager.this.mCacheManager.getExistingFileLocation(requesttype.getId(), requesttype.getOwner().toInt(), requesttype.getFileLocation().getCacheType());
                            if (existingFileLocation == null) {
                                existingFileLocation = requesttype.getFileLocation();
                            }
                            DownloadState downloadState = new DownloadState();
                            downloadState.setCompletedState();
                            downloadState.incrementCompletedBytes(existingFileLocation.getFullPath().length());
                            downloadState.adjustDownloadLengthUsingHttpContentLength(0L);
                            downloadState.setHttpContentType(DownloadUtils.ExtensionToMimeMap.get(IOUtils.getFileExtension(existingFileLocation.getFullPath())));
                            stub.onDownloadProgress(BaseDownloadQueueManager.this.createDownloadProgress(requesttype, downloadState));
                        } catch (RemoteException e) {
                            Log.e("DownloadQueueManager", "Got RemoteException notifying listener", e);
                        }
                    }
                });
            }
        }
        addTasks(arrayList, purgePolicy);
    }

    private List<RequestType> convertListType(List<DownloadRequest> requests) {
        ArrayList arrayList = new ArrayList(requests.size());
        for (DownloadRequest downloadRequest : requests) {
            if (downloadRequest == null) {
                Log.wtf("DownloadQueueManager", "received a NULL download request");
            }
            arrayList.add(downloadRequest);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        return this.mContext;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MusicPreferences getMusicPreferences() {
        return this.mMusicPreferences;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MusicHttpClient getHttpClient() {
        return this.mHttpClient;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public NetworkPolicyMonitor getNetworkPolicyMonitor() {
        return this.mNetworkPolicyMonitor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public NetworkConnectivityMonitor getNetworkConnectivityMonitor() {
        return this.mNetworkConnectivityMonitor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public NetworkBandwidthMonitor getNetworkBandwidthMonitor() {
        return this.mNetworkBandwidthMonitor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public NetworkConnectivityManager getNetworkConnectivityManager() {
        return this.mNetworkConnectivityManager;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public WifiManager.WifiLock getWifiLock() {
        return this.mWifiLock;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isShutdown() {
        return this.mShutdown;
    }
}
