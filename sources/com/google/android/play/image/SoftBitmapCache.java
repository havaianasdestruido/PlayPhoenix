package com.google.android.play.image;

import android.graphics.Bitmap;
import android.util.LruCache;
import android.util.SparseArray;
import com.google.android.play.image.BitmapCache;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class SoftBitmapCache implements BitmapCache {
    private final LruCache<Bitmap, Bitmap> mLruCache;
    private final int mMaxImageSizeToCacheInBytes;
    private final SparseArray<CacheEntry> mInMemoryCache = new SparseArray<>();
    private final ReferenceQueue<Object> mReferenceQueue = new ReferenceQueue<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class CacheEntry extends WeakReference<Bitmap> {
        String mCacheKey;
        CacheEntry mNextEntry;
        CacheEntry mPrevEntry;
        int mRequestedHeight;
        int mRequestedWidth;

        private CacheEntry(Bitmap bitmap, ReferenceQueue<Object> referenceQueue, String cacheKey, int requestedWidth, int requestedHeight, CacheEntry prevEntry, CacheEntry nextEntry) {
            super(bitmap, referenceQueue);
            this.mCacheKey = cacheKey;
            this.mRequestedWidth = requestedWidth;
            this.mRequestedHeight = requestedHeight;
            this.mPrevEntry = prevEntry;
            this.mNextEntry = nextEntry;
        }
    }

    public SoftBitmapCache(int maxSizeInBytes, int maxImageSizeToCacheInBytes) {
        this.mLruCache = new LruCache<Bitmap, Bitmap>(this, maxSizeInBytes) { // from class: com.google.android.play.image.SoftBitmapCache.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            public int sizeOf(Bitmap key, Bitmap value) {
                return key.getRowBytes() * key.getHeight();
            }
        };
        this.mMaxImageSizeToCacheInBytes = maxImageSizeToCacheInBytes;
    }

    @Override // com.google.android.play.image.BitmapCache
    public void put(String cacheKey, int requestedWidth, int requestedHeight, Bitmap bitmap) {
        int hashCode = cacheKey.hashCode();
        CacheEntry cacheEntry = this.mInMemoryCache.get(hashCode);
        CacheEntry cacheEntry2 = new CacheEntry(bitmap, this.mReferenceQueue, cacheKey, requestedWidth, requestedHeight, null, cacheEntry);
        if (cacheEntry != null) {
            cacheEntry.mPrevEntry = cacheEntry2;
        }
        this.mInMemoryCache.put(hashCode, cacheEntry2);
        if (bitmap.getHeight() * bitmap.getRowBytes() <= this.mMaxImageSizeToCacheInBytes) {
            this.mLruCache.put(bitmap, bitmap);
        }
        expungeStaleEntries();
    }

    @Override // com.google.android.play.image.BitmapCache
    public BitmapCache.BitmapCacheEntry get(String cacheKey, int requestedWidth, int requestedHeight) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        int i = 0;
        int i2 = 0;
        for (CacheEntry cacheEntry = this.mInMemoryCache.get(cacheKey.hashCode()); cacheEntry != null; cacheEntry = cacheEntry.mNextEntry) {
            if (cacheEntry.mCacheKey.equals(cacheKey) && (bitmap = (Bitmap) cacheEntry.get()) != null) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (requestedWidth == cacheEntry.mRequestedWidth && requestedHeight == cacheEntry.mRequestedHeight) {
                    this.mLruCache.put(bitmap, bitmap);
                    return new BitmapCache.BitmapCacheEntry(bitmap, requestedWidth, requestedHeight);
                } else if (bitmap2 == null || isBetterMatch(requestedWidth, requestedHeight, i, i2, width, height)) {
                    bitmap2 = bitmap;
                    i = width;
                    i2 = height;
                }
            }
        }
        if (bitmap2 == null) {
            return null;
        }
        this.mLruCache.put(bitmap2, bitmap2);
        return new BitmapCache.BitmapCacheEntry(bitmap2, i, i2);
    }

    private void expungeStaleEntries() {
        while (true) {
            CacheEntry cacheEntry = (CacheEntry) this.mReferenceQueue.poll();
            if (cacheEntry != null) {
                CacheEntry cacheEntry2 = cacheEntry.mPrevEntry;
                CacheEntry cacheEntry3 = cacheEntry.mNextEntry;
                if (cacheEntry2 != null) {
                    cacheEntry2.mNextEntry = cacheEntry3;
                    if (cacheEntry3 != null) {
                        cacheEntry3.mPrevEntry = cacheEntry2;
                    }
                } else {
                    int hashCode = cacheEntry.mCacheKey.hashCode();
                    if (cacheEntry3 == null) {
                        this.mInMemoryCache.delete(hashCode);
                    } else {
                        this.mInMemoryCache.put(hashCode, cacheEntry3);
                        cacheEntry3.mPrevEntry = null;
                    }
                }
            } else {
                return;
            }
        }
    }

    public static boolean isBetterMatch(int requestedWidth, int requestedHeight, int currentBitmapWidth, int currentBitmapHeight, int bitmapWidth, int bitmapHeight) {
        if (requestedWidth == 0) {
            return newMatchIsBetter(requestedHeight, bitmapHeight, currentBitmapHeight);
        }
        if (requestedHeight == 0) {
            return newMatchIsBetter(requestedWidth, bitmapWidth, currentBitmapWidth);
        }
        return newMatchIsBetter(requestedWidth * requestedHeight, bitmapWidth * bitmapHeight, currentBitmapWidth * currentBitmapHeight);
    }

    private static boolean newMatchIsBetter(int requested, int newMatch, int existingMatch) {
        return (requested >= newMatch || requested >= existingMatch) ? (requested <= newMatch || requested <= existingMatch) ? newMatch > existingMatch : newMatch > existingMatch : newMatch < existingMatch;
    }
}
