package com.google.android.music.download.keepon;

import android.accounts.Account;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.IBinder;
import android.support.v4.app.NotificationCompat;
import android.support.v4.content.ContextCompat;
import android.support.v4.content.res.ResourcesCompat;
import android.text.TextUtils;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.art.ArtDescriptorFactory;
import com.google.android.music.art.ArtResolver;
import com.google.android.music.download.DisableReason;
import com.google.android.music.download.EncapsulatedBroadcastReceiver;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.TrackDownloadQueueManager;
import com.google.android.music.download.cache.TrackCacheManager;
import com.google.android.music.download.keepon.Keepon2Worker;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.service.ForegroundService;
import com.google.android.music.store.KeeponNotificationInfo;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.Store;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.SystemUtils;

/* loaded from: classes2.dex */
public class KeeponSchedulingService2 extends ForegroundService implements Keepon2Worker.Callback<Integer> {
    static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private Clock mClock;
    private NotificationCompat.Builder mDownloadProgressNotificationBuilder;
    private KeeponNotificationInfo mInfo;
    private long mLastProgressUpdateMillis;
    private MusicPreferences mMusicPreferences;
    private NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private NetworkPolicyMonitor mNetworkPolicyMonitor;
    private NotificationManager mNotificationManager;
    private Runnable mQueuedNotificationRunnable;
    private PendingIntent mResumeKeeponPendingIntent;
    private Keepon2Worker<Integer> mWorker;
    private volatile boolean mUserInitiated = false;
    private volatile boolean mShowConnectivityError = false;
    private final NetworkConnectivityMonitor.NetworkChangedListener mNetworkChangeListener = new NetworkConnectivityMonitor.NetworkChangedListener() { // from class: com.google.android.music.download.keepon.KeeponSchedulingService2.1
        @Override // com.google.android.music.net.NetworkConnectivityMonitor.NetworkChangedListener
        public void onNetworkChange() {
            DisableReason disableReason;
            if (!KeeponSchedulingService2.this.mNetworkPolicyMonitor.isDownloadingAvailable()) {
                Keepon2Worker keepon2Worker = KeeponSchedulingService2.this.mWorker;
                if (KeeponSchedulingService2.this.mMusicPreferences.isOfflineDLOnlyOnWifi() && !KeeponSchedulingService2.this.mNetworkConnectivityMonitor.isUnmeteredWifiOrEthernetConnected()) {
                    disableReason = DisableReason.HIGH_SPEED_LOST;
                } else {
                    disableReason = DisableReason.CONNECTIVITY_LOST;
                }
                keepon2Worker.sendStopDownloadsMessage(disableReason);
            }
        }
    };
    private final SharedPreferences.OnSharedPreferenceChangeListener mPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.music.download.keepon.KeeponSchedulingService2.2
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
            if (KeeponSchedulingService2.this.mMusicPreferences.isKeepOnDownloadingPaused()) {
                KeeponSchedulingService2.this.mWorker.sendStopDownloadsMessage(DisableReason.DOWNLOAD_PAUSED);
            }
        }
    };
    private final Runnable enableStartupReceiverRunnable = new Runnable() { // from class: com.google.android.music.download.keepon.KeeponSchedulingService2$$Lambda$0
        private final KeeponSchedulingService2 arg$1;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.arg$1 = KeeponSchedulingService2.this;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.arg$1.lambda$new$0$KeeponSchedulingService2();
        }
    };
    private final Runnable disableStartupReceiverRunnable = new Runnable() { // from class: com.google.android.music.download.keepon.KeeponSchedulingService2$$Lambda$1
        private final KeeponSchedulingService2 arg$1;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.arg$1 = KeeponSchedulingService2.this;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.arg$1.lambda$new$1$KeeponSchedulingService2();
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$KeeponSchedulingService2() {
        if (LOGV) {
            Log.d("KeeponService2", "Enabled startup receiver");
        }
        getPackageManager().setComponentEnabledSetting(new ComponentName(this, StaticResumeKeeponReceiver.class), 1, 1);
        if (Build.VERSION.SDK_INT >= 23) {
            if (LOGV) {
                Log.d("KeeponService2", "Enabled network callback");
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
            NetworkRequest.Builder addCapability = new NetworkRequest.Builder().addCapability(12);
            if (this.mMusicPreferences.isOfflineDLOnlyOnWifi()) {
                addCapability.addTransportType(1);
                addCapability.addTransportType(3);
            }
            connectivityManager.registerNetworkCallback(addCapability.build(), this.mResumeKeeponPendingIntent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$1$KeeponSchedulingService2() {
        if (LOGV) {
            Log.d("KeeponService2", "Disabled startup receiver");
        }
        getPackageManager().setComponentEnabledSetting(new ComponentName(this, StaticResumeKeeponReceiver.class), 2, 1);
        if (Build.VERSION.SDK_INT >= 23) {
            if (LOGV) {
                Log.d("KeeponService2", "Disabled network callback");
            }
            ((ConnectivityManager) getSystemService("connectivity")).unregisterNetworkCallback(this.mResumeKeeponPendingIntent);
        }
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onCreate() {
        super.onCreate();
        injectDependencies();
        this.mNotificationManager = (NotificationManager) getSystemService("notification");
        this.mDownloadProgressNotificationBuilder = createNotificationBuilder().setOngoing(true);
        this.mInfo = new KeeponNotificationInfo();
        if (Build.VERSION.SDK_INT >= 23) {
            this.mResumeKeeponPendingIntent = PendingIntent.getBroadcast(this, 0, new Intent(this, StaticResumeKeeponReceiver.class), 134217728);
        }
    }

    private void injectDependencies() {
        if (this.mClock == null) {
            this.mClock = Factory.getClock();
        }
        if (this.mMusicPreferences == null) {
            this.mMusicPreferences = Factory.getMusicPreferences(this);
        }
        if (this.mNetworkConnectivityMonitor == null) {
            this.mNetworkConnectivityMonitor = Factory.getNetworkConnectivityMonitor(this);
        }
        if (this.mNetworkPolicyMonitor == null) {
            this.mNetworkPolicyMonitor = Factory.getNetworkPolicyMonitor(this);
        }
        ArtResolver artResolver = Factory.getArtResolver(this);
        ArtDescriptorFactory artDescriptorFactory = Factory.getArtDescriptorFactory();
        TrackDownloadQueueManager trackDownloadQueueManager = Factory.getTrackDownloadQueueManager(this);
        TrackCacheManager trackCacheManager = Factory.getTrackCacheManager(this);
        Store store = Store.getInstance(this);
        this.mWorker = new Keepon2Worker<>(this, this, trackCacheManager, trackDownloadQueueManager, store, this.mMusicPreferences, new KeeponUtils(store), artResolver, artDescriptorFactory);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (LOGV) {
            String intentToString = DebugUtils.intentToString(intent);
            StringBuilder sb = new StringBuilder(String.valueOf(intentToString).length() + 42);
            sb.append("onStartCommand startId=");
            sb.append(startId);
            sb.append(" intent=");
            sb.append(intentToString);
            Log.v("KeeponService2", sb.toString());
        }
        disableStartupReceiver();
        if (!isForeground()) {
            startForegroundService(10, createNotificationBuilder().setTicker(getString(R.string.notification_downloading_starting)).setContentTitle(getString(R.string.notification_downloading_offline_mixed_content)).setContentIntent(getContentIntent()).build());
            this.mNetworkConnectivityMonitor.registerNetworkChangeListener(this.mNetworkChangeListener);
            this.mMusicPreferences.registerOnSharedPreferenceChangeListener(this.mPreferenceChangeListener);
        }
        if (intent == null) {
            Log.wtf("KeeponService2", "Got null intent", new Throwable());
            stopSelf(startId);
            stopForegroundService(true);
            return 3;
        }
        if (intent.getBooleanExtra("userInitiated", false)) {
            this.mUserInitiated = true;
        }
        this.mWorker.initialize(Integer.valueOf(startId));
        return 3;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onDestroy() {
        this.mNetworkConnectivityMonitor.unregisterNetworkChangeListener(this.mNetworkChangeListener);
        this.mMusicPreferences.unregisterOnSharedPreferenceChangeListener(this.mPreferenceChangeListener);
        super.onDestroy();
    }

    private void performRateLimitedNotificationUpdate(final Notification notification) {
        clearPendingNotificationUpdates();
        long elapsedRealtimeInMilliseconds = this.mClock.elapsedRealtimeInMilliseconds();
        if (this.mLastProgressUpdateMillis + 1000 < elapsedRealtimeInMilliseconds) {
            this.mLastProgressUpdateMillis = elapsedRealtimeInMilliseconds;
            this.mNotificationManager.notify(10, notification);
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.google.android.music.download.keepon.KeeponSchedulingService2.3
            @Override // java.lang.Runnable
            public void run() {
                KeeponSchedulingService2.this.assertWorkerThread();
                KeeponSchedulingService2 keeponSchedulingService2 = KeeponSchedulingService2.this;
                keeponSchedulingService2.mLastProgressUpdateMillis = keeponSchedulingService2.mClock.elapsedRealtimeInMilliseconds();
                KeeponSchedulingService2.this.mNotificationManager.notify(10, notification);
            }
        };
        this.mQueuedNotificationRunnable = runnable;
        this.mWorker.postDelayed(runnable, 1000 - (elapsedRealtimeInMilliseconds - this.mLastProgressUpdateMillis));
    }

    private void clearPendingNotificationUpdates() {
        Runnable runnable = this.mQueuedNotificationRunnable;
        if (runnable != null) {
            this.mWorker.removeCallbacks(runnable);
            this.mQueuedNotificationRunnable = null;
        }
    }

    private NotificationCompat.Builder createNotificationBuilder() {
        return new NotificationCompat.Builder(this, "downloads_v1").setWhen(this.mClock.nowAsDate().getTime()).setDefaults(0).setAutoCancel(true).setOnlyAlertOnce(true).setSmallIcon(17301633).setColor(ResourcesCompat.getColor(getResources(), R.color.app_color, null)).setLocalOnly(true);
    }

    private void notifyUi() {
        getContentResolver().notifyChange(MusicContent.DOWNLOAD_QUEUE_URI, (ContentObserver) null, false);
        getContentResolver().notifyChange(MusicContent.KEEP_ON_URI, (ContentObserver) null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void assertWorkerThread() {
        if (!Thread.currentThread().equals(this.mWorker.getLooper().getThread())) {
            throw new IllegalStateException("Can only be run on Keepon2Worker");
        }
    }

    private PendingIntent getContentIntent() {
        return AppNavigationHelper.createManageDownloadsPendingIntent(this);
    }

    private PendingIntent getDeviceNotAuthorizedIntent() {
        String str;
        Account syncAccount = this.mMusicPreferences.getSyncAccount();
        if (syncAccount == null) {
            str = null;
        } else {
            str = syncAccount.name;
        }
        return PendingIntent.getActivity(this, 0, new Intent("android.intent.action.VIEW", MusicUtils.buildUriWithAccountName(getString(R.string.stream_error_device_not_authorized_link), str)), 0);
    }

    private String getDownloadingContainerTitle() {
        assertWorkerThread();
        if (!this.mInfo.hasError() && this.mInfo.isSingleContainer()) {
            String name = this.mInfo.getName();
            String artistName = this.mInfo.getArtistName();
            if (TextUtils.isEmpty(name)) {
                return getString(R.string.notification_downloading_offline_mixed_content);
            }
            return TextUtils.isEmpty(artistName) ? name : getString(R.string.notification_downloading_album_artist, new Object[]{name, artistName});
        }
        return getString(R.string.notification_downloading_offline_mixed_content);
    }

    public static void startDownloads(Context context, Intent prevIntent) {
        Intent intent = new Intent("com.google.android.music.download.keepon.KeeponSchedulingService.START_DOWNLOAD");
        if (prevIntent != null) {
            intent.putExtras(prevIntent);
        }
        context.sendBroadcast(intent);
    }

    @Override // com.google.android.music.download.keepon.Keepon2Worker.Callback
    public void onProgressUpdate(float progressRatio, TrackDownloadProgress progress) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(25);
            sb.append("progress: ");
            sb.append(progressRatio);
            Log.d("KeeponService2", sb.toString());
        }
        this.mShowConnectivityError = true;
        if (SystemUtils.isTalkbackOn(this)) {
            return;
        }
        if (progress.getState().isFinished() && progress.isFullyDownloaded()) {
            notifyUi();
        }
        int min = Math.min(100, Math.max(0, Math.round(progressRatio * 100.0f)));
        this.mDownloadProgressNotificationBuilder.setContentTitle(getDownloadingContainerTitle());
        NotificationCompat.Builder builder = this.mDownloadProgressNotificationBuilder;
        StringBuilder sb2 = new StringBuilder(12);
        sb2.append(min);
        sb2.append("%");
        builder.setContentText(sb2.toString());
        this.mDownloadProgressNotificationBuilder.setProgress(100, min, false);
        Notification build = this.mDownloadProgressNotificationBuilder.build();
        build.contentIntent = getContentIntent();
        performRateLimitedNotificationUpdate(build);
    }

    @Override // com.google.android.music.download.keepon.Keepon2Worker.Callback
    public void onWorkStopped(Integer startId, DisableReason reason) {
        if (LOGV) {
            Log.d("KeeponService2", String.format("onWorkStopped: reason=%s", reason));
        }
        if (!stopSelfResult(startId.intValue())) {
            return;
        }
        cleanupService();
        if (this.mUserInitiated) {
            showNotificationForDisableReason(reason);
        }
    }

    private void showNotificationForDisableReason(DisableReason reason) {
        NotificationCompat.Builder smallIcon = createNotificationBuilder().setTicker(getString(R.string.notification_downloading_paused)).setContentTitle(getString(R.string.notification_downloading_paused)).setSmallIcon(R.drawable.ic_notification_error);
        switch (AnonymousClass5.$SwitchMap$com$google$android$music$download$DisableReason[reason.ordinal()]) {
            case 1:
                smallIcon.setContentText(getString(R.string.notification_downloading_out_of_space)).setContentIntent(getContentIntent()).build();
                break;
            case 2:
                if (this.mShowConnectivityError) {
                    smallIcon.setContentText(getString(R.string.notification_downloading_when_on_wifi)).setContentIntent(PendingIntent.getActivity(this, 0, new Intent("android.net.wifi.PICK_WIFI_NETWORK"), 0)).build();
                } else {
                    smallIcon = null;
                }
                enableStartupReceiver();
                break;
            case 3:
                if (this.mShowConnectivityError) {
                    smallIcon.setContentText(getString(R.string.notification_downloading_internet_conn)).setContentIntent(getContentIntent()).build();
                } else {
                    smallIcon = null;
                }
                enableStartupReceiver();
                break;
            case 4:
            case 5:
                smallIcon.setContentText(getString(R.string.notification_downloading_excessive_errors)).setContentIntent(getContentIntent()).build();
                break;
            case 6:
                smallIcon.setContentText(getString(R.string.stream_error_device_not_authorized_notification)).setContentIntent(getDeviceNotAuthorizedIntent()).build();
                break;
            case 7:
                smallIcon.setTicker(getDownloadingContainerTitle()).setContentTitle(getDownloadingContainerTitle()).setContentText(getString(R.string.notification_downloading_user_paused)).setSmallIcon(R.drawable.ic_notification_download_paused).setContentIntent(getContentIntent()).build();
                break;
            default:
                String valueOf = String.valueOf(reason);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
                sb.append("Unhandled disable reason: ");
                sb.append(valueOf);
                Log.wtf("KeeponService2", sb.toString(), new Throwable());
                break;
        }
        if (smallIcon != null) {
            this.mNotificationManager.notify(10, smallIcon.build());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.download.keepon.KeeponSchedulingService2$5  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$download$DisableReason;

        static {
            int[] iArr = new int[DisableReason.values().length];
            $SwitchMap$com$google$android$music$download$DisableReason = iArr;
            try {
                iArr[DisableReason.OUT_OF_SPACE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$download$DisableReason[DisableReason.HIGH_SPEED_LOST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$download$DisableReason[DisableReason.CONNECTIVITY_LOST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$download$DisableReason[DisableReason.CLIENT_DOWNLOADING_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$download$DisableReason[DisableReason.SUCCESSIVE_FAILURES.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$download$DisableReason[DisableReason.DEVICE_NOT_AUTHORIZED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$download$DisableReason[DisableReason.DOWNLOAD_PAUSED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$download$DisableReason[DisableReason.WTF.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    private void cleanupService() {
        assertWorkerThread();
        this.mWorker.destroy();
        stopForegroundService(true);
        clearPendingNotificationUpdates();
    }

    @Override // com.google.android.music.download.keepon.Keepon2Worker.Callback
    public void onWorkComplete(Integer startId, boolean downloadedSomething) {
        if (LOGV) {
            Log.d("KeeponService2", String.format("onWorkComplete: downloadedNew=%s", Boolean.valueOf(downloadedSomething)));
        }
        if (!stopSelfResult(startId.intValue())) {
            return;
        }
        cleanupService();
        disableStartupReceiver();
        if (this.mUserInitiated && downloadedSomething) {
            this.mNotificationManager.notify(10, createNotificationBuilder().setTicker(getString(R.string.notification_downloading_done)).setSmallIcon(R.drawable.ic_notification_download_completed).setContentTitle(getString(R.string.notification_downloading_done)).setContentText(getString(R.string.app_name)).setContentIntent(getContentIntent()).build());
        }
        this.mMusicPreferences.setHasEverDownloaded(true);
        sendBroadcast(new Intent("com.google.android.music.KEEPON_DOWNLOADS_COMPLETED"));
    }

    private void enableStartupReceiver() {
        MusicUtils.runOnUiThread(this.enableStartupReceiverRunnable, getApplicationContext());
    }

    private void disableStartupReceiver() {
        MusicUtils.runOnUiThread(this.disableStartupReceiverRunnable, getApplicationContext());
    }

    @Override // com.google.android.music.download.keepon.Keepon2Worker.Callback
    public void onKeeponInfoUpdated(KeeponNotificationInfo info) {
        this.mInfo = info;
        notifyUi();
    }

    /* loaded from: classes2.dex */
    public static class DynamicStartKeeponReceiver extends EncapsulatedBroadcastReceiver {
        public DynamicStartKeeponReceiver(Context context) {
            super(context);
        }

        @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
        protected void onBroadcastReceived(Context context, Intent intent) {
            if (KeeponSchedulingService2.LOGV) {
                String valueOf = String.valueOf(DebugUtils.intentToString(intent));
                Log.d("KeeponService2", valueOf.length() != 0 ? "DynamicStartKeeponReceiver.onReceive ".concat(valueOf) : new String("DynamicStartKeeponReceiver.onReceive "));
            }
            KeeponSchedulingService2.startServiceIfNecessary(context, intent, goAsync());
        }

        @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
        protected IntentFilter getIntentFilter() {
            return new IntentFilter("com.google.android.music.download.keepon.KeeponSchedulingService.START_DOWNLOAD");
        }
    }

    /* loaded from: classes2.dex */
    public static class StaticResumeKeeponReceiver extends LifecycleLoggedBroadcastReceiver {
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(final Context context, final Intent broadcastIntent) {
            super.onReceive(context, broadcastIntent);
            if (KeeponSchedulingService2.LOGV) {
                String valueOf = String.valueOf(DebugUtils.intentToString(broadcastIntent));
                Log.d("KeeponService2", valueOf.length() != 0 ? "StaticResumeKeeponReceiver.onReceive ".concat(valueOf) : new String("StaticResumeKeeponReceiver.onReceive "));
            }
            KeeponSchedulingService2.startServiceIfNecessary(context, broadcastIntent, goAsync());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startServiceIfNecessary(final Context context, final Intent broadcastIntent, final BroadcastReceiver.PendingResult pendingResult) {
        if (!Factory.getNetworkPolicyMonitor(context).isDownloadingAvailable() || Factory.getMusicPreferences(context).isKeepOnDownloadingPaused()) {
            return;
        }
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.download.keepon.KeeponSchedulingService2.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    boolean booleanExtra = broadcastIntent != null ? broadcastIntent.getBooleanExtra("userInitiated", false) : false;
                    if (new KeeponUtils(Store.getInstance(context)).getRemainingDownloadSize() > 0 || booleanExtra) {
                        Intent intent = new Intent(context, KeeponSchedulingService2.class);
                        if (broadcastIntent != null) {
                            intent.putExtras(broadcastIntent);
                        }
                        ContextCompat.startForegroundService(context, intent);
                    }
                } finally {
                    pendingResult.finish();
                }
            }
        });
    }
}
