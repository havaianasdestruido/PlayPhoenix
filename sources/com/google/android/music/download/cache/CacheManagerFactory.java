package com.google.android.music.download.cache;

import android.content.Context;
import com.google.android.music.store.Store;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes.dex */
public class CacheManagerFactory {
    public TrackCacheManager newTrackCacheManager(Context context) {
        MusicUtils.assertMainProcess(context, "can only be created in main process");
        return new TrackCacheManager(context);
    }

    public ArtCacheManager newArtCacheManager(Context context) {
        MusicUtils.assertMainProcess(context, "can only be created in main process");
        return new ArtCacheManager(context, Store.getInstance(context));
    }
}
