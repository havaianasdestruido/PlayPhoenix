package com.google.android.music.playback2;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.api.MediaSessionConstants;
import com.google.android.music.api.MusicLinks;
import com.google.android.music.api.WhitelistManager;
import com.google.android.music.api.samsung.SamsungUtils;
import com.google.android.music.browse.MediaBrowserService;
import com.google.android.music.browse.MediaId;
import com.google.android.music.browse.MediaIdUtil;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.deeplink.PlayFromUriHelper;
import com.google.android.music.deeplink.UrlPlayAction;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.keepon.KeepOnDialogBuilder;
import com.google.android.music.keepon.models.KeepOnItem;
import com.google.android.music.keepon.models.KeepOnToggleResult;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.AllOnDeviceSongsList;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.navigation.OpenMetajamItemCallback;
import com.google.android.music.net.NetworkConnectivityManager;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.playback.MediaSessionUtil;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.search.VoiceActionHelper;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.Store;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PodcastUtils;
import com.google.android.music.utils.SearchHelper;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class MediaSessionCallback extends MediaSessionCompat.Callback implements KeepOnManager.ItemStateChangedListener {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private static final Collection<Integer> READY_TO_PLAY_STATES = Arrays.asList(2, 4);
    private final Service mContext;
    private final KeepOnManager mKeepOnManager;
    private Uri mLastPreparedUri;
    private final MediaButtonWakefulBroadcastReceiver mMediaButtonWakefulBroadcastReceiver;
    private final MediaSessionCompat mMediaSession;
    private final MediaSessionManager mMediaSessionManager;
    private final MusicCloud mMusicCloud;
    private final MusicEventLogger mMusicEventLogger;
    private final MusicPreferences mMusicPreferences;
    private final NetworkConnectivityManager mNetworkConnectivityManager;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private final NetworkPolicyMonitor mNetworkPolicyMonitor;
    private final PlaybackManager mPlaybackManager;
    private List<String> mPreviousPendingKeepOnItems;
    private final boolean mRemotePlaybackControlEnabled;
    private SearchHelper mSearchHelper;
    private final Store mStore;
    private VoiceActionHelper mVoiceActionHelper;
    private final Object mPendingKeepOnItemsLock = new Object();
    private List<String> mCurrentPendingKeepOnItems = new ArrayList(1);
    private final TagNormalizer mTagNormalizer = TagNormalizer.getDefaultInstance();

    /* loaded from: classes2.dex */
    private class KeepOnToggleCallback implements KeepOnManager.ToggleCallback {
        private final String mCanonicalId;

        private KeepOnToggleCallback(String canonicalId) {
            this.mCanonicalId = canonicalId;
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.ToggleCallback
        public void onSuccess(KeepOnToggleResult.Success successDetails) {
            if (MediaSessionCallback.LOGV) {
                Log.v("MediaSessionCallback", "ToggleCallback onSuccess");
            }
            int i = 0;
            String informationalMessage = successDetails.informationalMessage();
            MediaSessionCallback.this.mNetworkConnectivityManager.requestNetworkBlocking();
            try {
                if (successDetails.itemState().getIsPinned() && !MediaSessionCallback.this.mNetworkPolicyMonitor.isDownloadingAvailable()) {
                    i = 1;
                    informationalMessage = KeepOnDialogBuilder.getDownloadLaterText(MediaSessionCallback.this.mContext, MediaSessionCallback.this.mMusicPreferences.isOfflineDLOnlyOnWifi());
                }
                MediaSessionCallback.this.mNetworkConnectivityManager.releaseNetwork();
                MediaSessionCompat mediaSessionCompat = MediaSessionCallback.this.mMediaSession;
                if (mediaSessionCompat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt(MediaSessionConstants.EXTRA_DOWNLOAD_RESPONSE_CODE, i);
                    bundle.putString(MediaSessionConstants.EXTRA_CANONICAL_ID, this.mCanonicalId);
                    bundle.putString(MediaSessionConstants.EXTRA_ERROR_MESSAGE, informationalMessage);
                    mediaSessionCompat.sendSessionEvent(MediaSessionConstants.EVENT_DOWNLOAD_SELECTION_RESPONSE, bundle);
                }
            } catch (Throwable th) {
                MediaSessionCallback.this.mNetworkConnectivityManager.releaseNetwork();
                throw th;
            }
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.ToggleCallback
        public void onError(KeepOnToggleResult.Error errorDetails) {
            int errorCode = errorDetails.errorCode();
            StringBuilder sb = new StringBuilder(34);
            sb.append("ToggleCallback onError ");
            sb.append(errorCode);
            Log.e("MediaSessionCallback", sb.toString());
            MediaSessionCompat mediaSessionCompat = MediaSessionCallback.this.mMediaSession;
            if (mediaSessionCompat != null) {
                Bundle bundle = new Bundle();
                bundle.putInt(MediaSessionConstants.EXTRA_DOWNLOAD_RESPONSE_CODE, 2);
                bundle.putString(MediaSessionConstants.EXTRA_CANONICAL_ID, this.mCanonicalId);
                bundle.putString(MediaSessionConstants.EXTRA_ERROR_MESSAGE, errorDetails.errorMessage());
                mediaSessionCompat.sendSessionEvent(MediaSessionConstants.EVENT_DOWNLOAD_SELECTION_RESPONSE, bundle);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class PlayFromUriHandler implements PlayFromUriHelper.Callback {
        public PlayFromUriHandler() {
        }

        @Override // com.google.android.music.deeplink.PlayFromUriHelper.Callback
        public void onUriProcessed(final UrlPlayAction.Result result) {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(result);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
                sb.append("onUriProcessed, result = ");
                sb.append(valueOf);
                Log.d("MediaSessionCallback", sb.toString());
            }
            MediaSessionCallback.this.playSongListOrMixDescriptor(result.getSongList(), result.getMixDescriptor(), result.getPlayWhenReady());
        }

        @Override // com.google.android.music.deeplink.PlayFromUriHelper.Callback
        public void onUriProcessedWithError(Uri uri) {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
            sb.append("onUriProcessedWithError, uri = ");
            sb.append(valueOf);
            Log.w("MediaSessionCallback", sb.toString());
            MediaSessionCallback.this.mMediaSessionManager.setErrorPlaystate(MediaSessionCallback.this.mContext.getString(R.string.playback_failed));
        }
    }

    public MediaSessionCallback(Service context, MediaSessionManager mediaSessionManager, PlaybackManager playbackManager, MusicPreferences musicPreferences, KeepOnManager keepOnManager, MediaSessionCompat mediaSession, MusicEventLogger logger, Store store, MediaButtonWakefulBroadcastReceiver receiver, MusicCloud musicCloud) {
        this.mContext = context;
        this.mMediaSessionManager = mediaSessionManager;
        this.mPlaybackManager = playbackManager;
        this.mMusicPreferences = musicPreferences;
        this.mRemotePlaybackControlEnabled = Gservices.getBoolean(context.getContentResolver(), "music_enable_rcc_playback_position", true);
        this.mKeepOnManager = keepOnManager;
        this.mMediaSession = mediaSession;
        this.mNetworkPolicyMonitor = Factory.getNetworkPolicyMonitor(this.mContext);
        this.mNetworkConnectivityManager = Factory.getNetworkConnectivityManager(this.mContext);
        this.mNetworkConnectivityMonitor = Factory.getNetworkConnectivityMonitor(this.mContext);
        this.mMusicEventLogger = logger;
        this.mStore = store;
        this.mMediaButtonWakefulBroadcastReceiver = receiver;
        this.mMusicCloud = musicCloud;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onCommand(String command, Bundle extras, ResultReceiver cb) {
        super.onCommand(command, extras, cb);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public boolean onMediaButtonEvent(Intent mediaButtonEvent) {
        if (LOGV) {
            String valueOf = String.valueOf(mediaButtonEvent);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
            sb.append("onMediaButtonEvent: ");
            sb.append(valueOf);
            Log.v("MediaSessionCallback", sb.toString());
        }
        this.mMediaButtonWakefulBroadcastReceiver.onReceive(this.mContext, mediaButtonEvent);
        return true;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlay() {
        if (LOGV) {
            Log.v("MediaSessionCallback", "onPlay");
        }
        if (this.mPlaybackManager.getState() != 3) {
            this.mPlaybackManager.start();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPause() {
        if (LOGV) {
            Log.v("MediaSessionCallback", "onPause");
        }
        this.mPlaybackManager.pause();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSkipToNext() {
        if (LOGV) {
            Log.v("MediaSessionCallback", "onSkipToNext");
        }
        this.mPlaybackManager.nextExternal();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSkipToPrevious() {
        if (LOGV) {
            Log.v("MediaSessionCallback", "onSkipToPrevious");
        }
        this.mPlaybackManager.previous();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onStop() {
        if (LOGV) {
            Log.v("MediaSessionCallback", "onStop");
        }
        this.mPlaybackManager.stop();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSeekTo(long pos) {
        if (LOGV) {
            boolean z = this.mRemotePlaybackControlEnabled;
            StringBuilder sb = new StringBuilder(53);
            sb.append("onSeekTo: pos=");
            sb.append(pos);
            sb.append(" seek enabled=");
            sb.append(z);
            Log.v("MediaSessionCallback", sb.toString());
        }
        if (isActionSupported(256L)) {
            if (this.mRemotePlaybackControlEnabled) {
                this.mPlaybackManager.seek(pos);
            }
        } else if (this.mPlaybackManager.isWoodstockMode()) {
            this.mMediaSessionManager.setNonFatalError(4, null);
        } else {
            this.mMediaSessionManager.setNonFatalError(2, null);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSkipToQueueItem(final long id) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(42);
            sb.append("onSkipToQueueItem: id=");
            sb.append(id);
            Log.v("MediaSessionCallback", sb.toString());
        }
        this.mMediaSessionManager.skipToQueueItem(id);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSetRepeatMode(int repeatMode) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(39);
            sb.append("onSetRepeatMode: repeatMode=");
            sb.append(repeatMode);
            Log.v("MediaSessionCallback", sb.toString());
        }
        int mapPlaybackStateRepeatToPlaybackServiceRepeat = MediaSessionUtil.mapPlaybackStateRepeatToPlaybackServiceRepeat(repeatMode);
        if (mapPlaybackStateRepeatToPlaybackServiceRepeat == -1) {
            repeatMode = 0;
            mapPlaybackStateRepeatToPlaybackServiceRepeat = 0;
        }
        this.mPlaybackManager.setRepeatMode(mapPlaybackStateRepeatToPlaybackServiceRepeat);
        this.mMediaSession.setRepeatMode(repeatMode);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSetShuffleMode(int shuffleMode) {
        super.onSetShuffleMode(shuffleMode);
        if (LOGV) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("onSetShuffleMode: shuffleMode=");
            sb.append(shuffleMode);
            Log.v("MediaSessionCallback", sb.toString());
        }
        this.mMusicEventLogger.logMediaSessionEvent(getCallingPackage(), PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.TOGGLE_SHUFFLE);
        int mapPlaybackStateShuffleToPlaybackServiceShuffle = MediaSessionUtil.mapPlaybackStateShuffleToPlaybackServiceShuffle(shuffleMode);
        if (mapPlaybackStateShuffleToPlaybackServiceShuffle != -1) {
            this.mPlaybackManager.setShuffleMode(mapPlaybackStateShuffleToPlaybackServiceShuffle);
            this.mMediaSession.setShuffleMode(shuffleMode);
            return;
        }
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("shuffleMode=");
        sb2.append(shuffleMode);
        sb2.append(" is not supported.");
        Log.w("MediaSessionCallback", sb2.toString());
        this.mPlaybackManager.setShuffleMode(0);
        this.mMediaSession.setShuffleMode(0);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onCustomAction(final String action, final Bundle extras) {
        String string;
        if (LOGV) {
            String valueOf = String.valueOf(action);
            Log.v("MediaSessionCallback", valueOf.length() != 0 ? "onCustomAction: action=".concat(valueOf) : new String("onCustomAction: action="));
        }
        String callingPackage = getCallingPackage();
        char c = 65535;
        switch (action.hashCode()) {
            case -1944317291:
                if (action.equals(MediaSessionConstants.ACTION_SELECT_FOR_DOWNLOAD)) {
                    c = '\b';
                    break;
                }
                break;
            case -1861748789:
                if (action.equals(MediaSessionConstants.ACTION_SHUFFLE_REPEAT)) {
                    c = 7;
                    break;
                }
                break;
            case -1692238526:
                if (action.equals("podcast_back")) {
                    c = 5;
                    break;
                }
                break;
            case -1529481426:
                if (action.equals("com.samsung.android.bt.AVRCP")) {
                    c = 6;
                    break;
                }
                break;
            case -1524962850:
                if (action.equals("start_radio")) {
                    c = 3;
                    break;
                }
                break;
            case -1117280700:
                if (action.equals("thumbs_down")) {
                    c = 1;
                    break;
                }
                break;
            case -54583816:
                if (action.equals("podcast_fwd")) {
                    c = 4;
                    break;
                }
                break;
            case 1330679997:
                if (action.equals("thumbs_up")) {
                    c = 0;
                    break;
                }
                break;
            case 1818962804:
                if (action.equals(MediaSessionConstants.ACTION_DESELECT_FOR_DOWNLOAD)) {
                    c = '\t';
                    break;
                }
                break;
            case 2072332025:
                if (action.equals("shuffle")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.mMusicEventLogger.logMediaSessionEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.THUMBS_UP);
                this.mPlaybackManager.setRatingByButton(5);
                return;
            case 1:
                this.mMusicEventLogger.logMediaSessionEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.THUMBS_DOWN);
                this.mPlaybackManager.setRatingByButton(1);
                return;
            case 2:
                this.mMusicEventLogger.logMediaSessionEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.TOGGLE_SHUFFLE);
                this.mPlaybackManager.toggleShuffleMode();
                return;
            case 3:
                this.mMusicEventLogger.logMediaSessionEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.START_RADIO);
                extras.setClassLoader(MixDescriptor.class.getClassLoader());
                MixDescriptor mixDescriptor = (MixDescriptor) IntentUtils.getParcelable(extras, "mix_description");
                if (mixDescriptor != null) {
                    this.mPlaybackManager.startRadio(mixDescriptor, true);
                    return;
                }
                Log.w("MediaSessionCallback", "Failed to get mix descriptor.");
                if (this.mMusicPreferences.displayRadioAsInstantMix()) {
                    string = this.mContext.getResources().getString(R.string.prepare_instant_mix_failed_free);
                } else {
                    string = this.mContext.getResources().getString(R.string.prepare_instant_mix_failed_paid);
                }
                this.mMediaSessionManager.setErrorPlaystate(string);
                return;
            case 4:
                this.mMusicEventLogger.logMediaSessionEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.PODCAST_FWD);
                this.mPlaybackManager.relativeSeek(PodcastUtils.SKIP_FWD_MS);
                return;
            case 5:
                this.mMusicEventLogger.logMediaSessionEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.PODCAST_BACK);
                this.mPlaybackManager.relativeSeek(PodcastUtils.SKIP_BACK_MS);
                return;
            case 6:
                this.mMusicEventLogger.logMediaSessionEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.SAMSUNG_AVRCP);
                handleSamsungShuffleRepeat(extras);
                return;
            case 7:
                handleShuffleRepeat(extras);
                return;
            case '\b':
                if (!isWhitelistedForDownload(callingPackage)) {
                    this.mMusicEventLogger.logMediaSessionAccessDeniedEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.SELECT_FOR_DOWNLOAD);
                    return;
                }
                this.mMusicEventLogger.logMediaSessionEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.SELECT_FOR_DOWNLOAD);
                if (Feature.get().isMbsDownloadEnabled()) {
                    String string2 = extras.getString(MediaSessionConstants.EXTRA_MEDIA_ID);
                    String string3 = extras.getString(MediaSessionConstants.EXTRA_CANONICAL_ID);
                    if (TextUtils.isEmpty(string3)) {
                        Log.w("MediaSessionCallback", String.valueOf(action).concat(" : Canonical ID is null, no updates will be sent"));
                    }
                    SongList songList = getSongList(string2, action);
                    if (songList == null) {
                        Log.e("MediaSessionCallback", String.valueOf(action).concat(" failed: MediaId could not be converted to SongList"));
                        return;
                    } else {
                        this.mKeepOnManager.pinSongList(songList, true, new KeepOnToggleCallback(string3));
                        return;
                    }
                }
                return;
            case '\t':
                if (!isWhitelistedForDownload(callingPackage)) {
                    this.mMusicEventLogger.logMediaSessionAccessDeniedEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.DESELECT_FOR_DOWNLOAD);
                    return;
                }
                this.mMusicEventLogger.logMediaSessionEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.DESELECT_FOR_DOWNLOAD);
                if (Feature.get().isMbsDownloadEnabled()) {
                    String string4 = extras.getString(MediaSessionConstants.EXTRA_MEDIA_ID);
                    String string5 = extras.getString(MediaSessionConstants.EXTRA_CANONICAL_ID);
                    if (TextUtils.isEmpty(string5)) {
                        Log.w("MediaSessionCallback", String.valueOf(action).concat(" : Canonical ID is null, no updates will be sent"));
                    }
                    SongList songList2 = getSongList(string4, action);
                    if (songList2 == null) {
                        Log.e("MediaSessionCallback", String.valueOf(action).concat(" failed: MediaId could not be converted to SongList"));
                        return;
                    } else {
                        this.mKeepOnManager.unpinSongList(songList2, true, new KeepOnToggleCallback(string5));
                        return;
                    }
                }
                return;
            default:
                this.mMusicEventLogger.logMediaSessionEvent(callingPackage, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.UNKNOWN_CUSTOM_ACTION);
                String valueOf2 = String.valueOf(action);
                Log.w("MediaSessionCallback", valueOf2.length() != 0 ? "Unhandled custom action ".concat(valueOf2) : new String("Unhandled custom action "));
                return;
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlayFromMediaId(final String id, Bundle extras) {
        if (LOGV) {
            String valueOf = String.valueOf(id);
            Log.v("MediaSessionCallback", valueOf.length() != 0 ? "onPlayFromMediaId: ".concat(valueOf) : new String("onPlayFromMediaId: "));
        }
        this.mMusicEventLogger.logMediaSessionEvent(getCallingPackage(), PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.PLAY_FROM_MEDIA_ID);
        MediaId parseFromExportString = MediaId.parseFromExportString(id);
        if (parseFromExportString == null) {
            Log.e("MediaSessionCallback", "Failed to parse MediaId");
        } else if (extras == null) {
            playMediaId(parseFromExportString, isMediaSessionShuffled());
        } else if (extras.getBoolean(MediaSessionConstants.EXTRA_START_RADIO, false)) {
            startRadioFromMediaId(parseFromExportString);
        } else {
            playMediaId(parseFromExportString, extras.getBoolean(MediaSessionConstants.EXTRA_PLAY_SHUFFLED, isMediaSessionShuffled()));
        }
    }

    @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemStateChangedListener
    public void allItemStateInvalidated() {
        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.playback2.MediaSessionCallback.1
            @Override // java.lang.Runnable
            public void run() {
                List<KeepOnItem> pendingKeepOnItems = MediaSessionCallback.this.mStore.getPendingKeepOnItems();
                synchronized (MediaSessionCallback.this.mPendingKeepOnItemsLock) {
                    MediaSessionCallback.this.mPreviousPendingKeepOnItems = MediaSessionCallback.this.mCurrentPendingKeepOnItems;
                    MediaSessionCallback.this.mCurrentPendingKeepOnItems = new ArrayList(pendingKeepOnItems.size());
                    CanonicalIdConverter canonicalIdConverter = new CanonicalIdConverter(MediaSessionCallback.this.mContext, MediaSessionCallback.this.mTagNormalizer);
                    for (KeepOnItem keepOnItem : pendingKeepOnItems) {
                        String canonicalIdFromKeepOnItem = canonicalIdConverter.getCanonicalIdFromKeepOnItem(keepOnItem.getItem());
                        if (!TextUtils.isEmpty(canonicalIdFromKeepOnItem)) {
                            MediaSessionCallback.this.mCurrentPendingKeepOnItems.add(canonicalIdFromKeepOnItem);
                        } else if (MediaSessionCallback.LOGV) {
                            String valueOf = String.valueOf(keepOnItem);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
                            sb.append("Could not get canonical ID for ");
                            sb.append(valueOf);
                            Log.w("MediaSessionCallback", sb.toString());
                        }
                    }
                    MediaSessionCompat mediaSessionCompat = MediaSessionCallback.this.mMediaSession;
                    if (mediaSessionCompat != null && !MediaSessionCallback.this.mPreviousPendingKeepOnItems.isEmpty()) {
                        Bundle bundle = new Bundle();
                        bundle.putStringArrayList(MediaSessionConstants.EXTRA_CANONICAL_IDS, new ArrayList<>(MediaSessionCallback.this.mPreviousPendingKeepOnItems));
                        mediaSessionCompat.sendSessionEvent(MediaSessionConstants.ACTION_UPDATE_MEDIA_ITEMS, bundle);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playMediaId(final MediaId mediaId, boolean playShuffled) {
        MixDescriptor forRemoteSeed;
        int queuePosition;
        int type = mediaId.getType();
        if (type == 5) {
            MixDescriptor.Type mixDescriptorSeedType = MusicContent.RadioStations.getMixDescriptorSeedType(Integer.parseInt(mediaId.getExtData()));
            if (mediaId.getLocalId() != -1 && !mixDescriptorSeedType.isPersistentSeed()) {
                forRemoteSeed = MixDescriptor.builder().setLocalRadioId(mediaId.getLocalId()).setRemoteSeedId(mediaId.getExtId()).setType(mixDescriptorSeedType).setName(mediaId.getName()).build();
            } else {
                forRemoteSeed = MixDescriptor.forRemoteSeed(mediaId.getExtId(), mixDescriptorSeedType, mediaId.getName(), null, true, null);
            }
            this.mPlaybackManager.startRadio(forRemoteSeed, true);
            return;
        }
        if (type != 6) {
            if (type == 7) {
                this.mMediaSessionManager.skipToQueueItem(mediaId.getLocalId());
                return;
            }
            if (type == 10) {
                queuePosition = mediaId.getQueuePosition();
            } else if (type == 13) {
                playMostRecent(playShuffled);
                return;
            } else if (type != 14) {
                queuePosition = 0;
            }
            SongList songList = MediaIdUtil.getSongList(mediaId, this.mContext);
            if (songList != null) {
                this.mPlaybackManager.playSongList(songList, queuePosition, playShuffled, false, true);
                return;
            }
            String valueOf = String.valueOf(mediaId);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 40);
            sb.append("Failed to create SongList for media id: ");
            sb.append(valueOf);
            Log.e("MediaSessionCallback", sb.toString());
            setGenericError();
            return;
        }
        if (this.mMusicPreferences.isDownloadedOnlyMode()) {
            this.mPlaybackManager.playSongList(new AllOnDeviceSongsList(0), 0, true, false, true);
            return;
        }
        this.mPlaybackManager.startRadio(MixDescriptor.forImFeelingLuckyRadio(this.mContext), true);
    }

    private void startRadioFromMediaId(final MediaId mediaId) {
        long j;
        MixDescriptor.Type seedType = MediaIdUtil.getSeedType(mediaId.getType());
        if (seedType != null) {
            String metajamId = mediaId.getMetajamId();
            if (metajamId == null) {
                metajamId = mediaId.getExtData();
            }
            if (AnonymousClass5.$SwitchMap$com$google$android$music$mix$MixDescriptor$Type[seedType.ordinal()] == 1) {
                if (metajamId == null && mediaId.getExtId() != null) {
                    metajamId = mediaId.getExtId();
                }
                j = -1;
            } else {
                j = mediaId.getLocalId();
            }
            this.mPlaybackManager.startRadio(MixDescriptor.builder().setLocalSeedId(j).setRemoteSeedId(metajamId).setType(seedType).setName(mediaId.getName()).build(), true);
            return;
        }
        String valueOf = String.valueOf(mediaId);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 45);
        sb.append("Failed to create MixDescriptor for media id: ");
        sb.append(valueOf);
        Log.e("MediaSessionCallback", sb.toString());
        setGenericError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.playback2.MediaSessionCallback$5  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$mix$MixDescriptor$Type;

        static {
            int[] iArr = new int[MixDescriptor.Type.values().length];
            $SwitchMap$com$google$android$music$mix$MixDescriptor$Type = iArr;
            try {
                iArr[MixDescriptor.Type.PLAYLIST_SEED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    private void setGenericError() {
        this.mMediaSessionManager.setErrorPlaystate(this.mContext.getString(R.string.playback_failed_title));
    }

    private void playMostRecent(final boolean playShuffled) {
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.playback2.MediaSessionCallback.2
            @Override // java.lang.Runnable
            public void run() {
                Uri.Builder buildUpon = MusicContent.Recent.CONTENT_URI.buildUpon();
                buildUpon.appendQueryParameter("limit", Integer.toString(1));
                try {
                    ColumnIndexableCursor safeQuery = MusicUtils.safeQuery(MediaSessionCallback.this.mContext, buildUpon.build(), new String[]{"_id", "album_id", "album_name", "StoreAlbumId", "album_artist_id", "album_artist", "album_art", "ArtistMetajamId", "artworkUrl", "playlist_id", "playlist_name", "playlist_type", "playlist_share_token", "playlist_art_url", "playlist_owner_name", "radio_seed_source_id", "radio_seed_source_type", "radio_source_id", "radio_id", "radio_name", "radio_art", "RecentReason", "hasLocal", "radio_is_in_library", "radio_art_composite_square", "radio_art_composite_wide", "series_metajam_id", "series_title", "series_author", "series_art", "podlist_metajam_id", "podlist_title", "podlist_composite_art_square", "radio_byline_text", "radio_content_category"}, null, null, null, true, true);
                    if (safeQuery.moveToFirst()) {
                        MediaSessionCallback.this.playMediaId(MediaIdUtil.getRecentMediaItem(MediaSessionCallback.this.mContext, MediaSessionCallback.this.mTagNormalizer, safeQuery, MediaSessionCallback.this.mMusicPreferences, false).mediaId(), playShuffled);
                    } else {
                        Log.w("MediaSessionCallback", "No most recent item to play");
                    }
                } catch (MusicUtils.QueryException e) {
                    Log.w("MediaSessionCallback", "Could not play most recent item", e);
                }
            }
        });
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlayFromSearch(final String query, final Bundle extras) {
        if (LOGV) {
            String bundleToString = DebugUtils.bundleToString(extras);
            StringBuilder sb = new StringBuilder(String.valueOf(query).length() + 29 + String.valueOf(bundleToString).length());
            sb.append("onPlayFromSearch: ");
            sb.append(query);
            sb.append(", extras = ");
            sb.append(bundleToString);
            Log.v("MediaSessionCallback", sb.toString());
        }
        this.mMusicEventLogger.logMediaSessionEvent(getCallingPackage(), PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.MediaSessionEventInfo.MediaSessionEventType.PLAY_FROM_SEARCH);
        if (!extras.containsKey("query")) {
            extras.putString("query", query);
        }
        String string = extras.getString("KEY_DEEPLINK", null);
        if (TextUtils.isEmpty(string)) {
            processVoiceAction(query, extras);
            return;
        }
        final Uri parse = Uri.parse(string);
        if (LOGV) {
            String valueOf = String.valueOf(parse);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 40);
            sb2.append("process 'playFromSearch' deeplink uri = ");
            sb2.append(valueOf);
            Log.d("MediaSessionCallback", sb2.toString());
        }
        SearchHelper searchHelper = new SearchHelper(this.mContext);
        this.mSearchHelper = searchHelper;
        searchHelper.handleDeeplink(parse, new SearchHelper.SearchCallback() { // from class: com.google.android.music.playback2.MediaSessionCallback.3
            @Override // com.google.android.music.utils.SearchHelper.SearchCallback
            public void onSearchComplete(int code, SongList songList, MixDescriptor mix) {
                if (1 == code && songList != null) {
                    if (MediaSessionCallback.LOGV) {
                        String valueOf2 = String.valueOf(songList);
                        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 34);
                        sb3.append("Start 'playFromSearch' songList = ");
                        sb3.append(valueOf2);
                        Log.d("MediaSessionCallback", sb3.toString());
                    }
                    MediaSessionCallback.this.mPlaybackManager.playSongList(songList, 0, false, false, true);
                } else if (1 == code && mix != null) {
                    if (MediaSessionCallback.LOGV) {
                        String valueOf3 = String.valueOf(mix);
                        StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf3).length() + 31);
                        sb4.append("Start 'playFromSearch' radio = ");
                        sb4.append(valueOf3);
                        Log.d("MediaSessionCallback", sb4.toString());
                    }
                    MediaSessionCallback.this.mPlaybackManager.startRadio(mix, true);
                } else if (2 == code) {
                    if (MediaSessionCallback.LOGV) {
                        String valueOf4 = String.valueOf(parse);
                        StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf4).length() + 37);
                        sb5.append("No result for 'playFromSearch' uri = ");
                        sb5.append(valueOf4);
                        Log.d("MediaSessionCallback", sb5.toString());
                    }
                    MediaSessionCallback.this.processVoiceAction(query, extras);
                }
            }
        });
    }

    private boolean isWhitelistedForDownload(String pkgName) {
        if (Build.VERSION.SDK_INT <= 23) {
            if (LOGV) {
                int i = Build.VERSION.SDK_INT;
                StringBuilder sb = new StringBuilder(75);
                sb.append("Failed to check whitelist: Must be on API 24+. Current version: ");
                sb.append(i);
                Log.v("MediaSessionCallback", sb.toString());
                return false;
            }
            return false;
        }
        return new WhitelistManager(this.mContext).isWhitelistedForDownloadActions(pkgName);
    }

    private String getCallingPackage() {
        MediaSessionCompat mediaSessionCompat = this.mMediaSession;
        if (mediaSessionCompat != null) {
            return mediaSessionCompat.getCallingPackage();
        }
        return null;
    }

    private SongList getSongList(String mediaIdString, String action) {
        if (TextUtils.isEmpty(mediaIdString)) {
            Log.e("MediaSessionCallback", String.valueOf(action).concat(" failed: MediaId is empty"));
            return null;
        }
        MediaId parseFromExportString = MediaId.parseFromExportString(mediaIdString);
        if (parseFromExportString == null) {
            Log.e("MediaSessionCallback", String.valueOf(action).concat(" failed: invalid MediaId"));
            return null;
        }
        return MediaIdUtil.getSongList(parseFromExportString, this.mContext);
    }

    private void handleSamsungShuffleRepeat(final Bundle extras) {
        if (extras == null) {
            return;
        }
        if (LOGV) {
            int i = extras.getInt("repeat");
            int i2 = extras.getInt("shuffle");
            StringBuilder sb = new StringBuilder(74);
            sb.append("Received shuffle/repeat from Samsung shuffle=");
            sb.append(i2);
            sb.append("repeat=");
            sb.append(i);
            Log.v("MediaSessionCallback", sb.toString());
        }
        int repeatModeFromBundle = SamsungUtils.getRepeatModeFromBundle(extras, "MediaSessionCallback");
        if (repeatModeFromBundle != -1) {
            this.mPlaybackManager.setRepeatMode(repeatModeFromBundle);
        }
        int shuffleModeFromBundle = SamsungUtils.getShuffleModeFromBundle(extras, "MediaSessionCallback");
        if (shuffleModeFromBundle != -1) {
            this.mPlaybackManager.setShuffleMode(shuffleModeFromBundle);
        }
    }

    private void handleShuffleRepeat(final Bundle extras) {
        if (extras == null) {
            return;
        }
        if (extras.containsKey(MediaSessionConstants.EXTRA_SHUFFLE_MODE)) {
            this.mPlaybackManager.setShuffleMode(MediaSessionUtil.mapMediaSessionShuffleToPlaybackServiceShuffle(extras.getInt(MediaSessionConstants.EXTRA_SHUFFLE_MODE)));
        }
        if (extras.containsKey(MediaSessionConstants.EXTRA_REPEAT_MODE)) {
            this.mPlaybackManager.setRepeatMode(MediaSessionUtil.mapMediaSessionRepeatToPlaybackServiceRepeat(extras.getInt(MediaSessionConstants.EXTRA_REPEAT_MODE)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processVoiceAction(final String query, final Bundle extras) {
        VoiceActionHelper voiceActionHelper = this.mVoiceActionHelper;
        if (voiceActionHelper != null) {
            voiceActionHelper.cancelSearch();
        }
        this.mVoiceActionHelper = new VoiceActionHelper(this.mContext, this.mMusicPreferences, this.mMusicCloud, this.mNetworkPolicyMonitor);
        this.mVoiceActionHelper.processVoiceQuery(VoiceActionHelper.VoiceQuery.newBuilder().query(query).extras(extras).searchCallback(new VoiceActionHelper.SearchCallback() { // from class: com.google.android.music.playback2.MediaSessionCallback.4
            @Override // com.google.android.music.search.VoiceActionHelper.SearchCallback
            public void onSearchComplete(int code, SongList songList, MixDescriptor mix) {
                if (MediaSessionCallback.LOGV) {
                    StringBuilder sb = new StringBuilder(28);
                    sb.append("onSearchComplete ");
                    sb.append(code);
                    Log.d("MediaSessionCallback", sb.toString());
                }
                if (code == -1) {
                    MediaSessionCallback.this.mVoiceActionHelper.playIFL();
                } else if (code == 0) {
                    Log.w("MediaSessionCallback", "Cannot play from search No results");
                    MediaSessionCallback.this.mMediaSessionManager.setErrorPlaystate(MediaSessionCallback.this.mContext.getString(R.string.no_search_results));
                } else if (code == 1 || code == 2) {
                    MediaSessionCallback.this.playSongListOrMixDescriptor(songList, mix, true);
                }
            }
        }).mode(0).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playSongListOrMixDescriptor(final SongList songList, final MixDescriptor mix, final boolean playWhenReady) {
        MusicUtils.runAsync(new Runnable(this, songList, mix, playWhenReady) { // from class: com.google.android.music.playback2.MediaSessionCallback$$Lambda$0
            private final MediaSessionCallback arg$1;
            private final SongList arg$2;
            private final MixDescriptor arg$3;
            private final boolean arg$4;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = songList;
                this.arg$3 = mix;
                this.arg$4 = playWhenReady;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$playSongListOrMixDescriptor$0$MediaSessionCallback(this.arg$2, this.arg$3, this.arg$4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015b  */
    /* renamed from: playSongListOrMixDescriptorSync */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void lambda$playSongListOrMixDescriptor$0$MediaSessionCallback(final com.google.android.music.medialist.SongList r13, final com.google.android.music.mix.MixDescriptor r14, final boolean r15) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.playback2.MediaSessionCallback.lambda$playSongListOrMixDescriptor$0$MediaSessionCallback(com.google.android.music.medialist.SongList, com.google.android.music.mix.MixDescriptor, boolean):void");
    }

    private boolean canFreeUserPlayAnyTracksByArtist(SongList songList) {
        return (songList instanceof ArtistSongList) && countUserOwnedTracksByArtist(songList.getArtistId(this.mContext)) > 0;
    }

    private int countUserOwnedTracksByArtist(long artistId) {
        int i = 0;
        if (artistId <= 0) {
            return 0;
        }
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, ArtistContract.getAudioByArtistUri(artistId, null).buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_ALL).build(), new String[]{"count(*)"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    i = query.getInt(0);
                }
            } catch (Throwable th) {
                if (query != null) {
                    try {
                        query.close();
                    } catch (Throwable th2) {
                        ThrowableExtension.addSuppressed(th, th2);
                    }
                }
                throw th;
            }
        }
        if (query != null) {
            query.close();
        }
        return i;
    }

    private MixDescriptor convertArtistSongListToRadio(SongList songList) {
        if (songList instanceof ArtistSongList) {
            ArtistSongList artistSongList = (ArtistSongList) songList;
            MixDescriptor forRemoteSeed = MixDescriptor.forRemoteSeed(artistSongList.getArtistMetajamId(this.mContext), MixDescriptor.Type.ARTIST_SEED, songList.getName(this.mContext), artistSongList.getArtUrl(this.mContext), false, null);
            String valueOf = String.valueOf(forRemoteSeed);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33);
            sb.append("Replaced ArtistSongList with mix=");
            sb.append(valueOf);
            Log.i("MediaSessionCallback", sb.toString());
            return forRemoteSeed;
        } else if (songList instanceof NautilusArtistSongList) {
            NautilusArtistSongList nautilusArtistSongList = (NautilusArtistSongList) songList;
            MixDescriptor forRemoteSeed2 = MixDescriptor.forRemoteSeed(nautilusArtistSongList.getNautilusId(), MixDescriptor.Type.ARTIST_SEED, songList.getName(this.mContext), nautilusArtistSongList.getAlbumArtUrl(this.mContext), false, null);
            String valueOf2 = String.valueOf(forRemoteSeed2);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 41);
            sb2.append("Replaced NautilusArtistSongList with mix=");
            sb2.append(valueOf2);
            Log.i("MediaSessionCallback", sb2.toString());
            return forRemoteSeed2;
        } else {
            String valueOf3 = String.valueOf(songList.getClass());
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 25);
            sb3.append("Unexpected songList type=");
            sb3.append(valueOf3);
            Log.i("MediaSessionCallback", sb3.toString());
            return null;
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSetRating(RatingCompat rating) {
        this.mMediaSessionManager.setRating(rating);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPrepareFromUri(Uri uri, Bundle extras) {
        if (LOGV) {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
            sb.append("onPrepareFromUri, uri = ");
            sb.append(valueOf);
            Log.d("MediaSessionCallback", sb.toString());
        }
        this.mPlaybackManager.pause();
        this.mLastPreparedUri = uri;
        handlePlayFromUriRequest(uri, false);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlayFromUri(final Uri uri, Bundle extras) {
        if (LOGV) {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
            sb.append("onPlayFromUri, uri = ");
            sb.append(valueOf);
            Log.d("MediaSessionCallback", sb.toString());
        }
        Uri uri2 = this.mLastPreparedUri;
        if (uri2 != null && uri2.equals(uri)) {
            if (READY_TO_PLAY_STATES.contains(Integer.valueOf(this.mPlaybackManager.getState()))) {
                if (LOGV) {
                    int state = this.mPlaybackManager.getState();
                    StringBuilder sb2 = new StringBuilder(72);
                    sb2.append("onPlayFromUri: URI already prepared starting playback. state=");
                    sb2.append(state);
                    Log.d("MediaSessionCallback", sb2.toString());
                }
                onPlay();
                this.mLastPreparedUri = null;
                return;
            } else if (LOGV) {
                int state2 = this.mPlaybackManager.getState();
                StringBuilder sb3 = new StringBuilder(76);
                sb3.append("onPlayFromUri: reloading anyway, preparation not finished. state=");
                sb3.append(state2);
                Log.d("MediaSessionCallback", sb3.toString());
            }
        }
        this.mLastPreparedUri = null;
        if (MediaBrowserService.isTvUiMode(this.mContext.getResources())) {
            List<String> pathSegments = uri.getPathSegments();
            if (TextUtils.equals(MediaSessionConstants.AUDIO_PREVIEW_CONTENT, uri.getScheme()) && TextUtils.equals(MediaSessionConstants.AUDIO_PREVIEW_PROGRAM, uri.getAuthority())) {
                if (pathSegments != null && pathSegments.size() == 1) {
                    extras.putBoolean(MediaSessionConstants.EXTRA_START_FROM_RECOMMENDATIONS, true);
                    onPlayFromMediaId(pathSegments.get(0), extras);
                    return;
                }
                return;
            }
        }
        if (MusicLinks.isAutoPlaySet(uri)) {
            handlePlayFromUriRequest(uri, true);
            return;
        }
        String valueOf2 = String.valueOf(uri);
        StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf2).length() + 39);
        sb4.append("onPlayFroUri with uri missing autoplay ");
        sb4.append(valueOf2);
        Log.w("MediaSessionCallback", sb4.toString());
    }

    private void handlePlayFromUriRequest(final Uri uri, final boolean playWhenReady) {
        Factory.getPlayFromUriHelper().processUri(this.mContext, uri, this.mMusicPreferences, new OpenMetajamItemHandler(uri), new PlayFromUriHandler(), playWhenReady);
    }

    private boolean isActionSupported(long action) {
        PlaybackStateCompat playbackState = this.mMediaSession.getController().getPlaybackState();
        return (playbackState == null || (action & playbackState.getActions()) == 0) ? false : true;
    }

    private boolean isMediaSessionShuffled() {
        MediaControllerCompat controller = this.mMediaSession.getController();
        return controller != null && controller.getShuffleMode() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class OpenMetajamItemHandler implements OpenMetajamItemCallback {
        private final Uri mUri;

        public OpenMetajamItemHandler(Uri uri) {
            this.mUri = uri;
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onSuccess() {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
                sb.append("onSuccess, Uri = ");
                sb.append(valueOf);
                Log.d("MediaSessionCallback", sb.toString());
            }
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onTrackError() {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
                sb.append("onTrackError, Uri = ");
                sb.append(valueOf);
                Log.w("MediaSessionCallback", sb.toString());
            }
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onAlbumError() {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
                sb.append("onAlbumError, Uri = ");
                sb.append(valueOf);
                Log.w("MediaSessionCallback", sb.toString());
            }
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onArtistError() {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                sb.append("onArtistError, Uri = ");
                sb.append(valueOf);
                Log.w("MediaSessionCallback", sb.toString());
            }
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onStationError() {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
                sb.append("onStationError, Uri = ");
                sb.append(valueOf);
                Log.w("MediaSessionCallback", sb.toString());
            }
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onSeriesError() {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                sb.append("onSeriesError, Uri = ");
                sb.append(valueOf);
                Log.w("MediaSessionCallback", sb.toString());
            }
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onEpisodeError() {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
                sb.append("onEpisodeError, Uri = ");
                sb.append(valueOf);
                Log.w("MediaSessionCallback", sb.toString());
            }
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onSituationError() {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
                sb.append("onSituationError, Uri = ");
                sb.append(valueOf);
                Log.w("MediaSessionCallback", sb.toString());
            }
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onConnectionError() {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
                sb.append("onConnectionError, Uri = ");
                sb.append(valueOf);
                Log.w("MediaSessionCallback", sb.toString());
            }
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onLookupError() {
            if (MediaSessionCallback.LOGV) {
                String valueOf = String.valueOf(this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                sb.append("onLookupError, Uri = ");
                sb.append(valueOf);
                Log.w("MediaSessionCallback", sb.toString());
            }
        }
    }
}
