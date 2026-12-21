package com.google.android.music;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.experiments.AnalysisExperimentsManager;
import com.google.android.music.features.models.ConfigKeyFlag;
import com.google.android.music.features.models.FeatureSpecification;
import com.google.android.music.features.models.GservicesKeyFlag;
import com.google.android.music.models.Coupon;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.purchase.Finsky;
import com.google.android.music.soundsearch.SoundSearchIntentBuilder;
import com.google.android.music.sync.api.BuildInfo;
import com.google.android.music.utils.ConfigKeys;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.SystemUtils;
import com.google.android.music.youtube.YouTubeUtils;

/* loaded from: classes.dex */
public class Feature {
    private static final FeatureSpecification sMusicSoundSearch = FeatureSpecification.newBuilder().id("music_sound_search").displayName("Music Sound Search").buildFlag(false).configKeyFlag(ConfigKeyFlag.newFlag("isMusicSoundSearchEnabled", true)).buildAndRegister();
    private static final FeatureSpecification sInnerjamPeriodicPolling = FeatureSpecification.newBuilder().id("innerjam_periodic_polling").displayName("Periodic Polling for Adaptive Home").gservicesKeyFlag(GservicesKeyFlag.newFlag("music_enable_innerjam_periodic_polling", true)).buildAndRegister();
    private static FeatureSpecification headV1 = FeatureSpecification.newBuilder().id("headphone_notification_v1").displayName("Headphone Notification V1").buildFlag(false).configKeyFlag(ConfigKeyFlag.newFlag("nashvillebg", false)).buildAndRegister();
    private static FeatureSpecification headV2 = FeatureSpecification.newBuilder().id("headphone_notification_v2").displayName("Headphone Notification V2").buildFlag(false).configKeyFlag(ConfigKeyFlag.newFlag("headphoneRecommendationNotification", false)).buildAndRegister();
    private static FeatureSpecification realTimePlayEventReporting = FeatureSpecification.newBuilder().id("realTimePlayEventReporting").displayName("Report Play Events in Real Time").configKeyFlag(ConfigKeys.IS_REAL_TIME_PLAY_EVENT_REPORTING_ENABLED).buildAndRegister();
    private static final FeatureSpecification usingNewSegmentedAdapter = FeatureSpecification.newBuilder().id("usingNewSegmentedAdapter").displayName("Use New Segmented Adapter").configKeyFlag(ConfigKeys.IS_NEW_SEGMENTED_ADAPTER_ENABLED).buildAndRegister();
    private static final FeatureSpecification sAllowNonUiTestSafeDbOperations = FeatureSpecification.newBuilder().id("allowNonUiTestSafeDbOperations").displayName("Disable protection for UI test hermetic environment").buildAndRegister();
    private static final FeatureSpecification sEnableStickyNavigation = FeatureSpecification.newBuilder().id("enableStickyNavigation").displayName("Enable sticky navigation").configKeyFlag(ConfigKeyFlag.newFlag("androidEnableStickyNav", false)).buildAndRegister();
    private static final FeatureSpecification sEnableAdaptiveSignup = FeatureSpecification.newBuilder().id("enableAdaptiveSignup").displayName("Enable adaptive signup").configKeyFlag(ConfigKeyFlag.newFlag("enableDynamicOffers", false)).buildAndRegister();
    private static final FeatureSpecification sEnableAdaptiveSignupWithCoupons = FeatureSpecification.newBuilder().id("enableAdaptiveSignupWithCoupons").displayName("Enable adaptive signup with coupons").configKeyFlag(ConfigKeyFlag.newFlag("enableDynamicOffersWithCoupons", false)).buildAndRegister();
    private static final FeatureSpecification sEntitySuggest = FeatureSpecification.newBuilder().id("entity_suggest").displayName("Entity Suggestions").buildFlag(true).configKeyFlag(ConfigKeyFlag.newFlag("androidEnableEntitySuggest", false)).buildAndRegister();
    private static final FeatureSpecification sKeeponV2 = FeatureSpecification.newBuilder().configKeyFlag(ConfigKeyFlag.newFlag("androidUseKeeponV2", true)).id("enableKeeponV2").displayName("Enable keepon v2").buildAndRegister();
    private static final FeatureSpecification sAndroidTvKeepScreenOn = FeatureSpecification.newBuilder().id("music_tv_should_keep_screen_on").displayName("Keep AndroidTV screen on while playing").gservicesKeyFlag(GservicesKeyFlag.newFlag("music_tv_should_keep_screen_on", true)).buildAndRegister();
    private static final FeatureSpecification sAndroidWaitForSyncAfterSignup = FeatureSpecification.newBuilder().id("isWaitForSyncAfterSignupEnabled").displayName("Wait for config sync after signup").configKeyFlag(ConfigKeyFlag.newFlag("isWaitForSyncAfterSignupEnabled", true)).buildAndRegister();
    private static final FeatureSpecification sAndroidAutoMediaApi = FeatureSpecification.newBuilder().id("androidAutoMediaApiEnabled").displayName("Enable new Android Auto Media API").configKeyFlag(ConfigKeyFlag.newFlag("androidAutoMediaApiEnabled", true)).buildAndRegister();
    private static final FeatureSpecification sLockerOnlyRadio = FeatureSpecification.newBuilder().id("lockerOnlyRadioEnabled").displayName("Enable locker only radio support").configKeyFlag(ConfigKeyFlag.newFlag("lockerOnlyRadioEnabled", false)).buildAndRegister();
    private static final FeatureSpecification sAndroidSeekFixEnabled = FeatureSpecification.newBuilder().id("androidSeekFixEnabled").displayName("Enable seek fix").configKeyFlag(ConfigKeyFlag.newFlag("androidSeekFixEnabled", true)).buildAndRegister();
    private static final FeatureSpecification sFirebaseAppIndexingEnabled = FeatureSpecification.newBuilder().id("androidFirebaseAppIndexingEnabled").displayName("Enable Firebase App Indexing").configKeyFlag(ConfigKeyFlag.newFlag("androidFirebaseAppIndexingEnabled", true)).buildAndRegister();
    private static final FeatureSpecification sMediaStoreMismatchRecoveryEnabled = FeatureSpecification.newBuilder().id("androidMediaStoreMismatchRecovery").displayName("Enable MediaStore mismatch recovery").configKeyFlag(ConfigKeyFlag.newFlag("androidMediaStoreMismatchRecovery", false)).buildAndRegister();

