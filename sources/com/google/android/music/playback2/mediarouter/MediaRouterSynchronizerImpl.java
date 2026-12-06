package com.google.android.music.playback2.mediarouter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.mediarouter.C$AutoValue_MediaRouterSynchronizerImpl_Payload;
import com.google.android.music.playback2.mediarouter.MediaRouterSynchronizer;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MediaRouterWrapper;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class MediaRouterSynchronizerImpl implements MediaRouterSynchronizer {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.MEDIA_ROUTER_CLIENT);
    private final BroadcastReceiverImpl mBroadcastReceiver;
    private MediaRouterSynchronizer.Callback mCallback;
    private final Clock mClock;
    private final Context mContext;
    private final HandlerImpl mHandler;
    private Optional<Long> mLastRequestStartedAtMillis;
    private final MediaRouterWrapper mMediaRouterWrapper;
    private final MediaRouterSynchronizer.Process mOtherProcess;
    private final MediaRouterSynchronizer.Process mProcess;
    private Optional<String> mRouteId;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum IntentState {
        REQUEST,
        RESPONSE
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class RouteUpdateRequest {
        String selectedRouteId;
        boolean shouldUpdateOtherProcess;

        RouteUpdateRequest() {
        }
    }

    public MediaRouterSynchronizerImpl(Context context, MediaRouterSynchronizer.Process process, Clock clock, MediaRouterWrapper mediaRouterWrapper, Looper looper) {
        this.mContext = (Context) Preconditions.checkNotNull(context);
        this.mProcess = (MediaRouterSynchronizer.Process) Preconditions.checkNotNull(process);
        this.mClock = (Clock) Preconditions.checkNotNull(clock);
        this.mMediaRouterWrapper = (MediaRouterWrapper) Preconditions.checkNotNull(mediaRouterWrapper);
        this.mHandler = new HandlerImpl((Looper) Preconditions.checkNotNull(looper));
        this.mOtherProcess = this.mProcess == MediaRouterSynchronizer.Process.MAIN ? MediaRouterSynchronizer.Process.UI : MediaRouterSynchronizer.Process.MAIN;
        this.mLastRequestStartedAtMillis = Optional.absent();
        this.mRouteId = Optional.absent();
        this.mBroadcastReceiver = new BroadcastReceiverImpl();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(getIncomingIntentAction("com.google.android.music.mediaroutersynchronizer.synchronizeroute.to.%s"));
        intentFilter.addAction(getIncomingIntentAction("com.google.android.music.mediaroutersynchronizer.updateroute.to.%s"));
        context.registerReceiver(this.mBroadcastReceiver, intentFilter);
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizer
    public void synchronize() {
        logv("synchronize");
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSendSynchronizeRequest() {
        long elapsedRealtimeInMilliseconds = this.mClock.elapsedRealtimeInMilliseconds();
        this.mLastRequestStartedAtMillis = Optional.of(Long.valueOf(elapsedRealtimeInMilliseconds));
        this.mContext.sendBroadcast(getIntent(getOutgoingIntentAction("com.google.android.music.mediaroutersynchronizer.synchronizeroute.to.%s"), Payload.newBuilder().setStartedAtMillis(elapsedRealtimeInMilliseconds).setIntentState(IntentState.REQUEST).build()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReceivedSynchronizeRequest(Payload payload) {
        Payload.Builder intentState = Payload.newBuilder().setStartedAtMillis(payload.getStartedAtMillis()).setIntentState(IntentState.RESPONSE);
        if (this.mRouteId.isPresent() && this.mRouteId.get().equals(this.mMediaRouterWrapper.getMediaRouter(this.mContext).getSelectedRoute().getId())) {
            intentState.setRouteId(this.mRouteId.get());
        }
        this.mContext.sendBroadcast(getIntent(getOutgoingIntentAction("com.google.android.music.mediaroutersynchronizer.synchronizeroute.to.%s"), intentState.build()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReceivedSynchronizeResponse(Payload payload) {
        if (!TextUtils.isEmpty(payload.getRouteId())) {
            invokeCallback(payload.getRouteId());
            this.mRouteId = Optional.of(payload.getRouteId());
            return;
        }
        this.mRouteId = Optional.of(this.mMediaRouterWrapper.getMediaRouter(this.mContext).getSelectedRoute().getId());
        if (this.mProcess.equals(MediaRouterSynchronizer.Process.UI)) {
            onRouteSelected(this.mMediaRouterWrapper.getMediaRouter(this.mContext).getSelectedRoute().getId(), true);
        }
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizer
    public void onRouteSelected(String routeId, boolean shouldUpdateOtherProcess) {
        Preconditions.checkNotNull(routeId);
        RouteUpdateRequest routeUpdateRequest = new RouteUpdateRequest();
        routeUpdateRequest.selectedRouteId = routeId;
        routeUpdateRequest.shouldUpdateOtherProcess = shouldUpdateOtherProcess;
        String valueOf = String.valueOf(routeId);
        logv(valueOf.length() != 0 ? "update: ".concat(valueOf) : new String("update: "));
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(2, routeUpdateRequest));
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizer
    public void tearDown() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mCallback = null;
        this.mContext.unregisterReceiver(this.mBroadcastReceiver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleRouteSelection(RouteUpdateRequest request) {
        this.mRouteId = Optional.of(request.selectedRouteId);
        if (!request.shouldUpdateOtherProcess) {
            return;
        }
        long elapsedRealtimeInMilliseconds = this.mClock.elapsedRealtimeInMilliseconds();
        this.mLastRequestStartedAtMillis = Optional.of(Long.valueOf(elapsedRealtimeInMilliseconds));
        this.mContext.sendBroadcast(getIntent(getOutgoingIntentAction("com.google.android.music.mediaroutersynchronizer.updateroute.to.%s"), Payload.newBuilder().setStartedAtMillis(elapsedRealtimeInMilliseconds).setIntentState(IntentState.REQUEST).setRouteId(request.selectedRouteId).build()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReceivedUpdateRequest(Payload payload) {
        if (TextUtils.isEmpty(payload.getRouteId())) {
            loge("Other process requested route update, but no route id specified.");
        } else {
            invokeCallback(payload.getRouteId());
        }
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizer
    public void setCallback(MediaRouterSynchronizer.Callback callback) {
        this.mCallback = (MediaRouterSynchronizer.Callback) Preconditions.checkNotNull(callback);
    }

    private void invokeCallback(String routeId) {
        MediaRouterSynchronizer.Callback callback = this.mCallback;
        if (callback != null) {
            callback.onRouteSelectionRequested(routeId);
        } else {
            loge("No callback registered");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getIncomingIntentAction(String actionFormat) {
        return String.format(actionFormat, this.mProcess.name().toLowerCase());
    }

    private String getOutgoingIntentAction(String actionFormat) {
        return String.format(actionFormat, this.mOtherProcess.name().toLowerCase());
    }

    private Intent getIntent(String action, Payload payload) {
        Intent intent = new Intent(action);
        IntentUtils.setParcelable(intent, "payload", payload);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logv(String s) {
        if (LOGV) {
            Log.v("MediaRouterClient", String.format("%s: %s", this.mProcess.name(), s));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loge(String s) {
        Log.e("MediaRouterClient", String.format("%s: %s", this.mProcess.name(), s));
    }

    /* loaded from: classes2.dex */
    private class BroadcastReceiverImpl extends BroadcastReceiver {
        private BroadcastReceiverImpl() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!intent.hasExtra("payload")) {
                MediaRouterSynchronizerImpl.this.loge("Received request without a payload.");
                return;
            }
            Payload payload = (Payload) IntentUtils.getParcelable(intent, "payload");
            if (MediaRouterSynchronizerImpl.this.mLastRequestStartedAtMillis.isPresent() && ((Long) MediaRouterSynchronizerImpl.this.mLastRequestStartedAtMillis.get()).longValue() > payload.getStartedAtMillis()) {
                MediaRouterSynchronizerImpl mediaRouterSynchronizerImpl = MediaRouterSynchronizerImpl.this;
                String action = intent.getAction();
                String valueOf = String.valueOf(payload);
                String valueOf2 = String.valueOf(MediaRouterSynchronizerImpl.this.mLastRequestStartedAtMillis.get());
                long startedAtMillis = payload.getStartedAtMillis();
                StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 107 + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length());
                sb.append("Ignoring intent: ");
                sb.append(action);
                sb.append(", payload=");
                sb.append(valueOf);
                sb.append(", lastRequestStartedAtMillis=");
                sb.append(valueOf2);
                sb.append(", intentRequestStartedAtMillis=");
                sb.append(startedAtMillis);
                mediaRouterSynchronizerImpl.logv(sb.toString());
                return;
            }
            MediaRouterSynchronizerImpl mediaRouterSynchronizerImpl2 = MediaRouterSynchronizerImpl.this;
            String action2 = intent.getAction();
            String valueOf3 = String.valueOf(payload);
            StringBuilder sb2 = new StringBuilder(String.valueOf(action2).length() + 29 + String.valueOf(valueOf3).length());
            sb2.append("Processing intent: ");
            sb2.append(action2);
            sb2.append(", payload=");
            sb2.append(valueOf3);
            mediaRouterSynchronizerImpl2.logv(sb2.toString());
            if (!intent.getAction().equals(MediaRouterSynchronizerImpl.this.getIncomingIntentAction("com.google.android.music.mediaroutersynchronizer.synchronizeroute.to.%s"))) {
                if (intent.getAction().equals(MediaRouterSynchronizerImpl.this.getIncomingIntentAction("com.google.android.music.mediaroutersynchronizer.updateroute.to.%s"))) {
                    if (payload.getIntentState() == IntentState.REQUEST) {
                        MediaRouterSynchronizerImpl.this.handleReceivedUpdateRequest(payload);
                    } else if (payload.getIntentState() == IntentState.RESPONSE) {
                        MediaRouterSynchronizerImpl.this.loge("Responses to update requests are not required.");
                    }
                }
            } else if (payload.getIntentState() == IntentState.REQUEST) {
                MediaRouterSynchronizerImpl.this.handleReceivedSynchronizeRequest(payload);
            } else if (payload.getIntentState() == IntentState.RESPONSE) {
                MediaRouterSynchronizerImpl.this.handleReceivedSynchronizeResponse(payload);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class HandlerImpl extends Handler {
        public HandlerImpl(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                MediaRouterSynchronizerImpl.this.handleSendSynchronizeRequest();
            } else if (i == 2) {
                MediaRouterSynchronizerImpl.this.handleRouteSelection((RouteUpdateRequest) message.obj);
            } else {
                MediaRouterSynchronizerImpl mediaRouterSynchronizerImpl = MediaRouterSynchronizerImpl.this;
                int i2 = message.what;
                StringBuilder sb = new StringBuilder(36);
                sb.append("Unknown handler message: ");
                sb.append(i2);
                mediaRouterSynchronizerImpl.loge(sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class Payload implements Parcelable {

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            public abstract Payload build();

            public abstract Builder setIntentState(IntentState intentState);

            public abstract Builder setRouteId(String routeId);

            public abstract Builder setStartedAtMillis(long startedAtMillis);
        }

        public abstract IntentState getIntentState();

        public abstract String getRouteId();

        public abstract long getStartedAtMillis();

        public static Builder newBuilder() {
            return new C$AutoValue_MediaRouterSynchronizerImpl_Payload.Builder();
        }

        public String toString() {
            long startedAtMillis = getStartedAtMillis();
            String valueOf = String.valueOf(getIntentState());
            String routeId = getRouteId();
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 60 + String.valueOf(routeId).length());
            sb.append("startedAtMillis=");
            sb.append(startedAtMillis);
            sb.append(", intentState=");
            sb.append(valueOf);
            sb.append(", routeId=");
            sb.append(routeId);
            return sb.toString();
        }
    }
}
