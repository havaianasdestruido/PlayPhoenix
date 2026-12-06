package com.google.android.music.download;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.music.Factory;
import com.google.android.music.download.DownloadProgress;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.DownloadRequest.Owner;
import com.google.android.music.download.DownloadState;
import com.google.android.music.download.cache.InternalCacheManager;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.net.NetworkBandwidthMonitor;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.utils.DebugUtils;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class BaseDownloadTask<RequestType extends DownloadRequest<ProgressType, OwnerType>, ProgressType extends DownloadProgress, OwnerType extends DownloadRequest.Owner> implements DownloadTask<RequestType, ProgressType, OwnerType> {
    private final InternalCacheManager<RequestType, ProgressType> mCacheManager;
    private final Context mContext;
    private final IDownloadProgressListener mDownloadProgressListener;
    protected final RequestType mDownloadRequest;
    private final AtomicBoolean mDownloadingEnabled;
    private final MusicEventLogger mEventLogger;
    private final NetworkBandwidthMonitor mNetworkBandwidthMonitor;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private final NetworkPolicyMonitor mNetworkPolicyMonitor;
    private final AtomicBoolean mStreamingEnabled;
    private final long mTaskNumber;
    private final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private volatile boolean mStopDownload = false;
    private final AtomicBoolean mStarted = new AtomicBoolean(false);
    private long mStreamingEnabledChangedTime = 0;
    private long mDownloadingEnabledChangedTime = 0;
    private long mServerSpecifiedRetryTime = 0;
    private final Object mRetryLock = new Object();
    private final NetworkPolicyMonitor.StreamabilityChangeListener mStreamabilityChangeListener = new NetworkPolicyMonitor.StreamabilityChangeListener() { // from class: com.google.android.music.download.BaseDownloadTask.1
        @Override // com.google.android.music.net.NetworkPolicyMonitor.StreamabilityChangeListener
        public void onStreamabilityChanged(boolean isStreamable) {
            if (BaseDownloadTask.this.mStreamingEnabled.get() != isStreamable) {
                synchronized (BaseDownloadTask.this.mRetryLock) {
                    BaseDownloadTask.this.mStreamingEnabledChangedTime = System.currentTimeMillis();
                    BaseDownloadTask.this.mStreamingEnabled.set(isStreamable);
                    if (isStreamable) {
                        BaseDownloadTask.this.mRetryLock.notifyAll();
                    }
                }
            }
        }
    };
    private final NetworkPolicyMonitor.DownloadabilityChangeListener mDownloadabilityChangeListener = new NetworkPolicyMonitor.DownloadabilityChangeListener() { // from class: com.google.android.music.download.BaseDownloadTask.2
        @Override // com.google.android.music.net.NetworkPolicyMonitor.DownloadabilityChangeListener
        public void onDownloadabilityChanged(boolean isDownloadable) {
            if (BaseDownloadTask.this.mDownloadingEnabled.get() != isDownloadable) {
                synchronized (BaseDownloadTask.this.mRetryLock) {
                    BaseDownloadTask.this.mDownloadingEnabledChangedTime = System.currentTimeMillis();
                    BaseDownloadTask.this.mDownloadingEnabled.set(isDownloadable);
                    if (isDownloadable) {
                        BaseDownloadTask.this.mRetryLock.notifyAll();
                    }
                }
            }
        }
    };
    private final DownloadState mDownloadState = new DownloadState();

    protected abstract boolean canDownload();

    protected abstract ProgressType createDownloadProgress(RequestType request, DownloadState state);

    protected abstract int download() throws InterruptedException, IOException;

    protected abstract void logDownloadCompletedEvent(int downloadAttempts, int waitTime);

    protected abstract boolean networkChangedDuringDownload(long startTime);

    protected abstract void onFinished();

    public BaseDownloadTask(Context context, RequestType downloadRequest, IDownloadProgressListener downloadProgressListener, NetworkConnectivityMonitor networkConnectivityMonitor, NetworkBandwidthMonitor networkBandwidthMonitor, NetworkPolicyMonitor networkPolicyMonitor, InternalCacheManager<RequestType, ProgressType> cacheManager, long taskNumber) {
        this.mContext = context;
        this.mEventLogger = Factory.getMusicEventLogger(context);
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        this.mNetworkBandwidthMonitor = networkBandwidthMonitor;
        this.mDownloadRequest = downloadRequest;
        this.mDownloadProgressListener = downloadProgressListener;
        this.mNetworkPolicyMonitor = networkPolicyMonitor;
        this.mCacheManager = cacheManager;
        this.mTaskNumber = taskNumber;
        this.mDownloadingEnabled = new AtomicBoolean(this.mNetworkPolicyMonitor.isDownloadingAvailable());
        this.mStreamingEnabled = new AtomicBoolean(this.mNetworkPolicyMonitor.isStreamingAvailable());
    }

    public String toString() {
        return "task(" + this.mDownloadRequest + ")";
    }

    @Override // com.google.android.music.download.DownloadTask
    public RequestType getDownloadRequest() {
        return this.mDownloadRequest;
    }

    @Override // com.google.android.music.download.DownloadTask
    public void cancel() {
        this.mStopDownload = true;
        updateCanceled();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            handleRun();
            if (!this.mDownloadState.getState().isFinished()) {
                updateFailed(11);
            }
            updateProgress();
        } catch (Throwable th) {
            updateFailed(11);
            updateProgress();
            throw th;
        }
    }

    private void handleRun() {
        long currentTimeMillis;
        long completedBytes;
        int i;
        long calculateRetryWaitTimeMs;
        int i2;
        if (!this.mStarted.compareAndSet(false, true)) {
            throw new RuntimeException("The same DownloadTask should never be ran twice");
        }
        if (this.mDownloadState.getState() == DownloadState.State.CANCELED) {
            updateCanceled();
        } else if (!isDownloadRequired(this.mDownloadRequest)) {
            if (this.LOGV) {
                String valueOf = String.valueOf(this.mDownloadRequest);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 60);
                sb.append("Item already downloaded. Not starting download for request: ");
                sb.append(valueOf);
                Log.i("BaseDownloadTask", sb.toString());
            }
            updateCompleted();
        } else {
            this.mDownloadState.setRecommendedBitrate(this.mNetworkBandwidthMonitor.getRecommendedBitrate());
            updateDownloading();
            calculateRetryWaitTimeMs(0);
            this.mNetworkPolicyMonitor.registerStreamabilityChangeListener(this.mStreamabilityChangeListener);
            this.mNetworkPolicyMonitor.registerDownloadabilityChangeListener(this.mDownloadabilityChangeListener);
            this.mStreamingEnabled.set(this.mNetworkPolicyMonitor.isStreamingAvailable());
            this.mDownloadingEnabled.set(this.mNetworkPolicyMonitor.isDownloadingAvailable());
            int i3 = 0;
            boolean z = true;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                try {
                    if (this.mStopDownload || !z) {
                        break;
                    }
                    int i6 = i3 + 1;
                    try {
                        if (this.LOGV) {
                            String valueOf2 = String.valueOf(this.mDownloadRequest);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 33);
                            sb2.append("Attempt #");
                            sb2.append(i6);
                            sb2.append(" to download ");
                            sb2.append(valueOf2);
                            Log.i("BaseDownloadTask", sb2.toString());
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        long completedBytes2 = this.mDownloadState.getCompletedBytes();
                        try {
                            try {
                                if (canDownload()) {
                                    i = download();
                                } else {
                                    if (this.LOGV) {
                                        String valueOf3 = String.valueOf(this.mDownloadRequest.getOwner());
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 64);
                                        sb3.append("Not attempting download - not enabled for DownloadRequest.Owner=");
                                        sb3.append(valueOf3);
                                        Log.i("BaseDownloadTask", sb3.toString());
                                    }
                                    i = 1;
                                }
                                currentTimeMillis = System.currentTimeMillis() - currentTimeMillis2;
                                completedBytes = this.mDownloadState.getCompletedBytes() - completedBytes2;
                                if (completedBytes > 0) {
                                    this.mNetworkBandwidthMonitor.reportBitrate(completedBytes, currentTimeMillis);
                                }
                            } catch (Throwable th) {
                                long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis2;
                                long completedBytes3 = this.mDownloadState.getCompletedBytes() - completedBytes2;
                                if (completedBytes3 > 0) {
                                    this.mNetworkBandwidthMonitor.reportBitrate(completedBytes3, currentTimeMillis3);
                                }
                                throw th;
                            }
                        } catch (IOException e) {
                            if (this.LOGV) {
                                String valueOf4 = String.valueOf(this.mDownloadRequest);
                                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf4).length() + 34);
                                sb4.append("Got IOException while downloading ");
                                sb4.append(valueOf4);
                                Log.i("BaseDownloadTask", sb4.toString(), e);
                            }
                            currentTimeMillis = System.currentTimeMillis() - currentTimeMillis2;
                            completedBytes = this.mDownloadState.getCompletedBytes() - completedBytes2;
                            if (completedBytes > 0) {
                                this.mNetworkBandwidthMonitor.reportBitrate(completedBytes, currentTimeMillis);
                            }
                            i = 1;
                        }
                        if (i != 4 ? !this.mDownloadRequest.isRetryAllowed() : false) {
                            if (this.mDownloadState.getState() != DownloadState.State.FAILED) {
                                updateFailed(1);
                            }
                            z = false;
                        } else {
                            long calculateRetryWaitTimeMs2 = calculateRetryWaitTimeMs(i4);
                            if (i == 1) {
                                calculateRetryWaitTimeMs = calculateRetryWaitTimeMs(i4);
                            } else if (i == 2) {
                                if (this.mServerSpecifiedRetryTime > 0 && this.mServerSpecifiedRetryTime <= 30000) {
                                    calculateRetryWaitTimeMs = this.mServerSpecifiedRetryTime;
                                }
                                long j = this.mServerSpecifiedRetryTime;
                                StringBuilder sb5 = new StringBuilder(50);
                                sb5.append("Server said to wait too long: ");
                                sb5.append(j);
                                Log.w("BaseDownloadTask", sb5.toString());
                                updateFailed(10);
                                calculateRetryWaitTimeMs = calculateRetryWaitTimeMs2;
                                z = false;
                            } else if (i == 3) {
                                calculateRetryWaitTimeMs = networkChangedDuringDownload(currentTimeMillis2) ? 1L : calculateRetryWaitTimeMs(i4);
                            } else if (i == 4) {
                                updateCompleted();
                                if (this.LOGV) {
                                    String valueOf5 = String.valueOf(this.mDownloadRequest);
                                    double d = 8 * completedBytes;
                                    Double.isNaN(d);
                                    double d2 = currentTimeMillis;
                                    Double.isNaN(d2);
                                    double d3 = (d / 1000.0d) / (d2 / 1000.0d);
                                    StringBuilder sb6 = new StringBuilder(String.valueOf(valueOf5).length() + 65);
                                    sb6.append("Download succeeded for: ");
                                    sb6.append(valueOf5);
                                    sb6.append(" Avg speed: ");
                                    sb6.append(d3);
                                    sb6.append(" kbps");
                                    Log.i("BaseDownloadTask", sb6.toString());
                                }
                                logDownloadCompletedEvent(i6, i5);
                                calculateRetryWaitTimeMs = calculateRetryWaitTimeMs2;
                                z = false;
                            } else if (i != 5) {
                                StringBuilder sb7 = new StringBuilder(36);
                                sb7.append("Unknown Download status: ");
                                sb7.append(i);
                                throw new IllegalStateException(sb7.toString());
                            } else {
                                String valueOf6 = String.valueOf(this.mDownloadRequest);
                                StringBuilder sb8 = new StringBuilder(String.valueOf(valueOf6).length() + 21);
                                sb8.append("Download failed for: ");
                                sb8.append(valueOf6);
                                Log.e("BaseDownloadTask", sb8.toString());
                                calculateRetryWaitTimeMs = calculateRetryWaitTimeMs2;
                                z = false;
                            }
                            if (z) {
                                if (calculateRetryWaitTimeMs <= 0) {
                                    StringBuilder sb9 = new StringBuilder(79);
                                    sb9.append("waitBeforeRetryingMs was not initialized to a valid value: ");
                                    sb9.append(calculateRetryWaitTimeMs);
                                    throw new IllegalArgumentException(sb9.toString());
                                }
                                this.mDownloadState.setExperiencedGlitch();
                                String valueOf7 = String.valueOf(this.mDownloadRequest);
                                StringBuilder sb10 = new StringBuilder(String.valueOf(valueOf7).length() + 43);
                                sb10.append("Experienced error when trying to download: ");
                                sb10.append(valueOf7);
                                Log.w("BaseDownloadTask", sb10.toString());
                                if (completedBytes < 1024) {
                                    i2 = i4 + 1;
                                    if (i2 >= getMaxRetriesWithNoProgress()) {
                                        Log.w("BaseDownloadTask", "Too many failures with no download progress");
                                        updateFailed(9);
                                        break;
                                    }
                                } else {
                                    i2 = 0;
                                }
                                synchronized (this.mRetryLock) {
                                    if (canDownload()) {
                                        if (this.LOGV && calculateRetryWaitTimeMs > 1000) {
                                            StringBuilder sb11 = new StringBuilder(52);
                                            sb11.append("Waiting ");
                                            sb11.append(calculateRetryWaitTimeMs / 1000);
                                            sb11.append(" seconds before retrying");
                                            Log.i("BaseDownloadTask", sb11.toString());
                                        }
                                        i5 = (int) (i5 + calculateRetryWaitTimeMs);
                                        this.mRetryLock.wait(calculateRetryWaitTimeMs);
                                    } else {
                                        if (this.LOGV) {
                                            Log.i("BaseDownloadTask", "Waiting until streaming comes backonline (or gets interrupted)");
                                        }
                                        this.mRetryLock.wait(10000L);
                                    }
                                }
                                i4 = i2;
                            }
                        }
                        if (z && Thread.interrupted()) {
                            throw new InterruptedException();
                        }
                        i3 = i6;
                    } catch (InterruptedException e2) {
                        if (this.LOGV) {
                            String valueOf8 = String.valueOf(this.mDownloadRequest);
                            StringBuilder sb12 = new StringBuilder(String.valueOf(valueOf8).length() + 37);
                            sb12.append("Download (");
                            sb12.append(valueOf8);
                            sb12.append(") was interrupted. Exiting.");
                            Log.i("BaseDownloadTask", sb12.toString());
                        }
                        this.mDownloadState.setExperiencedGlitch();
                    }
                } finally {
                    this.mNetworkPolicyMonitor.unregisterStreamabilityChangeListener(this.mStreamabilityChangeListener);
                    this.mNetworkPolicyMonitor.unregisterDownloadabilityChangeListener(this.mDownloadabilityChangeListener);
                    onFinished();
                }
            }
        }
    }

    private boolean isDownloadRequired(RequestType request) {
        return !this.mCacheManager.isInCache(request);
    }

    long calculateRetryWaitTimeMs(final int failedAttempts) {
        long j = 1000;
        if (failedAttempts >= 0 && failedAttempts <= getMaxRetriesWithNoProgress()) {
            if (this.mDownloadRequest.isHighestPriority()) {
                if (failedAttempts >= 3) {
                    j = 1000 + (((failedAttempts - 3) + 1) * 500);
                }
            } else {
                for (int i = 0; i < failedAttempts; i++) {
                    j *= 2;
                }
            }
        }
        if (j > 30000 || j < 0) {
            return 30000L;
        }
        return j;
    }

    private int getMaxRetriesWithNoProgress() {
        return this.mDownloadRequest.isHighestPriority() ? 7 : 7;
    }

    private void updateDownloading() {
        this.mDownloadState.setDownloadingState();
        updateProgress();
    }

    private void updateCanceled() {
        this.mDownloadState.setCanceledState();
    }

    private void updateCompleted() {
        this.mDownloadState.setCompletedState();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateFailed(int error) {
        this.mDownloadState.setFailedState(error);
    }

    private void updateProgress() {
        try {
            ProgressType createDownloadProgress = createDownloadProgress(this.mDownloadRequest, this.mDownloadState);
            this.mDownloadProgressListener.onDownloadProgress(createDownloadProgress);
            if (this.mDownloadState.getState().isFinished() && this.LOGV) {
                Log.d("BaseDownloadTask", String.format("Download finished: %s %s", this.mDownloadRequest, createDownloadProgress));
            }
        } catch (RemoteException e) {
            Log.e("BaseDownloadTask", "Failed to call download progress callback", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.music.download.DownloadTask
    public boolean upgrade(DownloadTask<RequestType, ProgressType, OwnerType> downloadTask) {
        return this.mDownloadRequest.upgrade(downloadTask.getDownloadRequest());
    }

    @Override // com.google.android.music.download.DownloadTask
    public long getTaskNumber() {
        return this.mTaskNumber;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DownloadState getDownloadState() {
        return this.mDownloadState;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean shouldStopDownload() {
        return this.mStopDownload;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isStreamingEnabled() {
        return this.mStreamingEnabled.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isOfflineDownloadingEnabled() {
        return this.mDownloadingEnabled.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setServerSpecificRetryTime(long serverSpecifiedRetryTime) {
        this.mServerSpecifiedRetryTime = serverSpecifiedRetryTime;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IDownloadProgressListener getDownloadProgressListener() {
        return this.mDownloadProgressListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long getStreamingEnabledChangedTime() {
        return this.mStreamingEnabledChangedTime;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long getOfflineDownloadingEnabledChangedTime() {
        return this.mDownloadingEnabledChangedTime;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        return this.mContext;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MusicEventLogger getMusicEventLogger() {
        return this.mEventLogger;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isNetworkConnected() {
        return this.mNetworkConnectivityMonitor.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isOnMobileOrMeteredConnection() {
        return this.mNetworkConnectivityMonitor.isMobileOrMeteredConnected();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getConnectivityType() {
        return this.mNetworkConnectivityMonitor.getConnectivityType();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getConnectivitySubtype() {
        return this.mNetworkConnectivityMonitor.getConnectivitySubtype();
    }
}
