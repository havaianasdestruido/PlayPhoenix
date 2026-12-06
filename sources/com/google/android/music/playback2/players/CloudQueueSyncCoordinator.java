package com.google.android.music.playback2.players;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import com.google.android.music.cloudclient.CloudQueueManager;
import com.google.android.music.log.Log;
import com.google.android.music.mix.WoodstockManager;
import com.google.android.music.playback2.CastAutoReconnectManager;
import com.google.android.music.playback2.MusicPlaybackService;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.mediarouter.MediaRouterClient;
import com.google.android.music.playback2.remote.RemotePlaybackClient2;
import com.google.android.music.store.CloudQueuePlayQueue;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class CloudQueueSyncCoordinator extends LoggableHandler implements MusicPlaybackService.Listener, CloudQueueEventListener {
    private final boolean LOGV;
    private boolean ignoreRefreshCloudQueueOnReceiver;
    private boolean mAreSkipsAvailable;
    private CastAutoReconnectManager mCastAutoReconnectManager;
    private CloudQueueManager mCloudQueueManager;
    private CloudQueuePlayQueue mCloudQueuePlayQueue;
    private Context mContext;
    private long mLastRefreshTimestampMillis;
    private long mLastSyncedCloudQueueVersion;
    private Listener mListener;
    private MediaRouterClient mMediaRouterClient;
    private PlaybackServiceState mPlaybackServiceState;
    private RemotePlaybackClient2 mRemotePlaybackClient;
    private WoodstockManager mWoodstockManager;

    /* loaded from: classes2.dex */
    public interface Listener {
        void onSkipAvailabilityChanged(boolean areSkipsAvailable);
    }

    public CloudQueueSyncCoordinator(Context context, WoodstockManager woodstockManager, PlaybackServiceState playbackServiceState, MediaRouterClient mediaRouterClient, CastAutoReconnectManager castAutoReconnectManager, CloudQueueManager cloudQueueManager, Listener listener) {
        super("CloudQueueSyncCoordinator");
        this.LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CAST_REMOTE);
        this.mLastSyncedCloudQueueVersion = 0L;
        this.ignoreRefreshCloudQueueOnReceiver = true;
        this.mAreSkipsAvailable = true;
        this.mContext = context;
        this.mWoodstockManager = woodstockManager;
        this.mPlaybackServiceState = playbackServiceState;
        this.mMediaRouterClient = mediaRouterClient;
        this.mCastAutoReconnectManager = castAutoReconnectManager;
        this.mCloudQueueManager = cloudQueueManager;
        this.mListener = listener;
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void notifyMediaRouteDisconnected(String routeId) {
        RemotePlaybackClient2 remotePlaybackClient2 = this.mRemotePlaybackClient;
        if (remotePlaybackClient2 != null) {
            remotePlaybackClient2.leaveSession();
            this.mRemotePlaybackClient = null;
        }
        this.mMediaRouterClient.unSelectCurrentRoute(routeId);
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void notifyIntentionToReconnect(String routeId, String sessionId, String routeName) {
        this.mCastAutoReconnectManager.startReconnectScan(routeId, routeName);
        this.mCastAutoReconnectManager.saveRouteInfoToPreferences(routeId, sessionId, routeName);
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void notifyClearReconnectStateAndClearRouteInfo() {
        this.mCastAutoReconnectManager.stopReconnectScan();
        this.mCastAutoReconnectManager.clearRouteInfoFromPreferences();
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void notifySameAccountPrompt(String routeFriendlyName) {
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void notifyDifferentAccountPrompt(String routeFriendlyName) {
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void notifyCanSkip(boolean areSkipsAvailable) {
        StringBuilder sb = new StringBuilder(20);
        sb.append("notifyCanSkip: ");
        sb.append(areSkipsAvailable);
        logv(sb.toString());
        if (this.mPlaybackServiceState.isWoodstockMode() && this.mAreSkipsAvailable != areSkipsAvailable) {
            this.mAreSkipsAvailable = areSkipsAvailable;
            Listener listener = this.mListener;
            if (listener != null) {
                listener.onSkipAvailabilityChanged(areSkipsAvailable);
            }
        }
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void onSessionCompleted(long remotePlaybackPositionMillis, final boolean wasWoodstockMode) {
        this.ignoreRefreshCloudQueueOnReceiver = true;
        post(new Runnable() { // from class: com.google.android.music.playback2.players.CloudQueueSyncCoordinator.1
            @Override // java.lang.Runnable
            public void run() {
                MusicUtils.assertNotMainThread();
                if (wasWoodstockMode) {
                    CloudQueueManager.getWoodstockContinuationInfoSynchronously(CloudQueueSyncCoordinator.this.mContext, CloudQueueSyncCoordinator.this.mWoodstockManager);
                }
            }
        });
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void onVolumeChanged(int newVolume) {
        this.mMediaRouterClient.setRouteVolume(newVolume);
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void onQueueVersionChanged(long newVersion) {
        logv(String.format("Notified of version change. Last synced version: %d, receiver version: %d", Long.valueOf(this.mLastSyncedCloudQueueVersion), Long.valueOf(newVersion)));
        if (this.mLastSyncedCloudQueueVersion == -1) {
            this.mLastSyncedCloudQueueVersion = this.mCloudQueuePlayQueue.getCurrentQueueVersion();
        }
        long j = this.mLastSyncedCloudQueueVersion;
        if (j < newVersion) {
            this.mLastSyncedCloudQueueVersion = newVersion;
            if (j == -1) {
                this.mCloudQueueManager.getQueue();
            } else {
                this.mCloudQueueManager.syncQueue();
            }
        }
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public PlayQueueItem onCloudQueueTrackChanged(String itemId) {
        String valueOf = String.valueOf(itemId);
        logv(valueOf.length() != 0 ? "onCloudQueueTrackChanged - itemId : ".concat(valueOf) : new String("onCloudQueueTrackChanged - itemId : "));
        MusicUtils.assertNotMainThread();
        CloudQueuePlayQueue cloudQueuePlayQueue = this.mCloudQueuePlayQueue;
        if (cloudQueuePlayQueue == null) {
            logv("onCloudQueueTrackChanged : playQueue is null");
            return null;
        }
        if (cloudQueuePlayQueue.getPositionInCloudQueueForItemId(itemId) == -1) {
            logv(String.format("Couldn't find itemId %s in local db, syncing to see if we are out of date", itemId));
            this.mCloudQueueManager.syncQueueSynchronously();
            if (cloudQueuePlayQueue.getPositionInCloudQueueForItemId(itemId) == -1) {
                logw(String.format("Couldn't find itemId %s after syncing, getting full cloud queue", itemId));
                this.mCloudQueueManager.getQueueSynchronously();
            }
        }
        int positionInCloudQueueForItemId = cloudQueuePlayQueue.getPositionInCloudQueueForItemId(itemId);
        if (positionInCloudQueueForItemId == -1) {
            Log.e("CloudQueueSyncCoordinator", String.format("Couldn't find itemId %s after syncing, giving up", itemId));
            return null;
        }
        logv(String.format("Found itemId %s at position %d after syncing", itemId, Integer.valueOf(positionInCloudQueueForItemId)));
        cloudQueuePlayQueue.setCurrentPosition(positionInCloudQueueForItemId);
        return cloudQueuePlayQueue.getPlayQueueItem(positionInCloudQueueForItemId);
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void onFirstSenderConnected(String routeId, String sessionId, String routeName) {
        boolean z;
        logv("onFirstSenderConnected");
        MusicUtils.assertNotMainThread();
        CloudQueuePlayQueue cloudQueuePlayQueue = this.mCloudQueuePlayQueue;
        if (cloudQueuePlayQueue == null) {
            logv("playQueue is null while setting cloud queue");
            return;
        }
        PlayQueueItem playQueueItem = cloudQueuePlayQueue.getPlayQueueItem(cloudQueuePlayQueue.getCurrentPosition());
        if (playQueueItem == null) {
            z = false;
        } else {
            if (!playQueueItem.getId().isPodcastDomain()) {
                cloudQueuePlayQueue.setCloudQueueRepeatMode(this.mPlaybackServiceState.getRepeatMode());
                cloudQueuePlayQueue.setCloudQueueShuffleMode(this.mPlaybackServiceState.getShuffleMode());
            }
            z = playQueueItem.getId().isWoodstockDomain();
        }
        if (z) {
            CloudQueueManager.setWoodstockQueueSynchronously(this.mContext, this.mWoodstockManager);
        } else {
            CloudQueueManager.setQueueSynchronously(this.mContext);
        }
        this.mCastAutoReconnectManager.saveRouteInfoToPreferences(routeId, sessionId, routeName);
        this.ignoreRefreshCloudQueueOnReceiver = false;
    }

    @Override // com.google.android.music.playback2.players.CloudQueueEventListener
    public void onAdditionalSenderConnected(String itemId, String routeId, String sessionId, String routeName) {
        this.mCastAutoReconnectManager.saveRouteInfoToPreferences(routeId, sessionId, routeName);
        this.ignoreRefreshCloudQueueOnReceiver = false;
    }

    public void setCloudQueuePlayQueue(CloudQueuePlayQueue cloudQueuePlayQueue) {
        this.mCloudQueuePlayQueue = cloudQueuePlayQueue;
        this.mLastSyncedCloudQueueVersion = -1L;
    }

    public void removeCloudQueuePlayQueue() {
        this.mCloudQueuePlayQueue = null;
    }

    public void setRemotePlaybackClient2(RemotePlaybackClient2 remotePlaybackClient) {
        this.mRemotePlaybackClient = remotePlaybackClient;
    }

    public void removeRemotePlaybackClient2() {
        this.mRemotePlaybackClient = null;
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onQueueChanged(final PlaybackServiceState state) {
        post(new Runnable() { // from class: com.google.android.music.playback2.players.CloudQueueSyncCoordinator.2
            @Override // java.lang.Runnable
            public void run() {
                CloudQueuePlayQueue cloudQueuePlayQueue = CloudQueueSyncCoordinator.this.mCloudQueuePlayQueue;
                if (cloudQueuePlayQueue == null) {
                    CloudQueueSyncCoordinator.this.logv("onQueueChanged : playQueue is null");
                    return;
                }
                long currentQueueVersion = cloudQueuePlayQueue.getCurrentQueueVersion();
                if (currentQueueVersion > CloudQueueSyncCoordinator.this.mLastSyncedCloudQueueVersion) {
                    if (state.getQueueLength() > 0) {
                        CloudQueueSyncCoordinator.this.refreshCloudQueueOnReceiver(false);
                    } else {
                        CloudQueueSyncCoordinator.this.onQueueCleared();
                    }
                    CloudQueueSyncCoordinator.this.mLastSyncedCloudQueueVersion = currentQueueVersion;
                }
            }
        });
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onRepeatModeChanged(final int newMode) {
        post(new Runnable() { // from class: com.google.android.music.playback2.players.CloudQueueSyncCoordinator.3
            @Override // java.lang.Runnable
            public void run() {
                CloudQueuePlayQueue cloudQueuePlayQueue = CloudQueueSyncCoordinator.this.mCloudQueuePlayQueue;
                if (cloudQueuePlayQueue == null) {
                    CloudQueueSyncCoordinator.this.logv("onRepeatModeChanged : playQueue is null");
                    return;
                }
                cloudQueuePlayQueue.setCloudQueueRepeatMode(newMode);
                CloudQueueManager.setPlaySettingsSynchronously(CloudQueueSyncCoordinator.this.mContext);
                CloudQueueSyncCoordinator.this.refreshCloudQueueOnReceiver(false);
            }
        });
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onShuffleModeChanged(int newMode, int queuePosition, long playerPosition) {
        refreshCloudQueueOnReceiver(false);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        if (msg.what == 1) {
            handleRefreshCloudQueueOnReceiver();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCloudQueueOnReceiver(boolean forceRefresh) {
        long currentTimeMillis = System.currentTimeMillis();
        if (forceRefresh || currentTimeMillis - this.mLastRefreshTimestampMillis > 1000) {
            this.mLastRefreshTimestampMillis = currentTimeMillis;
            sendMessage(obtainMessage(1));
            return;
        }
        sendMessageDelayed(obtainMessage(1), 1000L);
    }

    private void handleRefreshCloudQueueOnReceiver() {
        RemotePlaybackClient2 remotePlaybackClient2 = this.mRemotePlaybackClient;
        if (remotePlaybackClient2 != null && !this.ignoreRefreshCloudQueueOnReceiver) {
            remotePlaybackClient2.refreshCloudQueue();
            this.mLastRefreshTimestampMillis = System.currentTimeMillis();
            removeMessages(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onQueueCleared() {
        RemotePlaybackClient2 remotePlaybackClient2 = this.mRemotePlaybackClient;
        if (remotePlaybackClient2 != null && !this.ignoreRefreshCloudQueueOnReceiver) {
            remotePlaybackClient2.onQueueCleared();
        }
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onPlayStateChanged(PlaybackServiceState state) {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onTrackChanged(PlaybackServiceState state) {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onSkipsDisabled() {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onSkipsEnabled() {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onAudioSessionIdChanged(int newSession) {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onArtLoaded(PlaybackServiceState state, Bitmap bitmap) {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onCastNotificationStateChange(PlaybackServiceState state) {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onRatingChanged(final PlaybackServiceState state) {
    }

    public void onDestroy() {
        quitSafely();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logv(String logMessage) {
        if (this.LOGV) {
            Log.v("CloudQueueSyncCoordinator", logMessage);
        }
    }

    private void logw(String logMessage) {
        if (this.LOGV) {
            Log.w("CloudQueueSyncCoordinator", logMessage);
        }
    }
}
