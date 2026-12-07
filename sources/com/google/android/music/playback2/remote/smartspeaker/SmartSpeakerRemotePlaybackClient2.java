package com.google.android.music.playback2.remote.smartspeaker;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.music.Factory;
import com.google.android.music.cast.CastSenderEventInfoBuilder;
import com.google.android.music.cast.CastTokenClient;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.cast.CastUtilsV2;
import com.google.android.music.cast.LoadCloudQueueRequestV2;
import com.google.android.music.cast.LongPauseHandler;
import com.google.android.music.cast.remotemedia.CloudQueueConstants;
import com.google.android.music.cloudclient.CloudQueueManager;
import com.google.android.music.dial.CommandFactory;
import com.google.android.music.dial.DialDevice;
import com.google.android.music.dial.DialDeviceFactory;
import com.google.android.music.dial.DialMediaRouteProvider;
import com.google.android.music.dial.MalformedDialCommandException;
import com.google.android.music.dial.RemoteDeviceInfo;
import com.google.android.music.dial.model.GenericDialCommand;
import com.google.android.music.dial.model.GenericDialEvent;
import com.google.android.music.dial.model.GetGroupVolumeCommandJson;
import com.google.android.music.dial.model.GetPlaybackStatusCommandJson;
import com.google.android.music.dial.model.GroupCoordinatorChangedEventJson;
import com.google.android.music.dial.model.LeaveSessionCommandJson;
import com.google.android.music.dial.model.LoadCloudQueueCommandJson;
import com.google.android.music.dial.model.PauseCommandJson;
import com.google.android.music.dial.model.PlayCommandJson;
import com.google.android.music.dial.model.RefreshCloudQueueCommandJson;
import com.google.android.music.dial.model.SeekCommandJson;
import com.google.android.music.dial.model.SetGroupVolumeCommandJson;
import com.google.android.music.dial.model.TrackMetadataJson;
import com.google.android.music.download.ContentIdentifier;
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
import com.google.common.collect.Maps;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* loaded from: classes2.dex */
public class SmartSpeakerRemotePlaybackClient2 extends LoggableHandler implements LongPauseHandler.Callback, DialDevice.Listener, RemotePlaybackClient2 {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DIAL_MRP_PLAYBACK);
    private boolean mAllowRequestToIgnoreVolumeCommands;
    private final String mAppContext;
    private LoadCloudQueueRequestV2 mCachedLoadRequest;
    private final CastTokenClient mCastTokenClient;
    private final CastUtilsV2 mCastUtils;
    private final CloudQueueEventListener mCloudQueueEventListener;
    private final Context mContext;
    private final Future mDatabaseTableCopyFuture;
    private CloudQueueConstants.DesiredStateAfterLoad mDesiredStateAfterLoad;
    private DialDevice mDevice;
    private final MusicEventLogger mEventLogger;
    private String mGroupId;
    private boolean mHasNotifiedIntentionToReconnect;
    private final boolean mIsAutoReconnecting;
    private boolean mIsIgnoringPlaybackEvents;
    private boolean mIsIgnoringTrackChanges;
    private boolean mIsLeaveSessionInProgress;
    private boolean mIsPlayingWoodstockStation;
    private volatile boolean mIsQueueLoaded;
    private volatile boolean mIsQueueSynced;
    private boolean mIsSessionInitialized;
    private volatile boolean mIsTearDownInProgress;
    private String mItemId;
    private long mKnownPositionMillis;
    private GenericDialEvent mLastIgnoredPlaybackEvent;
    private long mLastVolumeChangeFromReceiverTimestampMillis;
    private long mLastVolumeChangeFromSenderTimestampMillis;
    private List<PlayerListener> mListeners;
    private final LocalBroadcastManager mLocalBroadcastManager;
    private final LongPauseHandler mLongPauseHandler;
    private boolean mMuted;
    private PlayQueueItem mPlayQueueItem;
    private PlaybackState mPlaybackState;
    private int mPlayerState;
    private final StopWatch mPositionDeltaStopWatch;
    private float mPreviousVolume;
    private RemoteDeviceInfo mRemoteDeviceInfo;
    private final Runnable mRequestPlaybackStatus;
    private final Runnable mRequestSpeakerVolume;
    private final MediaRouter.RouteInfo mRoute;
    private boolean mSuppressFirstVolumeChangeWhenMuted;
    private float mVolume;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum PlaybackState {
        IDLE("PLAYBACK_STATE_IDLE"),
        BUFFERING("PLAYBACK_STATE_BUFFERING"),
        PAUSED("PLAYBACK_STATE_PAUSED"),
        PLAYING("PLAYBACK_STATE_PLAYING"),
        ERROR_PLAYBACK_FAILED("ERROR_PLAYBACK_FAILED"),
        ERROR_CLOUD_QUEUE_SERVER("ERROR_CLOUD_QUEUE_SERVER"),
        ERROR_COMMAND_FAILED("ERROR_COMMAND_FAILED"),
        ERROR_PLAYBACK_NO_CONTENT("ERROR_PLAYBACK_NO_CONTENT");
        
        private final String value;

        PlaybackState(String v) {
            this.value = v;
        }

        public static PlaybackState fromString(String v) {
            PlaybackState[] values;
            for (PlaybackState playbackState : values()) {
                if (playbackState.value.equals(v)) {
                    return playbackState;
                }
            }
            String valueOf = String.valueOf(v);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid value ".concat(valueOf) : new String("Invalid value "));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum GroupStatus {
        MOVED("GROUP_STATUS_MOVED"),
        UPDATED("GROUP_STATUS_UPDATED"),
        GONE("GROUP_STATUS_GONE");
        
        private final String value;

        GroupStatus(String v) {
            this.value = v;
        }

        public static GroupStatus fromString(String v) {
            GroupStatus[] values;
            for (GroupStatus groupStatus : values()) {
                if (groupStatus.value.equals(v)) {
                    return groupStatus;
                }
            }
            String valueOf = String.valueOf(v);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid value ".concat(valueOf) : new String("Invalid value "));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum EventReason {
        CLOUD_QUEUE_SERVICE("ERROR_CLOUD_QUEUE_SERVICE_ERROR"),
        ACCESS_DENIED("ERROR_ACCESS_DENIED");
        
        private final String value;

        EventReason(String v) {
            this.value = v;
        }

        public static EventReason fromString(String v) {
            EventReason[] values;
            for (EventReason eventReason : values()) {
                if (eventReason.value.equals(v)) {
                    return eventReason;
                }
            }
            String valueOf = String.valueOf(v);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid value ".concat(valueOf) : new String("Invalid value "));
        }
    }

    public SmartSpeakerRemotePlaybackClient2(Context context, MediaRouter.RouteInfo route, String appContext, CastTokenClient castTokenClient, CloudQueueEventListener cloudQueueEventListener, long currentTrackProgressMillis, boolean isAutoReconnecting) {
        super("DialRemotePlaybackClient");
        this.mKnownPositionMillis = 0L;
        this.mPositionDeltaStopWatch = new StopWatch();
        this.mIsQueueLoaded = false;
        this.mIsQueueSynced = false;
        this.mIsSessionInitialized = false;
        this.mIsTearDownInProgress = false;
        this.mIsLeaveSessionInProgress = false;
        this.mSuppressFirstVolumeChangeWhenMuted = false;
        this.mContext = context;
        this.mRoute = route;
        this.mAppContext = appContext;
        this.mCastTokenClient = castTokenClient;
        this.mCloudQueueEventListener = cloudQueueEventListener;
        this.mAllowRequestToIgnoreVolumeCommands = true;
        this.mIsIgnoringTrackChanges = false;
        this.mIsIgnoringPlaybackEvents = true;
        this.mKnownPositionMillis = currentTrackProgressMillis;
        this.mLocalBroadcastManager = LocalBroadcastManager.getInstance(context);
        this.mEventLogger = Factory.getMusicEventLogger(this.mContext);
        this.mHasNotifiedIntentionToReconnect = false;
        this.mIsAutoReconnecting = isAutoReconnecting;
        this.mLongPauseHandler = new LongPauseHandler(this.mContext, this, this);
        this.mCachedLoadRequest = null;
        this.mDesiredStateAfterLoad = CloudQueueConstants.DesiredStateAfterLoad.NONE;
        this.mListeners = new ArrayList();
        this.mIsPlayingWoodstockStation = false;
        this.mCastUtils = new CastUtilsV2();
        Bundle extras = this.mRoute.getExtras();
        if (extras != null) {
            RemoteDeviceInfo remoteDeviceInfo = (RemoteDeviceInfo) extras.getParcelable("com.google.android.music.dial.RemoteDevice");
            this.mRemoteDeviceInfo = remoteDeviceInfo;
            this.mGroupId = remoteDeviceInfo.getGroupId();
        }
        this.mRequestSpeakerVolume = new Runnable() { // from class: com.google.android.music.playback2.remote.smartspeaker.SmartSpeakerRemotePlaybackClient2.1
            @Override // java.lang.Runnable
            public void run() {
                if (SmartSpeakerRemotePlaybackClient2.LOGV) {
                    Log.v("SmartSpeakerRemotePlaybackClient2", "Requesting speaker volume");
                }
                SmartSpeakerRemotePlaybackClient2.this.getGroupVolume();
            }
        };
        this.mRequestPlaybackStatus = new Runnable() { // from class: com.google.android.music.playback2.remote.smartspeaker.SmartSpeakerRemotePlaybackClient2.2
            @Override // java.lang.Runnable
            public void run() {
                if (SmartSpeakerRemotePlaybackClient2.LOGV) {
                    Log.v("SmartSpeakerRemotePlaybackClient2", "Requesting playback status");
                }
                SmartSpeakerRemotePlaybackClient2.this.mIsIgnoringTrackChanges = false;
                SmartSpeakerRemotePlaybackClient2.this.getPlaybackStatus();
            }
        };
        this.mDatabaseTableCopyFuture = CloudQueueManager.copyLocalQueueToCloudQueue(this.mContext);
    }

    public synchronized boolean init() {
        if (this.mRemoteDeviceInfo == null) {
            Log.e("SmartSpeakerRemotePlaybackClient2", "Invalid RemoteDeviceInfo");
            return false;
        } else if (TextUtils.isEmpty(this.mGroupId)) {
            Log.e("SmartSpeakerRemotePlaybackClient2", "Invalid groupID.");
            return false;
        } else if (TextUtils.isEmpty(this.mAppContext)) {
            Log.e("SmartSpeakerRemotePlaybackClient2", "Invalid appContext.");
            return false;
        } else {
            Log.i("SmartSpeakerRemotePlaybackClient2", String.format("DialRemotePlaybackClient routeId:%s remoteDeviceInfo:%s", this.mRoute.getId(), this.mRemoteDeviceInfo));
            this.mLocalBroadcastManager.sendBroadcast(DialMediaRouteProvider.Intents.createMarkRouteAsConnectingIntent(this.mRoute.getId()));
            DialDevice fromRoute = DialDeviceFactory.fromRoute(this.mContext, this.mRoute, new CommandFactory(this.mGroupId, this.mAppContext));
            this.mDevice = fromRoute;
            fromRoute.addListener(this);
            this.mDevice.setup(false);
            return true;
        }
    }

    @Override // com.google.android.music.dial.DialDevice.Listener
    public void onMessageReceived(final String routeId, final GenericDialEvent event) {
        post(new Runnable() { // from class: com.google.android.music.playback2.remote.smartspeaker.SmartSpeakerRemotePlaybackClient2.3
            @Override // java.lang.Runnable
            public void run() {
                SmartSpeakerRemotePlaybackClient2.this.handleEvent(routeId, event);
            }
        });
    }

    @Override // com.google.android.music.dial.DialDevice.Listener
    public void onError(String routeId, DialDevice.Listener.Error error) {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", String.format("onError.  Error event %s: %s", routeId, error.name()));
        }
        int i = AnonymousClass7.$SwitchMap$com$google$android$music$dial$DialDevice$Listener$Error[error.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            Log.e("SmartSpeakerRemotePlaybackClient2", String.format("Error: %s.  Invalidating current route - %s.  Tearing down session.", error.toString(), routeId));
            markRouteAsReconnectable(routeId);
            quit();
            tearDownSession();
        }
    }

    private void markRouteAsReconnectable(String routeId) {
        if (this.mHasNotifiedIntentionToReconnect) {
            return;
        }
        if (!this.mIsAutoReconnecting && !this.mIsSessionInitialized) {
            Log.e("SmartSpeakerRemotePlaybackClient2", "Not trying to reconnect to an uninitialized session for the first time");
        } else if (TextUtils.isEmpty(routeId)) {
            Log.e("SmartSpeakerRemotePlaybackClient2", "Not trying to reconnect to a null route id");
        } else {
            String sessionId = this.mDevice.getSessionId();
            if (TextUtils.isEmpty(sessionId)) {
                sessionId = "dummy-session-id";
            }
            Log.d("SmartSpeakerRemotePlaybackClient2", String.format("Marking current route - %s as re-connectable", routeId));
            MediaRouter.RouteInfo routeInfo = this.mRoute;
            String name = routeInfo == null ? "" : routeInfo.getName();
            setPlayerStateAndNotify(4);
            this.mCloudQueueEventListener.notifyIntentionToReconnect(routeId, sessionId, name);
            this.mLocalBroadcastManager.sendBroadcast(DialMediaRouteProvider.Intents.createMarkRouteAsOfflineIntent(routeId));
            this.mLocalBroadcastManager.sendBroadcast(DialMediaRouteProvider.Intents.createStartReconnectScan(routeId));
            this.mHasNotifiedIntentionToReconnect = true;
        }
    }

    @Override // com.google.android.music.dial.DialDevice.Listener
    public void onClearPendingMessages() {
        removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.music.dial.DialDevice.Listener
    public void onSessionInProgress() {
        this.mCloudQueueEventListener.notifyDifferentAccountPrompt(this.mRemoteDeviceInfo.getFriendlyName());
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void dump(PrintWriter writer) {
        writer.println("SmartSpeakerRemotePlaybackClient2:");
        String valueOf = String.valueOf(this.mAppContext);
        writer.println(valueOf.length() != 0 ? "mAppContext=".concat(valueOf) : new String("mAppContext="));
        boolean z = this.mIsAutoReconnecting;
        StringBuilder sb = new StringBuilder(25);
        sb.append("mIsAutoReconnecting=");
        sb.append(z);
        writer.println(sb.toString());
        String valueOf2 = String.valueOf(this.mRoute);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 7);
        sb2.append("mRoute=");
        sb2.append(valueOf2);
        writer.println(sb2.toString());
        int i = this.mPlayerState;
        StringBuilder sb3 = new StringBuilder(24);
        sb3.append("mPlayerState=");
        sb3.append(i);
        writer.println(sb3.toString());
        boolean z2 = this.mIsPlayingWoodstockStation;
        StringBuilder sb4 = new StringBuilder(32);
        sb4.append("mIsPlayingWoodstockStation=");
        sb4.append(z2);
        writer.println(sb4.toString());
        String valueOf3 = String.valueOf(this.mRemoteDeviceInfo);
        StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf3).length() + 18);
        sb5.append("mRemoteDeviceInfo=");
        sb5.append(valueOf3);
        writer.println(sb5.toString());
        String valueOf4 = String.valueOf(this.mGroupId);
        writer.println(valueOf4.length() != 0 ? "mGroupId=".concat(valueOf4) : new String("mGroupId="));
        float f = this.mVolume;
        StringBuilder sb6 = new StringBuilder(23);
        sb6.append("mVolume=");
        sb6.append(f);
        writer.println(sb6.toString());
        String valueOf5 = String.valueOf(this.mItemId);
        writer.println(valueOf5.length() != 0 ? "mItemId=".concat(valueOf5) : new String("mItemId="));
        boolean z3 = this.mIsQueueLoaded;
        StringBuilder sb7 = new StringBuilder(20);
        sb7.append("mIsQueueLoaded=");
        sb7.append(z3);
        writer.println(sb7.toString());
        boolean z4 = this.mIsQueueSynced;
        StringBuilder sb8 = new StringBuilder(20);
        sb8.append("mIsQueueSynced=");
        sb8.append(z4);
        writer.println(sb8.toString());
        boolean z5 = this.mIsSessionInitialized;
        StringBuilder sb9 = new StringBuilder(27);
        sb9.append("mIsSessionInitialized=");
        sb9.append(z5);
        writer.println(sb9.toString());
        boolean z6 = this.mIsTearDownInProgress;
        StringBuilder sb10 = new StringBuilder(27);
        sb10.append("mIsTearDownInProgress=");
        sb10.append(z6);
        writer.println(sb10.toString());
        boolean z7 = this.mIsIgnoringTrackChanges;
        StringBuilder sb11 = new StringBuilder(29);
        sb11.append("mIsIgnoringTrackChanges=");
        sb11.append(z7);
        writer.println(sb11.toString());
        boolean z8 = this.mIsIgnoringPlaybackEvents;
        StringBuilder sb12 = new StringBuilder(31);
        sb12.append("mIsIgnoringPlaybackEvents=");
        sb12.append(z8);
        writer.println(sb12.toString());
        String valueOf6 = String.valueOf(this.mDesiredStateAfterLoad);
        StringBuilder sb13 = new StringBuilder(String.valueOf(valueOf6).length() + 23);
        sb13.append("mDesiredStateAfterLoad=");
        sb13.append(valueOf6);
        writer.println(sb13.toString());
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public PlayQueueItem getCurrentPlayQueueItem() {
        return this.mPlayQueueItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleEvent(final String routeId, final GenericDialEvent event) {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "handleEvent");
        }
        if (event.mGroupCoordinatorChangedEventJson != null) {
            onGroupCoordinatorChangedEvent(event);
        } else if (event.mGroupVolumeEventJson != null) {
            onGroupVolumeEvent(event);
        } else if (event.mPlaybackStatusEventJson != null) {
            onPlaybackStatusEvent(event);
        } else if (event.mSessionStatusEventJson != null) {
            onSessionStatusEvent(event);
        } else if (event.mSubscribeResponseJson != null) {
            onSubscribeResponse(event);
        } else if (event.mSuccessResponseJson != null) {
            onSuccessResponse(event);
        } else if (event.mPlaybackErrorEventJson != null) {
            onPlaybackErrorEvent(event);
        } else if (event.mSessionErrorEventJson != null) {
            onSessionErrorEvent(event);
        } else if (event.mPlayModesStatusEventJson != null) {
            onPlayModesStatusEvent(event);
        }
    }

    private void onGroupCoordinatorChangedEvent(GenericDialEvent event) {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "onGroupCoordinatorChangedEvent");
        }
        GroupCoordinatorChangedEventJson groupCoordinatorChangedEventJson = event.mGroupCoordinatorChangedEventJson;
        String str = groupCoordinatorChangedEventJson.mGroupId;
        if (this.mGroupId.equals(str)) {
            CastSenderEventInfoBuilder newCastSenderEventInfoBaseBuilder = this.mDevice.newCastSenderEventInfoBaseBuilder(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.SMART_SPEAKER_GROUP_STATE_CHANGED);
            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.Builder newBuilder = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.newBuilder();
            try {
                int i = AnonymousClass7.$SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$GroupStatus[GroupStatus.fromString(groupCoordinatorChangedEventJson.mGroupStatus).ordinal()];
                if (i == 1) {
                    if (LOGV) {
                        Log.d("SmartSpeakerRemotePlaybackClient2", String.format("Group coordinator moved for %s. ", str));
                    }
                    this.mRemoteDeviceInfo = this.mDevice.update(groupCoordinatorChangedEventJson.mGroupId, groupCoordinatorChangedEventJson.mGroupName, groupCoordinatorChangedEventJson.mWebsocketUrl);
                    newBuilder.setCode(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.GROUP_STATUS_MOVED);
                } else if (i == 2) {
                    if (LOGV) {
                        Log.d("SmartSpeakerRemotePlaybackClient2", String.format("Group coordinator updated for %s", str));
                    }
                    newBuilder.setCode(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.GROUP_STATUS_UPDATED);
                } else if (i == 3) {
                    if (LOGV) {
                        Log.d("SmartSpeakerRemotePlaybackClient2", String.format("Group coordinator gone for %s.  Tearing down session", str));
                    }
                    newBuilder.setCode(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.GROUP_STATUS_GONE);
                    tearDownSession();
                } else {
                    newBuilder.setCode(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.UNRECOGNIZED_SMART_SPEAKER_STATUS);
                    newCastSenderEventInfoBaseBuilder.setUnrecognizedSmartSpeakerStatusCode(groupCoordinatorChangedEventJson.mGroupStatus);
                }
                this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder.setSmartSpeakerStatus(newBuilder.build()).build());
            } catch (IllegalArgumentException e) {
                newBuilder.setCode(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.UNRECOGNIZED_SMART_SPEAKER_STATUS);
                newCastSenderEventInfoBaseBuilder.setUnrecognizedSmartSpeakerStatusCode(groupCoordinatorChangedEventJson.mGroupStatus);
                this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder.setSmartSpeakerStatus(newBuilder.build()).build());
                Log.e("SmartSpeakerRemotePlaybackClient2", String.format("Got invalid group status in GroupCoordinatorChangedEvent - %s", groupCoordinatorChangedEventJson.mGroupStatus));
            }
        }
    }

    private void onGroupVolumeEvent(final GenericDialEvent event) {
        this.mPreviousVolume = this.mVolume;
        this.mVolume = event.mGroupVolumeEventJson.mVolume;
        this.mMuted = event.mGroupVolumeEventJson.mMuted;
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", String.format("onGroupVolumeEvent. previous volume: %f, volume: %f, muted: %b", Float.valueOf(this.mPreviousVolume), Float.valueOf(this.mVolume), Boolean.valueOf(this.mMuted)));
        }
        if (this.mMuted && this.mAllowRequestToIgnoreVolumeCommands) {
            this.mSuppressFirstVolumeChangeWhenMuted = true;
        }
        if (System.currentTimeMillis() - this.mLastVolumeChangeFromSenderTimestampMillis < 500) {
            if (LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", "Not updating MRP volume, currently being controlled from sender");
                return;
            }
            return;
        }
        if (this.mAllowRequestToIgnoreVolumeCommands) {
            startIgnoringVolumeCommandsThenRequestVolume();
        }
        this.mAllowRequestToIgnoreVolumeCommands = true;
        if (!"setVolume".equals(event.mHeader.mResponse) && !"setRelativeVolume".equals(event.mHeader.mResponse)) {
            this.mCloudQueueEventListener.onVolumeChanged(this.mMuted ? 0 : (int) this.mVolume);
        }
    }

    private void onPlaybackStatusEvent(GenericDialEvent event) {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "onPlaybackStatusEvent");
        }
        logPlayerStateChangeEvent(event.mPlaybackStatusEventJson.mPlaybackState, null);
        if (this.mIsIgnoringPlaybackEvents) {
            this.mLastIgnoredPlaybackEvent = event;
            return;
        }
        try {
            PlaybackState fromString = PlaybackState.fromString(event.mPlaybackStatusEventJson.mPlaybackState);
            this.mPlaybackState = fromString;
            if (LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", String.format("Playback state: %s", fromString.name()));
            }
            try {
                this.mCloudQueueEventListener.onQueueVersionChanged(Long.parseLong(event.mPlaybackStatusEventJson.mQueueVersion));
                this.mIsQueueSynced = true;
            } catch (NumberFormatException e) {
                String valueOf = String.valueOf(event.mPlaybackStatusEventJson.mQueueVersion);
                Log.e("SmartSpeakerRemotePlaybackClient2", valueOf.length() != 0 ? "Couldn't parse queue version from receiver into a long, so not syncing queue. Reported version from receiver is ".concat(valueOf) : new String("Couldn't parse queue version from receiver into a long, so not syncing queue. Reported version from receiver is "));
            }
            String str = this.mItemId;
            long positionMillis = getPositionMillis();
            if (!this.mIsIgnoringTrackChanges) {
                this.mItemId = event.mPlaybackStatusEventJson.mItemId;
                this.mKnownPositionMillis = event.mPlaybackStatusEventJson.mPositionMillis;
                this.mPositionDeltaStopWatch.reset();
            } else if (LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", "Ignoring reported item id due to recent skipping by this sender");
            }
            int i = AnonymousClass7.$SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[this.mPlaybackState.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                this.mIsQueueLoaded = true;
            }
            if (!TextUtils.isEmpty(this.mItemId) && this.mIsQueueLoaded) {
                if (LOGV) {
                    String valueOf2 = String.valueOf(this.mItemId);
                    Log.v("SmartSpeakerRemotePlaybackClient2", valueOf2.length() != 0 ? "Item changed to ".concat(valueOf2) : new String("Item changed to "));
                }
                if (!this.mIsIgnoringTrackChanges) {
                    if (!this.mItemId.equals(str)) {
                        this.mPlayQueueItem = this.mCloudQueueEventListener.onCloudQueueTrackChanged(this.mItemId);
                        setPlayerStateAndNotify(0);
                    } else {
                        long j = event.mPlaybackStatusEventJson.mPositionMillis;
                        long j2 = positionMillis - j;
                        if (j < 4000 && j2 > 15000) {
                            setPlayerStateAndNotify(0);
                        }
                    }
                } else {
                    logv("Not issuing a track change event, will request playbackStatus later");
                }
            }
            int i2 = AnonymousClass7.$SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[this.mPlaybackState.ordinal()];
            if (i2 == 1) {
                this.mPositionDeltaStopWatch.pause();
                setPlayerStateAndNotify(5);
                this.mLongPauseHandler.stop();
            } else if (i2 == 2) {
                this.mPositionDeltaStopWatch.start();
                setPlayerStateAndNotify(3);
                this.mLongPauseHandler.stop();
            } else if (i2 == 3) {
                this.mPositionDeltaStopWatch.pause();
                setPlayerStateAndNotify(4);
                this.mLongPauseHandler.start();
            } else if (i2 == 4) {
                this.mPositionDeltaStopWatch.pause();
                this.mLongPauseHandler.stop();
                setPlayerStateAndNotify(0);
            } else {
                this.mLongPauseHandler.stop();
                if (LOGV) {
                    String valueOf3 = String.valueOf(this.mPlaybackState);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf3).length() + 17);
                    sb.append("In unknown state ");
                    sb.append(valueOf3);
                    Log.v("SmartSpeakerRemotePlaybackClient2", sb.toString());
                }
            }
        } catch (IllegalArgumentException e2) {
            String valueOf4 = String.valueOf(event.mPlaybackStatusEventJson.mPlaybackState);
            Log.e("SmartSpeakerRemotePlaybackClient2", valueOf4.length() != 0 ? "Got invalid playback state ".concat(valueOf4) : new String("Got invalid playback state "));
        }
    }

    private void onSessionStatusEvent(GenericDialEvent event) {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "onSessionStatusEvent");
        }
        String str = event.mSessionStatusEventJson.mSessionId;
        if (TextUtils.isEmpty(str)) {
            Log.e("SmartSpeakerRemotePlaybackClient2", "Invalid sessionId in onSessionStatusEvent.");
        }
        if (event.mSessionStatusEventJson.mSessionState.equals(DialDevice.SessionState.CONNECTED.getValue())) {
            boolean z = this.mIsSessionInitialized;
            this.mIsSessionInitialized = true;
            if (event.mSessionStatusEventJson.mSessionCreated) {
                handleNewSession();
            } else if (z) {
                if (LOGV) {
                    Log.v("SmartSpeakerRemotePlaybackClient2", "Not uploading the user's cloud queue. This is a socket reconnect.");
                    return;
                }
                return;
            } else {
                GenericDialEvent genericDialEvent = this.mLastIgnoredPlaybackEvent;
                if (genericDialEvent != null && genericDialEvent.mPlaybackStatusEventJson != null) {
                    try {
                        if (PlaybackState.fromString(this.mLastIgnoredPlaybackEvent.mPlaybackStatusEventJson.mPlaybackState) == PlaybackState.IDLE) {
                            if (LOGV) {
                                Log.v("SmartSpeakerRemotePlaybackClient2", "Receiver isn't currently playing anything, so treating this as a new session.");
                            }
                            handleNewSession();
                            return;
                        }
                    } catch (IllegalArgumentException e) {
                        Log.e("SmartSpeakerRemotePlaybackClient2", "Unknown last ignored playback event.");
                    }
                }
                handleExistingSession(false);
            }
        }
        if (LOGV) {
            String valueOf = String.valueOf(str);
            Log.d("SmartSpeakerRemotePlaybackClient2", valueOf.length() != 0 ? "New session started : ".concat(valueOf) : new String("New session started : "));
        }
    }

    private void handleNewSession() {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "handleNewSession");
        }
        this.mLocalBroadcastManager.sendBroadcast(DialMediaRouteProvider.Intents.createMarkRouteAsConnectedIntent(this.mRoute.getId()));
        this.mIsQueueLoaded = false;
        post(new Runnable() { // from class: com.google.android.music.playback2.remote.smartspeaker.SmartSpeakerRemotePlaybackClient2.4
            @Override // java.lang.Runnable
            public void run() {
                if (SmartSpeakerRemotePlaybackClient2.LOGV) {
                    Log.v("SmartSpeakerRemotePlaybackClient2", "Setting cloud queue");
                }
                SmartSpeakerRemotePlaybackClient2.this.mCloudQueueEventListener.onFirstSenderConnected(SmartSpeakerRemotePlaybackClient2.this.mRoute.getId(), SmartSpeakerRemotePlaybackClient2.this.mDevice.getSessionId(), SmartSpeakerRemotePlaybackClient2.this.mRoute.getName());
                SmartSpeakerRemotePlaybackClient2.this.mIsQueueSynced = true;
            }
        });
        if (this.mCachedLoadRequest != null) {
            if (LOGV) {
                Log.d("SmartSpeakerRemotePlaybackClient2", "Sending cached load");
            }
            loadCloudQueueImpl(this.mCachedLoadRequest.getPlayContext(), this.mCachedLoadRequest.getPlayOnCompletion(), this.mCachedLoadRequest.getTrackUrl(), true);
            clearCachedLoadRequest();
        } else if (LOGV) {
            Log.d("SmartSpeakerRemotePlaybackClient2", "Still processing load");
        }
    }

    private void handleExistingSession(boolean userPrompted) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("handleExistingSession: userPrompted=");
            sb.append(userPrompted);
            Log.v("SmartSpeakerRemotePlaybackClient2", sb.toString());
        }
        this.mLocalBroadcastManager.sendBroadcast(DialMediaRouteProvider.Intents.createMarkRouteAsConnectedIntent(this.mRoute.getId()));
        if (!userPrompted && CastUtils.shouldShowMultisenderPrompt(this.mContext)) {
            Log.d("SmartSpeakerRemotePlaybackClient2", "Showing multi-sender prompt");
            this.mCloudQueueEventListener.notifySameAccountPrompt(this.mRemoteDeviceInfo.getFriendlyName());
            return;
        }
        this.mIsQueueLoaded = true;
        post(new Runnable() { // from class: com.google.android.music.playback2.remote.smartspeaker.SmartSpeakerRemotePlaybackClient2.5
            @Override // java.lang.Runnable
            public void run() {
                SmartSpeakerRemotePlaybackClient2.this.mCloudQueueEventListener.onAdditionalSenderConnected(SmartSpeakerRemotePlaybackClient2.this.mItemId, SmartSpeakerRemotePlaybackClient2.this.mRoute.getId(), SmartSpeakerRemotePlaybackClient2.this.mDevice.getSessionId(), SmartSpeakerRemotePlaybackClient2.this.mRoute.getName());
            }
        });
        if (this.mCachedLoadRequest != null) {
            clearCachedLoadRequest();
        }
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "Done ignoring playback events, re-issuing the last event that was ignored");
        }
        this.mIsIgnoringPlaybackEvents = false;
        if (this.mLastIgnoredPlaybackEvent != null) {
            onMessageReceived(this.mRoute.getId(), this.mLastIgnoredPlaybackEvent);
            this.mLastIgnoredPlaybackEvent = null;
        }
    }

    private void onSubscribeResponse(GenericDialEvent event) {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "onSubscribeResponse");
        }
    }

    private void onSuccessResponse(GenericDialEvent event) {
        if (LOGV) {
            String valueOf = String.valueOf(event.mHeader.mResponse);
            Log.v("SmartSpeakerRemotePlaybackClient2", valueOf.length() != 0 ? "onSuccessResponse: ".concat(valueOf) : new String("onSuccessResponse: "));
        }
        if ("leaveSession".equals(event.mHeader.mResponse)) {
            if (LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", "Got success response for LEAVE_SESSION");
            }
        } else if ("loadCloudQueue".equals(event.mHeader.mResponse)) {
            if (LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", "Done ignoring playback events");
            }
            this.mIsQueueLoaded = true;
            this.mIsIgnoringPlaybackEvents = false;
            this.mLastIgnoredPlaybackEvent = null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType getCastSenderLogEventType(String commandConstant) {
        char c;
        switch (commandConstant.hashCode()) {
            case -1175773217:
                if (commandConstant.equals("leaveSession")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1156793065:
                if (commandConstant.equals("refreshCloudQueue")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -555353588:
                if (commandConstant.equals("joinSession")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3443508:
                if (commandConstant.equals("play")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3526264:
                if (commandConstant.equals("seek")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 106440182:
                if (commandConstant.equals("pause")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 188989069:
                if (commandConstant.equals("skipToItem")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 670514716:
                if (commandConstant.equals("setVolume")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 726277474:
                if (commandConstant.equals("loadCloudQueue")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.JOIN_RECEIVER_SESSION;
            case 1:
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.LOAD_QUEUE;
            case 2:
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.REFRESH_QUEUE;
            case 3:
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PLAY;
            case 4:
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PAUSE;
            case 5:
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.SEEK;
            case 6:
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.VOLUME_CHANGE;
            case 7:
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.LEAVE_RECEIVER_SESSION;
            case '\b':
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.SKIP_TO_ITEM;
            default:
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.UNKNOWN_EVENT_TYPE;
        }
    }

    private void onPlaybackErrorEvent(GenericDialEvent event) {
        EventReason eventReason;
        CastUtilsV2.PlaybackErrorHandlingAction playbackErrorHandlingAction;
        int i;
        String str;
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "onPlaybackErrorEvent");
        }
        String str2 = event.mPlaybackErrorEventJson.mErrorCode;
        String str3 = event.mPlaybackErrorEventJson.mReason;
        String str4 = event.mHeader.mResponse;
        try {
            PlaybackState fromString = PlaybackState.fromString(str2);
            try {
                eventReason = EventReason.fromString(str3);
            } catch (IllegalArgumentException e) {
                if (LOGV) {
                    Log.v("SmartSpeakerRemotePlaybackClient2", String.format("Got invalid error reason in PlaybackErrorEvent - %s", str3));
                }
                eventReason = null;
            }
            if (LOGV) {
                Log.e("SmartSpeakerRemotePlaybackClient2", String.format("Playback errorCode: %s, errorReason: %s", str2, str3));
            }
            if (PlaybackState.ERROR_PLAYBACK_FAILED.equals(fromString)) {
                int i2 = event.mPlaybackErrorEventJson.mHttpStatus;
                StringBuilder sb = new StringBuilder(59);
                sb.append("Receiver encountered an error with HTTP status: ");
                sb.append(i2);
                Log.e("SmartSpeakerRemotePlaybackClient2", sb.toString());
                PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder code = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.newBuilder().setCode(i2);
                if (EventReason.CLOUD_QUEUE_SERVICE.equals(eventReason)) {
                    if (i2 == 404 && LOGV) {
                        Log.v("SmartSpeakerRemotePlaybackClient2", "Squelching error dialog on a cleared queue 404 error");
                    }
                    code.setMessage(eventReason.toString());
                } else if (EventReason.ACCESS_DENIED.equals(eventReason) && i2 == 403) {
                    Map<String, String> map = event.mPlaybackErrorEventJson.mHttpHeaders;
                    CastUtilsV2.PlaybackErrorHandlingAction playbackErrorHandlingAction2 = CastUtilsV2.PlaybackErrorHandlingAction.REPORT_ERROR;
                    if (map == null) {
                        playbackErrorHandlingAction = playbackErrorHandlingAction2;
                        i = -1;
                    } else {
                        Iterator<String> it = map.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                str = null;
                                break;
                            }
                            String next = it.next();
                            if (next.equalsIgnoreCase("X-Rejected-Reason")) {
                                str = map.get(next);
                                break;
                            }
                        }
                        if (TextUtils.isEmpty(str)) {
                            Log.e("SmartSpeakerRemotePlaybackClient2", "Error - No rejected reason in headers");
                            playbackErrorHandlingAction = playbackErrorHandlingAction2;
                            i = -1;
                        } else {
                            if (LOGV) {
                                String valueOf = String.valueOf(str);
                                Log.v("SmartSpeakerRemotePlaybackClient2", valueOf.length() != 0 ? "Rejected reason - ".concat(valueOf) : new String("Rejected reason - "));
                            }
                            CastUtilsV2.PlaybackErrorInfo playbackErrorInfo = this.mCastUtils.getPlaybackErrorInfo(str);
                            i = playbackErrorInfo.errorType;
                            playbackErrorHandlingAction = playbackErrorInfo.action;
                            if (LOGV) {
                                Log.v("SmartSpeakerRemotePlaybackClient2", String.format("Playback error action: errorType: %d, action: %s", Integer.valueOf(i), playbackErrorHandlingAction.name()));
                            }
                        }
                        if (str != null) {
                            code.setMessage(str);
                        }
                    }
                    int i3 = AnonymousClass7.$SwitchMap$com$google$android$music$cast$CastUtilsV2$PlaybackErrorHandlingAction[playbackErrorHandlingAction.ordinal()];
                    if (i3 == 1) {
                        setPlayerStateAndNotify(i);
                    } else if (i3 == 2) {
                        setPlayerStateAndNotify(i);
                    } else {
                        String valueOf2 = String.valueOf(playbackErrorHandlingAction.name());
                        Log.e("SmartSpeakerRemotePlaybackClient2", valueOf2.length() != 0 ? "Action not handled: ".concat(valueOf2) : new String("Action not handled: "));
                    }
                }
                logPlayerStateChangeEvent(event.mPlaybackErrorEventJson.mErrorCode, code.build());
            } else if (PlaybackState.ERROR_COMMAND_FAILED.equals(fromString) && !"loadCloudQueue".equals(str4) && !"skipToItem".equals(str4) && !"play".equals(str4)) {
                if (LOGV) {
                    String valueOf3 = String.valueOf(str4);
                    Log.v("SmartSpeakerRemotePlaybackClient2", valueOf3.length() != 0 ? "Squelching error dialog on a failed command: ".concat(valueOf3) : new String("Squelching error dialog on a failed command: "));
                }
            } else if (PlaybackState.ERROR_PLAYBACK_NO_CONTENT.equals(fromString)) {
                if (LOGV) {
                    Log.v("SmartSpeakerRemotePlaybackClient2", "Squelching error dialog on empty queue");
                }
            } else {
                setPlayerStateAndNotify(-1);
            }
            int i4 = AnonymousClass7.$SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[fromString.ordinal()];
            if (i4 == 5) {
                this.mIsQueueLoaded = false;
                this.mPositionDeltaStopWatch.pause();
                setPlayerStateAndNotify(-1);
            } else if (i4 == 6) {
                this.mIsQueueLoaded = false;
                this.mPositionDeltaStopWatch.pause();
                setPlayerStateAndNotify(-1);
            }
            if (PlaybackState.ERROR_COMMAND_FAILED.equals(fromString)) {
                this.mDevice.logCastSenderEventInfoWithStatus(getCastSenderLogEventType(str4), PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.FAILED, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.newBuilder().setMessage(str3).build());
            }
        } catch (IllegalArgumentException e2) {
            Log.e("SmartSpeakerRemotePlaybackClient2", String.format("Got invalid error code in PlaybackErrorEvent - %s", str2));
            setPlayerStateAndNotify(-1);
            logPlayerStateChangeEvent(event.mPlaybackErrorEventJson.mErrorCode, null);
        }
    }

    private void logPlayerStateChangeEvent(String playbackStateValue, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status) {
        PlaybackState playbackState;
        PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState playerState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.UNKNOWN_PLAYER_STATE;
        try {
            playbackState = PlaybackState.fromString(playbackStateValue);
        } catch (IllegalArgumentException e) {
            playerState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.NEW_PLAYER_STATE;
            playbackState = null;
        }
        if (playbackState != null) {
            switch (AnonymousClass7.$SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[playbackState.ordinal()]) {
                case 1:
                    playerState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.BUFFERING;
                    break;
                case 2:
                    playerState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.PLAYING;
                    break;
                case 3:
                    playerState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.PAUSED;
                    break;
                case 4:
                    playerState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.IDLE_REASON_NONE;
                    break;
                case 5:
                case 6:
                    playerState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.IDLE_REASON_ERROR;
                    break;
                case 7:
                    playerState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.IDLE_REASON_FINISHED;
                    break;
                case 8:
                    return;
                default:
                    playerState = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.NEW_PLAYER_STATE;
                    break;
            }
        }
        CastSenderEventInfoBuilder newCastSenderEventInfoBaseBuilder = this.mDevice.newCastSenderEventInfoBaseBuilder(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.REMOTE_MEDIA_PLAYER_STATE_CHANGED);
        if (playerState == PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState.NEW_PLAYER_STATE) {
            newCastSenderEventInfoBaseBuilder.setNewPlayerStateValue(playbackStateValue);
        }
        this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder.setPlayerState(playerState).setPlaybackError(status).build());
    }

    private void onSessionErrorEvent(GenericDialEvent event) {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "onSessionErrorEvent");
        }
        String str = event.mSessionErrorEventJson.mErrorCode;
        try {
            DialDevice.SessionState fromString = DialDevice.SessionState.fromString(str);
            if (LOGV) {
                String valueOf = String.valueOf(str);
                Log.v("SmartSpeakerRemotePlaybackClient2", valueOf.length() != 0 ? "Session error: ".concat(valueOf) : new String("Session error: "));
            }
            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.Builder newBuilder = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.newBuilder();
            int i = AnonymousClass7.$SwitchMap$com$google$android$music$dial$DialDevice$SessionState[fromString.ordinal()];
            if (i == 1) {
                if (LOGV) {
                    Log.v("SmartSpeakerRemotePlaybackClient2", String.format("Leaving session %s because of eviction.", this.mDevice.getSessionId()));
                }
                this.mCloudQueueEventListener.notifyClearReconnectStateAndClearRouteInfo();
                tearDownSession();
                newBuilder.setCode(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.ERROR_SESSION_EVICTED);
                this.mDevice.logSessionTearDown(newBuilder.build());
            } else if (i == 2) {
                tearDownSession();
                newBuilder.setCode(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.ERROR_SESSION_JOIN_FAILED);
                this.mDevice.logSessionTearDown(newBuilder.build());
            } else if (i == 3 && LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", "Ignoring event for a moved session.");
            }
        } catch (IllegalArgumentException e) {
            Log.e("SmartSpeakerRemotePlaybackClient2", String.format("Got invalid error code in SessionErrorEvent - %s", str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.playback2.remote.smartspeaker.SmartSpeakerRemotePlaybackClient2$7  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$cast$CastUtilsV2$PlaybackErrorHandlingAction;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$dial$DialDevice$Listener$Error;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$dial$DialDevice$SessionState;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$GroupStatus;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState;

        static {
            int[] iArr = new int[DialDevice.SessionState.values().length];
            $SwitchMap$com$google$android$music$dial$DialDevice$SessionState = iArr;
            try {
                iArr[DialDevice.SessionState.ERROR_EVICTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$dial$DialDevice$SessionState[DialDevice.SessionState.ERROR_JOIN_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$dial$DialDevice$SessionState[DialDevice.SessionState.ERROR_MOVED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            int[] iArr2 = new int[CastUtilsV2.PlaybackErrorHandlingAction.values().length];
            $SwitchMap$com$google$android$music$cast$CastUtilsV2$PlaybackErrorHandlingAction = iArr2;
            try {
                iArr2[CastUtilsV2.PlaybackErrorHandlingAction.REPORT_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$cast$CastUtilsV2$PlaybackErrorHandlingAction[CastUtilsV2.PlaybackErrorHandlingAction.REPORT_ERROR_AND_SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            int[] iArr3 = new int[PlaybackState.values().length];
            $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState = iArr3;
            try {
                iArr3[PlaybackState.BUFFERING.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[PlaybackState.PLAYING.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[PlaybackState.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[PlaybackState.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[PlaybackState.ERROR_PLAYBACK_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[PlaybackState.ERROR_CLOUD_QUEUE_SERVER.ordinal()] = 6;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[PlaybackState.ERROR_PLAYBACK_NO_CONTENT.ordinal()] = 7;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$PlaybackState[PlaybackState.ERROR_COMMAND_FAILED.ordinal()] = 8;
            } catch (NoSuchFieldError e13) {
            }
            int[] iArr4 = new int[GroupStatus.values().length];
            $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$GroupStatus = iArr4;
            try {
                iArr4[GroupStatus.MOVED.ordinal()] = 1;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$GroupStatus[GroupStatus.UPDATED.ordinal()] = 2;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$remote$smartspeaker$SmartSpeakerRemotePlaybackClient2$GroupStatus[GroupStatus.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError e16) {
            }
            int[] iArr5 = new int[DialDevice.Listener.Error.values().length];
            $SwitchMap$com$google$android$music$dial$DialDevice$Listener$Error = iArr5;
            try {
                iArr5[DialDevice.Listener.Error.SOCKET_RECONNECT.ordinal()] = 1;
            } catch (NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$android$music$dial$DialDevice$Listener$Error[DialDevice.Listener.Error.SOCKET_DISCONNECT.ordinal()] = 2;
            } catch (NoSuchFieldError e18) {
            }
            try {
                $SwitchMap$com$google$android$music$dial$DialDevice$Listener$Error[DialDevice.Listener.Error.JOIN_OR_CREATE_SESSION.ordinal()] = 3;
            } catch (NoSuchFieldError e19) {
            }
        }
    }

    private void onPlayModesStatusEvent(GenericDialEvent event) {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "onPlayModesStatusEvent");
        }
    }

    private void tearDownSession() {
        if (this.mIsTearDownInProgress) {
            if (LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", "Not tearing down the session, a tear down has already been initiated");
                return;
            }
            return;
        }
        this.mIsTearDownInProgress = true;
        String sessionId = this.mDevice.getSessionId();
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", String.format("Tearing down socket for session %s.", sessionId));
        }
        this.mDevice.removeListener(this);
        this.mDevice.teardown();
        this.mIsQueueLoaded = false;
        this.mIsSessionInitialized = false;
        setPlayerStateAndNotify(0);
        this.mListeners.clear();
        this.mCloudQueueEventListener.onSessionCompleted(getPositionMillis(), this.mIsPlayingWoodstockStation);
        this.mCloudQueueEventListener.notifyMediaRouteDisconnected(this.mRoute.getId());
        quitSafely();
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized void joinSession() {
        init();
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized void leaveSession() {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "leaveSession");
        }
        if (this.mIsTearDownInProgress) {
            if (LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", "Not leaving the session, tear down is already in progress");
            }
        } else if (this.mIsLeaveSessionInProgress) {
            if (LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", "Not leaving the session, leave session is already in progress");
            }
        } else {
            this.mIsLeaveSessionInProgress = true;
            LeaveSessionCommandJson leaveSessionCommandJson = new LeaveSessionCommandJson();
            leaveSessionCommandJson.mBody.mSessionId = null;
            try {
                sendCommand(leaveSessionCommandJson);
                this.mDevice.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.LEAVE_RECEIVER_SESSION, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
                this.mCloudQueueEventListener.notifyClearReconnectStateAndClearRouteInfo();
            } catch (MalformedDialCommandException e) {
                String valueOf = String.valueOf(leaveSessionCommandJson);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Malformed command ");
                sb.append(valueOf);
                Log.e("SmartSpeakerRemotePlaybackClient2", sb.toString(), e);
            }
            tearDownSession();
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized void loadCloudQueue(final PlayContext playContext, final boolean playOnCompletion, final String trackUrl) {
        Log.v("SmartSpeakerRemotePlaybackClient2", "loadCloudQueue");
        if (TextUtils.isEmpty(trackUrl)) {
            setPlayerStateAndNotify(-1);
        } else if (this.mIsTearDownInProgress) {
        } else {
            this.mKnownPositionMillis = playContext.getPlayPositionMillis();
            this.mPositionDeltaStopWatch.reset();
            post(new Runnable() { // from class: com.google.android.music.playback2.remote.smartspeaker.SmartSpeakerRemotePlaybackClient2.6
                @Override // java.lang.Runnable
                public void run() {
                    SmartSpeakerRemotePlaybackClient2.this.loadCloudQueueImpl(playContext, playOnCompletion, trackUrl, false);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void loadCloudQueueImpl(PlayContext playContext, boolean playOnCompletion, String trackUrl, boolean isCachedLoadRequest) {
        StringBuilder sb = new StringBuilder(48);
        sb.append("loadCloudQueueImpl - Cached load request : ");
        sb.append(isCachedLoadRequest);
        logv(sb.toString());
        PlayQueueItem playQueueItem = playContext.getPlayQueueItem();
        String cloudQueueItemId = playQueueItem.getCloudQueueItemId();
        this.mIsPlayingWoodstockStation = playQueueItem.getId().isWoodstockDomain();
        if (!this.mIsSessionInitialized) {
            if (LOGV) {
                String valueOf = String.valueOf(cloudQueueItemId);
                Log.d("SmartSpeakerRemotePlaybackClient2", valueOf.length() != 0 ? "Caching load request for ".concat(valueOf) : new String("Caching load request for "));
            }
            this.mCachedLoadRequest = LoadCloudQueueRequestV2.newBuilder().setPlayContext(playContext).setPlayOnCompletion(playOnCompletion).setProvideCastToken(true).setTrackUrl(trackUrl).build();
            return;
        }
        if (isCachedLoadRequest && this.mDesiredStateAfterLoad != CloudQueueConstants.DesiredStateAfterLoad.NONE) {
            playOnCompletion = this.mDesiredStateAfterLoad == CloudQueueConstants.DesiredStateAfterLoad.PLAYING;
            if (LOGV) {
                StringBuilder sb2 = new StringBuilder(54);
                sb2.append("Updating cached load request to playOnCompletion=");
                sb2.append(playOnCompletion);
                Log.v("SmartSpeakerRemotePlaybackClient2", sb2.toString());
            }
        }
        clearCachedLoadRequest();
        ContentIdentifier id = playQueueItem.getId();
        if (id.isSharedDomain()) {
            setPlayerStateAndNotify(-400);
        } else if (id.isCacheable() && playQueueItem.isSideLoadedTrack()) {
            setPlayerStateAndNotify(-401);
        } else {
            this.mItemId = cloudQueueItemId;
            LoadCloudQueueCommandJson loadCloudQueueCommandJson = new LoadCloudQueueCommandJson();
            loadCloudQueueCommandJson.mBody.mQueueBaseUrl = CastUtils.getCloudQueueUrlForReceiver(this.mContext);
            loadCloudQueueCommandJson.mBody.mPlayOnCompletion = playOnCompletion;
            loadCloudQueueCommandJson.mBody.mSessionId = null;
            loadCloudQueueCommandJson.mBody.mItemId = cloudQueueItemId;
            loadCloudQueueCommandJson.mBody.mContentType = "application/x-cloud-queue";
            loadCloudQueueCommandJson.mBody.mPositionMillis = playContext.getPlayPositionMillis();
            HashMap newHashMap = Maps.newHashMap();
            String freshCastToken = getFreshCastToken();
            if (TextUtils.isEmpty(freshCastToken)) {
                Log.e("SmartSpeakerRemotePlaybackClient2", "Could not get fresh cast token.");
                setPlayerStateAndNotify(-402);
                return;
            }
            String valueOf2 = String.valueOf(freshCastToken);
            newHashMap.put("Authorization", valueOf2.length() != 0 ? "playon=".concat(valueOf2) : new String("playon="));
            loadCloudQueueCommandJson.mBody.mHttpHeaders = newHashMap;
            String albumArtLocation = playQueueItem.getAlbumArtLocation();
            TrackMetadataJson trackMetadataJson = new TrackMetadataJson();
            trackMetadataJson.mTrackTitle = fixIfEmpty(playQueueItem.getTitle());
            trackMetadataJson.mTrackArtist = fixIfEmpty(playQueueItem.getTrackArtist());
            trackMetadataJson.mAlbumArtist = fixIfEmpty(playQueueItem.getAlbumArtist());
            trackMetadataJson.mAlbumTitle = fixIfEmpty(playQueueItem.getAlbum());
            trackMetadataJson.mAlbumArtUrl = fixIfEmpty(albumArtLocation);
            trackMetadataJson.mDurationMillis = playQueueItem.getDuration();
            trackMetadataJson.mTrackUrl = trackUrl;
            trackMetadataJson.mContentType = "audio/mpeg";
            loadCloudQueueCommandJson.mBody.mFirstTrackMetadata = trackMetadataJson;
            try {
                sendCommand(loadCloudQueueCommandJson);
                this.mDevice.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.LOAD_QUEUE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
                this.mPositionDeltaStopWatch.reset();
                this.mPositionDeltaStopWatch.pause();
                this.mKnownPositionMillis = playContext.getPlayPositionMillis();
                startIgnoringTrackChangesThenRequestPlaybackStatus();
                setPlayerStateAndNotify(1);
                this.mPlayQueueItem = playQueueItem;
            } catch (MalformedDialCommandException e) {
                String valueOf3 = String.valueOf(loadCloudQueueCommandJson);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 18);
                sb3.append("Malformed command ");
                sb3.append(valueOf3);
                Log.e("SmartSpeakerRemotePlaybackClient2", sb3.toString(), e);
            }
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized void seek(long positionMillis) {
        String str = this.mItemId;
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", String.format("seek. itemId: %s, positionMillis: %d", str, Long.valueOf(positionMillis)));
        }
        if (TextUtils.isEmpty(str)) {
            Log.e("SmartSpeakerRemotePlaybackClient2", "Invalid itemId.  Cannot seek.");
        } else if (positionMillis < 0) {
            Log.e("SmartSpeakerRemotePlaybackClient2", "Invalid positionMillis.  Cannot seek.");
        } else {
            SeekCommandJson seekCommandJson = new SeekCommandJson();
            seekCommandJson.mBody.mSessionId = null;
            seekCommandJson.mBody.mItemId = str;
            seekCommandJson.mBody.mPositionMillis = positionMillis;
            try {
                sendCommand(seekCommandJson);
                this.mPositionDeltaStopWatch.reset();
                this.mPositionDeltaStopWatch.pause();
                this.mKnownPositionMillis = positionMillis;
                this.mDevice.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.SEEK, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
            } catch (MalformedDialCommandException e) {
                String valueOf = String.valueOf(seekCommandJson);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Malformed command ");
                sb.append(valueOf);
                Log.e("SmartSpeakerRemotePlaybackClient2", sb.toString(), e);
            }
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void skipToNextItemInFreeRadioContext() {
        throw new UnsupportedOperationException("Woodstock skipping is not implemented for DIAL.");
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized void play() {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "play");
        }
        if (!this.mIsSessionInitialized && this.mCachedLoadRequest != null) {
            this.mDesiredStateAfterLoad = CloudQueueConstants.DesiredStateAfterLoad.PLAYING;
            return;
        }
        PlayCommandJson playCommandJson = new PlayCommandJson();
        playCommandJson.mBody.mGroupId = this.mGroupId;
        try {
            sendCommand(playCommandJson);
            this.mDevice.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PLAY, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
        } catch (MalformedDialCommandException e) {
            String valueOf = String.valueOf(playCommandJson);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
            sb.append("Malformed command ");
            sb.append(valueOf);
            Log.e("SmartSpeakerRemotePlaybackClient2", sb.toString(), e);
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized void pause() {
        if (this.mIsTearDownInProgress) {
            return;
        }
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "pause");
        }
        if (!this.mIsSessionInitialized && this.mCachedLoadRequest != null) {
            this.mDesiredStateAfterLoad = CloudQueueConstants.DesiredStateAfterLoad.PAUSED;
            return;
        }
        PauseCommandJson pauseCommandJson = new PauseCommandJson();
        pauseCommandJson.mBody.mGroupId = this.mGroupId;
        try {
            sendCommand(pauseCommandJson);
            this.mDevice.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.PAUSE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
        } catch (MalformedDialCommandException e) {
            String valueOf = String.valueOf(pauseCommandJson);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
            sb.append("Malformed command ");
            sb.append(valueOf);
            Log.e("SmartSpeakerRemotePlaybackClient2", sb.toString(), e);
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized void reset() {
        pause();
        setPlayerStateAndNotify(0);
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized void setVolume(double volume) {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", String.format("setVolume. volume: %f", Double.valueOf(volume)));
        }
        double volumeMax = this.mRoute.getVolumeMax();
        Double.isNaN(volumeMax);
        Double valueOf = Double.valueOf(volumeMax * volume);
        if (this.mVolume == ((float) Math.round(valueOf.doubleValue()))) {
            if (LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", "Not sending volume command, same as local volume");
            }
        } else if (this.mMuted && this.mSuppressFirstVolumeChangeWhenMuted && Math.round(this.mVolume) != 0) {
            if (LOGV) {
                Log.v("SmartSpeakerRemotePlaybackClient2", "Not sending volume command, would override speaker's unmuted volume");
            }
            this.mSuppressFirstVolumeChangeWhenMuted = false;
        } else {
            if (this.mMuted && Math.round(this.mPreviousVolume) != 0) {
                valueOf = Double.valueOf(this.mPreviousVolume);
            }
            if (System.currentTimeMillis() - this.mLastVolumeChangeFromReceiverTimestampMillis < 500) {
                if (LOGV) {
                    Log.v("SmartSpeakerRemotePlaybackClient2", "Not sending volume command, currently being controlled from receiver");
                }
                return;
            }
            startIgnoringVolumeEventsThenRequestVolume();
            SetGroupVolumeCommandJson setGroupVolumeCommandJson = new SetGroupVolumeCommandJson();
            setGroupVolumeCommandJson.mBody.mGroupId = this.mGroupId;
            setGroupVolumeCommandJson.mBody.mVolume = valueOf.intValue();
            try {
                sendCommand(setGroupVolumeCommandJson);
                this.mDevice.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.VOLUME_CHANGE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
            } catch (MalformedDialCommandException e) {
                String valueOf2 = String.valueOf(setGroupVolumeCommandJson);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 18);
                sb.append("Malformed command ");
                sb.append(valueOf2);
                Log.e("SmartSpeakerRemotePlaybackClient2", sb.toString(), e);
            }
        }
    }

    private void startIgnoringVolumeEventsThenRequestVolume() {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "Starting to ignore volume events");
        }
        this.mLastVolumeChangeFromSenderTimestampMillis = System.currentTimeMillis();
        removeCallbacks(this.mRequestSpeakerVolume);
        postDelayed(this.mRequestSpeakerVolume, 500L);
    }

    private void startIgnoringVolumeCommandsThenRequestVolume() {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "Starting to ignore volume commands");
        }
        this.mLastVolumeChangeFromReceiverTimestampMillis = System.currentTimeMillis();
        removeCallbacks(this.mRequestSpeakerVolume);
        postDelayed(this.mRequestSpeakerVolume, 500L);
    }

    private void startIgnoringTrackChangesThenRequestPlaybackStatus() {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", String.format("Ignoring track change notifications for %dms", 3000L));
        }
        this.mIsIgnoringTrackChanges = true;
        removeCallbacks(this.mRequestPlaybackStatus);
        postDelayed(this.mRequestPlaybackStatus, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void getGroupVolume() {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "getGroupVolume");
        }
        GetGroupVolumeCommandJson getGroupVolumeCommandJson = new GetGroupVolumeCommandJson();
        getGroupVolumeCommandJson.mBody.mGroupId = this.mGroupId;
        try {
            sendCommand(getGroupVolumeCommandJson);
            this.mAllowRequestToIgnoreVolumeCommands = false;
        } catch (MalformedDialCommandException e) {
            String valueOf = String.valueOf(getGroupVolumeCommandJson);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
            sb.append("Malformed command ");
            sb.append(valueOf);
            Log.e("SmartSpeakerRemotePlaybackClient2", sb.toString(), e);
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized long getPositionMillis() {
        return this.mKnownPositionMillis + this.mPositionDeltaStopWatch.getTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void getPlaybackStatus() {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "getPlaybackStatus");
        }
        GetPlaybackStatusCommandJson getPlaybackStatusCommandJson = new GetPlaybackStatusCommandJson();
        getPlaybackStatusCommandJson.mBody.mGroupId = this.mGroupId;
        try {
            sendCommand(getPlaybackStatusCommandJson);
        } catch (MalformedDialCommandException e) {
            String valueOf = String.valueOf(getPlaybackStatusCommandJson);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
            sb.append("Malformed command ");
            sb.append(valueOf);
            Log.e("SmartSpeakerRemotePlaybackClient2", sb.toString(), e);
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized void refreshCloudQueue() {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "refreshCloudQueue");
        }
        RefreshCloudQueueCommandJson refreshCloudQueueCommandJson = new RefreshCloudQueueCommandJson();
        refreshCloudQueueCommandJson.mBody.mSessionId = null;
        if (LOGV) {
            String valueOf = String.valueOf(refreshCloudQueueCommandJson.toSonosJsonString());
            Log.v("SmartSpeakerRemotePlaybackClient2", valueOf.length() != 0 ? "Issuing refresh command: ".concat(valueOf) : new String("Issuing refresh command: "));
        }
        try {
            sendCommand(refreshCloudQueueCommandJson);
            this.mDevice.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.REFRESH_QUEUE, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
        } catch (MalformedDialCommandException e) {
            String valueOf2 = String.valueOf(refreshCloudQueueCommandJson);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 18);
            sb.append("Malformed command ");
            sb.append(valueOf2);
            Log.e("SmartSpeakerRemotePlaybackClient2", sb.toString(), e);
        }
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public synchronized void onQueueCleared() {
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public int getState() {
        return this.mPlayerState;
    }

    private String getFreshCastToken() {
        String householdId = this.mRemoteDeviceInfo.getHouseholdId();
        String format = !TextUtils.isEmpty(householdId) ? String.format("%s:%s", householdId, this.mGroupId) : this.mGroupId;
        String valueOf = String.valueOf("rcvr_sonos:");
        String valueOf2 = String.valueOf(format.replace(":", "_"));
        return this.mCastTokenClient.getFreshCastToken("com.sonos.acr", valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), true);
    }

    private void sendCommand(GenericDialCommand command) throws MalformedDialCommandException {
        if (LOGV) {
            String valueOf = String.valueOf(command.toSonosJsonString());
            Log.v("SmartSpeakerRemotePlaybackClient2", valueOf.length() != 0 ? "sendCommand ".concat(valueOf) : new String("sendCommand "));
        }
        this.mDevice.sendCommand(command, null);
    }

    @Override // com.google.android.music.cast.LongPauseHandler.Callback
    public void onLongPause() {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", "Handling long pause timer");
        }
        this.mIsQueueLoaded = false;
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void registerListener(PlayerListener listener) {
        this.mListeners.add(listener);
    }

    @Override // com.google.android.music.playback2.remote.RemotePlaybackClient2
    public void removeListener(PlayerListener listener) {
        this.mListeners.remove(listener);
    }

    private void setPlayerStateAndNotify(int playerState) {
        if (playerState != this.mPlayerState) {
            this.mPlayerState = playerState;
            String valueOf = String.valueOf(PlayerConstants.stateToString(playerState));
            logv(valueOf.length() != 0 ? "Player state changed - new state: ".concat(valueOf) : new String("Player state changed - new state: "));
            for (PlayerListener playerListener : this.mListeners) {
                playerListener.onPlayerStateChanged(playerState, null);
            }
        }
    }

    private void clearCachedLoadRequest() {
        this.mCachedLoadRequest = null;
        this.mDesiredStateAfterLoad = CloudQueueConstants.DesiredStateAfterLoad.NONE;
    }

    private static String fixIfEmpty(String string) {
        return TextUtils.isEmpty(string) ? " " : string;
    }

    private void logv(String message) {
        if (LOGV) {
            Log.v("SmartSpeakerRemotePlaybackClient2", message);
        }
    }
}
