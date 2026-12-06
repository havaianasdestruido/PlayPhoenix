package com.google.android.music.sync.common;

import android.accounts.AuthenticatorException;
import com.google.android.music.sync.common.AbstractSyncAdapter;
import com.google.android.music.utils.DebugUtils;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public abstract class DownstreamMerger implements Callable<Void> {
    protected int mMaxBlockSize;
    protected final AbstractSyncAdapter.DownstreamMergeQueue mMergeQueue;
    protected final String mTag;
    private final boolean useVerboseLogging = DebugUtils.isLoggable(DebugUtils.MusicTag.SYNC);

    public abstract void onEndMergeBlock(boolean isBlockMergeSuccessful) throws AuthenticatorException, HardSyncException, SoftSyncException;

    public abstract void onStartMergeBlock() throws AuthenticatorException, HardSyncException, SoftSyncException;

    public abstract void processMergeItem(QueueableSyncEntity serverEntity, QueueableSyncEntity clientEntity) throws AuthenticatorException, HardSyncException, SoftSyncException;

    public DownstreamMerger(AbstractSyncAdapter.DownstreamMergeQueue mergeQueue, int maxBlockSize, String logTag) {
        this.mMergeQueue = mergeQueue;
        this.mMaxBlockSize = maxBlockSize;
        this.mTag = logTag;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Void call() throws com.google.android.music.sync.common.HardSyncException, com.google.android.music.sync.common.SoftSyncException, android.accounts.AuthenticatorException {
        /*
            r8 = this;
            java.lang.String r0 = "Downstream merger thread exiting."
        L2:
            r1 = 0
            r2 = 1
            com.google.android.music.sync.common.AbstractSyncAdapter$DownstreamMergeQueue r3 = r8.mMergeQueue     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            int r4 = r8.mMaxBlockSize     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            java.util.ArrayList r3 = r3.take(r4)     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            int r4 = r3.size()     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            boolean r5 = r8.useVerboseLogging     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            if (r5 == 0) goto L31
            java.lang.String r5 = r8.mTag     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            r6 = 54
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            java.lang.String r6 = "Pulled block of size "
            r7.append(r6)     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            r7.append(r4)     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            java.lang.String r6 = " from the merge queue."
            r7.append(r6)     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            android.util.Log.v(r5, r6)     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
        L31:
            if (r4 != 0) goto L4a
            boolean r3 = r8.useVerboseLogging     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            if (r3 == 0) goto L3e
            java.lang.String r3 = r8.mTag     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            java.lang.String r4 = "Merge queue empty.  Exiting. "
            android.util.Log.v(r3, r4)     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
        L3e:
            boolean r1 = r8.useVerboseLogging
            if (r1 == 0) goto L48
            java.lang.String r1 = r8.mTag
            android.util.Log.v(r1, r0)
        L48:
            r0 = 0
            return r0
        L4a:
            r8.onStartMergeBlock()     // Catch: java.lang.Throwable -> L70
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L70
        L52:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L70
            if (r4 == 0) goto L6a
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L70
            com.google.android.music.sync.common.AbstractSyncAdapter$DownstreamMergeQueueEntry r4 = (com.google.android.music.sync.common.AbstractSyncAdapter.DownstreamMergeQueueEntry) r4     // Catch: java.lang.Throwable -> L70
            F r5 = r4.first     // Catch: java.lang.Throwable -> L70
            com.google.android.music.sync.common.QueueableSyncEntity r5 = (com.google.android.music.sync.common.QueueableSyncEntity) r5     // Catch: java.lang.Throwable -> L70
            S r4 = r4.second     // Catch: java.lang.Throwable -> L70
            com.google.android.music.sync.common.QueueableSyncEntity r4 = (com.google.android.music.sync.common.QueueableSyncEntity) r4     // Catch: java.lang.Throwable -> L70
            r8.processMergeItem(r5, r4)     // Catch: java.lang.Throwable -> L70
            goto L52
        L6a:
            r8.onEndMergeBlock(r2)     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            goto L2
        L70:
            r3 = move-exception
            r8.onEndMergeBlock(r1)     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
            throw r3     // Catch: java.lang.Throwable -> L75 java.lang.RuntimeException -> L77 java.lang.InterruptedException -> L9f
        L75:
            r2 = move-exception
            goto Lac
        L77:
            r1 = move-exception
            java.lang.String r3 = "Merger thread threw an unknown error.  Bailing. "
            java.lang.String r4 = r1.getLocalizedMessage()     // Catch: java.lang.Throwable -> La9
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> La9
            int r5 = r4.length()     // Catch: java.lang.Throwable -> La9
            if (r5 == 0) goto L8e
            java.lang.String r3 = r3.concat(r4)     // Catch: java.lang.Throwable -> La9
            goto L94
        L8e:
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> La9
            r4.<init>(r3)     // Catch: java.lang.Throwable -> La9
            r3 = r4
        L94:
            java.lang.String r4 = r8.mTag     // Catch: java.lang.Throwable -> La9
            android.util.Log.wtf(r4, r3, r1)     // Catch: java.lang.Throwable -> La9
            com.google.android.music.sync.common.HardSyncException r4 = new com.google.android.music.sync.common.HardSyncException     // Catch: java.lang.Throwable -> La9
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> La9
            throw r4     // Catch: java.lang.Throwable -> La9
        L9f:
            r1 = move-exception
            com.google.android.music.sync.common.SoftSyncException r3 = new com.google.android.music.sync.common.SoftSyncException     // Catch: java.lang.Throwable -> La9
            java.lang.String r4 = "Downstream merger thread interrupted.  Bailing. "
            r3.<init>(r4, r1)     // Catch: java.lang.Throwable -> La9
            throw r3     // Catch: java.lang.Throwable -> La9
        La9:
            r1 = move-exception
            r2 = r1
            r1 = 1
        Lac:
            if (r1 == 0) goto Lb3
            com.google.android.music.sync.common.AbstractSyncAdapter$DownstreamMergeQueue r1 = r8.mMergeQueue
            r1.kill()
        Lb3:
            boolean r1 = r8.useVerboseLogging
            if (r1 == 0) goto Lbc
            java.lang.String r1 = r8.mTag
            android.util.Log.v(r1, r0)
        Lbc:
            goto Lbe
        Lbd:
            throw r2
        Lbe:
            goto Lbd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.sync.common.DownstreamMerger.call():java.lang.Void");
    }
}
