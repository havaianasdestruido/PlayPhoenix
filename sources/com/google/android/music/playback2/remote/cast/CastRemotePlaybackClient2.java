package com.google.android.music.playback2.remote.cast;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.cast.Cast;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaStatus;
import com.google.android.gms.cast.RemoteMediaPlayer;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.cast.CastSenderEventInfoBuilder;
import com.google.android.music.cast.CastTokenClient;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.cast.CastUtilsV2;
import com.google.android.music.cast.LoadCloudQueueRequestV2;
import com.google.android.music.cast.LongPauseHandler;
import com.google.android.music.cast.remotemedia.CloudQueueConstants;
import com.google.android.music.cloudclient.CloudQueueManager;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.playback.StopWatch;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.players.CloudQueueEventListener;
import com.google.android.music.playback2.players.PlayContext;
import com.google.android.music.playback2.players.PlayerConstants;
import com.google.android.music.playback2.players.PlayerListener;
import com.google.android.music.playback2.remote.RemotePlaybackClient2;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class CastRemotePlaybackClient2 extends LoggableHandler implements LongPauseHandler.Callback, RemotePlaybackClient2 {
    private final boolean LOGV;
    private volatile GoogleApiClient mApiClient;
    private String mAppContext;
    private String mAppId;
    private LoadCloudQueueRequestV2 mCachedLoadRequest;
    private final CastDevice mCastDevice;
    private final Cast.Listener mCastListener;
    private final CastTokenClient mCastTokenClient;
    private Future<String> mCastTokenFuture;
    private CastUtilsV2 mCastUtils;
    private final CloudQueueEventListener mCloudQueueEventListener;
    private final ConnectionCallbacks mConnectionCallbacks;
    private final ConnectionFailedListener mConnectionFailedListener;
    private final Context mContext;
    private CustomMessageCallback mCustomMessageCallback;
    private final Future mDatabaseTableCopyFuture;
    private CloudQueueConstants.DesiredStateAfterLoad mDesiredStateAfterLoad;
    private final MusicEventLogger mEventLogger;
    private boolean mIgnoreStatusUpdates;
    private int mInitializationRetriesLeft;
    private boolean mIsAutoReconnecting;
    private volatile boolean mIsLoadingWithAutoPlayFalse;
    private boolean mIsPlayingWoodstockStation;
    private volatile boolean mIsQueueLoaded;
    private boolean mIsQueueSynced;
    private boolean mIsResetting;
    private boolean mIsSessionInitialized;
    private boolean mIsTearDownInProgress;
    private final Object mIsTearDownInProgressLock;
    private String mItemId;
    private volatile long mKnownPositionMillis;
    private List<PlayerListener> mListeners;
    private final LongPauseHandler mLongPauseHandler;
    private int mMediaStatus;
    private boolean mPendingLeaveSession;
    private PlayQueueItem mPlayQueueItem;
    private int mPlayerState;
    private final StopWatch mPositionDeltaStopWatch;
    private RemoteMediaPlayer mRemoteMediaPlayer;
    private final MediaRouter.RouteInfo mRoute;
    private String mSessionId;
    private volatile boolean mShouldRequestFullLoadForNewWoodstockStation;
    private final boolean mShouldSetQueueBeforeSendingLoad;
    private double mVolume;

    public CastRemotePlaybackClient2(Context context, MediaRouter.RouteInfo route, CastDevice castDevice, CastTokenClient castTokenClient, CloudQueueEventListener cloudQueueEventListener, String appId, String sessionId, String appContext, long currentTrackProgressMillis, Future<String> castTokenFuture, boolean shouldSetQueueBeforeSendingLoad) {
        super("CastRemotePlaybackClient2");
        this.LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CAST_REMOTE);
        this.mIsTearDownInProgressLock = new Object();
        this.mKnownPositionMillis = 0L;
        this.mPositionDeltaStopWatch = new StopWatch();
        this.mContext = context;
        this.mRoute = route;
        this.mCastDevice = castDevice;
        this.mCastTokenClient = castTokenClient;
        this.mCloudQueueEventListener = cloudQueueEventListener;
        this.mSessionId = sessionId;
        this.mAppId = appId;
        this.mCastTokenFuture = castTokenFuture;
        this.mKnownPositionMillis = currentTrackProgressMillis;
        this.mAppContext = appContext;
        this.mCastListener = new CastListener();
        this.mConnectionCallbacks = new ConnectionCallbacks(appId);
        this.mConnectionFailedListener = new ConnectionFailedListener();
        this.mCustomMessageCallback = new CustomMessageCallback();
        this.mEventLogger = Factory.getMusicEventLogger(this.mContext);
        this.mLongPauseHandler = new LongPauseHandler(this.mContext, this, this);
        this.mListeners = new ArrayList();
        this.mPlayerState = 0;
        this.mCastUtils = new CastUtilsV2();
        this.mIsQueueLoaded = false;
        this.mIsQueueSynced = false;
        this.mIsSessionInitialized = false;
        this.mIgnoreStatusUpdates = true;
        this.mPendingLeaveSession = false;
        this.mIsTearDownInProgress = false;
        this.mIsAutoReconnecting = true ^ TextUtils.isEmpty(sessionId);
        this.mIsResetting = false;
        this.mIsLoadingWithAutoPlayFalse = false;
        this.mCachedLoadRequest = null;
        this.mDesiredStateAfterLoad = CloudQueueConstants.DesiredStateAfterLoad.NONE;
        this.mShouldSetQueueBeforeSendingLoad = shouldSetQueueBeforeSendingLoad;
        this.mIsPlayingWoodstockStation = false;
        this.mShouldRequestFullLoadForNewWoodstockStation = false;
        this.mInitializationRetriesLeft = 20;
        this.mMediaStatus = 0;
        this.mDatabaseTableCopyFuture = CloudQueueManager.copyLocalQueueToCloudQueue(this.mContext);
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void joinSession() {
        sendMessage(obtainMessage(1));
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void leaveSession() {
        synchronized (this.mIsTearDownInProgressLock) {
            if (!this.mIsTearDownInProgress) {
                sendMessage(obtainMessage(2));
                setPlayerStateAndNotify(0);
                this.mListeners.clear();
            }
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void loadCloudQueue(PlayContext playContext, boolean playOnCompletion, String trackUrl) {
        if (TextUtils.isEmpty(trackUrl)) {
            setPlayerStateAndNotify(-1);
            return;
        }
        clearCachedLoadRequest();
        this.mIsPlayingWoodstockStation = playContext.getPlayQueueItem().getId().isWoodstockDomain();
        updatePosition(playContext.getPlayPositionMillis());
        this.mPositionDeltaStopWatch.pause();
        this.mIsResetting = false;
        Message obtainMessage = obtainMessage(3);
        obtainMessage.obj = LoadCloudQueueRequestV2.newBuilder().setPlayContext(playContext).setPlayOnCompletion(playOnCompletion).setProvideCastToken(true).setTrackUrl(trackUrl).build();
        sendMessage(obtainMessage);
    }

    private void loadCloudQueueDelayed(PlayContext playContext, boolean playOnCompletion, boolean provideCastToken, String trackUrl) {
        this.mIsPlayingWoodstockStation = playContext.getPlayQueueItem().getId().isWoodstockDomain();
        this.mKnownPositionMillis = playContext.getPlayPositionMillis();
        this.mIsResetting = false;
        Message obtainMessage = obtainMessage(3);
        obtainMessage.obj = LoadCloudQueueRequestV2.newBuilder().setPlayContext(playContext).setPlayOnCompletion(playOnCompletion).setProvideCastToken(provideCastToken).setTrackUrl(trackUrl).build();
        sendMessageDelayed(obtainMessage, 500L);
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void play() {
        sendMessage(obtainMessage(4));
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void pause() {
        synchronized (this.mIsTearDownInProgressLock) {
            if (!this.mIsTearDownInProgress) {
                sendMessage(obtainMessage(5));
            }
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void reset() {
        logv("Request for player reset");
        pause();
        setPlayerStateAndNotify(0);
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void seek(long positionMillis) {
        Message obtainMessage = obtainMessage(6);
        obtainMessage.obj = new SeekRequest(this.mItemId, positionMillis);
        sendMessage(obtainMessage);
    }

    public void onForceCreateSessionDecision(boolean shouldForceCreate) {
        StringBuilder sb = new StringBuilder(36);
        sb.append("Force create session decision: ");
        sb.append(shouldForceCreate);
        Log.d("MusicCastRemote", sb.toString());
        if (shouldForceCreate) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("command", "evictOtherSenders");
                if (this.LOGV) {
                    String valueOf = String.valueOf(jSONObject.toString());
                    Log.d("MusicCastRemote", valueOf.length() != 0 ? "Cast.CastApi.sendMessage forceCreateSession: ".concat(valueOf) : new String("Cast.CastApi.sendMessage forceCreateSession: "));
                }
                GoogleApiClient googleApiClient = this.mApiClient;
                if (googleApiClient == null) {
                    Log.e("MusicCastRemote", "Null API client in onForceCreateSessionDecision.");
                    return;
                } else {
                    Cast.CastApi.sendMessage(googleApiClient, this.mCustomMessageCallback.getNamespace(), jSONObject.toString());
                    return;
                }
            } catch (JSONException e) {
                Log.e("MusicCastRemote", "Error creating evictOtherSenders JSON");
                return;
            }
        }
        leaveSession();
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void skipToNextItemInFreeRadioContext() {
        sendEmptyMessage(9);
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void setVolume(double volume) {
        Message obtainMessage = obtainMessage(7);
        obtainMessage.obj = Double.valueOf(volume);
        sendMessage(obtainMessage);
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public long getPositionMillis() {
        return this.mKnownPositionMillis + this.mPositionDeltaStopWatch.getTime();
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void refreshCloudQueue() {
        synchronized (this.mIsTearDownInProgressLock) {
            if (!this.mIsTearDownInProgress) {
                sendEmptyMessage(8);
            }
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void onQueueCleared() {
        synchronized (this.mIsTearDownInProgressLock) {
            if (!this.mIsTearDownInProgress) {
                this.mIsResetting = true;
                sendEmptyMessage(10);
            }
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public int getState() {
        return this.mPlayerState;
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void registerListener(PlayerListener listener) {
        this.mListeners.add(listener);
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void removeListener(PlayerListener listener) {
        this.mListeners.remove(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlayerStateAndNotify(int playerState) {
        if (playerState != this.mPlayerState) {
            this.mPlayerState = playerState;
            String valueOf = String.valueOf(PlayerConstants.stateToString(playerState));
            logv(valueOf.length() != 0 ? "Player state changed - new state: ".concat(valueOf) : new String("Player state changed - new state: "));
            for (PlayerListener playerListener : this.mListeners) {
                playerListener.onPlayerStateChanged(playerState, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncQueueAndAttachToSession(final boolean up, final boolean resetIfUp) {
        post(new Runnable() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.1
            @Override // java.lang.Runnable
            public void run() {
                if (up) {
                    if (resetIfUp) {
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            Log.v("MusicCastRemote", "Resetting receiver");
                        }
                        CastRemotePlaybackClient2.this.handleReset();
                    }
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        Log.v("MusicCastRemote", "Setting cloud queue");
                    }
                    CastRemotePlaybackClient2.this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_SET_QUEUE_TOTAL, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
                    CastRemotePlaybackClient2.this.mCloudQueueEventListener.onFirstSenderConnected(CastRemotePlaybackClient2.this.mRoute.getId(), CastRemotePlaybackClient2.this.mSessionId, CastRemotePlaybackClient2.this.mRoute.getName());
                    CastRemotePlaybackClient2.this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_SET_QUEUE_TOTAL, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.AFTER);
                    CastRemotePlaybackClient2.this.mIsQueueSynced = true;
                    if (CastRemotePlaybackClient2.this.mShouldSetQueueBeforeSendingLoad) {
                        Log.d("MusicCastRemote", "setQueue complete, checking for cached load");
                        CastRemotePlaybackClient2.this.sendCachedLoadRequestIfReady();
                    }
                } else {
                    CastRemotePlaybackClient2.this.mCloudQueueEventListener.onAdditionalSenderConnected(CastRemotePlaybackClient2.this.mItemId, CastRemotePlaybackClient2.this.mRoute.getId(), CastRemotePlaybackClient2.this.mSessionId, CastRemotePlaybackClient2.this.mRoute.getName());
                }
                CastRemotePlaybackClient2.this.mIsAutoReconnecting = false;
                CastRemotePlaybackClient2.this.mIgnoreStatusUpdates = false;
                GoogleApiClient googleApiClient = CastRemotePlaybackClient2.this.mApiClient;
                if (googleApiClient != null) {
                    try {
                        CastRemotePlaybackClient2.this.mRemoteMediaPlayer.requestStatus(googleApiClient);
                        return;
                    } catch (IllegalStateException e) {
                        Log.w("MusicCastRemote", "Caught IllegalStateException during .requestStatus(). Ignoring.", e);
                        return;
                    }
                }
                Log.e("MusicCastRemote", "Null API client in syncQueueAndAttachToSession.");
            }
        });
    }

    private void handleProcessedTrackChange() {
        int i = this.mMediaStatus;
        boolean z = this.mIsQueueLoaded;
        StringBuilder sb = new StringBuilder(45);
        sb.append("mMediaStatus=");
        sb.append(i);
        sb.append(" mIsQueueLoaded=");
        sb.append(z);
        Log.v("MusicCastRemote", sb.toString());
        int i2 = this.mMediaStatus;
        if (i2 == 2) {
            this.mIsQueueLoaded = true;
            setPlayerStateAndNotify(3);
            this.mPositionDeltaStopWatch.start();
            this.mLongPauseHandler.stop();
        } else if (i2 == 3) {
            this.mIsQueueLoaded = true;
            this.mPositionDeltaStopWatch.pause();
            setPlayerStateAndNotify(4);
            this.mLongPauseHandler.start();
        } else {
            this.mLongPauseHandler.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError() {
        MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.3
            @Override // java.lang.Runnable
            public void run() {
                if (!CastRemotePlaybackClient2.this.mRoute.getId().equalsIgnoreCase(MediaRouter.getInstance(CastRemotePlaybackClient2.this.mContext).getSelectedRoute().getId())) {
                    String valueOf = String.valueOf(CastRemotePlaybackClient2.this.mRoute.getName());
                    Log.e("MusicCastRemote", valueOf.length() != 0 ? "Error occurred. Process is not connected to route - ".concat(valueOf) : new String("Error occurred. Process is not connected to route - "));
                    CastRemotePlaybackClient2.this.tearDown();
                }
            }
        }, this.mContext);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        switch (msg.what) {
            case 1:
                handleJoinSession();
                return;
            case 2:
                handleLeaveSession();
                return;
            case 3:
                LoadCloudQueueRequestV2 loadCloudQueueRequestV2 = (LoadCloudQueueRequestV2) msg.obj;
                if (loadCloudQueueRequestV2 == null) {
                    Log.e("MusicCastRemote", "Missing request data for loadCloudQueue request content");
                    return;
                } else {
                    handleLoadCloudQueue(loadCloudQueueRequestV2.getPlayContext(), loadCloudQueueRequestV2.getPlayOnCompletion(), loadCloudQueueRequestV2.getProvideCastToken(), loadCloudQueueRequestV2.getTrackUrl(), false);
                    return;
                }
            case 4:
                handlePlay();
                return;
            case 5:
                handlePause();
                return;
            case 6:
                SeekRequest seekRequest = (SeekRequest) msg.obj;
                if (seekRequest == null) {
                    Log.e("MusicCastRemote", "Missing request data for seek request content");
                    return;
                } else {
                    handleSeek(this.mItemId, seekRequest.getPositionMillis());
                    return;
                }
            case 7:
                Double d = (Double) msg.obj;
                if (d == null) {
                    Log.e("MusicCastRemote", "Missing request data for setVolume request content");
                    return;
                } else {
                    handleSetVolume(d.doubleValue());
                    return;
                }
            case 8:
                handleRefreshCloudQueue();
                return;
            case 9:
                handleWoodstockSkip();
                return;
            case 10:
                handleReset();
                return;
            case 11:
                handleError();
                return;
            default:
                Log.e("MusicCastRemote", "Unknown message");
                return;
        }
    }

    private void handleJoinSession() {
        this.mApiClient = new GoogleApiClient.Builder(this.mContext).addApi(Cast.API, Cast.CastOptions.builder(this.mCastDevice, this.mCastListener).setVerboseLoggingEnabled(true).build()).addConnectionCallbacks(this.mConnectionCallbacks).addOnConnectionFailedListener(this.mConnectionFailedListener).build();
        this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_CONNECT, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
        this.mApiClient.connect();
        logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.CONNECT_TO_RECEIVER, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
    }

    private void handleLeaveSession() {
        if (TextUtils.isEmpty(this.mSessionId)) {
            Log.d("MusicCastRemote", "Delaying leaveSession");
            this.mPendingLeaveSession = true;
            return;
        }
        doLeaveSession();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doLeaveSession() {
        GoogleApiClient googleApiClient = this.mApiClient;
        if (googleApiClient != null && googleApiClient.isConnected()) {
            this.mCloudQueueEventListener.notifyClearReconnectStateAndClearRouteInfo();
            if (this.LOGV) {
                Log.d("MusicCastRemote", "Cast.CastApi.leaveApplication");
            }
            try {
                Cast.CastApi.leaveApplication(googleApiClient).setResultCallback(new ResultCallback<Status>() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.4
                    @Override // com.google.android.gms.common.api.ResultCallback
                    public void onResult(Status status) {
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            Log.v("MusicCastRemote", "session left");
                        }
                        if (!status.isSuccess()) {
                            CastRemotePlaybackClient2.this.dumpState("leaveSession");
                        }
                    }
                });
            } catch (IllegalStateException e) {
                Log.e("MusicCastRemote", "Caught IllegalStateException during leaveApplication", e);
            }
        }
        tearDown();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0156 A[Catch: JSONException -> 0x0228, TryCatch #2 {JSONException -> 0x0228, blocks: (B:43:0x0129, B:46:0x012e, B:48:0x0132, B:49:0x0137, B:56:0x014c, B:58:0x0150, B:60:0x0156, B:62:0x015a, B:63:0x015f, B:65:0x0169, B:70:0x017d, B:67:0x0174, B:69:0x0178, B:54:0x0143, B:71:0x0197), top: B:90:0x0129, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0174 A[Catch: JSONException -> 0x0228, TryCatch #2 {JSONException -> 0x0228, blocks: (B:43:0x0129, B:46:0x012e, B:48:0x0132, B:49:0x0137, B:56:0x014c, B:58:0x0150, B:60:0x0156, B:62:0x015a, B:63:0x015f, B:65:0x0169, B:70:0x017d, B:67:0x0174, B:69:0x0178, B:54:0x0143, B:71:0x0197), top: B:90:0x0129, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b3 A[Catch: IllegalStateException -> 0x0212, TryCatch #0 {IllegalStateException -> 0x0212, blocks: (B:72:0x01af, B:74:0x01b3, B:75:0x01cf, B:77:0x01d3, B:81:0x01e3), top: B:89:0x01af }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d3 A[Catch: IllegalStateException -> 0x0212, TryCatch #0 {IllegalStateException -> 0x0212, blocks: (B:72:0x01af, B:74:0x01b3, B:75:0x01cf, B:77:0x01d3, B:81:0x01e3), top: B:89:0x01af }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void handleLoadCloudQueue(final com.google.android.music.playback2.players.PlayContext r19, boolean r20, boolean r21, java.lang.String r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.handleLoadCloudQueue(com.google.android.music.playback2.players.PlayContext, boolean, boolean, java.lang.String, boolean):void");
    }

    private void handlePlay() {
        if (this.LOGV) {
            Log.v("MusicCastRemote", "handlePlay");
        }
        if (readyForPlaybackCommands()) {
            try {
                GoogleApiClient googleApiClient = this.mApiClient;
                if (googleApiClient == null) {
                    Log.e("MusicCastRemote", "Null API client in handlePlay.");
                    logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PLAY, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.UNINITIALIZED_API_CLIENT);
                    return;
                }
                this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_PLAY, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
                this.mRemoteMediaPlayer.play(googleApiClient).setResultCallback(new ResultCallback<RemoteMediaPlayer.MediaChannelResult>() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.6
                    @Override // com.google.android.gms.common.api.ResultCallback
                    public void onResult(RemoteMediaPlayer.MediaChannelResult result) {
                        CastRemotePlaybackClient2.this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_PLAY, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.AFTER);
                        int statusCode = result.getStatus().getStatusCode();
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            StringBuilder sb = new StringBuilder(26);
                            sb.append("Play onResult: ");
                            sb.append(statusCode);
                            Log.v("MusicCastRemote", sb.toString());
                        }
                        if (!result.getStatus().isSuccess()) {
                            CastRemotePlaybackClient2.this.dumpState("play");
                            if (statusCode != 2103 || statusCode != 2101) {
                                CastRemotePlaybackClient2.this.setGenericPlaybackErrorAndNotify();
                                CastRemotePlaybackClient2.this.handleError();
                            }
                        }
                        CastRemotePlaybackClient2 castRemotePlaybackClient2 = CastRemotePlaybackClient2.this;
                        PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PLAY;
                        Status status = result.getStatus();
                        CastRemotePlaybackClient2 castRemotePlaybackClient22 = CastRemotePlaybackClient2.this;
                        castRemotePlaybackClient2.logCastApiResultWithTrackInfo(eventType, status, castRemotePlaybackClient22.getTrackInfo(castRemotePlaybackClient22.mItemId));
                    }
                });
                logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PLAY, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
                return;
            } catch (IllegalStateException e) {
                Log.w("MusicCastRemote", "Caught IllegalStateException during .play().  Ignoring.", e);
                logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PLAY, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.INVALID_API_CLIENT);
                return;
            }
        }
        this.mDesiredStateAfterLoad = CloudQueueConstants.DesiredStateAfterLoad.PLAYING;
    }

    private void handlePause() {
        if (this.LOGV) {
            Log.v("MusicCastRemote", "handlePause");
        }
        if (readyForPlaybackCommands()) {
            try {
                GoogleApiClient googleApiClient = this.mApiClient;
                if (googleApiClient == null) {
                    Log.e("MusicCastRemote", "Null API client in handlePause.");
                    logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PAUSE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.UNINITIALIZED_API_CLIENT);
                    return;
                }
                this.mRemoteMediaPlayer.pause(googleApiClient).setResultCallback(new ResultCallback<RemoteMediaPlayer.MediaChannelResult>() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.7
                    @Override // com.google.android.gms.common.api.ResultCallback
                    public void onResult(RemoteMediaPlayer.MediaChannelResult result) {
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            int statusCode = result.getStatus().getStatusCode();
                            StringBuilder sb = new StringBuilder(27);
                            sb.append("Pause onResult: ");
                            sb.append(statusCode);
                            Log.v("MusicCastRemote", sb.toString());
                        }
                        CastRemotePlaybackClient2.this.mPositionDeltaStopWatch.pause();
                        int statusCode2 = result.getStatus().getStatusCode();
                        if (!result.getStatus().isSuccess()) {
                            CastRemotePlaybackClient2.this.dumpState("pause");
                            if (statusCode2 != 2103 || statusCode2 != 2101 || !CastRemotePlaybackClient2.this.mIsResetting) {
                                CastRemotePlaybackClient2.this.setGenericPlaybackErrorAndNotify();
                                CastRemotePlaybackClient2.this.handleError();
                            }
                        }
                        CastRemotePlaybackClient2 castRemotePlaybackClient2 = CastRemotePlaybackClient2.this;
                        PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PAUSE;
                        Status status = result.getStatus();
                        CastRemotePlaybackClient2 castRemotePlaybackClient22 = CastRemotePlaybackClient2.this;
                        castRemotePlaybackClient2.logCastApiResultWithTrackInfo(eventType, status, castRemotePlaybackClient22.getTrackInfo(castRemotePlaybackClient22.mItemId));
                    }
                });
                logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PAUSE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
                return;
            } catch (IllegalStateException e) {
                Log.w("MusicCastRemote", "Caught IllegalStateException during .pause().  Ignoring.", e);
                logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PAUSE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.INVALID_API_CLIENT);
                return;
            }
        }
        this.mDesiredStateAfterLoad = CloudQueueConstants.DesiredStateAfterLoad.PAUSED;
    }

    private void handleSeek(final String itemId, long positionMillis) {
        if (this.LOGV) {
            Log.v("MusicCastRemote", String.format("handleSeek. itemId: %s, positionMillis: %d", itemId, Long.valueOf(positionMillis)));
        }
        if (readyForPlaybackCommands()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("itemId", itemId);
                if (this.LOGV) {
                    String valueOf = String.valueOf(jSONObject.toString());
                    Log.v("MusicCastRemote", valueOf.length() != 0 ? "Custom data: ".concat(valueOf) : new String("Custom data: "));
                }
                try {
                    GoogleApiClient googleApiClient = this.mApiClient;
                    if (googleApiClient == null) {
                        Log.e("MusicCastRemote", "Null API client in handleSeek.");
                        logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.SEEK, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.UNINITIALIZED_API_CLIENT);
                        return;
                    }
                    this.mRemoteMediaPlayer.seek(googleApiClient, positionMillis).setResultCallback(new ResultCallback<RemoteMediaPlayer.MediaChannelResult>() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.8
                        @Override // com.google.android.gms.common.api.ResultCallback
                        public void onResult(RemoteMediaPlayer.MediaChannelResult result) {
                            if (CastRemotePlaybackClient2.this.LOGV) {
                                int statusCode = result.getStatus().getStatusCode();
                                StringBuilder sb = new StringBuilder(26);
                                sb.append("Seek onResult: ");
                                sb.append(statusCode);
                                Log.v("MusicCastRemote", sb.toString());
                            }
                            if (!result.getStatus().isSuccess()) {
                                CastRemotePlaybackClient2.this.dumpState("seek");
                            }
                            CastRemotePlaybackClient2.this.logCastApiResultWithTrackInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.SEEK, result.getStatus(), CastRemotePlaybackClient2.this.getTrackInfo(itemId));
                        }
                    });
                    this.mPositionDeltaStopWatch.pause();
                    logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.SEEK, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
                } catch (IllegalStateException e) {
                    Log.w("MusicCastRemote", "Caught IllegalStateException during .seek().  Ignoring.", e);
                    logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.SEEK, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.INVALID_API_CLIENT);
                }
            } catch (JSONException e2) {
                Log.e("MusicCastRemote", "Error creating seek custom JSON data");
                logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.SEEK, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.JSON_EXCEPTION);
            }
        }
    }

    private void handleSetVolume(final double volume) {
        if (this.LOGV) {
            Log.v("MusicCastRemote", String.format("handleSetVolume.  volume: %f", Double.valueOf(volume)));
        }
        if (readyForLoad()) {
            this.mVolume = volume;
            try {
                GoogleApiClient googleApiClient = this.mApiClient;
                if (googleApiClient == null) {
                    Log.e("MusicCastRemote", "Null API client in handleSetVolume.");
                    logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.VOLUME_CHANGE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.UNINITIALIZED_API_CLIENT);
                    return;
                }
                this.mRemoteMediaPlayer.setStreamVolume(googleApiClient, volume).setResultCallback(new ResultCallback<RemoteMediaPlayer.MediaChannelResult>() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.9
                    @Override // com.google.android.gms.common.api.ResultCallback
                    public void onResult(RemoteMediaPlayer.MediaChannelResult result) {
                        Status status = result.getStatus();
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            Log.v("MusicCastRemote", String.format("setStreamVolume success: %b, volume: %f, onResult: %d", Boolean.valueOf(status.isSuccess()), Double.valueOf(volume), Integer.valueOf(status.getStatusCode())));
                        }
                        if (!result.getStatus().isSuccess()) {
                            CastRemotePlaybackClient2.this.verboseDumpState("setStreamVolume failed");
                        }
                        CastRemotePlaybackClient2.this.logCastApiResult(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.VOLUME_CHANGE, result.getStatus());
                    }
                });
                logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.VOLUME_CHANGE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
            } catch (IllegalStateException e) {
                Log.w("MusicCastRemote", "Caught IllegalStateException during .setStreamVolume().  Ignoring.", e);
                logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.VOLUME_CHANGE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.INVALID_API_CLIENT);
            }
        }
    }

    private void handleRefreshCloudQueue() {
        if (this.LOGV) {
            Log.v("MusicCastRemote", "handleRefreshCloudQueue");
        }
        if (readyForPlaybackCommands()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("command", "refreshCloudQueue");
                if (this.LOGV) {
                    String valueOf = String.valueOf(jSONObject.toString());
                    Log.v("MusicCastRemote", valueOf.length() != 0 ? "Cast.CastApi.sendMessage refreshCQ: ".concat(valueOf) : new String("Cast.CastApi.sendMessage refreshCQ: "));
                }
                GoogleApiClient googleApiClient = this.mApiClient;
                if (googleApiClient == null) {
                    Log.e("MusicCastRemote", "Null API client in handleRefreshCloudQueue.");
                    logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.REFRESH_QUEUE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.UNINITIALIZED_API_CLIENT);
                    return;
                }
                Cast.CastApi.sendMessage(googleApiClient, this.mCustomMessageCallback.getNamespace(), jSONObject.toString()).setResultCallback(new ResultCallback<Status>() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.10
                    @Override // com.google.android.gms.common.api.ResultCallback
                    public void onResult(Status status) {
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            int statusCode = status.getStatusCode();
                            StringBuilder sb = new StringBuilder(41);
                            sb.append("Refresh cloud queue onResult: ");
                            sb.append(statusCode);
                            Log.v("MusicCastRemote", sb.toString());
                        }
                        if (!status.isSuccess()) {
                            CastRemotePlaybackClient2.this.dumpState("Refresh cloud queue failed");
                        }
                        CastRemotePlaybackClient2.this.logCastApiResult(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.REFRESH_QUEUE, status);
                    }
                });
                logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.REFRESH_QUEUE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
            } catch (JSONException e) {
                Log.e("MusicCastRemote", "Error creating refreshCloudQueue JSON");
                logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.REFRESH_QUEUE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.JSON_EXCEPTION);
            }
        }
    }

    private void handleWoodstockSkip() {
        if (this.LOGV) {
            Log.v("MusicCastRemote", "handleWoodstockSkip");
        }
        if (readyForPlaybackCommands()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("command", "skip");
                if (this.LOGV) {
                    String valueOf = String.valueOf(jSONObject.toString());
                    Log.v("MusicCastRemote", valueOf.length() != 0 ? "Issuing skip command: ".concat(valueOf) : new String("Issuing skip command: "));
                }
                GoogleApiClient googleApiClient = this.mApiClient;
                if (googleApiClient == null) {
                    Log.e("MusicCastRemote", "Null API client in handleWoodstockSkip.");
                    logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.WOODSTOCK_SKIP, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.UNINITIALIZED_API_CLIENT);
                    return;
                }
                Cast.CastApi.sendMessage(googleApiClient, this.mCustomMessageCallback.getNamespace(), jSONObject.toString()).setResultCallback(new ResultCallback<Status>() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.11
                    @Override // com.google.android.gms.common.api.ResultCallback
                    public void onResult(Status status) {
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            int statusCode = status.getStatusCode();
                            StringBuilder sb = new StringBuilder(36);
                            sb.append("Woodstock skip onResult: ");
                            sb.append(statusCode);
                            Log.v("MusicCastRemote", sb.toString());
                        }
                        if (!status.isSuccess()) {
                            CastRemotePlaybackClient2.this.dumpState("woodstockSkip failed");
                        }
                        CastRemotePlaybackClient2.this.logCastApiResult(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.WOODSTOCK_SKIP, status);
                    }
                });
                logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.WOODSTOCK_SKIP, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
            } catch (JSONException e) {
                Log.e("MusicCastRemote", "Error creating skip JSON");
                logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.WOODSTOCK_SKIP, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.JSON_EXCEPTION);
            }
        } else if (this.LOGV) {
            Log.v("MusicCastRemote", "handleWoodstockSkip - not ready for playback commands.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReset() {
        if (this.LOGV) {
            Log.v("MusicCastRemote", "handleReset");
        }
        if (!readyForPlaybackCommands()) {
            Log.e("MusicCastRemote", "handleReset - not ready for playback commands.");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("command", "reset");
            if (this.LOGV) {
                String valueOf = String.valueOf(jSONObject.toString());
                Log.d("MusicCastRemote", valueOf.length() != 0 ? "Cast.CastApi.sendMessage - handleReset: ".concat(valueOf) : new String("Cast.CastApi.sendMessage - handleReset: "));
            }
            GoogleApiClient googleApiClient = this.mApiClient;
            if (googleApiClient == null) {
                Log.e("MusicCastRemote", "Null API client in handleReset.");
                logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.RESET_QUEUE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.UNINITIALIZED_API_CLIENT);
                return;
            }
            Cast.CastApi.sendMessage(googleApiClient, this.mCustomMessageCallback.getNamespace(), jSONObject.toString()).setResultCallback(new ResultCallback<Status>() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.12
                @Override // com.google.android.gms.common.api.ResultCallback
                public void onResult(Status status) {
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        int statusCode = status.getStatusCode();
                        StringBuilder sb = new StringBuilder(39);
                        sb.append("Reset cloud queue onResult: ");
                        sb.append(statusCode);
                        Log.v("MusicCastRemote", sb.toString());
                    }
                    if (!status.isSuccess()) {
                        CastRemotePlaybackClient2.this.dumpState("resetQueue failed");
                    }
                    CastRemotePlaybackClient2.this.logCastApiResult(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.RESET_QUEUE, status);
                }
            });
            logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.RESET_QUEUE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
        } catch (JSONException e) {
            Log.e("MusicCastRemote", "Error creating reset JSON");
            logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.RESET_QUEUE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.JSON_EXCEPTION);
        }
    }

    /* loaded from: classes2.dex */
    private class CastListener extends Cast.Listener {
        private CastListener() {
        }

        @Override // com.google.android.gms.cast.Cast.Listener
        public void onApplicationDisconnected(int errorCode) {
            if (CastRemotePlaybackClient2.this.LOGV) {
                StringBuilder sb = new StringBuilder(38);
                sb.append("onApplicationDisconnected: ");
                sb.append(errorCode);
                Log.v("MusicCastRemote", sb.toString());
            }
            CastRemotePlaybackClient2.this.tearDown();
        }

        @Override // com.google.android.gms.cast.Cast.Listener
        public void onApplicationStatusChanged() {
            if (CastRemotePlaybackClient2.this.LOGV) {
                Log.v("MusicCastRemote", "CastListener onApplicationStatusChanged");
            }
            GoogleApiClient googleApiClient = CastRemotePlaybackClient2.this.mApiClient;
            if (googleApiClient != null && googleApiClient.isConnected()) {
                try {
                    String applicationStatus = Cast.CastApi.getApplicationStatus(googleApiClient);
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        String valueOf = String.valueOf(applicationStatus);
                        Log.d("MusicCastRemote", valueOf.length() != 0 ? "CastListener onApplicationStatusChanged: status: ".concat(valueOf) : new String("CastListener onApplicationStatusChanged: status: "));
                    }
                } catch (IllegalStateException e) {
                    Log.w("MusicCastRemote", "CastListener Unable to get the application status", e);
                }
            }
        }

        @Override // com.google.android.gms.cast.Cast.Listener
        public void onVolumeChanged() {
            if (CastRemotePlaybackClient2.this.LOGV) {
                Log.v("MusicCastRemote", "CastListener onVolumeChanged");
            }
            GoogleApiClient googleApiClient = CastRemotePlaybackClient2.this.mApiClient;
            if (googleApiClient != null && googleApiClient.isConnected()) {
                try {
                    double volume = Cast.CastApi.getVolume(googleApiClient);
                    boolean isMute = Cast.CastApi.isMute(googleApiClient);
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        Log.d("MusicCastRemote", String.format("CastListener onVolumeChanged: volume: %f, isMute: %b", Double.valueOf(volume), Boolean.valueOf(isMute)));
                    }
                } catch (IllegalStateException e) {
                    Log.w("MusicCastRemote", "CastListener Unable to get the volume", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ConnectionFailedListener implements GoogleApiClient.OnConnectionFailedListener {
        private ConnectionFailedListener() {
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(ConnectionResult result) {
            int errorCode = result.getErrorCode();
            StringBuilder sb = new StringBuilder(31);
            sb.append("onConnectionFailed: ");
            sb.append(errorCode);
            Log.e("MusicCastRemote", sb.toString());
            CastRemotePlaybackClient2.this.dumpState("onConnectionFailed");
            CastRemotePlaybackClient2.this.tearDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ConnectionCallbacks implements GoogleApiClient.ConnectionCallbacks {
        private final String mAppId;

        private ConnectionCallbacks(String appId) {
            this.mAppId = appId;
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnected(Bundle connectionHint) {
            CastRemotePlaybackClient2.this.removeMessages(11);
            CastRemotePlaybackClient2.this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_CONNECT, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.AFTER);
            CastRemotePlaybackClient2.this.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.CONNECT_TO_RECEIVER, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SUCCEEDED);
            if (CastRemotePlaybackClient2.this.LOGV) {
                Log.v("MusicCastRemote", "onConnected");
            }
            CastRemotePlaybackClient2.this.post(new Runnable() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.ConnectionCallbacks.1
                @Override // java.lang.Runnable
                public void run() {
                    CastRemotePlaybackClient2.this.mCloudQueueEventListener.notifyClearReconnectStateAndClearRouteInfo();
                    ConnectionCallbacks.this.launchAndJoinSession();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void launchAndJoinSession() {
            final GoogleApiClient googleApiClient = CastRemotePlaybackClient2.this.mApiClient;
            if (googleApiClient == null) {
                Log.e("MusicCastRemote", "Null API client in launchAndJoinSession.");
                return;
            }
            final boolean z = Gservices.getBoolean(CastRemotePlaybackClient2.this.mContext.getContentResolver(), "music_enable_cloud_queue_multisender_prompt", false);
            final boolean z2 = Gservices.getBoolean(CastRemotePlaybackClient2.this.mContext.getContentResolver(), "music_enable_cloud_queue_different_account_prompt", false);
            ResultCallback<Cast.ApplicationConnectionResult> resultCallback = new ResultCallback<Cast.ApplicationConnectionResult>() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.ConnectionCallbacks.2
                @Override // com.google.android.gms.common.api.ResultCallback
                public void onResult(Cast.ApplicationConnectionResult result) {
                    CastRemotePlaybackClient2.this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_LAUNCH_OR_JOIN_APP, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.AFTER);
                    Status status = result.getStatus();
                    ConnectionCallbacks.this.logCastReceiverAppConnectionResult(status);
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        int statusCode = status.getStatusCode();
                        StringBuilder sb = new StringBuilder(39);
                        sb.append("launchApplication onResult: ");
                        sb.append(statusCode);
                        Log.v("MusicCastRemote", sb.toString());
                    }
                    synchronized (CastRemotePlaybackClient2.this.mIsTearDownInProgressLock) {
                        if (status.isSuccess() && !CastRemotePlaybackClient2.this.mIsTearDownInProgress) {
                            if (CastRemotePlaybackClient2.this.mPendingLeaveSession) {
                                Log.d("MusicCastRemote", "Executing delayed leaveSession");
                                CastRemotePlaybackClient2.this.doLeaveSession();
                            } else {
                                onConnectionSuccessful(result);
                            }
                        } else {
                            onConnectionError(status);
                        }
                    }
                }

                private void onConnectionSuccessful(Cast.ApplicationConnectionResult result) {
                    ApplicationMetadata applicationMetadata = result.getApplicationMetadata();
                    CastRemotePlaybackClient2.this.mSessionId = result.getSessionId();
                    String applicationStatus = result.getApplicationStatus();
                    boolean wasLaunched = result.getWasLaunched();
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        String name = applicationMetadata.getName();
                        String str = CastRemotePlaybackClient2.this.mSessionId;
                        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 53 + String.valueOf(applicationStatus).length() + String.valueOf(str).length());
                        sb.append("app name: ");
                        sb.append(name);
                        sb.append(", status: ");
                        sb.append(applicationStatus);
                        sb.append(", sessionId: ");
                        sb.append(str);
                        sb.append(", wasLaunched: ");
                        sb.append(wasLaunched);
                        Log.v("MusicCastRemote", sb.toString());
                    }
                    ConnectionCallbacks.this.createMessageCallbacks();
                    boolean z3 = z || z2;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("command", "joinSessionExtras");
                        jSONObject.put("cloudQueueAppContext", CastRemotePlaybackClient2.this.mAppContext);
                        jSONObject.put("softJoin", z3);
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            String valueOf = String.valueOf(jSONObject.toString());
                            Log.v("MusicCastRemote", valueOf.length() != 0 ? "joinSessionExtras: ".concat(valueOf) : new String("joinSessionExtras: "));
                        }
                        ResultCallback<Status> resultCallback2 = new ResultCallback<Status>() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.ConnectionCallbacks.2.1
                            @Override // com.google.android.gms.common.api.ResultCallback
                            public void onResult(Status status) {
                                CastRemotePlaybackClient2.this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_RECEIVER_JOIN_SESSION, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.AFTER);
                                CastRemotePlaybackClient2.this.logCastApiResult(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.JOIN_RECEIVER_SESSION, status);
                                if (CastRemotePlaybackClient2.this.LOGV) {
                                    int statusCode = status.getStatusCode();
                                    StringBuilder sb2 = new StringBuilder(45);
                                    sb2.append("joinSessionExtras message status: ");
                                    sb2.append(statusCode);
                                    Log.v("MusicCastRemote", sb2.toString());
                                }
                                if (!status.isSuccess()) {
                                    Log.e("MusicCastRemote", "Invalidating route due to joinSessionExtras error");
                                    CastRemotePlaybackClient2.this.dumpState("joinSessionExtras");
                                    CastRemotePlaybackClient2.this.notifyMediaRouteDisconnection();
                                }
                            }
                        };
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            String valueOf2 = String.valueOf(jSONObject.toString());
                            Log.d("MusicCastRemote", valueOf2.length() != 0 ? "Cast.CastApi.sendMessage joinSession: ".concat(valueOf2) : new String("Cast.CastApi.sendMessage joinSession: "));
                        }
                        CastRemotePlaybackClient2.this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_RECEIVER_JOIN_SESSION, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
                        Cast.CastApi.sendMessage(googleApiClient, CastRemotePlaybackClient2.this.mCustomMessageCallback.getNamespace(), jSONObject.toString()).setResultCallback(resultCallback2);
                        CastRemotePlaybackClient2.this.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.JOIN_RECEIVER_SESSION, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
                    } catch (JSONException e) {
                        Log.e("MusicCastRemote", "Error creating joinSessionExtras JSON");
                    }
                }

                private void onConnectionError(Status status) {
                    int statusCode = status.getStatusCode();
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("Failed to join application: ");
                    sb.append(statusCode);
                    Log.e("MusicCastRemote", sb.toString());
                    CastRemotePlaybackClient2.this.mIsSessionInitialized = false;
                    if (status.getStatusCode() == 2002) {
                        Log.i("MusicCastRemote", "Not tearing down session, as our request was cancelled.");
                        return;
                    }
                    Log.i("MusicCastRemote", "Couldn't join session, so tearing it down.");
                    CastRemotePlaybackClient2.this.dumpState("joinSession");
                    CastRemotePlaybackClient2.this.tearDown();
                }
            };
            CastRemotePlaybackClient2.this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_LAUNCH_OR_JOIN_APP, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
            try {
                if (TextUtils.isEmpty(CastRemotePlaybackClient2.this.mSessionId)) {
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        Log.v("MusicCastRemote", "Cast.CastApi.launchApplication - session ID is empty/null");
                    }
                    Cast.CastApi.launchApplication(googleApiClient, this.mAppId).setResultCallback(resultCallback);
                    CastRemotePlaybackClient2.this.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.LAUNCH_RECEIVER_APPLICATION, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
                    return;
                }
                if (CastRemotePlaybackClient2.this.LOGV) {
                    String valueOf = String.valueOf(CastRemotePlaybackClient2.this.mSessionId);
                    Log.v("MusicCastRemote", valueOf.length() != 0 ? "Cast.CastApi.joinApplication - with previous session ID: ".concat(valueOf) : new String("Cast.CastApi.joinApplication - with previous session ID: "));
                }
                Cast.CastApi.joinApplication(googleApiClient, this.mAppId, CastRemotePlaybackClient2.this.mSessionId).setResultCallback(resultCallback);
                CastRemotePlaybackClient2.this.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.JOIN_RECEIVER_APPLICATION, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
            } catch (IllegalStateException e) {
                Log.e("MusicCastRemote", "Caught IllegalStateException during launch/join application", e);
                CastRemotePlaybackClient2.this.logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.LAUNCH_RECEIVER_APPLICATION, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.INVALID_API_CLIENT);
                CastRemotePlaybackClient2.this.tearDown();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void logCastReceiverAppConnectionResult(Status status) {
            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.LAUNCH_RECEIVER_APPLICATION;
            if (!TextUtils.isEmpty(CastRemotePlaybackClient2.this.mSessionId)) {
                eventType = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.JOIN_RECEIVER_APPLICATION;
            }
            CastRemotePlaybackClient2.this.logCastApiResult(eventType, status);
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnectionSuspended(int cause) {
            if (CastRemotePlaybackClient2.this.LOGV) {
                StringBuilder sb = new StringBuilder(34);
                sb.append("onConnectionSuspended: ");
                sb.append(cause);
                Log.v("MusicCastRemote", sb.toString());
            }
            if (CastRemotePlaybackClient2.this.mRoute != null) {
                String id = CastRemotePlaybackClient2.this.mRoute.getId();
                String str = CastRemotePlaybackClient2.this.mSessionId;
                StringBuilder sb2 = new StringBuilder(String.valueOf(id).length() + 53 + String.valueOf(str).length());
                sb2.append("Intending to reconnect to route ID: ");
                sb2.append(id);
                sb2.append(" with sessionId: ");
                sb2.append(str);
                Log.d("MusicCastRemote", sb2.toString());
                CastRemotePlaybackClient2.this.verboseDumpState("onConnectionSuspended");
                if (!TextUtils.isEmpty(CastRemotePlaybackClient2.this.mSessionId)) {
                    CastRemotePlaybackClient2.this.mIsAutoReconnecting = true;
                    CastRemotePlaybackClient2.this.setPlayerStateAndNotify(4);
                    CastRemotePlaybackClient2.this.mCloudQueueEventListener.notifyIntentionToReconnect(CastRemotePlaybackClient2.this.mRoute.getId(), CastRemotePlaybackClient2.this.mSessionId, CastRemotePlaybackClient2.this.mRoute.getName());
                } else {
                    Log.i("MusicCastRemote", "Session not initialized.  Will not attempt to reconnect");
                    CastRemotePlaybackClient2.this.mIsAutoReconnecting = false;
                }
                CastRemotePlaybackClient2 castRemotePlaybackClient2 = CastRemotePlaybackClient2.this;
                castRemotePlaybackClient2.sendMessageDelayed(castRemotePlaybackClient2.obtainMessage(11), 60000L);
                return;
            }
            Log.e("MusicCastRemote", "Null route reference when connection was suspended");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void createMessageCallbacks() {
            CastRemotePlaybackClient2.this.mRemoteMediaPlayer = new RemoteMediaPlayer();
            CastRemotePlaybackClient2.this.mRemoteMediaPlayer.setOnStatusUpdatedListener(new RemoteMediaPlayer.OnStatusUpdatedListener() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.ConnectionCallbacks.3
                @Override // com.google.android.gms.cast.RemoteMediaPlayer.OnStatusUpdatedListener
                public void onStatusUpdated() {
                    CastRemotePlaybackClient2.this.post(new Runnable() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.ConnectionCallbacks.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MediaStatus mediaStatus;
                            if (CastRemotePlaybackClient2.this.LOGV) {
                                Log.v("MusicCastRemote", "onStatusUpdated");
                            }
                            if (CastRemotePlaybackClient2.this.mIgnoreStatusUpdates) {
                                if (CastRemotePlaybackClient2.this.LOGV) {
                                    Log.v("MusicCastRemote", "Ignored status update");
                                }
                            } else if (CastRemotePlaybackClient2.this.mRemoteMediaPlayer != null && (mediaStatus = CastRemotePlaybackClient2.this.mRemoteMediaPlayer.getMediaStatus()) != null) {
                                ConnectionCallbacks.this.handleStatusUpdate(mediaStatus);
                            }
                        }
                    });
                }
            });
            GoogleApiClient googleApiClient = CastRemotePlaybackClient2.this.mApiClient;
            if (googleApiClient == null) {
                Log.e("MusicCastRemote", "Null API client in createMessageCallbacks.");
                return;
            }
            try {
                Cast.CastApi.setMessageReceivedCallbacks(googleApiClient, CastRemotePlaybackClient2.this.mRemoteMediaPlayer.getNamespace(), CastRemotePlaybackClient2.this.mRemoteMediaPlayer);
                Cast.CastApi.setMessageReceivedCallbacks(googleApiClient, CastRemotePlaybackClient2.this.mCustomMessageCallback.getNamespace(), CastRemotePlaybackClient2.this.mCustomMessageCallback);
            } catch (IOException e) {
                Log.e("MusicCastRemote", "Exception while creating media channel", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void handleStatusUpdate(MediaStatus mediaStatus) {
            Log.v("MusicCastRemote", "in handleStatusUpdate");
            JSONObject customData = mediaStatus.getCustomData();
            if (CastRemotePlaybackClient2.this.LOGV) {
                if (customData == null) {
                    Log.v("MusicCastRemote", "handleStatusUpdate: customData is null");
                } else {
                    Log.v("MusicCastRemote", String.format("handleStatusUpdate: mediaStatus.customData: %s", customData.toString()));
                }
            }
            int unused = CastRemotePlaybackClient2.this.mMediaStatus;
            CastRemotePlaybackClient2.this.mMediaStatus = mediaStatus.getPlayerState();
            int unused2 = CastRemotePlaybackClient2.this.mMediaStatus;
            if (customData != null) {
                try {
                    if (!customData.isNull("queueVersion")) {
                        CastRemotePlaybackClient2.this.mCloudQueueEventListener.onQueueVersionChanged(customData.getLong("queueVersion"));
                        CastRemotePlaybackClient2.this.mIsQueueSynced = true;
                    }
                } catch (JSONException e) {
                    Log.e("MusicCastRemote", "Could not parse JSON queue version data from the receiver", e);
                    CastRemotePlaybackClient2.this.logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.REMOTE_MEDIA_PLAYER_STATE_CHANGED, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.JSON_EXCEPTION);
                }
            }
            CastSenderEventInfoBuilder newCastSenderEventInfoBaseBuilder = CastRemotePlaybackClient2.this.newCastSenderEventInfoBaseBuilder(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.REMOTE_MEDIA_PLAYER_STATE_CHANGED);
            int playerState = mediaStatus.getPlayerState();
            long positionMillis = CastRemotePlaybackClient2.this.getPositionMillis();
            CastRemotePlaybackClient2.this.updatePosition(mediaStatus.getStreamPosition());
            CastRemotePlaybackClient2.this.mVolume = mediaStatus.getStreamVolume();
            if (playerState == 0) {
                if (CastRemotePlaybackClient2.this.LOGV) {
                    Log.v("MusicCastRemote", "PLAYER_STATE_UNKNOWN");
                }
                CastRemotePlaybackClient2.this.mIsQueueLoaded = false;
                newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.UNKNOWN_PLAYER_STATE);
            } else if (playerState == 1) {
                if (CastRemotePlaybackClient2.this.LOGV) {
                    Log.v("MusicCastRemote", "PLAYER_STATE_IDLE");
                }
                CastRemotePlaybackClient2.this.mPositionDeltaStopWatch.pause();
                int idleReason = mediaStatus.getIdleReason();
                if (idleReason == 0) {
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        Log.v("MusicCastRemote", "IDLE_REASON_NONE");
                    }
                    CastRemotePlaybackClient2.this.setPlayerStateAndNotify(0);
                    newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.IDLE_REASON_NONE);
                } else if (idleReason == 1) {
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        Log.v("MusicCastRemote", "IDLE_REASON_FINISHED");
                    }
                    CastRemotePlaybackClient2.this.mIsQueueLoaded = false;
                    CastRemotePlaybackClient2.this.mPositionDeltaStopWatch.pause();
                    CastRemotePlaybackClient2.this.setPlayerStateAndNotify(6);
                    newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.IDLE_REASON_FINISHED);
                } else if (idleReason == 2) {
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        Log.v("MusicCastRemote", "IDLE_REASON_CANCELED");
                    }
                    CastRemotePlaybackClient2.this.mIsQueueLoaded = false;
                    CastRemotePlaybackClient2.this.setPlayerStateAndNotify(0);
                    newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.IDLE_REASON_CANCELED);
                } else if (idleReason == 3) {
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        Log.v("MusicCastRemote", "IDLE_REASON_INTERRUPTED");
                    }
                    CastRemotePlaybackClient2.this.mIsQueueLoaded = false;
                    CastRemotePlaybackClient2.this.setPlayerStateAndNotify(0);
                    newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.IDLE_REASON_INTERRUPTED);
                } else if (idleReason == 4) {
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        Log.v("MusicCastRemote", "IDLE_REASON_ERROR");
                    }
                    boolean z = CastRemotePlaybackClient2.this.mIsQueueLoaded && !CastRemotePlaybackClient2.this.mIsResetting;
                    CastRemotePlaybackClient2.this.mIsQueueLoaded = false;
                    if (z) {
                        CastUtilsV2.PlaybackErrorInfo processIdleOnErrorStatusUpdate = CastRemotePlaybackClient2.this.processIdleOnErrorStatusUpdate(customData);
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            Log.v("MusicCastRemote", String.format("Playback error action: errorType: %d, action: %s", Integer.valueOf(processIdleOnErrorStatusUpdate.errorType), processIdleOnErrorStatusUpdate.action.name()));
                        }
                        int i = AnonymousClass14.$SwitchMap$com$google$android$music$cast$CastUtilsV2$PlaybackErrorHandlingAction[processIdleOnErrorStatusUpdate.action.ordinal()];
                        if (i == 1) {
                            CastRemotePlaybackClient2.this.setPlayerStateAndNotify(processIdleOnErrorStatusUpdate.errorType);
                        } else if (i == 2) {
                            CastRemotePlaybackClient2.this.setPlayerStateAndNotify(processIdleOnErrorStatusUpdate.errorType);
                        } else {
                            String valueOf = String.valueOf(processIdleOnErrorStatusUpdate.action.name());
                            Log.e("MusicCastRemote", valueOf.length() != 0 ? "Action not handled: ".concat(valueOf) : new String("Action not handled: "));
                        }
                    }
                    CastRemotePlaybackClient2.this.dumpState("IDLE_REASON_ERROR");
                    newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.IDLE_REASON_ERROR);
                } else {
                    Log.e("MusicCastRemote", String.format("Invalid MediaStatus idleReason %d", Integer.valueOf(playerState)));
                    CastRemotePlaybackClient2.this.mIsQueueLoaded = false;
                    newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.NEW_PLAYER_STATE);
                    newCastSenderEventInfoBaseBuilder.setNewPlayerStateValue(Integer.toString(playerState));
                }
            } else if (playerState == 2) {
                if (CastRemotePlaybackClient2.this.LOGV) {
                    Log.v("MusicCastRemote", "PLAYER_STATE_PLAYING");
                }
                CastRemotePlaybackClient2.this.mIsLoadingWithAutoPlayFalse = false;
                CastRemotePlaybackClient2.this.updateCurrentItemIdFromCustomData(customData, mediaStatus.getStreamPosition(), positionMillis);
                newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.PLAYING);
            } else if (playerState == 3) {
                if (CastRemotePlaybackClient2.this.LOGV) {
                    Log.v("MusicCastRemote", "PLAYER_STATE_PAUSED");
                }
                CastRemotePlaybackClient2.this.mIsLoadingWithAutoPlayFalse = false;
                CastRemotePlaybackClient2.this.updateCurrentItemIdFromCustomData(customData, mediaStatus.getStreamPosition(), positionMillis);
                newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.PAUSED);
            } else if (playerState == 4) {
                if (CastRemotePlaybackClient2.this.LOGV) {
                    Log.v("MusicCastRemote", "PLAYER_STATE_BUFFERING");
                }
                CastRemotePlaybackClient2.this.setPlayerStateAndNotify(5);
                newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.BUFFERING);
            } else {
                Log.e("MusicCastRemote", "Invalid MediaStatus playerState");
                CastRemotePlaybackClient2.this.mIsQueueLoaded = false;
                newCastSenderEventInfoBaseBuilder.setPlayerState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.NEW_PLAYER_STATE);
                newCastSenderEventInfoBaseBuilder.setNewPlayerStateValue(Integer.toString(playerState));
            }
            CastRemotePlaybackClient2.this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder.build());
            if (customData != null && customData.has("canSkip")) {
                try {
                    CastRemotePlaybackClient2.this.mCloudQueueEventListener.notifyCanSkip(customData.getBoolean("canSkip"));
                } catch (JSONException e2) {
                    Log.e("MusicCastRemote", "Received a canSkip field that is not a boolean", e2);
                    CastRemotePlaybackClient2.this.logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.REMOTE_MEDIA_PLAYER_STATE_CHANGED, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType.JSON_EXCEPTION);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2$14  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass14 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$cast$CastUtilsV2$PlaybackErrorHandlingAction;

        static {
            int[] iArr = new int[CastUtilsV2.PlaybackErrorHandlingAction.values().length];
            $SwitchMap$com$google$android$music$cast$CastUtilsV2$PlaybackErrorHandlingAction = iArr;
            try {
                iArr[CastUtilsV2.PlaybackErrorHandlingAction.REPORT_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$cast$CastUtilsV2$PlaybackErrorHandlingAction[CastUtilsV2.PlaybackErrorHandlingAction.REPORT_ERROR_AND_SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCurrentItemIdFromCustomData(JSONObject customData, long newStreamPosition, long oldStreamPosition) {
        if (customData != null && !customData.isNull("itemId")) {
            try {
                String string = customData.getString("itemId");
                if (this.mItemId != null && this.mItemId.equals(string)) {
                    long j = oldStreamPosition - newStreamPosition;
                    if (newStreamPosition < 4000 && j > 15000) {
                        setPlayerStateAndNotify(0);
                    }
                    handleProcessedTrackChange();
                }
                this.mItemId = string;
                this.mPlayQueueItem = this.mCloudQueueEventListener.onCloudQueueTrackChanged(string);
                setPlayerStateAndNotify(0);
                handleProcessedTrackChange();
            } catch (JSONException e) {
                Log.e("MusicCastRemote", "Could not parse JSON custom data from the receiver", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CustomMessageCallback implements Cast.MessageReceivedCallback {
        private CustomMessageCallback() {
        }

        public String getNamespace() {
            return "urn:x-cast:com.google.android.music.cloudqueue";
        }

        @Override // com.google.android.gms.cast.Cast.MessageReceivedCallback
        public void onMessageReceived(CastDevice castDevice, String namespace, final String message) {
            if (CastRemotePlaybackClient2.this.LOGV) {
                String valueOf = String.valueOf(message);
                Log.v("MusicCastRemote", valueOf.length() != 0 ? "Custom message received: ".concat(valueOf) : new String("Custom message received: "));
            }
            CastRemotePlaybackClient2.this.post(new Runnable() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.CustomMessageCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    CustomMessageCallback.this.handleCustomMessage(message);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void handleCustomMessage(String message) {
            boolean z;
            if (CastRemotePlaybackClient2.this.LOGV) {
                String valueOf = String.valueOf(message);
                Log.d("MusicCastRemote", valueOf.length() != 0 ? "handleCustomMessage: ".concat(valueOf) : new String("handleCustomMessage: "));
            }
            if (CastRemotePlaybackClient2.this.mRemoteMediaPlayer == null) {
                if (CastRemotePlaybackClient2.this.LOGV) {
                    String valueOf2 = String.valueOf(message);
                    Log.d("MusicCastRemote", valueOf2.length() != 0 ? "mRemoteMediaPlayer is null.  Ignoring custom message ".concat(valueOf2) : new String("mRemoteMediaPlayer is null.  Ignoring custom message "));
                    return;
                }
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(message);
                if (CastRemotePlaybackClient2.this.LOGV) {
                    String valueOf3 = String.valueOf(jSONObject);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf3).length() + 32);
                    sb.append("Received message from receiver: ");
                    sb.append(valueOf3);
                    Log.v("MusicCastRemote", sb.toString());
                }
                String string = jSONObject.getString(NotificationCompat.CATEGORY_EVENT);
                if (CastRemotePlaybackClient2.this.LOGV) {
                    String valueOf4 = String.valueOf(string);
                    Log.d("MusicCastRemote", valueOf4.length() != 0 ? "event in custom message: ".concat(valueOf4) : new String("event in custom message: "));
                }
                if ("sessionStatus".equals(string)) {
                    try {
                        int i = jSONObject.getInt("sessionState");
                        if (i != 0) {
                            z = false;
                        } else {
                            z = jSONObject.getBoolean("sessionCreated");
                        }
                        if (i == 0) {
                            if (!CastRemotePlaybackClient2.this.mIsSessionInitialized) {
                                CastRemotePlaybackClient2.this.mIsSessionInitialized = true;
                                if (z) {
                                    if (CastRemotePlaybackClient2.this.mShouldSetQueueBeforeSendingLoad) {
                                        if (CastRemotePlaybackClient2.this.mIsQueueSynced) {
                                            Log.d("MusicCastRemote", "joinSession and setQueue complete, checking for cached load");
                                            CastRemotePlaybackClient2.this.sendCachedLoadRequestIfReady();
                                        }
                                    } else {
                                        Log.d("MusicCastRemote", "setQueue processing in parallel, checking for cached load");
                                        CastRemotePlaybackClient2.this.sendCachedLoadRequestIfReady();
                                    }
                                } else {
                                    CastRemotePlaybackClient2.this.clearCachedLoadRequest();
                                }
                            }
                            if (z) {
                                CastRemotePlaybackClient2.this.post(new Runnable() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.CustomMessageCallback.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        CastRemotePlaybackClient2.this.syncQueueAndAttachToSession(true, false);
                                    }
                                });
                            } else {
                                CastRemotePlaybackClient2.this.post(new Runnable() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.CustomMessageCallback.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (CastRemotePlaybackClient2.this.mIsAutoReconnecting || !CastUtils.shouldShowMultisenderPrompt(CastRemotePlaybackClient2.this.mContext)) {
                                            CastRemotePlaybackClient2.this.syncQueueAndAttachToSession(false, false);
                                        } else {
                                            CastRemotePlaybackClient2.this.mCloudQueueEventListener.notifySameAccountPrompt(CastRemotePlaybackClient2.this.mCastDevice.getFriendlyName());
                                        }
                                    }
                                });
                            }
                        } else if (i == 1) {
                            if (CastRemotePlaybackClient2.this.LOGV) {
                                Log.v("MusicCastRemote", "SESSION_STATUS_EVICTED - Evicting sender");
                            }
                            CastRemotePlaybackClient2.this.verboseDumpState("SESSION_STATUS_EVICTED");
                            CastRemotePlaybackClient2.this.mCloudQueueEventListener.notifyClearReconnectStateAndClearRouteInfo();
                            CastRemotePlaybackClient2.this.notifyMediaRouteDisconnection();
                        } else if (i == 2) {
                            if (CastRemotePlaybackClient2.this.LOGV) {
                                Log.v("MusicCastRemote", "SESSION_STATUS_PENDING");
                            }
                            if (!CastUtils.shouldShowDifferentAccountPrompt(CastRemotePlaybackClient2.this.mContext)) {
                                CastRemotePlaybackClient2.this.onForceCreateSessionDecision(true);
                            } else {
                                CastRemotePlaybackClient2.this.mCloudQueueEventListener.notifyDifferentAccountPrompt(CastRemotePlaybackClient2.this.mCastDevice.getFriendlyName());
                            }
                        } else {
                            Log.e("MusicCastRemote", String.format("Unexpected sessionStatus state: %d", Integer.valueOf(i)));
                        }
                    } catch (JSONException e) {
                        Log.e("MusicCastRemote", "Could not parse sessionStatus JSON from receiver", e);
                    }
                } else if (!"Error".equals(string)) {
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        String valueOf5 = String.valueOf(string);
                        Log.v("MusicCastRemote", valueOf5.length() != 0 ? "Ignoring event: ".concat(valueOf5) : new String("Ignoring event: "));
                    }
                } else {
                    try {
                        int i2 = jSONObject.getInt("httpStatus");
                        StringBuilder sb2 = new StringBuilder(59);
                        sb2.append("Receiver encountered an error with HTTP status: ");
                        sb2.append(i2);
                        Log.e("MusicCastRemote", sb2.toString());
                        CastRemotePlaybackClient2.this.mIsQueueLoaded = false;
                        if (i2 == 401) {
                            CastRemotePlaybackClient2.this.setPlayerStateAndNotify(-309);
                        } else if (i2 == 404) {
                            if (CastRemotePlaybackClient2.this.LOGV) {
                                Log.v("MusicCastRemote", "Squelching error dialog on a cleared queue 404 error");
                            }
                            CastRemotePlaybackClient2.this.mPositionDeltaStopWatch.pause();
                            CastRemotePlaybackClient2.this.setPlayerStateAndNotify(4);
                        } else {
                            CastRemotePlaybackClient2.this.setPlayerStateAndNotify(-1);
                        }
                    } catch (JSONException e2) {
                    }
                    try {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("httpHeaders");
                        if (CastRemotePlaybackClient2.this.LOGV) {
                            String valueOf6 = String.valueOf(jSONObject2);
                            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf6).length() + 37);
                            sb3.append("HTTP response headers from receiver: ");
                            sb3.append(valueOf6);
                            Log.d("MusicCastRemote", sb3.toString());
                        }
                    } catch (JSONException e3) {
                    }
                    CastRemotePlaybackClient2.this.dumpState("Cloud Queue error");
                }
            } catch (JSONException e4) {
                Log.e("MusicCastRemote", "Could not parse JSON message from receiver", e4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCachedLoadRequestIfReady() {
        if (this.mCachedLoadRequest != null) {
            if (this.LOGV) {
                Log.d("MusicCastRemote", "Sending cached load");
            }
            handleLoadCloudQueue(this.mCachedLoadRequest.getPlayContext(), this.mCachedLoadRequest.getPlayOnCompletion(), this.mCachedLoadRequest.getProvideCastToken(), this.mCachedLoadRequest.getTrackUrl(), true);
            clearCachedLoadRequest();
        } else if (this.LOGV) {
            Log.d("MusicCastRemote", "Still processing load");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007d, code lost:
        r1 = r7.getString(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.music.cast.CastUtilsV2.PlaybackErrorInfo processIdleOnErrorStatusUpdate(org.json.JSONObject r7) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.processIdleOnErrorStatusUpdate(org.json.JSONObject):com.google.android.music.cast.CastUtilsV2$PlaybackErrorInfo");
    }

    /* loaded from: classes2.dex */
    private static class SeekRequest {
        private final String mItemId;
        private final long mPositionMillis;

        public SeekRequest(String itemId, long positionMillis) {
            this.mItemId = itemId;
            this.mPositionMillis = positionMillis;
        }

        public long getPositionMillis() {
            return this.mPositionMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePosition(long millis) {
        this.mKnownPositionMillis = millis;
        this.mPositionDeltaStopWatch.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tearDown() {
        synchronized (this.mIsTearDownInProgressLock) {
            if (this.mIsTearDownInProgress) {
                return;
            }
            this.mIsTearDownInProgress = true;
            post(new Runnable() { // from class: com.google.android.music.playback2.remote.cast.CastRemotePlaybackClient2.13
                @Override // java.lang.Runnable
                public void run() {
                    if (CastRemotePlaybackClient2.this.LOGV) {
                        Log.v("MusicCastRemote", "tearing down");
                    }
                    CastRemotePlaybackClient2.this.verboseDumpState("Before tearDown");
                    CastRemotePlaybackClient2.this.setPlayerStateAndNotify(0);
                    CastRemotePlaybackClient2.this.mListeners.clear();
                    GoogleApiClient googleApiClient = CastRemotePlaybackClient2.this.mApiClient;
                    if (googleApiClient != null) {
                        try {
                            if (CastRemotePlaybackClient2.this.mRemoteMediaPlayer != null) {
                                Cast.CastApi.removeMessageReceivedCallbacks(googleApiClient, CastRemotePlaybackClient2.this.mRemoteMediaPlayer.getNamespace());
                            }
                            CastRemotePlaybackClient2.this.mRemoteMediaPlayer = null;
                            if (CastRemotePlaybackClient2.this.mCustomMessageCallback != null) {
                                Cast.CastApi.removeMessageReceivedCallbacks(googleApiClient, CastRemotePlaybackClient2.this.mCustomMessageCallback.getNamespace());
                            }
                            CastRemotePlaybackClient2.this.mCustomMessageCallback = null;
                        } catch (IOException e) {
                            Log.e("MusicCastRemote", "Could not tear down message received callbacks", e);
                        }
                        try {
                            if (CastRemotePlaybackClient2.this.LOGV) {
                                Log.v("MusicCastRemote", "Unregistering connection callbacks");
                            }
                            googleApiClient.unregisterConnectionCallbacks(CastRemotePlaybackClient2.this.mConnectionCallbacks);
                            googleApiClient.unregisterConnectionFailedListener(CastRemotePlaybackClient2.this.mConnectionFailedListener);
                            googleApiClient.disconnect();
                        } catch (IllegalStateException e2) {
                            Log.e("MusicCastRemote", "API client is already disconnected.", e2);
                        }
                    }
                    CastRemotePlaybackClient2.this.quitSafely();
                    CastRemotePlaybackClient2.this.mSessionId = null;
                    CastRemotePlaybackClient2.this.mApiClient = null;
                    CastRemotePlaybackClient2.this.mIsQueueLoaded = false;
                    CastRemotePlaybackClient2.this.mIsQueueSynced = false;
                    CastRemotePlaybackClient2.this.mIsSessionInitialized = false;
                    CastRemotePlaybackClient2.this.mIgnoreStatusUpdates = true;
                    CastRemotePlaybackClient2.this.mPendingLeaveSession = false;
                    CastRemotePlaybackClient2.this.mIsAutoReconnecting = false;
                    CastRemotePlaybackClient2.this.mInitializationRetriesLeft = 20;
                    CastRemotePlaybackClient2.this.mMediaStatus = 0;
                    CastRemotePlaybackClient2.this.mCloudQueueEventListener.onSessionCompleted(CastRemotePlaybackClient2.this.getPositionMillis(), CastRemotePlaybackClient2.this.mIsPlayingWoodstockStation);
                    CastRemotePlaybackClient2.this.notifyMediaRouteDisconnection();
                    CastRemotePlaybackClient2.this.verboseDumpState("After tearDown");
                }
            });
        }
    }

    private boolean readyForLoad() {
        GoogleApiClient googleApiClient = this.mApiClient;
        return (googleApiClient == null || !googleApiClient.isConnected() || this.mRemoteMediaPlayer == null) ? false : true;
    }

    private boolean readyForPlaybackCommands() {
        GoogleApiClient googleApiClient = this.mApiClient;
        return googleApiClient != null && googleApiClient.isConnected() && this.mRemoteMediaPlayer != null && this.mIsQueueLoaded;
    }

    private String getFreshCastToken() {
        if (TextUtils.isEmpty(this.mSessionId)) {
            Log.e("MusicCastRemote", "Failed to create cast token due to missing session ID");
            return null;
        }
        this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_GET_CAST_TOKEN, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
        String freshCastToken = this.mCastTokenClient.getFreshCastToken("chromecast", CastUtils.getCloudQueueChromecastDeviceId(this.mContext), true);
        this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.CAST_SENDER_GET_CAST_TOKEN, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.AFTER);
        return freshCastToken;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGenericPlaybackErrorAndNotify() {
        setPlayerStateAndNotify(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediaRouteDisconnection() {
        this.mCloudQueueEventListener.notifyMediaRouteDisconnected(this.mRoute.getId());
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void dump(PrintWriter writer) {
        writer.println("MusicCastRemote:");
        writer.println(stateToString("dump"));
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public PlayQueueItem getCurrentPlayQueueItem() {
        return this.mPlayQueueItem;
    }

    private String stateToString(String context) {
        StringBuilder sb = new StringBuilder(String.valueOf(context).concat(": ["));
        GoogleApiClient googleApiClient = this.mApiClient;
        if (googleApiClient == null) {
            sb.append("GoogleApiClient: null, ");
        } else {
            sb.append(String.format("GoogleApiClient: isConnected %b isConnecting %b, ", Boolean.valueOf(googleApiClient.isConnected()), Boolean.valueOf(googleApiClient.isConnecting())));
        }
        sb.append(String.format("RemoteMediaPlayer: %s, ", this.mRemoteMediaPlayer));
        sb.append(String.format("MediaRoute: %s, ", this.mRoute));
        sb.append(String.format("appContext: %s, ", this.mAppContext));
        sb.append(String.format("sessionID: %s, ", this.mSessionId));
        sb.append(String.format("isQueueLoaded: %b, ", Boolean.valueOf(this.mIsQueueLoaded)));
        sb.append(String.format("isQueueSynced: %b, ", Boolean.valueOf(this.mIsQueueSynced)));
        sb.append(String.format("isSessionInitialized: %b, ", Boolean.valueOf(this.mIsSessionInitialized)));
        sb.append(String.format("ignoreStatusUpdates: %b, ", Boolean.valueOf(this.mIgnoreStatusUpdates)));
        sb.append(String.format("pendingLeaveSession: %b, ", Boolean.valueOf(this.mPendingLeaveSession)));
        synchronized (this.mIsTearDownInProgressLock) {
            sb.append(String.format("IsTearDownInProgress: %b, ", Boolean.valueOf(this.mIsTearDownInProgress)));
        }
        sb.append(String.format("isAutoReconnecting: %b, ", Boolean.valueOf(this.mIsAutoReconnecting)));
        sb.append(String.format("isPlayingFreeRadio: %b, ", Boolean.valueOf(this.mIsPlayingWoodstockStation)));
        sb.append(String.format("mediaStatus: %d, ", Integer.valueOf(this.mMediaStatus)));
        sb.append(String.format("playerState: %d, ", Integer.valueOf(this.mPlayerState)));
        sb.append(String.format("knownPositionMillis: %d, ", Long.valueOf(this.mKnownPositionMillis)));
        sb.append(String.format("stopWatch: %d, ", Long.valueOf(this.mPositionDeltaStopWatch.getTime())));
        sb.append(String.format("volume: %f, ", Double.valueOf(this.mVolume)));
        sb.append(String.format("itemId: %s, ", this.mItemId));
        sb.append(String.format("initializationRetriesLeft: %d, ", Integer.valueOf(this.mInitializationRetriesLeft)));
        sb.append(String.format("CastDevice: %s, ", this.mCastDevice));
        sb.append(String.format("route: %s, ", this.mRoute));
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dumpState(String context) {
        Log.e("MusicCastRemote", stateToString(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void verboseDumpState(String context) {
        if (this.LOGV) {
            Log.v("MusicCastRemote", stateToString(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CastSenderEventInfoBuilder newCastSenderEventInfoBaseBuilder(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType) {
        return new CastSenderEventInfoBuilder().setEventType(eventType).setReceiverType(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType.CHROMECAST).setRouteInfo(getRouteInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState eventState) {
        this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder(eventType).setEventState(eventState).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logCastApiResult(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType, Status status) {
        logCastApiResultWithTrackInfo(eventType, status, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logCastApiResultWithTrackInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType, Status status, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo) {
        this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder(eventType).setEventState(status.isSuccess() ? PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SUCCEEDED : PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.FAILED).setCastApiStatus(getCastApiStatus(status)).setTrackInfo(trackInfo).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logCastSenderLocalError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType localErrorType) {
        this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder(eventType).setEventState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.LOCAL_ERROR).setLocalErrorType(localErrorType).build());
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo getRouteInfo() {
        PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo.Builder newBuilder = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo.newBuilder();
        MediaRouter.RouteInfo routeInfo = this.mRoute;
        if (routeInfo != null) {
            newBuilder.setRouteName(routeInfo.getName()).setRouteId(this.mRoute.getId());
        }
        newBuilder.setAppContext(this.mAppContext).setAppId(this.mAppId);
        String str = this.mSessionId;
        if (str != null) {
            newBuilder.setSessionId(str);
        }
        return newBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo getTrackInfo(String itemId) {
        return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo.newBuilder().setItemId(itemId).build();
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status getCastApiStatus(Status status) {
        PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder code = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.newBuilder().setCode(status.getStatusCode());
        String statusMessage = status.getStatusMessage();
        if (statusMessage != null) {
            code.setMessage(statusMessage);
        }
        return code.build();
    }

    @Override // com.google.android.music.cast.LongPauseHandler.Callback
    public void onLongPause() {
        if (this.LOGV) {
            Log.v("MusicCastRemote", "Handling long pause timer");
        }
        this.mIsQueueLoaded = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCachedLoadRequest() {
        this.mCachedLoadRequest = null;
        this.mDesiredStateAfterLoad = CloudQueueConstants.DesiredStateAfterLoad.NONE;
    }

    private void logv(String message) {
        if (this.LOGV) {
            Log.v("MusicCastRemote", message);
        }
    }
}