    public static Feature get() {
        return Factory.getFeature();
    }

    public boolean canShowChartsAndReleasesToAllInSubscriptionCountries() {
        if (!Factory.getAnalysisExperimentsManager().shouldShowTopChartsAndNewReleasesToAllInSubscriptionCountries()) {
            return false;
        }
        return ConfigUtils.isNautilusPurchaseAvailable();
    }

    public boolean isSuggestionDeletionEnabled(Context context) {
        Object obj = new Object();
        try {
            boolean isNautilusOrWoodstockUser = MusicPreferences.getMusicPreferences(context, obj).isNautilusOrWoodstockUser();
            MusicPreferences.releaseMusicPreferences(obj);
            boolean isSuggestDeletionEnabled = ConfigUtils.isSuggestDeletionEnabled();
            if (DebugUtils.isLoggable(DebugUtils.MusicTag.SEARCH)) {
                String musicTag = DebugUtils.MusicTag.SEARCH.toString();
                StringBuilder sb = new StringBuilder(56);
                sb.append("isSuggestionDeletionEnabled userType=");
                sb.append(isNautilusOrWoodstockUser);
                sb.append(", server=");
                sb.append(isSuggestDeletionEnabled);
                Log.v(musicTag, sb.toString());
            }
            return isNautilusOrWoodstockUser && isSuggestDeletionEnabled;
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(obj);
            throw th;
        }
    }

    public boolean isSearchClusteringEnabled(Context context) {
        MusicPreferences musicPreferences = Factory.getMusicPreferences(context);
        if (musicPreferences.isNautilusOrWoodstockUser() || isRemoteSearchToFreeUsersEnabled(context, musicPreferences)) {
            return ConfigUtils.isSearchClusteringEnabled();
        }
        return false;
    }

    public boolean isFullWidthSearchEnabled() {
        return ConfigUtils.isFullWidthSearchEnabled() || isAdaptiveHomeEnabled();
    }

