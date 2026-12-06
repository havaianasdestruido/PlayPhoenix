package com.google.android.music.art;

import android.graphics.Bitmap;
import android.support.v4.util.LruCache;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.android.music.log.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class UnusedArtCache {
    private static final boolean LOGV = ManagedBitmapCache.LOGV;
    private final InternalLruCache mCache = new InternalLruCache();
    private final Map<Long, Set<ManagedBitmapCache.ManagedBitmap>> mSizeMap = new HashMap();
    private final Map<ManagedBitmapKey, Set<ManagedBitmapCache.ManagedBitmap>> mDescriptorMap = new HashMap();

    public void makeRoomFor(int bytes) {
        InternalLruCache internalLruCache = this.mCache;
        internalLruCache.resize(internalLruCache.size() - bytes);
    }

    public void put(ManagedBitmapKey key, ManagedBitmapCache.ManagedBitmap value) {
        long createSizeMapKey = createSizeMapKey(value.getBitmap().getWidth(), value.getBitmap().getHeight());
        Set<ManagedBitmapCache.ManagedBitmap> set = this.mSizeMap.get(Long.valueOf(createSizeMapKey));
        if (set == null) {
            set = ManagedBitmapUtils.createSet();
            this.mSizeMap.put(Long.valueOf(createSizeMapKey), set);
        }
        set.add(value);
        Set<ManagedBitmapCache.ManagedBitmap> set2 = this.mDescriptorMap.get(key);
        if (set2 == null) {
            set2 = ManagedBitmapUtils.createSet();
            this.mDescriptorMap.put(key, set2);
        }
        set2.add(value);
        this.mCache.put(value, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long createSizeMapKey(int width, int height) {
        return (height << 32) | width;
    }

    public int getSizeBytes() {
        return this.mCache.size();
    }

    public ManagedBitmapCache.ManagedBitmap getUnusedBitmap(int width, int height, Bitmap.Config config) {
        ManagedBitmapCache.ManagedBitmap managedBitmap;
        Set<ManagedBitmapCache.ManagedBitmap> set = this.mSizeMap.get(Long.valueOf(createSizeMapKey(width, height)));
        if (set != null) {
            Iterator<ManagedBitmapCache.ManagedBitmap> it = set.iterator();
            while (it.hasNext()) {
                managedBitmap = it.next();
                if (managedBitmap.getBitmap().getConfig() == config) {
                    break;
                }
            }
        }
        managedBitmap = null;
        if (managedBitmap != null) {
            this.mCache.remove(managedBitmap);
        }
        return managedBitmap;
    }

    public ManagedBitmapCache.ManagedBitmap remove(ManagedBitmapCache.ManagedBitmap key) {
        return this.mCache.remove(key);
    }

    public Set<ManagedBitmapCache.ManagedBitmap> get(ManagedBitmapKey descriptor) {
        return this.mDescriptorMap.get(descriptor);
    }

    public void setMaxSize(int maxSize) {
        this.mCache.resize(maxSize);
    }

    /* loaded from: classes.dex */
    private class InternalLruCache extends LruCache<ManagedBitmapCache.ManagedBitmap, ManagedBitmapCache.ManagedBitmap> {
        private int mRealMaxSize;

        public InternalLruCache() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.support.v4.util.LruCache
        public int sizeOf(ManagedBitmapCache.ManagedBitmap key, ManagedBitmapCache.ManagedBitmap value) {
            return ManagedBitmapUtils.getManagedBitmapByteCount(value);
        }

        @Override // android.support.v4.util.LruCache
        public void resize(int newSize) {
            int max = Math.max(newSize, 0);
            this.mRealMaxSize = max;
            if (max <= 0) {
                super.resize(1);
            } else {
                super.resize(max);
            }
        }

        @Override // android.support.v4.util.LruCache
        public void entryRemoved(boolean evicted, ManagedBitmapCache.ManagedBitmap cacheKey, ManagedBitmapCache.ManagedBitmap oldValue, ManagedBitmapCache.ManagedBitmap newValue) {
            super.entryRemoved(evicted, (boolean) cacheKey, oldValue, newValue);
            if (UnusedArtCache.LOGV) {
                String valueOf = String.valueOf(cacheKey);
                String valueOf2 = String.valueOf(oldValue);
                String valueOf3 = String.valueOf(newValue);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
                sb.append("Replacing ");
                sb.append(valueOf);
                sb.append(": ");
                sb.append(valueOf2);
                sb.append(" with ");
                sb.append(valueOf3);
                Log.v("UnusedArtCache", sb.toString());
            }
            long createSizeMapKey = UnusedArtCache.this.createSizeMapKey(oldValue.getBitmap().getWidth(), oldValue.getBitmap().getHeight());
            Set set = (Set) UnusedArtCache.this.mSizeMap.get(Long.valueOf(createSizeMapKey));
            if (set != null) {
                set.remove(oldValue);
            }
            if (set != null && set.isEmpty()) {
                UnusedArtCache.this.mSizeMap.remove(Long.valueOf(createSizeMapKey));
            }
            ManagedBitmapKey managedBitmapKey = new ManagedBitmapKey(cacheKey.getDescriptor());
            Set set2 = (Set) UnusedArtCache.this.mDescriptorMap.get(managedBitmapKey);
            if (set2 != null) {
                set2.remove(oldValue);
            }
            if (set2 == null) {
                String valueOf4 = String.valueOf(cacheKey.getDescriptor());
                String valueOf5 = String.valueOf(UnusedArtCache.this.mDescriptorMap);
                String valueOf6 = String.valueOf(UnusedArtCache.this.mSizeMap);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf4).length() + 19 + String.valueOf(valueOf5).length() + String.valueOf(valueOf6).length());
                sb2.append("Got no match for ");
                sb2.append(valueOf4);
                sb2.append(" ");
                sb2.append(valueOf5);
                sb2.append(" ");
                sb2.append(valueOf6);
                throw new RuntimeException(sb2.toString());
            }
            if (set2.isEmpty()) {
                UnusedArtCache.this.mDescriptorMap.remove(managedBitmapKey);
            }
            if (evicted) {
                oldValue.dispose();
            }
        }
    }
}
