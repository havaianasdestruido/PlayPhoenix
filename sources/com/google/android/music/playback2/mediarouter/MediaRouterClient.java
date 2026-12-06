package com.google.android.music.playback2.mediarouter;

import androidx.mediarouter.media.MediaRouter;
import java.io.PrintWriter;

/* loaded from: classes2.dex */
public interface MediaRouterClient {

    /* loaded from: classes2.dex */
    public interface Callback {
        void onConnectionEvent(String routeId, ScanEvent connectionState);

        void onReconnectionEvent(String routeId, String routeName, ScanEvent connectionState);

        void onRouteSelected(MediaRouter.RouteInfo routeInfo);
    }

    /* loaded from: classes2.dex */
    public enum ScanEvent {
        STARTED,
        SUCCEEDED,
        TIMED_OUT,
        CANCELLED
    }

    void clearCallback();

    void dump(PrintWriter writer);

    void setCallback(Callback callback);

    void setRouteVolume(int newVolume);

    void startReconnectScan(String routeIdToReconnectTo, String routeNameToReconnectTo, long reconnectTimeoutMillis);

    void stopReconnectScan(boolean userExplicitAction);

    void teardown();

    void unSelectCurrentRoute(String routeId);
}
