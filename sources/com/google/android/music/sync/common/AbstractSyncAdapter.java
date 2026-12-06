package com.google.android.music.sync.common;

import android.accounts.Account;
import android.accounts.AuthenticatorException;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SyncResult;
import android.os.Bundle;
import android.support.v4.util.Pair;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.eventlog.SyncEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.api.ServiceUnavailableException;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.PrivacyUtil;
import com.google.android.music.utils.async2.MusicExecutors;
import com.google.common.collect.Maps;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public abstract class AbstractSyncAdapter extends LoggingThreadedSyncAdapter {
    protected AuthInfo mAuthInfo;
    protected final Context mContext;
    private final AtomicBoolean mSyncActive;
    protected SyncEventLogger mSyncEventLogger;
    protected String mTag;
    private final ExecutorService mThreadPool;
    private final boolean mUseVerboseLogging;

    protected abstract DownstreamMerger createDownstreamMerger(DownstreamMergeQueue mergeQueue, Context context, Map<String, Object> protocolState);

    protected abstract DownstreamReader createDownstreamReader(DownstreamFetchQueue fetchQueue, int queueCapacity, Context context, Map<String, Object> protocolState);

    protected abstract UpstreamReader createUpstreamReader(UpstreamQueue upstreamQueue, Context context, Map<String, Object> protocolState);

    protected abstract UpstreamSender createUpstreamSender(UpstreamQueue upstreamQueue, Context context, Map<String, Object> protocolState);

    protected abstract boolean fetchDataFromServer(Account account, DownstreamFetchQueue fetchQueue, HashMap<String, Object> protocolState) throws AuthenticatorException, HardSyncException, SoftSyncException;

    protected abstract void onDownstreamComplete(Account account, HashMap<String, Object> protocolState) throws AuthenticatorException, HardSyncException, SoftSyncException;

    protected abstract void onDownstreamStart(Account account, HashMap<String, Object> protocolState) throws AuthenticatorException, HardSyncException, SoftSyncException;

    protected abstract void onSyncEnd(Account account, Context context, Map<String, Object> protocolState, boolean success) throws AuthenticatorException, HardSyncException, SoftSyncException;

    protected abstract void onSyncStart(Account account, Context context, Map<String, Object> protocolState, Bundle extras) throws AuthenticatorException, HardSyncException, SoftSyncException;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractSyncAdapter(Context context) {
        super(context, false);
        this.mTag = "AbstractSyncAdapter";
        this.mSyncActive = new AtomicBoolean(false);
        this.mThreadPool = MusicExecutors.newThreadPoolExecutorService(2, new ThreadFactoryBuilder().setNameFormat("AbstractSyncAdapter worker thread: %d").build());
        this.mContext = context;
        this.mUseVerboseLogging = DebugUtils.isLoggable(DebugUtils.MusicTag.SYNC);
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType getSyncTypeForLogging(Bundle bundle) {
        return PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType.forNumber(bundle.getInt("music_sync_adapter_sync_type", 0));
    }

    @Override // com.google.android.music.sync.common.LoggingThreadedSyncAdapter
    public void onPerformLoggedSync(Account account, Bundle extras, String authority, ContentProviderClient provider, SyncResult syncResult) {
        if (!Feature.get().isNonUiTestSafeDbOperationsAllowed(getContext())) {
            return;
        }
        this.mSyncEventLogger = new SyncEventLogger(Factory.getMusicEventLogger(getContext()), Feature.get().isSyncLoggingEnabled(), getSyncTypeForLogging(extras));
        try {
            try {
                try {
                    this.mSyncActive.set(true);
                    innerPerformSync(extras, authority, provider, syncResult, account);
                } catch (HardSyncException e) {
                    syncResult.stats.numParseExceptions++;
                    Log.i(this.mTag, "Sync failed due to a hard error.", e);
                } catch (SoftSyncException e2) {
                    if (e2.getRetryAfter() != 0) {
                        syncResult.delayUntil = e2.getRetryAfter();
                    }
                    syncResult.stats.numIoExceptions++;
                    Log.i(this.mTag, "Sync failed due to soft error.");
                    if (this.mUseVerboseLogging) {
                        Log.v(this.mTag, e2.getMessage(), e2);
                    }
                }
            } catch (AuthenticatorException e3) {
                syncResult.stats.numAuthExceptions++;
                Log.w(this.mTag, "Sync failed due to an authentication issue.");
                if (this.mUseVerboseLogging) {
                    Log.v(this.mTag, e3.getMessage(), e3);
                }
            }
        } finally {
            this.mSyncActive.set(false);
        }
    }

    void innerPerformSync(Bundle extras, String authority, ContentProviderClient provider, SyncResult syncResult, Account account) throws AuthenticatorException, HardSyncException, SoftSyncException {
        String str = account.name;
        String str2 = account.type;
        if (this.mUseVerboseLogging) {
            String str3 = this.mTag;
            String accountNameToString = PrivacyUtil.accountNameToString(str);
            StringBuilder sb = new StringBuilder(String.valueOf(accountNameToString).length() + 22 + String.valueOf(str2).length());
            sb.append("Commencing sync for ");
            sb.append(accountNameToString);
            sb.append("; ");
            sb.append(str2);
            Log.v(str3, sb.toString());
        }
        if (str == null || str2 == null) {
            syncResult.stats.numAuthExceptions++;
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "The account is either missing a name or type.");
                return;
            }
            return;
        }
        boolean z = false;
        if (extras.getBoolean("initialize", false) && isSyncableStateUnknown(account, authority)) {
            ContentResolver.setIsSyncable(account, authority, 0);
            return;
        }
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(this.mContext, obj);
        try {
            if (!musicPreferences.isValidAccount()) {
                if (musicPreferences.getUpgradeSyncDone()) {
                    if (!Gservices.getBoolean(this.mContext.getContentResolver(), "music_sync_invalid_account", false)) {
                        if (!extras.containsKey("force")) {
                            Log.i(this.mTag, "Skipping invalid account sync.");
                            return;
                        }
                        Log.i(this.mTag, "Allowing manual request to sync invalid account.");
                    }
                    if (extras.containsKey("feed") && !"config-update".equals(extras.getString("feed"))) {
                        Log.i(this.mTag, "Skipping syncing of non-config request for invalid account.");
                        return;
                    }
                } else {
                    Log.i(this.mTag, "Doing one time upgrade sync for invalid account.");
                }
            }
            MusicPreferences.releaseMusicPreferences(obj);
            HashMap<String, Object> newHashMap = Maps.newHashMap();
            onSyncStart(account, this.mContext, newHashMap, extras);
            Object obj2 = new Object();
            MusicPreferences musicPreferences2 = MusicPreferences.getMusicPreferences(this.mContext, obj2);
            try {
                if (!extras.getBoolean("upload", false)) {
                    download(syncResult, account, newHashMap);
                } else if (this.mUseVerboseLogging) {
                    Log.v(this.mTag, "Skipping downstream sync.");
                }
                upload(syncResult, newHashMap);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (!musicPreferences2.getUpgradeSyncDone()) {
                    musicPreferences2.setUpgradeSyncDone(true);
                    musicPreferences2.setLastUpgradeSyncVersion();
                }
                MusicPreferences.releaseMusicPreferences(obj2);
                onSyncEnd(account, this.mContext, newHashMap, true);
            } catch (Throwable th2) {
                th = th2;
                z = true;
                MusicPreferences.releaseMusicPreferences(obj2);
                onSyncEnd(account, this.mContext, newHashMap, z);
                throw th;
            }
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void upload(android.content.SyncResult r6, java.util.HashMap<java.lang.String, java.lang.Object> r7) throws android.accounts.AuthenticatorException, com.google.android.music.sync.common.HardSyncException, com.google.android.music.sync.common.SoftSyncException {
        /*
            r5 = this;
            boolean r0 = r5.mUseVerboseLogging
            if (r0 == 0) goto Lb
            java.lang.String r0 = r5.mTag
            java.lang.String r1 = "Commencing upstream sync."
            com.google.android.music.log.Log.v(r0, r1)
        Lb:
            com.google.android.music.sync.common.AbstractSyncAdapter$UpstreamQueue r0 = new com.google.android.music.sync.common.AbstractSyncAdapter$UpstreamQueue
            r1 = 100
            r0.<init>(r1)
            r1 = 0
            android.content.Context r2 = r5.mContext     // Catch: java.lang.Throwable -> L80
            com.google.android.music.sync.common.UpstreamReader r2 = r5.createUpstreamReader(r0, r2, r7)     // Catch: java.lang.Throwable -> L80
            java.util.concurrent.ExecutorService r3 = r5.mThreadPool     // Catch: java.lang.Throwable -> L80
            java.util.concurrent.Future r2 = r3.submit(r2)     // Catch: java.lang.Throwable -> L80
            android.content.Context r3 = r5.mContext     // Catch: java.lang.Throwable -> L7c
            com.google.android.music.sync.common.UpstreamSender r7 = r5.createUpstreamSender(r0, r3, r7)     // Catch: java.lang.Throwable -> L7c
            java.util.concurrent.ExecutorService r3 = r5.mThreadPool     // Catch: java.lang.Throwable -> L7c
            java.util.concurrent.Future r7 = r3.submit(r7)     // Catch: java.lang.Throwable -> L7c
            boolean r3 = r5.mUseVerboseLogging     // Catch: java.lang.Throwable -> L7a
            if (r3 == 0) goto L38
            java.lang.String r3 = r5.mTag     // Catch: java.lang.Throwable -> L7a
            java.lang.String r4 = "Waiting on upstream reader thread to finish..."
            com.google.android.music.log.Log.v(r3, r4)     // Catch: java.lang.Throwable -> L7a
        L38:
            r5.throwIfFutureTaskFailed(r2, r6)     // Catch: java.lang.Throwable -> L7a
            boolean r2 = r5.mUseVerboseLogging     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L47
            java.lang.String r2 = r5.mTag     // Catch: java.lang.Throwable -> L78
            java.lang.String r3 = "Waiting on upstream merger thread to finish merging..."
            com.google.android.music.log.Log.v(r2, r3)     // Catch: java.lang.Throwable -> L78
        L47:
            r5.throwIfFutureTaskFailed(r7, r6)     // Catch: java.lang.Throwable -> L78
            android.content.SyncStats r6 = r6.stats     // Catch: java.util.concurrent.ExecutionException -> L58 java.lang.InterruptedException -> L61 java.lang.Throwable -> L78
            java.lang.Object r2 = r7.get()     // Catch: java.util.concurrent.ExecutionException -> L58 java.lang.InterruptedException -> L61 java.lang.Throwable -> L78
            com.google.android.music.sync.common.UpstreamSender$UpstreamSenderResult r2 = (com.google.android.music.sync.common.UpstreamSender.UpstreamSenderResult) r2     // Catch: java.util.concurrent.ExecutionException -> L58 java.lang.InterruptedException -> L61 java.lang.Throwable -> L78
            int r2 = r2.mNumConflicts     // Catch: java.util.concurrent.ExecutionException -> L58 java.lang.InterruptedException -> L61 java.lang.Throwable -> L78
            long r2 = (long) r2     // Catch: java.util.concurrent.ExecutionException -> L58 java.lang.InterruptedException -> L61 java.lang.Throwable -> L78
            r6.numConflictDetectedExceptions = r2     // Catch: java.util.concurrent.ExecutionException -> L58 java.lang.InterruptedException -> L61 java.lang.Throwable -> L78
            goto L69
        L58:
            r6 = move-exception
            java.lang.String r2 = r5.mTag     // Catch: java.lang.Throwable -> L78
            java.lang.String r3 = "We cannot get here, as the exception would have detected earlier."
            com.google.android.music.log.Log.wtf(r2, r3, r6)     // Catch: java.lang.Throwable -> L78
            goto L6a
        L61:
            r6 = move-exception
            java.lang.Thread r6 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L78
            r6.interrupt()     // Catch: java.lang.Throwable -> L78
        L69:
        L6a:
            boolean r6 = r5.mUseVerboseLogging
            if (r6 == 0) goto L77
            java.lang.String r6 = r5.mTag
            java.lang.String r7 = "Upstream sync done."
            com.google.android.music.log.Log.v(r6, r7)
        L77:
            return
        L78:
            r6 = move-exception
            goto L82
        L7a:
            r6 = move-exception
            goto L7e
        L7c:
            r6 = move-exception
            r7 = r1
        L7e:
            r1 = r2
            goto L82
        L80:
            r6 = move-exception
            r7 = r1
        L82:
            if (r1 != 0) goto L86
            if (r7 == 0) goto L9a
        L86:
            boolean r2 = r5.mUseVerboseLogging
            if (r2 == 0) goto L91
            java.lang.String r2 = r5.mTag
            java.lang.String r3 = "Error occurred when downloading. Waiting for download threads."
            com.google.android.music.log.Log.v(r2, r3)
        L91:
            r0.kill()
            r5.safeWait(r1)
            r5.safeWait(r7)
        L9a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.sync.common.AbstractSyncAdapter.upload(android.content.SyncResult, java.util.HashMap):void");
    }

    private final void download(SyncResult syncResult, Account account, HashMap<String, Object> protocolState) throws AuthenticatorException, HardSyncException, SoftSyncException {
        Future<?> future;
        Future<?> future2;
        onDownstreamStart(account, protocolState);
        DownstreamFetchQueue downstreamFetchQueue = new DownstreamFetchQueue(100);
        try {
            DownstreamReader createDownstreamReader = createDownstreamReader(downstreamFetchQueue, 100, getContext(), Collections.unmodifiableMap(protocolState));
            future2 = this.mThreadPool.submit(createDownstreamReader);
            try {
                future = this.mThreadPool.submit(createDownstreamMerger(createDownstreamReader.getMergeQueue(), getContext(), protocolState));
                int i = 0;
                while (true) {
                    i++;
                    if (i > 500) {
                        break;
                    }
                    try {
                        if (this.mUseVerboseLogging) {
                            String str = this.mTag;
                            StringBuilder sb = new StringBuilder(27);
                            sb.append("Downstream loop ");
                            sb.append(i);
                            Log.v(str, sb.toString());
                        }
                        if (!fetchDataFromServer(account, downstreamFetchQueue, protocolState)) {
                            break;
                        } else if (hasFutureTaskReportedAnError(future2)) {
                            Log.w(this.mTag, "Bailing on downstream reader thread due to an error.");
                            break;
                        } else if (hasFutureTaskReportedAnError(future)) {
                            Log.w(this.mTag, "Bailing on downstream merger thread due to an error.");
                            break;
                        }
                    }
                }
                if (i > 500) {
                    if (this.mUseVerboseLogging) {
                        Log.v(this.mTag, "Exceeded maximum number of downstream loops.");
                    }
                    syncResult.tooManyRetries = true;
                }
                downstreamFetchQueue.close();
                if (this.mUseVerboseLogging) {
                    Log.v(this.mTag, "Waiting on downstream reader thread to finish...");
                }
                throwIfFutureTaskFailed(future2, syncResult);
                try {
                    if (this.mUseVerboseLogging) {
                        Log.v(this.mTag, "Waiting on downstream merger thread to finish merging...");
                    }
                    throwIfFutureTaskFailed(future, syncResult);
                    onDownstreamComplete(account, protocolState);
                    if (this.mUseVerboseLogging) {
                        Log.v(this.mTag, "Downstream sync complete.");
                    }
                } catch (Throwable th) {
                    th = th;
                    future2 = null;
                    if (future2 != null || future != null) {
                        if (this.mUseVerboseLogging) {
                            Log.v(this.mTag, "Error occurred when dowloading. Waiting for download threads.");
                        }
                        downstreamFetchQueue.kill();
                        safeWait(future2);
                        safeWait(future);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                future = null;
            }
        } catch (Throwable th3) {
            th = th3;
            future = null;
            future2 = null;
        }
    }

    private final void safeWait(Future<?> future) {
        if (future != null) {
            try {
                future.get();
            } catch (Exception e) {
                Log.w(this.mTag, "Exception while waiting for completion.", e);
            }
        }
    }

    private boolean isSyncableStateUnknown(Account account, String authority) {
        return ContentResolver.getIsSyncable(account, authority) < 0;
    }

    private boolean hasFutureTaskReportedAnError(Future<?> future) {
        try {
            if (future.isDone()) {
                future.get();
            }
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (ExecutionException e2) {
            return true;
        }
    }

    private void throwIfFutureTaskFailed(Future<?> future, SyncResult result) throws AuthenticatorException, HardSyncException, SoftSyncException {
        try {
            future.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof ServiceUnavailableException) {
                ServiceUnavailableException serviceUnavailableException = (ServiceUnavailableException) ServiceUnavailableException.class.cast(cause);
                if (serviceUnavailableException.getRetryAfter() != 0) {
                    result.delayUntil = serviceUnavailableException.getRetryAfter();
                }
                throw new SoftSyncException(serviceUnavailableException);
            } else if (cause instanceof IOException) {
                throw new SoftSyncException(cause);
            } else {
                if (cause instanceof SoftSyncException) {
                    throw ((SoftSyncException) SoftSyncException.class.cast(cause));
                }
                if (cause instanceof AuthenticatorException) {
                    throw new AuthenticatorException(cause);
                }
                throw new HardSyncException(cause);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class DownstreamFetchQueue extends ClosableBlockingQueue<QueueableSyncEntity> {
        public DownstreamFetchQueue(int capacity) {
            super(capacity);
        }
    }

    /* loaded from: classes2.dex */
    public static class DownstreamMergeQueueEntry extends Pair<QueueableSyncEntity, QueueableSyncEntity> {
        public DownstreamMergeQueueEntry(QueueableSyncEntity e1, QueueableSyncEntity e2) {
            super(e1, e2);
        }
    }

    /* loaded from: classes2.dex */
    public static class DownstreamMergeQueue extends ClosableBlockingQueue<DownstreamMergeQueueEntry> {
        public DownstreamMergeQueue(int capacity) {
            super(capacity);
        }
    }

    /* loaded from: classes2.dex */
    public static class UpstreamQueue extends ClosableBlockingQueue<QueueableSyncEntity> {
        public UpstreamQueue(int capacity) {
            super(capacity);
        }
    }
}
