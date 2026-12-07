package com.google.android.music.playback2.players;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.mediarouter.media.MediaItemStatus;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.cast.CastSessionManager;
import com.google.android.music.cast.CastTokenClient;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.cast.CastUtilsV2;
import com.google.android.music.cast.WplayExchanger;
import com.google.android.music.cast.WplayResponse;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.mix.WoodstockManager;
import com.google.android.music.playback.StopWatch;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.mediarouter.MediaRouterClient;
import com.google.android.music.store.Store;
import com.google.android.music.sync.google.MusicAuthInfo;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes2.dex */
public class MrpPlayerController extends LoggableHandler implements PlayerController {
    private static final Intent ACTION_ENQUEUE_BASE_INTENT;
    static final Intent ACTION_START_SESSION_BASE_INTENT;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CAST);
    private final CastSessionManager mCastSessionManager;
    private final CastSessionManager.SessionManagerCallback mCastSessionManagerCallback;
    private final CastTokenClient mCastTokenClient;
    private final CastUtilsV2 mCastUtils;
    private final Context mContext;
    private volatile boolean mCreatedSession;
    private volatile ContentIdentifier mCurrentSongId;
    private volatile String mCurrentWentryId;
    private volatile boolean mFetchedCastToken;
    private final Object mInternalLock;
    private volatile int mInternalState;
    private volatile boolean mIsPlaybackRequested;
    private volatile String mItemId;
    private String mItemStatusCategory;
    private volatile ItemStatusReceiver mItemStatusReceiver;
    private long mKnownPositionMillis;
    private List<PlayerListener> mListeners;
    private final MediaRouterClient mMediaRouterClient;
    private volatile int mNumberOfRetries;
    private volatile PlayContext mPlayContext;
    private volatile PlayQueueItem mPlayQueueItem;
    private int mPlayerState;
    private StopWatch mPositionDeltaStopWatch;
    private volatile boolean mRetryingInvalidSessionId;
    private final MediaRouter.RouteInfo mRoute;
    private PowerManager.WakeLock mSenderWplayWakeLock;
    private volatile boolean mShouldPlayWhenReady;
    private volatile String mUrl;
    private final WoodstockManager mWoodstockManager;
    private boolean userExplicit;

    static /* synthetic */ int access$1608(MrpPlayerController mrpPlayerController) {
        int i = mrpPlayerController.mNumberOfRetries;
        mrpPlayerController.mNumberOfRetries = i + 1;
        return i;
    }

    static {
        Intent intent = new Intent();
        ACTION_ENQUEUE_BASE_INTENT = intent;
        intent.addCategory("android.media.intent.category.REMOTE_PLAYBACK");
        ACTION_ENQUEUE_BASE_INTENT.setAction("android.media.intent.action.ENQUEUE");
        Intent intent2 = new Intent();
        ACTION_START_SESSION_BASE_INTENT = intent2;
        intent2.addCategory("android.media.intent.category.REMOTE_PLAYBACK");
        ACTION_START_SESSION_BASE_INTENT.setAction("android.media.intent.action.START_SESSION");
    }

    public MrpPlayerController(CastTokenClient castTokenClient, MediaRouterClient mediaRouterClient, MediaRouter.RouteInfo routeInfo, WoodstockManager woodstockManager, CastSessionManager castSessionManager, CastUtilsV2 castUtils, Context context) {
        super(Looper.getMainLooper());
        this.userExplicit = true;
        CastSessionManager.SessionManagerCallback sessionManagerCallback = new CastSessionManager.SessionManagerCallback() { // from class: com.google.android.music.playback2.players.MrpPlayerController.1
            @Override // com.google.android.music.cast.CastSessionManager.SessionManagerCallback
            public void onSessionCreated(String sessionId) {
                String valueOf = String.valueOf(sessionId);
                Log.i("MusicCast", valueOf.length() != 0 ? "onSessionCreated: ".concat(valueOf) : new String("onSessionCreated: "));
                if (MrpPlayerController.this.mInternalState == 4 && MrpPlayerController.this.mShouldPlayWhenReady) {
                    MrpPlayerController mrpPlayerController = MrpPlayerController.this;
                    mrpPlayerController.sendMessage(mrpPlayerController.obtainMessage(1));
                }
                MrpPlayerController.this.mCreatedSession = true;
            }

            @Override // com.google.android.music.cast.CastSessionManager.SessionManagerCallback
            public void onSessionEnded(String sessionId) {
                String valueOf = String.valueOf(sessionId);
                Log.i("MusicCast", valueOf.length() != 0 ? "onSessionEnded: ".concat(valueOf) : new String("onSessionEnded: "));
                MrpPlayerController.this.mCreatedSession = false;
                MrpPlayerController.this.onMediaRouteDisconnected();
            }
        };
        this.mCastSessionManagerCallback = sessionManagerCallback;
        this.mCastTokenClient = castTokenClient;
        this.mMediaRouterClient = mediaRouterClient;
        this.mRoute = routeInfo;
        this.mContext = context;
        this.mWoodstockManager = woodstockManager;
        this.mCastSessionManager = castSessionManager;
        this.mCastUtils = castUtils;
        castSessionManager.registerSessionCallback(sessionManagerCallback);
        this.mListeners = new ArrayList();
        this.mPositionDeltaStopWatch = new StopWatch();
        this.mPlayerState = 0;
        this.mInternalState = 1;
        this.mInternalLock = new Object();
        this.mSenderWplayWakeLock = ((PowerManager) this.mContext.getSystemService("power")).newWakeLock(1, String.valueOf(getClass().getName()).concat(".mSenderWplayWakeLock"));
        this.mKnownPositionMillis = 0L;
        this.mNumberOfRetries = 0;
        this.mFetchedCastToken = false;
        this.mCreatedSession = false;
        this.mIsPlaybackRequested = false;
        this.mShouldPlayWhenReady = false;
        this.mRetryingInvalidSessionId = false;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void open(PlayContext playContext, boolean playWhenReady) {
        String generateMplayUrl;
        String valueOf = String.valueOf(playContext);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 44);
        sb.append("Received open track request - playContext : ");
        sb.append(valueOf);
        logv(sb.toString());
        if (this.mPlayContext != null && getState() != 6) {
            if (!(playContext.getPlayQueueItem().getId().getId() == this.mPlayContext.getPlayQueueItem().getId().getId() && playContext.isSeek())) {
                notifyPlayCompleted(3, getCurrentPlayPositionMillis());
            }
        }
        resetInternalState();
        this.mPlayContext = playContext;
        this.mItemStatusCategory = UUID.randomUUID().toString();
        this.mPlayQueueItem = playContext.getPlayQueueItem();
        if (!isValidSetDataRequest(this.mPlayQueueItem)) {
            return;
        }
        this.mCurrentSongId = playContext.getPlayQueueItem().getId();
        updatePosition(playContext.getPlayPositionMillis());
        if (this.mCurrentSongId.isWoodstockDomain()) {
            this.mCurrentWentryId = playContext.getPlayQueueItem().getwEntryId();
        } else {
            if (this.mCurrentSongId.isPodcastDomain()) {
                generateMplayUrl = CastUtils.generateFplayUrl(this.mContext, this.userExplicit, this.mPlayQueueItem.getSourceId(), this.mPlayQueueItem.getSourceType(), MusicUtils.getBuildNumber(this.mContext));
            } else {
                generateMplayUrl = CastUtils.generateMplayUrl(this.mContext, this.userExplicit, this.mPlayQueueItem.getSourceId(), this.mPlayQueueItem.getSourceType(), MusicUtils.getBuildNumber(this.mContext));
            }
            this.mUrl = generateMplayUrl;
            if (this.mUrl == null) {
                String valueOf2 = String.valueOf(this.mCurrentSongId);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 34);
                sb2.append("Failed to generate URL for songId=");
                sb2.append(valueOf2);
                logw(sb2.toString());
                setStateAndNotify(-1, 16);
                return;
            }
        }
        if (playWhenReady) {
            this.mShouldPlayWhenReady = true;
            setStateAndNotify(1, 2);
            if (isOAuth2EnabledForNonWoodstock() != MusicAuthInfo.isOAuth2Enabled(this.mContext)) {
                this.mCastTokenClient.clearCachedCastToken(this.mRoute.getId());
            }
            sendMessage(obtainMessage(1));
            return;
        }
        setStateAndNotify(2, 2);
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void handleTrackError(PlayQueueItem item, int errorCode) {
        String valueOf = String.valueOf(item);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 56);
        sb.append("handle track error for item ");
        sb.append(valueOf);
        sb.append(" with error code ");
        sb.append(errorCode);
        Log.d("MRPMusicCast", sb.toString());
        if (this.mPlayContext != null && item.equals(this.mPlayContext.getPlayQueueItem())) {
            clearState();
            setStateAndNotify(PlayerConstants.convertToPlayerError(errorCode), 16);
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void play() {
        logv("Received play request");
        this.mShouldPlayWhenReady = true;
        if (hasStartedPlayback(this.mInternalState)) {
            return;
        }
        if (hasDataSourceSet(this.mInternalState)) {
            logv("Play");
            sendMessage(obtainMessage(1));
        } else if (isPaused(this.mInternalState)) {
            logv("Resume");
            sendMessage(obtainMessage(3));
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void pause() {
        logv("Received pause request");
        this.mShouldPlayWhenReady = false;
        sendMessage(obtainMessage(2));
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean canSeek() {
        return true;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void seek(long positionInMillis) {
        StringBuilder sb = new StringBuilder(62);
        sb.append("Received seek request - positionInMillis :");
        sb.append(positionInMillis);
        logv(sb.toString());
        if (isPlaying(this.mInternalState) || canBePlayed(this.mInternalState)) {
            updatePosition(positionInMillis);
            if (this.mIsPlaybackRequested) {
                sendMessage(obtainMessage(5));
            }
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public long getCurrentPlayPositionMillis() {
        long time = this.mKnownPositionMillis + this.mPositionDeltaStopWatch.getTime();
        PlayQueueItem playQueueItem = this.mPlayQueueItem;
        if (playQueueItem != null) {
            return Math.min(time, playQueueItem.getDuration());
        }
        return time;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public long getCurrentBufferDurationMillis() throws PlayerControllerActionNotSupportedException {
        throw new PlayerControllerActionNotSupportedException("not implemented");
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void registerListener(PlayerListener listener) {
        this.mListeners.add(listener);
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void removeListener(PlayerListener listener) {
        this.mListeners.remove(listener);
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public PlayContext getPlayContext() {
        return this.mPlayContext;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public int getState() {
        return this.mPlayerState;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean getPlayWhenReady() {
        return this.mShouldPlayWhenReady;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void setVolume(float volume) {
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean canHandleNext() {
        return false;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean canPrepareNext() {
        return false;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void next() {
        throw new UnsupportedOperationException("MRP player does not support PlayerController.next.");
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void prepareNext(PlayContext playContext, boolean playWhenReady) {
        throw new UnsupportedOperationException("MRP player does not support prepareNext.");
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void dump(PrintWriter writer) {
        writer.println("MRPMusicCast:");
        String valueOf = String.valueOf(this.mUrl);
        writer.println(valueOf.length() != 0 ? "mUrl=".concat(valueOf) : new String("mUrl="));
        String valueOf2 = String.valueOf(this.mCurrentWentryId);
        writer.println(valueOf2.length() != 0 ? "mCurrentWentryId=".concat(valueOf2) : new String("mCurrentWentryId="));
        String valueOf3 = String.valueOf(this.mItemId);
        writer.println(valueOf3.length() != 0 ? "mItemId=".concat(valueOf3) : new String("mItemId="));
        String valueOf4 = String.valueOf(this.mItemStatusCategory);
        writer.println(valueOf4.length() != 0 ? "mItemStatusCategory=".concat(valueOf4) : new String("mItemStatusCategory="));
        int i = this.mPlayerState;
        StringBuilder sb = new StringBuilder(24);
        sb.append("mPlayerState=");
        sb.append(i);
        writer.println(sb.toString());
        int i2 = this.mInternalState;
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("mInternalState=");
        sb2.append(i2);
        writer.println(sb2.toString());
        long j = this.mKnownPositionMillis;
        StringBuilder sb3 = new StringBuilder(41);
        sb3.append("mKnownPositionMillis=");
        sb3.append(j);
        writer.println(sb3.toString());
        int i3 = this.mNumberOfRetries;
        StringBuilder sb4 = new StringBuilder(28);
        sb4.append("mNumberOfRetries=");
        sb4.append(i3);
        writer.println(sb4.toString());
        boolean z = this.mFetchedCastToken;
        StringBuilder sb5 = new StringBuilder(23);
        sb5.append("mFetchedCastToken=");
        sb5.append(z);
        writer.println(sb5.toString());
        boolean z2 = this.mCreatedSession;
        StringBuilder sb6 = new StringBuilder(21);
        sb6.append("mCreatedSession=");
        sb6.append(z2);
        writer.println(sb6.toString());
        boolean z3 = this.mIsPlaybackRequested;
        StringBuilder sb7 = new StringBuilder(26);
        sb7.append("mIsPlaybackRequested=");
        sb7.append(z3);
        writer.println(sb7.toString());
        boolean z4 = this.mShouldPlayWhenReady;
        StringBuilder sb8 = new StringBuilder(26);
        sb8.append("mShouldPlayWhenReady=");
        sb8.append(z4);
        writer.println(sb8.toString());
        boolean z5 = this.mRetryingInvalidSessionId;
        StringBuilder sb9 = new StringBuilder(31);
        sb9.append("mRetryingInvalidSessionId=");
        sb9.append(z5);
        writer.println(sb9.toString());
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer getPlayerType() {
        return PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.ANDROID;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void reset() {
        notifyPlayCompleted(3, this.mKnownPositionMillis);
        clearState();
        setPlayerStateAndNotify(0);
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void destroy() {
        clearState();
        setPlayerStateAndNotify(0);
        this.mListeners.clear();
    }

    private void clearState() {
        logv("Received reset request");
        sendMessage(obtainMessage(12));
        this.mKnownPositionMillis = getCurrentPlayPositionMillis();
        this.mPositionDeltaStopWatch.reset();
        this.mShouldPlayWhenReady = false;
        if (this.mItemStatusReceiver != null) {
            this.mContext.unregisterReceiver(this.mItemStatusReceiver);
            this.mItemStatusReceiver = null;
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        switch (msg.what) {
            case 1:
                handlePlay();
                return;
            case 2:
                handlePause();
                return;
            case 3:
                handleResume();
                return;
            case 4:
                handleSetVolume(((Float) msg.obj).floatValue());
                return;
            case 5:
                handleSeek();
                return;
            case 6:
                handleStartSessionTimeout();
                return;
            case 7:
                handleGetCastToken();
                return;
            case 8:
                handleGetCastRemoteSyncStatus();
                return;
            case 9:
                handleGetCastRemoteSyncStatusTimeout();
                return;
            case 10:
                safeReleaseWakeLock(this.mSenderWplayWakeLock);
                return;
            case 11:
                handleReleaseWoodstockLock();
                return;
            case 12:
                handleReset();
                return;
            default:
                int i = msg.what;
                StringBuilder sb = new StringBuilder(28);
                sb.append("Unknown message: ");
                sb.append(i);
                loge(sb.toString());
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ItemStatusReceiver extends LifecycleLoggedBroadcastReceiver {
        private ItemStatusReceiver() {
        }

        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            if (MrpPlayerController.LOGV) {
                MrpPlayerController.this.logv(String.format("onReceive intent=%s extras=%s", intent, DebugUtils.bundleToString(intent.getExtras())));
            }
            if (!intent.hasExtra("android.media.intent.extra.ITEM_STATUS")) {
                MrpPlayerController.this.logw("Received update with no status!");
                return;
            }
            final MediaItemStatus fromBundle = MediaItemStatus.fromBundle(intent.getBundleExtra("android.media.intent.extra.ITEM_STATUS"));
            MrpPlayerController.this.post(new Runnable() { // from class: com.google.android.music.playback2.players.MrpPlayerController.ItemStatusReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    MrpPlayerController.this.processMediaItemStatus(fromBundle);
                }
            });
        }
    }

    private void resetInternalState() {
        removeCallbacksAndMessages(null);
        this.mInternalState = 1;
        this.mPlayerState = 0;
        this.mKnownPositionMillis = 0L;
        this.mNumberOfRetries = 0;
        this.mFetchedCastToken = false;
        this.mCreatedSession = false;
        this.mIsPlaybackRequested = false;
        this.mShouldPlayWhenReady = false;
        this.mRetryingInvalidSessionId = false;
        this.mPositionDeltaStopWatch.reset();
        this.mPlayContext = null;
        this.mCurrentWentryId = null;
        this.mUrl = null;
        this.mItemId = null;
        this.mCurrentSongId = null;
        this.mPlayQueueItem = null;
        if (this.mItemStatusReceiver != null) {
            this.mContext.unregisterReceiver(this.mItemStatusReceiver);
            this.mItemStatusReceiver = null;
        }
        safeReleaseWakeLock(this.mSenderWplayWakeLock);
    }

    private void safeReleaseWakeLock(PowerManager.WakeLock senderWplayWakeLock) {
        try {
            if (!senderWplayWakeLock.isHeld()) {
                Log.w("MRPMusicCast", "Not releasing wake lock, not held.");
            } else {
                senderWplayWakeLock.release();
            }
        } catch (RuntimeException e) {
            Log.e("MRPMusicCast", "Error releasing wakelock", e);
        }
    }

    private void handleGetCastRemoteSyncStatusTimeout() {
        if (!this.mCastSessionManager.isCastV2ReceiverLoaded() && isWaitingForPlayback(this.mInternalState)) {
            logw("Timed out waiting for cast v2 receiver.  Aborting playback.");
            setStateAndNotify(-1, 16);
        }
    }

    private void handleGetCastRemoteSyncStatus() {
        Intent intent = new Intent("com.google.android.gms.cast.ACTION_SYNC_STATUS");
        intent.addCategory("android.media.intent.category.REMOTE_PLAYBACK");
        populateSessionId(intent);
        logd(String.format("Sending intent=%s extras=%s", intent, DebugUtils.bundleToString(intent.getExtras())));
        this.mRoute.sendControlRequest(intent, new MediaRouter.ControlRequestCallback() { // from class: com.google.android.music.playback2.players.MrpPlayerController.2
            @Override // androidx.mediarouter.media.MediaRouter.ControlRequestCallback
            public void onResult(Bundle data) {
                MrpPlayerController.this.mCastSessionManager.setCastV2ReceiverLoaded();
                if (MrpPlayerController.this.mInternalState == 5) {
                    MrpPlayerController.this.removeMessages(9);
                    MrpPlayerController mrpPlayerController = MrpPlayerController.this;
                    mrpPlayerController.sendMessage(mrpPlayerController.obtainMessage(1));
                }
            }

            @Override // androidx.mediarouter.media.MediaRouter.ControlRequestCallback
            public void onError(String error, Bundle data) {
                MrpPlayerController mrpPlayerController = MrpPlayerController.this;
                String bundleToString = DebugUtils.bundleToString(data);
                StringBuilder sb = new StringBuilder(String.valueOf(error).length() + 52 + String.valueOf(bundleToString).length());
                sb.append("Error encountered requesting cast v2 sync status: ");
                sb.append(error);
                sb.append(": ");
                sb.append(bundleToString);
                mrpPlayerController.logw(sb.toString());
                MrpPlayerController.this.setStateAndNotify(-1, 16);
            }
        });
    }

    private void handleGetCastToken() {
        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.playback2.players.MrpPlayerController.3
            @Override // java.lang.Runnable
            public void run() {
                String castToken;
                MrpPlayerController.this.logv("Getting cast token.");
                if (MrpPlayerController.this.mCurrentSongId != null && MrpPlayerController.this.mCurrentSongId.isWoodstockDomain()) {
                    castToken = MrpPlayerController.this.mCastTokenClient.getCastToken(MrpPlayerController.this.mRoute.getProvider().getPackageName(), MrpPlayerController.this.mRoute.getId());
                } else {
                    castToken = MrpPlayerController.this.mCastTokenClient.getCastToken(MrpPlayerController.this.mRoute.getProvider().getPackageName(), MrpPlayerController.this.mRoute.getId(), false, MusicAuthInfo.isOAuth2Enabled(MrpPlayerController.this.mContext) && MrpPlayerController.this.isOAuth2EnabledForNonWoodstock());
                }
                if (!TextUtils.isEmpty(castToken)) {
                    MrpPlayerController.this.mFetchedCastToken = true;
                    MrpPlayerController.this.logv("Got cast token.");
                } else {
                    MrpPlayerController.this.logw("Failed to get cast token.");
                    MrpPlayerController.access$1608(MrpPlayerController.this);
                }
                if (MrpPlayerController.this.mInternalState == 3) {
                    if (!MrpPlayerController.this.mFetchedCastToken) {
                        if (MrpPlayerController.this.mNumberOfRetries < CastUtils.getCastMaxNumberOfRetries(MrpPlayerController.this.mContext)) {
                            MrpPlayerController.this.logv("Failed to get cast token.  Retrying.");
                            MrpPlayerController mrpPlayerController = MrpPlayerController.this;
                            mrpPlayerController.sendMessageDelayed(mrpPlayerController.obtainMessage(1), 1000L);
                            return;
                        }
                        MrpPlayerController.this.logw("Failed to get cast token after all attempts.  Aborting playback.");
                        MrpPlayerController.this.setStateAndNotify(-1, 16);
                        return;
                    }
                    MrpPlayerController mrpPlayerController2 = MrpPlayerController.this;
                    mrpPlayerController2.sendMessage(mrpPlayerController2.obtainMessage(1));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOAuth2EnabledForNonWoodstock() {
        return Gservices.getBoolean(this.mContext.getContentResolver(), "music_enable_oauth2_mrp_non_woodstock", false);
    }

    private void handleStartSessionTimeout() {
        if (TextUtils.isEmpty(this.mCastSessionManager.getSessionId()) && isWaitingForPlayback(this.mInternalState)) {
            logw("Timed out waiting for session id.  Aborting playback.");
            setStateAndNotify(-1, 16);
        }
    }

    private void handleSeek() {
        logv("handleSeek");
        Intent intent = new Intent("android.media.intent.action.SEEK");
        intent.addCategory("android.media.intent.category.REMOTE_PLAYBACK");
        populateSessionId(intent);
        intent.putExtra("android.media.intent.extra.ITEM_ID", this.mItemId);
        intent.putExtra("android.media.intent.extra.ITEM_POSITION", this.mKnownPositionMillis);
        this.mRoute.sendControlRequest(intent, new RequestCallback("Seek", this.mCurrentSongId));
    }

    private void handlePause() {
        logv("handlePause");
        if (this.mInternalState != 10 && this.mInternalState != 7) {
            logv("Track is not playing");
            return;
        }
        Intent intent = new Intent("android.media.intent.action.PAUSE");
        intent.addCategory("android.media.intent.category.REMOTE_PLAYBACK");
        populateSessionId(intent);
        if (isActionStartSessionSupported(this.mRoute) && !intent.hasExtra("android.media.intent.extra.SESSION_ID")) {
            logw("Missing session ID for pause - not sending command");
        } else {
            this.mRoute.sendControlRequest(intent, new RequestCallback("Pause", this.mCurrentSongId));
        }
    }

    private void handleReset() {
        logv("handleReset");
        if (this.mInternalState != 10 && this.mInternalState != 7) {
            logv("Track is not playing");
            return;
        }
        Intent intent = new Intent("android.media.intent.action.PAUSE");
        intent.addCategory("android.media.intent.category.REMOTE_PLAYBACK");
        populateSessionId(intent);
        if (isActionStartSessionSupported(this.mRoute) && !intent.hasExtra("android.media.intent.extra.SESSION_ID")) {
            logw("Missing session ID for pause - not sending command");
            return;
        }
        this.mRoute.sendControlRequest(intent, null);
        this.mInternalState = 15;
        setPlayerStateAndNotify(4);
    }

    private void handleResume() {
        logv("handleResume");
        Intent intent = new Intent("android.media.intent.action.RESUME");
        intent.addCategory("android.media.intent.category.REMOTE_PLAYBACK");
        populateSessionId(intent);
        this.mRoute.sendControlRequest(intent, new RequestCallback("Resume", this.mCurrentSongId));
    }

    private void handleSetVolume(float volume) {
        logv("handleResume");
        if (this.mRoute.getVolumeHandling() == 1) {
            this.mRoute.requestSetVolume((int) (volume * this.mRoute.getVolumeMax()));
        }
    }

    private void handlePlay() {
        logv("handlePlay");
        if (TextUtils.isEmpty(this.mCastSessionManager.getSessionId()) && isActionStartSessionSupported(this.mRoute)) {
            setInternalState(4);
            sendMessageDelayed(obtainMessage(6), CastUtils.getCastCreateSessionTimeoutMillis(this.mContext));
            return;
        }
        this.mFetchedCastToken = this.mCastTokenClient.hasCachedCastToken(this.mRoute.getId());
        if (!this.mFetchedCastToken) {
            setInternalState(3);
            sendMessage(obtainMessage(7));
        } else if (this.mCastUtils.isCastV2Route(this.mRoute) && !this.mCastSessionManager.isCastV2ReceiverLoaded()) {
            setInternalState(5);
            sendMessage(obtainMessage(8));
            sendMessageDelayed(obtainMessage(9), this.mCastUtils.getCastActionSyncStatusTimeoutMillis(this.mContext));
        } else {
            final String cachedCastToken = this.mCastTokenClient.getCachedCastToken(this.mRoute.getId());
            if (cachedCastToken == null) {
                logw("Could not fetch cast token from server.");
                setStateAndNotify(-1, 16);
            } else if (!isPlaybackRequestAllowed(this.mInternalState)) {
                logw("Playback request not allowed in the current state");
            } else {
                if (this.mItemStatusReceiver == null) {
                    this.mItemStatusReceiver = new ItemStatusReceiver();
                    IntentFilter intentFilter = new IntentFilter("com.google.android.music.cast.ACTION_STATUS_CHANGED");
                    intentFilter.addCategory(this.mItemStatusCategory);
                    this.mContext.registerReceiver(this.mItemStatusReceiver, intentFilter);
                } else {
                    logw("ItemStatusReceiver already registered!");
                }
                final PlayQueueItem playQueueItem = this.mPlayQueueItem;
                if (playQueueItem == null) {
                    logw("Missing playQueueItem object. Aborting");
                    setStateAndNotify(-1, 16);
                } else if (this.mUrl == null && this.mCurrentSongId.isWoodstockDomain()) {
                    final String str = this.mCurrentWentryId;
                    if (TextUtils.isEmpty(str)) {
                        logw("Missing wentry ID. Aborting");
                        setStateAndNotify(-1, 16);
                    } else if (this.mCastUtils.doesReceiverUnderstandWplay(this.mRoute)) {
                        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.playback2.players.MrpPlayerController.4
                            @Override // java.lang.Runnable
                            public void run() {
                                MrpPlayerController.this.constructWplayUrlAndRequestPlayback(playQueueItem, str);
                            }
                        });
                    } else {
                        Log.d("MRPMusicCast", "Acquire lock now");
                        this.mSenderWplayWakeLock.acquire(CastUtils.getCastWplayWakeLockTimeoutMillis(this.mContext));
                        setInternalState(6);
                        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.playback2.players.MrpPlayerController.5
                            @Override // java.lang.Runnable
                            public void run() {
                                MrpPlayerController.this.exchangeWplayUrlAndHandleResponse(cachedCastToken, playQueueItem, str);
                            }
                        });
                    }
                } else {
                    Intent preparePlayIntent = preparePlayIntent(this.mUrl, cachedCastToken, playQueueItem);
                    logd(String.format("Sending intent=%s extras=%s", preparePlayIntent, DebugUtils.bundleToString(preparePlayIntent.getExtras())));
                    this.mRoute.sendControlRequest(preparePlayIntent, new MediaRouter.ControlRequestCallback() { // from class: com.google.android.music.playback2.players.MrpPlayerController.6
                        @Override // androidx.mediarouter.media.MediaRouter.ControlRequestCallback
                        public void onResult(final Bundle data) {
                            MrpPlayerController.this.post(new Runnable() { // from class: com.google.android.music.playback2.players.MrpPlayerController.6.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    MrpPlayerController mrpPlayerController = MrpPlayerController.this;
                                    String valueOf = String.valueOf(DebugUtils.bundleToString(data));
                                    mrpPlayerController.logd(valueOf.length() != 0 ? "playIntent:onResult data=".concat(valueOf) : new String("playIntent:onResult data="));
                                    if (data != null) {
                                        MrpPlayerController.this.mCastSessionManager.setSessionId(data.getString("android.media.intent.extra.SESSION_ID"));
                                        MrpPlayerController.this.mItemId = data.getString("android.media.intent.extra.ITEM_ID");
                                        MrpPlayerController.this.mRetryingInvalidSessionId = false;
                                    }
                                    if (MrpPlayerController.this.mItemId != null) {
                                        MrpPlayerController.this.processControlRequestResultBundle(data);
                                        MrpPlayerController.this.sendEmptyMessage(10);
                                        return;
                                    }
                                    MrpPlayerController mrpPlayerController2 = MrpPlayerController.this;
                                    String valueOf2 = String.valueOf(DebugUtils.bundleToString(data));
                                    mrpPlayerController2.logw(valueOf2.length() != 0 ? "Error encountered processing returned bundle: Item ID not initialized! Bundle: ".concat(valueOf2) : new String("Error encountered processing returned bundle: Item ID not initialized! Bundle: "));
                                    MrpPlayerController.this.setStateAndNotify(-1, 16);
                                }
                            });
                        }

                        @Override // androidx.mediarouter.media.MediaRouter.ControlRequestCallback
                        public void onError(final String error, final Bundle data) {
                            MrpPlayerController.this.post(new Runnable() { // from class: com.google.android.music.playback2.players.MrpPlayerController.6.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    MrpPlayerController mrpPlayerController = MrpPlayerController.this;
                                    String str2 = error;
                                    String bundleToString = DebugUtils.bundleToString(data);
                                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 48 + String.valueOf(bundleToString).length());
                                    sb.append("Error encountered requesting remote playback: ");
                                    sb.append(str2);
                                    sb.append(": ");
                                    sb.append(bundleToString);
                                    mrpPlayerController.logw(sb.toString());
                                    if (!MrpPlayerController.this.handleErrorStatus(data)) {
                                        MrpPlayerController.this.setStateAndNotify(-1, 16);
                                    }
                                    MrpPlayerController.this.sendEmptyMessage(10);
                                }
                            });
                        }
                    });
                    setInternalState(7);
                    this.mIsPlaybackRequested = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0102 -> B:38:0x0105). Please submit an issue!!! */
    public void exchangeWplayUrlAndHandleResponse(String castToken, PlayQueueItem playQueueItem, String wentryId) {
        MusicUtils.assertNotMainThread();
        WoodstockManager woodstockManager = this.mWoodstockManager;
        String valueOf = String.valueOf(this.mCurrentSongId);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
        sb.append("MrpPlayerController: wplay response - ");
        sb.append(valueOf);
        woodstockManager.acquireLock(sb.toString());
        try {
            String sessionToken = this.mWoodstockManager.getSessionToken();
            if (TextUtils.isEmpty(sessionToken)) {
                logw("Missing session token.  Aborting");
                setStateAndNotify(-1, 16);
                try {
                    WoodstockManager woodstockManager2 = this.mWoodstockManager;
                    String valueOf2 = String.valueOf(this.mCurrentSongId);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 29);
                    sb2.append("MrpPlayerController: wplay - ");
                    sb2.append(valueOf2);
                    woodstockManager2.releaseLock(sb2.toString());
                    return;
                } catch (IllegalMonitorStateException e) {
                    logv("Failed to release woodstock lock");
                    return;
                }
            }
            String generateWplayUrl = CastUtils.generateWplayUrl(this.mContext, this.userExplicit, playQueueItem.getSourceId(), playQueueItem.getSourceType(), MusicUtils.getBuildNumber(this.mContext), wentryId, sessionToken);
            int i = 10;
            try {
                WplayResponse makeWplayRequest = new WplayExchanger(Factory.getSharedMusicHttpClient(this.mContext), this.mContext).makeWplayRequest(castToken, generateWplayUrl);
                int responseCode = makeWplayRequest.getResponseCode();
                if (responseCode == 200) {
                    this.mUrl = makeWplayRequest.getBandaidUrl();
                    Store.getInstance(this.mContext).updateStreamAuthId(this.mCurrentSongId.getId(), makeWplayRequest.getStreamAuthId());
                    this.mWoodstockManager.setSessionToken(makeWplayRequest.getSessionToken());
                    sendMessage(obtainMessage(1));
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("X-Rejected-Reason", makeWplayRequest.getRejectedReason());
                    determineAndExecuteErrorAction(responseCode, bundle);
                    sendEmptyMessage(10);
                }
            } catch (IOException e2) {
                int i2 = this.mNumberOfRetries;
                this.mNumberOfRetries = i2 + 1;
                if (i2 < CastUtils.getCastMaxNumberOfRetries(this.mContext)) {
                    logw("Timed out making wplay request. Retrying.", e2);
                    retryPlaybackRequest(1000L);
                } else {
                    logw("Giving up retrying wplay request", e2);
                    setStateAndNotify(-1, 16);
                }
                sendEmptyMessage(i);
            }
            try {
                WoodstockManager woodstockManager3 = this.mWoodstockManager;
                String valueOf3 = String.valueOf(this.mCurrentSongId);
                i = String.valueOf(valueOf3).length() + 29;
                StringBuilder sb3 = new StringBuilder(i);
                sb3.append("MrpPlayerController: wplay - ");
                sb3.append(valueOf3);
                woodstockManager3.releaseLock(sb3.toString());
            } catch (IllegalMonitorStateException e3) {
                logv("Failed to release woodstock lock");
            }
        } catch (Throwable th) {
            try {
                WoodstockManager woodstockManager4 = this.mWoodstockManager;
                String valueOf4 = String.valueOf(this.mCurrentSongId);
                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf4).length() + 29);
                sb4.append("MrpPlayerController: wplay - ");
                sb4.append(valueOf4);
                woodstockManager4.releaseLock(sb4.toString());
            } catch (IllegalMonitorStateException e4) {
                logv("Failed to release woodstock lock");
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void constructWplayUrlAndRequestPlayback(PlayQueueItem playQueueItem, String wentryId) {
        MusicUtils.assertNotMainThread();
        long woodstockReceiverLockTimeOutMs = this.mCastUtils.getWoodstockReceiverLockTimeOutMs(this.mContext);
        WoodstockManager woodstockManager = this.mWoodstockManager;
        String valueOf = String.valueOf(this.mCurrentSongId);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 29);
        sb.append("MrpPlayerController: wplay - ");
        sb.append(valueOf);
        woodstockManager.acquireLock(sb.toString());
        String sessionToken = this.mWoodstockManager.getSessionToken();
        if (TextUtils.isEmpty(sessionToken)) {
            logw("Missing session token.  Aborting");
            setStateAndNotify(-1, 16);
            return;
        }
        this.mUrl = this.mCastUtils.generateWplayUrl(this.mContext, this.userExplicit, playQueueItem.getSourceId(), playQueueItem.getSourceType(), MusicUtils.getBuildNumber(this.mContext), wentryId, sessionToken);
        sendEmptyMessageDelayed(11, woodstockReceiverLockTimeOutMs);
        sendMessage(obtainMessage(1));
    }

    private void handleReleaseWoodstockLock() {
        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.playback2.players.MrpPlayerController.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MrpPlayerController.this.mWoodstockManager.releaseLock("request release lock");
                    MrpPlayerController.this.logw("Timed out waiting for receiver while holding woodstock lock");
                } catch (IllegalMonitorStateException e) {
                    if (MrpPlayerController.LOGV) {
                        MrpPlayerController.this.logv("Tried to release woodstock lock without holding it");
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processControlRequestResultBundle(Bundle data) {
        MediaItemStatus fromBundle;
        if (data != null && data.containsKey("android.media.intent.extra.ITEM_STATUS") && (fromBundle = MediaItemStatus.fromBundle(data.getBundle("android.media.intent.extra.ITEM_STATUS"))) != null) {
            processMediaItemStatus(fromBundle);
            return;
        }
        String valueOf = String.valueOf(DebugUtils.bundleToString(data));
        logw(valueOf.length() != 0 ? "Error encountered processing returned bundle: Request result data is invalid Bundle: ".concat(valueOf) : new String("Error encountered processing returned bundle: Request result data is invalid Bundle: "));
        setStateAndNotify(-1, 16);
    }

    private void populateSessionId(Intent intent) {
        String sessionId = this.mCastSessionManager.getSessionId();
        if (!TextUtils.isEmpty(sessionId)) {
            intent.putExtra("android.media.intent.extra.SESSION_ID", sessionId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleErrorStatus(Bundle data) {
        if (data == null || !data.containsKey("android.media.intent.extra.ERROR_CODE") || data.getInt("android.media.intent.extra.ERROR_CODE") != 2 || this.mRetryingInvalidSessionId) {
            return false;
        }
        logd("Handling invalid session id");
        this.mCastSessionManager.setSessionId(null);
        this.mRetryingInvalidSessionId = true;
        retryPlaybackRequest(1000L);
        return true;
    }

    private Intent preparePlayIntent(String url, String castToken, PlayQueueItem playQueueItem) {
        Intent intent = new Intent();
        intent.addCategory("android.media.intent.category.REMOTE_PLAYBACK");
        intent.setDataAndType(Uri.parse(url), "audio/mpeg");
        intent.setAction("android.media.intent.action.PLAY");
        populateSessionId(intent);
        long currentPlayPositionMillis = getCurrentPlayPositionMillis();
        if (currentPlayPositionMillis > 0) {
            intent.putExtra("android.media.intent.extra.ITEM_POSITION", currentPlayPositionMillis);
        }
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf(castToken);
        bundle.putString("Authorization", valueOf.length() != 0 ? "playon=".concat(valueOf) : new String("playon="));
        intent.putExtra("android.media.intent.extra.HTTP_HEADERS", bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putString("android.media.metadata.TITLE", playQueueItem.getTitle());
        bundle2.putString("android.media.metadata.ALBUM_ARTIST", playQueueItem.getAlbumArtist());
        bundle2.putString("android.media.metadata.ARTIST", playQueueItem.getTrackArtist());
        bundle2.putString("android.media.metadata.ALBUM_TITLE", playQueueItem.getAlbum());
        bundle2.putString("android.media.metadata.ARTWORK_URI", playQueueItem.getAlbumArtLocation());
        bundle2.putLong("android.media.metadata.DURATION", playQueueItem.getDuration());
        String valueOf2 = String.valueOf(DebugUtils.bundleToString(bundle2));
        logv(valueOf2.length() != 0 ? ": Metadata:".concat(valueOf2) : new String(": Metadata:"));
        intent.putExtra("android.media.intent.extra.ITEM_METADATA", bundle2);
        Intent intent2 = new Intent("com.google.android.music.cast.ACTION_STATUS_CHANGED");
        intent2.addCategory(this.mItemStatusCategory);
        intent.putExtra("android.media.intent.extra.ITEM_STATUS_UPDATE_RECEIVER", PendingIntent.getBroadcast(this.mContext, 0, intent2, 0));
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class RequestCallback extends MediaRouter.ControlRequestCallback {
        private final ContentIdentifier mContentIdentifier;
        private final String mRequestName;

        public RequestCallback(String requestName, ContentIdentifier contentIdentifier) {
            this.mRequestName = requestName;
            this.mContentIdentifier = contentIdentifier;
        }

        @Override // androidx.mediarouter.media.MediaRouter.ControlRequestCallback
        public void onResult(final Bundle data) {
            MrpPlayerController.this.post(new Runnable() { // from class: com.google.android.music.playback2.players.MrpPlayerController.RequestCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    if (RequestCallback.this.mContentIdentifier.equals(MrpPlayerController.this.mCurrentSongId)) {
                        MrpPlayerController.this.processControlRequestResultBundle(data);
                    }
                }
            });
        }

        @Override // androidx.mediarouter.media.MediaRouter.ControlRequestCallback
        public void onError(final String error, final Bundle data) {
            MrpPlayerController.this.post(new Runnable() { // from class: com.google.android.music.playback2.players.MrpPlayerController.RequestCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    if (RequestCallback.this.mContentIdentifier.equals(MrpPlayerController.this.mCurrentSongId)) {
                        MrpPlayerController mrpPlayerController = MrpPlayerController.this;
                        String str = RequestCallback.this.mRequestName;
                        String str2 = error;
                        String bundleToString = DebugUtils.bundleToString(data);
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 41 + String.valueOf(str2).length() + String.valueOf(bundleToString).length());
                        sb.append("Error encountered requesting remote ");
                        sb.append(str);
                        sb.append(" : ");
                        sb.append(str2);
                        sb.append(": ");
                        sb.append(bundleToString);
                        mrpPlayerController.logw(sb.toString());
                        MrpPlayerController.this.setStateAndNotify(-1, 16);
                    }
                }
            });
        }
    }

    private boolean isActionStartSessionSupported(MediaRouter.RouteInfo route) {
        return route.supportsControlRequest(ACTION_START_SESSION_BASE_INTENT);
    }

    private void updatePosition(long millis) {
        synchronized (this.mInternalLock) {
            this.mKnownPositionMillis = millis;
            this.mPositionDeltaStopWatch.reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStateAndNotify(int playerState, int internalState) {
        setInternalState(internalState);
        setPlayerStateAndNotify(playerState);
    }

    private void setPlayerStateAndNotify(int playerState) {
        if (playerState != this.mPlayerState) {
            this.mPlayerState = playerState;
            String valueOf = String.valueOf(PlayerConstants.stateToString(playerState));
            logv(valueOf.length() != 0 ? "Player state changed - new state : ".concat(valueOf) : new String("Player state changed - new state : "));
            for (PlayerListener playerListener : this.mListeners) {
                playerListener.onPlayerStateChanged(playerState, this.mPlayContext);
            }
        }
    }

    private boolean isValidSetDataRequest(PlayQueueItem playQueueItem) {
        if (playQueueItem == null) {
            logw("Missing playQueueItem object.");
            setStateAndNotify(-1, 16);
            return false;
        }
        ContentIdentifier id = playQueueItem.getId();
        if (id != null && id.isSharedDomain()) {
            logw("Shared domain track can't be played.");
            setStateAndNotify(-1, 16);
            return false;
        } else if (id == null) {
            String valueOf = String.valueOf(id);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
            sb.append("Invalid arguments: songId=");
            sb.append(valueOf);
            logw(sb.toString());
            setStateAndNotify(-1, 16);
            return false;
        } else if (id.isCacheable() && playQueueItem.isSideLoadedTrack()) {
            String valueOf2 = String.valueOf(id);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 58);
            sb2.append("Sideloaded track is not playable on remote device: songId=");
            sb2.append(valueOf2);
            logd(sb2.toString());
            setStateAndNotify(-401, 16);
            return false;
        } else {
            String str = playQueueItem.getwEntryId();
            if (id.isWoodstockDomain() && TextUtils.isEmpty(str)) {
                logw("Trying to play woodstock track but an empty wentry id was provided");
                setStateAndNotify(-1, 16);
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processMediaItemStatus(final MediaItemStatus status) {
        int playbackState = status.getPlaybackState();
        if (playbackState == 7) {
            this.mPositionDeltaStopWatch.pause();
        }
        long contentPosition = status.getContentPosition();
        if (contentPosition > -1 && playbackState != 4) {
            updatePosition(contentPosition);
        }
        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.playback2.players.MrpPlayerController.8
            @Override // java.lang.Runnable
            public void run() {
                MrpPlayerController.this.processUpdatedWoodstockDataIfApplicable(status);
            }
        });
        switch (playbackState) {
            case 0:
                if (LOGV) {
                    Log.d("MusicCast", "PLAYBACK_STATE_PENDING");
                }
                setStateAndNotify(1, 8);
                break;
            case 1:
                if (LOGV) {
                    Log.d("MusicCast", "PLAYBACK_STATE_PLAYING");
                }
                this.mNumberOfRetries = 0;
                setStateAndNotify(3, 10);
                break;
            case 2:
                if (LOGV) {
                    Log.d("MusicCast", "PLAYBACK_STATE_PAUSED");
                }
                setStateAndNotify(4, 11);
                break;
            case 3:
                if (LOGV) {
                    Log.d("MusicCast", "PLAYBACK_STATE_BUFFERING");
                }
                setStateAndNotify(5, 9);
                break;
            case 4:
                if (LOGV) {
                    Log.d("MusicCast", "PLAYBACK_STATE_FINISHED");
                }
                setStateAndNotify(6, 12);
                PlayContext playContext = this.mPlayContext;
                if (playContext != null) {
                    notifyPlayCompleted(1, playContext.getPlayQueueItem().getDuration());
                    break;
                }
                break;
            case 5:
                if (LOGV) {
                    Log.d("MusicCast", "PLAYBACK_STATE_CANCELED");
                }
                setStateAndNotify(4, 13);
                break;
            case 6:
                if (LOGV) {
                    Log.d("MusicCast", "PLAYBACK_STATE_INVALIDATED");
                }
                setStateAndNotify(4, 14);
                break;
            case 7:
                Bundle extras = status.getExtras();
                if (LOGV) {
                    String valueOf = String.valueOf(status.toString());
                    Log.d("MusicCast", valueOf.length() != 0 ? "PLAYBACK_STATE_ERROR - status: ".concat(valueOf) : new String("PLAYBACK_STATE_ERROR - status: "));
                }
                if (extras == null) {
                    setStateAndNotify(-1, 16);
                    break;
                } else if (!handleErrorStatus(extras)) {
                    determineAndExecuteErrorAction(extras.getInt("android.media.status.extra.HTTP_STATUS_CODE"), extras.getBundle("android.media.status.extra.HTTP_RESPONSE_HEADERS"));
                    break;
                }
                break;
        }
        if (LOGV) {
            logd(String.format("Processing status status=%s status.extras=%s", status, DebugUtils.bundleToString(status.getExtras())));
        }
    }

    private void notifyPlayCompleted(int reason, long elapsedPlayPosition) {
        PlayContext playContext = this.mPlayContext;
        if (playContext != null) {
            for (PlayerListener playerListener : this.mListeners) {
                playerListener.onPlayCompleted(playContext, elapsedPlayPosition, reason, PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.SONOS_NATIVE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processUpdatedWoodstockDataIfApplicable(MediaItemStatus status) {
        MusicUtils.assertNotMainThread();
        Bundle extras = status.getExtras();
        if (extras == null || extras.getInt("android.media.status.extra.HTTP_STATUS_CODE") != -50) {
            return;
        }
        Bundle bundle = extras.getBundle("android.media.status.extra.HTTP_RESPONSE_HEADERS");
        String string = bundle.getString("sessionToken");
        String string2 = bundle.getString("streamAuthId");
        try {
            this.mWoodstockManager.acquireLock("MrpPlayerController: process updated");
            if (!TextUtils.isEmpty(string)) {
                this.mWoodstockManager.setSessionToken(string);
                String valueOf = String.valueOf(string);
                logd(valueOf.length() != 0 ? "Session token updated to: ".concat(valueOf) : new String("Session token updated to: "));
            }
            if (!TextUtils.isEmpty(string2)) {
                Store.getInstance(this.mContext).updateStreamAuthId(this.mCurrentSongId.getId(), string2);
                logd(String.format("Streamauth id updated for track %d to id %s", Long.valueOf(this.mCurrentSongId.getId()), string2));
            }
        } finally {
            this.mWoodstockManager.releaseLock("MrpPlayerController: process updated");
            removeMessages(11);
            try {
                this.mWoodstockManager.releaseLock("constructWplayUrlAndRequestPlayback");
            } catch (IllegalMonitorStateException e) {
                if (LOGV) {
                    logv("Tried to release the woodstock lock without holding it in response to a receiver status event");
                }
            }
        }
    }

    private void determineAndExecuteErrorAction(int httpStatusCode, Bundle httpHeaders) {
        setStateAndNotify(-1, 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaRouteDisconnected() {
        this.mCastSessionManager.endSession();
        setStateAndNotify(-1, 16);
        this.mMediaRouterClient.unSelectCurrentRoute(this.mRoute.getId());
    }

    private void retryPlaybackRequest(long delayMillis) {
        clearCurrentItem(false);
        sendMessageDelayed(obtainMessage(1), delayMillis);
    }

    private void clearCurrentItem(boolean clearCastToken) {
        this.mItemId = null;
        this.mIsPlaybackRequested = false;
        if (clearCastToken) {
            this.mFetchedCastToken = false;
            MediaRouter.RouteInfo routeInfo = this.mRoute;
            if (routeInfo != null) {
                this.mCastTokenClient.clearCachedCastToken(routeInfo.getId());
            }
        }
        this.mRetryingInvalidSessionId = false;
    }

    void setInternalState(int state) {
        synchronized (this.mInternalLock) {
            this.mInternalState = state;
            if (state != 7) {
                switch (state) {
                    case 10:
                        this.mPositionDeltaStopWatch.start();
                        break;
                }
            }
            this.mPositionDeltaStopWatch.pause();
        }
    }

    private static boolean isWaitingForPlayback(int state) {
        switch (state) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean hasStartedPlayback(int state) {
        switch (state) {
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return true;
            case 4:
            default:
                return false;
        }
    }

    private static boolean isPlaying(int state) {
        return state == 10;
    }

    private static boolean isPaused(int state) {
        return state == 11;
    }

    private static boolean canBePlayed(int state) {
        return isWaitingForPlayback(state) || isPaused(state);
    }

    private static boolean hasDataSourceSet(int state) {
        return state == 2;
    }

    private static boolean isPlaybackRequestAllowed(int state) {
        return state == 2 || state == 3 || state == 4 || state == 5 || state == 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logd(String message) {
        if (LOGV) {
            Log.d("MRPMusicCast", getLogMessage(message));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logw(String message) {
        if (LOGV) {
            Log.w("MRPMusicCast", getLogMessage(message));
        }
    }

    private void logw(String message, Exception e) {
        if (LOGV) {
            Log.w("MRPMusicCast", getLogMessage(message), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logv(String message) {
        if (LOGV) {
            Log.v("MRPMusicCast", getLogMessage(message));
        }
    }

    private void loge(String message) {
        if (LOGV) {
            Log.e("MRPMusicCast", getLogMessage(message));
        }
    }

    private String getLogMessage(String message) {
        return String.format("%s[%s(%s/%s, %s) pos=%s]: %s", this.mItemStatusCategory, Integer.valueOf(this.mInternalState), this.mCastSessionManager.getSessionId(), this.mItemId, this.mCurrentSongId, Long.valueOf(getCurrentPlayPositionMillis()), message);
    }
}
