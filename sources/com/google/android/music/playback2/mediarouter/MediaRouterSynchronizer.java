package com.google.android.music.playback2.mediarouter;

/* loaded from: classes2.dex */
public interface MediaRouterSynchronizer {

    /* loaded from: classes2.dex */
    public interface Callback {
        void onRouteSelectionRequested(String routeId);
    }

    /* loaded from: classes2.dex */
    public enum Process {
        MAIN,
        UI
    }

    void onRouteSelected(String routeId, boolean shouldUpdateOtherProcess);

    void setCallback(Callback callback);

    void synchronize();

    void tearDown();
}
