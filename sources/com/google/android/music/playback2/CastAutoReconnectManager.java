package com.google.android.music.playback2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.music.cast.CastNotificationLifecycle;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.mediarouter.MediaRouterClient;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class CastAutoReconnectManager {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CAST);
    private BroadcastReceiver mBroadcastReceiver;
    private final Callback mCallback;
    private CastNotificationLifecycle mCastNotificationLifecycle;
    private final CastNotificationLifecycle.Callback mCastNotificationLifecycleCallback = new CastNotificationLifecycle.Callback() { // from class: com.google.android.music.playback2.CastAutoReconnectManager.1
        @Override // com.google.android.music.cast.CastNotificationLifecycle.Callback
        public void onStateChanged(CastNotificationLifecycle.NotificationState state) {
            CastAutoReconnectManager.this.sendNotificationIntent(state);
            CastAutoReconnectManager.this.mCallback.onStateChanged(state);
        }

        @Override // com.google.android.music.cast.CastNotificationLifecycle.Callback
        public void onTimeRemainingInStateChanged(CastNotificationLifecycle.NotificationState state, long timeRemainingMillis) {
        }
    };
    private final Context mContext;
    private MediaRouterClient mMediaRouterClient;
    private CastReconnectState mReloadedState;

    /* loaded from: classes2.dex */
    public interface Callback {
        void onStateChanged(CastNotificationLifecycle.NotificationState state);
    }

    /* loaded from: classes2.dex */
    public static class CastReconnectState {
        String mRouteId;
        String mRouteName;
        long mRoutePersistedTimeMillis = 0;
        String mSessionId;
    }

    public CastAutoReconnectManager(Context context, MediaRouterClient mediaRouterClient, Callback callback) {
        this.mContext = context;
        this.mMediaRouterClient = mediaRouterClient;
        this.mCallback = callback;
        this.mCastNotificationLifecycle = new CastNotificationLifecycle(this.mContext, this.mCastNotificationLifecycleCallback);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.music.useractiononroutedisconnectedprompt");
        intentFilter.addAction("com.google.android.music.useractiononroutereconnectingprompt");
        LifecycleLoggedBroadcastReceiver cloudQueuePromptReceiver = getCloudQueuePromptReceiver();
        this.mBroadcastReceiver = cloudQueuePromptReceiver;
        this.mContext.registerReceiver(cloudQueuePromptReceiver, intentFilter);
    }

    public void reloadCastAutoReconnectPreferences(SharedPreferences preferences) {
        CastReconnectState castReconnectState = new CastReconnectState();
        this.mReloadedState = castReconnectState;
        castReconnectState.mRouteId = preferences.getString("routeId", null);
        this.mReloadedState.mRouteName = preferences.getString("routeName", null);
        this.mReloadedState.mSessionId = preferences.getString("sessionId", null);
        this.mReloadedState.mRoutePersistedTimeMillis = preferences.getLong("routePersistedTimeMillis", 0L);
    }

    public CastReconnectState getReloadedCastReconnectState() {
        return this.mReloadedState;
    }

    public boolean shouldStartReconnectScan(CastReconnectState state) {
        long currentTimeMillis = System.currentTimeMillis() - state.mRoutePersistedTimeMillis;
        long routeReconnectTimeoutMillis = CastUtils.getRouteReconnectTimeoutMillis(this.mContext);
        if (currentTimeMillis >= 0 && !TextUtils.isEmpty(state.mRouteId) && !TextUtils.isEmpty(state.mSessionId) && currentTimeMillis < routeReconnectTimeoutMillis) {
            return true;
        }
        return false;
    }

    public void initCastNotificationLifecycle(CastReconnectState state) {
        long currentTimeMillis = System.currentTimeMillis() - state.mRoutePersistedTimeMillis;
        if (!TextUtils.isEmpty(state.mRouteName) && currentTimeMillis >= 0) {
            this.mCastNotificationLifecycle.setStateBasedOnTimeSinceLastCasting(state.mRouteName, currentTimeMillis);
        }
    }

    public void clearRouteInfoFromPreferences() {
        if (LOGV) {
            Log.v("CastAutoReconnectManager", "clearRouteInfoFromPreferences");
        }
        SharedPreferences.Editor edit = this.mContext.getSharedPreferences("Music", 0).edit();
        edit.remove("routeId");
        edit.remove("routeName");
        edit.remove("routePersistedTimeMillis");
        edit.remove("sessionId");
        edit.apply();
    }

    public void saveRouteInfoToPreferences(final String routeId, final String sessionId, final String routeName) {
        if (LOGV) {
            String valueOf = String.valueOf(routeName);
            Log.v("CastAutoReconnectManager", valueOf.length() != 0 ? "saveRouteInfoToPreferences - routeName : ".concat(valueOf) : new String("saveRouteInfoToPreferences - routeName : "));
        }
        SharedPreferences.Editor edit = this.mContext.getSharedPreferences("Music", 0).edit();
        edit.putString("routeId", routeId);
        edit.putString("routeName", routeName);
        edit.putLong("routePersistedTimeMillis", System.currentTimeMillis());
        edit.putString("sessionId", sessionId);
        edit.apply();
    }

    public void startReconnectScan(CastReconnectState state) {
        this.mMediaRouterClient.startReconnectScan(state.mRouteId, state.mRouteName, state.mRoutePersistedTimeMillis);
    }

    public void startReconnectScan(String routeId, String routeName) {
        this.mMediaRouterClient.startReconnectScan(routeId, routeName, CastUtils.getRouteReconnectTimeoutMillis(this.mContext));
    }

    public void stopReconnectScan() {
        stopReconnectScan(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopReconnectScan(boolean userExplicitAction) {
        this.mReloadedState = new CastReconnectState();
        this.mMediaRouterClient.stopReconnectScan(userExplicitAction);
        this.mCastNotificationLifecycle.clearReconnectingRoute();
    }

    public CastNotificationLifecycle.NotificationState getCastNotificationState() {
        return this.mCastNotificationLifecycle.getNotificationState();
    }

    public boolean isReconnecting() {
        return getCastNotificationState().getState() == CastNotificationLifecycle.State.RECONNECTING;
    }

    public void onMediaRouteReconnectionEvent(String routeName, MediaRouterClient.ScanEvent event) {
        int i = AnonymousClass3.$SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClient$ScanEvent[event.ordinal()];
        if (i == 1) {
            this.mCastNotificationLifecycle.setReconnectingRoute(routeName);
        } else if (i == 2 || i == 3) {
            this.mCastNotificationLifecycle.clearReconnectingRoute();
            clearRouteInfoFromPreferences();
        } else if (i == 4) {
            this.mCastNotificationLifecycle.reconnectTimeout();
            clearRouteInfoFromPreferences();
        } else {
            String valueOf = String.valueOf(event);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 42);
            sb.append("Received unknown reconnection scan event: ");
            sb.append(valueOf);
            Log.e("CastAutoReconnectManager", sb.toString());
        }
    }

    public void onDestroy() {
        this.mCastNotificationLifecycle.onDestroy();
        this.mContext.unregisterReceiver(this.mBroadcastReceiver);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.playback2.CastAutoReconnectManager$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClient$ScanEvent;

        static {
            int[] iArr = new int[CastNotificationLifecycle.State.values().length];
            $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State = iArr;
            try {
                iArr[CastNotificationLifecycle.State.RECONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State[CastNotificationLifecycle.State.DISCONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State[CastNotificationLifecycle.State.INACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            int[] iArr2 = new int[MediaRouterClient.ScanEvent.values().length];
            $SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClient$ScanEvent = iArr2;
            try {
                iArr2[MediaRouterClient.ScanEvent.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClient$ScanEvent[MediaRouterClient.ScanEvent.SUCCEEDED.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClient$ScanEvent[MediaRouterClient.ScanEvent.CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClient$ScanEvent[MediaRouterClient.ScanEvent.TIMED_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendNotificationIntent(CastNotificationLifecycle.NotificationState state) {
        int i = AnonymousClass3.$SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State[state.getState().ordinal()];
        if (i == 1) {
            sendCloudQueuePromptIntent("com.google.android.music.routereconnectingprompt", state.getRouteName());
            return true;
        } else if (i == 2) {
            sendCloudQueuePromptIntent("com.google.android.music.routedisconnectedprompt", state.getRouteName());
            this.mMediaRouterClient.stopReconnectScan(false);
            return true;
        } else if (i != 3) {
            return false;
        } else {
            sendCloudQueuePromptIntent("com.google.android.music.cancelrouteprompts", state.getRouteName());
            this.mMediaRouterClient.stopReconnectScan(false);
            return true;
        }
    }

    private void sendCloudQueuePromptIntent(String intentType, Optional<String> routeName) {
        Intent intent = new Intent(intentType);
        if (routeName.isPresent()) {
            intent.putExtra("remoteDeviceName", routeName.get());
        }
        this.mContext.sendBroadcast(intent);
    }

    private LifecycleLoggedBroadcastReceiver getCloudQueuePromptReceiver() {
        return new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.playback2.CastAutoReconnectManager.2
            @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                super.onReceive(context, intent);
                String action = intent.getAction();
                if (CastAutoReconnectManager.LOGV) {
                    String valueOf = String.valueOf(action);
                    Log.i("CastAutoReconnectManager", valueOf.length() != 0 ? "Received intent: ".concat(valueOf) : new String("Received intent: "));
                }
                if ("com.google.android.music.useractiononroutedisconnectedprompt".equals(action)) {
                    CastAutoReconnectManager.this.mCastNotificationLifecycle.setStateToBeAcknowledged();
                    CastAutoReconnectManager.this.mCastNotificationLifecycle.dismiss();
                } else if ("com.google.android.music.useractiononroutereconnectingprompt".equals(action)) {
                    if (intent.hasExtra("clearCQPrompt")) {
                        boolean booleanExtra = intent.getBooleanExtra("clearCQPrompt", false);
                        CastAutoReconnectManager.this.mCastNotificationLifecycle.setStateToBeAcknowledged();
                        if (booleanExtra) {
                            CastAutoReconnectManager.this.stopReconnectScan(true);
                            return;
                        } else {
                            CastAutoReconnectManager.this.mCallback.onStateChanged(CastAutoReconnectManager.this.getCastNotificationState());
                            return;
                        }
                    }
                    Log.e("CastAutoReconnectManager", "Did not Receive user action on the route reconnecting prompt");
                } else {
                    String valueOf2 = String.valueOf(action);
                    Log.e("CastAutoReconnectManager", valueOf2.length() != 0 ? "Received unknown intent: ".concat(valueOf2) : new String("Received unknown intent: "));
                }
            }
        };
    }
}
