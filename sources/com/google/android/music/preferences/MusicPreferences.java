package com.google.android.music.preferences;

import android.accounts.Account;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.PeriodicSync;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gsf.Gservices;
import com.google.android.music.Feature;
import com.google.android.music.MusicGservicesKeys;
import com.google.android.music.NautilusStatus;
import com.google.android.music.api.MusicContentApi;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.cloudclient.RadioFeedRequest;
import com.google.android.music.config.ConfigManager;
import com.google.android.music.download.DownloadUtils;
import com.google.android.music.download.cache.CacheLocation;
import com.google.android.music.download.cache.CacheLocationManager;
import com.google.android.music.download.cache.StorageMigrationService;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.purchase.Finsky;
import com.google.android.music.store.MusicContent;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.sync.google.MusicPeriodicUpdater;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicGoogleAuthUtil;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PrivacyUtil;
import com.google.android.music.utils.SystemUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.security.SecureRandom;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class MusicPreferences {
    @AutoBackup
    static final String AUTO_CACHE_ON = "AutoCacheOn";
    @AutoBackup
    static final String CACHE_STREAMED_MUSIC = "CacheStreamed";
    @AutoBackup
    public static final String CONTENT_FILTER = "ContentFilter";
    @AutoBackup
    public static final String DOWNLOAD_QUALITY = "DownloadQuality";
    @AutoBackup
    public static final String OFFLINEDL_ONLY_ON_WIFI = "OfflineDLOnlyOnWifi";
    @AutoBackup
    public static final String STREAM_MOBILE_QUALITY = "StreamMobileQuality";
    @AutoBackup
    public static final String STREAM_ONLY_ON_WIFI = "StreamOnlyOnWifi";
    @AutoBackup
    public static final String STREAM_QUALITY = "StreamQuality";
    @AutoBackup
    public static final String STREAM_WIFI_QUALITY = "StreamWifiQuality";
    private final Clock mClock;
    private final Context mContext;
    private final MusicPreferencesDatasource mDatasource;
    private boolean mIsLimitAdTrackingEnabled = true;
    private final Runnable mRefreshStreamingEnabledRunnable = new Runnable() { // from class: com.google.android.music.preferences.MusicPreferences.1
        @Override // java.lang.Runnable
        public void run() {
            MusicPreferences.this.refreshStreamingEnabledSync();
        }
    };
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PREFERENCES);
    private static final String[] ACCOUNT_DEPENDENT_PREF_KEYS = {"DisplayOptions", "forceSignup"};
    private static final String[] DEPRECATED_KEYS = {"databaseVersion", "StreamOnlyHighQuality", "thrillerPageLandingNumber"};
    private static final int MSG_REFRESH_STREAMING_ENABLED = AsyncWorkers.getUniqueMessageType(AsyncWorkers.getBackendServiceWorker());

    /* loaded from: classes2.dex */
    public static class Factory {
        public MusicPreferences newInstance(Context context, Clock clock, ConfigManager configManager) {
            return new MusicPreferences(context.getApplicationContext(), clock, new MusicPreferencesConfigManagerDatasource(configManager));
        }
    }

    MusicPreferences(Context context, Clock clock, MusicPreferencesDatasource datasource) {
        this.mContext = context.getApplicationContext();
        this.mClock = clock;
        this.mDatasource = datasource;
        resetCacheFromSharedPreferences();
        ArtPreferences.initialize(this.mContext);
        this.mDatasource.bindToPreferenceService();
    }

    public synchronized boolean waitForFullyLoaded() {
        return this.mDatasource.waitForServiceConnection();
    }

    private void refreshStreamingEnabled() {
        if (MusicUtils.isMainProcess(this.mContext)) {
            AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), MSG_REFRESH_STREAMING_ENABLED, this.mRefreshStreamingEnabledRunnable, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshStreamingEnabledSync() {
        if (!upgradeLegacyInvalidAccount()) {
            Account syncAccount = getSyncAccount();
            if (syncAccount == null) {
                setStreamingAccountAsync(null);
            } else {
                if (LOGV) {
                    String valueOf = String.valueOf(PrivacyUtil.accountNameToString(syncAccount.name));
                    Log.d("MusicPreferences", valueOf.length() != 0 ? "Re-setting music sync state for account ".concat(valueOf) : new String("Re-setting music sync state for account "));
                }
                ContentResolver.setIsSyncable(syncAccount, "com.google.android.music.MusicContent", 1);
            }
        }
        refreshNetworkUsageComponent();
        this.mDatasource.notifyPreferenceChangeListeners(null);
        maybeEnableUpgradeSync();
    }

    private boolean upgradeLegacyInvalidAccount() {
        String stringPreference = getStringPreference("InvalidSelectedAccount", null);
        if (stringPreference == null) {
            return LOGV;
        }
        String valueOf = String.valueOf(PrivacyUtil.accountNameToString(stringPreference));
        Log.i("MusicPreferences", valueOf.length() != 0 ? "Attempting to upgrade legacy account ".concat(valueOf) : new String("Attempting to upgrade legacy account "));
        setPreference("InvalidSelectedAccount", null);
        if (TextUtils.isEmpty(stringPreference)) {
            Log.w("MusicPreferences", "Skipping upgrade of empty of legacy invalid account");
            return LOGV;
        }
        Account syncAccount = getSyncAccount();
        if (syncAccount != null) {
            if (stringPreference.equals(syncAccount.name)) {
                String accountNameToString = PrivacyUtil.accountNameToString(stringPreference);
                StringBuilder sb = new StringBuilder(String.valueOf(accountNameToString).length() + 65);
                sb.append("Skipping upgrade of legacy invalid account ");
                sb.append(accountNameToString);
                sb.append(". It's aleady selected");
                Log.w("MusicPreferences", sb.toString());
                return LOGV;
            }
            String accountNameToString2 = PrivacyUtil.accountNameToString(stringPreference);
            String valueOf2 = String.valueOf(syncAccount);
            StringBuilder sb2 = new StringBuilder(String.valueOf(accountNameToString2).length() + 80 + String.valueOf(valueOf2).length());
            sb2.append("Skipping upgrade of legacy invalid account ");
            sb2.append(accountNameToString2);
            sb2.append(". Another account is aleady selected ");
            sb2.append(valueOf2);
            Log.w("MusicPreferences", sb2.toString());
            return LOGV;
        }
        Account resolveAccount = resolveAccount(stringPreference);
        if (resolveAccount == null) {
            String valueOf3 = String.valueOf(PrivacyUtil.accountNameToString(stringPreference));
            Log.w("MusicPreferences", valueOf3.length() != 0 ? "Failed to resolve legacy invalid account ".concat(valueOf3) : new String("Failed to resolve legacy invalid account "));
            return LOGV;
        }
        setInvalidStreamingAccountAsync(resolveAccount);
        return true;
    }

    public boolean isXLargeScreen() {
        if (this.mContext.getResources().getConfiguration().screenWidthDp >= 1000) {
            return true;
        }
        return LOGV;
    }

    public boolean isLargeScreen() {
        if (this.mContext.getResources().getConfiguration().screenWidthDp >= 570) {
            return true;
        }
        return LOGV;
    }

    public boolean isTabletMusicExperience() {
        if (isLargeScreen() || isXLargeScreen()) {
            return true;
        }
        return LOGV;
    }

    public boolean isWearSyncAvailable() {
        return (!Gservices.getBoolean(this.mContext.getContentResolver(), "music_wear_sync_enabled", true) || Build.VERSION.SDK_INT >= 26) ? LOGV : getBooleanPreference("wearSyncAvailable", LOGV);
    }

    public void setWearSyncAvailable(boolean available) {
        setPreference("wearSyncAvailable", Boolean.valueOf(available));
    }

    public void setHasEverDownloaded(boolean hasEverDownloaded) {
        setPreference("everDownloaded", Boolean.valueOf(hasEverDownloaded));
    }

    public boolean isWearSyncEnabled() {
        return getBooleanPreference("WearSyncEnabled", LOGV);
    }

    public boolean isNotificationForMarketingEnabled() {
        return getBooleanPreference("NotificationForMarketingEnabled", true);
    }

    public void setNotificationForMarketingEnabled(boolean enabled) {
        setPreference("NotificationForMarketingEnabled", Boolean.valueOf(enabled));
    }

    public boolean isHeadphoneRecommendationNotificationEnabled() {
        return getBooleanPreference("NotificationHeadphoneRecommendation", Feature.get().isHeadphoneNotificationV2BroadcastReceiverEnabled(this.mContext));
    }

    public void setHeadphoneRecommendationNotificationEnabled(boolean shouldEnable) {
        if (!isHeadphoneRecommendationNotificationEnabled() && shouldEnable) {
            resetHeadphoneRecNoInteractionCount();
        }
        setPreference("NotificationHeadphoneRecommendation", Boolean.valueOf(shouldEnable));
    }

    public int getHeadphoneRecImpressionCount() {
        return getIntPreference("NashvilleImpressionCount", 0);
    }

    public int getHeadphoneRecNoInteractionCount() {
        return getIntPreference("NashvilleNoInteractionCount", 0);
    }

    public void resetHeadphoneRecNoInteractionCount() {
        setPreference("NashvilleNoInteractionCount", 0);
    }

    public void incrementHeadphoneRecNoInteractionCount() {
        setPreference("NashvilleNoInteractionCount", Integer.valueOf(getHeadphoneRecNoInteractionCount() + 1));
    }

    public boolean noInteractionWithHeadphoneRecs() {
        int headphoneRecImpressionCount = getHeadphoneRecImpressionCount();
        int headphoneRecNoInteractionCount = getHeadphoneRecNoInteractionCount();
        if (((headphoneRecImpressionCount == 5 && headphoneRecImpressionCount == headphoneRecNoInteractionCount) ? true : LOGV) || headphoneRecNoInteractionCount >= 10) {
            return true;
        }
        return LOGV;
    }

    public Account getStreamingAccount() {
        if (!isValidAccount()) {
            return null;
        }
        return getSyncAccount();
    }

    public boolean hasStreamingAccount() {
        if (getStreamingAccount() != null) {
            return true;
        }
        return LOGV;
    }

    public Account getSyncAccount() {
        if (isConfiguredSyncAccount()) {
            return resolveAccount(getStringPreference("SelectedAccount", null));
        }
        return null;
    }

    public Account resolveAccount(String username) {
        if (username == null) {
            return null;
        }
        Account[] accountArr = new Account[0];
        try {
            accountArr = MusicGoogleAuthUtil.getAccounts(this.mContext, "com.google");
        } catch (RemoteException e) {
            android.util.Log.v("MusicPreferences", "Unable to get accounts: unable to query accounts content provider");
        }
        for (int i = 0; i < accountArr.length; i++) {
            if (accountArr[i].name.equals(username)) {
                return accountArr[i];
            }
        }
        return null;
    }

    public void validateStreamingAccount() {
        if (isConfiguredSyncAccount() && getSyncAccount() == null) {
            setStreamingAccountAsync(null);
        }
    }

    private boolean isConfiguredSyncAccount() {
        if (getStringPreference("SelectedAccount", null) != null) {
            return true;
        }
        return LOGV;
    }

    public void disableAutoSelect() {
        setPreference("AccountAutoSelectEnabled", Boolean.valueOf((boolean) LOGV));
    }

    public boolean isAccountAutoSelectEnabled() {
        return getBooleanPreference("AccountAutoSelectEnabled", true);
    }

    private void clearContentResolverSyncForUnselectedAccounts() {
        clearContentResolverSyncForUnmatchedAccounts(getSyncAccount());
    }

    private void clearContentResolverSyncForUnmatchedAccounts(Account selectedAccount) {
        Account[] accounts;
        try {
            for (Account account : MusicGoogleAuthUtil.getAccounts(this.mContext, "com.google")) {
                if (!account.equals(selectedAccount)) {
                    ContentResolver.cancelSync(account, "com.google.android.music.MusicContent");
                    ContentResolver.setSyncAutomatically(account, "com.google.android.music.MusicContent", LOGV);
                    ContentResolver.setIsSyncable(account, "com.google.android.music.MusicContent", 0);
                    for (PeriodicSync periodicSync : ContentResolver.getPeriodicSyncs(account, "com.google.android.music.MusicContent")) {
                        ContentResolver.removePeriodicSync(periodicSync.account, periodicSync.authority, periodicSync.extras);
                    }
                }
            }
        } catch (RemoteException e) {
            android.util.Log.v("MusicPreferences", "Unable to get accounts: unable to query accounts content provider");
        }
    }

    public boolean autoSelectStreamingAccount(Account newAccount) {
        if (!isConfiguredSyncAccount() && isAccountAutoSelectEnabled()) {
            setStreamingAccountAsync(newAccount);
            Log.i("MusicPreferences", "Account auto-selected");
            return true;
        }
        return LOGV;
    }

    public ListenableFuture<Void> setStreamingAccountAsync(Account newAccount) {
        return setStreamingAccount(newAccount, true, LOGV);
    }

    public void setStreamingAccountSync(Account newAccount) {
        setStreamingAccount(newAccount, true, true);
    }

    public ListenableFuture<Void> setInvalidStreamingAccountAsync(Account newAccount) {
        return setStreamingAccount(newAccount, LOGV, LOGV);
    }

    public void setInvalidStreamingAccountSync(Account newAccount) {
        setStreamingAccount(newAccount, LOGV, true);
    }

    private ListenableFuture<Void> setStreamingAccount(Account newAccount, boolean isValid, boolean runSync) {
        Preconditions.checkArgument((runSync && MusicUtils.isMainThread()) ? LOGV : true, "cannot run as sync on main thread");
        if (LOGV) {
            Log.d("MusicPreferences", "setStreamingAccount");
        }
        if (newAccount != null && !"com.google".equals(newAccount.type)) {
            String valueOf = String.valueOf(newAccount.type);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid account type: ".concat(valueOf) : new String("Invalid account type: "));
        }
        setUserActiveForSyncTimestamp();
        setIsValidAccount(isValid);
        String stringPreference = getStringPreference("SelectedAccount", null);
        Account account = stringPreference == null ? null : new Account(stringPreference, "com.google");
        if ((account != null && account.equals(newAccount)) || (account == null && newAccount == null)) {
            return Futures.immediateFuture(null);
        }
        clearTempNautilusStatus();
        final String str = newAccount != null ? newAccount.name : null;
        ListenableFuture<Void> preference = setPreference("SelectedAccount", str);
        Futures.addCallback(preference, new FutureCallback<Void>(this) { // from class: com.google.android.music.preferences.MusicPreferences.2
            @Override // com.google.common.util.concurrent.FutureCallback
            public void onSuccess(Void result) {
                if (MusicPreferences.LOGV) {
                    String valueOf2 = String.valueOf(str);
                    Log.d("MusicPreferences", valueOf2.length() != 0 ? "New Active account: ".concat(valueOf2) : new String("New Active account: "));
                }
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public void onFailure(Throwable t) {
                String valueOf2 = String.valueOf(str);
                Log.wtf("MusicPreferences", valueOf2.length() != 0 ? "Unable to set new active account: ".concat(valueOf2) : new String("Unable to set new active account: "), t);
            }
        }, MoreExecutors.directExecutor());
        clearAccountDependentPreferences();
        if (account != null) {
            ContentResolver.cancelSync(account, "com.google.android.music.MusicContent");
            ContentResolver.setSyncAutomatically(account, "com.google.android.music.MusicContent", LOGV);
            ContentResolver.setIsSyncable(account, "com.google.android.music.MusicContent", 0);
        }
        ListenableFuture<Void> switchAccountAsync = switchAccountAsync(account, newAccount, preference);
        if (runSync) {
            try {
                switchAccountAsync.get();
            } catch (InterruptedException | ExecutionException e) {
                String format = String.format("Exception while switching accounts: old=%s new=%s", account, newAccount);
                Log.e("MusicPreferences", format, e);
                throw new RuntimeException(format, e);
            }
        }
        refreshNetworkUsageComponent();
        return switchAccountAsync;
    }

    private void clearAccountDependentPreferences() {
        for (String str : ACCOUNT_DEPENDENT_PREF_KEYS) {
            resetPreference(str);
        }
    }

    @Deprecated
    public boolean isValidAccount() {
        return !getBooleanPreference("isInvalidAccount", LOGV);
    }

    @Deprecated
    public void setIsValidAccount(boolean isValid) {
        if (LOGV) {
            Log.d("MusicPreferences", "setIsValidAccount");
        }
        setPreference("isInvalidAccount", Boolean.valueOf(!isValid));
    }

    public String getSeletectedAccountForDisplay() {
        Account syncAccount = getSyncAccount();
        if (syncAccount != null) {
            return syncAccount.name;
        }
        return getStringPreference("InvalidSelectedAccount", null);
    }

    private ListenableFuture<Void> switchAccountAsync(final Account oldAccount, final Account newAccount, final ListenableFuture<Void> setActiveAccountFuture) {
        final SettableFuture create = SettableFuture.create();
        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.preferences.MusicPreferences.3
            @Override // java.lang.Runnable
            public void run() {
                if (MusicPreferences.LOGV) {
                    Log.d("MusicPreferences", "switchAccountAsync runnable");
                }
                ContentValues contentValues = new ContentValues(2);
                Account account = newAccount;
                if (account == null) {
                    contentValues.putNull("name");
                    contentValues.putNull("type");
                } else {
                    contentValues.put("name", account.name);
                    contentValues.put("type", newAccount.type);
                }
                ListenableFuture listenableFuture = setActiveAccountFuture;
                if (listenableFuture != null) {
                    try {
                        listenableFuture.get();
                    } catch (InterruptedException | ExecutionException e) {
                        String valueOf = String.valueOf(newAccount.name);
                        Log.wtf("MusicPreferences", valueOf.length() != 0 ? "Couldn't set new active account: ".concat(valueOf) : new String("Couldn't set new active account: "), e);
                    }
                }
                MusicPreferences.this.mContext.getContentResolver().update(Uri.withAppendedPath(MusicContentApi.CONTENT_URI, "setAccount"), contentValues, null, null);
                Intent intent = new Intent("com.google.android.music.accountchanged");
                intent.putExtra("com.google.android.music.newaccount", newAccount);
                Account account2 = oldAccount;
                if (account2 != null) {
                    intent.putExtra("com.google.android.music.oldaccount", account2);
                }
                MusicPreferences.this.mContext.sendBroadcast(intent);
                create.set(null);
            }
        });
        return create;
    }

    private void refreshNetworkUsageComponent() {
        int i;
        if (isConfiguredSyncAccount()) {
            i = 1;
        } else {
            i = 2;
        }
        ComponentName componentName = new ComponentName(this.mContext, "com.google.android.music.Settings.NetworkUsage");
        PackageManager packageManager = this.mContext.getPackageManager();
        if (!packageManager.queryIntentActivities(new Intent().setComponent(componentName), 65536).isEmpty()) {
            packageManager.setComponentEnabledSetting(componentName, i, 1);
        }
    }

    @Deprecated
    public boolean isStoreAvailablilityVerified() {
        return getBooleanPreference("storeAvailable", LOGV);
    }

    public void setStoreAvailabilityVerified(boolean value) {
        StringBuilder sb = new StringBuilder(33);
        sb.append("Setting store availability: ");
        sb.append(value);
        Log.i("MusicPreferences", sb.toString());
        setPreference("storeAvailable", Boolean.valueOf(value));
    }

    public boolean getClearMusicTierContent() {
        return getBooleanPreference("clearMusicTierContent", LOGV);
    }

    public void setClearMusicTierContent(boolean value) {
        setPreference("clearMusicTierContent", Boolean.valueOf(value));
    }

    public boolean getResetSyncState() {
        return getBooleanPreference("resetSyncState", LOGV);
    }

    public void setResetSyncState(boolean value) {
        setPreference("resetSyncState", Boolean.valueOf(value));
    }

    public long getStoreAvailableLastChecked() {
        return getLongPreference("storeAvailableLastChecked", 0L);
    }

    public void setStoreAvailableLastChecked(long value) {
        setPreference("storeAvailableLastChecked", Long.valueOf(value));
    }

    public long getSleepTimerStopMillis() {
        return getLongPreference("sleepTimerStopMillis", 0L);
    }

    public void setSleepTimerStopMillis(long value) {
        setPreference("sleepTimerStopMillis", Long.valueOf(value));
    }

    public boolean isCachedStreamingMusicEnabled() {
        return getBooleanPreference(CACHE_STREAMED_MUSIC, true);
    }

    public void setCachedStreamingMusicEnabled(boolean cache) {
        setPreference(CACHE_STREAMED_MUSIC, Boolean.valueOf(cache));
    }

    public boolean isLogFilesEnabled() {
        return getBooleanPreference("LogFilesEnabled", LOGV);
    }

    public void setLogFilesEnable(boolean value) {
        setPreference("LogFilesEnabled", Boolean.valueOf(value));
    }

    public int getAllSongsSortOrder() {
        return getIntPreference("AllSongsSortOrder", 1);
    }

    public int getRecentlyAddedSongsSortOrder() {
        return getIntPreference("RecentlyAddedSongsSortOrder", 4);
    }

    public int getStoreSongsSortOrder() {
        return getIntPreference("StoreSongsSortOrder", 4);
    }

    public int getThumbsUpSongsSortOrder() {
        return getIntPreference("ThumbsUpSongsSortOrder", 5);
    }

    public int getCachedMusicSongsSortOrder() {
        return getIntPreference("CachedMusicSongsSortOrder", 6);
    }

    public boolean isDownloadedOnlyMode() {
        if (getIntPreference("DisplayOptions", 0) == 1) {
            return true;
        }
        return LOGV;
    }

    public void setDownloadOnlyMode(final boolean downloadOnlyMode) {
        setPreferenceWithExtraTask("DisplayOptions", Integer.valueOf(downloadOnlyMode ? 1 : 0), new Runnable() { // from class: com.google.android.music.preferences.MusicPreferences.4
            @Override // java.lang.Runnable
            public void run() {
                MusicPreferences.this.mContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, MusicPreferences.LOGV);
                Intent intent = new Intent("com.google.android.music.DOWNLOADED_ONLY_CHANGED");
                intent.putExtra("download_only", downloadOnlyMode);
                MusicPreferences.this.mContext.sendBroadcast(intent);
            }
        });
    }

    public int getRemainingAppStartsForUpsell() {
        return getIntPreference("remainingAppStartsForUpsell", -1);
    }

    public void setRemainingAppStartsForUpsell(int count) {
        if (count >= 0) {
            setPreference("remainingAppStartsForUpsell", Integer.valueOf(count));
            return;
        }
        StringBuilder sb = new StringBuilder(62);
        sb.append("Invalid value for REMAINING_APP_STARTS_FOR_UPSELL: ");
        sb.append(count);
        Log.e("MusicPreferences", sb.toString());
    }

    public long getAppStartCountForFreeUpsellRevisionNumber() {
        return getLongPreference("appStartCountForFreeUpsellRevisionNumber", 0L);
    }

    public void setAppStartCountForFreeUpsellRevisionNumber(long revisionNumber) {
        if (revisionNumber >= 0) {
            setPreference("appStartCountForFreeUpsellRevisionNumber", Long.valueOf(revisionNumber));
            return;
        }
        StringBuilder sb = new StringBuilder(87);
        sb.append("Invalid value for APP_START_COUNT_FOR_FREE_UPSELL_REVISION_NUMBER: ");
        sb.append(revisionNumber);
        Log.e("MusicPreferences", sb.toString());
    }

    public boolean isKeepOnDownloadingPaused() {
        return getBooleanPreference("isKeepOnDownloadPaused", LOGV);
    }

    public void setKeepOnDownloadPaused(boolean isPaused) {
        setPreference("isKeepOnDownloadPaused", Boolean.valueOf(isPaused));
        this.mContext.getContentResolver().notifyChange(MusicContent.DOWNLOAD_QUEUE_URI, (ContentObserver) null, LOGV);
    }

    public boolean shouldShowUnpinDialog() {
        return getBooleanPreference("showUnpinDialog", true);
    }

    public void setShowUnpinDialog(boolean showUnpinDialog) {
        setPreference("showUnpinDialog", Boolean.valueOf(showUnpinDialog));
    }

    public boolean shouldShowWearUnpinDialog() {
        return getBooleanPreference("showWearUnpinDialog", true);
    }

    public void setShowWearUnpinDialog(boolean showUnpinDialog) {
        setPreference("showWearUnpinDialog", Boolean.valueOf(showUnpinDialog));
    }

    public boolean isStreamOnlyOnWifi() {
        return getBooleanPreference("StreamOnlyOnWifi", LOGV);
    }

    public void setStreamOnlyOnWifi(final boolean streamOnlyOnWifi) {
        setPreferenceWithExtraTask("StreamOnlyOnWifi", Boolean.valueOf(streamOnlyOnWifi), new Runnable() { // from class: com.google.android.music.preferences.MusicPreferences.5
            @Override // java.lang.Runnable
            public void run() {
                MusicPreferences.this.mContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, MusicPreferences.LOGV);
                Intent intent = new Intent("com.google.android.music.STREAM_ONLY_ON_WIFI");
                intent.putExtra("stream_on_wifi_only", streamOnlyOnWifi);
                MusicPreferences.this.mContext.sendBroadcast(intent);
            }
        });
    }

    public boolean isMediaKeyAutoPlay() {
        return getBooleanPreference("MediaKeyAutoplay", true);
    }

    public void setMediaKeyAutoplay(boolean value) {
        setPreference("MediaKeyAutoplay", Boolean.valueOf(value));
    }

    public int getStreamMobileQuality() {
        int intPreference = getIntPreference(STREAM_MOBILE_QUALITY, 1);
        if (intPreference < 0 || intPreference > 3) {
            return 1;
        }
        return intPreference;
    }

    public void setStreamMobileQuality(int quality) {
        setPreference(STREAM_MOBILE_QUALITY, Integer.valueOf(quality));
        this.mContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, LOGV);
    }

    public int getStreamWifiQuality() {
        int intPreference = getIntPreference(STREAM_WIFI_QUALITY, 3);
        if (intPreference < 0 || intPreference > 3) {
            return 3;
        }
        return intPreference;
    }

    public void setStreamWifiQuality(int quality) {
        setPreference(STREAM_WIFI_QUALITY, Integer.valueOf(quality));
    }

    public int getDownloadQuality() {
        int intPreference = getIntPreference("DownloadQuality", 1);
        if (intPreference < 0 || intPreference > 2) {
            return 1;
        }
        return intPreference;
    }

    public void setDownloadQuality(int quality) {
        Preconditions.checkArgument(quality != 3 ? true : LOGV, "ALWAYS_HIGH not supported for downloads");
        setPreference("DownloadQuality", Integer.valueOf(quality));
    }

    public boolean isOfflineDLOnlyOnWifi() {
        return getBooleanPreference(OFFLINEDL_ONLY_ON_WIFI, true);
    }

    public void setOffineDLOnlyOnWifi(boolean value) {
        setPreference(OFFLINEDL_ONLY_ON_WIFI, Boolean.valueOf(value));
        this.mContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, LOGV);
    }

    public void setWearSyncEnabled(boolean value) {
        setPreferenceWithExtraTask("WearSyncEnabled", Boolean.valueOf(value), new Runnable() { // from class: com.google.android.music.preferences.MusicPreferences.6
            @Override // java.lang.Runnable
            public void run() {
                MusicPreferences.this.mContext.sendBroadcast(new Intent("com.google.android.music.WEAR_SYNC_ENABLED_CHANGED"));
            }
        });
    }

    public boolean wasTutorialViewed() {
        return getBooleanPreference("TutorialViewed2", LOGV);
    }

    public void setTutorialViewed(boolean viewed) {
        setPreference("TutorialViewed2", Boolean.valueOf(viewed));
    }

    public boolean wasSidePannelClosedOnce() {
        return getBooleanPreference("SidePannelWasClosedOnce2", LOGV);
    }

    public void setSidePannelWasClosedOnce(boolean wasClosed) {
        setPreference("SidePannelWasClosedOnce2", Boolean.valueOf(wasClosed));
    }

    public boolean shouldShowTutorialCard(String tutorialKey) {
        String valueOf = String.valueOf("ShowTutorialCard");
        String valueOf2 = String.valueOf(tutorialKey);
        return getBooleanPreference(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), true);
    }

    public void setShouldShowTutorialCard(String tutorialKey, boolean show) {
        String valueOf = String.valueOf("ShowTutorialCard");
        String valueOf2 = String.valueOf(tutorialKey);
        setPreference(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), Boolean.valueOf(show));
    }

    public boolean allowUserQuiz() {
        return shouldShowTutorialCard("MainstageUserQuiz");
    }

    public void setUserAlreadyTookQuiz() {
        setShouldShowTutorialCard("MainstageUserQuiz", LOGV);
    }

    public boolean isForceSignupEnabled() {
        return getBooleanPreference("forceSignup", true);
    }

    public void disableForceSignup() {
        setPreference("forceSignup", Boolean.valueOf((boolean) LOGV));
    }

    public void setLastSeenBlacklistNotification(long timestamp) {
        setPreference("lastSeenBlacklistNotificationMs", Long.valueOf(timestamp));
    }

    public long getLastSeenBlacklistNotification() {
        return getLongPreference("lastSeenBlacklistNotificationMs", 0L);
    }

    public String getLoggingId() {
        String stringPreference = getStringPreference("StringNonNegativeLoggingId", null);
        if (stringPreference == null) {
            String hexString = Long.toHexString(Math.abs(new SecureRandom().nextLong()));
            setPreference("StringNonNegativeLoggingId", hexString);
            return hexString;
        }
        return stringPreference;
    }

    public boolean isAutoCachingAvailable() {
        return Gservices.getBoolean(this.mContext.getContentResolver(), "music_enable_autocache", true);
    }

    public boolean isAutoCachingEnabled() {
        boolean z;
        if (isAutoCachingAvailable() && isCachedStreamingMusicEnabled()) {
            if (isNautilusEnabled()) {
                z = Gservices.getBoolean(this.mContext.getContentResolver(), "music_autocache_opt_in_default_nautilus", true);
            } else {
                z = Gservices.getBoolean(this.mContext.getContentResolver(), "music_autocache_opt_in_default", LOGV);
            }
            return getBooleanPreference(AUTO_CACHE_ON, z);
        }
        return LOGV;
    }

    public void setAutoCachingEnabled(boolean enabled) {
        setPreference(AUTO_CACHE_ON, Boolean.valueOf(enabled));
    }

    public boolean isFindVideoEnabled() {
        if (isNautilusEnabled() && Gservices.getBoolean(this.mContext.getApplicationContext().getContentResolver(), "music_enable_find_video", LOGV)) {
            return true;
        }
        return LOGV;
    }

    public int getAutoCacheMinutesSinceMidnight() {
        return getIntPreference("AutoCacheMinutesSinceMidnight", 60);
    }

    public int getAutoCacheDurationInMinutes() {
        return getIntPreference("AutoCacheDurationInMinutes", 300);
    }

    public int getContentFilter() {
        int intPreference = getIntPreference(CONTENT_FILTER, 1);
        if (!RadioFeedRequest.validateContentFilter(intPreference)) {
            return 1;
        }
        return intPreference;
    }

    public void setContentFilter(int contentFilter) {
        setPreference(CONTENT_FILTER, Integer.valueOf(contentFilter));
    }

    public boolean isExplicitRestrictedByParentControl() {
        return getBooleanPreference("ExplicitRestrictedByParentControl", LOGV);
    }

    public void setExplicitRestrictedByParentControl(boolean enable) {
        setPreference("ExplicitRestrictedByParentControl", Boolean.valueOf(enable));
    }

    public UUID getSelectedStorageVolumeId() throws Throwable {
        String stringPreference = getStringPreference("selectedStorageVolumeId", null);
        if (stringPreference == null) {
            CacheLocation internal = CacheLocationManager.getInstance(this.mContext).getInternal(this.mContext);
            if (internal == null) {
                Log.e("MusicPreferences", "Got null internal storage CacheLocation");
                return null;
            }
            internal.createVolumeIdIfMissing();
            return internal.getVolumeId();
        }
        try {
            return UUID.fromString(stringPreference);
        } catch (IllegalArgumentException e) {
            String valueOf = String.valueOf(stringPreference);
            Log.e("MusicPreferences", valueOf.length() != 0 ? "Failure to parse uuid string: ".concat(valueOf) : new String("Failure to parse uuid string: "));
            return null;
        }
    }

    public void clearSelectedStorageVolume() {
        setSelectedStorageVolume(CacheLocationManager.getInstance(this.mContext).getInternal(this.mContext), null, null);
    }

    public void setSelectedStorageVolume(CacheLocation location, CacheLocationManager.StorageMetadata metadata, CacheLocationManager.VolumeInformation information) {
        Preconditions.checkNotNull(location);
        if (location == CacheLocationManager.getInstance(this.mContext).getInternal(this.mContext)) {
            setPreference("selectedStorageVolumeId", null);
            setPreference("selectedStorageVolumeCapacity", -1L);
            StorageMigrationService.startMigration(this.mContext, null);
            return;
        }
        UUID volumeId = location.getVolumeId();
        UUID selectedTmp = null;
        try {
            selectedTmp = getSelectedStorageVolumeId();
        } catch (Throwable e2) {
        }
        if (volumeId.equals(selectedTmp)) {
            return;
        }
        long totalSpace = information != null ? information.getTotalSpace() : -1L;
        if (volumeId == null) {
            setPreference("selectedStorageVolumeId", null);
            setPreference("selectedStorageVolumeCapacity", Long.valueOf(totalSpace));
        } else {
            setPreference("selectedStorageVolumeId", volumeId.toString());
            setPreference("selectedStorageVolumeCapacity", Long.valueOf(totalSpace));
        }
        StorageMigrationService.startMigration(this.mContext, volumeId);
    }

    public long getSelectedStorageVolumeCapacity() {
        return getLongPreference("selectedStorageVolumeCapacity", 0L);
    }

    public boolean isPodcastsEnabled() {
        return Feature.get().isPodcastsEnabled();
    }

    public boolean shouldShowPodcastsInHomeMenu() {
        if (isPodcastsEnabled() && hasStreamingAccount() && isNautilusOrWoodstockUser()) {
            return true;
        }
        return LOGV;
    }

    public boolean isShopEnabled() {
        if (isNautilusEnabled() || !ConfigUtils.canShop()) {
            return LOGV;
        }
        return true;
    }

    public boolean isWoodstockRadioMode() {
        if (PlaybackClient.getInstance(this.mContext).getPlaybackState().isRadio && ConfigUtils.isWoodstockUser()) {
            return true;
        }
        return LOGV;
    }

    public boolean isWoodstockEnabled() {
        return ConfigUtils.isWoodstockUser();
    }

    public boolean isNautilusEnabled() {
        return getNautilusStatus().isNautilusEnabled();
    }

    public boolean isNautilusOrWoodstockUser() {
        if (isNautilusEnabled() || isWoodstockEnabled()) {
            return true;
        }
        return LOGV;
    }

    public boolean isArtistShuffleRadioEnabled() {
        return isNautilusEnabled();
    }

    public boolean isMusicServiceUser() {
        if (isNautilusEnabled() || isWoodstockEnabled() || ConfigUtils.isAcceptedUser()) {
            return true;
        }
        return LOGV;
    }

    public boolean displayRadioAsInstantMix() {
        return !isNautilusOrWoodstockUser();
    }

    public boolean hasImFeelingLuckyRadio() {
        return isNautilusOrWoodstockUser();
    }

    public boolean shouldShowConciergeListenNow() {
        if (isNautilusOrWoodstockUser() && ConfigUtils.isConciergeListenNowEnabled()) {
            return true;
        }
        return LOGV;
    }

    public void setSeenAd(boolean viewed) {
        setPreference("seenAds", Boolean.valueOf(viewed));
    }

    public boolean hasSeenAd() {
        return getBooleanPreference("seenAds", LOGV);
    }

    public void setUserActiveForSyncTimestamp() {
        setPreference("lastActiveUserEvent", Long.valueOf(this.mClock.nowAsDate().getTime()));
    }

    public boolean isUserActiveForSync() {
        if (this.mClock.nowAsDate().getTime() - getLongPreference("lastActiveUserEvent", 0L) < TimeUnit.MILLISECONDS.convert(ConfigUtils.getMaximumDormancyDurationForSyncHours(), TimeUnit.HOURS)) {
            return true;
        }
        return LOGV;
    }

    public void setLastConfigSyncTimestampMillis() {
        setPreference("lastConfigSync", Long.valueOf(this.mClock.nowAsDate().getTime()));
    }

    public long getLastConfigSyncTimestampMillis() {
        return getLongPreference("lastConfigSync", 0L);
    }

    public boolean isWoodstockUserAndEligibleForSubscription() {
        if (isWoodstockEnabled() && isEligibleForSubscription()) {
            return true;
        }
        return LOGV;
    }

    public boolean isNonWoodstockUserAndEligibleForSubscription() {
        if (isWoodstockEnabled() || !isEligibleForSubscription()) {
            return LOGV;
        }
        return true;
    }

    public boolean isEligibleForSubscription() {
        if (!isNautilusEnabled() && getNautilusStatus().canSignupForNautilus() && Finsky.isDirectPurchaseAvailable(this.mContext, this) && ConfigUtils.isNautilusPurchaseAvailable()) {
            return true;
        }
        return LOGV;
    }

    public boolean isEligibleForFamilyUpgrade() {
        if ((!isNautilusEnabled() || !ConfigUtils.willAutoRenewNautilus()) || !ConfigUtils.canUpgradeToPartridge()) {
            return LOGV;
        }
        return true;
    }

    public boolean isFOPlessNautilusUser() {
        if (isTempNautilusStatusValid()) {
            return LOGV;
        }
        return ConfigUtils.isFoplessNautilusUser();
    }

    public NautilusStatus getNautilusStatus() {
        int intPreference;
        if (getLongPreference("TempNautilusStatusTimestamp", 0L) > 0 && (intPreference = getIntPreference("TempNautilusStatus", -1)) > -1) {
            NautilusStatus[] values = NautilusStatus.values();
            if (intPreference < values.length) {
                if (isTempNautilusStatusValid()) {
                    return values[intPreference];
                }
                clearTempNautilusStatus();
            }
        }
        return ConfigUtils.getNautilusStatus();
    }

    private boolean isTempNautilusStatusValid() {
        long longPreference = getLongPreference("TempNautilusStatusTimestamp", 0L);
        long j = Gservices.getLong(this.mContext.getContentResolver(), "music_temp_nautilus_status_exp_time_in_seconds", 86400L);
        if (j > 0 && (j * 1000) + longPreference > this.mClock.nowAsDate().getTime()) {
            return true;
        }
        return LOGV;
    }

    public void setTempNautilusStatus(NautilusStatus status) {
        setPreference("TempNautilusStatus", Integer.valueOf(status.ordinal()));
        setPreference("TempNautilusStatusTimestamp", Long.valueOf(this.mClock.nowAsDate().getTime()));
        updateNautilusTimestamp();
        String valueOf = String.valueOf(status.name());
        Log.i("MusicPreferences", valueOf.length() != 0 ? "Set temporary nautilus status to ".concat(valueOf) : new String("Set temporary nautilus status to "));
    }

    public void clearTempNautilusStatus() {
        setPreference("TempNautilusStatusTimestamp", 0L);
        setPreference("TempNautilusStatus", -1);
    }

    public void updateNautilusTimestamp() {
        long time = this.mClock.nowAsDate().getTime();
        if (Math.abs(time - getLongPreference("NautilusTimestampMillisec", 0L)) > 43200000) {
            setPreference("NautilusTimestampMillisec", Long.valueOf(time));
            if (LOGV) {
                Log.i("MusicPreferences", "Nautlus status updated");
            }
        }
    }

    public boolean isNautilusStatusStale() {
        long time = this.mClock.nowAsDate().getTime();
        long longPreference = getLongPreference("NautilusTimestampMillisec", 0L);
        if (longPreference == 0 || longPreference > time + 86400000) {
            updateNautilusTimestamp();
            return LOGV;
        }
        long j = Gservices.getInt(this.mContext.getContentResolver(), "music_nautlus_offline_status_ttl_days", 30);
        if (time < (86400000 * j) + longPreference) {
            return LOGV;
        }
        String valueOf = String.valueOf(new Date(longPreference));
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 78);
        sb.append("Stale nautilus state detected. Last updated: ");
        sb.append(valueOf);
        sb.append(". Exp: ");
        sb.append(j);
        sb.append(" days.");
        Log.e("MusicPreferences", sb.toString());
        return true;
    }

    public boolean isPlayCacheCleaned() {
        return getBooleanPreference("playCacheCleaned", LOGV);
    }

    public void setPlayCacheCleaned() {
        Log.i("MusicPreferences", "Setting play cache cleaned ");
        setPreference("playCacheCleaned", true);
    }

    public String getApiaryEndpoint() {
        return getStringPreference("EndpointApiary", "https://mclients.googleapis.com");
    }

    public void setApiaryEndpoint(String apiaryEndpoint) {
        String valueOf = String.valueOf(apiaryEndpoint);
        Log.i("MusicPreferences", valueOf.length() != 0 ? "Setting apiary endpoint: ".concat(valueOf) : new String("Setting apiary endpoint: "));
        setPreference("EndpointApiary", apiaryEndpoint);
    }

    public void setMusicPaEndpoint(String musicPaEndpoint) {
        String valueOf = String.valueOf(musicPaEndpoint);
        Log.i("MusicPreferences", valueOf.length() != 0 ? "Setting musicPa endpoint: ".concat(valueOf) : new String("Setting musicPa endpoint: "));
        setPreference("EndpointMusicPa", musicPaEndpoint);
    }

    public String getMusicPaEndpoint() {
        return getStringPreference("EndpointMusicPa", MusicUrl.getDefaultMusicPaUrlRoot(this.mContext));
    }

    public String getStreamAuthEndpoint() {
        return getStringPreference("EndpointStreamAuth", "https://mclients.googleapis.com/music");
    }

    public void setStreamAuthEndpoint(String streamAuthEndpoint) {
        String valueOf = String.valueOf(streamAuthEndpoint);
        Log.i("MusicPreferences", valueOf.length() != 0 ? "Setting streamAuth endpoint: ".concat(valueOf) : new String("Setting streamAuth endpoint: "));
        setPreference("EndpointStreamAuth", streamAuthEndpoint);
    }

    public String getCastAppId() {
        return getStringPreference("CastAppId", CastUtils.getDefaultCastV2AppId(this.mContext));
    }

    public void setCastAppId(String castAppId) {
        String valueOf = String.valueOf(castAppId);
        Log.i("MusicPreferences", valueOf.length() != 0 ? "Setting Cast App ID: ".concat(valueOf) : new String("Setting Cast App ID: "));
        setPreference("CastAppId", castAppId);
    }

    public boolean isAnyDeveloperOverrideActive() {
        if ("https://mclients.googleapis.com".equals(getApiaryEndpoint()) && "https://mclients.googleapis.com/music".equals(getStreamAuthEndpoint()) && CastUtils.getDefaultCastV2AppId(this.mContext).equals(getCastAppId())) {
            return LOGV;
        }
        return true;
    }

    public int getPlayerType() {
        if (Feature.get().isPlaybackSelectionEnabled()) {
            return getIntPreference("PlayerType", 0);
        }
        return ConfigUtils.isExoPlayerEnabled() ? 1 : 0;
    }

    public int getLastVisitedPositionInSideDrawer(int defaultPos) {
        if (!Feature.get().isStickyNavigationEnabled(this.mContext)) {
            return defaultPos;
        }
        return getIntPreference("lastVisitedPosInSideDrawer", defaultPos);
    }

    public void setLastVisitedPosInSideDrawer(int pos) {
        setPreference("lastVisitedPosInSideDrawer", Integer.valueOf(pos));
    }

    public int getLastVisitedPositionInMyLibrary() {
        return getIntPreference("lastVisitedPosInMyLibrary", isWoodstockEnabled() ? 1 : 0);
    }

    public int getLastVisitedPositionInPodcasts() {
        return getIntPreference("lastVisitedPosInPodcasts", 0);
    }

    public void setLastVisitedPosInMyLibrary(int pos) {
        setPreference("lastVisitedPosInMyLibrary", Integer.valueOf(pos));
    }

    public void setLastVisitedPosInPodcasts(int pos) {
        setPreference("lastVisitedPosInPodcasts", Integer.valueOf(pos));
    }

    public boolean isMediaRouteSupportEnabled() {
        return Gservices.getBoolean(this.mContext.getContentResolver(), "music_enable_cast_remote_playback", true);
    }

    public boolean isDialMediaRouteSupportEnabled() {
        return CastUtils.isDialCloudQueueEnabled(this.mContext);
    }

    public boolean canPlayRadioForSongSearchResult(Context context) {
        if (DownloadUtils.isStreamingAvailable(this.mContext) && isNautilusEnabled() && !isDownloadedOnlyMode()) {
            return true;
        }
        return LOGV;
    }

    public void setAutoStartLastUserInteractionScreenOff(boolean value) {
        setPreference("autoStartLastUserInteractionScreenOff", Boolean.valueOf(value));
    }

    public void setLastUserInteraction() {
        updateLastUserSessionStartMillisIfNeeded();
        setPreference("autoStartLastUserInteraction", Long.valueOf(this.mClock.nowAsDate().getTime()));
    }

    public long getLastUserInteractionMillis() {
        return getLongPreference("autoStartLastUserInteraction", 0L);
    }

    public void setLastAudioAdStartMillis() {
        setPreference("lastAudioAdStartMillis", Long.valueOf(this.mClock.nowAsDate().getTime()));
    }

    public long getLastAudioAdStartMillis() {
        return getLongPreference("lastAudioAdStartMillis", 0L);
    }

    public void setLastVideoAdStartMillis() {
        setPreference("lastVideoAdStartMillis", Long.valueOf(this.mClock.nowAsDate().getTime()));
    }

    private void updateLastUserSessionStartMillisIfNeeded() {
        if (this.mClock.nowAsDate().getTime() - getLastUserInteractionMillis() > Gservices.getLong(this.mContext.getContentResolver(), "session_start_idle_requirement_millis", MusicGservicesKeys.DEFAULT_SESSION_START_IDLE_REQUIREMENT_MILLIS)) {
            setLastUserSessionStartMillis();
        }
    }

    public long getLastUserSessionStartMillis() {
        return getLongPreference("lastSessionStartMillis", 0L);
    }

    private void setLastUserSessionStartMillis() {
        setPreference("lastSessionStartMillis", Long.valueOf(this.mClock.nowAsDate().getTime()));
    }

    public long getLastVideoAdStartMillis() {
        return getLongPreference("lastVideoAdStartMillis", 0L);
    }

    public void maybeSetDayOneEndTime() {
        if (getDayOneEndTimeMillis() == 0) {
            setPreference("dayOneEndTimeMillis", Long.valueOf(this.mClock.nowAsDate().getTime() + TimeUnit.DAYS.toMillis(1L)));
        }
    }

    public long getDayOneEndTimeMillis() {
        return getLongPreference("dayOneEndTimeMillis", 0L);
    }

    public ListenableFuture<Void> setPreference(String key, Object value) {
        return this.mDatasource.setPreference(key, value);
    }

    private boolean getBooleanPreference(String key, boolean defValue) {
        return this.mDatasource.getBooleanPreference(key, defValue);
    }

    private String getStringPreference(String key, String defValue) {
        return this.mDatasource.getStringPreference(key, defValue);
    }

    private long getLongPreference(String key, long defValue) {
        return this.mDatasource.getLongPreference(key, defValue);
    }

    private int getIntPreference(String key, int defValue) {
        return this.mDatasource.getIntPreference(key, defValue);
    }

    private void resetPreference(String key) {
        setPreference(key, null);
    }

    private ListenableFuture<Void> setPreferenceWithExtraTask(String key, Object value, Runnable extraTask) {
        return this.mDatasource.setPreferenceWithExtraTask(key, value, extraTask);
    }

    public static boolean shouldLimitArtSizeOnMeteredConnection() {
        return ArtPreferences.access$400();
    }

    public static int getLimitedArtSizePixels() {
        return ArtPreferences.access$500();
    }

    public static int getDefaultBucketedArtSize() {
        return ArtPreferences.access$600();
    }

    public static int getBucketedArtSize(int pixels) {
        return ArtPreferences.getBucketedArtSize(pixels);
    }

    public static int getMaxArtSize() {
        return ArtPreferences.access$800();
    }

    public boolean isCachedArtAvailable() {
        return ArtPreferences.access$900();
    }

    public boolean getUseWorkManagerPeriodicSync() {
        return getBooleanPreference("useGcmPeriodicSync", LOGV);
    }

    public void setUseWorkManagerPeriodicSync(boolean useWorkManagerSync) {
        boolean z = LOGV;
        if (useWorkManagerSync != getBooleanPreference("useGcmPeriodicSync", LOGV)) {
            z = true;
        }
        if (z) {
            if (LOGV) {
                StringBuilder sb = new StringBuilder(58);
                sb.append("Changing periodic sync mechanism: useWorkManagerSync=");
                sb.append(useWorkManagerSync);
                Log.i("MusicPreferences", sb.toString());
            }
            setPreference("useGcmPeriodicSync", Boolean.valueOf(useWorkManagerSync));
            Account syncAccount = getSyncAccount();
            if (LOGV) {
                String valueOf = String.valueOf(syncAccount);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 12);
                sb2.append("syncAccount=");
                sb2.append(valueOf);
                Log.v("MusicPreferences", sb2.toString());
            }
            if (syncAccount != null) {
                MusicPeriodicUpdater.checkAndEnablePeriodicUpdate(syncAccount, this.mContext);
                return;
            }
            MusicPeriodicUpdater.disablePeriodicSync(null, com.google.android.music.Factory.getWorkManager(this.mContext));
            clearContentResolverSyncForUnmatchedAccounts(null);
        }
    }

    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener l) {
        this.mDatasource.registerOnSharedPreferenceChangeListener(l);
    }

    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener l) {
        this.mDatasource.unregisterOnSharedPreferenceChangeListener(l);
    }

    @Deprecated
    public static MusicPreferences getMusicPreferences(Context context, Object reference) {
        return com.google.android.music.Factory.getMusicPreferences(context);
    }

    @Deprecated
    public static void releaseMusicPreferences(Object reference) {
    }

    public void runApplicationStartupTasks() {
        maybeMigrateBitrateSelection();
        refreshStreamingEnabled();
        clearContentResolverSyncForUnselectedAccounts();
        this.mDatasource.runSavedServiceTasks();
        synchronized (this) {
            notifyAll();
        }
        this.mDatasource.notifyPreferenceChangeListeners(null);
        fetchAdvertisingIdInfo();
    }

    private void maybeMigrateBitrateSelection() {
        int intPreference = this.mDatasource.getIntPreference(STREAM_QUALITY, -1);
        if (intPreference != -1) {
            if (intPreference == 0 || intPreference == 1) {
                setPreference(STREAM_MOBILE_QUALITY, Integer.valueOf(intPreference));
            } else {
                setPreference(STREAM_MOBILE_QUALITY, 3);
            }
            this.mDatasource.setPreference(STREAM_QUALITY, null);
        }
    }

    public boolean isLimitAdTrackingEnabled() {
        return this.mIsLimitAdTrackingEnabled;
    }

    private void fetchAdvertisingIdInfo() {
        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.preferences.MusicPreferences.7
            @Override // java.lang.Runnable
            public void run() {
                MusicPreferences musicPreferences = MusicPreferences.this;
                musicPreferences.updateIsLimitAdTrackingEnabled(musicPreferences.getAdvertisingIdInfo());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateIsLimitAdTrackingEnabled(final boolean finalIsLimitAdTrackingEnabled) {
        MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.preferences.MusicPreferences.8
            @Override // java.lang.Runnable
            public void run() {
                MusicPreferences.this.mIsLimitAdTrackingEnabled = finalIsLimitAdTrackingEnabled;
            }
        }, this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getAdvertisingIdInfo() {
        boolean z = true;
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.mContext);
            if (advertisingIdInfo != null) {
                z = advertisingIdInfo.isLimitAdTrackingEnabled();
            }
            if (LOGV) {
                StringBuilder sb = new StringBuilder(28);
                sb.append("Fetched Advertising Id.");
                sb.append(z);
                Log.d("MusicPreferences", sb.toString());
            }
        } catch (Exception e) {
            Log.e("MusicPreferences", "Error fetching Advertising Id.", e);
        }
        return z;
    }

    public synchronized void runWithPreferenceService(Runnable task) {
        this.mDatasource.runWithPreferenceService(task);
    }

    public void maybeEnableUpgradeSync() {
        try {
            int i = this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0).versionCode;
            int i2 = Gservices.getInt(this.mContext.getContentResolver(), "music_min_version_upgrade_sync", 1205);
            if (i2 != -1 && i >= i2 && getLastUpgradeSyncVersion() < i2) {
                setUpgradeSyncDone(LOGV);
            } else {
                setUpgradeSyncDone(true);
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("MusicPreferences", "Couldn't get current version code.", e);
        }
    }

    public boolean getUpgradeSyncDone() {
        return getBooleanPreference("upgradeSyncDone", LOGV);
    }

    public void setUpgradeSyncDone(boolean syncDone) {
        setPreference("upgradeSyncDone", Boolean.valueOf(syncDone));
    }

    private int getLastUpgradeSyncVersion() {
        return getIntPreference("lastUpgradeSyncVersion", -1);
    }

    public void setLastUpgradeSyncVersion() {
        try {
            setPreference("lastUpgradeSyncVersion", Integer.valueOf(this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0).versionCode));
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("MusicPreferences", "Couldn't get current version code.", e);
        }
    }

    public void setLastTimeTutorialCardDismissed() {
        setPreference("lastTimeTutorialCardDismissed", Long.valueOf(this.mClock.nowAsDate().getTime()));
    }

    public long getLastTimeTutorialCardDismissed() {
        return getLongPreference("lastTimeTutorialCardDismissed", 0L);
    }

    public void setPrioritizeRecommendationsOnMainstage(boolean prioritize) {
        setPreference("prioritizeRecommendations", Boolean.valueOf(prioritize));
    }

    public void setLastTimeSuggestedMixPlayedMillis(long timeMillis) {
        setPreference("lastPlayedSuggestedMix", Long.valueOf(timeMillis));
    }

    public long getLastTimeSuggestedMixPlayedMillis() {
        long longPreference = getLongPreference("lastPlayedSuggestedMix", 0L);
        if (longPreference == 0) {
            long time = this.mClock.nowAsDate().getTime();
            setLastTimeSuggestedMixPlayedMillis(time);
            return time;
        }
        return longPreference;
    }

    public boolean hasPromptedNoAccountsUserToLogin() {
        return getBooleanPreference("promptedNoAccountsUserToLogin", LOGV);
    }

    public void setPromptedNoAccountsUserToLogin() {
        setPreference("promptedNoAccountsUserToLogin", true);
    }

    public long getFoplessUpsellBannerLastSeenTime() {
        return getLongPreference("FoplessUpsellBannerLastSeenTime", 0L);
    }

    public void setFoplessUpsellBannerLastSeenTime(long lastSeenTime) {
        setPreference("FoplessUpsellBannerLastSeenTime", Long.valueOf(lastSeenTime));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ArtPreferences {
        private static final int[] BUCKET_SIZES = {130, 256, NotificationCompat.FLAG_GROUP_SUMMARY, 1400};
        private static int sDefaultBucketedArtSize;
        private static volatile boolean sInitialized;
        private static int sLimitedArtSize;
        private static volatile int sMaxArtSize;
        private static boolean sShouldLimitArtSizeOnMeteredConnection;

        static /* synthetic */ boolean access$400() {
            return shouldLimitArtSizeOnMeteredConnection();
        }

        static /* synthetic */ int access$500() {
            return getLimitedArtSizePixels();
        }

        static /* synthetic */ int access$600() {
            return getDefaultBucketedArtSize();
        }

        static /* synthetic */ int access$800() {
            return getMaxArtSize();
        }

        static /* synthetic */ boolean access$900() {
            return isCachedArtAvailable();
        }

        private static int getMaxArtSize() {
            Preconditions.checkArgument(sInitialized);
            return sMaxArtSize;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void initialize(Context context) {
            if (SystemUtils.isLowMemory(context)) {
                sMaxArtSize = BUCKET_SIZES[2];
            } else {
                int[] iArr = BUCKET_SIZES;
                sMaxArtSize = iArr[iArr.length - 1];
            }
            sDefaultBucketedArtSize = Gservices.getInt(context.getContentResolver(), "music_size_unspecified_art_pixels", NotificationCompat.FLAG_GROUP_SUMMARY);
            sLimitedArtSize = Gservices.getInt(context.getContentResolver(), "music_max_metered_connection_download_art_size_pixels", NotificationCompat.FLAG_GROUP_SUMMARY);
            sShouldLimitArtSizeOnMeteredConnection = Gservices.getBoolean(context.getContentResolver(), "music_should_limit_art_size_on_metered_connection", true);
            sInitialized = true;
        }

        private static int getDefaultBucketedArtSize() {
            Preconditions.checkArgument(sInitialized);
            return sDefaultBucketedArtSize;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int getBucketedArtSize(int pixels) {
            for (int length = BUCKET_SIZES.length - 1; length >= 1; length--) {
                int[] iArr = BUCKET_SIZES;
                int i = length - 1;
                if (pixels >= iArr[i]) {
                    if (pixels >= iArr[length]) {
                        return iArr[length];
                    }
                    if (Math.abs(iArr[length] - pixels) <= Math.abs(BUCKET_SIZES[i] - pixels)) {
                        return BUCKET_SIZES[length];
                    }
                }
            }
            return BUCKET_SIZES[0];
        }

        private static int getLimitedArtSizePixels() {
            return sLimitedArtSize;
        }

        private static boolean shouldLimitArtSizeOnMeteredConnection() {
            return sShouldLimitArtSizeOnMeteredConnection;
        }

        private static boolean isCachedArtAvailable() {
            return true;
        }
    }

    public void resetCacheFromSharedPreferences() {
        this.mDatasource.resetCacheFromDatasource();
    }

    public Map<String, Object> getPreferencesForAutoBackup() {
        return Maps.filterValues(this.mDatasource.getAllPreferences(), Predicates.notNull());
    }

    public void setPreferencesFromAutoBackup(Map<String, Object> prefs) {
        final Map filterKeys = Maps.filterKeys(prefs, Predicates.in(getAutoBackupKeys()));
        this.mDatasource.runWithPreferenceService(new Runnable() { // from class: com.google.android.music.preferences.MusicPreferences.9
            @Override // java.lang.Runnable
            public void run() {
                MusicPreferences.this.mDatasource.setPreferences(filterKeys);
            }
        });
    }

    private Set<String> getAutoBackupKeys() {
        Field[] declaredFields;
        HashSet hashSet = new HashSet();
        for (Field field : MusicPreferences.class.getDeclaredFields()) {
            try {
                if (isAutoBackupKey(field)) {
                    hashSet.add((String) field.get(null));
                }
            } catch (IllegalAccessException e) {
                String valueOf = String.valueOf(field);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 41);
                sb.append("Unable to read preference key from field ");
                sb.append(valueOf);
                Log.e("MusicPreferences", sb.toString(), e);
            }
        }
        return hashSet;
    }

    private static boolean isAutoBackupKey(Field field) {
        int modifiers = field.getModifiers();
        if (field.isAnnotationPresent(AutoBackup.class) && field.getType().equals(String.class) && Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
            return true;
        }
        return LOGV;
    }

    public void setSyncConfigReadStrategy(final String readStrategy) {
        setPreference("ReadStrategy", readStrategy);
    }

    public String getSyncConfigReadStrategy() {
        return getStringPreference("ReadStrategy", null);
    }

    public void resetSyncConfigReadStrategy() {
        resetPreference("ReadStrategy");
    }

    public boolean getShowAlbumArtOnLockScreen() {
        return getBooleanPreference("ShowAlbumArtOnLockScreen", true);
    }

    public void setShowAlbumArtOnLockScreen(boolean value) {
        setPreference("ShowAlbumArtOnLockScreen", Boolean.valueOf(value));
    }
}
