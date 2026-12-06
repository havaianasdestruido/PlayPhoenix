package com.google.android.music.download.keepon;

import android.accounts.Account;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.app.NotificationCompat;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.art.ArtDescriptor;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.download.AbstractSchedulingService;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DisableReason;
import com.google.android.music.download.DownloadQueueManager;
import com.google.android.music.download.DownloadUtils;
import com.google.android.music.download.EncapsulatedBroadcastReceiver;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.TrackDownloadRequest;
import com.google.android.music.download.TrackOwner;
import com.google.android.music.download.cache.FileLocation;
import com.google.android.music.download.cache.OutOfSpaceException;
import com.google.android.music.download.cache.TrackCacheManager;
import com.google.android.music.download.keepon.IKeeponCallbackManager;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.DataNotFoundException;
import com.google.android.music.store.KeeponNotificationInfo;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.Store;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.SystemUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Deprecated
/* loaded from: classes2.dex */
public class KeeponSchedulingService extends AbstractSchedulingService<TrackDownloadRequest, TrackDownloadProgress, Long> {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private Clock mClock;
    private NotificationCompat.Builder mDownloadProgressNotificationBuilder;
    private final KeeponCallbackManagerImpl mKeeponCallbackManager;
    private final KeeponNotificationInfo mKeeponNotificationInfo;
    private long mLastProgressUpdateMillis;
    private volatile NotificationManager mNotificationManager;
    private SharedPreferences.OnSharedPreferenceChangeListener mPrefChangeListener;
    private Runnable mQueuedNotificationRunnable;
    private volatile boolean mShowConnectivityError;
    private volatile int mStartId;
    private volatile Store mStore;
    private volatile boolean mUserInitiated;
    private Thread mWorkerThread;

