package com.google.android.music.dial;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.support.v4.app.NotificationCompat;
import android.support.v4.util.LruCache;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.music.Factory;
import com.google.android.music.cast.CastSenderEventInfoBuilder;
import com.google.android.music.dial.DialMediaRouteProvider;
import com.google.android.music.dial.RemoteDeviceInfo;
import com.google.android.music.dial.WebSocket;
import com.google.android.music.dial.model.CreateSessionCommandJson;
import com.google.android.music.dial.model.GenericDialCommand;
import com.google.android.music.dial.model.GenericDialEvent;
import com.google.android.music.dial.model.JoinOrCreateSessionCommandJson;
import com.google.android.music.dial.model.SubscribeCommandJson;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class DialDevice implements Handler.Callback, WebSocket.Listener {
    private final String mAppContext;
    private final CommandFactory mCommandFactory;
    private final Handler mCommandHandler;
    private final HandlerThread mCommandHandlerThread;
    private final Context mContext;
    private final Handler mEventHandler;
    private final HandlerThread mEventHandlerThread;
    private final MusicEventLogger mEventLogger;
    private int mFailedPings;
    private boolean mListenersSuspended;
    private final LocalBroadcastManager mLocalBroadcastManager;
    private RemoteDeviceInfo mRemoteDeviceInfo;
    private final String mRouteId;
    private final MediaRouter.RouteInfo mRouteInfo;
    private String mSessionId;
    private boolean mShouldAutoReconnect;
    private WebSocket mSocket;
    private boolean mSocketConnected;
    private boolean mSocketConnectionStatusAvailable;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DIAL_MRP_PLAYBACK);
    private static final boolean HEALTH_LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DIAL_MRP_COMMUNICATION);
    private final List<Listener> mListeners = new ArrayList();
    private final StringBuilder mMessageBuffer = new StringBuilder((int) NotificationCompat.FLAG_GROUP_SUMMARY);
    private final Object mSocketLock = new Object();
    private final LruCache<String, SmartSpeakerCallback> mCallbackMap = new LruCache<>(200);
    private final AtomicInteger mCallbackIdGenerator = new AtomicInteger(0);
    private boolean mIsWaitingForKickOutDecision = false;
    private boolean mShouldForceCreateSessions = false;

    /* loaded from: classes.dex */
    public interface Listener {

        /* loaded from: classes.dex */
        public enum Error {
            SOCKET_CONNECT,
            SOCKET_RECONNECT,
            SOCKET_DISCONNECT,
            JOIN_OR_CREATE_SESSION
        }

        void onClearPendingMessages();

        void onError(String routeId, Error error);

        void onMessageReceived(String routeId, GenericDialEvent message);

        void onSessionInProgress();
    }

    /* loaded from: classes.dex */
    public interface SmartSpeakerCallback {
        void onError(String error);

        void onResultReceived(GenericDialEvent message);
    }

    /* loaded from: classes.dex */
    public enum SessionState {
        CONNECTED("SESSION_STATE_CONNECTED"),
        UNKNOWN("SESSION_STATE_UNKNOWN"),
        ERROR_EVICTED("ERROR_SESSION_EVICTED"),
        ERROR_MOVED("ERROR_SESSION_MOVED"),
        ERROR_JOIN_FAILED("ERROR_SESSION_JOIN_FAILED"),
        ERROR_TERMINATED("ERROR_SESSION_TERMINATED"),
        ERROR_SESSION_IN_PROGRESS("ERROR_SESSION_IN_PROGRESS");
        
        private final String value;

        SessionState(String v) {
            this.value = v;
        }

        public String getValue() {
            return this.value;
        }

        public static SessionState fromString(String v) {
            SessionState[] values;
            for (SessionState sessionState : values()) {
                if (sessionState.value.equals(v)) {
                    return sessionState;
                }
            }
            String valueOf = String.valueOf(v);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid value ".concat(valueOf) : new String("Invalid value "));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SessionCallbackInfo {
        public volatile GenericDialEvent mEvent;
        public final CountDownLatch mLatch;
        public volatile String mSessionId;
        public volatile boolean mShouldPromptUserToKickOutSession;

        private SessionCallbackInfo() {
            this.mLatch = new CountDownLatch(2);
            this.mSessionId = null;
            this.mEvent = null;
            this.mShouldPromptUserToKickOutSession = false;
        }

        public void forceLatchCountdownToZero() {
            for (int i = 0; i < 2; i++) {
                this.mLatch.countDown();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DialDevice(Context context, MediaRouter.RouteInfo routeInfo, CommandFactory commandFactory) {
        this.mContext = context;
        this.mRouteInfo = routeInfo;
        this.mAppContext = commandFactory.getAppContext();
        this.mCommandFactory = commandFactory;
        this.mLocalBroadcastManager = LocalBroadcastManager.getInstance(this.mContext);
        this.mEventLogger = Factory.getMusicEventLogger(this.mContext);
        this.mRouteId = this.mRouteInfo.getId();
        this.mRemoteDeviceInfo = (RemoteDeviceInfo) routeInfo.getExtras().getParcelable("com.google.android.music.dial.RemoteDevice");
        String valueOf = String.valueOf(this.mRemoteDeviceInfo.getDeviceId());
        HandlerThread handlerThread = new HandlerThread(valueOf.length() != 0 ? "DialDevice-Cmd-".concat(valueOf) : new String("DialDevice-Cmd-"));
        this.mCommandHandlerThread = handlerThread;
        handlerThread.start();
        this.mCommandHandler = new Handler(this.mCommandHandlerThread.getLooper(), this);
        String valueOf2 = String.valueOf(this.mRemoteDeviceInfo.getDeviceId());
        HandlerThread handlerThread2 = new HandlerThread(valueOf2.length() != 0 ? "DialDevice-Evt-".concat(valueOf2) : new String("DialDevice-Evt-"));
        this.mEventHandlerThread = handlerThread2;
        handlerThread2.start();
        this.mEventHandler = new Handler(this.mEventHandlerThread.getLooper(), this);
        this.mShouldAutoReconnect = true;
        this.mListenersSuspended = false;
    }

    public synchronized String getSessionId() {
        return this.mSessionId;
    }

    public synchronized void setSessionId(String sessionId) {
        this.mSessionId = sessionId;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        int i = msg.what;
        if (i == 1) {
            handlePeriodicHealthCheck();
            return true;
        } else if (i == 2) {
            WebSocket webSocket = this.mSocket;
            if (webSocket != null) {
                webSocket.clearListener();
            }
            this.mSocket = null;
            stopReceiverPeriodicHealthCheck();
            return true;
        } else if (i == 3) {
            quitHandlerThreads();
            return true;
        } else {
            String valueOf = String.valueOf(msg);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
            sb.append("Unsupported message ");
            sb.append(valueOf);
            Log.e("DIAL:DialDevice", sb.toString());
            return false;
        }
    }

    public void setup(final boolean shouldForceCreate) {
        this.mCommandHandler.post(new Runnable() { // from class: com.google.android.music.dial.DialDevice.1
            @Override // java.lang.Runnable
            public void run() {
                DialDevice.this.mShouldForceCreateSessions = shouldForceCreate;
                DialDevice.this.mIsWaitingForKickOutDecision = false;
                if (DialDevice.this.getSocketInternal() == null) {
                    if (DialDevice.this.mIsWaitingForKickOutDecision) {
                        Log.d("DIAL:DialDevice", "Suspending socket connection while waiting for user input");
                        return;
                    }
                    Log.e("DIAL:DialDevice", String.format("Socket connection failed for %s.", DialDevice.this.mRemoteDeviceInfo));
                    DialDevice dialDevice = DialDevice.this;
                    dialDevice.callListenersOnError(dialDevice.mRouteId, Listener.Error.SOCKET_CONNECT);
                }
            }
        });
    }

    public RemoteDeviceInfo update(final String groupId, final String groupName, final String appUrl) {
        if (TextUtils.isEmpty(groupId)) {
            Log.e("DIAL:DialDevice", "groupId cannot be empty or null");
            return this.mRemoteDeviceInfo;
        } else if (TextUtils.isEmpty(groupName)) {
            Log.e("DIAL:DialDevice", "groupName cannot be empty or null");
            return this.mRemoteDeviceInfo;
        } else if (TextUtils.isEmpty(appUrl)) {
            Log.e("DIAL:DialDevice", "appUrl cannot be empty or null");
            return this.mRemoteDeviceInfo;
        } else {
            final Uri applicationUrl = this.mRemoteDeviceInfo.getApplicationUrl();
            final Uri parse = Uri.parse(appUrl);
            if (parse.equals(applicationUrl)) {
                if (LOGV) {
                    String valueOf = String.valueOf(parse);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 45);
                    sb.append("Not reconnecting since app URL didn't change ");
                    sb.append(valueOf);
                    Log.v("DIAL:DialDevice", sb.toString());
                }
                return this.mRemoteDeviceInfo;
            }
            final RemoteDeviceInfo build = new RemoteDeviceInfo.Builder(this.mRemoteDeviceInfo).setGroupId(groupId).setGroupName(groupName).setFriendlyName(groupName).setApplicationUrl(parse).setIsGroupCoordinator(true).build();
            suspendListeners();
            this.mCommandHandler.post(new Runnable() { // from class: com.google.android.music.dial.DialDevice.2
                @Override // java.lang.Runnable
                public void run() {
                    DialDevice.this.mRemoteDeviceInfo = build;
                    if (DialDevice.LOGV) {
                        Log.v("DIAL:DialDevice", String.format("Reconnecting since app URL changed from %s to %s", applicationUrl, parse));
                    }
                    DialDevice dialDevice = DialDevice.this;
                    dialDevice.teardownSocket(dialDevice.mSocket, false);
                    DialDevice.this.mSocket = null;
                    DialDevice.this.mEventHandler.removeCallbacksAndMessages(null);
                    DialDevice.this.resumeListeners();
                    if (DialDevice.this.getSocketInternal() == null) {
                        Log.e("DIAL:DialDevice", String.format("Socket connection failed for %s.", DialDevice.this.mRemoteDeviceInfo));
                        DialDevice dialDevice2 = DialDevice.this;
                        dialDevice2.callListenersOnError(dialDevice2.mRouteId, Listener.Error.SOCKET_CONNECT);
                    }
                }
            });
            return build;
        }
    }

    public void teardown() {
        this.mCommandHandler.post(new Runnable() { // from class: com.google.android.music.dial.DialDevice.3
            @Override // java.lang.Runnable
            public void run() {
                if (DialDevice.LOGV) {
                    Log.v("DIAL:DialDevice", "Tearing down hard in teardown()");
                }
                DialDevice dialDevice = DialDevice.this;
                dialDevice.teardownSocket(dialDevice.mSocket, true);
                DialDevice.this.mSocket = null;
                DialDevice.this.setSessionId(null);
            }
        });
    }

    private void quitHandlerThreads() {
        Utils.quitHandlerThread(this.mCommandHandlerThread);
        Utils.quitHandlerThread(this.mEventHandlerThread);
    }

    public void addListener(Listener listener) {
        synchronized (this.mListeners) {
            if (!this.mListeners.contains(listener)) {
                this.mListeners.add(listener);
            }
        }
    }

    public void removeListener(Listener listener) {
        synchronized (this.mListeners) {
            this.mListeners.remove(listener);
        }
    }

    private void suspendListeners() {
        synchronized (this.mListeners) {
            if (LOGV) {
                Log.v("DIAL:DialDevice", String.format("Suspending %d listeners", Integer.valueOf(this.mListeners.size())));
            }
            this.mListenersSuspended = true;
            for (int size = this.mListeners.size() - 1; size >= 0; size--) {
                this.mListeners.get(size).onClearPendingMessages();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeListeners() {
        synchronized (this.mListeners) {
            if (LOGV) {
                Log.v("DIAL:DialDevice", String.format("Resuming %d listeners", Integer.valueOf(this.mListeners.size())));
            }
            this.mListenersSuspended = false;
        }
    }

    public void sendCommand(final GenericDialCommand command, final SmartSpeakerCallback callback) throws MalformedDialCommandException {
        sendCommand(null, command, callback, true);
    }

    private void sendCommand(final WebSocket socket, final GenericDialCommand command, final SmartSpeakerCallback callback, boolean runInHandlerThread) throws MalformedDialCommandException {
        command.validate();
        if (callback != null) {
            String valueOf = String.valueOf(this.mCallbackIdGenerator.getAndIncrement());
            command.mHeader.mCmdId = valueOf;
            this.mCallbackMap.put(valueOf, callback);
        }
        Runnable runnable = new Runnable() { // from class: com.google.android.music.dial.DialDevice.4
            @Override // java.lang.Runnable
            public void run() {
                SmartSpeakerCallback smartSpeakerCallback;
                WebSocket webSocket = socket;
                if (webSocket == null || !webSocket.isConnected()) {
                    webSocket = DialDevice.this.getSocketInternal();
                }
                if (webSocket == null && DialDevice.this.mIsWaitingForKickOutDecision) {
                    SmartSpeakerCallback smartSpeakerCallback2 = callback;
                    if (smartSpeakerCallback2 != null) {
                        smartSpeakerCallback2.onError("Command not sent, currently waiting for user action");
                    }
                } else if (webSocket == null) {
                    Log.e("DIAL:DialDevice", "sendMessage failed - socket is null or not connected.");
                    SmartSpeakerCallback smartSpeakerCallback3 = callback;
                    if (smartSpeakerCallback3 != null) {
                        smartSpeakerCallback3.onError("Error connecting to remote device");
                    }
                    DialDevice dialDevice = DialDevice.this;
                    dialDevice.callListenersOnError(dialDevice.mRouteId, Listener.Error.SOCKET_RECONNECT);
                } else {
                    String sessionId = DialDevice.this.getSessionId();
                    if (!command.overrideSessionId(sessionId) || !TextUtils.isEmpty(sessionId)) {
                        if (!DialDevice.this.sendMessage(webSocket, command.toSonosJsonString()) && (smartSpeakerCallback = callback) != null) {
                            smartSpeakerCallback.onError("Error sending command to remote device");
                            return;
                        }
                        return;
                    }
                    Log.e("DIAL:DialDevice", "Invalid session ID.  Will not send command to receiver.");
                    SmartSpeakerCallback smartSpeakerCallback4 = callback;
                    if (smartSpeakerCallback4 != null) {
                        smartSpeakerCallback4.onError("Error sending command - invalid session ID");
                    }
                }
            }
        };
        if (runInHandlerThread) {
            this.mCommandHandler.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebSocket getSocketInternal() {
        if (this.mIsWaitingForKickOutDecision) {
            return null;
        }
        WebSocket webSocket = this.mSocket;
        if (webSocket == null || !webSocket.isConnected()) {
            if (LOGV) {
                Log.v("DIAL:DialDevice", "Tearing down soft in getSocketInternal()");
            }
            teardownSocket(this.mSocket, false);
            this.mSocket = null;
            if (this.mShouldAutoReconnect) {
                if (LOGV) {
                    Log.v("DIAL:DialDevice", "Attempting to reconnect in getSocketInternal()");
                }
                this.mSocket = setupSocket();
                if (Utils.getConnectionHealthChecksEnabled(this.mContext)) {
                    if (LOGV) {
                        Log.v("DIAL:DialDevice", "Starting health checks on connection");
                    }
                    stopReceiverPeriodicHealthCheck();
                    if (this.mSocket != null) {
                        startReceiverPeriodicHealthCheck();
                    }
                } else if (LOGV) {
                    Log.v("DIAL:DialDevice", "Connection health checks are disabled");
                }
            } else if (LOGV) {
                Log.v("DIAL:DialDevice", "Not attempting to reconnect in getSocketInternal()");
            }
        }
        return this.mSocket;
    }

    private void startReceiverPeriodicHealthCheck() {
        this.mFailedPings = 0;
        runHealthCheck();
    }

    private void stopReceiverPeriodicHealthCheck() {
        this.mCommandHandler.removeMessages(1);
    }

    @Override // com.google.android.music.dial.WebSocket.Listener
    public void onConnected() {
        synchronized (this.mSocketLock) {
            this.mSocketConnectionStatusAvailable = true;
            this.mSocketConnected = true;
            this.mSocketLock.notify();
        }
        logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.CONNECT_TO_RECEIVER, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SUCCEEDED);
    }

    @Override // com.google.android.music.dial.WebSocket.Listener
    public void onConnectionFailed(int error) {
        synchronized (this.mSocketLock) {
            this.mSocketConnectionStatusAvailable = true;
            this.mSocketConnected = false;
            this.mSocketLock.notify();
        }
        logSocketConnectionError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.CONNECT_TO_RECEIVER, error);
    }

    @Override // com.google.android.music.dial.WebSocket.Listener
    public void onMessageReceived(final String message, final boolean isFinal) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", String.format("onMessageReceived from:%s\n%s\n", this.mRemoteDeviceInfo.toShortString(), message));
        }
        this.mEventHandler.post(new Runnable() { // from class: com.google.android.music.dial.DialDevice.5
            @Override // java.lang.Runnable
            public void run() {
                DialDevice.this.mMessageBuffer.append(message);
                if (isFinal) {
                    try {
                        GenericDialEvent fromString = GenericDialEventFactory.fromString(DialDevice.this.mMessageBuffer.toString());
                        String str = fromString.mHeader.mCmdId;
                        if (TextUtils.isEmpty(str)) {
                            DialDevice.this.callListenersOnMessageReceived(DialDevice.this.mRouteId, fromString);
                        } else {
                            SmartSpeakerCallback smartSpeakerCallback = (SmartSpeakerCallback) DialDevice.this.mCallbackMap.get(str);
                            if (smartSpeakerCallback != null) {
                                try {
                                    smartSpeakerCallback.onResultReceived(fromString);
                                    DialDevice.this.mCallbackMap.remove(str);
                                } catch (Throwable th) {
                                    DialDevice.this.mCallbackMap.remove(str);
                                    throw th;
                                }
                            }
                        }
                    } catch (MalformedDialEventException e) {
                        Log.e("DIAL:DialDevice", "Event is missing required fields", e);
                    } catch (IOException e2) {
                        Log.e("DIAL:DialDevice", "Error converting message to JSON", e2);
                    } finally {
                        DialDevice.this.mMessageBuffer.setLength(0);
                    }
                }
            }
        });
    }

    @Override // com.google.android.music.dial.WebSocket.Listener
    public void onMessageReceived(byte[] message, boolean isFinal) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", String.format("socket onMessageReceived bytes %s isFinal: %b", this.mRemoteDeviceInfo, Boolean.valueOf(isFinal)));
        }
        Log.w("DIAL:DialDevice", "Bytes not accepted on responses.");
    }

    @Override // com.google.android.music.dial.WebSocket.Listener
    public void onContinuationMessageReceived(String message, boolean isFinal) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", String.format("socket onContinuationMessageReceived string %s isFinal: %b", this.mRemoteDeviceInfo, Boolean.valueOf(isFinal)));
        }
    }

    @Override // com.google.android.music.dial.WebSocket.Listener
    public void onContinuationMessageReceived(byte[] message, boolean isFinal) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", String.format("socket onContinuationMessageReceived bytes %s isFinal: %b", this.mRemoteDeviceInfo, Boolean.valueOf(isFinal)));
        }
        Log.w("DIAL:DialDevice", "Bytes not accepted on responses.");
    }

    @Override // com.google.android.music.dial.WebSocket.Listener
    public void onDisconnected(int error, int closeCode, boolean isInitiator) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", String.format("socket onDisconnected %s, error: %d, closeCode: %d, isInitiator: %b", this.mRemoteDeviceInfo, Integer.valueOf(error), Integer.valueOf(closeCode), Boolean.valueOf(isInitiator)));
        }
        if (error == 0) {
            this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.RECEIVER_APPLICATION_DISCONNECTED).build());
        } else {
            logSocketConnectionError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.RECEIVER_APPLICATION_DISCONNECTED, error);
        }
        this.mCommandHandler.sendEmptyMessage(2);
        if (isInitiator && (closeCode == 1000 || error == 0)) {
            if (LOGV) {
                Log.v("DIAL:DialDevice", String.format("socket onDisconnected %s.  Normal disconnect.  Will not re-establish connection", this.mRemoteDeviceInfo));
            }
            this.mCommandHandler.post(new Runnable() { // from class: com.google.android.music.dial.DialDevice.6
                @Override // java.lang.Runnable
                public void run() {
                    DialDevice dialDevice = DialDevice.this;
                    dialDevice.callListenersOnError(dialDevice.mRouteId, Listener.Error.SOCKET_DISCONNECT);
                }
            });
            this.mCommandHandler.sendEmptyMessage(3);
            return;
        }
        if (LOGV) {
            Log.v("DIAL:DialDevice", String.format("socket onDisconnected %s.  Abnormal disconnect. Re-establishing connection", this.mRemoteDeviceInfo));
        }
        this.mCommandHandler.post(new Runnable() { // from class: com.google.android.music.dial.DialDevice.7
            @Override // java.lang.Runnable
            public void run() {
                DialDevice dialDevice = DialDevice.this;
                dialDevice.mSocket = dialDevice.getSocketInternal();
                if (DialDevice.this.mSocket == null) {
                    Log.e("DIAL:DialDevice", String.format("socket onDisconnected %s.  Error re-connecting. Giving up on re-establishing connection.", DialDevice.this.mRemoteDeviceInfo));
                    DialDevice dialDevice2 = DialDevice.this;
                    dialDevice2.callListenersOnError(dialDevice2.mRouteId, Listener.Error.SOCKET_RECONNECT);
                    DialDevice.this.mCommandHandler.sendEmptyMessage(3);
                }
            }
        });
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode getSmartSpeakerStatusCodeForWebSocketError(int webSocketErrorCode) {
        if (webSocketErrorCode != 1) {
            if (webSocketErrorCode != 2) {
                if (webSocketErrorCode != 3) {
                    if (webSocketErrorCode != 4) {
                        if (webSocketErrorCode == 5) {
                            return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.SOCKET_ERROR_PROTOCOL;
                        }
                        return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.UNRECOGNIZED_SMART_SPEAKER_STATUS;
                    }
                    return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.SOCKET_ERROR_SSL;
                }
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.SOCKET_ERROR_TIMEOUT;
            }
            return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.SOCKET_ERROR_IO;
        }
        return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.SOCKET_ERROR_PEER_DISCONNECTED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.dial.DialDevice$10  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$dial$DialDevice$SessionState;

        static {
            int[] iArr = new int[SessionState.values().length];
            $SwitchMap$com$google$android$music$dial$DialDevice$SessionState = iArr;
            try {
                iArr[SessionState.ERROR_EVICTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$dial$DialDevice$SessionState[SessionState.ERROR_SESSION_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$dial$DialDevice$SessionState[SessionState.ERROR_TERMINATED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$dial$DialDevice$SessionState[SessionState.ERROR_JOIN_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$dial$DialDevice$SessionState[SessionState.ERROR_MOVED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode getSmartSpeakerStatusCodeForSessionState(SessionState sessionErrorCode) {
        int i = AnonymousClass10.$SwitchMap$com$google$android$music$dial$DialDevice$SessionState[sessionErrorCode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.ERROR_SESSION_MOVED;
                        }
                        return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.UNRECOGNIZED_SMART_SPEAKER_STATUS;
                    }
                    return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.ERROR_SESSION_JOIN_FAILED;
                }
                return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.ERROR_SESSION_TERMINATED;
            }
            return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.ERROR_SESSION_IN_PROGRESS;
        }
        return PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.ERROR_SESSION_EVICTED;
    }

    private WebSocket setupSocket() {
        WebSocket createWebSocket = null;
        if (LOGV) {
            Log.v("DIAL:DialDevice", String.format("setupSocket %s", this.mRemoteDeviceInfo));
        }
        Uri applicationUrl = this.mRemoteDeviceInfo.getApplicationUrl();
        if (Utils.isWssToWsRewriteEnabled(this.mContext) && applicationUrl.getScheme().equals("wss")) {
            applicationUrl = applicationUrl.buildUpon().encodedAuthority(applicationUrl.getAuthority().replace(":1443", ":1400")).scheme("ws").build();
        }
        int webSocketConnectTimeoutMillis = Utils.getWebSocketConnectTimeoutMillis(this.mContext);
        int webSocketConnectRetryTimeoutMillis = Utils.getWebSocketConnectRetryTimeoutMillis(this.mContext);
        int i = 0;
        while (i < 3) {
            if (LOGV) {
                Log.v("DIAL:DialDevice", String.format("Socket device: %s url: %s attempt: %d", this.mRemoteDeviceInfo, applicationUrl.toString(), Integer.valueOf(i)));
            }
            synchronized (this.mSocketLock) {
                this.mSocketConnectionStatusAvailable = false;
                this.mSocketConnected = false;
            }
            try {
                createWebSocket = createWebSocket(applicationUrl, webSocketConnectTimeoutMillis, this);
                logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.CONNECT_TO_RECEIVER, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
            } catch (IOException e) {
                Log.e("DIAL:DialDevice", String.format("Socket device: %s url: %s attempt: %d - connection error", this.mRemoteDeviceInfo, applicationUrl.toString(), Integer.valueOf(i)), e);
            }
            if (createWebSocket.isConnected()) {
                if (LOGV) {
                    Log.v("DIAL:DialDevice", String.format("Socket device: %s url: %s attempt: %d - already connected", this.mRemoteDeviceInfo, applicationUrl.toString(), Integer.valueOf(i)));
                }
                initializeConnection(createWebSocket);
                return createWebSocket = null;
            }
            if (LOGV) {
                Log.v("DIAL:DialDevice", String.format("Socket device: %s url: %s attempt: %d - waiting for connection", this.mRemoteDeviceInfo, applicationUrl.toString(), Integer.valueOf(i)));
            }
            synchronized (this.mSocketLock) {
                while (!this.mSocketConnectionStatusAvailable) {
                    try {
                        this.mSocketLock.wait(webSocketConnectTimeoutMillis * 2);
                    } catch (InterruptedException e2) {
                    }
                }
                if (this.mSocketConnected) {
                    if (LOGV) {
                        Log.v("DIAL:DialDevice", String.format("Socket device: %s url: %s attempt: %d - connected", this.mRemoteDeviceInfo, applicationUrl.toString(), Integer.valueOf(i)));
                    }
                    initializeConnection(createWebSocket);
                    return createWebSocket = null;
                }
                if (LOGV) {
                    Log.v("DIAL:DialDevice", String.format("Socket device: %s url: %s attempt: %d - connect failed.  Retrying.", this.mRemoteDeviceInfo, applicationUrl.toString(), Integer.valueOf(i)));
                }
                boolean z = i == 2;
                if (LOGV) {
                    Object[] objArr = new Object[1];
                    objArr[0] = z ? "hard" : "soft";
                    Log.v("DIAL:DialDevice", String.format("Tearing down %s in setupSocket()", objArr));
                }
                teardownSocket(createWebSocket, z);
            }
            try {
                Thread.sleep(webSocketConnectRetryTimeoutMillis);
            } catch (InterruptedException e3) {
            }
            i++;
        }
        Log.e("DIAL:DialDevice", String.format("Socket device: %s url: %s - all attempts to connect failed", this.mRemoteDeviceInfo, applicationUrl.toString()));
        if (Utils.isDebugToastEnabled(this.mContext)) {
            Utils.showToast(this.mContext, "All connects failed");
            return null;
        }
        return null;
    }

    private void initializeConnection(WebSocket socket) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", "initializeConnection");
        }
        setSessionId(null);
        subscribe(socket);
        joinOrCreateSession(socket);
        if (TextUtils.isEmpty(getSessionId())) {
            Log.e("DIAL:DialDevice", "Session ID invalid after joinOrCreateSession call.");
        }
    }

    private void subscribe(WebSocket socket) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", "Sending Subscribe command on new connection");
        }
        SubscribeCommandJson newSubscribeCommand = this.mCommandFactory.newSubscribeCommand();
        try {
            sendCommand(socket, newSubscribeCommand, null, false);
        } catch (MalformedDialCommandException e) {
            String valueOf = String.valueOf(newSubscribeCommand);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
            sb.append("Malformed command ");
            sb.append(valueOf);
            Log.e("DIAL:DialDevice", sb.toString(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createSession(final WebSocket socket, final SessionCallbackInfo callbackInfo) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", "Sending CreateSession command on new connection");
        }
        SmartSpeakerCallback smartSpeakerCallback = new SmartSpeakerCallback() { // from class: com.google.android.music.dial.DialDevice.8
            @Override // com.google.android.music.dial.DialDevice.SmartSpeakerCallback
            public void onResultReceived(GenericDialEvent message) {
                callbackInfo.mEvent = message;
                try {
                    if (message.mSessionErrorEventJson != null) {
                        String str = message.mSessionErrorEventJson.mErrorCode;
                        Log.e("DIAL:DialDevice", String.format("CreateSession error %s.  Will teardown.", str));
                        DialDevice.this.logCastSessionError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.FORCE_CREATE_SESSION, str, message.mSessionErrorEventJson.mReason);
                    } else if (message.mSessionStatusEventJson != null) {
                        DialDevice.this.logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.FORCE_CREATE_SESSION, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SUCCEEDED);
                        callbackInfo.mSessionId = message.mSessionStatusEventJson.mSessionId;
                        String valueOf = String.valueOf(callbackInfo.mSessionId);
                        Log.i("DIAL:DialDevice", valueOf.length() != 0 ? "CreateSession completed.  Session ID: ".concat(valueOf) : new String("CreateSession completed.  Session ID: "));
                    }
                } finally {
                    callbackInfo.mLatch.countDown();
                }
            }

            @Override // com.google.android.music.dial.DialDevice.SmartSpeakerCallback
            public void onError(String error) {
                try {
                    String valueOf = String.valueOf(error);
                    Log.e("DIAL:DialDevice", valueOf.length() != 0 ? "Error running CreateSession command: ".concat(valueOf) : new String("Error running CreateSession command: "));
                    DialDevice.this.logCastSenderEventInfoWithStatus(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.FORCE_CREATE_SESSION, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.LOCAL_ERROR, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.newBuilder().setMessage(error).build());
                } finally {
                    callbackInfo.mLatch.countDown();
                }
            }
        };
        CreateSessionCommandJson newCreateSessionCommand = this.mCommandFactory.newCreateSessionCommand();
        try {
            sendCommand(socket, newCreateSessionCommand, smartSpeakerCallback, false);
            logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.FORCE_CREATE_SESSION, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
        } catch (MalformedDialCommandException e) {
            try {
                String valueOf = String.valueOf(newCreateSessionCommand);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Malformed command ");
                sb.append(valueOf);
                Log.e("DIAL:DialDevice", sb.toString(), e);
            } finally {
                callbackInfo.mLatch.countDown();
            }
        }
    }

    private void joinOrCreateSession(final WebSocket socket) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", "Sending JoinOrCreateSession command on new connection");
        }
        final SessionCallbackInfo sessionCallbackInfo = new SessionCallbackInfo();
        final boolean z = this.mShouldForceCreateSessions;
        this.mShouldForceCreateSessions = false;
        SmartSpeakerCallback smartSpeakerCallback = new SmartSpeakerCallback() { // from class: com.google.android.music.dial.DialDevice.9
            /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
            @Override // com.google.android.music.dial.DialDevice.SmartSpeakerCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onResultReceived(com.google.android.music.dial.model.GenericDialEvent r7) {
                /*
                    r6 = this;
                    com.google.android.music.dial.DialDevice$SessionCallbackInfo r0 = r2
                    r0.mEvent = r7
                    r0 = 0
                    r1 = 1
                    com.google.android.music.dial.model.SessionErrorEventJson r2 = r7.mSessionErrorEventJson     // Catch: java.lang.Throwable -> Lcb
                    java.lang.String r3 = "DIAL:DialDevice"
                    if (r2 == 0) goto L87
                    com.google.android.music.dial.model.SessionErrorEventJson r2 = r7.mSessionErrorEventJson     // Catch: java.lang.Throwable -> Lcb
                    java.lang.String r2 = r2.mErrorCode     // Catch: java.lang.Throwable -> Lcb
                    com.google.android.music.dial.DialDevice r4 = com.google.android.music.dial.DialDevice.this     // Catch: java.lang.Throwable -> Lcb
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient$PlaylogMusicClientExtension$CastSenderEventInfo$EventType r5 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.JOIN_RECEIVER_SESSION     // Catch: java.lang.Throwable -> Lcb
                    com.google.android.music.dial.model.SessionErrorEventJson r7 = r7.mSessionErrorEventJson     // Catch: java.lang.Throwable -> Lcb
                    java.lang.String r7 = r7.mReason     // Catch: java.lang.Throwable -> Lcb
                    com.google.android.music.dial.DialDevice.access$1600(r4, r5, r2, r7)     // Catch: java.lang.Throwable -> Lcb
                    com.google.android.music.dial.DialDevice$SessionState r7 = com.google.android.music.dial.DialDevice.SessionState.fromString(r2)     // Catch: java.lang.IllegalArgumentException -> L72 java.lang.Throwable -> Lcb
                    com.google.android.music.dial.DialDevice$SessionState r2 = com.google.android.music.dial.DialDevice.SessionState.ERROR_SESSION_IN_PROGRESS     // Catch: java.lang.Throwable -> Lcb
                    if (r7 != r2) goto L60
                    boolean r7 = com.google.android.music.dial.DialDevice.access$600()     // Catch: java.lang.Throwable -> Lcb
                    if (r7 == 0) goto L31
                    java.lang.String r7 = "JoinOrCreateSession - ERROR_SESSION_IN_PROGRESS - will createSession"
                    com.google.android.music.log.Log.v(r3, r7)     // Catch: java.lang.Throwable -> Lcb
                L31:
                    boolean r7 = r3     // Catch: java.lang.Throwable -> Lcb
                    if (r7 != 0) goto L51
                    com.google.android.music.dial.DialDevice r7 = com.google.android.music.dial.DialDevice.this     // Catch: java.lang.Throwable -> Lcb
                    android.content.Context r7 = com.google.android.music.dial.DialDevice.access$1800(r7)     // Catch: java.lang.Throwable -> Lcb
                    boolean r7 = com.google.android.music.cast.CastUtils.shouldShowDifferentAccountPrompt(r7)     // Catch: java.lang.Throwable -> Lcb
                    if (r7 == 0) goto L51
                    boolean r7 = com.google.android.music.dial.DialDevice.access$600()     // Catch: java.lang.Throwable -> Lcb
                    if (r7 == 0) goto L4c
                    java.lang.String r7 = "Session is in progress, prompting the user"
                    com.google.android.music.log.Log.v(r3, r7)     // Catch: java.lang.Throwable -> Lcb
                L4c:
                    com.google.android.music.dial.DialDevice$SessionCallbackInfo r7 = r2     // Catch: java.lang.Throwable -> Lcb
                    r7.mShouldPromptUserToKickOutSession = r1     // Catch: java.lang.Throwable -> Lcb
                    goto L71
                L51:
                    com.google.android.music.dial.DialDevice r7 = com.google.android.music.dial.DialDevice.this     // Catch: java.lang.Throwable -> L5d
                    com.google.android.music.dial.WebSocket r0 = r4     // Catch: java.lang.Throwable -> L5d
                    com.google.android.music.dial.DialDevice$SessionCallbackInfo r2 = r2     // Catch: java.lang.Throwable -> L5d
                    com.google.android.music.dial.DialDevice.access$1900(r7, r0, r2)     // Catch: java.lang.Throwable -> L5d
                    r0 = 1
                    goto L71
                L5d:
                    r7 = move-exception
                    r0 = 1
                    goto Lcc
                L60:
                    java.lang.String r2 = "JoinOrCreateSession error %s.  Will teardown."
                    java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lcb
                    java.lang.String r7 = r7.name()     // Catch: java.lang.Throwable -> Lcb
                    r1[r0] = r7     // Catch: java.lang.Throwable -> Lcb
                    java.lang.String r7 = java.lang.String.format(r2, r1)     // Catch: java.lang.Throwable -> Lcb
                    com.google.android.music.log.Log.e(r3, r7)     // Catch: java.lang.Throwable -> Lcb
                L71:
                    goto Lba
                L72:
                    r7 = move-exception
                    java.lang.String r7 = "Got invalid error code in SessionErrorEvent - %s"
                    java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lcb
                    r1[r0] = r2     // Catch: java.lang.Throwable -> Lcb
                    java.lang.String r7 = java.lang.String.format(r7, r1)     // Catch: java.lang.Throwable -> Lcb
                    com.google.android.music.log.Log.e(r3, r7)     // Catch: java.lang.Throwable -> Lcb
                    com.google.android.music.dial.DialDevice$SessionCallbackInfo r7 = r2
                    r7.forceLatchCountdownToZero()
                    return
                L87:
                    com.google.android.music.dial.model.SessionStatusEventJson r1 = r7.mSessionStatusEventJson     // Catch: java.lang.Throwable -> Lcb
                    if (r1 == 0) goto L71
                    com.google.android.music.dial.DialDevice r1 = com.google.android.music.dial.DialDevice.this     // Catch: java.lang.Throwable -> Lcb
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient$PlaylogMusicClientExtension$CastSenderEventInfo$EventType r2 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.JOIN_RECEIVER_SESSION     // Catch: java.lang.Throwable -> Lcb
                    com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient$PlaylogMusicClientExtension$CastSenderEventInfo$EventState r4 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SUCCEEDED     // Catch: java.lang.Throwable -> Lcb
                    r1.logCastSenderEventInfo(r2, r4)     // Catch: java.lang.Throwable -> Lcb
                    com.google.android.music.dial.DialDevice$SessionCallbackInfo r1 = r2     // Catch: java.lang.Throwable -> Lcb
                    com.google.android.music.dial.model.SessionStatusEventJson r7 = r7.mSessionStatusEventJson     // Catch: java.lang.Throwable -> Lcb
                    java.lang.String r7 = r7.mSessionId     // Catch: java.lang.Throwable -> Lcb
                    r1.mSessionId = r7     // Catch: java.lang.Throwable -> Lcb
                    java.lang.String r7 = "JoinOrCreateSession got session ID: "
                    com.google.android.music.dial.DialDevice$SessionCallbackInfo r1 = r2     // Catch: java.lang.Throwable -> Lcb
                    java.lang.String r1 = r1.mSessionId     // Catch: java.lang.Throwable -> Lcb
                    java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> Lcb
                    int r2 = r1.length()     // Catch: java.lang.Throwable -> Lcb
                    if (r2 == 0) goto Lb1
                    java.lang.String r7 = r7.concat(r1)     // Catch: java.lang.Throwable -> Lcb
                    goto Lb7
                Lb1:
                    java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> Lcb
                    r1.<init>(r7)     // Catch: java.lang.Throwable -> Lcb
                    r7 = r1
                Lb7:
                    com.google.android.music.log.Log.i(r3, r7)     // Catch: java.lang.Throwable -> Lcb
                Lba:
                    if (r0 == 0) goto Lc4
                    com.google.android.music.dial.DialDevice$SessionCallbackInfo r7 = r2
                    java.util.concurrent.CountDownLatch r7 = r7.mLatch
                    r7.countDown()
                    goto Lca
                Lc4:
                    com.google.android.music.dial.DialDevice$SessionCallbackInfo r7 = r2
                    r7.forceLatchCountdownToZero()
                Lca:
                    return
                Lcb:
                    r7 = move-exception
                Lcc:
                    if (r0 == 0) goto Ld6
                    com.google.android.music.dial.DialDevice$SessionCallbackInfo r0 = r2
                    java.util.concurrent.CountDownLatch r0 = r0.mLatch
                    r0.countDown()
                    goto Ldb
                Ld6:
                    com.google.android.music.dial.DialDevice$SessionCallbackInfo r0 = r2
                    r0.forceLatchCountdownToZero()
                Ldb:
                    goto Ldd
                Ldc:
                    throw r7
                Ldd:
                    goto Ldc
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.dial.DialDevice.AnonymousClass9.onResultReceived(com.google.android.music.dial.model.GenericDialEvent):void");
            }

            @Override // com.google.android.music.dial.DialDevice.SmartSpeakerCallback
            public void onError(String error) {
                try {
                    DialDevice.this.logCastSenderEventInfoWithStatus(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.JOIN_RECEIVER_SESSION, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.LOCAL_ERROR, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.newBuilder().setMessage(error).build());
                    String valueOf = String.valueOf(error);
                    Log.e("DIAL:DialDevice", valueOf.length() != 0 ? "Error running JoinOrCreateSession command: ".concat(valueOf) : new String("Error running JoinOrCreateSession command: "));
                } finally {
                    sessionCallbackInfo.forceLatchCountdownToZero();
                }
            }
        };
        JoinOrCreateSessionCommandJson newJoinOrCreateSessionCommand = this.mCommandFactory.newJoinOrCreateSessionCommand();
        try {
            sendCommand(socket, newJoinOrCreateSessionCommand, smartSpeakerCallback, false);
            logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.JOIN_RECEIVER_SESSION, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.SENT);
            long joinOrCreateSessionResponseDeadlineMillis = Utils.getJoinOrCreateSessionResponseDeadlineMillis(this.mContext);
            try {
                if (sessionCallbackInfo.mLatch.await(joinOrCreateSessionResponseDeadlineMillis, TimeUnit.MILLISECONDS)) {
                    if (LOGV) {
                        Log.v("DIAL:DialDevice", "JoinOrCreateSession completed");
                    }
                    if (sessionCallbackInfo.mShouldPromptUserToKickOutSession) {
                        if (LOGV) {
                            Log.v("DIAL:DialDevice", "Prompting user to kick out in progress session");
                        }
                        this.mIsWaitingForKickOutDecision = true;
                        teardownSocket(socket, false);
                        callListenersOnSessionInProgress();
                    } else if (!TextUtils.isEmpty(sessionCallbackInfo.mSessionId)) {
                        setSessionId(sessionCallbackInfo.mSessionId);
                        callListenersOnMessageReceived(this.mRouteId, sessionCallbackInfo.mEvent);
                        return;
                    } else {
                        Log.e("DIAL:DialDevice", "JoinOrCreateSession - session ID is still null.");
                    }
                } else {
                    Log.e("DIAL:DialDevice", String.format("JoinOrCreateSession command timed out after %d ms", Long.valueOf(joinOrCreateSessionResponseDeadlineMillis)));
                }
            } catch (InterruptedException e) {
                Log.e("DIAL:DialDevice", "latch.await interrupted during JoinOrCreateSession", e);
            }
            if (!sessionCallbackInfo.mShouldPromptUserToKickOutSession) {
                callListenersOnError(this.mRouteId, Listener.Error.JOIN_OR_CREATE_SESSION);
            }
        } catch (MalformedDialCommandException e2) {
            String valueOf = String.valueOf(newJoinOrCreateSessionCommand);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
            sb.append("Malformed command ");
            sb.append(valueOf);
            Log.e("DIAL:DialDevice", sb.toString(), e2);
        }
    }

    private WebSocket createWebSocket(Uri appUrl, int connectionTimeout, WebSocket.Listener listener) throws IOException {
        WebSocket webSocket = new WebSocket(this.mContext, appUrl.buildUpon().scheme(Utils.getHttpSchemeForApplicationUrl(appUrl)).encodedPath(null).build().toString(), "");
        webSocket.setListener(listener);
        webSocket.connect(appUrl, connectionTimeout);
        return webSocket;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void teardownSocket(WebSocket socket, boolean hardDisconnect) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", String.format("teardownSocket %s hardDisconnect %b", this.mRemoteDeviceInfo, Boolean.valueOf(hardDisconnect)));
        }
        if (socket != null) {
            if (socket == this.mSocket) {
                stopReceiverPeriodicHealthCheck();
                if (HEALTH_LOGV) {
                    Log.v("DIAL:DialDevice", "Stopped health check on socket that is being disconnected");
                }
            }
            try {
                if (hardDisconnect) {
                    this.mShouldAutoReconnect = false;
                } else {
                    socket.clearListener();
                }
                socket.disconnect();
            } catch (IOException e) {
                String valueOf = String.valueOf(this.mRouteId);
                Log.e("DIAL:DialDevice", valueOf.length() != 0 ? "Error closing web socket for route ".concat(valueOf) : new String("Error closing web socket for route "));
            }
        } else if (hardDisconnect) {
            this.mCommandHandler.sendEmptyMessage(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendMessage(WebSocket socket, String payload) {
        if (LOGV) {
            Log.v("DIAL:DialDevice", String.format("sendMessage:\n%s\n", payload));
        }
        try {
            socket.sendMessage(payload);
            return true;
        } catch (IOException e) {
            Log.e("DIAL:DialDevice", "Error sending message on web socket");
            return false;
        } catch (IllegalStateException e2) {
            Log.e("DIAL:DialDevice", "Error sending message.  Channel has become disconnected");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callListenersOnMessageReceived(String routeId, GenericDialEvent message) {
        synchronized (this.mListeners) {
            if (this.mListenersSuspended) {
                if (LOGV) {
                    String valueOf = String.valueOf(message.toString());
                    Log.v("DIAL:DialDevice", valueOf.length() != 0 ? "Listeners are suspended. Not calling onMessageReceived with: ".concat(valueOf) : new String("Listeners are suspended. Not calling onMessageReceived with: "));
                }
                return;
            }
            for (int size = this.mListeners.size() - 1; size >= 0; size--) {
                this.mListeners.get(size).onMessageReceived(routeId, message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callListenersOnError(String routeId, Listener.Error error) {
        synchronized (this.mListeners) {
            if (this.mListenersSuspended) {
                if (LOGV) {
                    String valueOf = String.valueOf(error.name());
                    Log.v("DIAL:DialDevice", valueOf.length() != 0 ? "Listeners are suspended. Not calling onError with: ".concat(valueOf) : new String("Listeners are suspended. Not calling onError with: "));
                }
                return;
            }
            for (int size = this.mListeners.size() - 1; size >= 0; size--) {
                this.mListeners.get(size).onError(routeId, error);
            }
        }
    }

    private void callListenersOnSessionInProgress() {
        synchronized (this.mListeners) {
            if (this.mListenersSuspended) {
                if (LOGV) {
                    Log.v("DIAL:DialDevice", "Listeners are suspended. Not calling onSessionInProgress");
                }
                return;
            }
            for (int size = this.mListeners.size() - 1; size >= 0; size--) {
                this.mListeners.get(size).onSessionInProgress();
            }
        }
    }

    private void runHealthCheck() {
        WebSocket webSocket = this.mSocket;
        if (webSocket != null && webSocket.isConnected()) {
            try {
                this.mSocket.writePing();
                if (Utils.isDebugToastEnabled(this.mContext)) {
                    Utils.showToast(this.mContext, "Ping");
                }
                int connectionHealthCheckIntervalMillis = Utils.getConnectionHealthCheckIntervalMillis(this.mContext);
                this.mCommandHandler.sendEmptyMessageDelayed(1, connectionHealthCheckIntervalMillis);
                if (HEALTH_LOGV) {
                    Log.v("DIAL:DialDevice", String.format("Wrote Ping.  Scheduled check for Pong in %d ms.", Integer.valueOf(connectionHealthCheckIntervalMillis)));
                }
            } catch (IOException e) {
                Log.e("DIAL:DialDevice", "Error writing Ping to receiver.", e);
            }
        } else if (HEALTH_LOGV) {
            Log.v("DIAL:DialDevice", "mSocket is null.  runHealthCheck no op.");
        }
    }

    private void handlePeriodicHealthCheck() {
        WebSocket webSocket = this.mSocket;
        if (webSocket != null && webSocket.isConnected()) {
            if (this.mSocket.isReceiverAlive()) {
                if (HEALTH_LOGV) {
                    Log.v("DIAL:DialDevice", "Receiver is alive.");
                }
                if (Utils.isDebugToastEnabled(this.mContext)) {
                    Utils.showToast(this.mContext, "Pong");
                }
                if (this.mFailedPings > 0) {
                    this.mLocalBroadcastManager.sendBroadcast(DialMediaRouteProvider.Intents.createMarkRouteAsConnectedIntent(this.mRouteId));
                }
                this.mFailedPings = 0;
                runHealthCheck();
                return;
            }
            this.mFailedPings++;
            int connectionMaxHealthCheckFailures = Utils.getConnectionMaxHealthCheckFailures(this.mContext);
            if (HEALTH_LOGV) {
                Log.v("DIAL:DialDevice", String.format("Receiver pings failed %d/%d time(s).", Integer.valueOf(this.mFailedPings), Integer.valueOf(connectionMaxHealthCheckFailures)));
            }
            if (this.mFailedPings >= connectionMaxHealthCheckFailures) {
                if (Utils.isDebugToastEnabled(this.mContext)) {
                    Utils.showToast(this.mContext, "All pings failed");
                }
                Log.e("DIAL:DialDevice", "All receiver health checks failed.  Tearing down connection");
                if (LOGV) {
                    Log.v("DIAL:DialDevice", "Tearing down hard in handlePeriodicHealthCheck()");
                }
                teardownSocket(this.mSocket, true);
                this.mSocket = null;
                this.mFailedPings = 0;
                return;
            }
            if (HEALTH_LOGV) {
                Log.v("DIAL:DialDevice", "Ping failed.  Retrying receiver health check.");
            }
            this.mLocalBroadcastManager.sendBroadcast(DialMediaRouteProvider.Intents.createMarkRouteAsConnectingIntent(this.mRouteId));
            runHealthCheck();
        } else if (HEALTH_LOGV) {
            Log.v("DIAL:DialDevice", "mSocket is null.  handlePeriodicHealthCheck no op.");
        }
    }

    public CastSenderEventInfoBuilder newCastSenderEventInfoBaseBuilder(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType) {
        return new CastSenderEventInfoBuilder().setEventType(eventType).setReceiverType(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType.SMART_SPEAKER).setRouteInfo(getRouteInfo());
    }

    public void logCastSenderEventInfo(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState eventState) {
        this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder(eventType).setEventState(eventState).build());
    }

    public void logCastSenderEventInfoWithStatus(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState eventState, PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus status) {
        this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder(eventType).setEventState(eventState).setSmartSpeakerStatus(status).build());
    }

    public void logSessionTearDown(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus status) {
        this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType.TEAR_DOWN_SESSION).setSmartSpeakerStatus(status).build());
    }

    private void logSocketConnectionError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType, int error) {
        if (error != 0) {
            CastSenderEventInfoBuilder newCastSenderEventInfoBaseBuilder = newCastSenderEventInfoBaseBuilder(eventType);
            PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.Builder code = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status.newBuilder().setCode(getSmartSpeakerStatusCodeForWebSocketError(error).getNumber());
            if (code.getCode() == 1) {
                newCastSenderEventInfoBaseBuilder.setUnrecognizedSmartSpeakerStatusCode(String.valueOf(error));
            }
            this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder.setConnectionResult(code.build()).setEventState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.FAILED).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logCastSessionError(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType, String errorCode, String errorReason) {
        CastSenderEventInfoBuilder newCastSenderEventInfoBaseBuilder = newCastSenderEventInfoBaseBuilder(eventType);
        PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.Builder message = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus.newBuilder().setMessage(errorReason);
        try {
            message.setCode(getSmartSpeakerStatusCodeForSessionState(SessionState.fromString(errorCode)));
        } catch (IllegalArgumentException e) {
            message.setCode(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatusCode.UNRECOGNIZED_SMART_SPEAKER_STATUS);
            newCastSenderEventInfoBaseBuilder.setUnrecognizedSmartSpeakerStatusCode(errorCode);
        }
        this.mEventLogger.logCastSenderEventInfo(newCastSenderEventInfoBaseBuilder.setEventState(PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState.FAILED).setSmartSpeakerStatus(message.build()).build());
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo getRouteInfo() {
        PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo.Builder newBuilder = PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo.newBuilder();
        MediaRouter.RouteInfo routeInfo = this.mRouteInfo;
        if (routeInfo != null) {
            if (routeInfo.getName() != null) {
                newBuilder.setRouteName(this.mRouteInfo.getName());
            }
            if (this.mRouteInfo.getId() != null) {
                newBuilder.setRouteId(this.mRouteInfo.getId());
            }
        }
        String str = this.mAppContext;
        if (str != null) {
            newBuilder.setAppContext(str);
        }
        String str2 = this.mSessionId;
        if (str2 != null) {
            newBuilder.setSessionId(str2);
        }
        return newBuilder.setAppId("com.google.RemoteSonosReceiver").build();
    }
}
