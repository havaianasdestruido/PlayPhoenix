package com.google.android.music.download.stream2;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DownloadState;
import com.google.android.music.download.DownloadUtils;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.TrackDownloadRequest;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.download.cache.FileLocation;
import com.google.android.music.download.cache.TrackCacheManager;
import com.google.android.music.download.cp.CpDecryptingInputStream;
import com.google.android.music.download.cp.CpUtils;
import com.google.android.music.download.cp.UnrecognizedDataCpException;
import com.google.android.music.io.ChunkedInputStreamAdapter;
import com.google.android.music.log.Log;
import com.google.android.music.store.DataNotFoundException;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.MusicFileDatabaseRepository;
import com.google.android.music.store.Store;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.GeneralSecurityException;
import java.util.List;

/* loaded from: classes2.dex */
public class StreamingContent {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private String mContentType;
    private final Context mContext;
    private TrackDownloadProgress mDownloadProgress;
    private final TrackDownloadRequest mDownloadRequest;
    private String mFilepath;
    private final MusicFileDatabaseRepository mMusicFileDatabaseRepository;
    private final Store mStore;
    private String mUrl;
    private long mCompleted = 0;
    private volatile long mStartReadPoint = 0;
    private long mLastWaitLog = 0;
    private boolean mWaitingForContentAllowed = false;
    private long mExtraChunkSize = 0;
    private boolean mIsInitialized = false;
    private final long mSecureId = CpUtils.getRandom().nextLong() & Long.MAX_VALUE;

    public StreamingContent(Context context, TrackDownloadRequest request, Store store, MusicFileDatabaseRepository musicFileDatabaseRepository) {
        this.mContext = context;
        this.mDownloadRequest = request;
        this.mStore = store;
        this.mMusicFileDatabaseRepository = musicFileDatabaseRepository;
        this.mFilepath = request.getFileLocation().getFullPath().getAbsolutePath();
    }