    public KeeponSchedulingService() {
        super("KeeponService", TrackOwner.KEEPON, KeeponStartupReceiver.class);
        this.mKeeponCallbackManager = new KeeponCallbackManagerImpl(this);
        this.mKeeponNotificationInfo = new KeeponNotificationInfo();
        this.mShowConnectivityError = false;
        this.mStartId = -1;
        this.mUserInitiated = false;
        this.mPrefChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.music.download.keepon.KeeponSchedulingService.3
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
                if ("everDownloaded".equals(key)) {
                    return;
                }
                if (KeeponSchedulingService.this.isDownloadingPaused()) {
                    KeeponSchedulingService keeponSchedulingService = KeeponSchedulingService.this;
                    keeponSchedulingService.sendCancelDownloadsMessage(keeponSchedulingService.mStartId);
                    return;
                }
                KeeponSchedulingService.startDownloads(KeeponSchedulingService.this.getApplicationContext(), null);
            }
        };
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.music.download.AbstractSchedulingService, com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onCreate() {
        super.onCreate();
        injectDependencies();
        this.mNotificationManager = (NotificationManager) getSystemService("notification");
        this.mStore = Store.getInstance(this);
        this.mWorkerThread = getBackgroundWorker().getLooper().getThread();
        getMusicPreferences().registerOnSharedPreferenceChangeListener(this.mPrefChangeListener);
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected void injectDependencies() {
        super.injectDependencies();
        this.mClock = Factory.getClock();
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected DownloadQueueManager<TrackDownloadRequest> getDownloadQueueManager() {
        return Factory.getTrackDownloadQueueManager(this);
    }

    @Override // com.google.android.music.download.AbstractSchedulingService, com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onDestroy() {
        getMusicPreferences().unregisterOnSharedPreferenceChangeListener(this.mPrefChangeListener);
        super.onDestroy();
    }

    @Override // com.google.android.music.download.AbstractSchedulingService, android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mKeeponCallbackManager;
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected List<TrackDownloadRequest> getNextDownloads(TrackCacheManager cacheManager, Collection<Long> blacklistedIds) throws OutOfSpaceException {
        MusicFile musicFile;
        ArrayList arrayList = new ArrayList();
        if (ConfigUtils.isUpgradeTempCacheForKeeponEnabled()) {
            if (this.mStore.upgradeTempCacheForKeepon(DownloadUtils.requestedAudioQualityToLocalCopyQuality(getMusicPreferences().getDownloadQuality()), blacklistedIds) > 0) {
                onDownloadSuccess();
            }
        }
        ContentIdentifier[] nextKeeponToDownload = this.mStore.getNextKeeponToDownload(1, blacklistedIds);
        if (nextKeeponToDownload == null) {
            if (LOGV) {
                Log.d("KeeponService", "getNextDownloads: trackIds=null");
            }
            return arrayList;
        }
        if (LOGV) {
            int length = nextKeeponToDownload.length;
            StringBuilder sb = new StringBuilder(45);
            sb.append("getNextDownloads: trackIds.length=");
            sb.append(length);
            Log.d("KeeponService", sb.toString());
        }
        for (ContentIdentifier contentIdentifier : nextKeeponToDownload) {
            try {
                musicFile = MusicFile.getSummaryMusicFile(this.mStore, contentIdentifier.getId());
            } catch (DataNotFoundException e) {
                Log.w("KeeponService", "Failed to load track data: ", e);
                musicFile = null;
            }
            if (musicFile != null) {
                FileLocation tempFileLocation = cacheManager.getTempFileLocation(contentIdentifier, TrackOwner.KEEPON.ordinal(), musicFile.getSize(), 3, TrackDownloadRequest.PRIORITY_KEEPON);
                if (tempFileLocation == null) {
                    Log.w("KeeponService", "Failed to get file location.");
                    throw new OutOfSpaceException("Failed to get file location.");
                }
                arrayList.add(new TrackDownloadRequest(contentIdentifier, musicFile.getTitle(), musicFile.getSourceId(), musicFile.getSourceAccount(), TrackDownloadRequest.PRIORITY_KEEPON, TrackOwner.KEEPON, 0L, false, tempFileLocation, null, false, DownloadUtils.requestedAudioQualityToLocalCopyQuality(getMusicPreferences().getDownloadQuality()), 0, false));
            }
        }
        if (!arrayList.isEmpty()) {
            synchronized (this.mKeeponNotificationInfo) {
                this.mStore.populateKeeponNotificationInformation(blacklistedIds, this.mKeeponNotificationInfo);
                if (LOGV) {
                    String valueOf = String.valueOf(this.mKeeponNotificationInfo);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 34);
                    sb2.append("KeeponNotificationInfo populated: ");
                    sb2.append(valueOf);
                    Log.d("KeeponService", sb2.toString());
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected long getRemainingDownloadSize() {
        Pair<Integer, Long> remainingNeedToKeepOn = this.mStore.getRemainingNeedToKeepOn();
        if (remainingNeedToKeepOn == null) {
            Log.w("KeeponService", "Failed to retrieve the keepon download size");
            return 0L;
        }
        return remainingNeedToKeepOn.second.longValue();
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected void notifyDownloadStarting() {
        if (LOGV) {
            Log.d("KeeponService", "notifyDownloadStarting");
        }
        if (this.mDownloadProgressNotificationBuilder == null) {
            this.mNotificationManager.notify(10, createNotificationBuilder().setTicker(getString(R.string.notification_downloading_starting)).setContentTitle(getDownloadingContainerTitle()).setContentIntent(getContentIntent()).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.AbstractSchedulingService
    public void notifyDownloadProgress(float progressRatio, TrackDownloadProgress progress) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(25);
            sb.append("progress: ");
            sb.append(progressRatio);
            Log.d("KeeponService", sb.toString());
        }
        this.mKeeponCallbackManager.notifyListeners(progress);
        this.mShowConnectivityError = true;
        boolean isTalkbackOn = SystemUtils.isTalkbackOn(this);
        if (isTalkbackOn && isForeground()) {
            return;
        }
        if (this.mDownloadProgressNotificationBuilder == null) {
            this.mDownloadProgressNotificationBuilder = createDownloadingProgressNotificationBuilder();
        }
        int min = Math.min(100, Math.max(0, Math.round(progressRatio * 100.0f)));
        this.mDownloadProgressNotificationBuilder.setContentTitle(getDownloadingContainerTitle());
        if (!isTalkbackOn) {
            NotificationCompat.Builder builder = this.mDownloadProgressNotificationBuilder;
            StringBuilder sb2 = new StringBuilder(12);
            sb2.append(min);
            sb2.append("%");
            builder.setContentText(sb2.toString());
            this.mDownloadProgressNotificationBuilder.setProgress(100, min, false);
        }
        Notification build = this.mDownloadProgressNotificationBuilder.build();
        build.contentIntent = getContentIntent();
        if (isForeground()) {
            performRateLimitedNotificationUpdate(build);
        } else {
            startForegroundService(10, build);
        }
    }

    private void performRateLimitedNotificationUpdate(final Notification notification) {
        clearPendingNotificationUpdates();
        long elapsedRealtimeInMilliseconds = this.mClock.elapsedRealtimeInMilliseconds();
        if (this.mLastProgressUpdateMillis + 1000 < elapsedRealtimeInMilliseconds) {
            this.mLastProgressUpdateMillis = elapsedRealtimeInMilliseconds;
            this.mNotificationManager.notify(10, notification);
            return;
        }
        this.mQueuedNotificationRunnable = new Runnable() { // from class: com.google.android.music.download.keepon.KeeponSchedulingService.1
            @Override // java.lang.Runnable
            public void run() {
                KeeponSchedulingService keeponSchedulingService = KeeponSchedulingService.this;
                keeponSchedulingService.mLastProgressUpdateMillis = keeponSchedulingService.mClock.elapsedRealtimeInMilliseconds();
                KeeponSchedulingService.this.mNotificationManager.notify(10, notification);
            }
        };
        getBackgroundWorker().postDelayed(this.mQueuedNotificationRunnable, 1000 - (elapsedRealtimeInMilliseconds - this.mLastProgressUpdateMillis));
    }

    private void clearPendingNotificationUpdates() {
        if (this.mQueuedNotificationRunnable != null) {
            getBackgroundWorker().removeCallbacks(this.mQueuedNotificationRunnable);
            this.mQueuedNotificationRunnable = null;
        }
    }

    private NotificationCompat.Builder createNotificationBuilder() {
        return new NotificationCompat.Builder(this, "downloads_v1").setWhen(System.currentTimeMillis()).setDefaults(0).setAutoCancel(true).setOnlyAlertOnce(true).setSmallIcon(17301633).setColor(getResources().getColor(R.color.app_color)).setLocalOnly(true);
    }

    private NotificationCompat.Builder createDownloadingProgressNotificationBuilder() {
        return createNotificationBuilder().setOngoing(true);
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected void notifyAllWorkFinished() {
        if (LOGV) {
            Log.d("KeeponService", "notifyAllWorkFinished");
        }
        stopForegroundService(true);
        clearPendingNotificationUpdates();
        if (this.mUserInitiated) {
            this.mNotificationManager.notify(10, createNotificationBuilder().setTicker(getString(R.string.notification_downloading_done)).setSmallIcon(R.drawable.ic_notification_download_completed).setContentTitle(getString(R.string.notification_downloading_done)).setContentText(getString(R.string.app_name)).setContentIntent(getContentIntent()).build());
        }
        getMusicPreferences().setHasEverDownloaded(true);
        sendAllDownloadsCompletedBroadcast(getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.AbstractSchedulingService
    public void notifyDownloadCompleted(TrackDownloadRequest request, TrackDownloadProgress progress) {
        if (progress.isSavable()) {
            storeInCache(request, progress);
            onDownloadSuccess();
            final long id = request.getId().getId();
            MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.download.keepon.KeeponSchedulingService.2
                @Override // java.lang.Runnable
                public void run() {
                    Document document = new Document();
                    document.setType(Document.Type.TRACK);
                    document.setId(id);
                    Factory.getArtResolver(KeeponSchedulingService.this).getArt(Factory.getArtDescriptorFactory().createArtDescriptor(ArtType.PLAY_CARD, ArtDescriptor.SizeHandling.SLOPPY, MusicPreferences.getDefaultBucketedArtSize(), 1.0f, document, false), null);
                }
            }, this);
            return;
        }
        deleteFromStorage(request);
        notifyUi();
    }

    private void onDownloadSuccess() {
        this.mStore.updateKeeponDownloadSongCounts();
        notifyUi();
    }

    private void notifyUi() {
        getContentResolver().notifyChange(MusicContent.DOWNLOAD_QUEUE_URI, (ContentObserver) null, false);
        getContentResolver().notifyChange(MusicContent.KEEP_ON_URI, (ContentObserver) null, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.AbstractSchedulingService
    public void notifyDownloadFailed(TrackDownloadRequest request, TrackDownloadProgress progress) {
        deleteFromStorage(request);
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected void notifyDisabled(DisableReason reason) {
        if (LOGV) {
            Log.d("KeeponService", String.format("notifyDisabled: reason=%s", reason));
        }
        stopForegroundService(true);
        clearPendingNotificationUpdates();
        Notification notification = null;
        NotificationCompat.Builder smallIcon = createNotificationBuilder().setTicker(getString(R.string.notification_downloading_paused)).setContentTitle(getString(R.string.notification_downloading_paused)).setSmallIcon(R.drawable.ic_notification_error);
        switch (AnonymousClass4.$SwitchMap$com$google$android$music$download$DisableReason[reason.ordinal()]) {
            case 1:
                notification = smallIcon.setContentText(getString(R.string.notification_downloading_out_of_space)).build();
                notification.contentIntent = getContentIntent();
                break;
            case 2:
                if (this.mShowConnectivityError) {
                    notification = smallIcon.setContentText(getString(R.string.notification_downloading_when_on_wifi)).setContentIntent(PendingIntent.getActivity(this, 0, new Intent("android.net.wifi.PICK_WIFI_NETWORK"), 0)).build();
                    break;
                }
                break;
            case 3:
                if (this.mShowConnectivityError) {
                    notification = smallIcon.setContentText(getString(R.string.notification_downloading_internet_conn)).setContentIntent(getContentIntent()).build();
                    break;
                }
                break;
            case 4:
                notification = smallIcon.setContentText(getString(R.string.notification_downloading_excessive_errors)).setContentIntent(getContentIntent()).build();
                break;
            case 5:
                notification = smallIcon.setContentText(getString(R.string.stream_error_device_not_authorized_notification)).setContentIntent(getDeviceNotAuthorizedIntent()).build();
                break;
            case 6:
                notification = smallIcon.setTicker(getDownloadingContainerTitle()).setContentTitle(getDownloadingContainerTitle()).setContentText(getString(R.string.notification_downloading_user_paused)).setSmallIcon(R.drawable.ic_notification_download_paused).setContentIntent(getContentIntent()).build();
                break;
            default:
                String valueOf = String.valueOf(reason);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
                sb.append("Unhandled disable reason: ");
                sb.append(valueOf);
                Log.w("KeeponService", sb.toString());
                break;
        }
        if (notification != null) {
            this.mNotificationManager.notify(10, notification);
        }
    }

    /* renamed from: com.google.android.music.download.keepon.KeeponSchedulingService$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass4 {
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
                $SwitchMap$com$google$android$music$download$DisableReason[DisableReason.SUCCESSIVE_FAILURES.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$download$DisableReason[DisableReason.DEVICE_NOT_AUTHORIZED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$download$DisableReason[DisableReason.DOWNLOAD_PAUSED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    private PendingIntent getContentIntent() {
        return AppNavigationHelper.createManageDownloadsPendingIntent(this);
    }

    private PendingIntent getDeviceNotAuthorizedIntent() {
        MusicPreferences musicPreferences = getMusicPreferences();
        String str = null;
        if (musicPreferences != null) {
            Account syncAccount = musicPreferences.getSyncAccount();
            if (syncAccount != null) {
                str = syncAccount.name;
            }
        } else {
            Log.w("KeeponService", "Failed to get music preferences");
        }
        return PendingIntent.getActivity(this, 0, new Intent("android.intent.action.VIEW", MusicUtils.buildUriWithAccountName(getString(R.string.stream_error_device_not_authorized_link), str)), 0);
    }

    private String getDownloadingContainerTitle() {
        synchronized (this.mKeeponNotificationInfo) {
            if (!this.mKeeponNotificationInfo.hasError() && this.mKeeponNotificationInfo.isSingleContainer()) {
                String name = this.mKeeponNotificationInfo.getName();
                String artistName = this.mKeeponNotificationInfo.getArtistName();
                if (TextUtils.isEmpty(name)) {
                    return getString(R.string.notification_downloading_offline_mixed_content);
                } else if (TextUtils.isEmpty(artistName)) {
                    return name;
                } else {
                    return getString(R.string.notification_downloading_album_artist, new Object[]{name, artistName});
                }
            }
            return getString(R.string.notification_downloading_offline_mixed_content);
        }
    }

    public static void sendAllDownloadsCompletedBroadcast(Context context) {
        context.sendBroadcast(new Intent("com.google.android.music.KEEPON_DOWNLOADS_COMPLETED"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void startDownloadsInternal(boolean userInitiated) {
        this.mUserInitiated = userInitiated | this.mUserInitiated;
        sendInitScheduleMessage(this.mStartId);
    }

    /* loaded from: classes2.dex */
    public static final class KeeponStartupReceiver extends LifecycleLoggedBroadcastReceiver {
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            if (KeeponSchedulingService.LOGV) {
                Log.d("KeeponService", "KeeponStartupReceiver.onReceive");
            }
            KeeponSchedulingService.startDownloads(context, intent);
        }
    }

    public static void startDownloads(Context context, Intent prevIntent) {
        Intent intent = new Intent("com.google.android.music.download.keepon.KeeponSchedulingService.START_DOWNLOAD");
        if (prevIntent != null) {
            intent.putExtras(prevIntent);
        }
        context.sendBroadcast(intent);
    }

    /* loaded from: classes2.dex */
    public static class StartDownloadsReceiver extends EncapsulatedBroadcastReceiver {
        private IKeeponCallbackManager mCallbackManager;
        private boolean mSendQueuedStart;
        private final ServiceConnection mServiceConn;
        private boolean mUserInitiated;

        public StartDownloadsReceiver(Context context) {
            super(context);
            this.mSendQueuedStart = false;
            this.mUserInitiated = false;
            this.mServiceConn = new ServiceConnection() { // from class: com.google.android.music.download.keepon.KeeponSchedulingService.StartDownloadsReceiver.1
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName name, IBinder service) {
                    StartDownloadsReceiver.this.mCallbackManager = IKeeponCallbackManager.Stub.asInterface(service);
                    if (StartDownloadsReceiver.this.mSendQueuedStart) {
                        try {
                            StartDownloadsReceiver.this.mCallbackManager.startDownloads(StartDownloadsReceiver.this.mUserInitiated);
                            StartDownloadsReceiver.this.mSendQueuedStart = false;
                        } catch (RemoteException e) {
                            throw new IllegalStateException(e);
                        }
                    }
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName name) {
                    StartDownloadsReceiver.this.mCallbackManager = null;
                }
            };
        }

        @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
        protected void onBroadcastReceived(Context context, Intent intent) {
            boolean booleanExtra = intent.getBooleanExtra("userInitiated", false);
            IKeeponCallbackManager iKeeponCallbackManager = this.mCallbackManager;
            if (iKeeponCallbackManager == null) {
                this.mSendQueuedStart = true;
                this.mUserInitiated = booleanExtra;
                return;
            }
            try {
                iKeeponCallbackManager.startDownloads(booleanExtra);
            } catch (RemoteException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
        protected IntentFilter getIntentFilter() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.google.android.music.download.keepon.KeeponSchedulingService.START_DOWNLOAD");
            return intentFilter;
        }

        @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
        public void register() {
            super.register();
            getContext().bindService(new Intent(getContext(), KeeponSchedulingService.class), this.mServiceConn, 1);
        }

        @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
        public void unregister() {
            super.unregister();
            getContext().unbindService(this.mServiceConn);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.AbstractSchedulingService
    public Long getIdFromProgress(TrackDownloadProgress progress) {
        return Long.valueOf(progress.getId().getId());
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected boolean isDownloadingPaused() {
        return getMusicPreferences().isKeepOnDownloadingPaused();
    }
}
