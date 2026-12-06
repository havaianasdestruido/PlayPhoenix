package com.google.android.play.image;

import android.graphics.Bitmap;
import android.support.v4.util.LruCache;
import com.google.android.play.image.BitmapCache;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class BasicBitmapCache implements BitmapCache {
    private final BitmapListLruCache mLruCache;
    private final int mMaxImageSizeToCacheInBytes;

    public BasicBitmapCache(int maxSizeInBytes, int maxImageSizeToCacheInBytes) {
        this.mLruCache = new BitmapListLruCache(this, maxSizeInBytes);
        this.mMaxImageSizeToCacheInBytes = maxImageSizeToCacheInBytes;
    }

    @Override // com.google.android.play.image.BitmapCache
    public void put(String cacheKey, int requestedWidth, int requestedHeight, Bitmap bitmap) {
        if (bitmap.getHeight() * bitmap.getRowBytes() > this.mMaxImageSizeToCacheInBytes) {
            return;
        }
        ArrayList<BitmapCache.BitmapCacheEntry> remove = this.mLruCache.remove(cacheKey);
        if (remove == null) {
            remove = new ArrayList<>();
        }
        int size = remove.size();
        int i = 0;
        while (true) {
            if (i >= remove.size()) {
                break;
            }
            int width = remove.get(i).bitmap.getWidth();
            int width2 = bitmap.getWidth();
            if (width < width2) {
                i++;
            } else {
                if (width == width2) {
                    remove.remove(i);
                }
                size = i;
            }
        }
        remove.add(size, new BitmapCache.BitmapCacheEntry(bitmap, requestedWidth, requestedHeight));
        this.mLruCache.put(cacheKey, remove);
    }

    @Override // com.google.android.play.image.BitmapCache
    public BitmapCache.BitmapCacheEntry get(String cacheKey, int requestedWidth, int requestedHeight) {
        ArrayList<BitmapCache.BitmapCacheEntry> arrayList = this.mLruCache.get(cacheKey);
        BitmapCache.BitmapCacheEntry bitmapCacheEntry = null;
        if (arrayList == null) {
            return null;
        }
        boolean z = requestedWidth != 0;
        boolean z2 = requestedHeight != 0;
        for (int i = 0; i < arrayList.size(); i++) {
            BitmapCache.BitmapCacheEntry bitmapCacheEntry2 = arrayList.get(i);
            if (bitmapCacheEntry2.requestedWidth == requestedWidth && bitmapCacheEntry2.requestedHeight == requestedHeight) {
                return bitmapCacheEntry2;
            }
            if (bitmapCacheEntry == null && ((!z || bitmapCacheEntry2.bitmap.getWidth() >= requestedWidth) && (!z2 || bitmapCacheEntry2.bitmap.getHeight() >= requestedHeight))) {
                bitmapCacheEntry = bitmapCacheEntry2;
            }
        }
        if (bitmapCacheEntry != null) {
            return bitmapCacheEntry;
        }
        return arrayList.get(arrayList.size() - 1);
    }

    /* loaded from: classes2.dex */
    private class BitmapListLruCache extends LruCache<String, ArrayList<BitmapCache.BitmapCacheEntry>> {
        public BitmapListLruCache(final BasicBitmapCache this$0, int maxSizeInBytes) {
            super(maxSizeInBytes);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.support.v4.util.LruCache
        public int sizeOf(String key, ArrayList<BitmapCache.BitmapCacheEntry> bitmapArrayList) {
            int size = bitmapArrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                Bitmap bitmap = bitmapArrayList.get(i2).bitmap;
                i += bitmap.getRowBytes() * bitmap.getHeight();
            }
            return i;
        }
    }
}
