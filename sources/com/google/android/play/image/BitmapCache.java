package com.google.android.play.image;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public interface BitmapCache {
    BitmapCacheEntry get(String cacheKey, int requestedWidth, int requestedHeight);

    void put(String cacheKey, int requestedWidth, int requestedHeight, Bitmap bitmap);

    /* loaded from: classes2.dex */
    public static class BitmapCacheEntry {
        public final Bitmap bitmap;
        public final int requestedHeight;
        public final int requestedWidth;

        public BitmapCacheEntry(Bitmap bitmap, int requestedWidth, int requestedHeight) {
            this.bitmap = bitmap;
            this.requestedWidth = requestedWidth;
            this.requestedHeight = requestedHeight;
        }
    }
}
