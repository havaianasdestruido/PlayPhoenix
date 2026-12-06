package com.google.android.music.autocache;

import android.accounts.Account;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.os.Build;
import android.support.v4.app.NotificationCompat;
import android.support.v4.content.WakefulBroadcastReceiver;
import android.support.v4.content.res.ResourcesCompat;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.art.ArtDescriptor;
import com.google.android.music.art.ArtRequest;
import com.google.android.music.art.ArtResolver;
import com.google.android.music.art.ArtType;
import com.google.android.music.autocache.DailyWindow;
import com.google.android.music.document.Document;
import com.google.android.music.download.AbstractSchedulingService;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DisableReason;
import com.google.android.music.download.DownloadQueueManager;
import com.google.android.music.download.DownloadUtils;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.TrackDownloadRequest;
import com.google.android.music.download.TrackOwner;
import com.google.android.music.download.cache.FileLocation;
import com.google.android.music.download.cache.OutOfSpaceException;
import com.google.android.music.download.cache.TrackCacheManager;
import com.google.android.music.lifecycle.LifecycleLoggedWakefulBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.AutoCacheManager;
import com.google.android.music.store.DataNotFoundException;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.Store;
import com.google.android.music.sync.google.MusicSyncPolicy;
import com.google.android.music.utils.SystemUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Deprecated
/* loaded from: classes.dex */
public final class AutoCacheSchedulingService extends AbstractSchedulingService<TrackDownloadRequest, TrackDownloadProgress, Long> {
    private long mAppUseTime;
    private final ArtResolver.RequestListener mArtListener;
    private final Set<ArtRequest> mArtRequests;
    private long mConnectivityRecoveryTime;
    private boolean mCurrentUpdateRefreshedMixes;
    private long mCurrentUpdateTriggerTime;
    private DailyWindow mDailyWindow;
    private boolean mInitializedMixes;
    private long mLastAttemptTime;
    private long mLastUpdateTriggerTime;
    private SharedPreferences.OnSharedPreferenceChangeListener mPrefChangeListener;
    private long mScheduledTriggerTime;
    private int mSourceAccount;
    private volatile int mStartId;
    private static final String TAG = AutoCacheLog.TAG;
    private static final boolean LOGV = AutoCacheLog.LOGV;

    /* JADX INFO: Access modifiers changed from: private */
    public static void releaseWakeLock(Intent intent) {
        if (!WakefulBroadcastReceiver.completeWakefulIntent(intent)) {
            String str = TAG;
            String valueOf = String.valueOf(intent);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
            sb.append("No wakelock held for ");
            sb.append(valueOf);
            Log.w(str, sb.toString());
        }
    }

