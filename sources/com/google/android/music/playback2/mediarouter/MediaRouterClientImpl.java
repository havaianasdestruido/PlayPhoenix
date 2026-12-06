package com.google.android.music.playback2.mediarouter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.cast.CastUtilsV2;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.mediarouter.AutoValue_MediaRouterClientImpl_RouteRequest;
import com.google.android.music.playback2.mediarouter.MediaRouterClient;
import com.google.android.music.playback2.mediarouter.MediaRouterSynchronizer;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MediaRouterWrapper;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.io.PrintWriter;
import java.util.List;

/* loaded from: classes2.dex */
public class MediaRouterClientImpl implements MediaRouterClient {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.MEDIA_ROUTER_CLIENT);
    private CastUtilsV2 mCastUtilsV2;
    private final Context mContext;
    private final HandlerImpl mHandler;
    private final MediaRouterSynchronizer mMediaRouterSynchronizer;
    private final MediaRouterWrapper mMediaRouterWrapper;
    private final MediaRouterCallbackImpl mMediaRouterCallback = new MediaRouterCallbackImpl(this, null);
    private ScanMode mScanMode = ScanMode.NONE;
    private Optional<RouteRequest> mActiveRouteRequest = Optional.absent();
    private Optional<MediaRouterClient.Callback> mCallback = Optional.absent();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum ScanMode {
        NONE,
        CONNECTING,
        RECONNECTING
    }

    public MediaRouterClientImpl(Context context, MediaRouterSynchronizer mediaRouterSynchronizer, MediaRouterWrapper mediaRouterWrapper, Looper looper, CastUtilsV2 castUtils) {
        this.mContext = (Context) Preconditions.checkNotNull(context);
        this.mMediaRouterSynchronizer = (MediaRouterSynchronizer) Preconditions.checkNotNull(mediaRouterSynchronizer);
        this.mMediaRouterWrapper = (MediaRouterWrapper) Preconditions.checkNotNull(mediaRouterWrapper);
        this.mHandler = new HandlerImpl((Looper) Preconditions.checkNotNull(looper));
        this.mCastUtilsV2 = (CastUtilsV2) Preconditions.checkNotNull(castUtils);
        this.mMediaRouterSynchronizer.setCallback(new MediaRouterSynchronizerCallbackImpl(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectRoute(String routeId, String routeName, boolean shouldUpdate) {
        Preconditions.checkArgument(!TextUtils.isEmpty(routeId));
        if (LOGV) {
            StringBuilder sb = new StringBuilder(String.valueOf(routeId).length() + 41);
            sb.append("selectRoute: routeId=");
            sb.append(routeId);
            sb.append(", shouldUpdate=");
            sb.append(shouldUpdate);
            Log.v("MediaRouterClient", sb.toString());
        }
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(1, RouteRequest.access$200().setRouteId(routeId).setRouteName(routeName).setShouldUpdate(shouldUpdate).setRequestTimeoutMillis(CastUtils.getRouteConnectTimeoutMillis(this.mContext)).build()));
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClient
    public void unSelectCurrentRoute(String routeId) {
        if (LOGV) {
            Log.v("MediaRouterClient", "unSelectCurrentRoute");
        }
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(2, routeId));
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClient
    public void startReconnectScan(String routeIdToReconnectTo, String routeNameToReconnectTo, long reconnectTimeoutMillis) {
        Preconditions.checkArgument(!TextUtils.isEmpty(routeIdToReconnectTo));
        if (LOGV) {
            String valueOf = String.valueOf(routeIdToReconnectTo);
            Log.v("MediaRouterClient", valueOf.length() != 0 ? "startReconnectScan: ".concat(valueOf) : new String("startReconnectScan: "));
        }
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(3, RouteRequest.access$200().setRouteId(routeIdToReconnectTo).setRouteName(routeNameToReconnectTo).setShouldUpdate(true).setRequestTimeoutMillis(reconnectTimeoutMillis).build()));
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClient
    public void stopReconnectScan(boolean userExplicitAction) {
        if (LOGV && this.mActiveRouteRequest.isPresent()) {
            Log.v("MediaRouterClient", "stopReconnectScan");
        }
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(4, Boolean.valueOf(userExplicitAction)));
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClient
    public void setCallback(MediaRouterClient.Callback callback) {
        if (LOGV) {
            Log.v("MediaRouterClient", "setCallback");
        }
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(7, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSetCallback(MediaRouterClient.Callback callback) {
        this.mCallback = Optional.of(callback);
        if (callback != null) {
            this.mMediaRouterSynchronizer.synchronize();
        }
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClient
    public void clearCallback() {
        if (LOGV) {
            Log.v("MediaRouterClient", "clearCallback");
        }
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(8));
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClient
    public void setRouteVolume(int newVolume) {
        if (LOGV) {
            Log.v("MediaRouterClient", "setRouteVolume");
        }
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(9, Integer.valueOf(newVolume)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSetVolume(Integer newVolume) {
        this.mMediaRouterWrapper.getMediaRouter(this.mContext).getSelectedRoute().requestSetVolume(newVolume.intValue());
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClient
    public void teardown() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mCallback = Optional.absent();
        this.mMediaRouterSynchronizer.tearDown();
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClient
    public void dump(PrintWriter writer) {
        writer.println("MediaRouterClient:");
        String valueOf = String.valueOf(this.mMediaRouterWrapper.getMediaRouter(this.mContext));
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
        sb.append("mMediaRouter=");
        sb.append(valueOf);
        writer.println(sb.toString());
        String valueOf2 = String.valueOf(this.mScanMode);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 10);
        sb2.append("mScanMode=");
        sb2.append(valueOf2);
        writer.println(sb2.toString());
        String valueOf3 = String.valueOf(this.mActiveRouteRequest);
        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 20);
        sb3.append("mActiveRouteRequest=");
        sb3.append(valueOf3);
        writer.println(sb3.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleClearCallback() {
        this.mCallback = Optional.absent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSelectRoute(RouteRequest routeRequest) {
        for (MediaRouter.RouteInfo routeInfo : this.mMediaRouterWrapper.getMediaRouter(this.mContext).getRoutes()) {
            if (routeInfo.getId().equals(routeRequest.getRouteId())) {
                if (LOGV) {
                    String valueOf = String.valueOf(CastUtils.getRouteInfoDebugString(routeInfo));
                    Log.v("MediaRouterClient", valueOf.length() != 0 ? "Immediate matching route found: ".concat(valueOf) : new String("Immediate matching route found: "));
                }
                selectDiscoveredRoute(routeInfo, routeRequest.getShouldUpdate(), ScanMode.CONNECTING, Boolean.valueOf(!routeInfo.isDefaultOrBluetooth()).booleanValue());
                return;
            }
        }
        startScanningForRoute(routeRequest, ScanMode.CONNECTING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUnSelectRoute(String routeToBeUnSelected) {
        MediaRouter mediaRouter = this.mMediaRouterWrapper.getMediaRouter(this.mContext);
        if (mediaRouter.getSelectedRoute().getId().equals(routeToBeUnSelected)) {
            mediaRouter.unselect(0);
            if (LOGV) {
                String valueOf = String.valueOf(routeToBeUnSelected);
                Log.v("MediaRouterClient", valueOf.length() != 0 ? "Route is unselected : ".concat(valueOf) : new String("Route is unselected : "));
            }
        }
        MediaRouter.RouteInfo selectedRoute = mediaRouter.getSelectedRoute();
        handleSelectRoute(RouteRequest.access$200().setRouteId(selectedRoute.getId()).setRouteName(selectedRoute.getName()).setRequestTimeoutMillis(CastUtils.getRouteConnectTimeoutMillis(this.mContext)).setShouldUpdate(true).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStopReconnectScan(Boolean userExplicitAction) {
        cancelScanning(userExplicitAction.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTimeOutScan() {
        timeOutScanning();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnRouteAdded(MediaRouter.RouteInfo route) {
        if (LOGV) {
            String valueOf = String.valueOf(CastUtils.getRouteInfoDebugString(route));
            Log.v("MediaRouterClient", valueOf.length() != 0 ? "handleOnRouteAdded: ".concat(valueOf) : new String("handleOnRouteAdded: "));
        }
        if (this.mScanMode == ScanMode.NONE || !this.mActiveRouteRequest.isPresent()) {
            stopScanning();
        } else if (route.getId().equals(this.mActiveRouteRequest.get().getRouteId())) {
            if (LOGV) {
                String valueOf2 = String.valueOf(CastUtils.getRouteInfoDebugString(route));
                Log.v("MediaRouterClient", valueOf2.length() != 0 ? "Delayed matching route found: ".concat(valueOf2) : new String("Delayed matching route found: "));
            }
            selectDiscoveredRoute(route, this.mActiveRouteRequest.get().getShouldUpdate(), this.mScanMode, true);
        }
    }

    private void selectDiscoveredRoute(MediaRouter.RouteInfo route, boolean shouldUpdate, ScanMode scanMode, boolean stopReconnectScan) {
        notifyScanEvent(route.getId(), route.getName(), scanMode, MediaRouterClient.ScanEvent.SUCCEEDED);
        if (stopReconnectScan) {
            stopScanning();
        }
        MediaRouter mediaRouter = this.mMediaRouterWrapper.getMediaRouter(this.mContext);
        if (!mediaRouter.getSelectedRoute().isDefaultOrBluetooth() || !route.isDefaultOrBluetooth()) {
            MediaRouter.RouteInfo selectedRoute = mediaRouter.getSelectedRoute();
            mediaRouter.selectRoute(route);
            if (LOGV) {
                String id = route.getId();
                String id2 = selectedRoute.getId();
                StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 47 + String.valueOf(id2).length());
                sb.append("Selected new route - New route : ");
                sb.append(id);
                sb.append(", Old route : ");
                sb.append(id2);
                Log.v("MediaRouterClient", sb.toString());
            }
        } else if (LOGV) {
            String id3 = mediaRouter.getSelectedRoute().getId();
            String id4 = route.getId();
            StringBuilder sb2 = new StringBuilder(String.valueOf(id3).length() + 129 + String.valueOf(id4).length());
            sb2.append("Explicit route selection is ignored as both current and new route are either default or bluetooth. Current route : ");
            sb2.append(id3);
            sb2.append(", New route : ");
            sb2.append(id4);
            Log.v("MediaRouterClient", sb2.toString());
        }
        this.mMediaRouterSynchronizer.onRouteSelected(route.getId(), shouldUpdate);
        if (this.mCallback.isPresent()) {
            this.mCallback.get().onRouteSelected(route);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startScanningForRoute(RouteRequest routeRequest, ScanMode mode) {
        if (LOGV) {
            String valueOf = String.valueOf(mode);
            String valueOf2 = String.valueOf(routeRequest);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30 + String.valueOf(valueOf2).length());
            sb.append("startScanningForRoute: mode=");
            sb.append(valueOf);
            sb.append(", ");
            sb.append(valueOf2);
            Log.v("MediaRouterClient", sb.toString());
        }
        cancelScanning(false);
        if (this.mScanMode == ScanMode.NONE) {
            this.mMediaRouterWrapper.getMediaRouter(this.mContext).addCallback(CastUtils.getMediaRouteSelector(this.mContext), this.mMediaRouterCallback, 1);
        }
        this.mActiveRouteRequest = Optional.of(routeRequest);
        this.mScanMode = mode;
        notifyScanEvent(routeRequest.getRouteId(), routeRequest.getRouteName(), this.mScanMode, MediaRouterClient.ScanEvent.STARTED);
        this.mHandler.sendEmptyMessageDelayed(10, this.mCastUtilsV2.getScanAvailableRouteDelayMillis(this.mContext));
        this.mHandler.sendEmptyMessageDelayed(5, routeRequest.getRequestTimeoutMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleScanAvailableRoutes() {
        Log.v("MediaRouterClient", "handleScanExistingRoute");
        MediaRouter mediaRouter = this.mMediaRouterWrapper.getMediaRouter(this.mContext);
        List<MediaRouter.RouteInfo> routes = mediaRouter.getRoutes();
        Optional<RouteRequest> optional = this.mActiveRouteRequest;
        if (optional.isPresent()) {
            for (MediaRouter.RouteInfo routeInfo : routes) {
                if (routeInfo.getId().equals(optional.get().getRouteId()) && routeInfo.isEnabled()) {
                    if (!mediaRouter.getSelectedRoute().getId().equals(routeInfo.getId())) {
                        selectDiscoveredRoute(routeInfo, optional.get().getShouldUpdate(), this.mScanMode, true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    private void timeOutScanning() {
        if (LOGV) {
            String valueOf = String.valueOf(this.mActiveRouteRequest.orNull());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
            sb.append("timeOutScanning: ");
            sb.append(valueOf);
            Log.v("MediaRouterClient", sb.toString());
        }
        if (this.mActiveRouteRequest.isPresent()) {
            RouteRequest routeRequest = this.mActiveRouteRequest.get();
            notifyScanEvent(routeRequest.getRouteId(), routeRequest.getRouteName(), this.mScanMode, MediaRouterClient.ScanEvent.TIMED_OUT);
        }
        stopScanning();
    }

    private void cancelScanning(boolean userExplicitAction) {
        if (LOGV && this.mActiveRouteRequest.isPresent()) {
            Log.v("MediaRouterClient", String.format("cancelScanning:  %s userExplicitAction: %s", this.mActiveRouteRequest.orNull(), Boolean.valueOf(userExplicitAction)));
        }
        if (this.mActiveRouteRequest.isPresent()) {
            String id = this.mMediaRouterWrapper.getMediaRouter(this.mContext).getSelectedRoute().getId();
            RouteRequest routeRequest = this.mActiveRouteRequest.get();
            notifyScanEvent(routeRequest.getRouteId(), routeRequest.getRouteName(), this.mScanMode, MediaRouterClient.ScanEvent.CANCELLED);
            if (userExplicitAction && id.equals(routeRequest.getRouteId())) {
                handleUnSelectRoute(id);
            }
            if (userExplicitAction || !id.equals(routeRequest.getRouteId())) {
                stopScanning();
            }
        }
    }

    private void stopScanning() {
        if (LOGV && this.mActiveRouteRequest.isPresent()) {
            String valueOf = String.valueOf(this.mActiveRouteRequest.orNull());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
            sb.append("stopScanning: ");
            sb.append(valueOf);
            Log.v("MediaRouterClient", sb.toString());
        }
        this.mActiveRouteRequest = Optional.absent();
        this.mScanMode = ScanMode.NONE;
        this.mMediaRouterWrapper.getMediaRouter(this.mContext).removeCallback(this.mMediaRouterCallback);
        this.mHandler.removeMessages(5);
        this.mHandler.removeMessages(10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.playback2.mediarouter.MediaRouterClientImpl$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClientImpl$ScanMode;

        static {
            int[] iArr = new int[ScanMode.values().length];
            $SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClientImpl$ScanMode = iArr;
            try {
                iArr[ScanMode.CONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClientImpl$ScanMode[ScanMode.RECONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClientImpl$ScanMode[ScanMode.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    private void notifyScanEvent(String routeId, String routeName, ScanMode scanMode, MediaRouterClient.ScanEvent event) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$playback2$mediarouter$MediaRouterClientImpl$ScanMode[scanMode.ordinal()];
        if (i == 1) {
            if (this.mCallback.isPresent()) {
                this.mCallback.get().onConnectionEvent(routeId, event);
            }
        } else if (i == 2) {
            if (this.mCallback.isPresent()) {
                this.mCallback.get().onReconnectionEvent(routeId, routeName, event);
            }
        } else if (i == 3) {
            String valueOf = String.valueOf(event);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("Not scanning, so not notifying event: ");
            sb.append(valueOf);
            Log.e("MediaRouterClient", sb.toString());
        } else {
            String valueOf2 = String.valueOf(scanMode);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 40);
            sb2.append("Unknown scan mode when notifying event: ");
            sb2.append(valueOf2);
            Log.e("MediaRouterClient", sb2.toString());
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
            switch (message.what) {
                case 1:
                    MediaRouterClientImpl.this.handleSelectRoute((RouteRequest) message.obj);
                    return;
                case 2:
                    MediaRouterClientImpl.this.handleUnSelectRoute((String) message.obj);
                    return;
                case 3:
                    MediaRouterClientImpl.this.startScanningForRoute((RouteRequest) message.obj, ScanMode.RECONNECTING);
                    return;
                case 4:
                    MediaRouterClientImpl.this.handleStopReconnectScan((Boolean) message.obj);
                    return;
                case 5:
                    MediaRouterClientImpl.this.handleTimeOutScan();
                    return;
                case 6:
                    MediaRouterClientImpl.this.handleOnRouteAdded((MediaRouter.RouteInfo) message.obj);
                    return;
                case 7:
                    MediaRouterClientImpl.this.handleSetCallback((MediaRouterClient.Callback) message.obj);
                    return;
                case 8:
                    MediaRouterClientImpl.this.handleClearCallback();
                    return;
                case 9:
                    MediaRouterClientImpl.this.handleSetVolume((Integer) message.obj);
                    return;
                case 10:
                    MediaRouterClientImpl.this.handleScanAvailableRoutes();
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class MediaRouterCallbackImpl extends MediaRouter.Callback {
        private MediaRouterCallbackImpl() {
        }

        /* synthetic */ MediaRouterCallbackImpl(MediaRouterClientImpl mediaRouterClientImpl, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteAdded(MediaRouter router, MediaRouter.RouteInfo route) {
            String valueOf = String.valueOf(route.getName());
            Log.v("MediaRouterClient", valueOf.length() != 0 ? "onRouteAdded : ".concat(valueOf) : new String("onRouteAdded : "));
            MediaRouterClientImpl.this.mHandler.sendMessage(MediaRouterClientImpl.this.mHandler.obtainMessage(6, route));
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteChanged(MediaRouter router, MediaRouter.RouteInfo route) {
            if (!MediaRouterClientImpl.this.mActiveRouteRequest.isPresent()) {
                return;
            }
            String valueOf = String.valueOf(route.getName());
            Log.v("MediaRouterClient", valueOf.length() != 0 ? "onRouteChanged : ".concat(valueOf) : new String("onRouteChanged : "));
            MediaRouter mediaRouter = MediaRouterClientImpl.this.mMediaRouterWrapper.getMediaRouter(MediaRouterClientImpl.this.mContext);
            if (((RouteRequest) MediaRouterClientImpl.this.mActiveRouteRequest.get()).getRouteId().equals(route.getId()) && route.isEnabled() && !mediaRouter.getSelectedRoute().getId().equals(route.getId())) {
                MediaRouterClientImpl.this.mHandler.sendMessage(MediaRouterClientImpl.this.mHandler.obtainMessage(6, route));
            }
        }
    }

    /* loaded from: classes2.dex */
    private class MediaRouterSynchronizerCallbackImpl implements MediaRouterSynchronizer.Callback {
        private MediaRouterSynchronizerCallbackImpl() {
        }

        /* synthetic */ MediaRouterSynchronizerCallbackImpl(MediaRouterClientImpl mediaRouterClientImpl, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizer.Callback
        public void onRouteSelectionRequested(String routeId) {
            MusicUtils.assertMainThread();
            MediaRouterClientImpl.this.selectRoute(routeId, "", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class RouteRequest {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static abstract class Builder {
            abstract RouteRequest build();

            abstract Builder setRequestTimeoutMillis(long timeoutMillis);

            abstract Builder setRouteId(String routeId);

            abstract Builder setRouteName(String routeName);

            abstract Builder setShouldUpdate(boolean shouldUpdate);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract long getRequestTimeoutMillis();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract String getRouteId();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract String getRouteName();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract boolean getShouldUpdate();

        static /* synthetic */ Builder access$200() {
            return newBuilder();
        }

        private static Builder newBuilder() {
            return new AutoValue_MediaRouterClientImpl_RouteRequest.Builder();
        }

        public String toString() {
            String routeId = getRouteId();
            String routeName = getRouteName();
            boolean shouldUpdate = getShouldUpdate();
            long requestTimeoutMillis = getRequestTimeoutMillis();
            StringBuilder sb = new StringBuilder(String.valueOf(routeId).length() + 66 + String.valueOf(routeName).length());
            sb.append("routeId=");
            sb.append(routeId);
            sb.append("routeName=");
            sb.append(routeName);
            sb.append(", shouldUpdate=");
            sb.append(shouldUpdate);
            sb.append("timeout=");
            sb.append(requestTimeoutMillis);
            return sb.toString();
        }
    }
}
