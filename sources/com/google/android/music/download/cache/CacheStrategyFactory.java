package com.google.android.music.download.cache;

import android.content.Context;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.store.Store;

/* loaded from: classes.dex */
public class CacheStrategyFactory {
    public CacheStrategy newTrackCacheStrategy(Context context, FileSystem fileSystem, float maxPercentage, long maxBytes) {
        Store store = Store.getInstance(context);
        long freeSpaceBytesForGServicesKey = getFreeSpaceBytesForGServicesKey(context, "music_short_term_cache_min_free_space", 500L);
        if (shouldAllowTrackCaching(context)) {
            return new TrackFillUpToLimitCacheStrategy(fileSystem, store, maxPercentage, maxBytes, freeSpaceBytesForGServicesKey);
        }
        return new DeleteAllCacheStrategy();
    }

    public CacheStrategy newTrackLowMemoryCacheStrategy(Context context, FileSystem fileSystem) {
        return new TrackFillUpToLimitCacheStrategy(fileSystem, Store.getInstance(context), -1.0f, -1L, getFreeSpaceBytesForGServicesKey(context, "music_streaming_cache_min_free_space", 50L));
    }

    public CacheStrategy newTrackLongTermCacheStrategy(Context context, FileSystem fileSystem) {
        return new TrackFillUpToLimitCacheStrategy(fileSystem, Store.getInstance(context), -1.0f, -1L, getFreeSpaceBytesForGServicesKey(context, "music_long_term_cache_min_free_space", 500L));
    }

    public DeletionStrategy newTrackCacheDeletionStrategy(Context context, FileSystem fileSystem) {
        Store store = Store.getInstance(context);
        if (shouldAllowTrackCaching(context)) {
            return new TrackLastUsedDeleteStrategy(context, fileSystem, store);
        }
        return new TrackMaxFreeSpaceDeletionStrategy(context, fileSystem, store);
    }

    private static boolean shouldAllowTrackCaching(Context context) {
        return Factory.getMusicPreferences(context).isCachedStreamingMusicEnabled();
    }

    public CacheStrategy newArtCacheStrategy(Context context, FileSystem fileSystem, float maxPercentage, long maxBytes) {
        Store store = Store.getInstance(context);
        long freeSpaceBytesForGServicesKey = getFreeSpaceBytesForGServicesKey(context, "music_short_term_cache_min_free_space", 500L);
        if (shouldAllowArtCaching(context)) {
            return new ArtFillUpToLimitCacheStrategy(fileSystem, store, maxPercentage, maxBytes, freeSpaceBytesForGServicesKey);
        }
        return new DeleteAllCacheStrategy();
    }

    public CacheStrategy newArtLowMemoryCacheStrategy(Context context, FileSystem fileSystem, float maxPercentage, long maxBytes) {
        return new ArtFillUpToLimitCacheStrategy(fileSystem, Store.getInstance(context), maxPercentage, maxBytes, getFreeSpaceBytesForGServicesKey(context, "music_streaming_cache_min_free_space", 50L));
    }

    public CacheStrategy newArtLongTermCacheStrategy(Context context, FileSystem fileSystem) {
        return new ArtFillUpToLimitCacheStrategy(fileSystem, Store.getInstance(context), -1.0f, -1L, getFreeSpaceBytesForGServicesKey(context, "music_long_term_cache_min_free_space", 500L));
    }

    public DeletionStrategy newArtCacheDeletionStrategy(Context context, FileSystem fileSystem) {
        Store store = Store.getInstance(context);
        if (shouldAllowTrackCaching(context)) {
            return new ArtLastUsedDeleteStrategy(context, fileSystem, store);
        }
        return new ArtMaxFreeSpaceDeletionStrategy(context, fileSystem, store);
    }

    private static boolean shouldAllowArtCaching(Context context) {
        return Factory.getMusicPreferences(context).isCachedArtAvailable();
    }

    private static long getFreeSpaceBytesForGServicesKey(Context context, String key, long defaultValue) {
        return Gservices.getLong(context.getContentResolver(), key, defaultValue) * 1048576;
    }
}
