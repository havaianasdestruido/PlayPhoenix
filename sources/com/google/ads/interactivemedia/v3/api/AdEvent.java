package com.google.ads.interactivemedia.v3.api;

import java.util.Map;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public interface AdEvent {

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public interface AdEventListener {
        void onAdEvent(AdEvent adEvent);
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public enum AdEventType {
        ALL_ADS_COMPLETED,
        CLICKED,
        COMPLETED,
        CONTENT_PAUSE_REQUESTED,
        CONTENT_RESUME_REQUESTED,
        FIRST_QUARTILE,
        LOG,
        AD_BREAK_READY,
        MIDPOINT,
        PAUSED,
        RESUMED,
        SKIPPED,
        STARTED,
        TAPPED,
        THIRD_QUARTILE,
        LOADED,
        AD_BREAK_STARTED,
        AD_BREAK_ENDED
    }

    Ad getAd();

    Map<String, String> getAdData();

    AdEventType getType();
}
