package com.google.android.music.ui.mrp;

import android.view.KeyEvent;
import androidx.mediarouter.app.MediaRouteButton;
import androidx.mediarouter.media.MediaRouter;

/* loaded from: classes2.dex */
public interface UiMediaRouterController {

    /* loaded from: classes2.dex */
    public interface Callback {
        void onInvalidRouteSelected(MediaRouter.RouteInfo route);

        void onRouteAvailabilityChange(boolean isAvailable);

        void onVolumeControlStreamChangeRequested(int streamType);
    }

    void addButton(final MediaRouteButton button);

    void addCallback(Callback callback);

    boolean onKeyDown(int keyCode, KeyEvent event);

    void removeButton(MediaRouteButton button);

    void removeCallback(Callback callback);
}