    public AutoCacheSchedulingService() {
        super(TAG, TrackOwner.AUTOCACHE, null);
        this.mLastAttemptTime = 0L;
        this.mLastUpdateTriggerTime = 0L;
        this.mCurrentUpdateTriggerTime = 0L;
        this.mScheduledTriggerTime = 0L;
        this.mCurrentUpdateRefreshedMixes = false;
        this.mSourceAccount = 0;
        this.mInitializedMixes = false;
        this.mAppUseTime = 0L;
        this.mConnectivityRecoveryTime = 0L;
        this.mArtRequests = new HashSet();
        this.mArtListener = new ArtResolver.RequestListener() { // from class: com.google.android.music.autocache.AutoCacheSchedulingService.1
            @Override // com.google.android.music.art.ArtResolver.RequestListener
            public void onArtRequestComplete(ArtRequest request) {
                AutoCacheSchedulingService.this.mArtRequests.remove(request);
            }
        };
        this.mPrefChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.music.autocache.AutoCacheSchedulingService.3
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
                if (!AutoCacheSchedulingService.this.getMusicPreferences().isAutoCachingEnabled()) {
                    if (AutoCacheSchedulingService.LOGV) {
                        Log.d(AutoCacheSchedulingService.TAG, "Autocaching is no longer enabled in the preferences");
                    }
                    AutoCacheSchedulingService.this.stopAutoCaching();
                }
            }
        };
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, int flags, int startId) {
        super.onStartCommand(intent, flags, startId);
        this.mStartId = startId;
        Runnable runnable = new Runnable() { // from class: com.google.android.music.autocache.AutoCacheSchedulingService.2
            @Override // java.lang.Runnable
            public void run() {
                Intent intent2 = intent;
                String action = intent2 != null ? intent2.getAction() : null;
                if (AutoCacheSchedulingService.LOGV) {
                    String str = AutoCacheSchedulingService.TAG;
                    String valueOf = String.valueOf(action);
                    Log.d(str, valueOf.length() != 0 ? "Service action:".concat(valueOf) : new String("Service action:"));
                }
                try {
                    AutoCacheSchedulingService.this.loadState();
                    boolean updateSuggestedMixes = AutoCacheSchedulingService.this.updateSuggestedMixes("com.google.android.music.leanback.APP_IN_USE".equals(action), "com.google.android.music.leanback.CONNECTIVITY_CHANGE".equals(action));
                    if (!updateSuggestedMixes || !AutoCacheSchedulingService.this.checkAutoCacheConditions("com.google.android.music.leanback.POWER_CONNECTED".equals(action))) {
                        String str2 = AutoCacheSchedulingService.TAG;
                        StringBuilder sb = new StringBuilder(53);
                        sb.append("Conditions not met for autocaching. okToAttempt=");
                        sb.append(updateSuggestedMixes);
                        Log.i(str2, sb.toString());
                        AutoCacheSchedulingService.this.stopAutoCaching();
                        return;
                    }
                    AutoCacheSchedulingService.this.startAutoCaching();
                } finally {
                    AutoCacheSchedulingService.releaseWakeLock(intent);
                }
            }
        };
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService();
        }
        if (!getBackgroundWorker().post(runnable)) {
            String str = TAG;
            String valueOf = String.valueOf(intent);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 44);
            sb.append("postRunnable failed when processing intent: ");
            sb.append(valueOf);
            Log.w(str, sb.toString());
            releaseWakeLock(intent);
            stopForegroundService();
            return 3;
        }
        return 3;
    }

    @Override // com.google.android.music.download.AbstractSchedulingService, com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onCreate() {
        super.onCreate();
        getMusicPreferences().registerOnSharedPreferenceChangeListener(this.mPrefChangeListener);
    }

    private void startForegroundService() {
        startForegroundService(1062, new NotificationCompat.Builder(this, "downloads_v1").setWhen(Factory.getClock().nowAsDate().getTime()).setDefaults(0).setAutoCancel(true).setOnlyAlertOnce(true).setSmallIcon(17301633).setColor(ResourcesCompat.getColor(getResources(), R.color.app_color, null)).setLocalOnly(true).setTicker(getString(R.string.notification_downloading_starting)).setContentTitle(getString(R.string.notification_downloading_offline_mixed_content)).build());
    }

    private void stopForegroundService() {
        if (isForeground()) {
            stopForegroundService(true);
        }
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected DownloadQueueManager<TrackDownloadRequest> getDownloadQueueManager() {
        return Factory.getTrackDownloadQueueManager(this);
    }

    @Override // com.google.android.music.download.AbstractSchedulingService, com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onDestroy() {
        getMusicPreferences().unregisterOnSharedPreferenceChangeListener(this.mPrefChangeListener);
        for (ArtRequest artRequest : this.mArtRequests) {
            artRequest.cancelRequest();
        }
        this.mArtRequests.clear();
        super.onDestroy();
    }

    private static DailyWindow createDailyWindow(Context context, MusicPreferences prefs) {
        ContentResolver contentResolver = context.getContentResolver();
        int i = Gservices.getInt(contentResolver, "music_autocache_minutes_since_midnight", prefs.getAutoCacheMinutesSinceMidnight());
        int i2 = Gservices.getInt(contentResolver, "music_autocache_duration_in_minutes", prefs.getAutoCacheDurationInMinutes());
        int i3 = Gservices.getInt(contentResolver, "music_autocache_frequency_in_minutes", 1440);
        int i4 = Gservices.getInt(contentResolver, "music_autocache_trigger_window_percentage", 40);
        DailyWindow.Builder startBuildingInMinutes = DailyWindow.Builder.startBuildingInMinutes(i, i2);
        startBuildingInMinutes.setFrequencyInMinutes(i3);
        startBuildingInMinutes.setVariableTriggerPercentage(i4);
        DailyWindow build = startBuildingInMinutes.build();
        if (LOGV) {
            String str = TAG;
            String valueOf = String.valueOf(build);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
            sb.append("DailyWindow: ");
            sb.append(valueOf);
            Log.i(str, sb.toString());
        }
        return build;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean updateSuggestedMixes(boolean updateInUse, boolean connectivityChange) {
        boolean cleanupIfDisabled;
        MusicPreferences musicPreferences = getMusicPreferences();
        Account streamingAccount = musicPreferences.getStreamingAccount();
        if (!new MusicSyncPolicy(MusicSyncPolicy.createMusicSyncPolicyContext(this, musicPreferences)).canSyncSuggestedMixes()) {
            if (LOGV) {
                Log.w(TAG, "No valid account for suggested mixes");
            }
            cleanupIfDisabled = true;
        } else {
            cleanupIfDisabled = new SuggestedMixUpdater(this, musicPreferences).cleanupIfDisabled(this);
        }
        if (cleanupIfDisabled) {
            resetState();
            disable();
            return false;
        }
        this.mDailyWindow = createDailyWindow(this, musicPreferences);
        int computeAccountHash = Store.computeAccountHash(streamingAccount);
        if (computeAccountHash != this.mSourceAccount) {
            Log.i(TAG, "New source account");
            resetState();
            this.mSourceAccount = computeAccountHash;
        }
        enableActionReceiver();
        if (updateInUse) {
            this.mAppUseTime = System.currentTimeMillis();
            saveState();
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis < this.mScheduledTriggerTime && !this.mDailyWindow.isInSameWindow(this.mLastAttemptTime, currentTimeMillis)) {
            if (LOGV) {
                Log.d(TAG, "Still before the scheduled trigger. Bailing");
            }
            return false;
        } else if (connectivityChange) {
            if (this.mConnectivityRecoveryTime == 0) {
                this.mConnectivityRecoveryTime = selectConnectivityRecoveryTime();
                saveState();
            }
            scheduleAlarm(this.mConnectivityRecoveryTime);
            return false;
        } else {
            if (this.mConnectivityRecoveryTime != 0) {
                if (LOGV) {
                    Log.d(TAG, "Recovered from connectivity change");
                }
                this.mConnectivityRecoveryTime = 0L;
                saveState();
            }
            if (!checkIfAppIsUsedAndReschedule() || !checkLastPlayedSuggestedMixTime()) {
                return false;
            }
            if (checkAttemptFrequencyAndReschedule()) {
                if (!this.mInitializedMixes) {
                    if (LOGV) {
                        Log.i(TAG, "Initial update");
                    }
                    doUpdate();
                    return true;
                }
                long j = this.mCurrentUpdateTriggerTime;
                if (j != 0) {
                    if (this.mDailyWindow.isInSameWindow(j, currentTimeMillis)) {
                        if (LOGV) {
                            String str = TAG;
                            String valueOf = String.valueOf(new Date(this.mCurrentUpdateTriggerTime));
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28);
                            sb.append("Continue update started at: ");
                            sb.append(valueOf);
                            Log.i(str, sb.toString());
                        }
                        doUpdate();
                        return true;
                    }
                    finishUpdate(false);
                    return false;
                }
                long j2 = this.mScheduledTriggerTime;
                if (j2 <= currentTimeMillis) {
                    if (LOGV) {
                        String str2 = TAG;
                        String valueOf2 = String.valueOf(new Date(this.mLastUpdateTriggerTime));
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 41);
                        sb2.append("Starting new update. Last update was at: ");
                        sb2.append(valueOf2);
                        Log.i(str2, sb2.toString());
                    }
                    doUpdate();
                    return true;
                } else if (LOGV) {
                    String str3 = TAG;
                    String valueOf3 = String.valueOf(new Date(this.mLastUpdateTriggerTime));
                    String valueOf4 = String.valueOf(new Date(j2));
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 49 + String.valueOf(valueOf4).length());
                    sb3.append("Too early to update. Last update: ");
                    sb3.append(valueOf3);
                    sb3.append(". Will update: ");
                    sb3.append(valueOf4);
                    Log.i(str3, sb3.toString());
                    return true;
                } else {
                    return true;
                }
            }
            return true;
        }
    }

    private void finishUpdate(boolean success) {
        if (LOGV) {
            Log.i(TAG, String.format("Finished update. Success: %b Started: %s", Boolean.valueOf(success), new Date(this.mCurrentUpdateTriggerTime)));
        }
        this.mLastUpdateTriggerTime = this.mCurrentUpdateTriggerTime;
        this.mCurrentUpdateTriggerTime = 0L;
        this.mCurrentUpdateRefreshedMixes = false;
        saveState();
        scheduleDailyWindowAlarm(this.mDailyWindow, this.mLastUpdateTriggerTime);
    }

    private void doUpdate() {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.mCurrentUpdateTriggerTime == 0) {
            this.mCurrentUpdateTriggerTime = currentTimeMillis;
            this.mCurrentUpdateRefreshedMixes = false;
        }
        this.mLastAttemptTime = currentTimeMillis;
        saveState();
        if (!this.mCurrentUpdateRefreshedMixes) {
            if (!new SuggestedMixUpdater(this, getMusicPreferences()).updateMixes()) {
                Log.w(TAG, "Suggested mix update failed");
                scheduleDailyWindowAlarm(this.mDailyWindow, System.currentTimeMillis());
                return;
            }
            this.mCurrentUpdateRefreshedMixes = true;
            this.mInitializedMixes = true;
            saveState();
        }
        finishUpdate(true);
    }

    private boolean checkAttemptFrequencyAndReschedule() {
        if (this.mLastAttemptTime <= 0) {
            if (LOGV) {
                Log.i(TAG, "Attempt allowed: no previous");
            }
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.mLastAttemptTime;
        if (currentTimeMillis > this.mDailyWindow.geFrequencyInMillisec()) {
            if (LOGV) {
                String str = TAG;
                StringBuilder sb = new StringBuilder(62);
                sb.append("Attempt allowed: ");
                sb.append(currentTimeMillis);
                sb.append(" exceeds window frequency");
                Log.d(str, sb.toString());
            }
            return true;
        }
        long j = Gservices.getLong(getContentResolver(), "music_autocache_min_retry_delay_seconds", 3600L) * 1000;
        if (currentTimeMillis > j) {
            if (LOGV) {
                String str2 = TAG;
                StringBuilder sb2 = new StringBuilder(85);
                sb2.append("Attempt allowed: ");
                sb2.append(currentTimeMillis);
                sb2.append(" exceeds retry frequency of ");
                sb2.append(j);
                Log.d(str2, sb2.toString());
            }
            return true;
        }
        if (LOGV) {
            String str3 = TAG;
            String valueOf = String.valueOf(new Date(this.mLastAttemptTime));
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 68);
            sb3.append("Attempt disallowed. Previous: ");
            sb3.append(valueOf);
            sb3.append(" Retry frequency: ");
            sb3.append(j);
            Log.d(str3, sb3.toString());
        }
        scheduleAlarm(this.mLastAttemptTime + j + 1000);
        return false;
    }

    private boolean checkIfAppIsUsedAndReschedule() {
        long j = this.mLastUpdateTriggerTime;
        if (j > 0 && this.mAppUseTime < j) {
            long mostRecentPlayDate = Store.getInstance(this).getMostRecentPlayDate();
            if (mostRecentPlayDate > this.mAppUseTime) {
                this.mAppUseTime = mostRecentPlayDate;
                saveState();
            }
            if (this.mAppUseTime >= this.mLastUpdateTriggerTime) {
                return true;
            }
            if (LOGV) {
                String str = TAG;
                String valueOf = String.valueOf(new Date(this.mAppUseTime));
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
                sb.append("Not used since ");
                sb.append(valueOf);
                Log.i(str, sb.toString());
            }
            if (LOGV) {
                String str2 = TAG;
                String valueOf2 = String.valueOf(new Date(mostRecentPlayDate));
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 17);
                sb2.append("Not played since ");
                sb2.append(valueOf2);
                Log.i(str2, sb2.toString());
            }
            scheduleDailyWindowAlarm(this.mDailyWindow, System.currentTimeMillis());
            return false;
        }
        return true;
    }

    private long selectConnectivityRecoveryTime() {
        long currentTimeMillis = System.currentTimeMillis() + (new Random().nextInt(Gservices.getInt(getContentResolver(), "music_max_connectivity_restore_delay_seconds", 180)) * 1000);
        if (LOGV) {
            String str = TAG;
            String valueOf = String.valueOf(new Date(currentTimeMillis));
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32);
            sb.append("Delaying network activity until ");
            sb.append(valueOf);
            Log.d(str, sb.toString());
        }
        return currentTimeMillis;
    }

    private void enableActionReceiver() {
        SystemUtils.setComponentEnabled(this, ActionReceiver.class, true);
    }

    private void scheduleDailyWindowAlarm(DailyWindow window, long lastTriggerTime) {
        this.mScheduledTriggerTime = window.getTriggerTime(lastTriggerTime);
        saveState();
        scheduleAlarm(this.mScheduledTriggerTime);
    }

    private void scheduleAlarm(long date) {
        changeAlarmEnabledState(Long.valueOf(date));
    }

    private void disable() {
        SystemUtils.setComponentEnabled(this, ActionReceiver.class, false);
        changeAlarmEnabledState(null);
    }

    private void changeAlarmEnabledState(Long when) {
        AlarmManager alarmManager = (AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(this, ActionReceiver.class);
        intent.setAction("com.google.android.music.leanback.AUTO_CACHE_ALARM");
        PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, intent, 0);
        if (when != null) {
            if (LOGV) {
                String str = TAG;
                String valueOf = String.valueOf(new Date(when.longValue()));
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
                sb.append("Set alarm for: ");
                sb.append(valueOf);
                Log.i(str, sb.toString());
            }
            alarmManager.set(0, when.longValue(), broadcast);
            return;
        }
        alarmManager.cancel(broadcast);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadState() {
        SharedPreferences sharedPreferences = getSharedPreferences("autocache.prefs", 0);
        this.mLastUpdateTriggerTime = sharedPreferences.getLong("last.update.time", 0L);
        this.mCurrentUpdateTriggerTime = sharedPreferences.getLong("current.update.time", 0L);
        this.mScheduledTriggerTime = sharedPreferences.getLong("scheduled.trigger.time", 0L);
        this.mCurrentUpdateRefreshedMixes = sharedPreferences.getBoolean("current.update.mixes.refreshed", false);
        this.mInitializedMixes = sharedPreferences.getBoolean("initialized", false);
        this.mSourceAccount = sharedPreferences.getInt(PublicContentProviderConstants.Account.PATH, 0);
        this.mLastAttemptTime = sharedPreferences.getLong("last.attempt.time", 0L);
        this.mAppUseTime = sharedPreferences.getLong("app.use.time", 0L);
        this.mConnectivityRecoveryTime = sharedPreferences.getLong("connectivity.recovery.time", 0L);
        if (LOGV) {
            Log.d(TAG, String.format("State: lastUpdateTrigger=%s, currentUpdateTrigger=%s, scheduledTrigger=%s, currentUpdateRefreshedMixes=%s, initializedMixes=%s, sourceAccount=%s, lastAttempt=%s, appUseTime=%s, connectivityRecoveryTime=%s", new Date(this.mLastUpdateTriggerTime), new Date(this.mCurrentUpdateTriggerTime), new Date(this.mScheduledTriggerTime), Boolean.valueOf(this.mCurrentUpdateRefreshedMixes), Boolean.valueOf(this.mInitializedMixes), Integer.valueOf(this.mSourceAccount), new Date(this.mLastAttemptTime), new Date(this.mAppUseTime), new Date(this.mConnectivityRecoveryTime)));
        }
    }

    private void saveState() {
        SharedPreferences.Editor edit = getSharedPreferences("autocache.prefs", 0).edit();
        edit.putLong("last.update.time", this.mLastUpdateTriggerTime);
        edit.putLong("current.update.time", this.mCurrentUpdateTriggerTime);
        edit.putLong("scheduled.trigger.time", this.mScheduledTriggerTime);
        edit.putBoolean("current.update.mixes.refreshed", this.mCurrentUpdateRefreshedMixes);
        edit.putBoolean("initialized", this.mInitializedMixes);
        edit.putInt(PublicContentProviderConstants.Account.PATH, this.mSourceAccount);
        edit.putLong("last.attempt.time", this.mLastAttemptTime);
        edit.putLong("app.use.time", this.mAppUseTime);
        edit.putLong("connectivity.recovery.time", this.mConnectivityRecoveryTime);
        edit.commit();
    }

    void resetState() {
        this.mLastUpdateTriggerTime = 0L;
        this.mCurrentUpdateTriggerTime = 0L;
        this.mScheduledTriggerTime = 0L;
        this.mCurrentUpdateRefreshedMixes = false;
        this.mInitializedMixes = false;
        this.mSourceAccount = 0;
        this.mAppUseTime = 0L;
        this.mLastAttemptTime = 0L;
        this.mConnectivityRecoveryTime = 0L;
        saveState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startWakefulService(Context context, Intent broadcastIntent) {
        String str;
        String action = broadcastIntent.getAction();
        if ("com.google.android.music.START_DOWNLOAD_SCHEDULING".equals(action)) {
            str = "com.google.android.music.leanback.APP_IN_USE";
        } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            if (broadcastIntent.getBooleanExtra("noConnectivity", false)) {
                if (LOGV) {
                    Log.d(TAG, "Ignoring connectivity loss");
                    return;
                }
                return;
            }
            str = "com.google.android.music.leanback.CONNECTIVITY_CHANGE";
        } else if (!"android.intent.action.ACTION_POWER_CONNECTED".equals(action)) {
            str = "com.google.android.music.leanback.ACTIVATE_AUTO_CACHE";
        } else {
            str = "com.google.android.music.leanback.POWER_CONNECTED";
        }
        Intent intent = new Intent(context, AutoCacheSchedulingService.class);
        intent.setAction(str);
        if (Build.VERSION.SDK_INT < 26) {
            if (WakefulBroadcastReceiver.startWakefulService(context, intent) == null) {
                Log.e(TAG, "Failed to start AutoCaching service");
                return;
            }
            return;
        }
        context.startForegroundService(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAutoCaching() {
        Log.i(TAG, "Start autocaching.");
        sendInitScheduleMessage(this.mStartId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopAutoCaching() {
        Log.i(TAG, "Stop autocaching.");
        sendCancelDownloadsMessage(this.mStartId);
        stopForegroundService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkAutoCacheConditions(boolean powerConnected) {
        boolean isAutoCachingEnabled = getMusicPreferences().isAutoCachingEnabled();
        boolean isBatteryCharging = SystemUtils.isBatteryCharging(this);
        if (powerConnected && !isBatteryCharging) {
            if (LOGV) {
                Log.d(TAG, "Power connected but stale charging state detected. Overriding.");
            }
            isBatteryCharging = true;
        }
        boolean hasHighSpeedConnection = hasHighSpeedConnection();
        boolean checkAutoCacheWindow = checkAutoCacheWindow();
        if (LOGV) {
            Log.d(TAG, String.format("autoCacheConditions: enabled=%s, charging=%s, onWifi=%s, inWindow=%s", Boolean.valueOf(isAutoCachingEnabled), Boolean.valueOf(isBatteryCharging), Boolean.valueOf(hasHighSpeedConnection), Boolean.valueOf(checkAutoCacheWindow)));
        }
        return isAutoCachingEnabled && isBatteryCharging && hasHighSpeedConnection && checkAutoCacheWindow;
    }

    private boolean checkLastPlayedSuggestedMixTime() {
        if (LOGV) {
            Log.d(TAG, "Checking last time a suggested mix was played.");
        }
        if (!this.mInitializedMixes) {
            if (LOGV) {
                Log.d(TAG, "The mixes have never been initialized.  We should update regardless of last played suggested mix time.  Skip check.");
            }
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long lastTimeSuggestedMixPlayedMillis = currentTimeMillis - getMusicPreferences().getLastTimeSuggestedMixPlayedMillis();
        long j = currentTimeMillis - this.mLastAttemptTime;
        ContentResolver contentResolver = getContentResolver();
        long j2 = Gservices.getLong(contentResolver, "music_time_since_suggested_mix_played_lower_update_threshold_hours", 24L);
        long convert = TimeUnit.MILLISECONDS.convert(j2, TimeUnit.HOURS);
        if (lastTimeSuggestedMixPlayedMillis < convert) {
            if (LOGV) {
                Log.d(TAG, String.format("Time elapsed since the last update is recent enough to allow updating, ok to update.  timeElapsed=%dms lowerLimit=%dms", Long.valueOf(lastTimeSuggestedMixPlayedMillis), Long.valueOf(convert)));
            }
            return true;
        }
        long j3 = Gservices.getLong(contentResolver, "music_time_since_suggested_mix_played_upper_threshold_hours", 168L);
        long convert2 = TimeUnit.MILLISECONDS.convert(j3, TimeUnit.HOURS);
        if (j >= convert2) {
            if (LOGV) {
                Log.d(TAG, String.format("Time elapsed since the last update is more than the maximum time between updates.  Ok to update.  timeElapsed=%dms maxTime=%dms", Long.valueOf(j), Long.valueOf(convert2)));
            }
            return true;
        }
        if (LOGV) {
            Log.d(TAG, String.format("Too soon to update mixes - not played within %d hours and already updated within %d hours", Long.valueOf(j2), Long.valueOf(j3)));
        }
        return false;
    }

    private boolean hasHighSpeedConnection() {
        return getNetworkConnectivityMonitor().isUnmeteredWifiOrEthernetConnected();
    }

    private boolean checkAutoCacheWindow() {
        if (this.mDailyWindow == null) {
            this.mDailyWindow = createDailyWindow(this, getMusicPreferences());
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.mDailyWindow.isInWindow(this.mLastUpdateTriggerTime)) {
            if (LOGV) {
                Log.d(TAG, "Last update was outside the window");
            }
            return this.mDailyWindow.isInWindow(currentTimeMillis);
        }
        return this.mDailyWindow.isInSameWindow(this.mLastUpdateTriggerTime, currentTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.AbstractSchedulingService
    public void notifyDownloadCompleted(TrackDownloadRequest request, TrackDownloadProgress progress) {
        if (progress.isSavable()) {
            storeInCache(request, progress);
            Document document = new Document();
            document.setType(Document.Type.TRACK);
            document.setId(request.getId().getId());
            this.mArtRequests.add(Factory.getArtResolver(this).getArt(Factory.getArtDescriptorFactory().createArtDescriptor(ArtType.PLAY_CARD, ArtDescriptor.SizeHandling.SLOPPY, MusicPreferences.getDefaultBucketedArtSize(), 1.0f, document, false), this.mArtListener));
        } else {
            deleteFromStorage(request);
        }
        getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.AbstractSchedulingService
    public void notifyDownloadFailed(TrackDownloadRequest request, TrackDownloadProgress progress) {
        deleteFromStorage(request);
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected void notifyAllWorkFinished() {
        Log.i(TAG, "All work finished.");
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected void notifyDownloadStarting() {
        Log.i(TAG, "Download starting.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.AbstractSchedulingService
    public void notifyDownloadProgress(float progressRatio, TrackDownloadProgress progress) {
        if (LOGV) {
            Log.d(TAG, String.format("id=%s, title=%s, progressRatio=%f", progress.getId(), progress.getTrackTitle(), Float.valueOf(progressRatio)));
        }
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected void notifyDisabled(DisableReason reason) {
        String str = TAG;
        String valueOf = String.valueOf(reason);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 10);
        sb.append("Disabled: ");
        sb.append(valueOf);
        Log.i(str, sb.toString());
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected List<TrackDownloadRequest> getNextDownloads(TrackCacheManager cacheManager, Collection<Long> blacklistIds) throws OutOfSpaceException {
        MusicFile musicFile;
        ArrayList arrayList = new ArrayList();
        if (!checkAutoCacheConditions(false)) {
            if (LOGV) {
                Log.i(TAG, "getNextDownloads: Conditions for autocache not met. Stopping.");
            }
            return arrayList;
        }
        ContentIdentifier[] nextAutoCacheDownloads = getAutoCacheManager().getNextAutoCacheDownloads(1, blacklistIds);
        if (nextAutoCacheDownloads == null) {
            if (LOGV) {
                Log.d(TAG, "getNextDownloads: trackIds=null");
            }
            return arrayList;
        }
        if (LOGV) {
            String str = TAG;
            int length = nextAutoCacheDownloads.length;
            StringBuilder sb = new StringBuilder(45);
            sb.append("getNextDownloads: trackIds.length=");
            sb.append(length);
            Log.d(str, sb.toString());
        }
        for (ContentIdentifier contentIdentifier : nextAutoCacheDownloads) {
            try {
                musicFile = MusicFile.getSummaryMusicFile(Store.getInstance(this), contentIdentifier.getId());
            } catch (DataNotFoundException e) {
                Log.w(TAG, "Failed to load track data: ", e);
                musicFile = null;
            }
            if (musicFile != null) {
                FileLocation tempFileLocation = cacheManager.getTempFileLocation(contentIdentifier, TrackOwner.AUTOCACHE.ordinal(), musicFile.getSize(), 2, TrackDownloadRequest.PRIORITY_AUTOCACHE);
                if (tempFileLocation == null) {
                    Log.w(TAG, "Failed to get file location.");
                    throw new OutOfSpaceException("Failed to get file location.");
                }
                arrayList.add(new TrackDownloadRequest(contentIdentifier, musicFile.getTitle(), musicFile.getSourceId(), musicFile.getSourceAccount(), TrackDownloadRequest.PRIORITY_AUTOCACHE, TrackOwner.AUTOCACHE, 0L, false, tempFileLocation, null, false, DownloadUtils.requestedAudioQualityToLocalCopyQuality(getMusicPreferences().getDownloadQuality()), 0, false));
            }
        }
        return arrayList;
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected long getRemainingDownloadSize() {
        return getAutoCacheManager().getRemainingSizeToAutoCache();
    }

    private AutoCacheManager getAutoCacheManager() {
        return Store.getInstance(this).getAutoCacheManager();
    }

    /* loaded from: classes.dex */
    public static class EnablingReceiver extends LifecycleLoggedWakefulBroadcastReceiver {
        @Override // com.google.android.music.lifecycle.LifecycleLoggedWakefulBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            if (AutoCacheSchedulingService.LOGV) {
                String str = AutoCacheSchedulingService.TAG;
                String valueOf = String.valueOf(intent.getAction());
                Log.i(str, valueOf.length() != 0 ? "EnablingReceiver action:".concat(valueOf) : new String("EnablingReceiver action:"));
            }
            AutoCacheSchedulingService.startWakefulService(context, intent);
        }
    }

    /* loaded from: classes.dex */
    public static class ActionReceiver extends LifecycleLoggedWakefulBroadcastReceiver {
        @Override // com.google.android.music.lifecycle.LifecycleLoggedWakefulBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            if (AutoCacheSchedulingService.LOGV) {
                String str = AutoCacheSchedulingService.TAG;
                String valueOf = String.valueOf(intent.getAction());
                Log.i(str, valueOf.length() != 0 ? "ActionReceiver action:".concat(valueOf) : new String("ActionReceiver action:"));
            }
            AutoCacheSchedulingService.startWakefulService(context, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.AbstractSchedulingService
    public Long getIdFromProgress(TrackDownloadProgress progress) {
        return Long.valueOf(progress.getId().getId());
    }

    @Override // com.google.android.music.download.AbstractSchedulingService
    protected boolean isDownloadingPaused() {
        return false;
    }
}