    public boolean isMbsDownloadEnabled() {
        return ConfigUtils.isMbsDownloadEnabled();
    }

    public boolean isPlaybackSelectionEnabled() {
        return false;
    }

    public boolean isSyncLoggingEnabled() {
        return ConfigUtils.isSyncLoggingEnabled();
    }

    public boolean isSilentFeedbackEnabled() {
        return ConfigUtils.isSilentFeedbackEnabled();
    }

    public boolean useDeveloperChecksMode(Context context) {
        return false;
    }

    public boolean isPodcastsEnabled() {
        return ConfigUtils.isPodcastsEnabled();
    }

    public boolean isPodcastSyncEnabled() {
        return ConfigUtils.isPodcastSyncEnabled();
    }

    public boolean isIgnoreAudioAdsFrequencyCapCheck() {
        return false;
    }

    public boolean shouldAskForNautilusCancellationReason() {
        return ConfigUtils.shouldAskForNautilusCancellationReason();
    }

    public boolean isAdsEnabled(Context context) {
        boolean z;
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            if (ConfigUtils.isWoodstockUser() && ConfigUtils.isAdsEnabled()) {
                if (!musicPreferences.isNautilusEnabled()) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public boolean isBannerAdsEnabled(Context context) {
        return isAdsEnabled(context) && ConfigUtils.isBannerAdsEnabled() && !SystemUtils.isTalkbackOn(context);
    }

    public boolean isOverlayAdsEnabled(Context context) {
        return isAdsEnabled(context) && ConfigUtils.isOverlayAdsEnabled() && !SystemUtils.isTalkbackOn(context);
    }

    public boolean isVideoAdsEnabled(Context context) {
        return isAdsEnabled(context) && ConfigUtils.isVideoAdsEnabled();
    }

    public boolean isAudioAdsEnabled(Context context) {
        if (isAudioAdsEnabledForQaForWoodstock(context)) {
            return true;
        }
        if (SystemUtils.isLowMemory(context)) {
            if (DebugUtils.isLoggable(DebugUtils.MusicTag.ADS)) {
                Log.d(DebugUtils.MusicTag.ADS.toString(), "No DADs for Svelte");
            }
            return false;
        }
        boolean isAdsEnabled = isAdsEnabled(context);
        boolean isAudioAdsEnabled = ConfigUtils.isAudioAdsEnabled();
        if (DebugUtils.isLoggable(DebugUtils.MusicTag.ADS)) {
            String musicTag = DebugUtils.MusicTag.ADS.toString();
            StringBuilder sb = new StringBuilder(36);
            sb.append("isAdsEnabled=");
            sb.append(isAdsEnabled);
            sb.append(", adsBackend=");
            sb.append(isAudioAdsEnabled);
            Log.v(musicTag, sb.toString());
        }
        return isAdsEnabled && isAudioAdsEnabled;
    }

    private boolean isAudioAdsEnabledForQaForWoodstock(Context context) {
        return false;
    }

    @Deprecated
    public boolean isSoundSearchEnabled(Context context) {
        return ConfigUtils.isSoundSearchEnabled() && SoundSearchIntentBuilder.isStartable(context);
    }

    public boolean isMusicSoundSearchEnabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(sMusicSoundSearch) && SoundSearchIntentBuilder.isMusicSearchStartable(context);
    }

    public boolean isYouTubeContentAvailableAndNotCasting(Context context) {
        MusicUtils.assertMainThread();
        return isYouTubeContentAvailable(context) && !CastUtils.isCasting(context);
    }

    public boolean isYouTubeContentAvailable(Context context) {
        boolean z;
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            if (ConfigUtils.isYouTubeContentEnabled() && !musicPreferences.isDownloadedOnlyMode()) {
                if (YouTubeUtils.canStartVideo(context)) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public String getSupportedAudioTypes(Context context) {
        if (ConfigUtils.isFmp4AacEnabledOnPlaybackV2()) {
            return "mp3,fmp4_aac";
        }
        return "mp3";
    }

    public static boolean isDroidGuardEnabled() {
        return ConfigUtils.enableDroidGuardEvaluation();
    }

    public boolean canManageFopInSettings(Context context) {
        return Finsky.canLaunchManageFopDialog(context);
    }

    public boolean isMusicFeedbackLoggingEnabled(Context context) {
        return ConfigUtils.isMusicFeedbackLoggingEnabled();
    }

    public boolean isMusicDebugLogEnabled(Context context) {
        return Gservices.getBoolean(context.getContentResolver(), "music_debug_logs_enabled", false);
    }

    public boolean isAdaptiveHomeEnabled() {
        return ConfigUtils.shouldEnableThriller();
    }

    public boolean isBrowseStationEnabled() {
        return ConfigUtils.canBrowseStation();
    }

    public boolean isAdaptiveHomePreflightingEnabled() {
        return isAdaptiveHomeEnabled();
    }

    public boolean isInnerjamPeriodicPollingEnabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(sInnerjamPeriodicPolling);
    }

    public boolean isAdaptiveHomeForCeDevicesEnabled() {
        return false;
    }

    public boolean isEntityBrowserEnabled(Context context) {
        BuildInfo.BuildType buildType = getBuildType(context);
        return buildType == BuildInfo.BuildType.DEV || buildType == BuildInfo.BuildType.TEAMFOOD || buildType == BuildInfo.BuildType.DOGFOOD || ConfigUtils.isEntityBrowserForMediaBrowserEnabled();
    }

    public boolean isNewUserQuizRequiredForFreeRadioSignup() {
        return ConfigUtils.isNewUserQuizRequiredForFreeRadioSignup();
    }

    public boolean isTopChartsEnabled(Context context) {
        return isTopChartsAndNewReleasesEnabled(context);
    }

    public boolean isNewReleasesEnabled(Context context) {
        return isTopChartsAndNewReleasesEnabled(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:3:0x0009, B:5:0x0011, B:9:0x001a, B:11:0x0020, B:21:0x0033), top: B:31:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean isTopChartsAndNewReleasesEnabled(android.content.Context context) {
        /*
            r5 = this;
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.music.preferences.MusicPreferences r6 = com.google.android.music.preferences.MusicPreferences.getMusicPreferences(r6, r0)
            boolean r1 = r6.hasStreamingAccount()     // Catch: java.lang.Throwable -> L41
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L19
            boolean r1 = r6.isNautilusEnabled()     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            boolean r4 = r6.hasStreamingAccount()     // Catch: java.lang.Throwable -> L41
            if (r4 == 0) goto L28
            boolean r6 = r6.isWoodstockEnabled()     // Catch: java.lang.Throwable -> L41
            if (r6 == 0) goto L28
            r6 = 1
            goto L29
        L28:
            r6 = 0
        L29:
            if (r1 != 0) goto L30
            if (r6 == 0) goto L2e
            goto L30
        L2e:
            r6 = 0
            goto L31
        L30:
            r6 = 1
        L31:
            if (r6 != 0) goto L3c
            boolean r6 = r5.canShowChartsAndReleasesToAllInSubscriptionCountries()     // Catch: java.lang.Throwable -> L41
            if (r6 == 0) goto L3a
            goto L3c
        L3a:
            r2 = 0
            goto L3d
        L3c:
        L3d:
            com.google.android.music.preferences.MusicPreferences.releaseMusicPreferences(r0)
            return r2
        L41:
            r6 = move-exception
            com.google.android.music.preferences.MusicPreferences.releaseMusicPreferences(r0)
            throw r6
        */
        Object token = new Object();
        MusicPreferences preferences = MusicPreferences.getMusicPreferences(context, token);
        try {
            boolean hasNautilus = preferences.hasStreamingAccount() && preferences.isNautilusEnabled();
            boolean hasWoodstock = preferences.hasStreamingAccount() && preferences.isWoodstockEnabled();
            return hasNautilus || hasWoodstock || canShowChartsAndReleasesToAllInSubscriptionCountries();
        } finally {
            MusicPreferences.releaseMusicPreferences(token);
        }
    }

    public boolean isHeadphoneNotificationV1BroadcastReceiverEnabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(headV1);
    }

    public boolean isHeadphoneNotificationV2BroadcastReceiverEnabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(headV2);
    }

    public boolean isHeadphoneNotificationAvailableForUser(Context context) {
        return Factory.getMusicPreferences(context).isNautilusOrWoodstockUser() && !((!isHeadphoneNotificationV1BroadcastReceiverEnabled(context) && !isHeadphoneNotificationV2BroadcastReceiverEnabled(context)) || TextUtils.isEmpty(ConfigUtils.getHeadphoneRecSettingsTitleText()) || TextUtils.isEmpty(ConfigUtils.getHeadphoneRecSettingsSummaryText()));
    }

    public boolean isMyPlaylistSharingEnabled(Context context) {
        boolean z;
        Object obj = new Object();
        try {
            if (MusicPreferences.getMusicPreferences(context, obj).hasStreamingAccount()) {
                if (ConfigUtils.isPlaylistSharingEnabled()) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public boolean isSleepTimerEnabled() {
        return ConfigUtils.isSleepTimerEnabled();
    }

    public boolean isDownloadForOfflineUseAvailable(Context context) {
        Object obj = new Object();
        try {
            return MusicPreferences.getMusicPreferences(context, obj).hasStreamingAccount();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public boolean isServerMessagesEnabled() {
        return ConfigUtils.isServerMessagesEnabled() && isAdaptiveHomeEnabled();
    }

    public boolean isInActivityMessagesEnabled() {
        return true;
    }

    public boolean isGcmRegistrationEnabled(Context context) {
        return ConfigUtils.isNotificationsEnabled() && Gservices.getBoolean(context.getContentResolver(), "music_notification_enable_registration", true);
    }

    public boolean isPrimesOdysseyTransmitterEnabled() {
        return ConfigUtils.isPrimesOdysseyTransmitterEnabled();
    }

    public boolean isPrimesClearcutTransmitterEnabled() {
        return ConfigUtils.isPrimesClearcutTransmitterEnabled();
    }

    public boolean isPrimesMetricCollectionEnabled() {
        return isPrimesClearcutTransmitterEnabled() || isPrimesOdysseyTransmitterEnabled();
    }

    public boolean isPrimesMemoryLoggingEnabled() {
        return ConfigUtils.isPrimesMemoryLoggingEnabled();
    }

    public boolean isPrimesCrashLoggingEnabled() {
        return ConfigUtils.isPrimesCrashLoggingEnabled();
    }

    public boolean isPrimesPackageLoggingEnabled() {
        return ConfigUtils.isPrimesPackageLoggingEnabled();
    }

    /* renamed from: com.google.android.music.Feature$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$sync$api$BuildInfo$BuildType;

        static {
            int[] iArr = new int[BuildInfo.BuildType.values().length];
            $SwitchMap$com$google$android$music$sync$api$BuildInfo$BuildType = iArr;
            try {
                iArr[BuildInfo.BuildType.DEV.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$api$BuildInfo$BuildType[BuildInfo.BuildType.TEAMFOOD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$api$BuildInfo$BuildType[BuildInfo.BuildType.DOGFOOD.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$api$BuildInfo$BuildType[BuildInfo.BuildType.PROD.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    public boolean useDogfoodApiaryStack(Context context) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$sync$api$BuildInfo$BuildType[getBuildType(context).ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i == 3) {
            return ConfigUtils.isAutoDogfoodStackCandidate();
        }
        return false;
    }

    public BuildInfo.BuildType getBuildType(Context context) {
        return BuildInfo.getInstance(context, Factory.getClock(), false, false, false).getBuildType();
    }

    public boolean isTopChartsIcingEnabled(Context context) {
        AnalysisExperimentsManager analysisExperimentsManager = Factory.getAnalysisExperimentsManager();
        if (Factory.getMusicPreferences(context).isNautilusEnabled() || ConfigUtils.isWoodstockUser()) {
            return analysisExperimentsManager.isTopChartsIcingForWoodstockCountriesEnabled();
        }
        return ConfigUtils.isNautilusPurchaseAvailable() && analysisExperimentsManager.isTopChartsIcingForNonWoodstockCountriesEnabled();
    }

    public boolean isUpsellNowPlayingActive() {
        AnalysisExperimentsManager analysisExperimentsManager = Factory.getAnalysisExperimentsManager();
        return analysisExperimentsManager.isUpsellNowPlayingGenericActive() || analysisExperimentsManager.isUpsellNowPlayingPopActive() || analysisExperimentsManager.isUpsellNowPlayingArenaRockActive();
    }

    public boolean isRealTimePlayEventReportingEnabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(realTimePlayEventReporting);
    }

    public boolean isFeatureManagerUiEnabled() {
        return false;
    }

    public boolean isFastFirstTrackEnabled(Context context) {
        AnalysisExperimentsManager analysisExperimentsManager = Factory.getAnalysisExperimentsManager();
        if (analysisExperimentsManager.isFastFirstTrackExperiment()) {
            return true;
        }
        return analysisExperimentsManager.isFastFirstTrackControl() ? false : false;
    }

    public boolean isTracingAsyncTasks() {
        return false;
    }

    public boolean isNonUiTestSafeDbOperationsAllowed(Context context) {
        return Factory.getFeatureManager(context).isEnabled(sAllowNonUiTestSafeDbOperations);
    }

    public boolean isDownloadLatencyLoggingEnabled() {
        return ConfigUtils.isDownloadLatencyLoggingEnabled();
    }

    public boolean isStickyNavigationEnabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(sEnableStickyNavigation);
    }

    public boolean isAdaptiveSignupEnabled(Context context, Coupon coupon) {
        if (coupon != null) {
            return Factory.getFeatureManager(context).isEnabled(sEnableAdaptiveSignupWithCoupons);
        }
        return Factory.getFeatureManager(context).isEnabled(sEnableAdaptiveSignup);
    }

    public boolean shouldLockSignupPagesInPortrait(Context context, Coupon coupon) {
        return (isAdaptiveSignupEnabled(context, coupon) && (context.getResources().getConfiguration().screenLayout & 15) == 4) ? false : true;
    }

    public boolean isEntitySuggestEnabled(Context context) {
        return (Factory.getMusicPreferences(context).isNautilusEnabled() || ConfigUtils.isWoodstockUser()) && Factory.getFeatureManager(context).isEnabled(sEntitySuggest);
    }

    public boolean isClearCacheOnRefreshEnabled() {
        return false;
    }

    public boolean isRemoteSearchToFreeUsersEnabled(Context context, MusicPreferences preferences) {
        if (!Factory.getAnalysisExperimentsManager().isRevealSearchToFreeUsersActive()) {
            return false;
        }
        return preferences.isNonWoodstockUserAndEligibleForSubscription();
    }

    public boolean canShowUhqTag() {
        return ConfigUtils.isPlayQualityIconEnabled();
    }

    public boolean isSideloadedMetadataLoggingV1Enabled() {
        return ConfigUtils.isSideloadedMetadataLoggingV1Enabled();
    }

    public boolean isKeeponV2Enabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(sKeeponV2);
    }

    public boolean isBTAutoplaySettingEnabled() {
        return Build.VERSION.SDK_INT >= 23 && ConfigUtils.isBTAutoplaySettingEnabled();
    }

    public boolean shouldAutoplayWhenNotificationShown() {
        return ConfigUtils.shouldAutoplayWhenNotificationShown();
    }

    public static boolean isWaitForSyncAfterSignupEnabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(sAndroidWaitForSyncAfterSignup);
    }

    public static boolean isAutoMediaApiEnabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(sAndroidAutoMediaApi);
    }

    public static boolean isLockerOnlyRadioEnabled(Context context) {
        BuildInfo.BuildType buildType = get().getBuildType(context);
        return buildType == BuildInfo.BuildType.DEV || buildType == BuildInfo.BuildType.TEAMFOOD || Factory.getFeatureManager(context).isEnabled(sLockerOnlyRadio);
    }

    public boolean isAndroidSeekFixEnabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(sAndroidSeekFixEnabled);
    }

    public static boolean isAndroidFirebaseAppIndexingEnabled(Context context) {
        return Factory.getFeatureManager(context).isEnabled(sFirebaseAppIndexingEnabled);
    }

    public boolean isMediaStoreMismatchRecoveryEnabled(Context context) {
        if (!Factory.getFeatureManager(context).hasOverride(sMediaStoreMismatchRecoveryEnabled)) {
        }
        return Factory.getFeatureManager(context).isEnabled(sMediaStoreMismatchRecoveryEnabled);
    }
}
