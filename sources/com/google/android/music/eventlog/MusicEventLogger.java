package com.google.android.music.eventlog;

import android.accounts.Account;
import android.app.Service;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.os.RemoteException;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.appinvite.AppInviteReferral;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gsf.Gservices;
import com.google.android.music.Feature;
import com.google.android.music.Provider;
import com.google.android.music.StartupTimestamps;
import com.google.android.music.cloudclient.signup.SignupAcquireLinkDetailsTemplateJson;
import com.google.android.music.cloudclient.signup.SignupLinkDetailsTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferDualSharedTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferErrorTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferFamilyTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferIndividualTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferIndividualWithExtraTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferTemplateJson;
import com.google.android.music.cloudclient.signup.SignupPurchaseOfferDetailsTemplateJson;
import com.google.android.music.config.ConfigManager;
import com.google.android.music.document.Document;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.TrackOwner;
import com.google.android.music.eventlog.AutoValue_MusicEventLogger_LogEventCacheEntry;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.mix.SoundAdsManager;
import com.google.android.music.models.ValidationException;
import com.google.android.music.net.NetworkBandwidthMonitor;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.preferences.UdcPreferences;
import com.google.android.music.provider.contracts.SoundSearchContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.DataNotFoundException;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.MusicFileDatabaseRepository;
import com.google.android.music.store.PlayList;
import com.google.android.music.store.PlayListDatabaseRepository;
import com.google.android.music.store.RadioStation;
import com.google.android.music.store.Store;
import com.google.android.music.sync.google.MusicAuthInfo;
import com.google.android.music.sync.google.model.RadioSeed;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.DistilledContextTokenProvider;
import com.google.android.music.utils.MusicGoogleAuthUtil;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.StringUtils;
import com.google.android.play.analytics.PlayEventLogger;
import com.google.android.play.analytics.nano.PlaySystemHealthMetricProto;
import com.google.android.play.utils.PlayUtils;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.wireless.android.play.logging.proto.PlayLoggingClient;
import com.google.wireless.android.skyjam.proto.log.client.PlayerError;
import com.google.wireless.android.skyjam.proto.log.client.nano.MusicClientEvent;
import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class MusicEventLogger {
    private static final boolean DEBUG = DebugUtils.isLoggable(DebugUtils.MusicTag.EVENT_LOG);
    private final long mAndroidId;
    private final String mApplicationVersion;
    private volatile int mArtDownloadLogCounter;
    private final String mAuthTokenType;
    private BatchedImpressionHelper mBatchedImpressionHelper;
    private final Clock mClock;
    private final Context mContext;
    private final boolean mEnableLogEventCache;
    private PlayEventLoggerWrapper mEventLogger;
    private final GoogleTagManagerClient mGTMClient;
    private String mInnerjamImpressionsPageSessionId;
    private final HashSet<String> mInnerjamImpressionsSet;
    private final String mLoggingId;
    private final int mMaxLogEventCacheSize;
    private final String mMccMnc;
    private final MessengerServiceHelper<LogEventCacheEntry> mMessengerServiceHelper;
    private final Provider<MusicFileDatabaseRepository> mMusicFileDatabaseRepository;
    private final MusicPreferences mMusicPreferences;
    private final NetworkBandwidthMonitor mNetworkBandwidthMonitor;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private final Provider<PlayListDatabaseRepository> mPlaylistDatabaseRepository;
    private final LinkedList<LogEventCacheEntry> mLogEventCache = new LinkedList<>();
    private final BroadcastReceiver mAccountReceiver = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.eventlog.MusicEventLogger.1
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            MusicEventLogger.this.maybeUpdateEventLogger();
        }
    };
    private final ConfigManager.Listener mConfigSyncListener = new ConfigManager.Listener() { // from class: com.google.android.music.eventlog.MusicEventLogger.2
        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onSet(int namespace, String name) {
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onDelete(int namespace, String name) {
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onDeleteAll(int namespace) {
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onSync(int namespace) {
            if (MusicEventLogger.this.isPlayLoggingEnabled()) {
                MusicEventLogger.this.flushLogEventCache();
            }
        }
    };
    private final HashMap<Account, PlayEventLoggerWrapper> mEventLoggers = new HashMap<>();

    /* loaded from: classes2.dex */
    public static class Factory {
        public MusicEventLogger newInstance(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, NetworkBandwidthMonitor networkBandwidthMonitor, ConfigManager configManager, Provider<MusicFileDatabaseRepository> musicFileDatabaseRepository, Provider<PlayListDatabaseRepository> playListDatabaseRepository, GoogleTagManagerClient gtmClient, MusicPreferences musicPreferences, Clock clock) {
            Context applicationContext = context.getApplicationContext();
            return new MusicEventLogger(applicationContext, networkConnectivityMonitor, networkBandwidthMonitor, configManager, new DefaultMessengerServiceHelper(applicationContext), musicFileDatabaseRepository, playListDatabaseRepository, gtmClient, musicPreferences, clock);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public static class DefaultMessengerServiceHelper extends MessengerServiceHelper<LogEventCacheEntry> {
            public DefaultMessengerServiceHelper(Context context) {
                super(context);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.music.eventlog.MessengerServiceHelper
            public void populateMessage(Message message, LogEventCacheEntry event) {
                Preconditions.checkNotNull(event.getEvent());
                message.setData(PlayLogsService.asBundle(event.getExperiments(), event.getEvent(), event.getEventTimeMillis()));
            }

            @Override // com.google.android.music.eventlog.MessengerServiceHelper
            protected Class<? extends Service> getTargetService() {
                return PlayLogsService.class;
            }
        }
    }

    protected MusicEventLogger(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, NetworkBandwidthMonitor networkBandwidthMonitor, ConfigManager configManager, MessengerServiceHelper<LogEventCacheEntry> messengerServiceHelper, Provider<MusicFileDatabaseRepository> musicFileDatabaseRepository, Provider<PlayListDatabaseRepository> playListDatabaseRepository, GoogleTagManagerClient gtmClient, MusicPreferences musicPreferences, Clock clock) {
        String str;
        this.mContext = context.getApplicationContext();
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        this.mNetworkBandwidthMonitor = networkBandwidthMonitor;
        this.mMusicFileDatabaseRepository = musicFileDatabaseRepository;
        this.mPlaylistDatabaseRepository = playListDatabaseRepository;
        this.mMusicPreferences = musicPreferences;
        this.mClock = clock;
        this.mLoggingId = musicPreferences.getLoggingId();
        this.mAndroidId = Gservices.getLong(context.getContentResolver(), "android_id", 0L);
        this.mAuthTokenType = MusicAuthInfo.getAuthTokenType(this.mContext);
        this.mMccMnc = ((TelephonyManager) this.mContext.getSystemService("phone")).getSimOperator();
        boolean z = false;
        try {
            str = this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46);
            sb.append("Package not found (to retrieve version number)");
            sb.append(valueOf);
            Log.e("MusicLogger", sb.toString());
            str = "";
        }
        this.mApplicationVersion = str;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.music.accountchanged");
        intentFilter.addAction("android.accounts.LOGIN_ACCOUNTS_CHANGED");
        context.registerReceiver(this.mAccountReceiver, intentFilter);
        maybeUpdateEventLogger();
        this.mBatchedImpressionHelper = new BatchedImpressionHelper(this);
        configManager.addListener(this.mConfigSyncListener);
        this.mMaxLogEventCacheSize = Gservices.getInt(context.getContentResolver(), "max_log_event_cache_size", 100);
        this.mEnableLogEventCache = Gservices.getBoolean(context.getContentResolver(), "enable_log_event_cache", true);
        if (Gservices.getBoolean(context.getContentResolver(), "music_enable_tag_manager_logging", true) && ConfigUtils.isGoogleTagManagerLoggingEnabled()) {
            z = true;
        }
        if (z) {
            this.mGTMClient = gtmClient;
        } else {
            if (DEBUG) {
                Log.i("MusicLogger", "GTM logging is disabled.");
            }
            this.mGTMClient = null;
        }
        this.mInnerjamImpressionsSet = new HashSet<>();
        this.mMessengerServiceHelper = messengerServiceHelper;
    }

    public void destroy() {
        this.mContext.unregisterReceiver(this.mAccountReceiver);
        GoogleTagManagerClient googleTagManagerClient = this.mGTMClient;
        if (googleTagManagerClient != null) {
            googleTagManagerClient.destroy();
        }
        this.mMessengerServiceHelper.destroy();
    }

    private Account getUploadAccount() {
        Account[] accountArr;
        Account syncAccount = this.mMusicPreferences.getSyncAccount();
        if (syncAccount != null) {
            return syncAccount;
        }
        try {
            accountArr = MusicGoogleAuthUtil.getAccounts(this.mContext, "com.google");
        } catch (RemoteException e) {
            accountArr = null;
        }
        if (accountArr == null || accountArr.length == 0) {
            return null;
        }
        return accountArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void maybeUpdateEventLogger() {
        if (isPlayLoggingEnabled()) {
            this.mEventLogger = getEventLogger(getUploadAccount());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPlayLoggingEnabled() {
        return Gservices.getBoolean(this.mContext.getContentResolver(), "music_enable_structured_play_logging", true) && ConfigUtils.isPlayLoggingEnabled() && ConfigUtils.isStructuredPlayLoggingEnabled();
    }

    private PlayEventLoggerWrapper getEventLogger(Account account) {
        PlayEventLoggerWrapper playEventLoggerWrapper = this.mEventLoggers.get(account);
        if (playEventLoggerWrapper == null) {
            PlayEventLogger.Configuration configuration = new PlayEventLogger.Configuration();
            configuration.mServerUrl = "https://play.googleapis.com/play/log";
            if (DEBUG) {
                configuration.delayBetweenUploadsMs = 1000L;
            }
            if (MusicUtils.isMainProcess(this.mContext)) {
                configuration.logDirectoryName = "logs:main";
            } else {
                configuration.logDirectoryName = "logs:ui";
            }
            try {
                PlayEventLogger build = PlayEventLogger.builder().setContext(this.mContext).setLoggingId(this.mLoggingId).setAuthTokenType(this.mAuthTokenType).setLogSource(PlayEventLogger.LogSource.MUSIC).setUserAgent(PlayUtils.getDefaultUserAgentString(this.mContext)).setGcoreVersion(GoogleApiAvailability.getInstance().getApkVersion(this.mContext)).setAndroidId(this.mAndroidId).setAppVersion(this.mApplicationVersion).setMccmnc(this.mMccMnc).setConfiguration(configuration).setAccount(account).build();
                build.enableAlwaysFlushBeforeUpload();
                PlayEventLoggerWrapper playEventLoggerWrapper2 = new PlayEventLoggerWrapper(build);
                try {
                    this.mEventLoggers.put(account, playEventLoggerWrapper2);
                    return playEventLoggerWrapper2;
                } catch (Exception e) {
                    e = e;
                    playEventLoggerWrapper = playEventLoggerWrapper2;
                    Log.e("MusicLogger", "Error in creating PlayEventLogger", e);
                    return playEventLoggerWrapper;
                }
            } catch (Exception e2) {
                /* JADX unused: e = e2; */
            }
        } else {
            return playEventLoggerWrapper;
        }
        return null;
    }

    public void flush() {
        PlayEventLoggerWrapper playEventLoggerWrapper = this.mEventLogger;
        if (playEventLoggerWrapper != null) {
            playEventLoggerWrapper.flush(null);
            if (DEBUG) {
                Log.d("MusicLogger", "Flush called");
            }
        }
    }

    public void logInnerjamRequestBypassedAsync(final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.BypassReason bypassReason) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.3
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logInnerjamRequestTriggered(triggerType, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerResult.TRIGGER_BYPASSED, bypassReason);
            }
        });
    }

    public void logInnerjamRequestTriggeredAsync(final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerResult triggerResult) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.4
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logInnerjamRequestTriggered(triggerType, triggerResult, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.BypassReason.UNKNOWN_BYPASS_REASON);
            }
        });
    }

    void logInnerjamRequestTriggered(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerResult triggerResult, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.BypassReason bypassReason) {
        if ((triggerResult == com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerResult.TRIGGER_BYPASSED) ^ (bypassReason == com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.BypassReason.UNKNOWN_BYPASS_REASON)) {
            Log.e("MusicLogger", "Log bypass reason iff InnerJam request was bypassed");
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.innerjamRequestTriggerInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.newBuilder().setTriggerResult(triggerResult).setTriggerType(triggerType).setBypassReason(bypassReason).build();
        logEvent(musicClientEvent);
    }

    public void logCardClickedAsync(final Document doc) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.5
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logCardClicked(doc);
            }
        });
    }

    void logCardClicked(Document doc) {
        PlayMusicLogClient.PlaylogMusicClientExtension.Card convertDocumentToCard;
        if ((this.mEventLogger != null || this.mGTMClient != null) && doc != null && doc.getNavBarSection() != com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section.UNKNOWN_SECTION) {
            if ((doc.getNavBarSection() != com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section.THRILLER && TextUtils.isEmpty(doc.getCollectionId())) || (convertDocumentToCard = convertDocumentToCard(doc)) == null) {
                return;
            }
            MusicClientEvent musicClientEvent = new MusicClientEvent();
            musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
            musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.CARD_CLICKED;
            musicClientEvent.navigationEvent.cardClickedInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.CardClickedInfo();
            musicClientEvent.navigationEvent.cardClickedInfo.card = convertDocumentToCard;
            musicClientEvent.navigationEvent.cardClickedInfo.directClick = true;
            logEvent(musicClientEvent);
            GoogleTagManagerClient googleTagManagerClient = this.mGTMClient;
            if (googleTagManagerClient != null) {
                googleTagManagerClient.logEvent("gtm_card_clicked_info", "section", Integer.valueOf(musicClientEvent.navigationEvent.cardClickedInfo.card.section.getNumber()), "collection_type", musicClientEvent.navigationEvent.cardClickedInfo.card.collection.getCollectionType(), "container_type", Integer.valueOf(convertDocumentToCard.container.containerType.getNumber()));
            }
        }
    }

    public void logPlayEventAsync(final ContainerDescriptor containerDescriptor, final long id, final boolean isRemote, final PlaybackJustification justification, final long positionMillis, final long durationMillis, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MusicEventLogger.this.logPlayEvent(containerDescriptor, ((MusicFileDatabaseRepository) MusicEventLogger.this.mMusicFileDatabaseRepository.get()).getSummaryMusicFile(id), isRemote, justification, positionMillis, durationMillis, audioPlayer);
                } catch (DataNotFoundException e) {
                    long j = id;
                    String valueOf = String.valueOf(e);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 75);
                    sb.append("logging event for track with id ");
                    sb.append(j);
                    sb.append(" failed with exception ");
                    sb.append(valueOf);
                    Log.w("MusicLogger", sb.toString());
                }
            }
        });
    }

    public void logPlayEvent(ContainerDescriptor containerDescriptor, MusicFile musicFile, boolean isRemote, PlaybackJustification justification, long positionMillis, long durationMillis, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer) {
        if (positionMillis <= 0) {
            StringBuilder sb = new StringBuilder(34);
            sb.append("bad position: ");
            sb.append(positionMillis);
            Log.e("MusicLogger", sb.toString());
            positionMillis = 0;
        }
        if (durationMillis <= 0) {
            StringBuilder sb2 = new StringBuilder(34);
            sb2.append("bad duration: ");
            sb2.append(durationMillis);
            Log.e("MusicLogger", sb2.toString());
            durationMillis = 0;
        }
        if ((this.mEventLogger == null && this.mGTMClient == null) || musicFile == null) {
            return;
        }
        int i = (int) (positionMillis / 1000);
        int i2 = (int) (durationMillis / 1000);
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage translateLocalCopyType = translateLocalCopyType(musicFile.getLocalCopyType());
        PlayMusicLogClient.PlaylogMusicClientExtension.Container translateContainerDescriptor = translateContainerDescriptor(containerDescriptor, musicFile);
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.playerEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo();
        String trackMetajamId = musicFile.getTrackMetajamId();
        String sourceId = musicFile.getSourceId();
        if (!TextUtils.isEmpty(trackMetajamId)) {
            musicClientEvent.playerEvent.trackMetajamId = trackMetajamId;
        }
        if (musicFile.isSourceTypeLocker() && !TextUtils.isEmpty(sourceId)) {
            musicClientEvent.playerEvent.trackLockerId = sourceId;
        }
        musicClientEvent.playerEvent.audioPlayer = audioPlayer;
        musicClientEvent.playerEvent.controller = getController();
        musicClientEvent.playerEvent.isRemote = Boolean.valueOf(isRemote);
        musicClientEvent.playerEvent.playerEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType.PLAY;
        musicClientEvent.playerEvent.playInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo();
        musicClientEvent.playerEvent.playInfo.explicitPlay = Boolean.valueOf(justification.isUserExplicit());
        musicClientEvent.playerEvent.playInfo.storage = translateLocalCopyType;
        musicClientEvent.playerEvent.playInfo.container = translateContainerDescriptor;
        musicClientEvent.playerEvent.playInfo.trackLengthPlayedSec = Integer.valueOf(i);
        musicClientEvent.playerEvent.playInfo.totalTrackLengthSec = Integer.valueOf(i2);
        SoundAdsManager soundAdsManager = SoundAdsManager.getInstance();
        if (soundAdsManager != null && !TextUtils.isEmpty(trackMetajamId) && soundAdsManager.isSoundAd(musicFile.getTrackMetajamId())) {
            musicClientEvent.playerEvent.playInfo.playbackReason = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason.AUDIO_AD;
        } else {
            musicClientEvent.playerEvent.playInfo.playbackReason = justification.getPlaybackReason();
        }
        Optional<String> distilledContextToken = justification.getDistilledContextToken(this.mContext);
        if (distilledContextToken.isPresent()) {
            musicClientEvent.playerEvent.playInfo.distilledContextToken = distilledContextToken.get();
        }
        if (translateLocalCopyType == com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage.SIDE_LOADED && Feature.get().isSideloadedMetadataLoggingV1Enabled() && UdcPreferences.isDeviceInformationEnabled(this.mContext, this.mMusicPreferences.getSeletectedAccountForDisplay())) {
            setSideloadedMetadataFields(musicFile, musicClientEvent.playerEvent);
        }
        logEvent(musicClientEvent);
        GoogleTagManagerClient googleTagManagerClient = this.mGTMClient;
        if (googleTagManagerClient != null) {
            Object[] objArr = new Object[4];
            objArr[0] = "container_type";
            objArr[1] = translateContainerDescriptor == null ? null : Integer.valueOf(translateContainerDescriptor.containerType.getNumber());
            objArr[2] = "storage";
            objArr[3] = Integer.valueOf(translateLocalCopyType.getNumber());
            googleTagManagerClient.logEvent("gtm_play_info", objArr);
            if (i2 == i) {
                GoogleTagManagerClient googleTagManagerClient2 = this.mGTMClient;
                Object[] objArr2 = new Object[4];
                objArr2[0] = "container_type";
                objArr2[1] = translateContainerDescriptor != null ? Integer.valueOf(translateContainerDescriptor.containerType.getNumber()) : null;
                objArr2[2] = "storage";
                objArr2[3] = Integer.valueOf(translateLocalCopyType.getNumber());
                googleTagManagerClient2.logEvent("gtm_play_info:FULL_PLAY", objArr2);
            }
        }
    }

    static void setSideloadedMetadataFields(MusicFile musicFile, PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo playerEventInfo) {
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo.Builder matchStatus = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo.newBuilder().setMatchStatus(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo.MetajamMatchStatus.UNSYNCED);
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo.SideloadedMetadata.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SideloadedTrackInfo.SideloadedMetadata.newBuilder();
        String title = musicFile.getTitle();
        String albumName = musicFile.getAlbumName();
        String trackArtist = musicFile.getTrackArtist();
        if (!TextUtils.isEmpty(title)) {
            newBuilder.setTitle(StringUtils.truncateAtMaxLength(title, 64));
        }
        if (!TextUtils.isEmpty(albumName)) {
            newBuilder.setAlbum(StringUtils.truncateAtMaxLength(albumName, 64));
        }
        if (!TextUtils.isEmpty(trackArtist)) {
            newBuilder.setArtist(StringUtils.truncateAtMaxLength(trackArtist, 64));
        }
        playerEventInfo.trackSideloadedInfo = matchStatus.setSideloadedMetadata(newBuilder).build();
    }

    public void logWearPlayEvent(ContainerDescriptor containerDescriptor, MusicFile musicFile, boolean isExplicit, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage storageType, long eventTimeMillis) {
        if (musicFile == null) {
            return;
        }
        String trackMetajamId = musicFile.getTrackMetajamId();
        String sourceId = musicFile.getSourceId();
        PlayMusicLogClient.PlaylogMusicClientExtension.Container translateContainerDescriptor = translateContainerDescriptor(containerDescriptor, musicFile);
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.playerEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo();
        if (!TextUtils.isEmpty(trackMetajamId)) {
            musicClientEvent.playerEvent.trackMetajamId = trackMetajamId;
        }
        if (musicFile.isSourceTypeLocker() && !TextUtils.isEmpty(sourceId)) {
            musicClientEvent.playerEvent.trackLockerId = sourceId;
        }
        musicClientEvent.playerEvent.audioPlayer = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.ANDROID_WEAR;
        musicClientEvent.playerEvent.isRemote = false;
        musicClientEvent.playerEvent.playerEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType.PLAY;
        musicClientEvent.playerEvent.playInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo();
        musicClientEvent.playerEvent.playInfo.explicitPlay = Boolean.valueOf(isExplicit);
        musicClientEvent.playerEvent.playInfo.storage = storageType;
        musicClientEvent.playerEvent.playInfo.container = translateContainerDescriptor;
        logEvent(musicClientEvent, eventTimeMillis);
        GoogleTagManagerClient googleTagManagerClient = this.mGTMClient;
        if (googleTagManagerClient != null) {
            Object[] objArr = new Object[4];
            objArr[0] = "container_type";
            objArr[1] = translateContainerDescriptor == null ? null : Integer.valueOf(translateContainerDescriptor.containerType.getNumber());
            objArr[2] = "storage";
            objArr[3] = Integer.valueOf(storageType.getNumber());
            googleTagManagerClient.logEvent("gtm_play_info", objArr);
        }
    }

    public void logStopEventAsync(final boolean isRemote, final long musicId, final ContainerDescriptor containerDescriptor, final long lastUserExplicitPlayTimeMillis, final boolean explicit, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.8
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logStopEvent(isRemote, musicId, containerDescriptor, lastUserExplicitPlayTimeMillis, explicit, audioPlayer);
            }
        });
    }

    protected void logStopEvent(boolean isRemote, long musicId, ContainerDescriptor containerDescriptor, long lastUserExplicitPlayTimeMillis, boolean explicit, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer) {
        try {
            MusicFile summaryMusicFile = this.mMusicFileDatabaseRepository.get().getSummaryMusicFile(musicId);
            MusicClientEvent musicClientEvent = new MusicClientEvent();
            musicClientEvent.playerEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo();
            String trackMetajamId = summaryMusicFile.getTrackMetajamId();
            String sourceId = summaryMusicFile.getSourceId();
            if (!TextUtils.isEmpty(trackMetajamId)) {
                musicClientEvent.playerEvent.trackMetajamId = trackMetajamId;
            }
            if (summaryMusicFile.isSourceTypeLocker() && !TextUtils.isEmpty(sourceId)) {
                musicClientEvent.playerEvent.trackLockerId = sourceId;
            }
            musicClientEvent.playerEvent.audioPlayer = audioPlayer;
            musicClientEvent.playerEvent.controller = getController();
            musicClientEvent.playerEvent.isRemote = Boolean.valueOf(isRemote);
            musicClientEvent.playerEvent.playerEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType.STOP;
            musicClientEvent.playerEvent.stopInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.StopInfo();
            musicClientEvent.playerEvent.stopInfo.explicitStop = Boolean.valueOf(explicit);
            musicClientEvent.playerEvent.stopInfo.timePlayedSinceStartMillis = Integer.valueOf((int) (this.mClock.nowAsDate().getTime() - lastUserExplicitPlayTimeMillis));
            musicClientEvent.playerEvent.stopInfo.container = translateContainerDescriptor(containerDescriptor, summaryMusicFile);
            logEvent(musicClientEvent);
        } catch (DataNotFoundException e) {
            StringBuilder sb = new StringBuilder(47);
            sb.append("Couldn't get MusicFile for ");
            sb.append(musicId);
            Log.e("MusicLogger", sb.toString());
        }
    }

    public void logSkipForwardEventAsync(final boolean isRemote, final long musicId, final ContainerDescriptor containerDescriptor, final long curPosition, final long lastUserExplicitPlayTimeMillis, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.9
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logSkipForwardEvent(isRemote, musicId, containerDescriptor, curPosition, lastUserExplicitPlayTimeMillis, audioPlayer);
            }
        });
    }

    protected void logSkipForwardEvent(boolean isRemote, long musicId, ContainerDescriptor containerDescriptor, long curPositionMillis, long lastUserExplicitPlayTimeMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer) {
        try {
            MusicFile summaryMusicFile = this.mMusicFileDatabaseRepository.get().getSummaryMusicFile(musicId);
            MusicClientEvent musicClientEvent = new MusicClientEvent();
            musicClientEvent.playerEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo();
            String trackMetajamId = summaryMusicFile.getTrackMetajamId();
            String sourceId = summaryMusicFile.getSourceId();
            if (!TextUtils.isEmpty(trackMetajamId)) {
                musicClientEvent.playerEvent.trackMetajamId = trackMetajamId;
            }
            if (summaryMusicFile.isSourceTypeLocker() && !TextUtils.isEmpty(sourceId)) {
                musicClientEvent.playerEvent.trackLockerId = sourceId;
            }
            musicClientEvent.playerEvent.audioPlayer = audioPlayer;
            musicClientEvent.playerEvent.controller = getController();
            musicClientEvent.playerEvent.isRemote = Boolean.valueOf(isRemote);
            musicClientEvent.playerEvent.playerEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType.SKIP_FORWARD;
            musicClientEvent.playerEvent.skipForwardInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SkipForwardInfo();
            musicClientEvent.playerEvent.skipForwardInfo.playbackPositionMillis = Integer.valueOf((int) curPositionMillis);
            musicClientEvent.playerEvent.skipForwardInfo.timePlayedSinceStartMillis = Integer.valueOf((int) (this.mClock.nowAsDate().getTime() - lastUserExplicitPlayTimeMillis));
            musicClientEvent.playerEvent.skipForwardInfo.container = translateContainerDescriptor(containerDescriptor, summaryMusicFile);
            logEvent(musicClientEvent);
        } catch (DataNotFoundException e) {
            StringBuilder sb = new StringBuilder(47);
            sb.append("Couldn't get MusicFile for ");
            sb.append(musicId);
            Log.e("MusicLogger", sb.toString());
        }
    }

    public void logSeekEventAsync(final boolean isRemote, final long musicId, final long curPositionMillis, final long seekPositionMillis, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.10
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logSeekEvent(isRemote, musicId, curPositionMillis, seekPositionMillis, audioPlayer);
            }
        });
    }

    protected void logSeekEvent(boolean isRemote, long musicId, long curPositionMillis, long seekPositionMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer) {
        try {
            MusicFile summaryMusicFile = this.mMusicFileDatabaseRepository.get().getSummaryMusicFile(musicId);
            MusicClientEvent musicClientEvent = new MusicClientEvent();
            musicClientEvent.playerEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo();
            String trackMetajamId = summaryMusicFile.getTrackMetajamId();
            String sourceId = summaryMusicFile.getSourceId();
            if (!TextUtils.isEmpty(trackMetajamId)) {
                musicClientEvent.playerEvent.trackMetajamId = trackMetajamId;
            }
            if (summaryMusicFile.isSourceTypeLocker() && !TextUtils.isEmpty(sourceId)) {
                musicClientEvent.playerEvent.trackLockerId = sourceId;
            }
            musicClientEvent.playerEvent.audioPlayer = audioPlayer;
            musicClientEvent.playerEvent.controller = getController();
            musicClientEvent.playerEvent.isRemote = Boolean.valueOf(isRemote);
            musicClientEvent.playerEvent.playerEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType.SEEK;
            musicClientEvent.playerEvent.seekInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.SeekInfo.newBuilder().setPlaybackPositionMillis((int) curPositionMillis).setNewPlaybackPositionMillis((int) seekPositionMillis).build();
            logEvent(musicClientEvent);
        } catch (DataNotFoundException e) {
            StringBuilder sb = new StringBuilder(47);
            sb.append("Couldn't get MusicFile for ");
            sb.append(musicId);
            Log.e("MusicLogger", sb.toString());
        }
    }

    public void logPlaybackErrorAsync(final Store store, final ContentIdentifier id, final boolean isRemote, final long positionMillis, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer, final PlayerError.Type errorCode) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MusicEventLogger.this.logPlaybackError(id, MusicFile.getSummaryMusicFile(store, id.getId()), isRemote, positionMillis, audioPlayer, errorCode);
                } catch (DataNotFoundException e) {
                    String valueOf = String.valueOf(id);
                    String valueOf2 = String.valueOf(e);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 55 + String.valueOf(valueOf2).length());
                    sb.append("logging event for track with id ");
                    sb.append(valueOf);
                    sb.append(" failed with exception ");
                    sb.append(valueOf2);
                    Log.w("MusicLogger", sb.toString());
                }
            }
        });
    }

    protected void logPlaybackError(final ContentIdentifier id, final MusicFile musicFile, final boolean isRemote, final long positionMillis, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer, final PlayerError.Type errorCode) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo fillCommonPlaybackErrorFields = fillCommonPlaybackErrorFields(isRemote, positionMillis, audioPlayer, errorCode);
        if (musicFile != null) {
            String trackMetajamId = musicFile.getTrackMetajamId();
            if (!TextUtils.isEmpty(trackMetajamId)) {
                fillCommonPlaybackErrorFields.trackMetajamId = trackMetajamId;
            }
            String sourceId = musicFile.getSourceId();
            if (musicFile.isSourceTypeLocker() && !TextUtils.isEmpty(sourceId)) {
                fillCommonPlaybackErrorFields.trackLockerId = sourceId;
            }
        }
        if (id != null) {
            fillCommonPlaybackErrorFields.playbackErrorInfo = fillCommonPlaybackErrorFields.playbackErrorInfo.toBuilder().setFailingUrl(id.toUrlString()).build();
        }
        musicClientEvent.playerEvent = fillCommonPlaybackErrorFields;
        logEvent(musicClientEvent);
    }

    public void logPlaybackError(final PlayQueueItem playQueueItem, final boolean isRemote, final long positionMillis, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer, final PlayerError.Type errorCode) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo fillCommonPlaybackErrorFields = fillCommonPlaybackErrorFields(isRemote, positionMillis, audioPlayer, errorCode);
        String trackMetajamId = playQueueItem.getTrackMetajamId();
        if (!TextUtils.isEmpty(trackMetajamId)) {
            fillCommonPlaybackErrorFields.trackMetajamId = trackMetajamId;
        }
        String sourceId = playQueueItem.getSourceId();
        if (playQueueItem.isSourceTypeLocker() && !TextUtils.isEmpty(sourceId)) {
            fillCommonPlaybackErrorFields.trackLockerId = sourceId;
        }
        fillCommonPlaybackErrorFields.playbackErrorInfo = fillCommonPlaybackErrorFields.playbackErrorInfo.toBuilder().setFailingUrl(playQueueItem.getId().toUrlString()).build();
        musicClientEvent.playerEvent = fillCommonPlaybackErrorFields;
        logEvent(musicClientEvent);
    }

    public void logSyncEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.SyncType syncType, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo.FeedSyncInfo[] feedSyncInfoArray) {
        if (feedSyncInfoArray == null) {
            return;
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.syncEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.SyncEventInfo();
        musicClientEvent.syncEventInfo.syncType = syncType;
        musicClientEvent.syncEventInfo.onePushEnabled = true;
        musicClientEvent.syncEventInfo.feedSyncInfo = feedSyncInfoArray;
        logEvent(musicClientEvent);
    }

    public void startNewImpressionSession() {
        this.mBatchedImpressionHelper.newSession();
        this.mInnerjamImpressionsSet.clear();
        this.mInnerjamImpressionsPageSessionId = Store.generateClientId();
    }

    public boolean hasStartedImpressionSession() {
        return !TextUtils.isEmpty(this.mInnerjamImpressionsPageSessionId);
    }

    public void logCardImpressionAsync(final Document doc) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.13
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logCardImpression(doc);
            }
        });
    }

    void logCardImpression(Document doc) {
        if (doc == null) {
            Log.wtf("MusicLogger", "null document", new Exception());
        } else if (Gservices.getBoolean(this.mContext.getContentResolver(), "music_enable_impression_logging", true)) {
            this.mBatchedImpressionHelper.insertDocument(doc);
        }
    }

    public void logInnerjamCardImpressionAsync(final InnerjamDocument innerjamDocument) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.14
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logInnerjamCardImpression(innerjamDocument);
            }
        });
    }

    void logInnerjamCardImpression(InnerjamDocument innerjamDocument) {
        if (innerjamDocument == null) {
            Log.wtf("MusicLogger", "null innerjam document", new Exception());
        } else if (!hasStartedImpressionSession()) {
            Log.wtf("MusicLogger", "Attempt to log an innerjam event outside of an impression session");
        } else {
            logInnerjamImpression(innerjamDocument.getLogToken());
            if (innerjamDocument.getModuleHeader() != null && !TextUtils.isEmpty(innerjamDocument.getModuleHeader().getLogToken())) {
                logInnerjamImpression(innerjamDocument.getModuleHeader().getLogToken());
            }
            logCardImpression(innerjamDocument.getDocument());
        }
    }

    public void logInnerjamImpressionAsync(final String logToken) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.15
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logInnerjamImpression(logToken);
            }
        });
    }

    public void logInnerjamImpression(String logToken) {
        if (TextUtils.isEmpty(logToken)) {
            Log.i("MusicLogger", "null innerjam log token");
        } else if (this.mInnerjamImpressionsSet.contains(logToken)) {
        } else {
            if (!hasStartedImpressionSession()) {
                Log.wtf("MusicLogger", "Attempt to log an innerjam event outside of an impression session");
                return;
            }
            MusicClientEvent musicClientEvent = new MusicClientEvent();
            musicClientEvent.innerjamEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo();
            musicClientEvent.innerjamEventInfo.innerjamEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType.INNERJAM_IMPRESSION;
            musicClientEvent.innerjamEventInfo.logToken = logToken;
            musicClientEvent.innerjamEventInfo.innerjamPageSessionId = this.mInnerjamImpressionsPageSessionId;
            musicClientEvent.innerjamEventInfo.distilledContextToken = new DistilledContextTokenProvider(this.mContext).getDistilledContext();
            logEvent(musicClientEvent);
            this.mInnerjamImpressionsSet.add(logToken);
        }
    }

    public void logInnerjamCardClickedAsync(final InnerjamDocument innerjamDocument) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.16
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logInnerjamCardClicked(innerjamDocument);
            }
        });
    }

    void logInnerjamCardClicked(InnerjamDocument innerjamDocument) {
        if (innerjamDocument == null) {
            Log.wtf("MusicLogger", "null innerjam document", new Exception());
        } else {
            logInnerjamClick(innerjamDocument.getLogToken());
        }
    }

    public void logInnerjamClickAsync(final String logToken) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.17
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logInnerjamClick(logToken);
            }
        });
    }

    void logInnerjamClick(String logToken) {
        if (TextUtils.isEmpty(logToken)) {
            Log.i("MusicLogger", "null innerjam log token");
        } else if (!hasStartedImpressionSession()) {
            Log.wtf("MusicLogger", "Attempt to log an innerjam event outside of an impression session");
        } else {
            MusicClientEvent musicClientEvent = new MusicClientEvent();
            musicClientEvent.innerjamEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo();
            musicClientEvent.innerjamEventInfo.innerjamEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamEventInfo.InnerjamEventType.INNERJAM_CLICK;
            musicClientEvent.innerjamEventInfo.logToken = logToken;
            musicClientEvent.innerjamEventInfo.innerjamPageSessionId = this.mInnerjamImpressionsPageSessionId;
            musicClientEvent.innerjamEventInfo.distilledContextToken = new DistilledContextTokenProvider(this.mContext).getDistilledContext();
            logEvent(musicClientEvent);
        }
    }

    public void logInnerjamDismissAsync(final String logToken) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.18
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logInnerjamClick(logToken);
            }
        });
    }

    void logCardsImpressions(Collection<Document> docs, boolean continuous) {
        ArrayList arrayList = new ArrayList(docs.size());
        for (Document document : docs) {
            PlayMusicLogClient.PlaylogMusicClientExtension.Card convertDocumentToCard = convertDocumentToCard(document);
            if (convertDocumentToCard != null) {
                arrayList.add(convertDocumentToCard);
            } else if (DEBUG) {
                String valueOf = String.valueOf(document);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
                sb.append("Couldn't convert doc to impression: ");
                sb.append(valueOf);
                Log.w("MusicLogger", sb.toString());
            }
        }
        PlayMusicLogClient.PlaylogMusicClientExtension.Card[] cardArr = new PlayMusicLogClient.PlaylogMusicClientExtension.Card[arrayList.size()];
        arrayList.toArray(cardArr);
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.CARDS_IMPRESSION;
        musicClientEvent.navigationEvent.cardsImpressionInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.CardsImpressionInfo();
        musicClientEvent.navigationEvent.cardsImpressionInfo.card = cardArr;
        musicClientEvent.navigationEvent.cardsImpressionInfo.continuous = Boolean.valueOf(continuous);
        logEvent(musicClientEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void logCardsImpressionsAsync(final Collection<Document> docs, final boolean continuous) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.19
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logCardsImpressions(docs, continuous);
            }
        });
    }

    public void logTutorialCardImpression(String collectionId, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section section) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        PlayMusicLogClient.PlaylogMusicClientExtension.Card card = new PlayMusicLogClient.PlaylogMusicClientExtension.Card();
        card.section = section;
        card.collection = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection.newBuilder().setCollectionType(collectionId).build();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.CARDS_IMPRESSION;
        musicClientEvent.navigationEvent.cardsImpressionInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.CardsImpressionInfo();
        musicClientEvent.navigationEvent.cardsImpressionInfo.card = new PlayMusicLogClient.PlaylogMusicClientExtension.Card[]{card};
        logEvent(musicClientEvent);
    }

    public void logTutorialCardClick(String collectionId, int tutorialCardOptionClicked, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section section) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        PlayMusicLogClient.PlaylogMusicClientExtension.Card card = new PlayMusicLogClient.PlaylogMusicClientExtension.Card();
        card.section = section;
        card.collection = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection.newBuilder().setCollectionType(collectionId).build();
        card.position = Integer.valueOf(tutorialCardOptionClicked);
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.CARD_CLICKED;
        musicClientEvent.navigationEvent.cardClickedInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.CardClickedInfo();
        musicClientEvent.navigationEvent.cardClickedInfo.card = card;
        logEvent(musicClientEvent);
    }

    public void logUpsellClick(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo.UpsellAction upsellAction, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.UPSELL_CLICKED;
        musicClientEvent.navigationEvent.upsellClickedInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo.newBuilder().setUpsellAction(upsellAction).setSignupFlowEntryPoint(signupFlowEntryPoint).build();
        logEvent(musicClientEvent);
    }

    public void logSoundSearchStart() {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.SOUND_SEARCH;
        logEvent(musicClientEvent);
    }

    public void logSoundSearchResult(Uri result) {
        if (result == null) {
            return;
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.SOUND_SEARCH;
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.newBuilder();
        SoundSearchContract.SoundSearchResultStatus valueOf = SoundSearchContract.SoundSearchResultStatus.valueOf(result.getQueryParameter("resultStatus"));
        if (valueOf != SoundSearchContract.SoundSearchResultStatus.EMPTY) {
            newBuilder.setOutcome(translateNonEmptySoundSearchResult(valueOf));
        }
        musicClientEvent.navigationEvent.soundSearchInfo = newBuilder.build();
        logEvent(musicClientEvent);
    }

    private static MusicClientEvent newNavigationSearchEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType type) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.SEARCH;
        musicClientEvent.navigationEvent.searchInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo();
        musicClientEvent.navigationEvent.searchInfo.searchEventType = type;
        return musicClientEvent;
    }

    public void logSearchSuggestionClicked(String query, String suggestion, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource suggestionSource, int suggestionPosition, int resultCount) {
        MusicClientEvent newNavigationSearchEvent = newNavigationSearchEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType.SEARCH_SUGGESTION_CLICKED);
        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo searchInfo = newNavigationSearchEvent.navigationEvent.searchInfo;
        searchInfo.searchResultCount = Integer.valueOf(resultCount);
        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo suggestionInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo();
        searchInfo.suggestionClickedInfo = suggestionInfo;
        suggestionInfo.originalQuery = query;
        suggestionInfo.suggestionCategory = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory.QUERY_SUGGESTION;
        suggestionInfo.suggestedQuery = suggestion;
        suggestionInfo.suggestionSource = suggestionSource;
        suggestionInfo.suggestionPos = Integer.valueOf(suggestionPosition);
        logEvent(newNavigationSearchEvent);
    }

    public void logEntitySuggestClick(String query, String suggestion, int suggestionPosition, int searchType, String metajamId, String stationSeedId, int stationSeedType) {
        logEntitySuggestAction(query, suggestion, suggestionPosition, searchType, metajamId, stationSeedId, stationSeedType, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction.DIRECT_CLICK);
    }

    public void logEntitySuggestPlay(String query, String suggestion, int suggestionPosition, int searchType, String metajamId, String stationSeedId, int stationSeedType) {
        logEntitySuggestAction(query, suggestion, suggestionPosition, searchType, metajamId, stationSeedId, stationSeedType, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction.PLAY);
    }

    private void logEntitySuggestAction(String query, String suggestion, int suggestionPosition, int searchType, String metajamId, String stationSeedId, int stationSeedType, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.EntitySuggestionAction action) {
        MusicClientEvent newNavigationSearchEvent = newNavigationSearchEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType.SEARCH_SUGGESTION_CLICKED);
        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo searchInfo = newNavigationSearchEvent.navigationEvent.searchInfo;
        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo suggestionInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo();
        searchInfo.suggestionClickedInfo = suggestionInfo;
        suggestionInfo.originalQuery = query;
        suggestionInfo.suggestedQuery = suggestion;
        suggestionInfo.suggestionPos = Integer.valueOf(suggestionPosition);
        suggestionInfo.suggestionCategory = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionCategory.ENTITY_SUGGESTION;
        suggestionInfo.entitySuggestionAction = action;
        suggestionInfo.suggestionSource = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource.POPULAR_FROM_SERVER;
        suggestionInfo.clickedCard = new PlayMusicLogClient.PlaylogMusicClientExtension.Card();
        suggestionInfo.clickedCard.section = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section.SEARCH;
        PlayMusicLogClient.PlaylogMusicClientExtension.Container container = new PlayMusicLogClient.PlaylogMusicClientExtension.Container();
        suggestionInfo.clickedCard.container = container;
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId.newBuilder();
        if (searchType == 1) {
            container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.TRACK;
            if (metajamId != null) {
                newBuilder.setTrackId(metajamId);
            }
        } else if (searchType == 2) {
            container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.ARTIST;
            if (metajamId != null) {
                newBuilder.setArtistId(metajamId);
            }
        } else if (searchType == 3) {
            container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.ALBUM;
            if (metajamId != null) {
                newBuilder.setAlbumId(metajamId);
            }
        } else if (searchType == 6) {
            container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.RADIO;
            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RadioSeed.Builder newBuilder2 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RadioSeed.newBuilder();
            if (stationSeedId != null) {
                newBuilder2.setCuratedStationId(stationSeedId);
            }
            newBuilder.setRadioSeed(newBuilder2.setSeedType(stationSeedType));
        } else if (searchType == 7) {
            container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.SITUATION;
            if (metajamId != null) {
                newBuilder.setSituationId(metajamId);
            }
        } else if (searchType == 9) {
            container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PODCAST_SERIES;
            if (metajamId != null) {
                newBuilder.setPodcastSeriesId(metajamId);
            }
        } else {
            container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.UNKNOWN_CONTAINER_TYPE;
        }
        container.containerId = newBuilder.build();
        logEvent(newNavigationSearchEvent);
    }

    public void logSearchExplicitQuery(String query, int resultCount) {
        MusicClientEvent newNavigationSearchEvent = newNavigationSearchEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType.EXPLICIT_SEARCH_QUERY);
        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo searchInfo = newNavigationSearchEvent.navigationEvent.searchInfo;
        searchInfo.searchResultCount = Integer.valueOf(resultCount);
        searchInfo.explicitSearchQueryInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.ExplicitSearchQueryInfo.newBuilder().setExplicitSearchQuery(query).build();
        logEvent(newNavigationSearchEvent);
    }

    public void logSearchOpened() {
        logEvent(newNavigationSearchEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType.SEARCH_BAR_SELECTED));
    }

    public void logSearchTopChartsIcingReferral() {
        logEvent(newNavigationSearchEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SearchEventType.TOP_CHARTS_ICING_REFERRAL));
    }

    public void logTrackDownloadFirstBufferReceived(ContentIdentifier id, String remoteId, TrackOwner owner, String url, int priority, long seekMillis, long latencyMillis, int networkType, int networkSubtype) {
        if (DEBUG) {
            Log.d("MusicLogger", "logTrackDownloadFirstBufferReceived");
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder();
        setTrackDownloadCommonFields(id, remoteId, owner, newBuilder);
        setDownloadCommonFields(priority, networkType, networkSubtype, newBuilder);
        musicClientEvent.downloadEventGws = newBuilder.setDownloadEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadEventType.FIRST_BUFFER_RECEIVED).setDownloadSeekMillis(seekMillis).setFirstByteLatencyMillis(latencyMillis).setFinalHttpUrl(url).build();
        logEvent(musicClientEvent);
    }

    public void logTrackDownloadHttpResponse(String remoteId, int responseCode) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.downloadEventGws = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder().setDownloadEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadEventType.HTTP_RESPONSE).setDownloadContentType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadContentType.TRACK).setTrackRemoteId(remoteId).setHttpResponseCode(responseCode).build();
        logEvent(musicClientEvent);
    }

    public void logTrackDownloadFinalStreamingUrl(String remoteId, String initialUrl, String url, String rangeHeaderValue) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder finalHttpUrl = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder().setDownloadContentType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadContentType.TRACK).setDownloadEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadEventType.HTTP_REQUEST).setTrackRemoteId(remoteId).setInitialHttpUrl(initialUrl).setFinalHttpUrl(url);
        if (rangeHeaderValue != null) {
            finalHttpUrl.setHttpRangeHeaderValue(rangeHeaderValue);
        }
        musicClientEvent.downloadEventGws = finalHttpUrl.build();
        logEvent(musicClientEvent);
    }

    public void logCompletedTrackDownload(ContentIdentifier id, String remoteId, TrackOwner owner, String url, long size, long completeLatencyMillis, long firstByteLatencyMillis, int priority, int networkType, int networkSubtype, int downloadAttempts, int waitTime, int[] packetLatencyCounts) {
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadPacketLatencyInfo createPacketLatencyInfo;
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder();
        setTrackDownloadCommonFields(id, remoteId, owner, newBuilder);
        setDownloadCommonFields(priority, networkType, networkSubtype, newBuilder);
        newBuilder.setFirstByteLatencyMillis(firstByteLatencyMillis).setFinalHttpUrl(url);
        if (Feature.get().isDownloadLatencyLoggingEnabled() && (createPacketLatencyInfo = createPacketLatencyInfo(packetLatencyCounts)) != null) {
            newBuilder.setDownloadPacketLatencyInfo(createPacketLatencyInfo);
        }
        logCompletedDownload(size, completeLatencyMillis, downloadAttempts, waitTime, newBuilder);
    }

    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadPacketLatencyInfo createPacketLatencyInfo(int[] counts) {
        if (counts.length != 16) {
            Log.w("MusicLogger", "Incorrect number of download packet latency buckets.");
            return null;
        }
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadPacketLatencyInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadPacketLatencyInfo.newBuilder();
        if (counts[0] != 0) {
            newBuilder.setPacketCount0To1Millis(counts[0]);
        }
        if (counts[1] != 0) {
            newBuilder.setPacketCount2To3Millis(counts[1]);
        }
        if (counts[2] != 0) {
            newBuilder.setPacketCount4To7Millis(counts[2]);
        }
        if (counts[3] != 0) {
            newBuilder.setPacketCount8To15Millis(counts[3]);
        }
        if (counts[4] != 0) {
            newBuilder.setPacketCount16To31Millis(counts[4]);
        }
        if (counts[5] != 0) {
            newBuilder.setPacketCount32To63Millis(counts[5]);
        }
        if (counts[6] != 0) {
            newBuilder.setPacketCount64To127Millis(counts[6]);
        }
        if (counts[7] != 0) {
            newBuilder.setPacketCount128To255Millis(counts[7]);
        }
        if (counts[8] != 0) {
            newBuilder.setPacketCount256To511Millis(counts[8]);
        }
        if (counts[9] != 0) {
            newBuilder.setPacketCount512To1023Millis(counts[9]);
        }
        if (counts[10] != 0) {
            newBuilder.setPacketCount1024To2047Millis(counts[10]);
        }
        if (counts[11] != 0) {
            newBuilder.setPacketCount2048To4095Millis(counts[11]);
        }
        if (counts[12] != 0) {
            newBuilder.setPacketCount4096To8191Millis(counts[12]);
        }
        if (counts[13] != 0) {
            newBuilder.setPacketCount8192To16383Millis(counts[13]);
        }
        if (counts[14] != 0) {
            newBuilder.setPacketCount16384To32767Millis(counts[14]);
        }
        if (counts[15] != 0) {
            newBuilder.setPacketCount32768ToInfMillis(counts[15]);
        }
        return newBuilder.build();
    }

    public void logCompletedArtDownload(String url, long size, long completeLatencyMillis, int priority, int networkType, int networkSubtype, int downloadAttempts, int waitTime) {
        if (this.mArtDownloadLogCounter != 0) {
            return;
        }
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder();
        setArtDownloadCommonFields(url, newBuilder);
        setDownloadCommonFields(priority, networkType, networkSubtype, newBuilder);
        logCompletedDownload(size, completeLatencyMillis, downloadAttempts, waitTime, newBuilder);
    }

    private void logCompletedDownload(long size, long completeLatencyMillis, int downloadAttempts, int waitTime, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder downloadEventInfo) {
        downloadEventInfo.setDownloadEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadEventType.DOWNLOAD_FINISHED).setDownloadSizeBytes(size).setCompleteDownloadLatencyMillis(completeLatencyMillis);
        if (Feature.get().isDownloadLatencyLoggingEnabled()) {
            downloadEventInfo.setNumAttempts(downloadAttempts).setTotalWaitBeforeRetryingLatencyMillis(waitTime);
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.downloadEventGws = downloadEventInfo.build();
        logEvent(musicClientEvent);
    }

    public void logTrackDownloadIOException(ContentIdentifier id, String remoteId, TrackOwner owner, int priority, long seekMillis, int networkType, int networkSubtype) {
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder();
        setTrackDownloadCommonFields(id, remoteId, owner, newBuilder);
        setDownloadCommonFields(priority, networkType, networkSubtype, newBuilder);
        newBuilder.setDownloadSeekMillis(seekMillis);
        logDownloadIOException(newBuilder);
    }

    public void logArtDownloadIOException(String url, int priority, int networkType, int networkSubtype) {
        if (this.mArtDownloadLogCounter != 0) {
            return;
        }
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder();
        setArtDownloadCommonFields(url, newBuilder);
        setDownloadCommonFields(priority, networkType, networkSubtype, newBuilder);
        logDownloadIOException(newBuilder);
    }

    private void logDownloadIOException(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder downloadEventInfo) {
        downloadEventInfo.setDownloadEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadEventType.IO_EXCEPTION);
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.downloadEventGws = downloadEventInfo.build();
        logEvent(musicClientEvent);
    }

    public void logTrackDownloadServiceUnavailable(ContentIdentifier id, String remoteId, TrackOwner owner, int priority, long seekMillis, int networkType, int networkSubtype) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder();
        setTrackDownloadCommonFields(id, remoteId, owner, newBuilder);
        setDownloadCommonFields(priority, networkType, networkSubtype, newBuilder);
        musicClientEvent.downloadEventGws = newBuilder.setDownloadEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadEventType.SERVICE_UNAVAILABLE).setDownloadSeekMillis(seekMillis).build();
        logEvent(musicClientEvent);
    }

    public void logTrackDownloadHttpError(ContentIdentifier id, String remoteId, TrackOwner owner, int priority, long seekMillis, int httpError, int networkType, int networkSubtype, String httpUrl) {
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder();
        setTrackDownloadCommonFields(id, remoteId, owner, newBuilder);
        setDownloadCommonFields(priority, networkType, networkSubtype, newBuilder);
        newBuilder.setDownloadSeekMillis(seekMillis).setFinalHttpUrl(httpUrl);
        logDownloadHttpError(httpError, newBuilder);
    }

    public void logArtDownloadHttpError(String url, int priority, int httpError, int networkType, int networkSubtype) {
        if (this.mArtDownloadLogCounter != 0) {
            return;
        }
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder();
        setArtDownloadCommonFields(url, newBuilder);
        setDownloadCommonFields(priority, networkType, networkSubtype, newBuilder);
        logDownloadHttpError(httpError, newBuilder);
    }

    public void logDownloadHttpError(int httpError, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder downloadEventInfo) {
        downloadEventInfo.setDownloadEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadEventType.HTTP_ERROR).setHttpResponseCode(httpError);
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.downloadEventGws = downloadEventInfo.build();
        logEvent(musicClientEvent);
    }

    public void logArtDownload(String url) {
        this.mArtDownloadLogCounter = (this.mArtDownloadLogCounter + 1) % 10;
        if (this.mArtDownloadLogCounter != 0) {
            return;
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder downloadEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.newBuilder().setDownloadEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadEventType.HTTP_REQUEST);
        setArtDownloadCommonFields(url, downloadEventType);
        musicClientEvent.downloadEventGws = downloadEventType.build();
        logEvent(musicClientEvent);
    }

    public void logMusicAppLink(String url, Intent intent) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.APP_STARTED;
        musicClientEvent.navigationEvent.appStartedInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AppStartedInfo();
        musicClientEvent.navigationEvent.appStartedInfo.url = url;
        if (intent != null && !StringUtils.isBlank(intent.getAction())) {
            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.newBuilder();
            String action = intent.getAction();
            if (action != null) {
                newBuilder.setAction(action);
            }
            musicClientEvent.navigationEvent.appStartedInfo.intent = newBuilder.build();
        }
        if (AppInviteReferral.hasReferral(intent)) {
            musicClientEvent.navigationEvent.appStartedInfo.durableDeepLinkInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.DurableDeepLinkInfo.newBuilder().setInvitationId(AppInviteReferral.getInvitationId(intent)).setOpenedFromAppStore(AppInviteReferral.isOpenedFromPlayStore(intent)).build();
        }
        logEvent(musicClientEvent);
        GoogleTagManagerClient googleTagManagerClient = this.mGTMClient;
        if (googleTagManagerClient != null) {
            googleTagManagerClient.logEvent("gtm_app_started_info", "url", url);
        }
    }

    public void logUIStarted() {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.APP_STARTED;
        boolean z = this.mMusicPreferences.getDayOneEndTimeMillis() == 0;
        musicClientEvent.navigationEvent.appStartedInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AppStartedInfo();
        musicClientEvent.navigationEvent.appStartedInfo.firstAppStart = Boolean.valueOf(z);
        logEvent(musicClientEvent);
    }

    public void logSubscriptionCancellationReason(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason reason, String otherReason) {
        if (reason != com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.OTHER && !TextUtils.isEmpty(otherReason)) {
            int number = reason.getNumber();
            StringBuilder sb = new StringBuilder(63);
            sb.append("Free text entry is not allowed for selected reason: ");
            sb.append(number);
            Log.e("MusicLogger", sb.toString());
            return;
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.signupEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo();
        musicClientEvent.signupEvent.signupEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType.SUBSCRIPTION_CANCELLATION;
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.newBuilder();
        if (reason != null) {
            newBuilder.setCancellationReason(reason);
        }
        if (otherReason != null) {
            newBuilder.setOtherReasonForCancellation(otherReason);
        }
        musicClientEvent.signupEvent.subscriptionCancellationInfo = newBuilder.build();
        logEvent(musicClientEvent);
    }

    public void logSignupStep(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep signupStep, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint entryPoint) {
        String str;
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.signupEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo();
        musicClientEvent.signupEvent.signupEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType.DEVICE_SIGNUP_PAGE_VIEW;
        musicClientEvent.signupEvent.deviceSignupPageViewInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo();
        musicClientEvent.signupEvent.deviceSignupPageViewInfo.deviceSignupStep = signupStep;
        musicClientEvent.signupEvent.deviceSignupPageViewInfo.signupFlowEntryPoint = entryPoint;
        if (this.mMusicPreferences.isNautilusEnabled()) {
            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.Builder currentOfferType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.newBuilder().setCurrentOfferType(getOfferType());
            currentOfferType.setDaysUntilExpiration((int) TimeUnit.MILLISECONDS.toDays(ConfigUtils.getNautilusExpirationTimeInMillisec() - this.mClock.nowAsDate().getTime()));
            musicClientEvent.signupEvent.currentOfferInfo = currentOfferType.build();
        }
        logEvent(musicClientEvent);
        if (this.mGTMClient != null) {
            int i = AnonymousClass28.$SwitchMap$com$google$wireless$android$skyjam$proto$log$client$PlayMusicLogClient$PlaylogMusicClientExtension$SignupEventInfo$DeviceSignupPageViewInfo$DeviceSignupStep[signupStep.ordinal()];
            if (i == 1) {
                str = "gtm_signup_event_info:SUBSCRIPTION_SIGNUP_STARTED";
            } else if (i == 2) {
                str = "gtm_signup_event_info:SUBSCRIPTION_SIGNUP_COMPLETED";
            } else if (i == 3) {
                str = "gtm_signup_event_info:WS_WARM_WELCOME";
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                this.mGTMClient.logEvent(str, new Object[0]);
            }
        }
    }

    private com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.CurrentOfferType getOfferType() {
        if (this.mMusicPreferences.isNautilusEnabled()) {
            if (this.mMusicPreferences.isFOPlessNautilusUser()) {
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.CurrentOfferType.FOPLESS;
            }
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.CurrentOfferType.FOPPED;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.CurrentOfferInfo.CurrentOfferType.NONE;
    }

    public void logSignupWithOfferTemplate(SignupOfferTemplateJson offerTemplate, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint entryPoint) {
        if (offerTemplate == null || !offerTemplate.isValid()) {
            return;
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.signupEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo();
        musicClientEvent.signupEvent.signupEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType.DEVICE_SIGNUP_PAGE_VIEW;
        musicClientEvent.signupEvent.deviceSignupPageViewInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo();
        musicClientEvent.signupEvent.deviceSignupPageViewInfo.deviceSignupStep = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SIGNUP_OFFER_TEMPLATE_SHOWN;
        musicClientEvent.signupEvent.deviceSignupPageViewInfo.signupFlowEntryPoint = entryPoint;
        musicClientEvent.signupEvent.deviceSignupPageViewInfo.signupOfferTemplateInfo = translateOfferTemplate(offerTemplate);
        logEvent(musicClientEvent);
        GoogleTagManagerClient googleTagManagerClient = this.mGTMClient;
        if (googleTagManagerClient != null) {
            googleTagManagerClient.logEvent("gtm_signup_event_info:SUBSCRIPTION_SIGNUP_PAGE", new Object[0]);
        }
    }

    public void logOfferTemplateLinkClicked(SignupLinkDetailsTemplateJson linkDetailsTemplate) {
        if (linkDetailsTemplate == null || !linkDetailsTemplate.isValid()) {
            return;
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.signupEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo();
        musicClientEvent.signupEvent.signupEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SignupEventType.DEVICE_SIGNUP_PAGE_VIEW;
        musicClientEvent.signupEvent.deviceSignupPageViewInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo();
        musicClientEvent.signupEvent.deviceSignupPageViewInfo.deviceSignupStep = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SIGNUP_OFFER_LINK_CLICKED;
        musicClientEvent.signupEvent.deviceSignupPageViewInfo.signupOfferLinkInfo = translateLinkDetails(linkDetailsTemplate);
        logEvent(musicClientEvent);
    }

    public void logNewUserQuizCompleted() {
        GoogleTagManagerClient googleTagManagerClient = this.mGTMClient;
        if (googleTagManagerClient != null) {
            googleTagManagerClient.logEvent("gtm_signup_event_info:USER_QUIZ_COMPLETED", new Object[0]);
        }
    }

    public void logSubscriptionDeclined() {
        GoogleTagManagerClient googleTagManagerClient = this.mGTMClient;
        if (googleTagManagerClient != null) {
            googleTagManagerClient.logEvent("gtm_signup_event_info:SUBSCRIPTION_SIGNUP_DECLINE", new Object[0]);
        }
    }

    public void logCancelButtonClicked() {
        GoogleTagManagerClient googleTagManagerClient = this.mGTMClient;
        if (googleTagManagerClient != null) {
            googleTagManagerClient.logEvent("gtm_signup_event_info:SUBSCRIPTION_CANCEL", new Object[0]);
        }
    }

    public void logSongRatingAsync(final int rating, final ContainerDescriptor containerDescriptor, final long musicId, final boolean isRemote, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.20
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logSongRating(rating, containerDescriptor, musicId, isRemote, audioPlayer);
            }
        });
    }

    public void logSongRating(int rating, ContainerDescriptor containerDescriptor, long musicId, boolean isRemote, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer) {
        try {
            MusicFile summaryMusicFile = this.mMusicFileDatabaseRepository.get().getSummaryMusicFile(musicId);
            MusicClientEvent musicClientEvent = new MusicClientEvent();
            musicClientEvent.playerEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo();
            musicClientEvent.playerEvent.playerEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType.RATING;
            musicClientEvent.playerEvent.ratingInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo();
            musicClientEvent.playerEvent.ratingInfo.rating = translateRating(rating);
            musicClientEvent.playerEvent.ratingInfo.container = translateContainerDescriptor(containerDescriptor, summaryMusicFile);
            String trackMetajamId = summaryMusicFile.getTrackMetajamId();
            String sourceId = summaryMusicFile.getSourceId();
            if (!TextUtils.isEmpty(trackMetajamId)) {
                musicClientEvent.playerEvent.trackMetajamId = trackMetajamId;
            }
            if (summaryMusicFile.isSourceTypeLocker() && !TextUtils.isEmpty(sourceId)) {
                musicClientEvent.playerEvent.trackLockerId = sourceId;
            }
            musicClientEvent.playerEvent.isRemote = Boolean.valueOf(isRemote);
            musicClientEvent.playerEvent.audioPlayer = audioPlayer;
            musicClientEvent.playerEvent.controller = getController();
            logEvent(musicClientEvent);
        } catch (DataNotFoundException e) {
            if (DEBUG) {
                StringBuilder sb = new StringBuilder(82);
                sb.append("Unable to get MusicFile to log rating=");
                sb.append(rating);
                sb.append(" for musicId=");
                sb.append(musicId);
                Log.w("MusicLogger", sb.toString());
            }
        }
    }

    public void logRefreshRadioAsync(final ContainerDescriptor containerDescriptor) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.21
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logRefreshRadio(containerDescriptor);
            }
        });
    }

    protected void logRefreshRadio(ContainerDescriptor containerDescriptor) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.queueEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo();
        musicClientEvent.queueEventInfo.queueEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType.STATION_REFRESHED;
        musicClientEvent.queueEventInfo.stationRefreshedInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.StationRefreshedInfo();
        musicClientEvent.queueEventInfo.stationRefreshedInfo.container = translateContainerDescriptor(containerDescriptor, null);
        logEvent(musicClientEvent);
    }

    public void logRemoveFromQueue(long musicId, ContainerDescriptor containerDescriptor) {
        try {
            MusicFile summaryMusicFile = this.mMusicFileDatabaseRepository.get().getSummaryMusicFile(musicId);
            MusicClientEvent musicClientEvent = new MusicClientEvent();
            musicClientEvent.queueEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo();
            musicClientEvent.queueEventInfo.queueEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.QueueEventType.SINGLE_TRACK_REMOVED;
            musicClientEvent.queueEventInfo.singleTrackRemovedInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.QueueEventInfo.SingleTrackRemovedInfo();
            musicClientEvent.queueEventInfo.singleTrackRemovedInfo.container = translateContainerDescriptor(containerDescriptor, summaryMusicFile);
            if (summaryMusicFile != null) {
                musicClientEvent.queueEventInfo.singleTrackRemovedInfo.removedTrackId = summaryMusicFile.getTrackMetajamId();
            }
            logEvent(musicClientEvent);
        } catch (DataNotFoundException e) {
            StringBuilder sb = new StringBuilder(47);
            sb.append("Couldn't get MusicFile for ");
            sb.append(musicId);
            Log.e("MusicLogger", sb.toString());
        }
    }

    public void logYouTubeVideoViewed(final String videoId) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.YOUTUBE_VIDEO_WATCHED;
        musicClientEvent.navigationEvent.youtubeVideoWatchedInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.YouTubeVideoWatchedInfo.newBuilder().setVideoId(videoId).build();
        logEvent(musicClientEvent);
    }

    public void logNavBarOpened() {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.OPENED_LEFT_NAVBAR;
        logEvent(musicClientEvent);
    }

    public void logNavBarItemClicked(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Section section) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.NAVBAR_ITEM_CLICKED;
        musicClientEvent.navigationEvent.navbarItemClickedInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavbarItemClickedInfo.newBuilder().setSection(section).build();
        logEvent(musicClientEvent);
    }

    protected void logAudioAdEvent(long responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult, Optional<AdError.AdErrorCode> errorCode, boolean isCompanionAdsShown, long totalAdLengthMillis) {
        PlayMusicLogClient.PlaylogMusicClientExtension.AdEventInfo adEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AdEventInfo();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo.Builder totalAdLengthMillis2 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioAdEventInfo.newBuilder().setUnitPlatform(getUnitPlatform()).setResponseLatencyMillis(responseLatencyMillis).setRenderResult(renderResult).setNetworkType(translateNetworkType(getNetworkType())).setCompanionAdShown(isCompanionAdsShown).setTotalAdLengthMillis(totalAdLengthMillis);
        if (errorCode.isPresent()) {
            totalAdLengthMillis2.setErrorCode(translateAdErrorCode(errorCode.get()));
        }
        adEventInfo.setAudioAdEventInfo(totalAdLengthMillis2.build());
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.adEvent = adEventInfo;
        logEvent(musicClientEvent);
    }

    public void logAudioAdEventLoadedAsync(long responseLatencyMillis, boolean isCompanionAdsShown, long totalAdLengthMillis) {
        logAudioAdEventAsync(responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.LOADED, null, isCompanionAdsShown, totalAdLengthMillis);
    }

    public void logAudioAdEventFailToLoadAsync(long responseLatencyMillis, AdError.AdErrorCode errorCode) {
        logAudioAdEventAsync(responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.FAIL_TO_LOAD, errorCode, false, 0L);
    }

    public void logAudioAdEventPlayedAsync(long responseLatencyMillis, boolean isCompanionAdsShown, long totalAdLengthMillis) {
        logAudioAdEventAsync(responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.PLAYED, null, isCompanionAdsShown, totalAdLengthMillis);
    }

    public void logAudioAdEventTimeoutAsync(long responseLatencyMillis) {
        logAudioAdEventAsync(responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.LOAD_TIMEOUT, null, false, 0L);
    }

    private void logAudioAdEventAsync(final long responseLatencyMillis, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult, final AdError.AdErrorCode errorCode, final boolean isCompanionAdsShown, final long totalAdLengthMillis) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.22
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logAudioAdEvent(responseLatencyMillis, renderResult, Optional.fromNullable(errorCode), isCompanionAdsShown, totalAdLengthMillis);
            }
        });
    }

    public void logAudioAdSessionLatencyAsync(final PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AudioAdSessionLatency latencyInfo) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.23
            @Override // java.lang.Runnable
            public void run() {
                MusicClientEvent musicClientEvent = new MusicClientEvent();
                musicClientEvent.latencyEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo();
                musicClientEvent.latencyEventInfo.latencyEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType.AUDIO_AD_SESSION;
                musicClientEvent.latencyEventInfo.audioAdSessionLatency = latencyInfo;
                MusicEventLogger.this.logEvent(musicClientEvent);
            }
        });
    }

    protected void logVideoAdEvent(String size, long responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult, Optional<AdError.AdErrorCode> errorCode) {
        PlayMusicLogClient.PlaylogMusicClientExtension.AdEventInfo adEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AdEventInfo();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.Builder networkType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.newBuilder().setSize(translateVideoAdSize(size)).setUnitPlatform(getUnitPlatform()).setResponseLatencyMillis(responseLatencyMillis).setRenderResult(renderResult).setNetworkType(translateNetworkType(getNetworkType()));
        if (errorCode.isPresent()) {
            networkType.setErrorCode(translateAdErrorCode(errorCode.get()));
        }
        adEventInfo.setVideoAdEventInfo(networkType.build());
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.adEvent = adEventInfo;
        logEvent(musicClientEvent);
    }

    public void logVideoAdEventLoadedAsync(final String adSize, final long responseLatencyMillis) {
        logVideoAdEventAsync(adSize, responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.LOADED, null);
    }

    public void logVideoAdEventFailToLoadAsync(final String adSize, final long responseLatencyMillis, final AdError.AdErrorCode errorCode) {
        logVideoAdEventAsync(adSize, responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.FAIL_TO_LOAD, errorCode);
    }

    public void logVideoAdEventTimeoutAsync(final String adSize, final long responseLatencyMillis) {
        logVideoAdEventAsync(adSize, responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.LOAD_TIMEOUT, null);
    }

    private void logVideoAdEventAsync(final String adSize, final long responseLatencyMillis, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult, final AdError.AdErrorCode errorCode) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.24
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logVideoAdEvent(adSize, responseLatencyMillis, renderResult, Optional.fromNullable(errorCode));
            }
        });
    }

    protected void logDisplayAdEvent(AdSize size, long responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult renderResult, Optional<Integer> errorCode) {
        PlayMusicLogClient.PlaylogMusicClientExtension.AdEventInfo adEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AdEventInfo();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.Builder networkType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.newBuilder().setSize(translateDisplayAdSize(size)).setUnitPlatform(getUnitPlatform()).setResponseLatencyMillis(responseLatencyMillis).setRenderResult(renderResult).setNetworkType(translateNetworkType(getNetworkType()));
        if (errorCode.isPresent()) {
            networkType.setErrorCode(translateDisplayAdErrorCode(errorCode.get()));
        }
        adEventInfo.setDisplayAdEventInfo(networkType.build());
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.adEvent = adEventInfo;
        logEvent(musicClientEvent);
    }

    public void logDisplayAdEventLoadedAsync(final AdSize adSize, final long responseLatencyMillis) {
        logDisplayAdEvent(adSize, responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.LOADED, Optional.absent());
    }

    public void logDisplayAdEventFailToLoadAsync(final AdSize adSize, final long responseLatencyMillis, final Integer errorCode) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.25
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logDisplayAdEvent(adSize, responseLatencyMillis, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RenderResult.FAIL_TO_LOAD, Optional.fromNullable(errorCode));
            }
        });
    }

    public void logVoiceActionQuery(String query, String deeplink, String mediaFocus) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.APP_STARTED;
        musicClientEvent.navigationEvent.appStartedInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.AppStartedInfo();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.Builder extraMediaFocus = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.newBuilder().setAction("android.media.action.MEDIA_PLAY_FROM_SEARCH").setExtraMediaFocus(translateMediaFocusExtra(mediaFocus));
        if (deeplink != null) {
            extraMediaFocus.setVoiceQueryDeepLink(deeplink);
        }
        if (query != null) {
            extraMediaFocus.setVoiceQuery(query);
        }
        musicClientEvent.navigationEvent.appStartedInfo.intent = extraMediaFocus.build();
        logEvent(musicClientEvent);
    }

    public void logDroppedUserActivityEvent(int eventType, int numDropped) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.activityEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo();
        musicClientEvent.activityEvent.activityEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventType.ACTIVITY_EVENT_DROPPED;
        musicClientEvent.activityEvent.activityEventDropped = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.ActivityEventDropped.newBuilder().setEventType(translateActivityEventType(eventType)).setNumDropped(numDropped).build();
        logEvent(musicClientEvent);
    }

    public void logGcmEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType eventType, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.InitiatingEvent initiatingEvent, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.GcmResult gcmResult) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.gcmEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo();
        musicClientEvent.gcmEventInfo.eventType = eventType;
        musicClientEvent.gcmEventInfo.operationInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.newBuilder().setInitiatingEvent(initiatingEvent).setGcmResult(gcmResult).build();
        logEvent(musicClientEvent);
    }

    public void logNotificationReceivedLightTickleEvent(String notificationId) {
        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo notificationEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo();
        notificationEventInfo.notificationId = notificationId;
        notificationEventInfo.state = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State.RECEIVED_LIGHT_TICKLE;
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.notificationEventInfo = notificationEventInfo;
        logEvent(musicClientEvent);
    }

    public void logNotificationFetchedEvent(String notificationId, boolean notificationAvailable, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo.UnavailableReason unavailableReason, String pcampaignId) {
        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo notificationEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo();
        notificationEventInfo.notificationId = notificationId;
        notificationEventInfo.state = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State.RECEIVED_LIGHT_TICKLE;
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo.Builder unavailableReason2 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo.newBuilder().setNotificationAvailable(notificationAvailable).setUnavailableReason(unavailableReason);
        if (pcampaignId != null) {
            unavailableReason2.setPcampaignId(pcampaignId);
        }
        notificationEventInfo.fetchedNotificationInfo = unavailableReason2.build();
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.notificationEventInfo = notificationEventInfo;
        logEvent(musicClientEvent);
    }

    public void logNotificationScheduledToBeShownEvent(String notificationId) {
        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo notificationEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo();
        notificationEventInfo.notificationId = notificationId;
        notificationEventInfo.state = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State.SCHEDULED_TO_BE_SHOWN;
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.notificationEventInfo = notificationEventInfo;
        logEvent(musicClientEvent);
    }

    public void logNotificationShownEvent(String notificationId) {
        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo notificationEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo();
        notificationEventInfo.notificationId = notificationId;
        notificationEventInfo.state = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State.SHOWN;
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.notificationEventInfo = notificationEventInfo;
        logEvent(musicClientEvent);
    }

    public void logNotificationUnsupportedEvent(String notificationId, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo.Reason reason) {
        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo notificationEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo();
        notificationEventInfo.notificationId = notificationId;
        notificationEventInfo.state = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State.UNSUPPORTED_NOTIFICATION;
        notificationEventInfo.unsupportedNotificationInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo.newBuilder().setReason(reason).build();
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.notificationEventInfo = notificationEventInfo;
        logEvent(musicClientEvent);
    }

    public void logNotificationClickedEvent(String notificationId, String pcampaignId, String clickUrl, boolean isInternalLink) {
        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo notificationEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo();
        notificationEventInfo.notificationId = notificationId;
        notificationEventInfo.state = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State.CLICKED;
        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo clickedInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo();
        clickedInfo.pcampaignId = pcampaignId;
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction.newBuilder();
        if (isInternalLink) {
            newBuilder.setClickActionType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction.ClickActionType.LINK);
        } else {
            newBuilder.setClickActionType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickAction.ClickActionType.EXTERNAL_LINK);
        }
        clickedInfo.clickAction = newBuilder.setClickActionDetails(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.ClickedInfo.ClickActionDetails.newBuilder().setLinkUrl(clickUrl)).build();
        notificationEventInfo.clickedInfo = clickedInfo;
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.notificationEventInfo = notificationEventInfo;
        logEvent(musicClientEvent);
    }

    public void logNotificationDismissedEvent(String notificationId, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason dismissedReason) {
        PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo notificationEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo();
        notificationEventInfo.notificationId = notificationId;
        notificationEventInfo.state = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.State.DISMISSED;
        notificationEventInfo.dismissedInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.newBuilder().setDismissedReason(dismissedReason).build();
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.notificationEventInfo = notificationEventInfo;
        logEvent(musicClientEvent);
    }

    public void logMenuItemClickedAsync(final Document doc, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.26
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logMenuItemClicked(doc, clickedOption);
            }
        });
    }

    void logMenuItemClicked(Document doc, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.CARD_CLICKED;
        musicClientEvent.navigationEvent.cardClickedInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.CardClickedInfo();
        musicClientEvent.navigationEvent.cardClickedInfo.directClick = false;
        musicClientEvent.navigationEvent.cardClickedInfo.card = convertDocumentToCard(doc);
        musicClientEvent.navigationEvent.cardClickedInfo.clickedOption = clickedOption;
        logEvent(musicClientEvent);
        if (this.mGTMClient != null && clickedOption == com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.BUY) {
            this.mGTMClient.logEvent("gtm_card_clicked_info:BUY", new Object[0]);
        }
    }

    public void logCardPlayIconClickedAsync(final Document doc) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.eventlog.MusicEventLogger.27
            @Override // java.lang.Runnable
            public void run() {
                MusicEventLogger.this.logCardPlayIconClicked(doc);
            }
        });
    }

    void logCardPlayIconClicked(Document doc) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.CARD_CLICKED;
        musicClientEvent.navigationEvent.cardClickedInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.CardClickedInfo();
        musicClientEvent.navigationEvent.cardClickedInfo.directClick = false;
        musicClientEvent.navigationEvent.cardClickedInfo.card = convertDocumentToCard(doc);
        musicClientEvent.navigationEvent.cardClickedInfo.clickedOption = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.PLAY_ICON;
        logEvent(musicClientEvent);
    }

    public void logTimingEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType eventType, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType timingType) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.timingEventInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.newBuilder().setEventType(eventType).setTimingType(timingType).build();
        logEvent(musicClientEvent);
    }

    public void logPlaybackLatencyEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlaybackLatencyEventInfo.PlaybackLatencyEventType playbackEventType, int eventLatencyMillis, int localCopyType, boolean isContentUsingProtectedPlayer) {
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage translateLocalCopyType = translateLocalCopyType(localCopyType);
        int recommendedBitrate = this.mNetworkBandwidthMonitor.getRecommendedBitrate();
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.playbackLatencyEventInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlaybackLatencyEventInfo.newBuilder().setPlaybackLatencyEventType(playbackEventType).setLatencyMillis(eventLatencyMillis).setStorage(translateLocalCopyType).setContentProtected(isContentUsingProtectedPlayer).setNetworkSpeedKbps(recommendedBitrate).setNetworkType(translateNetworkType(getNetworkType())).setNetworkSubtype(translateNetworkSubtype(getNetworkSubtype())).build();
        logEvent(musicClientEvent);
    }

    public void logStartupLatencyEvent(StartupTimestamps startupTimestamps) {
        int startupType = startupTimestamps.startupType();
        if (startupType == 1) {
            logStartupLatencyEventForListenNow(startupTimestamps);
        } else if (startupType == 2) {
            logStartupLatencyEventForAdaptiveHome(startupTimestamps);
        } else {
            int startupType2 = startupTimestamps.startupType();
            StringBuilder sb = new StringBuilder(36);
            sb.append("Unexpected startup type: ");
            sb.append(startupType2);
            Log.w("MusicLogger", sb.toString());
        }
    }

    private void logStartupLatencyEventForListenNow(StartupTimestamps startupTimestamps) {
        if (startupTimestamps.startupType() != 1) {
            int startupType = startupTimestamps.startupType();
            StringBuilder sb = new StringBuilder(44);
            sb.append("Startup type was not LISTEN_NOW: ");
            sb.append(startupType);
            Log.w("MusicLogger", sb.toString());
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.latencyEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo();
        musicClientEvent.latencyEventInfo.latencyEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType.ANDROID_LISTEN_NOW_LAUNCHER_STARTUP;
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency.newBuilder();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency.Timestamps.Builder newBuilder2 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidListenNowLauncherStartupLatency.Timestamps.newBuilder();
        newBuilder2.setMusicApplicationOnCreateBeginMillis(startupTimestamps.musicApplicationOnCreateBeginTime()).setMusicApplicationOnCreateEndMillis(startupTimestamps.musicApplicationOnCreateEndTime()).setHomeActivityOnCreateBeginMillis(startupTimestamps.homeActivityOnCreateBeginTime()).setHomeActivityOnResumeEndMillis(startupTimestamps.homeActivityOnResumeEndTime()).setMaterialMainstageOnCreateViewBeginMillis(startupTimestamps.materialMainstageOnCreateViewBeginTime()).setMaterialMainstageOnResumeEndMillis(startupTimestamps.materialMainstageOnResumeEndTime()).setMaterialMainstageSituationsRenderedMillis(startupTimestamps.materialMainstageSituationsRenderedTime());
        newBuilder.setTimestamps(newBuilder2);
        musicClientEvent.latencyEventInfo.androidListenNowLauncherStartupLatency = newBuilder.build();
        logEvent(musicClientEvent);
    }

    private void logStartupLatencyEventForAdaptiveHome(StartupTimestamps startupTimestamps) {
        if (startupTimestamps.startupType() != 2) {
            int startupType = startupTimestamps.startupType();
            StringBuilder sb = new StringBuilder(47);
            sb.append("Startup type was not ADAPTIVE_HOME: ");
            sb.append(startupType);
            Log.w("MusicLogger", sb.toString());
        }
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.latencyEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo();
        musicClientEvent.latencyEventInfo.latencyEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.LatencyEventType.ANDROID_ADAPTIVE_HOME_LAUNCHER_STARTUP;
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency.newBuilder();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency.Timestamps.Builder newBuilder2 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.LatencyEventInfo.AndroidAdaptiveHomeLauncherStartupLatency.Timestamps.newBuilder();
        newBuilder2.setMusicApplicationOnCreateBeginMillis(startupTimestamps.musicApplicationOnCreateBeginTime()).setMusicApplicationOnCreateEndMillis(startupTimestamps.musicApplicationOnCreateEndTime()).setHomeActivityOnCreateBeginMillis(startupTimestamps.homeActivityOnCreateBeginTime()).setHomeActivityOnResumeEndMillis(startupTimestamps.homeActivityOnResumeEndTime()).setAdaptiveHomeOnCreateViewBeginMillis(startupTimestamps.adaptiveHomeOnCreateViewBeginTime()).setAdaptiveHomeOnResumeEndMillis(startupTimestamps.adaptiveHomeOnResumeEndTime()).setAdaptiveHomeRenderedMillis(startupTimestamps.adaptiveHomeRenderedTime());
        newBuilder.setTimestamps(newBuilder2);
        musicClientEvent.latencyEventInfo.androidAdaptiveHomeLauncherStartupLatency = newBuilder.build();
        logEvent(musicClientEvent);
    }

    public void logSystemHealthMetric(PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric) {
        PlayLoggingClient.ActiveExperiments activeExperiments = getActiveExperiments(this.mMusicPreferences.getSyncAccount());
        if (isPlayLoggingEnabled()) {
            this.mEventLogger.logSystemHealthMetric(activeExperiments, systemHealthMetric);
        } else if (this.mEnableLogEventCache) {
            addToLogEventCache(systemHealthMetric, this.mClock.nowAsDate().getTime());
        }
    }

    public void logAndroidDebugEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.AndroidDebugEventType eventType) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.debugEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo();
        musicClientEvent.debugEventInfo.debugEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DebugEventInfo.DebugEventType.ANDROID_DEBUG_EVENT;
        musicClientEvent.debugEventInfo.androidDebugEventInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.newBuilder().setAndroidDebugEventType(eventType).build();
        logEvent(musicClientEvent);
    }

    public void logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo castSenderEventInfo) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        castSenderEventInfo.senderType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SenderType.ANDROID;
        musicClientEvent.castSenderEventInfo = castSenderEventInfo;
        logEvent(musicClientEvent);
    }

    public void logMediaBrowserOnGetRootEvent(String packageName, Bundle rootHints) {
        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo androidGpmApiUseInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo();
        MusicClientEvent publicApiEvent = getPublicApiEvent(packageName, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType.MEDIA_BROWSER, androidGpmApiUseInfo);
        androidGpmApiUseInfo.mediaBrowserEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo();
        androidGpmApiUseInfo.mediaBrowserEventInfo.mediaBrowserEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType.GET_ROOT;
        if (rootHints != null) {
            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.BrowseTreeInfo.newBuilder();
            if (rootHints.containsKey("android.service.media.extra.SUGGESTED")) {
                newBuilder.setSuggestedRootHint(rootHints.getBoolean("android.service.media.extra.SUGGESTED"));
            }
            if (rootHints.containsKey("android.service.media.extra.RECENT")) {
                newBuilder.setRecentRootHint(rootHints.getBoolean("android.service.media.extra.RECENT"));
            }
            if (rootHints.containsKey("android.service.media.extra.OFFLINE")) {
                newBuilder.setOfflineRootHint(rootHints.getBoolean("android.service.media.extra.OFFLINE"));
            }
            androidGpmApiUseInfo.mediaBrowserEventInfo.browseTreeInfo = newBuilder.build();
        }
        logEvent(publicApiEvent);
    }

    public void logMediaBrowserAccessDeniedEvent(String packageName) {
        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo androidGpmApiUseInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo();
        androidGpmApiUseInfo.mediaBrowserEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo();
        androidGpmApiUseInfo.mediaBrowserEventInfo.mediaBrowserEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaBrowserEventInfo.MediaBrowserEventType.MEDIA_BROWSER_ACCESS_DENIED;
        logEvent(getPublicApiEvent(packageName, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType.MEDIA_BROWSER, androidGpmApiUseInfo));
    }

    public void logMediaSessionEvent(String packageName, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType eventType) {
        if (eventType == com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.MEDIA_SESSION_ACCESS_DENIED) {
            throw new IllegalArgumentException("Use the access denied version of this log function");
        }
        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo androidGpmApiUseInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo();
        androidGpmApiUseInfo.mediaSessionEventInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.newBuilder().setMediaSessionEventType(eventType).build();
        logEvent(getPublicApiEvent(packageName, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType.MEDIA_SESSION, androidGpmApiUseInfo));
    }

    public void logMediaSessionAccessDeniedEvent(String packageName, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType deniedEventType) {
        Preconditions.checkNotNull(deniedEventType);
        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo androidGpmApiUseInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo();
        androidGpmApiUseInfo.mediaSessionEventInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.newBuilder().setMediaSessionEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.MEDIA_SESSION_ACCESS_DENIED).setMediaSessionAccessDeniedEvent(deniedEventType).build();
        logEvent(getPublicApiEvent(packageName, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType.MEDIA_SESSION, androidGpmApiUseInfo));
    }

    public void logPublicContentProviderEvent(String packageName, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType eventType) {
        if (eventType == com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.WHITELIST_ACCESS_DENIED) {
            logPublicContentProviderAccessDeniedEvent(packageName);
            return;
        }
        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo androidGpmApiUseInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo();
        androidGpmApiUseInfo.contentProviderEventInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.newBuilder().setContentProviderEventType(eventType).build();
        logEvent(getPublicApiEvent(packageName, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType.CONTENT_PROVIDER, androidGpmApiUseInfo));
    }

    public void logPublicContentProviderAccessDeniedEvent(String packageName) {
        PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo androidGpmApiUseInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo();
        androidGpmApiUseInfo.contentProviderEventInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.newBuilder().setContentProviderEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.WHITELIST_ACCESS_DENIED).build();
        logEvent(getPublicApiEvent(packageName, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType.CONTENT_PROVIDER, androidGpmApiUseInfo));
    }

    public void logPreviewPlayerOpenedEvent() {
        logEvent(createPreviewPlayerEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo.PreviewPlayerEventType.PREVIEW_PLAYER_OPENED));
    }

    public void logPreviewPlayerAppLogoClickedEvent() {
        logEvent(createPreviewPlayerEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo.PreviewPlayerEventType.PREVIEW_PLAYER_APP_LOGO_CLICKED));
    }

    public void logMediaStoreMismatchRecoveryResult(boolean recoverySuccessful) {
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MediaStoreMismatchRecoveryEventInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MediaStoreMismatchRecoveryEventInfo.newBuilder();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MediaStoreMismatchRecoveryEventInfo.RecoveryResult recoveryResult = recoverySuccessful ? com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MediaStoreMismatchRecoveryEventInfo.RecoveryResult.SUCCESSFUL : com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.MediaStoreMismatchRecoveryEventInfo.RecoveryResult.FAIL_IMPORTED_LESS_THAN_AVAILABLE;
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.mediastoreRecoveryEventInfo = newBuilder.setResult(recoveryResult).build();
        logEvent(musicClientEvent);
    }

    private MusicClientEvent createPreviewPlayerEvent(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo.PreviewPlayerEventType eventType) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        musicClientEvent.navigationEvent = new PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo();
        musicClientEvent.navigationEvent.navigationEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.NavigationEventType.PREVIEW_PLAYER_EVENT;
        musicClientEvent.navigationEvent.previewPlayerEventInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.PreviewPlayerEventInfo.newBuilder().setPreviewPlayerEventType(eventType).build();
        return musicClientEvent;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo getPublicApiCallingPackage(String packageName) {
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.newBuilder();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.UNKNOWN_CALLING_PACKAGE;
        if (!TextUtils.isEmpty(packageName)) {
            String lowerCase = packageName.toLowerCase();
            char c = 65535;
            switch (lowerCase.hashCode()) {
                case -1977608436:
                    if (lowerCase.equals("com.musixmatch.android.lyrify")) {
                        c = 16;
                        break;
                    }
                    break;
                case -1958346218:
                    if (lowerCase.equals("com.google.android.googlequicksearchbox")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1937274212:
                    if (lowerCase.equals("com.vlingo.midas")) {
                        c = 7;
                        break;
                    }
                    break;
                case -1798611618:
                    if (lowerCase.equals("com.android.car.media")) {
                        c = 14;
                        break;
                    }
                    break;
                case -1304469952:
                    if (lowerCase.equals("com.google.android.apps.chirp.home")) {
                        c = 11;
                        break;
                    }
                    break;
                case -890201364:
                    if (lowerCase.equals("com.runtastic.android.pro2")) {
                        c = '\r';
                        break;
                    }
                    break;
                case -272283330:
                    if (lowerCase.equals("com.google.android.music")) {
                        c = 3;
                        break;
                    }
                    break;
                case 129249065:
                    if (lowerCase.equals("com.google.android.projection.bumblebee")) {
                        c = 15;
                        break;
                    }
                    break;
                case 534095412:
                    if (lowerCase.equals("com.sec.android.automotive.drivelink")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1011294777:
                    if (lowerCase.equals("com.sec.android.app.shealth")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 1255183367:
                    if (lowerCase.equals("com.google.android.projection.gearhead")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1294209747:
                    if (lowerCase.equals("com.google.android.wearable.app")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1587643815:
                    if (lowerCase.equals("com.google.android.mediasimulator")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1761546923:
                    if (lowerCase.equals("com.google.android.music.experimental.mediasessiondemo")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1785374071:
                    if (lowerCase.equals("com.samsung.voiceserviceplatform")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 1948807874:
                    if (lowerCase.equals("com.android.bluetooth")) {
                        c = 6;
                        break;
                    }
                    break;
                case 1978910151:
                    if (lowerCase.equals("com.runtastic.android")) {
                        c = '\f';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.ANDROID_AUTO;
                    break;
                case 1:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.ANDROID_AUTO_MEDIA_SIMULATOR;
                    break;
                case 2:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.ANDROID_WEAR;
                    break;
                case 3:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.GPM;
                    break;
                case 4:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.GPM_EXPERIMENTAL;
                    break;
                case 5:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.GSA;
                    break;
                case 6:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.BLUETOOTH;
                    break;
                case 7:
                case '\b':
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.SAMSUNG_S_VOICE;
                    break;
                case '\t':
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.SAMSUNG_S_HEALTH;
                    break;
                case '\n':
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.SAMSUNG_CAR_MODE;
                    break;
                case 11:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.GOOGLE_HOME;
                    break;
                case '\f':
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.RUNTASTIC;
                    break;
                case '\r':
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.RUNTASTIC_PRO_APP;
                    break;
                case 14:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.ANDROID_AUTO_EMBEDDED;
                    break;
                case 15:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.ANDROID_AUTO_TEAMFOOD;
                    break;
                case 16:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.MUSIX_MATCH;
                    break;
                default:
                    callingPackageId = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.UNKNOWN_CALLING_PACKAGE;
                    break;
            }
        }
        newBuilder.setCallingPackageId(callingPackageId);
        if (newBuilder.getCallingPackageId().equals(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.CallingPackageInfo.CallingPackageId.UNKNOWN_CALLING_PACKAGE) && !TextUtils.isEmpty(packageName)) {
            newBuilder.setCallingPackageName(packageName);
        }
        return newBuilder.build();
    }

    private static MusicClientEvent getPublicApiEvent(String packageName, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.AndroidGpmApiUseType eventType, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo useInfo) {
        MusicClientEvent musicClientEvent = new MusicClientEvent();
        useInfo.androidGpmApiUseType = eventType;
        useInfo.callingPackageInfo = getPublicApiCallingPackage(packageName);
        musicClientEvent.androidGpmApiUseInfo = useInfo;
        return musicClientEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logEvent(MusicClientEvent event) {
        logEvent(event, this.mClock.nowAsDate().getTime());
    }

    private void logEvent(MusicClientEvent event, long eventTimeMillis) {
        boolean isNautilusEnabled = this.mMusicPreferences.isNautilusEnabled();
        Account syncAccount = this.mMusicPreferences.getSyncAccount();
        boolean isAcceptedUser = ConfigUtils.isAcceptedUser();
        if (isNautilusEnabled) {
            event.userServiceLevel = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.UserServiceLevel.ALL_ACCESS;
        } else if (isAcceptedUser) {
            event.userServiceLevel = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.UserServiceLevel.BASIC;
        } else {
            event.userServiceLevel = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.UserServiceLevel.NONE;
        }
        PlayLoggingClient.ActiveExperiments activeExperiments = getActiveExperiments(syncAccount);
        if (isPlayLoggingEnabled()) {
            if (shouldUseLoggingService()) {
                this.mMessengerServiceHelper.sendToMessengerService(LogEventCacheEntry.newBuilder().setExperiments(activeExperiments).setEvent(event).setEventTimeMillis(eventTimeMillis).build());
                return;
            }
            sendToEventLogger(activeExperiments, event, eventTimeMillis);
        } else if (this.mEnableLogEventCache) {
            addToLogEventCache(activeExperiments, event, eventTimeMillis);
        }
    }

    PlayLoggingClient.ActiveExperiments getActiveExperiments(Account syncAccount) {
        String[] split;
        boolean z = true;
        if (!((Gservices.getBoolean(this.mContext.getContentResolver(), "music_enable_logging_experiment_ids", true) && ContentResolver.getSyncAutomatically(syncAccount, "com.google.android.music.MusicContent")) ? false : false)) {
            return null;
        }
        PlayLoggingClient.ActiveExperiments.Builder newBuilder = PlayLoggingClient.ActiveExperiments.newBuilder();
        String experimentIdsToLog = ConfigUtils.getExperimentIdsToLog();
        if (!TextUtils.isEmpty(experimentIdsToLog)) {
            for (String str : experimentIdsToLog.split(",")) {
                try {
                    newBuilder.addPlayExperiment(Long.parseLong(str));
                } catch (NumberFormatException e) {
                    String valueOf = String.valueOf(str);
                    Log.w("MusicLogger", valueOf.length() != 0 ? "Unexpected experiment format: ".concat(valueOf) : new String("Unexpected experiment format: "));
                }
            }
        }
        return newBuilder.build();
    }

    private boolean shouldUseLoggingService() {
        return Gservices.getBoolean(this.mContext.getContentResolver(), "music_use_logging_service", true);
    }

    private synchronized void addToLogEventCache(PlayLoggingClient.ActiveExperiments activeExperiments, MusicClientEvent event, long eventTimeMillis) {
        if (this.mLogEventCache.size() == this.mMaxLogEventCacheSize) {
            this.mLogEventCache.pop();
        }
        this.mLogEventCache.add(LogEventCacheEntry.newBuilder().setEvent(event).setEventTimeMillis(eventTimeMillis).setExperiments(activeExperiments).build());
    }

    private synchronized void addToLogEventCache(PlaySystemHealthMetricProto.PlaySystemHealthMetric event, long eventTimeMillis) {
        if (this.mLogEventCache.size() == this.mMaxLogEventCacheSize) {
            this.mLogEventCache.pop();
        }
        this.mLogEventCache.add(LogEventCacheEntry.newBuilder().setSystemHealthMetric(event).setEventTimeMillis(eventTimeMillis).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void flushLogEventCache() {
        boolean shouldUseLoggingService = shouldUseLoggingService();
        Iterator<LogEventCacheEntry> it = this.mLogEventCache.iterator();
        while (it.hasNext()) {
            LogEventCacheEntry next = it.next();
            if (next.getSystemHealthMetric() != null) {
                this.mEventLogger.logSystemHealthMetric(null, next.getSystemHealthMetric(), next.getEventTimeMillis());
            } else if (shouldUseLoggingService) {
                this.mMessengerServiceHelper.sendToMessengerService(next);
            } else {
                sendToEventLogger(next.getExperiments(), next.getEvent(), next.getEventTimeMillis());
            }
        }
        this.mLogEventCache.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendToEventLogger(PlayLoggingClient.ActiveExperiments activeExperiments, MusicClientEvent event, long eventTimeMillis) {
        if (DEBUG) {
            Log.d("MusicLogger", event.toString());
            if (activeExperiments != null) {
                Log.d("MusicLogger", activeExperiments.toString());
            }
        }
        PlayEventLoggerWrapper playEventLoggerWrapper = this.mEventLogger;
        if (playEventLoggerWrapper != null) {
            playEventLoggerWrapper.logEvent("MusicEventLog", activeExperiments, event, eventTimeMillis, null);
        }
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.Card convertDocumentToCard(Document doc) {
        PlayMusicLogClient.PlaylogMusicClientExtension.Card card = new PlayMusicLogClient.PlaylogMusicClientExtension.Card();
        card.container = new PlayMusicLogClient.PlaylogMusicClientExtension.Container();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId.newBuilder();
        switch (AnonymousClass28.$SwitchMap$com$google$android$music$document$Document$Type[doc.getType().ordinal()]) {
            case 1:
                String albumMetajamId = doc.getAlbumMetajamId();
                if (!TextUtils.isEmpty(albumMetajamId)) {
                    card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.ALBUM;
                    newBuilder.setAlbumId(albumMetajamId);
                    break;
                } else {
                    return null;
                }
            case 2:
                String radioSeedId = doc.getRadioSeedId();
                if (doc.getPlaylistType() == 50 && !TextUtils.isEmpty(radioSeedId)) {
                    card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.RADIO;
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RadioSeed.Builder newBuilder2 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RadioSeed.newBuilder();
                    if (MusicUtils.isNautilusId(radioSeedId)) {
                        newBuilder2.setSeedType(2).setTrackMetajamId(radioSeedId);
                    } else {
                        newBuilder2.setSeedType(1).setTrackLockerId(radioSeedId);
                    }
                    newBuilder.setRadioSeed(newBuilder2);
                    break;
                } else {
                    String playlistShareToken = doc.getPlaylistShareToken();
                    if (!TextUtils.isEmpty(playlistShareToken)) {
                        card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PLAYLIST;
                        card.container.playlistType = translatePlaylistType(doc.getPlaylistType());
                        newBuilder.setPlaylistId(playlistShareToken);
                        break;
                    } else {
                        return null;
                    }
                }
            case 3:
                card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.RADIO;
                newBuilder.setRadioSeed(translateRadioSeed(doc.getRadioSeedType(), doc.getRadioSeedId()));
                break;
            case 4:
                if (doc.isTopLevelSituation()) {
                    card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.SITUATION;
                    newBuilder.setSituationId(doc.getSituationId());
                    break;
                } else {
                    card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.SUB_SITUATION;
                    newBuilder.setSubSituationId(doc.getSituationId());
                    break;
                }
            case 5:
                card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.ARTIST;
                if (!TextUtils.isEmpty(doc.getArtistMetajamId())) {
                    newBuilder.setArtistId(doc.getArtistMetajamId());
                    break;
                }
                break;
            case 6:
                card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.TRACK;
                if (!TextUtils.isEmpty(doc.getTrackMetajamId())) {
                    newBuilder.setTrackId(doc.getTrackMetajamId());
                    break;
                }
                break;
            case 7:
                card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.VIDEO;
                newBuilder.setVideoId(doc.getVideoId());
                break;
            case 8:
                card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.BROWSE_CATEGORY;
                if (!TextUtils.isEmpty(doc.getCategoryId())) {
                    newBuilder.setBrowseCategoryId(doc.getCategoryId());
                    break;
                }
                break;
            case 9:
                card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PODCAST_EPISODE;
                if (!TextUtils.isEmpty(doc.getPodcastEpisodeId())) {
                    newBuilder.setPodcastEpisodeId(doc.getPodcastEpisodeId());
                    break;
                }
                break;
            case 10:
                card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PODCAST_SERIES;
                if (!TextUtils.isEmpty(doc.getPodcastSeriesId())) {
                    newBuilder.setPodcastSeriesId(doc.getPodcastSeriesId());
                    break;
                }
                break;
            case 11:
                card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PODCAST_PODLIST;
                if (!TextUtils.isEmpty(doc.getPodcastPodlistId())) {
                    newBuilder.setPodcastPodlistId(doc.getPodcastPodlistId());
                    break;
                }
                break;
            case 12:
                card.container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.GENRE;
                if (!TextUtils.isEmpty(doc.getGenreId())) {
                    newBuilder.setGenreId(doc.getGenreId());
                    break;
                }
                break;
            default:
                String valueOf = String.valueOf(doc.getType());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 51);
                sb.append("Attempting to translate unsupported document type: ");
                sb.append(valueOf);
                Log.e("MusicLogger", sb.toString());
                return null;
        }
        card.container.containerId = newBuilder.build();
        card.section = doc.getNavBarSection();
        String collectionId = doc.getCollectionId();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection.Builder newBuilder3 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Card.CardsCollection.newBuilder();
        if (collectionId != null) {
            newBuilder3.setCollectionType(collectionId);
        }
        card.collection = newBuilder3.setPosition(doc.getCollectionPos()).build();
        if (doc.isOnMainstage()) {
            card.reason = translateMainstageReason(doc.getMainstageReason());
        }
        card.position = Integer.valueOf(doc.getPosition());
        card.distilledContextToken = new DistilledContextTokenProvider(this.mContext).getDistilledContext();
        return card;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason translateMainstageReason(int reason) {
        if (reason != 0) {
            if (reason != 1) {
                if (reason != 2) {
                    if (reason != 3) {
                        if (reason == 4) {
                            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason.SUGGESTED_NEW_RELEASE;
                        }
                        if (reason != 7) {
                            if (reason == 8) {
                                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason.YOUTUBE;
                            }
                            if (reason != 100) {
                                StringBuilder sb = new StringBuilder(61);
                                sb.append("Attempting to translate unknown mainstage reason: ");
                                sb.append(reason);
                                Log.e("MusicLogger", sb.toString());
                                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason.UNKNOWN_REASON;
                            }
                        }
                        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason.RECOMMENDED_FOR_YOU;
                    }
                    return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason.RECENTLY_ADDED_TO_LIBRARY;
                }
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason.RECENTLY_PURCHASED;
            }
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason.RECENTLY_PLAYED;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Reason.UNKNOWN_REASON;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType translatePlaylistType(int docPlaylistType) {
        if (docPlaylistType != 0) {
            if (docPlaylistType != 70) {
                if (docPlaylistType == 71) {
                    return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.FOLLOWED_PLAYLIST;
                }
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.UNKNOWN_PLAYLIST_TYPE;
            }
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.SHARED_WITH_ME_PLAYLIST;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.STORE_PLAYLIST;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RadioSeed translateRadioSeed(int seedType, String seedId) {
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RadioSeed.Builder seedType2 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RadioSeed.newBuilder().setSeedType(RadioSeed.remoteSeedTypeFromSchemaValue(seedType));
        switch (seedType) {
            case 0:
            case 6:
                break;
            case 1:
                seedType2.setTrackLockerId(seedId);
                break;
            case 2:
                seedType2.setTrackMetajamId(seedId);
                break;
            case 3:
                seedType2.setAlbumMetajamId(seedId);
                break;
            case 4:
                seedType2.setArtistMetajamId(seedId);
                break;
            case 5:
                seedType2.setGenreId(seedId);
                break;
            case 7:
                seedType2.setArtistMetajamId(seedId);
                break;
            case 8:
                seedType2.setPlaylistId(seedId);
                break;
            case 9:
                seedType2.setCuratedStationId(seedId);
                break;
            default:
                StringBuilder sb = new StringBuilder(54);
                sb.append("Attempting to translate unknown seed type: ");
                sb.append(seedType);
                Log.e("MusicLogger", sb.toString());
                break;
        }
        return seedType2.build();
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage translateLocalCopyType(int localCopyType) {
        if (localCopyType != 0) {
            if (localCopyType != 100) {
                if (localCopyType != 200) {
                    if (localCopyType == 300) {
                        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage.SIDE_LOADED;
                    }
                    StringBuilder sb = new StringBuilder(60);
                    sb.append("Attempting to translate unknown local copy type: ");
                    sb.append(localCopyType);
                    Log.e("MusicLogger", sb.toString());
                    return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage.UNKNOWN_STORAGE;
                }
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage.PINNED;
            }
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage.CACHED;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Storage.STREAMED;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType translateNetworkType(int networkType) {
        switch (networkType) {
            case 0:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.MOBILE;
            case 1:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.WIFI;
            case 2:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.MOBILE_MMS;
            case 3:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.MOBILE_SUPL;
            case 4:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.MOBILE_DUN;
            case 5:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.MOBILE_HIPRI;
            case 6:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.WIMAX;
            case 7:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.BLUETOOTH;
            case 8:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.DUMMY;
            case 9:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.ETHERNET;
            default:
                StringBuilder sb = new StringBuilder(57);
                sb.append("Attempting to translate unknown network type: ");
                sb.append(networkType);
                Log.e("MusicLogger", sb.toString());
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkType.UNKNOWN_NETWORK_TYPE;
        }
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype translateNetworkSubtype(int networkSubtype) {
        switch (networkSubtype) {
            case 0:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.UNKNOWN_NETWORK_SUBTYPE;
            case 1:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.GPRS;
            case 2:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.EDGE;
            case 3:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.UMTS;
            case 4:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.CDMA;
            case 5:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.EVDO_0;
            case 6:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.EVDO_A;
            case 7:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.RTT;
            case 8:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.HSDPA;
            case 9:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.HSUPA;
            case 10:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.HSPA;
            case 11:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.IDEN;
            case 12:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.EVDO_B;
            case 13:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.LTE;
            case 14:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.EHRPD;
            case 15:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.HSPAP;
            default:
                StringBuilder sb = new StringBuilder(57);
                sb.append("Attempting to translate unknown network type: ");
                sb.append(networkSubtype);
                Log.e("MusicLogger", sb.toString());
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.NetworkSubtype.UNKNOWN_NETWORK_SUBTYPE;
        }
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.Container translateContainerDescriptor(ContainerDescriptor containerDescriptor, MusicFile musicFile) {
        int i;
        if (containerDescriptor == null) {
            return null;
        }
        PlayMusicLogClient.PlaylogMusicClientExtension.Container container = new PlayMusicLogClient.PlaylogMusicClientExtension.Container();
        com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ContainerId.newBuilder();
        switch (AnonymousClass28.$SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[containerDescriptor.getType().ordinal()]) {
            case 1:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PLAYLIST;
                PlayList readPlayList = this.mPlaylistDatabaseRepository.get().readPlayList(this.mContext, containerDescriptor.getLocalId(), (PlayList) null);
                if (readPlayList != null && readPlayList.getShareToken() != null) {
                    newBuilder.setPlaylistId(readPlayList.getShareToken());
                    break;
                }
                break;
            case 2:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PLAYLIST;
                container.playlistType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.THUMBS_UP_PLAYLIST;
                break;
            case 3:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PLAYLIST;
                container.playlistType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.RECENTLY_ADDED_PLAYLIST;
                break;
            case 4:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PLAYLIST;
                container.playlistType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.STORE_PLAYLIST;
                break;
            case 5:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PLAYLIST;
                container.playlistType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.PlaylistType.SHARED_WITH_ME_PLAYLIST;
                String externalId = containerDescriptor.getExternalId();
                if (externalId != null) {
                    newBuilder.setPlaylistId(externalId);
                    break;
                }
                break;
            case 6:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.ALBUM;
                if (musicFile != null && musicFile.getAlbumMetajamId() != null) {
                    newBuilder.setAlbumId(musicFile.getAlbumMetajamId());
                    break;
                }
                break;
            case 7:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.ALBUM;
                String externalId2 = containerDescriptor.getExternalId();
                if (externalId2 != null) {
                    newBuilder.setAlbumId(externalId2);
                    break;
                }
                break;
            case 8:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.ARTIST;
                if (musicFile != null && musicFile.getArtistMetajamId() != null) {
                    newBuilder.setArtistId(musicFile.getArtistMetajamId());
                    break;
                }
                break;
            case 9:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.ARTIST;
                String externalId3 = containerDescriptor.getExternalId();
                if (externalId3 != null) {
                    newBuilder.setArtistId(externalId3);
                    break;
                }
                break;
            case 10:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.RADIO;
                RadioStation read = RadioStation.read(this.mContext, containerDescriptor.getLocalId());
                if (read != null) {
                    newBuilder.setRadioSeed(translateRadioSeed(read.getSeedSourceType(), read.getSeedSourceId()));
                }
                if (musicFile != null && musicFile.getDomain() == ContentIdentifier.Domain.WOODSTOCK) {
                    container.isWoodstock = true;
                    break;
                }
                break;
            case 11:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.RADIO;
                newBuilder.setRadioSeed(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RadioSeed.newBuilder().setSeedType(6).build());
                break;
            case 12:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.MY_LIBRARY;
                container.libraryView = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.LibraryView.ALL_SONGS;
                break;
            case 13:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.GENRE;
                String name = containerDescriptor.getName();
                if (name != null) {
                    newBuilder.setGenreId(name);
                    break;
                }
                break;
            case 14:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.RADIO;
                com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RadioSeed.Builder seedType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.RadioSeed.newBuilder().setSeedType(7);
                String externalId4 = containerDescriptor.getExternalId();
                if (externalId4 != null) {
                    seedType.setArtistMetajamId(externalId4);
                }
                newBuilder.setRadioSeed(seedType);
                break;
            case 15:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.ARTIST;
                String externalId5 = containerDescriptor.getExternalId();
                if (externalId5 != null) {
                    newBuilder.setArtistId(externalId5);
                    break;
                }
                break;
            case 16:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.GENRE;
                String externalId6 = containerDescriptor.getExternalId();
                if (externalId6 != null) {
                    newBuilder.setGenreId(externalId6);
                    break;
                }
                break;
            case 17:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.TOP_ALL_ACCESS_TRACKS;
                break;
            case 18:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.SEARCH_TRACKS;
                break;
            case 19:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.TRACK;
                if (musicFile != null && musicFile.getTrackMetajamId() != null) {
                    newBuilder.setTrackId(musicFile.getTrackMetajamId());
                    break;
                }
                break;
            case 20:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.TRACK;
                String externalId7 = containerDescriptor.getExternalId();
                if (externalId7 != null) {
                    newBuilder.setTrackId(externalId7);
                    break;
                }
                break;
            case 21:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.EPHEMERAL_INSTANT_MIX;
                try {
                    i = Integer.parseInt(containerDescriptor.getExternalData());
                } catch (NumberFormatException e) {
                    i = -1;
                }
                newBuilder.setRadioSeed(translateRadioSeed(i, containerDescriptor.getExternalId()));
                break;
            case 22:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PODCAST_EPISODE;
                String externalId8 = containerDescriptor.getExternalId();
                if (externalId8 != null) {
                    newBuilder.setPodcastEpisodeId(externalId8);
                    break;
                }
                break;
            case 23:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PODCAST_SERIES;
                String externalId9 = containerDescriptor.getExternalId();
                if (externalId9 != null) {
                    newBuilder.setPodcastSeriesId(externalId9);
                    break;
                }
                break;
            case 24:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.PODCAST_PODLIST;
                String externalId10 = containerDescriptor.getExternalId();
                if (externalId10 != null) {
                    newBuilder.setPodcastPodlistId(externalId10);
                    break;
                }
                break;
            case 25:
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.UNKNOWN_CONTAINER_TYPE;
                break;
            default:
                Log.e("MusicLogger", "unknown container type");
                container.containerType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.UNKNOWN_CONTAINER_TYPE;
                break;
        }
        container.containerId = newBuilder.build();
        return container;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating translateRating(int incomingRating) {
        if (incomingRating != 1) {
            if (incomingRating != 2) {
                if (incomingRating != 3) {
                    if (incomingRating != 4) {
                        if (incomingRating == 5) {
                            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating.FIVE_STARS;
                        }
                        StringBuilder sb = new StringBuilder(54);
                        sb.append("Got unsupported rating=");
                        sb.append(incomingRating);
                        sb.append("; setting to UNKNOWN");
                        Log.e("MusicLogger", sb.toString());
                        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating.UNKNOWN;
                    }
                    return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating.FOUR_STARS;
                }
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating.THREE_STARS;
            }
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating.TWO_STARS;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.RatingInfo.Rating.ONE_STAR;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode translateAdErrorCode(AdError.AdErrorCode errorCode) {
        switch (AnonymousClass28.$SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[errorCode.ordinal()]) {
            case 1:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.INTERNAL_ERROR;
            case 2:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.VAST_MALFORMED_RESPONSE;
            case 3:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.UNKNOWN_AD_RESPONSE;
            case 4:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.VAST_LOAD_TIMEOUT;
            case 5:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.VAST_TOO_MANY_REDIRECTS;
            case 6:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.VIDEO_PLAY_ERROR;
            case 7:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.VAST_MEDIA_LOAD_TIMEOUT;
            case 8:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.VAST_LINEAR_ASSET_MISMATCH;
            case 9:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.OVERLAY_AD_PLAYING_FAILED;
            case 10:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.OVERLAY_AD_LOADING_FAILED;
            case 11:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.VAST_NONLINEAR_ASSET_MISMATCH;
            case 12:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.COMPANION_AD_LOADING_FAILED;
            case 13:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.UNKNOWN_ERROR;
            case 14:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.PLAYLIST_NO_CONTENT_TRACKING;
            case 15:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.FAILED_TO_REQUEST_ADS;
            case 16:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.VAST_ASSET_NOT_FOUND;
            case 17:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.ADS_REQUEST_NETWORK_ERROR;
            case 18:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.INVALID_ARGUMENTS;
            default:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.ErrorCode.UNKNOWN_ERROR_CODE;
        }
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.ErrorCode translateDisplayAdErrorCode(Integer errorCode) {
        if (errorCode.intValue() == 0) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.ErrorCode.ERROR_CODE_INTERNAL_ERROR;
        }
        if (errorCode.intValue() == 1) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.ErrorCode.ERROR_CODE_INVALID_REQUEST;
        }
        if (errorCode.intValue() == 2) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.ErrorCode.ERROR_CODE_NETWORK_ERROR;
        }
        if (errorCode.intValue() == 3) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.ErrorCode.ERROR_CODE_NO_FILL;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.ErrorCode.UNKNOWN_ERROR_CODE;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.MediaFocus translateMediaFocusExtra(String mediaFocus) {
        if ("vnd.android.cursor.item/*".equals(mediaFocus)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.MediaFocus.ANYTHING;
        }
        if ("vnd.android.cursor.dir/genre".equals(mediaFocus)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.MediaFocus.GENRE;
        }
        if ("vnd.android.cursor.dir/artists".equals(mediaFocus)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.MediaFocus.ARTIST;
        }
        if ("vnd.android.cursor.dir/albums".equals(mediaFocus)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.MediaFocus.ALBUM;
        }
        if ("vnd.android.cursor.dir/audio".equals(mediaFocus)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.MediaFocus.TRACK;
        }
        if ("vnd.android.cursor.dir/playlist".equals(mediaFocus)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.MediaFocus.PLAYLIST;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Intent.MediaFocus.UNKNOWN;
    }

    public static long getAdLoadingLatency(long adRequestedTimeMillis) {
        return System.currentTimeMillis() - adRequestedTimeMillis;
    }

    private int getNetworkType() {
        return this.mNetworkConnectivityMonitor.getConnectivityType();
    }

    private int getNetworkSubtype() {
        return this.mNetworkConnectivityMonitor.getConnectivitySubtype();
    }

    private com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AdUnitPlatform getUnitPlatform() {
        if (this.mMusicPreferences.isTabletMusicExperience()) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AdUnitPlatform.TABLET;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AdUnitPlatform.MOBILE;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.Size translateDisplayAdSize(AdSize adSize) {
        if (AdSize.BANNER.equals(adSize)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.Size.BANNER;
        }
        if (AdSize.FULL_BANNER.equals(adSize)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.Size.FULL_BANNER;
        }
        if (AdSize.LEADERBOARD.equals(adSize)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.Size.LEADERBOARD;
        }
        if (AdSize.MEDIUM_RECTANGLE.equals(adSize)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.Size.MEDIUM_RECTANGLE;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DisplayAdEventInfo.Size.UNKNOWN_SIZE;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.Size translateVideoAdSize(String adSize) {
        if ("400x300".equals(adSize)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.Size.VIDEO_400X300;
        }
        if ("640x480".equals(adSize)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.Size.VIDEO_640X480;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.VideoAdEventInfo.Size.UNKNOWN_SIZE;
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.EventType translateActivityEventType(int eventType) {
        if (eventType != 1) {
            if (eventType != 2) {
                if (eventType != 3) {
                    if (eventType != 4) {
                        if (eventType == 5) {
                            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.EventType.SKIP;
                        }
                        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.EventType.UNKNOWN_EVENT_TYPE;
                    }
                    return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.EventType.RATING;
                }
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.EventType.PLAY;
            }
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.EventType.MULTI_PLAY;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.ActivityEventInfo.EventType.CANCELLATION;
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferTemplateLinkInfo translateLinkDetails(SignupLinkDetailsTemplateJson linkDetailsTemplate) {
        PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferTemplateLinkInfo offerTemplateLinkInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferTemplateLinkInfo();
        if (linkDetailsTemplate == null || !linkDetailsTemplate.isValid()) {
            return offerTemplateLinkInfo;
        }
        offerTemplateLinkInfo.type = translateLinkDetailsType(linkDetailsTemplate.mType);
        int i = linkDetailsTemplate.mType;
        if (i == 2) {
            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo.Builder newBuilder = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferInfo.newBuilder();
            SignupAcquireLinkDetailsTemplateJson signupAcquireLinkDetailsTemplateJson = linkDetailsTemplate.mLinkDetails.mAcquireLinkDetails;
            newBuilder.setType(translateAcquireType(signupAcquireLinkDetailsTemplateJson.mAcquireLinkType));
            if (signupAcquireLinkDetailsTemplateJson.mAcquireLinkType == 1) {
                SignupPurchaseOfferDetailsTemplateJson signupPurchaseOfferDetailsTemplateJson = signupAcquireLinkDetailsTemplateJson.mAcquireLinkDetails.mPurchaseOfferDetails;
                newBuilder.setBackendDocid(signupPurchaseOfferDetailsTemplateJson.mFullDocId);
                if (signupPurchaseOfferDetailsTemplateJson.mDocType == 40) {
                    newBuilder.setOfferId(signupPurchaseOfferDetailsTemplateJson.mOfferId);
                }
            } else if (signupAcquireLinkDetailsTemplateJson.mAcquireLinkType == 2) {
                newBuilder.setOfferId(signupAcquireLinkDetailsTemplateJson.mAcquireLinkDetails.mFoplessOfferDetails.mFoplessOfferId);
            }
            offerTemplateLinkInfo.offerInfo = newBuilder.build();
        } else if (i == 3) {
            offerTemplateLinkInfo.templateLinkId = linkDetailsTemplate.mLinkDetails.mTemplateLinkDetails.mTemplateId;
        }
        return offerTemplateLinkInfo;
    }

    private com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.AcquireType translateAcquireType(int type) {
        if (type != 1) {
            if (type == 2) {
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.AcquireType.FOPLESS;
            }
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.AcquireType.UNKNOWN_ACQUIRE_TYPE;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.AcquireType.PURCHASE;
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo translateOfferTemplate(SignupOfferTemplateJson offerTemplate) {
        PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo offerTemplateInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo();
        if (offerTemplate != null && offerTemplate.isValid()) {
            offerTemplateInfo.id = offerTemplate.mOfferTemplateId;
            offerTemplateInfo.type = translateTemplateType(offerTemplate.mType);
            offerTemplateInfo.link = generateLinkInfo(offerTemplate);
        }
        return offerTemplateInfo;
    }

    private com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType translateTemplateType(int type) {
        switch (type) {
            case 1:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType.INDIVIDUAL;
            case 2:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType.INDIVIDUAL_WITH_EXTRA;
            case 3:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType.DUAL_SHARED;
            case 4:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType.FAMILY;
            case 5:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType.ERROR;
            case 6:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType.LIST_WITH_ACTION_BUTTON;
            default:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.TemplateType.UNKNOWN_TEMPLATE_TYPE;
        }
    }

    private com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType translateLinkDetailsType(int type) {
        switch (type) {
            case 1:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType.DECLINE;
            case 2:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType.ACQUIRE;
            case 3:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType.OFFER_TEMPLATE;
            case 4:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType.UNICORN;
            case 5:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType.HOMER;
            case 6:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType.CONTACT_SUPPORT;
            default:
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.LinkType.UNKNOWN_LINK_TYPE;
        }
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferTemplateLinkInfo[] generateLinkInfo(SignupOfferTemplateJson offerTemplate) {
        ArrayList arrayList = new ArrayList();
        if (offerTemplate != null && offerTemplate.isValid()) {
            int i = offerTemplate.mType;
            if (i == 1) {
                SignupOfferIndividualTemplateJson signupOfferIndividualTemplateJson = offerTemplate.mSignupOffer.mSignupOfferIndividualTemplate;
                arrayList.add(translateLinkDetails(signupOfferIndividualTemplateJson.mLinkDetails_continue));
                arrayList.add(translateLinkDetails(signupOfferIndividualTemplateJson.mLinkDetails_decline));
            } else if (i == 2) {
                SignupOfferIndividualWithExtraTemplateJson signupOfferIndividualWithExtraTemplateJson = offerTemplate.mSignupOffer.mSignupOfferIndividualWithExtraTemplate;
                arrayList.add(translateLinkDetails(signupOfferIndividualWithExtraTemplateJson.mLinkDetails_continue));
                arrayList.add(translateLinkDetails(signupOfferIndividualWithExtraTemplateJson.mLinkDetails_extra));
                arrayList.add(translateLinkDetails(signupOfferIndividualWithExtraTemplateJson.mLinkDetails_decline));
            } else if (i == 3) {
                SignupOfferDualSharedTemplateJson signupOfferDualSharedTemplateJson = offerTemplate.mSignupOffer.mSignupOfferDualSharedTemplate;
                arrayList.add(translateLinkDetails(signupOfferDualSharedTemplateJson.mLinkDetails_continue_1));
                arrayList.add(translateLinkDetails(signupOfferDualSharedTemplateJson.mLinkDetails_continue_2));
                arrayList.add(translateLinkDetails(signupOfferDualSharedTemplateJson.mLinkDetails_decline));
            } else if (i == 4) {
                SignupOfferFamilyTemplateJson signupOfferFamilyTemplateJson = offerTemplate.mSignupOffer.mSignupOfferFamilyTemplate;
                arrayList.add(translateLinkDetails(signupOfferFamilyTemplateJson.mLinkDetails_continue));
                arrayList.add(translateLinkDetails(signupOfferFamilyTemplateJson.mLinkDetails_decline));
            } else if (i == 5) {
                SignupOfferErrorTemplateJson signupOfferErrorTemplateJson = offerTemplate.mSignupOffer.mSignupOfferErrorTemplateJson;
                arrayList.add(translateLinkDetails(signupOfferErrorTemplateJson.linkDetails_action));
                arrayList.add(translateLinkDetails(signupOfferErrorTemplateJson.linkDetails_cancel));
            }
        }
        return (PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferTemplateLinkInfo[]) arrayList.toArray(new PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.OfferTemplateInfo.OfferTemplateLinkInfo[arrayList.size()]);
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.SoundSearchOutcome translateNonEmptySoundSearchResult(SoundSearchContract.SoundSearchResultStatus status) {
        int i = AnonymousClass28.$SwitchMap$com$google$android$music$provider$contracts$SoundSearchContract$SoundSearchResultStatus[status.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.SoundSearchOutcome.FAILED;
                    }
                    return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.SoundSearchOutcome.UNKNOWN_SOUND_SEARCH_OUTCOME;
                }
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.SoundSearchOutcome.COMPLETED_WITH_NO_MATCH;
            }
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.SoundSearchOutcome.COMPLETED_WITH_MATCH;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SoundSearchInfo.SoundSearchOutcome.CANCELED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.eventlog.MusicEventLogger$28  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass28 {
        static final /* synthetic */ int[] $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$download$TrackOwner;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$provider$contracts$SoundSearchContract$SoundSearchResultStatus;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type;
        static final /* synthetic */ int[] $SwitchMap$com$google$wireless$android$skyjam$proto$log$client$PlayMusicLogClient$PlaylogMusicClientExtension$SignupEventInfo$DeviceSignupPageViewInfo$DeviceSignupStep;

        static {
            int[] iArr = new int[TrackOwner.values().length];
            $SwitchMap$com$google$android$music$download$TrackOwner = iArr;
            try {
                iArr[TrackOwner.MUSIC_PLAYBACK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$download$TrackOwner[TrackOwner.KEEPON.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$download$TrackOwner[TrackOwner.AUTOCACHE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            int[] iArr2 = new int[SoundSearchContract.SoundSearchResultStatus.values().length];
            $SwitchMap$com$google$android$music$provider$contracts$SoundSearchContract$SoundSearchResultStatus = iArr2;
            try {
                iArr2[SoundSearchContract.SoundSearchResultStatus.CANCELED.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$provider$contracts$SoundSearchContract$SoundSearchResultStatus[SoundSearchContract.SoundSearchResultStatus.COMPLETED_WITH_MATCH.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$provider$contracts$SoundSearchContract$SoundSearchResultStatus[SoundSearchContract.SoundSearchResultStatus.COMPLETED_WITHOUT_MATCH.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$provider$contracts$SoundSearchContract$SoundSearchResultStatus[SoundSearchContract.SoundSearchResultStatus.OTHER_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            int[] iArr3 = new int[AdError.AdErrorCode.values().length];
            $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode = iArr3;
            try {
                iArr3[AdError.AdErrorCode.INTERNAL_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.VAST_MALFORMED_RESPONSE.ordinal()] = 2;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.UNKNOWN_AD_RESPONSE.ordinal()] = 3;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.VAST_LOAD_TIMEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.VAST_TOO_MANY_REDIRECTS.ordinal()] = 5;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.VIDEO_PLAY_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.VAST_MEDIA_LOAD_TIMEOUT.ordinal()] = 7;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.VAST_LINEAR_ASSET_MISMATCH.ordinal()] = 8;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.OVERLAY_AD_PLAYING_FAILED.ordinal()] = 9;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.OVERLAY_AD_LOADING_FAILED.ordinal()] = 10;
            } catch (NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.VAST_NONLINEAR_ASSET_MISMATCH.ordinal()] = 11;
            } catch (NoSuchFieldError e18) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.COMPANION_AD_LOADING_FAILED.ordinal()] = 12;
            } catch (NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.UNKNOWN_ERROR.ordinal()] = 13;
            } catch (NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.PLAYLIST_NO_CONTENT_TRACKING.ordinal()] = 14;
            } catch (NoSuchFieldError e21) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.FAILED_TO_REQUEST_ADS.ordinal()] = 15;
            } catch (NoSuchFieldError e22) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.VAST_ASSET_NOT_FOUND.ordinal()] = 16;
            } catch (NoSuchFieldError e23) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.ADS_REQUEST_NETWORK_ERROR.ordinal()] = 17;
            } catch (NoSuchFieldError e24) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdError$AdErrorCode[AdError.AdErrorCode.INVALID_ARGUMENTS.ordinal()] = 18;
            } catch (NoSuchFieldError e25) {
            }
            int[] iArr4 = new int[ContainerDescriptor.Type.values().length];
            $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type = iArr4;
            try {
                iArr4[ContainerDescriptor.Type.PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError e26) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.THUMBS_UP_PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError e27) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.RECENTLY_ADDED_PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e28) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.STORE_PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError e29) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SHARED_WITH_ME_PLAYLIST.ordinal()] = 5;
            } catch (NoSuchFieldError e30) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALBUM.ordinal()] = 6;
            } catch (NoSuchFieldError e31) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.NAUTILUS_ALBUM.ordinal()] = 7;
            } catch (NoSuchFieldError e32) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ARTIST.ordinal()] = 8;
            } catch (NoSuchFieldError e33) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.NAUTILUS_ARTIST.ordinal()] = 9;
            } catch (NoSuchFieldError e34) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.RADIO.ordinal()] = 10;
            } catch (NoSuchFieldError e35) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.LUCKY_RADIO.ordinal()] = 11;
            } catch (NoSuchFieldError e36) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALL_SONGS_MY_LIBRARY.ordinal()] = 12;
            } catch (NoSuchFieldError e37) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALL_SONGS_IN_A_GENRE.ordinal()] = 13;
            } catch (NoSuchFieldError e38) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ARTIST_SHUFFLE.ordinal()] = 14;
            } catch (NoSuchFieldError e39) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_ARTIST.ordinal()] = 15;
            } catch (NoSuchFieldError e40) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_GENRE.ordinal()] = 16;
            } catch (NoSuchFieldError e41) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_IN_ALL_ACCESS.ordinal()] = 17;
            } catch (NoSuchFieldError e42) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SEARCH_RESULTS.ordinal()] = 18;
            } catch (NoSuchFieldError e43) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SINGLE_SONG.ordinal()] = 19;
            } catch (NoSuchFieldError e44) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.NAUTILUS_SINGLE_SONG.ordinal()] = 20;
            } catch (NoSuchFieldError e45) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.WS_INSTANT_MIX.ordinal()] = 21;
            } catch (NoSuchFieldError e46) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SINGLE_PODCAST_EPISODE.ordinal()] = 22;
            } catch (NoSuchFieldError e47) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.PODCAST_SERIES.ordinal()] = 23;
            } catch (NoSuchFieldError e48) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.PODCAST_PODLIST.ordinal()] = 24;
            } catch (NoSuchFieldError e49) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.UNKNOWN.ordinal()] = 25;
            } catch (NoSuchFieldError e50) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.CACHED_MUSIC_PLAYLIST.ordinal()] = 26;
            } catch (NoSuchFieldError e51) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.KEPT_AND_CACHED_MUSIC_PLAYLIST.ordinal()] = 27;
            } catch (NoSuchFieldError e52) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALL_SIDELOADED.ordinal()] = 28;
            } catch (NoSuchFieldError e53) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SOUND_SEARCH_RESULT.ordinal()] = 29;
            } catch (NoSuchFieldError e54) {
            }
            int[] iArr5 = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr5;
            try {
                iArr5[Document.Type.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError e55) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError e56) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.RADIO.ordinal()] = 3;
            } catch (NoSuchFieldError e57) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.SITUATION.ordinal()] = 4;
            } catch (NoSuchFieldError e58) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ARTIST.ordinal()] = 5;
            } catch (NoSuchFieldError e59) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 6;
            } catch (NoSuchFieldError e60) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.VIDEO.ordinal()] = 7;
            } catch (NoSuchFieldError e61) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.BROWSE_CATEGORY.ordinal()] = 8;
            } catch (NoSuchFieldError e62) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_EPISODE.ordinal()] = 9;
            } catch (NoSuchFieldError e63) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_SERIES.ordinal()] = 10;
            } catch (NoSuchFieldError e64) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_PODLIST.ordinal()] = 11;
            } catch (NoSuchFieldError e65) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.GENRE.ordinal()] = 12;
            } catch (NoSuchFieldError e66) {
            }
            int[] iArr6 = new int[com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.values().length];
            $SwitchMap$com$google$wireless$android$skyjam$proto$log$client$PlayMusicLogClient$PlaylogMusicClientExtension$SignupEventInfo$DeviceSignupPageViewInfo$DeviceSignupStep = iArr6;
            try {
                iArr6[com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.IN_APP_BILLING.ordinal()] = 1;
            } catch (NoSuchFieldError e67) {
            }
            try {
                $SwitchMap$com$google$wireless$android$skyjam$proto$log$client$PlayMusicLogClient$PlaylogMusicClientExtension$SignupEventInfo$DeviceSignupPageViewInfo$DeviceSignupStep[com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.ALL_ACCESS_ACTIVATED.ordinal()] = 2;
            } catch (NoSuchFieldError e68) {
            }
            try {
                $SwitchMap$com$google$wireless$android$skyjam$proto$log$client$PlayMusicLogClient$PlaylogMusicClientExtension$SignupEventInfo$DeviceSignupPageViewInfo$DeviceSignupStep[com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.WOODSTOCK_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError e69) {
            }
        }
    }

    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadOwnerType translateTrackDownloadOwnerType(TrackOwner owner) {
        int i = AnonymousClass28.$SwitchMap$com$google$android$music$download$TrackOwner[owner.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadOwnerType.AUTO_CACHE;
                }
                return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadOwnerType.UNKNOWN_DOWNLOAD_OWNER_TYPE;
            }
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadOwnerType.KEEP_ON;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadOwnerType.MPLAYBACK;
    }

    private static void setTrackDownloadCommonFields(ContentIdentifier id, String remoteId, TrackOwner owner, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder downloadEventInfo) {
        downloadEventInfo.setDownloadContentType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadContentType.TRACK).setTrackId(id.toString()).setTrackRemoteId(remoteId).setDownloadOwnerType(translateTrackDownloadOwnerType(owner));
    }

    private static void setArtDownloadCommonFields(String url, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder downloadEventInfo) {
        downloadEventInfo.setDownloadContentType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.DownloadContentType.ART).setInitialHttpUrl(url);
    }

    private static void setDownloadCommonFields(int priority, int networkType, int networkSubtype, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.DownloadEventInfo.Builder downloadEventInfo) {
        downloadEventInfo.setDownloadPriority(priority).setNetworkType(translateNetworkType(networkType)).setNetworkSubtype(translateNetworkSubtype(networkSubtype));
    }

    private static boolean isAutoConnected(Context context) {
        return ((UiModeManager) context.getSystemService("uimode")).getCurrentModeType() == 3;
    }

    private com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Controller getController() {
        if (isAutoConnected(this.mContext)) {
            return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Controller.ANDROID_AUTO_CONTROLLER;
        }
        return com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Controller.DEFAULT;
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo fillCommonPlaybackErrorFields(final boolean isRemote, final long positionMillis, final com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer audioPlayer, final PlayerError.Type errorCode) {
        PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo playerEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo();
        playerEventInfo.playerEventType = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayerEventType.ERROR;
        playerEventInfo.isRemote = Boolean.valueOf(isRemote);
        playerEventInfo.audioPlayer = audioPlayer;
        playerEventInfo.controller = getController();
        playerEventInfo.playbackErrorInfo = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlaybackErrorInfo.newBuilder().setPlaybackPositionMillis((int) positionMillis).setPlaybackErrorCode(errorCode).setNetworkSpeedKbps(this.mNetworkBandwidthMonitor.getRecommendedBitrate()).setNetworkType(translateNetworkType(getNetworkType())).setNetworkSubtype(translateNetworkSubtype(getNetworkSubtype())).build();
        return playerEventInfo;
    }

    /* loaded from: classes2.dex */
    public static abstract class LogEventCacheEntry {
        public abstract MusicClientEvent getEvent();

        public abstract long getEventTimeMillis();

        public abstract PlayLoggingClient.ActiveExperiments getExperiments();

        public abstract PlaySystemHealthMetricProto.PlaySystemHealthMetric getSystemHealthMetric();

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            abstract LogEventCacheEntry autoBuild();

            public abstract Builder setEvent(MusicClientEvent event);

            public abstract Builder setEventTimeMillis(long eventTimeInMillis);

            public abstract Builder setExperiments(PlayLoggingClient.ActiveExperiments experiments);

            public abstract Builder setSystemHealthMetric(PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric);

            public LogEventCacheEntry build() {
                LogEventCacheEntry autoBuild = autoBuild();
                autoBuild.validate();
                return autoBuild;
            }
        }

        void validate() {
            if ((getEvent() == null && getSystemHealthMetric() == null) || (getEvent() != null && getSystemHealthMetric() != null)) {
                throw new ValidationException("Either the client event or the system health metric must be populated, but not both");
            }
        }

        public static Builder newBuilder() {
            return new AutoValue_MusicEventLogger_LogEventCacheEntry.Builder();
        }
    }
}
