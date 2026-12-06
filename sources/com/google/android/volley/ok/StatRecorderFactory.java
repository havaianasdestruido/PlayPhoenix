package com.google.android.volley.ok;

import org.apache.http.HttpEntity;

/* loaded from: classes2.dex */
public interface StatRecorderFactory {

    /* loaded from: classes2.dex */
    public interface StatRecorder {
        HttpEntity recordStats(String userAgent, int responseCode, HttpEntity entity);
    }

    StatRecorder createStatRecorder();
}
