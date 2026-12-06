package com.google.android.music.ui.mrp;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v7.widget.RecyclerView;
import android.view.KeyEvent;
import androidx.mediarouter.app.MediaRouteButton;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.mediarouter.MediaRouterClient;
import com.google.android.music.playback2.mediarouter.MediaRouterSynchronizer;
import com.google.android.music.ui.mrp.UiMediaRouterController;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MediaRouterWrapper;
import com.google.android.music.utils.RouteChecker;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class UiMediaRouterControllerImpl implements UiMediaRouterController {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.MEDIA_ROUTER_CLIENT);
    private final Context mContext;
    private final HandlerImpl mHandler;
    private final MediaRouterClient mMediaRouterClient;
    private final MediaRouterSynchronizer mMediaRouterSynchronizer;
    private final MediaRouterWrapper mMediaRouterWrapper;
    private final RouteChecker mRouteChecker;
    private final MediaRouterCallbackImpl mMediaRouterCallback = new MediaRouterCallbackImpl();
    private final List<UiMediaRouterController.Callback> mCallbacks = new LinkedList();
    private final HashSet<MediaRouteButton> mButtons = new HashSet<>();
    private boolean mIsRouteAvailable = false;

    public UiMediaRouterControllerImpl(Context context, MediaRouterClient mediaRouterClient, MediaRouterWrapper mediaRouterWrapper, MediaRouterSynchronizer mediaRouterSynchronizer, RouteChecker routeChecker, Looper looper) {
        this.mContext = (Context) Preconditions.checkNotNull(context);
        this.mMediaRouterClient = (MediaRouterClient) Preconditions.checkNotNull(mediaRouterClient);
        this.mMediaRouterWrapper = (MediaRouterWrapper) Preconditions.checkNotNull(mediaRouterWrapper);
        this.mMediaRouterSynchronizer = (MediaRouterSynchronizer) Preconditions.checkNotNull(mediaRouterSynchronizer);
        this.mRouteChecker = (RouteChecker) Preconditions.checkNotNull(routeChecker);
        this.mHandler = new HandlerImpl((Looper) Preconditions.checkNotNull(looper));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleStartListeningForMediaRouterEvents() {
        this.mMediaRouterWrapper.getMediaRouter(this.mContext).addCallback(CastUtils.getMediaRouteSelector(this.mContext), this.mMediaRouterCallback, 1);
        startService();
        this.mMediaRouterSynchronizer.synchronize();
    }

    private void startService() {
        PlaybackClient.getInstance(this.mContext).startService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleStopListeningForMediaRouterEvents() {
        this.mMediaRouterWrapper.getMediaRouter(this.mContext).removeCallback(this.mMediaRouterCallback);
    }

    @Override // com.google.android.music.ui.mrp.UiMediaRouterController
    public void addCallback(UiMediaRouterController.Callback callback) {
        Preconditions.checkNotNull(callback);
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(3, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleAddCallback(UiMediaRouterController.Callback callback) {
        if (this.mCallbacks.contains(callback)) {
            Log.w("MediaRouterClient", "Attempting to add a callback that is already present.");
            return;
        }
        if (this.mCallbacks.isEmpty()) {
            logv("Start listening media route events as first callback is registered");
            handleStartListeningForMediaRouterEvents();
        }
        this.mCallbacks.add(callback);
    }

    @Override // com.google.android.music.ui.mrp.UiMediaRouterController
    public void removeCallback(UiMediaRouterController.Callback callback) {
        Preconditions.checkNotNull(callback);
        HandlerImpl handlerImpl = this.mHandler;
        handlerImpl.sendMessage(handlerImpl.obtainMessage(4, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleRemoveCallback(UiMediaRouterController.Callback callback) {
        if (!this.mCallbacks.contains(callback)) {
            Log.w("MediaRouterClient", "Attempting to remove a callback that is not present.");
            return;
        }
        this.mCallbacks.remove(callback);
        if (this.mCallbacks.isEmpty()) {
            logv("Stop listening media route events as there is no more registered callback");
            handleStopListeningForMediaRouterEvents();
        }
    }

    @Override // com.google.android.music.ui.mrp.UiMediaRouterController
    public void addButton(final MediaRouteButton button) {
        button.setVisibility(isRouteAvailable() ? 0 : 8);
        this.mButtons.add(button);
        button.setDialogFactory(new MusicMediaRouteDialogFactory());
        button.setRouteSelector(CastUtils.getMediaRouteSelector(button.getContext()));
    }

    @Override // com.google.android.music.ui.mrp.UiMediaRouterController
    public void removeButton(MediaRouteButton button) {
        this.mButtons.remove(button);
    }

    @Override // com.google.android.music.ui.mrp.UiMediaRouterController
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        MediaRouter.RouteInfo selectedRoute = this.mMediaRouterWrapper.getMediaRouter(this.mContext).getSelectedRoute();
        if (keyCode == 24) {
            if (CastUtils.isRemoteControlIntentRoute(this.mContext, selectedRoute)) {
                selectedRoute.requestUpdateVolume(1);
                return true;
            }
            return false;
        } else if (keyCode == 25 && CastUtils.isRemoteControlIntentRoute(this.mContext, selectedRoute)) {
            selectedRoute.requestUpdateVolume(-1);
            return true;
        } else {
            return false;
        }
    }

    private void updateButtons(boolean isRouteAvailable) {
        int i = isRouteAvailable ? 0 : 8;
        Iterator<MediaRouteButton> it = this.mButtons.iterator();
        while (it.hasNext()) {
            it.next().setVisibility(i);
        }
    }

    public synchronized boolean isRouteAvailable() {
        return this.mIsRouteAvailable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleRouteSelected(MediaRouter.RouteInfo route) {
        verifySelectedRoute(route);
        updateVolumeControlStream(route);
        startService();
        this.mMediaRouterSynchronizer.onRouteSelected(route.getId(), true);
        updateRouteAvailability();
    }

    private synchronized void verifySelectedRoute(MediaRouter.RouteInfo route) {
        if (!this.mRouteChecker.isAcceptableRoute(route)) {
            String valueOf = String.valueOf(CastUtils.getRouteInfoDebugString(route));
            Log.e("MediaRouterClient", valueOf.length() != 0 ? "Invalid route selected: ".concat(valueOf) : new String("Invalid route selected: "));
            invokeCallbacksOnInvalidRouteSelected(route);
            this.mMediaRouterClient.unSelectCurrentRoute(route.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void updateRouteAvailability() {
        boolean isRouteAvailable = this.mMediaRouterWrapper.getMediaRouter(this.mContext).isRouteAvailable(CastUtils.getMediaRouteSelector(this.mContext), 1);
        this.mIsRouteAvailable = isRouteAvailable;
        invokeCallbacksOnRouteAvailabilityChange(isRouteAvailable);
        updateButtons(this.mIsRouteAvailable);
    }

    private synchronized void updateVolumeControlStream(MediaRouter.RouteInfo route) {
        int i;
        if (CastUtils.isRemoteControlIntentRoute(this.mContext, route)) {
            i = RecyclerView.UNDEFINED_DURATION;
        } else {
            i = 3;
        }
        invokeCallbacksOnVolumeControlStreamChangeRequested(i);
    }

    private synchronized void invokeCallbacksOnInvalidRouteSelected(MediaRouter.RouteInfo route) {
        for (UiMediaRouterController.Callback callback : this.mCallbacks) {
            callback.onInvalidRouteSelected(route);
        }
    }

    private synchronized void invokeCallbacksOnRouteAvailabilityChange(boolean isAvailable) {
        for (UiMediaRouterController.Callback callback : this.mCallbacks) {
            callback.onRouteAvailabilityChange(isAvailable);
        }
    }

    private synchronized void invokeCallbacksOnVolumeControlStreamChangeRequested(int type) {
        for (UiMediaRouterController.Callback callback : this.mCallbacks) {
            callback.onVolumeControlStreamChangeRequested(type);
        }
    }

    /* loaded from: classes2.dex */
    private class HandlerImpl extends Handler {
        public HandlerImpl(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                UiMediaRouterControllerImpl.this.handleStartListeningForMediaRouterEvents();
            } else if (i == 2) {
                UiMediaRouterControllerImpl.this.handleStopListeningForMediaRouterEvents();
            } else if (i == 3) {
                UiMediaRouterControllerImpl.this.handleAddCallback((UiMediaRouterController.Callback) message.obj);
            } else if (i == 4) {
                UiMediaRouterControllerImpl.this.handleRemoveCallback((UiMediaRouterController.Callback) message.obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class MediaRouterCallbackImpl extends MediaRouter.Callback {
        private MediaRouterCallbackImpl() {
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteAdded(MediaRouter router, MediaRouter.RouteInfo route) {
            UiMediaRouterControllerImpl uiMediaRouterControllerImpl = UiMediaRouterControllerImpl.this;
            String valueOf = String.valueOf(route.getName());
            uiMediaRouterControllerImpl.logv(valueOf.length() != 0 ? "Route is added - Route : ".concat(valueOf) : new String("Route is added - Route : "));
            UiMediaRouterControllerImpl.this.updateRouteAvailability();
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteRemoved(MediaRouter router, MediaRouter.RouteInfo route) {
            UiMediaRouterControllerImpl uiMediaRouterControllerImpl = UiMediaRouterControllerImpl.this;
            String valueOf = String.valueOf(route.getName());
            uiMediaRouterControllerImpl.logv(valueOf.length() != 0 ? "Route is removed - Route : ".concat(valueOf) : new String("Route is removed - Route : "));
            UiMediaRouterControllerImpl.this.updateRouteAvailability();
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteChanged(MediaRouter router, MediaRouter.RouteInfo route) {
            UiMediaRouterControllerImpl.this.updateRouteAvailability();
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onProviderAdded(MediaRouter router, MediaRouter.ProviderInfo provider) {
            UiMediaRouterControllerImpl.this.updateRouteAvailability();
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onProviderChanged(MediaRouter router, MediaRouter.ProviderInfo provider) {
            UiMediaRouterControllerImpl.this.updateRouteAvailability();
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteSelected(MediaRouter router, MediaRouter.RouteInfo route) {
            UiMediaRouterControllerImpl uiMediaRouterControllerImpl = UiMediaRouterControllerImpl.this;
            String valueOf = String.valueOf(route.getName());
            uiMediaRouterControllerImpl.logv(valueOf.length() != 0 ? "Route is selected - Route : ".concat(valueOf) : new String("Route is selected - Route : "));
            UiMediaRouterControllerImpl.this.handleRouteSelected(route);
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteUnselected(MediaRouter router, MediaRouter.RouteInfo route, int reason) {
            UiMediaRouterControllerImpl uiMediaRouterControllerImpl = UiMediaRouterControllerImpl.this;
            String valueOf = String.valueOf(route.getName());
            uiMediaRouterControllerImpl.logv(valueOf.length() != 0 ? "Route is unselected - Route : ".concat(valueOf) : new String("Route is unselected - Route : "));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logv(String message) {
        if (LOGV) {
            Log.v("MediaRouterClient", message);
        }
    }
}
