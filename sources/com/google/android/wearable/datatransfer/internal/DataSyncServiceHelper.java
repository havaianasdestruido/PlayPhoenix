package com.google.android.wearable.datatransfer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.gms.wearable.Wearable;
import com.google.android.wearable.datatransfer.DataSyncService;
import com.google.android.wearable.datatransfer.SplitCapabilityListenerService;
import com.google.android.wearable.datatransfer.WearableDataApiClient;
import com.google.android.wearable.datatransfer.internal.BatteryPolicy;
import com.google.android.wearable.datatransfer.internal.DataSyncer;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class DataSyncServiceHelper {
    private final DataSyncAlarmScheduler mAlarmScheduler;
    private final GoogleApiClient mApiClient;
    private final BatteryPolicy mBatteryPolicy;
    private final SplitCapabilityListenerService.Enabler mCapabilityListenerServiceEnabler;
    private final WearableDataApiClient mClient;
    private final Clock mClock;
    private final PeerProvider mPeerProvider;
    private final SharedPreferences mPreferences;
    private final RetryPolicy mRetryPolicy;
    private final SharedBatteryStatusUpdater mSharedBatteryStatusUpdater;
    private static final long MIN_DELAY_BEFORE_ALARM = TimeUnit.SECONDS.toMillis(10);
    private static final long BATTERY_STATUS_EXPIRATION_TIME_MS = TimeUnit.MINUTES.toMillis(10);
    private final Object mLock = new Object();
    private Integer mSyncStateFlags = null;
    private final ConcurrentMap<File, DataSyncer> mDataSyncers = new ConcurrentHashMap();
    private final ExecutorService mDataSyncersThreadPool = Executors.newFixedThreadPool(2, new CustomThreadFactory("DataSyncer"));
    private final ExecutorService mProcessingExecutor = Executors.newSingleThreadExecutor(new CustomThreadFactory("DataSyncServiceHelper"));

    /* loaded from: classes2.dex */
    public interface CompletionListener {
        void onIntentProcessed(boolean runInBackground);
    }

    public static void startService(Context context) {
        if (context.startService(getStartIntent(context)) == null) {
            Log.w("DataSyncServiceHelper", "Failed to start DataSyncService, which is needed for DataSyncApi");
        }
    }

    public static void startWithMessage(Context context, MessageEvent message) {
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.wearable.datatransfer.MESSAGE_PATH", message.getPath());
        if (context.startService(getStartIntent(context).putExtras(bundle)) == null) {
            Log.w("DataSyncServiceHelper", "Failed to start DataSyncService, which is needed for DataSyncApi");
        }
    }

    public static void startWithBatteryUpdate(Context context, String batteryUpdateAction) {
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.wearable.datatransfer.BATTERY_UPDATE", batteryUpdateAction);
        if (context.startService(getStartIntent(context).putExtras(bundle)) == null) {
            Log.w("DataSyncServiceHelper", "Failed to start DataSyncService, which is needed for DataSyncApi");
        }
    }

    public static Intent getStartIntent(Context context) {
        return new Intent("com.google.android.wearable.datatransfer.UPDATE", null, context, DataSyncService.class);
    }

    public static boolean isServiceRegistered(Context context) {
        return Utils.isServiceRegistered(context, DataSyncService.class);
    }

    public static DataSyncServiceHelper newInstance(Context context, RetryPolicy retryPolicy, BatteryPolicy batteryPolicy) {
        GoogleApiClient build = new GoogleApiClient.Builder(context).addApi(Wearable.API).build();
        ClockImpl clockImpl = new ClockImpl();
        return new DataSyncServiceHelper(build, new WearableDataApiClient(context), new DefaultPeerProvider(), new SharedBatteryStatusUpdaterImpl(context, clockImpl), clockImpl, retryPolicy, batteryPolicy, new DataSyncAlarmSchedulerImpl(context), SplitCapabilityListenerService.getEnabler(context), getDataSyncPrefs(context));
    }

    DataSyncServiceHelper(GoogleApiClient apiClient, WearableDataApiClient client, PeerProvider peerProvider, SharedBatteryStatusUpdater sharedBatteryStatusUpdater, Clock clock, RetryPolicy retryPolicy, BatteryPolicy batteryPolicy, DataSyncAlarmScheduler alarmScheduler, SplitCapabilityListenerService.Enabler capabilityListenerServiceEnabler, SharedPreferences preferences) {
        this.mApiClient = (GoogleApiClient) Preconditions.checkNotNull(apiClient, "apiClient");
        this.mClient = (WearableDataApiClient) Preconditions.checkNotNull(client, "client");
        this.mPeerProvider = (PeerProvider) Preconditions.checkNotNull(peerProvider, "peerProvider");
        this.mSharedBatteryStatusUpdater = (SharedBatteryStatusUpdater) Preconditions.checkNotNull(sharedBatteryStatusUpdater, "sharedBatteryStatusUpdater");
        this.mClock = (Clock) Preconditions.checkNotNull(clock, "clock");
        this.mRetryPolicy = (RetryPolicy) Preconditions.checkNotNull(retryPolicy, "retryPolicy");
        this.mBatteryPolicy = (BatteryPolicy) Preconditions.checkNotNull(batteryPolicy, "batteryPolicy");
        this.mAlarmScheduler = (DataSyncAlarmScheduler) Preconditions.checkNotNull(alarmScheduler, "alarmScheduler");
        this.mCapabilityListenerServiceEnabler = (SplitCapabilityListenerService.Enabler) Preconditions.checkNotNull(capabilityListenerServiceEnabler, "capabilityListenerServiceEnabler");
        this.mPreferences = (SharedPreferences) Preconditions.checkNotNull(preferences, "preferences");
        this.mApiClient.connect();
        this.mClient.connect();
    }

    public void onIntentReceived(Intent intent, CompletionListener listener) {
        this.mProcessingExecutor.execute(new IntentProcessor(intent, listener));
    }

    public void onStopped() {
        this.mClient.disconnect();
        this.mApiClient.disconnect();
    }

    public static boolean isHandledMessagePath(String path) {
        return "com.google.android.wearable.datatransfer.BATTERY_STATUS_POKE".equals(path);
    }

    public static boolean isHandledDataItemPath(String path) {
        return "/com.google.android.wearable.datatransfer.BATTERY_STATUS".equals(path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0150 A[Catch: all -> 0x01a9, TryCatch #2 {all -> 0x01a9, blocks: (B:38:0x00f4, B:40:0x00f8, B:41:0x00fc, B:43:0x0102, B:45:0x0108, B:48:0x0117, B:49:0x0120, B:51:0x0129, B:54:0x0137, B:56:0x013b, B:58:0x0149, B:60:0x0150, B:63:0x016f, B:64:0x0175, B:61:0x0168), top: B:89:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0168 A[Catch: all -> 0x01a9, TryCatch #2 {all -> 0x01a9, blocks: (B:38:0x00f4, B:40:0x00f8, B:41:0x00fc, B:43:0x0102, B:45:0x0108, B:48:0x0117, B:49:0x0120, B:51:0x0129, B:54:0x0137, B:56:0x013b, B:58:0x0149, B:60:0x0150, B:63:0x016f, B:64:0x0175, B:61:0x0168), top: B:89:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016f A[Catch: all -> 0x01a9, TryCatch #2 {all -> 0x01a9, blocks: (B:38:0x00f4, B:40:0x00f8, B:41:0x00fc, B:43:0x0102, B:45:0x0108, B:48:0x0117, B:49:0x0120, B:51:0x0129, B:54:0x0137, B:56:0x013b, B:58:0x0149, B:60:0x0150, B:63:0x016f, B:64:0x0175, B:61:0x0168), top: B:89:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0175 A[Catch: all -> 0x01a9, TRY_LEAVE, TryCatch #2 {all -> 0x01a9, blocks: (B:38:0x00f4, B:40:0x00f8, B:41:0x00fc, B:43:0x0102, B:45:0x0108, B:48:0x0117, B:49:0x0120, B:51:0x0129, B:54:0x0137, B:56:0x013b, B:58:0x0149, B:60:0x0150, B:63:0x016f, B:64:0x0175, B:61:0x0168), top: B:89:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0184 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void processIntent(android.content.Intent r22, com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.CompletionListener r23) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.processIntent(android.content.Intent, com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper$CompletionListener):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045 A[Catch: all -> 0x0060, TryCatch #0 {, blocks: (B:7:0x0023, B:9:0x0027, B:10:0x002d, B:12:0x0031, B:17:0x003d, B:19:0x0045, B:20:0x0048), top: B:30:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void updateSyncStateFlags(int r4) {
        /*
            r3 = this;
            java.lang.String r0 = "DataSyncServiceHelper"
            boolean r0 = com.google.android.wearable.datatransfer.internal.DebugLog.isLoggable(r0)
            if (r0 == 0) goto L20
            r0 = 38
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "Updating syncStateFlags to "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "DataSyncServiceHelper"
            android.util.Log.d(r1, r0)
        L20:
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            java.lang.Integer r1 = r3.mSyncStateFlags     // Catch: java.lang.Throwable -> L60
            if (r1 != 0) goto L2d
            java.lang.Integer r1 = r3.getSyncStateFlagsPref()     // Catch: java.lang.Throwable -> L60
            r3.mSyncStateFlags = r1     // Catch: java.lang.Throwable -> L60
        L2d:
            java.lang.Integer r1 = r3.mSyncStateFlags     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto L3c
            java.lang.Integer r1 = r3.mSyncStateFlags     // Catch: java.lang.Throwable -> L60
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L60
            if (r1 == r4) goto L3a
            goto L3c
        L3a:
            r1 = 0
            goto L3d
        L3c:
            r1 = 1
        L3d:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L60
            r3.mSyncStateFlags = r2     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto L48
            r3.setSyncStateFlagsPref(r4)     // Catch: java.lang.Throwable -> L60
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto L5f
            com.google.android.wearable.datatransfer.internal.ServiceDataSyncListener r0 = new com.google.android.wearable.datatransfer.internal.ServiceDataSyncListener
            com.google.android.wearable.datatransfer.WearableDataApiClient r1 = r3.mClient
            r0.<init>(r1)
            boolean r1 = com.google.android.wearable.datatransfer.DataSyncApi.SyncStateFlags.isSyncing(r4)
            if (r1 == 0) goto L5c
            r0.onSyncingStarted()
            goto L5f
        L5c:
            r0.onSyncingStopped(r4)
        L5f:
            return
        L60:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L60
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.updateSyncStateFlags(int):void");
    }

    private List<DataSyncRequest> getSchedulableRequests(long currentTimeMillis) {
        return this.mClient.getDataSyncDatabase().getSchedulableRequests(currentTimeMillis, this.mRetryPolicy.retryMaxDelayMillis * 2);
    }

    private int computeSyncStateFlagsForRequests(List<DataSyncRequest> requests, Set<String> connectedNodes, Set<String> connectedNodesWithLowBattery, boolean filterRequests) {
        if (requests.isEmpty()) {
            return 0;
        }
        Iterator<DataSyncRequest> it = requests.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            DataSyncRequest next = it.next();
            if (!connectedNodes.contains(next.remoteNodeId)) {
                if (filterRequests) {
                    it.remove();
                }
                z2 = true;
            } else if (connectedNodesWithLowBattery.contains(next.remoteNodeId)) {
                if (filterRequests) {
                    it.remove();
                }
                z3 = true;
            } else {
                z = true;
            }
        }
        if (z) {
            return 0;
        }
        int i = z2 ? 4 : 0;
        if (z3) {
            return i | 8;
        }
        return i;
    }

    private int computeSyncStateFlags(BatteryPolicy.Decision batteryPolicyDecision, List<DataSyncRequest> schedulableRequests, Set<String> connectedNodes, Set<String> connectedNodesWithLowBattery) {
        int i;
        if (this.mClient.getDataSyncDatabase().getQueueSize() != 0) {
            i = 0;
        } else {
            i = 1;
        }
        if (!batteryPolicyDecision.shouldSync) {
            i |= 2;
        }
        return computeSyncStateFlagsForRequests(schedulableRequests, connectedNodes, connectedNodesWithLowBattery, false) | i;
    }

    private void startDataSyncer(DataSyncRequest dataSyncRequest) {
        String valueOf = String.valueOf(dataSyncRequest.targetFile);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
        sb.append("starting syncing of ");
        sb.append(valueOf);
        Log.d("DataSyncServiceHelper", sb.toString());
        ServiceDataSyncListener serviceDataSyncListener = new ServiceDataSyncListener(this.mClient);
        DataSyncer dataSyncer = new DataSyncer(this.mApiClient, this.mClient, dataSyncRequest, this.mPeerProvider, this.mRetryPolicy);
        if (this.mDataSyncers.putIfAbsent(dataSyncRequest.targetFile, dataSyncer) != null) {
            Log.w("DataSyncServiceHelper", "operation should not be already be started");
            return;
        }
        this.mDataSyncersThreadPool.execute(new CallbackFutureTask(dataSyncer, dataSyncRequest, serviceDataSyncListener));
    }

    private void stopDataSyncer(File localTargetFile) {
        String valueOf = String.valueOf(localTargetFile);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
        sb.append("stopping syncing of ");
        sb.append(valueOf);
        Log.d("DataSyncServiceHelper", sb.toString());
        DataSyncer dataSyncer = this.mDataSyncers.get(localTargetFile);
        if (dataSyncer == null) {
            Log.w("DataSyncServiceHelper", "attempted to stop transfer that is not ongoing");
        } else {
            dataSyncer.cancel();
        }
    }

    private void pokeNodesWithOldBatteryStatus(Map<String, SharedBatteryStatus> batteryStatuses, Collection<String> nodesNotAcceptingConnections) {
        logNodesNotAcceptingConnections(nodesNotAcceptingConnections);
        for (String str : nodesNotAcceptingConnections) {
            if (batteryStatuses.get(str).timestamp < this.mClock.getCurrentTimeMillis() - BATTERY_STATUS_EXPIRATION_TIME_MS) {
                this.mSharedBatteryStatusUpdater.sendBatteryStatusPoke(this.mApiClient, str);
            }
        }
    }

    private Integer getSyncStateFlagsPref() {
        if (!this.mPreferences.contains("sync_state_flags")) {
            return null;
        }
        return Integer.valueOf(this.mPreferences.getInt("sync_state_flags", 0));
    }

    private void setSyncStateFlagsPref(int syncStateFlags) {
        this.mPreferences.edit().putInt("sync_state_flags", syncStateFlags).apply();
    }

    private static void logNodesNotAcceptingConnections(Collection<String> nodesNotAcceptingConnections) {
        if (nodesNotAcceptingConnections.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("The following nodes are not accepting connections:\n");
        for (String str : nodesNotAcceptingConnections) {
            sb.append("    ");
            sb.append(str);
            sb.append("\n");
        }
        Log.i("DataSyncServiceHelper", sb.toString());
    }

    private static SharedPreferences getDataSyncPrefs(Context context) {
        return context.getSharedPreferences("DataSyncApiPrefs", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class IntentProcessor implements Runnable {
        private final Intent mIntent;
        private final CompletionListener mListener;

        public IntentProcessor(Intent intent, CompletionListener listener) {
            this.mIntent = (Intent) Preconditions.checkNotNull(intent, "intent");
            this.mListener = (CompletionListener) Preconditions.checkNotNull(listener, "listener");
        }

        @Override // java.lang.Runnable
        public void run() {
            DataSyncServiceHelper.this.processIntent(this.mIntent, this.mListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CallbackFutureTask extends FutureTask<DataSyncer.Result> {
        private final DataSyncListener mListener;
        private final DataSyncRequest mRequest;

        CallbackFutureTask(DataSyncer syncer, DataSyncRequest request, DataSyncListener listener) {
            super(syncer);
            this.mRequest = request;
            this.mListener = listener;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0090 A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #6 {all -> 0x00ad, blocks: (B:31:0x008a, B:33:0x0090), top: B:42:0x008a }] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
        @Override // java.util.concurrent.FutureTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        protected void done() {
            /*
                r11 = this;
                java.lang.String r0 = "Failed to handle syncer completion"
                java.lang.String r1 = "DataSyncServiceHelper"
                r2 = 8
                r3 = 1
                r4 = 0
                r5 = 0
                java.lang.Object r6 = r11.get()     // Catch: java.lang.Throwable -> L63 java.util.concurrent.ExecutionException -> L66 java.lang.InterruptedException -> L74 java.util.concurrent.CancellationException -> L86
                com.google.android.wearable.datatransfer.internal.DataSyncer$Result r6 = (com.google.android.wearable.datatransfer.internal.DataSyncer.Result) r6     // Catch: java.lang.Throwable -> L63 java.util.concurrent.ExecutionException -> L66 java.lang.InterruptedException -> L74 java.util.concurrent.CancellationException -> L86
                com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper r5 = com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.this     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                java.util.concurrent.ConcurrentMap r5 = com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.access$100(r5)     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                com.google.android.wearable.datatransfer.internal.DataSyncRequest r7 = r11.mRequest     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                java.io.File r7 = r7.targetFile     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                r5.remove(r7)     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                boolean r5 = r6.success     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                if (r5 == 0) goto L36
                com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper r5 = com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.this     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                com.google.android.wearable.datatransfer.WearableDataApiClient r5 = com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.access$200(r5)     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                com.google.android.wearable.datatransfer.internal.DataSyncDatabase r5 = r5.getDataSyncDatabase()     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                com.google.android.wearable.datatransfer.internal.DataSyncRequest r7 = r11.mRequest     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                java.io.File r7 = r7.targetFile     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                r5.removeRequest(r7)     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                r11.notifySuccess()     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                goto L5c
            L36:
                boolean r5 = r6.permanentFailure     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                if (r5 == 0) goto L53
                com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper r5 = com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.this     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                com.google.android.wearable.datatransfer.WearableDataApiClient r5 = com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.access$200(r5)     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                com.google.android.wearable.datatransfer.internal.DataSyncDatabase r5 = r5.getDataSyncDatabase()     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                com.google.android.wearable.datatransfer.internal.DataSyncRequest r7 = r11.mRequest     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                java.io.File r7 = r7.targetFile     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                r5.removeRequest(r7)     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                int r5 = r6.commonStatusCode     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                int r7 = r6.appStatusCode     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                r11.notifyFailure(r5, r7)     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                goto L5c
            L53:
                com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper r5 = com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.this     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                com.google.android.wearable.datatransfer.WearableDataApiClient r5 = com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.access$200(r5)     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
                r5.startDataSyncServiceIfPresent()     // Catch: java.util.concurrent.ExecutionException -> L5d java.lang.InterruptedException -> L5f java.util.concurrent.CancellationException -> L61 java.lang.Throwable -> L63
            L5c:
                goto L89
            L5d:
                r5 = move-exception
                goto L6a
            L5f:
                r5 = move-exception
                goto L78
            L61:
                r5 = move-exception
                goto L88
            L63:
                r3 = move-exception
                r5 = 0
                goto Lae
            L66:
                r6 = move-exception
                r10 = r6
                r6 = r5
                r5 = r10
            L6a:
                java.lang.String r7 = "Uncaught exception in DataSyncer"
                android.util.Log.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L63
                r11.notifyFailure(r2, r4)     // Catch: java.lang.Throwable -> L63
                r5 = 1
                goto L8a
            L74:
                r6 = move-exception
                r10 = r6
                r6 = r5
                r5 = r10
            L78:
                java.lang.String r7 = "Getting syncer result was interrupted (?!)"
                android.util.Log.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L63
                java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L63
                r5.interrupt()     // Catch: java.lang.Throwable -> L63
                r5 = 0
                goto L8a
            L86:
                r6 = move-exception
                r6 = r5
            L88:
            L89:
                r5 = 1
            L8a:
                boolean r7 = com.google.android.wearable.datatransfer.internal.DebugLog.isLoggable(r1)     // Catch: java.lang.Throwable -> Lad
                if (r7 == 0) goto La4
                java.lang.String r7 = "DataSyncer with targetFile = %s is finished. result = %s"
                r8 = 2
                java.lang.Object[] r8 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> Lad
                com.google.android.wearable.datatransfer.internal.DataSyncRequest r9 = r11.mRequest     // Catch: java.lang.Throwable -> Lad
                java.io.File r9 = r9.targetFile     // Catch: java.lang.Throwable -> Lad
                r8[r4] = r9     // Catch: java.lang.Throwable -> Lad
                r8[r3] = r6     // Catch: java.lang.Throwable -> Lad
                java.lang.String r3 = java.lang.String.format(r7, r8)     // Catch: java.lang.Throwable -> Lad
                android.util.Log.d(r1, r3)     // Catch: java.lang.Throwable -> Lad
            La4:
                if (r5 != 0) goto Lac
                android.util.Log.e(r1, r0)
                r11.notifyFailure(r2, r4)
            Lac:
                return
            Lad:
                r3 = move-exception
            Lae:
                if (r5 != 0) goto Lb6
                android.util.Log.e(r1, r0)
                r11.notifyFailure(r2, r4)
            Lb6:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.CallbackFutureTask.done():void");
        }

        private void notifySuccess() {
            this.mListener.onDataSyncCompleted(this.mRequest.remoteNodeId, this.mRequest.path, this.mRequest.targetFile);
        }

        private void notifyFailure(int commonStatusCode, int appStatusCode) {
            this.mListener.onDataSyncFailed(this.mRequest.remoteNodeId, this.mRequest.path, this.mRequest.targetFile, commonStatusCode, appStatusCode);
        }
    }
}
