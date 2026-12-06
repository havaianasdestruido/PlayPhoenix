package com.google.android.play.analytics;

import android.util.Log;
import com.google.android.play.analytics.nano.PlayLoggingClient;
import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class PlayProtoCache {
    private static final String TAG = PlayProtoCache.class.getSimpleName();
    private static PlayProtoCache INSTANCE = null;
    private final ElementCache<PlayLoggingClient.PlayLogEvent> mCacheLogEvent = new ElementCache<>(PlayLoggingClient.PlayLogEvent.class, 60);
    private final ElementCache<PlayLoggingClient.LogEventKeyValues> mCacheLogEventKeyValues = new ElementCache<>(PlayLoggingClient.LogEventKeyValues.class, 50);
    private final ElementCache<PlayLoggingClient.PlayCommonInfo> mCacheCommonInfo = new ElementCache<>(PlayLoggingClient.PlayCommonInfo.class, 60);
    private final ElementCache<PlayEventModel> mCachePlayEventModel = new ElementCache<>(PlayEventModel.class, 60);

    public static synchronized PlayProtoCache getInstance() {
        PlayProtoCache playProtoCache;
        synchronized (PlayProtoCache.class) {
            if (INSTANCE == null) {
                INSTANCE = new PlayProtoCache();
            }
            playProtoCache = INSTANCE;
        }
        return playProtoCache;
    }

    private PlayProtoCache() {
    }

    public PlayLoggingClient.PlayLogEvent obtainEvent() {
        return this.mCacheLogEvent.obtain();
    }

    public void recycle(PlayLoggingClient.PlayLogEvent event) {
        for (PlayLoggingClient.LogEventKeyValues logEventKeyValues : event.value) {
            recycle(logEventKeyValues);
        }
        event.clear();
        PlayLoggingClient.PlayCommonInfo playCommonInfo = event.playCommonInfo;
        if (playCommonInfo != null) {
            recycle(playCommonInfo);
        }
        this.mCacheLogEvent.recycle(event);
    }

    public PlayLoggingClient.LogEventKeyValues obtainKeyValue() {
        return this.mCacheLogEventKeyValues.obtain();
    }

    private void recycle(PlayLoggingClient.LogEventKeyValues keyValue) {
        keyValue.clear();
        this.mCacheLogEventKeyValues.recycle(keyValue);
    }

    public PlayLoggingClient.PlayCommonInfo obtainCommonInfo() {
        return this.mCacheCommonInfo.obtain();
    }

    private void recycle(PlayLoggingClient.PlayCommonInfo commonInfo) {
        commonInfo.clear();
        this.mCacheCommonInfo.recycle(commonInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ElementCache<T> {
        private T[] mCache;
        Class<?> mClazz;
        private int mCount = 0;
        private int mHighWater = 0;
        private final int mLimit;

        public ElementCache(Class<?> clazz, int limit) {
            this.mLimit = limit;
            this.mCache = (T[]) ((Object[]) Array.newInstance(clazz, limit));
            this.mClazz = clazz;
        }

        public T obtain() {
            synchronized (this) {
                if (this.mCount > 0) {
                    int i = this.mCount - 1;
                    this.mCount = i;
                    T t = this.mCache[i];
                    this.mCache[i] = null;
                    return t;
                }
                try {
                    return (T) this.mClazz.newInstance();
                } catch (Exception e) {
                    Log.wtf(PlayProtoCache.TAG, "Exception from mClazz.newInstance ", e);
                    return null;
                }
            }
        }

        public void recycle(T element) {
            synchronized (this) {
                if (this.mCount < this.mLimit) {
                    this.mCache[this.mCount] = element;
                    int i = this.mCount + 1;
                    this.mCount = i;
                    if (i > this.mHighWater) {
                        this.mHighWater = i;
                    }
                }
            }
        }
    }
}
