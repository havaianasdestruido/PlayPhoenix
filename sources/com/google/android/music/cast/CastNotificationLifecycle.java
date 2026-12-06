package com.google.android.music.cast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public class CastNotificationLifecycle extends Handler {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CAST_RECONNECT);
    private final Callback mCallback;
    private final Context mContext;
    private final Receiver mReceiver;
    private Optional<String> mRouteName;
    private Optional<Long> mStartedAtMillis;
    private State mState;
    private long mStateAcknowledgedAtMillis;
    private boolean mStateHasBeenAcknowledged;

    /* loaded from: classes.dex */
    public interface Callback {
        void onStateChanged(NotificationState state);

        void onTimeRemainingInStateChanged(NotificationState state, long timeRemainingMillis);
    }

    /* loaded from: classes.dex */
    public enum State {
        WAITING,
        INACTIVE,
        RECONNECTING,
        DISCONNECTED,
        DISMISSED
    }

    /* loaded from: classes.dex */
    public static class NotificationState {
        private final Optional<String> mRouteName;
        private final State mState;
        private final boolean mStateHasBeenAcknowledged;

        public NotificationState(State state, Optional<String> routeName, boolean stateHasBeenAcknowledged) {
            this.mState = (State) Preconditions.checkNotNull(state);
            this.mRouteName = (Optional) Preconditions.checkNotNull(routeName);
            this.mStateHasBeenAcknowledged = stateHasBeenAcknowledged;
        }

        public boolean shouldShowNotification() {
            return (this.mState == State.RECONNECTING || this.mState == State.DISCONNECTED) && this.mRouteName.isPresent();
        }

        public State getState() {
            return this.mState;
        }

        public Optional<String> getRouteName() {
            return this.mRouteName;
        }

        public boolean isAcknowledged() {
            return this.mStateHasBeenAcknowledged;
        }

        public String toString() {
            return "[" + this.mState + ", " + this.mRouteName + ", " + this.mStateHasBeenAcknowledged + "]";
        }
    }

    /* loaded from: classes.dex */
    private class Receiver extends BroadcastReceiver {
        private Receiver() {
        }

        /* synthetic */ Receiver(CastNotificationLifecycle castNotificationLifecycle, AnonymousClass1 anonymousClass1) {
            this();
        }

        public void register(Context context) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            context.registerReceiver(this, intentFilter);
        }

        public void unregister(Context context) {
            context.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                CastNotificationLifecycle.this.onScreenOn();
            }
        }
    }

    public CastNotificationLifecycle(Context context, Callback callback) {
        super(Looper.getMainLooper());
        this.mContext = (Context) Preconditions.checkNotNull(context);
        this.mCallback = (Callback) Preconditions.checkNotNull(callback);
        this.mReceiver = new Receiver(this, null);
        this.mState = State.INACTIVE;
        this.mRouteName = Optional.absent();
        this.mStateHasBeenAcknowledged = false;
        this.mStateAcknowledgedAtMillis = 0L;
        this.mStartedAtMillis = Optional.absent();
        this.mReceiver.register(this.mContext);
    }

    public void onDestroy() {
        this.mReceiver.unregister(this.mContext);
    }

    public synchronized void setReconnectingRoute(String routeName) {
        if (LOGV) {
            String valueOf = String.valueOf(routeName);
            Log.i("CastNotification", valueOf.length() != 0 ? "setReconnectingRoute: ".concat(valueOf) : new String("setReconnectingRoute: "));
        }
        if (TextUtils.isEmpty(routeName)) {
            routeName = "";
        }
        this.mRouteName = Optional.of(routeName);
        this.mStartedAtMillis = Optional.of(Long.valueOf(SystemClock.elapsedRealtime()));
        stopTimeouts();
        long reconnectNotificationDelayMillis = CastUtils.getReconnectNotificationDelayMillis(this.mContext);
        if (reconnectNotificationDelayMillis > 0) {
            setState(State.WAITING);
            sendEmptyMessageDelayed(1, reconnectNotificationDelayMillis);
            return;
        }
        startReconnecting();
    }

    public synchronized void setStateBasedOnTimeSinceLastCasting(String routeName, long timeSinceLastCastingMillis) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(String.valueOf(routeName).length() + 59);
            sb.append("setStateBasedOnTimeSinceLastCasting: ");
            sb.append(routeName);
            sb.append(", ");
            sb.append(timeSinceLastCastingMillis);
            Log.i("CastNotification", sb.toString());
        }
        setStateBasedOnTimeSinceLastCastingImpl(routeName, timeSinceLastCastingMillis);
    }

    private long setStateBasedOnTimeSinceLastCastingImpl(String routeName, long timeSinceLastCastingMillis) {
        State state;
        long reconnectNotificationDelayMillis = CastUtils.getReconnectNotificationDelayMillis(this.mContext);
        long routeReconnectTimeoutMillis = CastUtils.getRouteReconnectTimeoutMillis(this.mContext) + reconnectNotificationDelayMillis;
        long disconnectTimeoutMillis = CastUtils.getDisconnectTimeoutMillis(this.mContext) + routeReconnectTimeoutMillis;
        if (timeSinceLastCastingMillis < reconnectNotificationDelayMillis) {
            state = State.WAITING;
        } else if (timeSinceLastCastingMillis < routeReconnectTimeoutMillis) {
            state = State.RECONNECTING;
        } else if (timeSinceLastCastingMillis < disconnectTimeoutMillis) {
            state = State.DISCONNECTED;
        } else {
            state = State.DISMISSED;
        }
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State[state.ordinal()];
        long j = 0;
        int i2 = 0;
        boolean z = true;
        if (i == 1) {
            this.mRouteName = Optional.of(routeName);
            i2 = 1;
        } else if (i == 2) {
            this.mRouteName = Optional.of(routeName);
            reconnectNotificationDelayMillis = routeReconnectTimeoutMillis;
            i2 = 2;
        } else if (i == 3) {
            this.mRouteName = Optional.of(routeName);
            reconnectNotificationDelayMillis = disconnectTimeoutMillis;
            i2 = 3;
        } else {
            if (i == 4) {
                this.mRouteName = Optional.absent();
            }
            reconnectNotificationDelayMillis = 0;
            z = false;
        }
        stopTimeouts();
        setState(state);
        if (z) {
            j = reconnectNotificationDelayMillis - timeSinceLastCastingMillis;
            if (LOGV) {
                StringBuilder sb = new StringBuilder(51);
                sb.append("Sending message ");
                sb.append(i2);
                sb.append(" in ");
                sb.append(j);
                Log.i("CastNotification", sb.toString());
            }
            sendEmptyMessageDelayed(i2, j);
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.cast.CastNotificationLifecycle$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State = iArr;
            try {
                iArr[State.WAITING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State[State.RECONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State[State.DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State[State.DISMISSED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onScreenOn() {
        if (this.mStartedAtMillis.isPresent() && this.mRouteName.isPresent()) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.mStartedAtMillis.get().longValue();
            if (elapsedRealtime <= 0) {
                return;
            }
            long stateBasedOnTimeSinceLastCastingImpl = setStateBasedOnTimeSinceLastCastingImpl(this.mRouteName.get(), elapsedRealtime);
            if (stateBasedOnTimeSinceLastCastingImpl > 0) {
                this.mCallback.onTimeRemainingInStateChanged(getNotificationState(), stateBasedOnTimeSinceLastCastingImpl);
            }
        }
    }

    private void startReconnecting() {
        if (LOGV) {
            Log.i("CastNotification", "startReconnecting");
        }
        stopTimeouts();
        setState(State.RECONNECTING);
        long routeReconnectTimeoutMillis = CastUtils.getRouteReconnectTimeoutMillis(this.mContext);
        if (routeReconnectTimeoutMillis > 0) {
            sendEmptyMessageDelayed(2, routeReconnectTimeoutMillis);
        }
    }

    public synchronized void clearReconnectingRoute() {
        if (LOGV) {
            Log.i("CastNotification", "clearReconnectingRoute");
        }
        this.mRouteName = Optional.absent();
        this.mStartedAtMillis = Optional.absent();
        stopTimeouts();
        setState(State.INACTIVE);
    }

    public void dismiss() {
        sendEmptyMessage(4);
    }

    public void reconnectTimeout() {
        sendEmptyMessage(2);
    }

    @Override // android.os.Handler
    public synchronized void handleMessage(Message msg) {
        int i = msg.what;
        if (i == 1) {
            handleWaitTimeout();
        } else if (i == 2) {
            handleReconnectTimeout();
        } else if (i == 3) {
            handleDisconnectTimeout();
        } else if (i == 4) {
            handleDismiss();
        }
    }

    private void handleWaitTimeout() {
        if (LOGV) {
            Log.i("CastNotification", "handleWaitTimeout");
        }
        startReconnecting();
    }

    private void handleReconnectTimeout() {
        if (LOGV) {
            Log.i("CastNotification", "handleReconnectTimeout");
        }
        stopTimeouts();
        setState(State.DISCONNECTED);
        long disconnectTimeoutMillis = CastUtils.getDisconnectTimeoutMillis(this.mContext);
        if (disconnectTimeoutMillis > 0) {
            sendEmptyMessageDelayed(3, disconnectTimeoutMillis);
        }
    }

    private void handleDisconnectTimeout() {
        if (LOGV) {
            Log.i("CastNotification", "handleDisconnectTimeout");
        }
        stopTimeouts();
        setState(State.DISMISSED);
    }

    private void handleDismiss() {
        if (LOGV) {
            Log.i("CastNotification", "handleDismiss");
        }
        stopTimeouts();
        setState(State.DISMISSED);
    }

    private void stopTimeouts() {
        removeMessages(1);
        removeMessages(2);
        removeMessages(3);
    }

    private void setState(State state) {
        if (LOGV) {
            String valueOf = String.valueOf(this.mState);
            String valueOf2 = String.valueOf(state);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23 + String.valueOf(valueOf2).length());
            sb.append("Transitioning from ");
            sb.append(valueOf);
            sb.append(" to ");
            sb.append(valueOf2);
            Log.d("CastNotification", sb.toString());
        }
        if (this.mState != state) {
            this.mState = state;
            this.mStateHasBeenAcknowledged = false;
            this.mCallback.onStateChanged(getNotificationStateImpl());
        }
    }

    public synchronized NotificationState getNotificationState() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.mStateHasBeenAcknowledged && elapsedRealtime - this.mStateAcknowledgedAtMillis > CastUtils.getNotificationAckTimeoutMillis(this.mContext)) {
            if (LOGV) {
                Log.i("CastNotification", "Marking notification as unacknowledged.");
            }
            this.mStateHasBeenAcknowledged = false;
            this.mStateAcknowledgedAtMillis = 0L;
        }
        return getNotificationStateImpl();
    }

    private NotificationState getNotificationStateImpl() {
        return new NotificationState(this.mState, this.mRouteName, this.mStateHasBeenAcknowledged);
    }

    public synchronized void setStateToBeAcknowledged() {
        this.mStateHasBeenAcknowledged = true;
        this.mStateAcknowledgedAtMillis = SystemClock.elapsedRealtime();
    }
}