    public String toString() {
        return "StreamingContent=Download progress: " + this.mDownloadProgress + " mCompleted: " + this.mCompleted + " mDownloadRequest: " + this.mDownloadRequest;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void notifyDownloadProgress(TrackDownloadProgress progress, TrackCacheManager cacheManager) {
        FileLocation existingFileLocation;
        Log.i("StreamingContent", String.format("notifyDownloadProgress: my request: %s, progress: %s", this.mDownloadRequest, progress));
        if (!this.mDownloadRequest.isMyProgress(progress)) {
            if (LOGV) {
                Log.d("StreamingContent", String.format("notifyDownloadProgress: progress not mine, ignoring %s %s", this.mDownloadRequest, progress));
            }
            return;
        }
        this.mDownloadProgress = progress;
        this.mCompleted = progress.getCompletedBytes();
        if (cacheManager != null && cacheManager.isInCache(this.mDownloadRequest) && (existingFileLocation = cacheManager.getExistingFileLocation(this.mDownloadRequest.getId(), this.mDownloadRequest.getOwner().toInt(), this.mDownloadRequest.getFileLocation().getCacheType())) != null) {
            this.mFilepath = existingFileLocation.getFullPath().getAbsolutePath();
        }
        if (this.mDownloadProgress.isSavable()) {
            String str = null;
            if (cacheManager != null) {
                if (LOGV) {
                    Log.d("StreamingContent", String.format("storeInCache: %s %s", this.mDownloadRequest, progress));
                }
                synchronized (cacheManager) {
                    FileLocation existingFileLocation2 = cacheManager.getExistingFileLocation(this.mDownloadRequest.getId(), this.mDownloadRequest.getOwner().toInt(), this.mDownloadRequest.getFileLocation().getCacheType());
                    if (this.mDownloadRequest.getFileLocation().equals(existingFileLocation2)) {
                        str = existingFileLocation2.getFullPath().getAbsolutePath();
                    } else {
                        str = cacheManager.storeInCache(this.mDownloadRequest, this.mDownloadProgress);
                    }
                }
            } else {
                Log.w("StreamingContent", "cacheManager is null");
            }
            if (str == null) {
                String valueOf = String.valueOf(this.mDownloadRequest);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37);
                sb.append("Failed to store request in the cache ");
                sb.append(valueOf);
                Log.w("StreamingContent", sb.toString());
            } else {
                if (LOGV) {
                    String valueOf2 = String.valueOf(this.mDownloadRequest);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 39 + String.valueOf(str).length());
                    sb2.append("Stored ");
                    sb2.append(valueOf2);
                    sb2.append(" in cache successfully, newName=");
                    sb2.append(str);
                    Log.d("StreamingContent", sb2.toString());
                }
                this.mFilepath = str;
            }
        } else if (LOGV) {
            String valueOf3 = String.valueOf(this.mDownloadRequest);
            String valueOf4 = String.valueOf(this.mDownloadProgress);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 14 + String.valueOf(valueOf4).length());
            sb3.append("NOT SAVABLE: ");
            sb3.append(valueOf3);
            sb3.append(" ");
            sb3.append(valueOf4);
            Log.d("StreamingContent", sb3.toString());
        }
        notifyAll();
    }

    public void clearFileIfNotSavable(TrackCacheManager cacheManager) {
        if (cacheManager == null) {
            Log.w("StreamingContent", "cacheManager is null");
            return;
        }
        boolean z = false;
        synchronized (this) {
            if (this.mDownloadRequest.getFileLocation().getCacheType() == 3) {
                return;
            }
            if (!this.mDownloadRequest.getId().isCacheable() || (this.mDownloadProgress != null && !this.mDownloadProgress.isSavable())) {
                z = true;
            }
            if (z) {
                if (LOGV) {
                    String valueOf = String.valueOf(this.mDownloadRequest.getFileLocation().getFullPath().getAbsolutePath());
                    Log.d("StreamingContent", valueOf.length() != 0 ? "clearFileIfNotSavable: ".concat(valueOf) : new String("clearFileIfNotSavable: "));
                }
                cacheManager.requestDelete(this.mDownloadRequest);
            }
        }
    }

    public synchronized StreamingInput getStreamingInput(long offset) throws IOException {
        File fullPath;
        if (this.mFilepath != null) {
            fullPath = new File(this.mFilepath);
        } else {
            fullPath = this.mDownloadRequest.getFileLocation().getFullPath();
        }
        byte[] bArr = null;
        if (fullPath == null) {
            return null;
        }
        ContentIdentifier id = this.mDownloadRequest.getId();
        if (id.isCacheable()) {
            bArr = this.mMusicFileDatabaseRepository.getCpData(id.getId(), false);
        }
        if (bArr == null) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(fullPath, "r");
            randomAccessFile.seek(offset);
            return new FileStreamingInput(randomAccessFile);
        }
        try {
            CpDecryptingInputStream cpDecryptingInputStream = new CpDecryptingInputStream(new FileInputStream(fullPath), bArr);
            ChunkedInputStreamAdapter chunkedInputStreamAdapter = new ChunkedInputStreamAdapter(cpDecryptingInputStream);
            chunkedInputStreamAdapter.skip(offset);
            this.mExtraChunkSize = cpDecryptingInputStream.getChunkSize();
            return new StreamingInputAdapter(chunkedInputStreamAdapter);
        } catch (UnrecognizedDataCpException e) {
            Log.e("StreamingContent", "Invalid CP file", e);
            throw new FileNotFoundException("No valid cp file is found");
        } catch (GeneralSecurityException e2) {
            Log.e("StreamingContent", "Invalid cipher", e2);
            throw new FileNotFoundException("No valid cipher is found");
        }
    }

    public synchronized boolean isFinished() {
        if (this.mDownloadProgress == null) {
            return false;
        }
        return this.mDownloadProgress.getState().isFinished();
    }

    public synchronized boolean isCompleted() {
        if (this.mDownloadProgress == null) {
            return false;
        }
        return this.mDownloadProgress.getState() == DownloadState.State.COMPLETED;
    }

    public synchronized boolean isFailed() {
        if (this.mDownloadProgress == null) {
            return false;
        }
        return this.mDownloadProgress.getState() == DownloadState.State.FAILED;
    }

    public synchronized TrackDownloadProgress getDownloadProgress() {
        return this.mDownloadProgress;
    }

    public synchronized void setWaitingForContentAllowed(boolean waitingAllowed) {
        if (LOGV) {
            Log.d("StreamingContent", String.format("setWaitingForContentAllowed: %s request=%s", Boolean.valueOf(waitingAllowed), this.mDownloadRequest));
        }
        this.mWaitingForContentAllowed = waitingAllowed;
        notifyAll();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
        if (com.google.android.music.download.stream2.StreamingContent.LOGV == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
        com.google.android.music.log.Log.d("StreamingContent", java.lang.String.format("waitForContentType: streaming not allowed request=%s", r5.mDownloadRequest));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void waitForContentType() throws java.lang.InterruptedException {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = com.google.android.music.download.stream2.StreamingContent.LOGV     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L2b
            java.lang.String r0 = "StreamingContent"
            com.google.android.music.download.TrackDownloadRequest r1 = r5.mDownloadRequest     // Catch: java.lang.Throwable -> L61
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L61
            java.lang.String r2 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L61
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L61
            int r2 = r2 + 20
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L61
            java.lang.String r2 = "waitForContentType: "
            r3.append(r2)     // Catch: java.lang.Throwable -> L61
            r3.append(r1)     // Catch: java.lang.Throwable -> L61
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L61
            com.google.android.music.log.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L61
        L2b:
            com.google.android.music.download.TrackDownloadProgress r0 = r5.mDownloadProgress     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L40
            com.google.android.music.download.TrackDownloadProgress r0 = r5.mDownloadProgress     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r0.getHttpContentType()     // Catch: java.lang.Throwable -> L61
            if (r0 != 0) goto L3e
            boolean r0 = r5.isFinished()     // Catch: java.lang.Throwable -> L61
            if (r0 != 0) goto L3e
            goto L40
        L3e:
            monitor-exit(r5)
            return
        L40:
            boolean r0 = r5.mWaitingForContentAllowed     // Catch: java.lang.Throwable -> L61
            if (r0 != 0) goto L5d
            boolean r0 = com.google.android.music.download.stream2.StreamingContent.LOGV     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L5b
            java.lang.String r0 = "StreamingContent"
            java.lang.String r1 = "waitForContentType: streaming not allowed request=%s"
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L61
            r3 = 0
            com.google.android.music.download.TrackDownloadRequest r4 = r5.mDownloadRequest     // Catch: java.lang.Throwable -> L61
            r2[r3] = r4     // Catch: java.lang.Throwable -> L61
            java.lang.String r1 = java.lang.String.format(r1, r2)     // Catch: java.lang.Throwable -> L61
            com.google.android.music.log.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L61
        L5b:
            monitor-exit(r5)
            return
        L5d:
            r5.wait()     // Catch: java.lang.Throwable -> L61
            goto L2b
        L61:
            r0 = move-exception
            monitor-exit(r5)
            goto L65
        L64:
            throw r0
        L65:
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.download.stream2.StreamingContent.waitForContentType():void");
    }

    public synchronized String getContentType() {
        if (!this.mIsInitialized) {
            throw new IllegalArgumentException("getContentType is called without initializing StreamingContent");
        }
        return this.mContentType;
    }

    public synchronized void initialize() throws InterruptedException {
        waitForContentType();
        this.mIsInitialized = true;
        if (this.mDownloadProgress == null) {
            return;
        }
        String httpContentType = this.mDownloadProgress.getHttpContentType();
        this.mContentType = httpContentType;
        if (httpContentType != null) {
            return;
        }
        if (this.mDownloadProgress.getState() != DownloadState.State.COMPLETED) {
            return;
        }
        try {
            MusicFile summaryMusicFile = MusicFile.getSummaryMusicFile(this.mStore, this.mDownloadRequest.getId().getId());
            if (summaryMusicFile == null) {
                String valueOf = String.valueOf(this.mDownloadRequest);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                sb.append("Failed to load music file for ");
                sb.append(valueOf);
                Log.e("StreamingContent", sb.toString());
                return;
            }
            File resolveMusicPath = CacheUtils.resolveMusicPath(this.mContext, summaryMusicFile);
            if (resolveMusicPath == null) {
                String valueOf2 = String.valueOf(this.mDownloadRequest);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 36);
                sb2.append("Failed to resolve path for request: ");
                sb2.append(valueOf2);
                Log.w("StreamingContent", sb2.toString());
                return;
            }
            String fileExtension = IOUtils.getFileExtension(resolveMusicPath);
            if (fileExtension == null) {
                String valueOf3 = String.valueOf(resolveMusicPath.getAbsolutePath());
                Log.e("StreamingContent", valueOf3.length() != 0 ? "Failed to parse file extension for location: ".concat(valueOf3) : new String("Failed to parse file extension for location: "));
                return;
            }
            this.mContentType = DownloadUtils.ExtensionToMimeMap.get(fileExtension);
            this.mCompleted = summaryMusicFile.getLocalCopySize();
            this.mFilepath = resolveMusicPath.getAbsolutePath();
            long seekMs = this.mDownloadProgress.getSeekMs();
            if (seekMs != 0) {
                this.mStartReadPoint = (long) ((((float) this.mCompleted) * ((float) seekMs)) / ((float) summaryMusicFile.getDurationInMilliSec()));
            }
            if (LOGV) {
                Log.d("StreamingContent", String.format("contentType=%s completed=%d fileName=%s", this.mContentType, Long.valueOf(this.mCompleted), this.mFilepath));
            }
            if (LOGV) {
                Log.d("StreamingContent", String.format("contentType: %s for request %s", this.mContentType, this.mDownloadRequest));
            }
        } catch (DataNotFoundException e) {
            Log.w("StreamingContent", "Failed to load track data: ", e);
        }
    }

    public synchronized void waitForData(long amount) throws InterruptedException {
        while (!isFinished() && this.mCompleted < this.mExtraChunkSize + amount && this.mWaitingForContentAllowed) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (LOGV && this.mLastWaitLog + 10000 < uptimeMillis) {
                this.mLastWaitLog = uptimeMillis;
                String str = this.mFilepath;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 48);
                sb.append("waiting for ");
                sb.append(amount);
                sb.append(" bytes in file: ");
                sb.append(str);
                Log.i("StreamingContent", sb.toString());
            }
            wait();
        }
    }

    public boolean shouldFilter(String fullPathName) {
        boolean z;
        String name = new File(fullPathName).getName();
        if (!TextUtils.equals(fullPathName, this.mFilepath) && !name.startsWith(String.valueOf(this.mDownloadRequest.getId().toFileSystemString()).concat("."))) {
            String fileSystemString = this.mDownloadRequest.getId().toFileSystemString();
            StringBuilder sb = new StringBuilder(String.valueOf(fileSystemString).length() + 2);
            sb.append("_");
            sb.append(fileSystemString);
            sb.append(".");
            if (!name.contains(sb.toString())) {
                z = false;
                if (LOGV && z) {
                    String str = this.mFilepath;
                    String valueOf = String.valueOf(this.mDownloadRequest.getId());
                    StringBuilder sb2 = new StringBuilder(String.valueOf(fullPathName).length() + 66 + String.valueOf(str).length() + String.valueOf(valueOf).length());
                    sb2.append("shouldFilter, fullPathName = ");
                    sb2.append(fullPathName);
                    sb2.append(", mFilepath = ");
                    sb2.append(str);
                    sb2.append(", mDownloadRequestId = ");
                    sb2.append(valueOf);
                    Log.i("StreamingContent", sb2.toString());
                }
                return z;
            }
        }
        z = true;
        if (LOGV) {
            String str2 = this.mFilepath;
            String valueOf2 = String.valueOf(this.mDownloadRequest.getId());
            StringBuilder sb22 = new StringBuilder(String.valueOf(fullPathName).length() + 66 + String.valueOf(str2).length() + String.valueOf(valueOf2).length());
            sb22.append("shouldFilter, fullPathName = ");
            sb22.append(fullPathName);
            sb22.append(", mFilepath = ");
            sb22.append(str2);
            sb22.append(", mDownloadRequestId = ");
            sb22.append(valueOf2);
            Log.i("StreamingContent", sb22.toString());
        }
        return z;
    }

    public boolean hasRequest(TrackDownloadRequest request) {
        return this.mDownloadRequest.equals(request);
    }

    public ContentIdentifier getId() {
        return this.mDownloadRequest.getId();
    }

    public TrackDownloadRequest getDownloadRequest() {
        return this.mDownloadRequest;
    }

    public boolean isMyProgress(TrackDownloadProgress progress) {
        return this.mDownloadRequest.isMyProgress(progress);
    }

    public Context getContext() {
        return this.mContext;
    }

    public long getStartReadPoint() {
        return this.mStartReadPoint;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getSecureId() {
        return this.mSecureId;
    }

    public synchronized void setUrl(String url) {
        this.mUrl = url;
    }

    public synchronized String getUrl() {
        return this.mUrl;
    }

    public static String contentListToString(String msg, List<StreamingContent> list) {
        StringBuilder sb = new StringBuilder();
        sb.append(msg);
        sb.append("=[");
        for (StreamingContent streamingContent : list) {
            sb.append(streamingContent.getId());
            sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
