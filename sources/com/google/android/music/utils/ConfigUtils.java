package com.google.android.music.utils;

import android.accounts.Account;
import android.accounts.AuthenticatorException;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.music.Factory;
import com.google.android.music.NautilusStatus;
import com.google.android.music.R;
import com.google.android.music.cloudclient.EntitlementStatusJson;
import com.google.android.music.config.ConfigManager;
import com.google.android.music.config.serializers.BooleanConfigSerializer;
import com.google.android.music.config.serializers.ConfigSerializerUtils;
import com.google.android.music.config.serializers.IntegerConfigSerializer;
import com.google.android.music.config.serializers.LongConfigSerializer;
import com.google.android.music.config.serializers.StringConfigSerializer;
import com.google.android.music.config.sync.ConfigSyncHelper;
import com.google.android.music.config.sync.SyncConfigResult;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.api.BadRequestException;
import com.google.android.music.sync.api.ForbiddenException;
import com.google.android.music.sync.api.MusicApiClient;
import com.google.android.music.sync.api.MusicApiClientFactory;
import com.google.android.music.sync.api.NotModifiedException;
import com.google.android.music.sync.api.ResourceNotFoundException;
import com.google.android.music.sync.api.ServiceUnavailableException;
import com.google.android.music.sync.common.SyncHttpException;
import com.google.android.music.sync.google.model.MusicQueueableSyncEntity;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class ConfigUtils {
    private static Map<ChangeListener, ConfigManager.Listener> sChangeListenerMap;
    private static ConfigManager sConfigManager;
    private static boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);
    private static BooleanConfigSerializer sBooleanConfigSerializer = new BooleanConfigSerializer();
    private static IntegerConfigSerializer sIntegerConfigSerializer = new IntegerConfigSerializer();
    private static LongConfigSerializer sLongConfigSerializer = new LongConfigSerializer();
    private static StringConfigSerializer sStringConfigSerializer = new StringConfigSerializer();
    private static final int DEFAULT_UPDATE_PERIOD_SECONDS = (int) TimeUnit.DAYS.toSeconds(7);

    /* loaded from: classes2.dex */
    public interface ChangeListener {
        void onReset();
    }

    public static void init(Context context) {
        Preconditions.checkNotNull(context);
        if (sConfigManager != null) {
            return;
        }
        init(Factory.getConfigManager(context));
    }

    static void init(ConfigManager configManager) {
        if (sConfigManager != null) {
            throw new IllegalStateException("ConfigUtils has already been initialized");
        }
        sConfigManager = configManager;
        sChangeListenerMap = new HashMap();
    }

    public static boolean isAcceptedUser() {
        return getBoolean("isAcceptedUser", false);
    }

    public static boolean isAdsEnabled() {
        return getBoolean("enableWsExtras", false);
    }

    public static boolean isOverlayAdsEnabled() {
        return getBoolean("showO", false);
    }

    public static boolean isBannerAdsEnabled() {
        return getBoolean("showB", false);
    }

    public static boolean isVideoAdsEnabled() {
        return getBoolean("showV", false);
    }

    public static boolean isAudioAdsEnabled() {
        return getBoolean("showA", false);
    }

    public static String getCustomTargetingJson() {
        return getString("cTargetingJsonMap");
    }

    public static long getVideoAdLoadTimeoutMillis() {
        return getLong("wsVatMillis", 3000L);
    }

    public static String getFcapConfigJson() {
        String string = getString("fcapConfigJson");
        return TextUtils.isEmpty(string) ? "{   \"userTenureIntervalWindow\": {     \"startMillis\": \"15552000000\",     \"endMillis\": \"622080000000\"   },   \"adsSessionConfig\": [{     \"sessionIntervalWindow\": {       \"startMillis\": \"0\",       \"endMillis\": \"3600000\"     },     \"firstAdOffsetMillis\": \"900000\",     \"timeBetweenAdsMillis\": \"600000\"   }, {     \"sessionIntervalWindow\": {       \"startMillis\": \"3600000\",       \"endMillis\": \"2592000000\"     },     \"firstAdOffsetMillis\": \"900000\",     \"timeBetweenAdsMillis\": \"600000\"   }]}" : string;
    }

    public static String getCustomAdUnitId() {
        return getString("adnid");
    }

    public static String getRecommendationPreferenceSettingTitle() {
        return getString("mgRPB");
    }

    public static String getRecommendationPreferenceSettingDescription() {
        return getString("mgRPBDesc");
    }

    public static boolean isNautilusEnabled() {
        return getBoolean("isNautilusUser", false);
    }

    public static boolean isFoplessNautilusUser() {
        return getBoolean("isFoplessNautilusUser", false);
    }

    public static boolean wasRecentlyFoplessNautilusUser() {
        return getBoolean("wasRecentlyInFoplessNautilus", false);
    }

    public static boolean isWoodstockUser() {
        return EntitlementStatusJson.isEnabled(getInt("wsAccess", 0));
    }

    public static long getWoodstockTTLSec() {
        return getLong("wsTTLSec", 7200L);
    }

    public static boolean forceSignup() {
        return getBoolean("forceSignupFlow", false);
    }

    public static NautilusStatus getNautilusStatus() {
        if (!getBoolean("isNautilusUser", false)) {
            if (!getBoolean("isTrAvailable", false)) {
                if (getBoolean("isNautilusAvailable", false)) {
                    return NautilusStatus.PURCHASE_AVAILABLE_NO_TRIAL;
                }
                return NautilusStatus.UNAVAILABLE;
            }
            return NautilusStatus.TRIAL_AVAILABLE;
        }
        return NautilusStatus.GOT_NAUTILUS;
    }

    public static boolean isPurgatoryPartridge() {
        return getInt("partridgeAccess", 1) == 4;
    }

    public static boolean isActivePartridge() {
        return getInt("partridgeAccess", 1) == 3;
    }

    public static boolean canUpgradeToPartridge() {
        int i = getInt("partridgeAccess", 1);
        return i == 2 || i == 4;
    }

    public static boolean isPartridgeManagementEnabled() {
        return getInt("partridgeManagement", 1) == 3;
    }

    public static boolean canCancelSubscription() {
        return getBoolean("canCancelSubscription", false);
    }

    public static boolean shouldForceSignUp(boolean signUpForced, boolean signUpNonFamilyForced) {
        return (signUpForced && (isNautilusPurchaseAvailable() || canUpgradeToPartridge())) || (signUpNonFamilyForced && isNautilusPurchaseAvailable());
    }

    public static boolean willAutoRenewNautilus() {
        return getInt("nautilusAccess", 1) == 3;
    }

    public static boolean isNautilusPurchaseAvailable() {
        return EntitlementStatusJson.isAvailable(getInt("nautilusAccess", 1));
    }

    public static long getNautilusExpirationTimeInMillisec() {
        return getLong("nautilusExpirationTimeMs", 0L);
    }

    public static boolean isSoundSearchEnabled() {
        return getBoolean("isSoundSearchEnabled", false);
    }

    public static long getMinimumGsaVersionRequiredForSoundSearch() {
        return getLong("minimumGsaVersionRequiredForSoundSearch", 300407000L);
    }

    public static void deleteAllServerSettings() {
        sConfigManager.deleteAll(0);
    }

    public static boolean getShouldValidateMediaRoutes() {
        return getBoolean("shouldValidateMediaRoutes", true);
    }

    public static String getMediaRoutePackageSignatures() {
        return getString("mediaRoutePackageSignatures");
    }

    public static String getCookie() {
        return getString("cookie");
    }

    public static boolean isNautilusFreeTrialAvailable() {
        return getBoolean("isTrAvailable", false);
    }

    public static boolean hasIsNautilusAvailableBeenSet() {
        return !TextUtils.isEmpty(getString("isNautilusAvailable"));
    }

    public static boolean hasIsNautilusFreeTrialAvailableBeenSet() {
        return !TextUtils.isEmpty(getString("isTrAvailable"));
    }

    public static boolean isQuizEnabledOnDemand() {
        return getBoolean("isQuizEnabledOnDemand", true);
    }

    public static boolean isNewUserQuizRequiredForFreeRadioSignup() {
        return getBoolean("nuqRequiredForWsSignup", false);
    }

    public static boolean shouldEnableThriller() {
        return getBoolean("shouldEnableThriller", false);
    }

    public static boolean canBrowseStation() {
        return getBoolean("canBrowseSt", true);
    }

    public static boolean isExoPlayerEnabled() {
        return getBoolean("androidEnableExoPlayer", false);
    }

    public static boolean isMbsDownloadEnabled() {
        return getBoolean("mbsDownloadEnabled", true);
    }

    public static boolean isEntityBrowserForMediaBrowserEnabled() {
        return getBoolean("androidEnableEntityBrowserForMediaBrowser", false);
    }

    public static long getEntityBrowserTTL() {
        return getLong("androidEntityBrowserTTL", TimeUnit.MINUTES.toMillis(10L));
    }

    public static boolean isPlaylistSharingEnabled() {
        return getBoolean("isPlSharingEnabled", false);
    }

    public static boolean isSleepTimerEnabled() {
        return getBoolean("androidIsSleepTimerEnabled", true);
    }

    public static boolean isQuizEnabledOnSignUp() {
        return getBoolean("isQuizEnabledOnSignup", true);
    }

    public static boolean isPlayWidgetPromoteNautilusEnabled() {
        return getBoolean("playWidgetPromoteNautilus", true);
    }

    public static boolean isYouTubeContentEnabled() {
        return getBoolean("ytContent", false);
    }

    public static boolean enableHttpsAlbumArt() {
        return getBoolean("enableHttpsAlbumArt", false);
    }

    public static boolean enableArtRewrites() {
        return getBoolean("enableArtRewrite", true);
    }

    public static boolean enableFifeDomainRewrites() {
        return getBoolean("androidEnableFifeDomainRewrite", true);
    }

    public static boolean isPlayLoggingEnabled() {
        return getBoolean("isPlayLoggingEnabled", true);
    }

    public static boolean isStructuredPlayLoggingEnabled() {
        return getBoolean("enableStructuredLogging", true);
    }

    public static boolean isGoogleTagManagerLoggingEnabled() {
        return getBoolean("enableTagManagerLogging", true);
    }

    public static String getExperimentIdsToLog() {
        return getString("experimentIdsToLog");
    }

    public static String getApiaryEndpoints() {
        return getString("apiaryEndpoints");
    }

    public static String getMusicPaEndpoints() {
        return getString("musicpaEndpoints");
    }

    public static String getStreamAuthEndpoints() {
        return getString("streamauthEndpoints");
    }

    public static String getPodcastBrowseTopLevelCategories() {
        return getString("podcastBrowseCategories");
    }

    public static String getCastAppIdsJsonString() {
        return getString("castAppIds");
    }

    public static boolean isUpgradeTempCacheForKeeponEnabled() {
        return getBoolean("isUpgradeTempCacheForKeeponEnabled", true);
    }

    public static boolean wasEverInNautilus() {
        return getBoolean("wasEverInNautilus", false);
    }

    public static boolean isStorageLowHandlingEnabled() {
        return getBoolean("isStorageLowHandlingEnabled", true);
    }

    public static boolean shouldShowLmark() {
        return getBoolean("showLMark", false);
    }

    public static boolean isYouTubeSearchEnabled() {
        return getBoolean("isYouTubeSearchEnabled", true);
    }

    public static boolean isConciergeListenNowEnabled() {
        return getBoolean("conciergeListenNow", false) || getBoolean("concListenNow", false);
    }

    public static long getSituationsResponseTTLMinutes() {
        return getLong("situationsResponseTTLMinutes", 15L);
    }

    public static boolean isDescriptionAttributionEnabled() {
        return getBoolean("isDescriptionAttributionEnabled", true);
    }

    public static boolean isCuratedStationVoiceActionEnabled() {
        return getBoolean("isCuratedStationVoiceAction", true);
    }

    public static int getSearchClientMaxResults() {
        return Math.min(getInt("searchClientMaxResults", 10), 100);
    }

    public static boolean enableGmsOrlaCastWorkaround() {
        return getBoolean("enableGmsOrlaCastWorkaround", true);
    }

    public static boolean isDeviceVersionBlacklisted() {
        return getBoolean("isDeviceVersionBlacklisted", false);
    }

    public static int getTopChartsIcingPageSize() {
        return getInt("topListPageSize", 100);
    }

    public static int getTopChartsIcingUpdatePeriodSeconds() {
        return getInt("topListUpdatePeriodSeconds", DEFAULT_UPDATE_PERIOD_SECONDS);
    }

    public static int getTopChartsIcingMaxSize() {
        return getInt("topListMaxSize", 1000);
    }

    public static int getMaxUpdateNotificationDelayMillis() {
        return getInt("maxUpdateNotificationDelayMillis", 1000);
    }

    public static boolean getUpsyncRadioTimestamp() {
        return getBoolean("upsyncRadioTimestamp", true);
    }

    public static boolean getHasNewUserQuizPermission() {
        return getBoolean("hasNewUserQuizPermission", false);
    }

    public static boolean isNotificationsEnabled() {
        return getBoolean("isLNEnabled", true);
    }

    public static int getUserActivityBufferSize() {
        return getInt("UserActivityBufferSize", 5000);
    }

    public static boolean isPodcastsEnabled() {
        return getBoolean("isPodcastsEnabledWControlledRollout", false) || getBoolean("isPodcastsEnabledZ", false);
    }

    public static boolean isPodcastSyncEnabled() {
        return getBoolean("isPodcastSyncEnabled", true);
    }

    public static long getPodcastEpisodeRestartGap() {
        return getLong("podcastEpisodeRestartGapMillis", TimeUnit.SECONDS.toMillis(5L));
    }

    public static boolean hasParentControlSettings() {
        return getBoolean("hasPControlSettings", false);
    }

    public static boolean shouldShowServerSuggestions() {
        return getBoolean("shouldShowServerSuggestions", true);
    }

    public static boolean shouldShowLocalSuggestions() {
        return getBoolean("shouldShowLocalSuggestions", true);
    }

    public static boolean isAutoDogfoodStackCandidate() {
        return getBoolean("autoDogfoodStackCandidate", false);
    }

    public static boolean canShop() {
        int i = getInt("purchaseAccess", 1);
        return i == 2 || i == 3;
    }

    public static String getUpsellDrawerCtaMessage(Context context) {
        return getUpsellMessageOrDefault("upsellDrawerCtaMessage", context.getString(R.string.upsell_subscribe));
    }

    public static String getUpsellPrerollVideoMessage(Context context) {
        return getUpsellMessageOrDefault("upsellPrerollVideoMessage", context.getString(R.string.upsell_preroll_video));
    }

    public static String getUpsellPrerollVideoCta(Context context) {
        return getUpsellMessageOrDefault("upsellPrerollVideoCtaMessage", context.getString(R.string.upsell_subscribe));
    }

    public static String getUpsellSkipLimitMessage(Context context) {
        return getUpsellMessageOrDefault("upsellSkipLimitMessage", context.getString(R.string.upsell_skip_limit));
    }

    public static String getUpsellSkipLimitCta(Context context) {
        return getUpsellMessageOrDefault("upsellSkipLimitCtaMessage", context.getString(R.string.upsell_get_started));
    }

    public static String getUpsellChartsMessage(Context context) {
        return getUpsellMessageOrDefault("upsellChartsMessage", context.getString(R.string.upsell_charts));
    }

    public static String getUpsellNewReleasesMessage(Context context) {
        return getUpsellMessageOrDefault("upsellNewReleasesMessage", context.getString(R.string.upsell_new_releases));
    }

    public static String getUpsellThumbsUpMessage(Context context) {
        return getUpsellMessageOrDefault("upsellThumbsUpMessage", context.getString(R.string.upsell_thumbs_up));
    }

    public static String getUpsellDownloadMessage(Context context) {
        return getUpsellMessageOrDefault("upsellDownloadMessage", context.getString(R.string.upsell_download));
    }

    public static String getUpsellDownloadCta(Context context) {
        return getUpsellMessageOrDefault("upsellDownloadCtaMessage", context.getString(R.string.upsell_get_started));
    }

    public static String getUpsellDrawerDownloadMessage(Context context) {
        return getUpsellMessageOrDefault("upsellDrawerDownloadMessage", context.getString(R.string.upsell_drawer_download));
    }

    public static String getUpsellDrawerDownloadCta(Context context) {
        return getUpsellMessageOrDefault("upsellDrawerDownloadCtaMessage", context.getString(R.string.upsell_get_started));
    }

    public static int getMaximumDormancyDurationForSyncHours() {
        return getInt("maximumDormancyDurationForSyncHours", 168);
    }

    public static boolean isSuggestDeletionEnabled() {
        return getBoolean("isSuggestDeletionEnabled", false);
    }

    public static boolean isSearchClusteringEnabled() {
        return getBoolean("searchClusterResponseEnabled", false);
    }

    public static boolean isFullWidthSearchEnabled() {
        return getBoolean("androidEnableFullWidthSearchBar", false);
    }

    public static boolean isManageFopInSettingsEnabled() {
        return getBoolean("canManageFP", false);
    }

    public static int getManageFopBackendId() {
        return getInt("manageFPBackendId", -1);
    }

    public static int getManageFopDocumentType() {
        return getInt("manageFPDocType", -1);
    }

    public static String getManageFopBackendDocumentId() {
        return getString("manageFPBackendDocId");
    }

    private static String getUpsellMessageOrDefault(String key, String defaultMessage) {
        String string = getString(key);
        if (TextUtils.isEmpty(string)) {
            return defaultMessage;
        }
        return string;
    }

    public static long getSharedPlaylistThrottleMillis() {
        return getLong("sharedPlaylistThrottleMillis", TimeUnit.MINUTES.toMillis(10L));
    }

    public static int getMaxNumberThrottledSharedPlaylists() {
        return getInt("maxNumberThrottledSharedPlaylists", 1000);
    }

    public static boolean logAllServerResponses() {
        return getBoolean("logAllServerResponses", false);
    }

    public static boolean showSubscriptionEndingInfoCard() {
        return getBoolean("subscriptionExpiringWarningCard", false);
    }

    public static int getAppStartCountForFreeUpsell() {
        return getInt("appStartCountForFreeUpsell", 0);
    }

    public static long getAppStartCountForFreeUpsellRevisionNumber() {
        return getLong("appStartCountForFreeUpsellRevisionNumber", 0L);
    }

    public static int getMinimumAppStartCountForFreeUpsell() {
        return getInt("minimumAppStartCountForFreeUpsell", 10);
    }

    public static boolean isSyncLoggingEnabled() {
        return getBoolean("isSyncLoggingEnabled", false);
    }

    public static boolean isConfigSyncInactiveUserEnabled() {
        return getBoolean("enableConfigSyncInactiveUser", true);
    }

    public static boolean shouldAskForNautilusCancellationReason() {
        return getBoolean("askForNautilusCancellationReason", true);
    }

    public static boolean enableDroidGuardEvaluation() {
        return getBoolean("enableDGEvaluation", false);
    }

    public static boolean isPrimesOdysseyTransmitterEnabled() {
        return getBoolean("isPrimesOdysseyEnabled", false);
    }

    public static boolean isPrimesClearcutTransmitterEnabled() {
        return getBoolean("isPrimesClearcutEnabled", false);
    }

    public static boolean isPrimesMemoryLoggingEnabled() {
        return getBoolean("isPrimesMemoryEnabled", false);
    }

    public static boolean isPrimesCrashLoggingEnabled() {
        return getBoolean("isPrimesCrashEnabled", false);
    }

    public static boolean isPrimesPackageLoggingEnabled() {
        return getBoolean("isPrimesPackageEnabled", false);
    }

    public static long getCachedEphemeralTrackTtlDays() {
        return getLong("androidCachedEphemeralTrackTTLDays", 30L);
    }

    public static boolean shouldIncludePinnedEphemeralInTrackTtl() {
        return getBoolean("androidIncludePinnedEphemeralInTrackTtl", false);
    }

    public static boolean isMusicFeedbackLoggingEnabled() {
        return getBoolean("musicFeedbackLogs", false);
    }

    public static boolean isServerMessagesEnabled() {
        return getBoolean("isInAppMessageEnabled", false);
    }

    public static long maximumUserInactivityForInnerjamPeriodPollingInSeconds() {
        return getLong("maximumUserInactivityForInnerjamPeriodPollingInSeconds", ConfigKeys.DEFAULT_MAXIMUM_USER_INACTIVITY_FOR_PERIODIC_POLLING_IN_SECONDS);
    }

    public static boolean isDownloadLatencyLoggingEnabled() {
        return getBoolean("androidEnableDownloadLatencyLogging", false);
    }

    public static Optional<String> getContextTriggersJsonString() {
        return Optional.fromNullable(getString("cTrigger"));
    }

    public static boolean isFmp4AacEnabledOnPlaybackV2() {
        return getBoolean("androidEnableFmp4AacOnPlaybackV2", false);
    }

    public static boolean useEstimatedFileSizeForAAC() {
        return getBoolean("androidEnableEstimatedFileSizeForAAC", true);
    }

    public static boolean isSilentFeedbackEnabled() {
        return getBoolean("androidEnableSilentFeedback", false);
    }

    public static boolean isPlayQualityIconEnabled() {
        return getBoolean("enablePlayQualityIcon", false);
    }

    public static boolean isSideloadedMetadataLoggingV1Enabled() {
        return getBoolean("androidEnableSideloadedMetadataLoggingV1", false);
    }

    public static boolean isMediaDataSourceEnabled() {
        return getBoolean("androidEnableMediaDataSource", true);
    }

    public static boolean isBTAutoplaySettingEnabled() {
        return getBoolean("isBtAutoplaySettingEnabled", false);
    }

    public static boolean shouldAutoplayWhenNotificationShown() {
        return getBoolean("shouldAutoplayWhenNotificationShown", true);
    }

    public static int getPageSizeForAndroidTv() {
        return getInt("androidTvEntityPageSize", 10);
    }

    public static int getPageSizeForSamsungMinusOne() {
        return getInt("samsungMinusOnePageSize", 0);
    }

    public static String getAccountType() {
        return getString("accountType");
    }

    public static String getHeadphoneRecSettingsTitleText() {
        return getString("headphoneSettingsTitle");
    }

    public static String getHeadphoneRecSettingsSummaryText() {
        return getString("headphoneSettingsSummary");
    }

    /* loaded from: classes2.dex */
    public static class TutorialCardStrings {
        public final String mBody;
        public final String mCallToAction;
        public final String mDismissal;
        public final String mTitle;

        public TutorialCardStrings(String title, String body, String callToAction, String dismissal) {
            this.mTitle = title;
            this.mBody = body;
            this.mCallToAction = callToAction;
            this.mDismissal = dismissal;
        }

        public boolean isComplete() {
            return (TextUtils.isEmpty(this.mTitle) || TextUtils.isEmpty(this.mBody) || TextUtils.isEmpty(this.mCallToAction) || TextUtils.isEmpty(this.mDismissal)) ? false : true;
        }

        public String title() {
            return this.mTitle;
        }

        public String body() {
            return this.mBody;
        }

        public String callToAction() {
            return this.mCallToAction;
        }

        public String dismissal() {
            return this.mDismissal;
        }
    }

    public static TutorialCardStrings getStringsForPartridgeUpsellCard() {
        return new TutorialCardStrings(getString("partridgeUpsellTitle"), getString("partridgeUpsellBody"), getString("partridgeUpsellCallToAction"), getString("partridgeUpsellDismissal"));
    }

    public static TutorialCardStrings getStringsForPartridgeCancelIndividualCard() {
        return new TutorialCardStrings(getString("partridgeCancelIndividualTitle"), getString("partridgeCancelIndividualBody"), getString("partridgeCancelIndividualCallToAction"), getString("partridgeCancelIndividualDismissal"));
    }

    private static String getString(String name) {
        return sConfigManager.getString(0, name, null);
    }

    private static int getInt(String name, int defaultValue) {
        return ((Integer) ConfigSerializerUtils.parse(getString(name), sIntegerConfigSerializer, Integer.valueOf(defaultValue))).intValue();
    }

    private static long getLong(String name, long defaultValue) {
        return ((Long) ConfigSerializerUtils.parse(getString(name), sLongConfigSerializer, Long.valueOf(defaultValue))).longValue();
    }

    private static boolean getBoolean(String name, boolean defaultValue) {
        return ((Boolean) ConfigSerializerUtils.parse(getString(name), sBooleanConfigSerializer, Boolean.valueOf(defaultValue))).booleanValue();
    }

    public static MusicApiClient.GetResult<? extends MusicQueueableSyncEntity> syncConfig(Context context, Account account) throws ForbiddenException, BadRequestException, AuthenticatorException, IOException, ServiceUnavailableException, SyncHttpException, NotModifiedException, ResourceNotFoundException {
        MusicApiClient musicApiClient = null;
        try {
            musicApiClient = MusicApiClientFactory.getInstance().createApiClientWithAuthInfo(context, null);
            Object obj = new Object();
            MusicApiClient.GetResult<? extends MusicQueueableSyncEntity> getResult = syncConfig(context, musicApiClient, MusicPreferences.getMusicPreferences(context, obj), account, false, new HashMap()).mGetResult;
            MusicPreferences.releaseMusicPreferences(obj);
            return getResult;
        } finally {
            if (musicApiClient != null) {
                musicApiClient.close();
            }
        }
    }

    public static SyncConfigResult syncConfig(Context context, MusicApiClient musicApiClient, MusicPreferences preferences, Account account, boolean isManualSync, HashMap<String, Object> protocolState) throws ForbiddenException, BadRequestException, AuthenticatorException, IOException, ServiceUnavailableException, SyncHttpException, NotModifiedException, ResourceNotFoundException {
        return ConfigSyncHelper.syncConfig(context, musicApiClient, preferences, account, isManualSync, protocolState);
    }

    public static void registerChangeListener(final ChangeListener changeListener) {
        ConfigManager.Listener listener = new ConfigManager.Listener() { // from class: com.google.android.music.utils.ConfigUtils.1
            private void maybeReset(int type) {
                if (type == 0) {
                    ChangeListener.this.onReset();
                }
            }

            @Override // com.google.android.music.config.ConfigManager.Listener
            public void onSet(int namespace, String name) {
                maybeReset(namespace);
            }

            @Override // com.google.android.music.config.ConfigManager.Listener
            public void onDelete(int namespace, String name) {
                maybeReset(namespace);
            }

            @Override // com.google.android.music.config.ConfigManager.Listener
            public void onDeleteAll(int namespace) {
                maybeReset(namespace);
            }

            @Override // com.google.android.music.config.ConfigManager.Listener
            public void onSync(int namespace) {
                maybeReset(namespace);
            }
        };
        if (sChangeListenerMap.put(changeListener, listener) != null) {
            String valueOf = String.valueOf(changeListener);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
            sb.append("change listener already registered: ");
            sb.append(valueOf);
            throw new IllegalArgumentException(sb.toString());
        }
        sConfigManager.addListener(listener);
    }

    public static void unregisterChangeListener(ChangeListener changeListener) {
        ConfigManager.Listener remove = sChangeListenerMap.remove(changeListener);
        if (remove == null) {
            String valueOf = String.valueOf(changeListener);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32);
            sb.append("change listener not registered: ");
            sb.append(valueOf);
            throw new IllegalArgumentException(sb.toString());
        }
        sConfigManager.removeListener(remove);
    }
}
