package com.google.android.music.art;

import com.google.android.music.art.ManagedBitmapCache;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
class ActiveArtMap {
    private final Map<ManagedBitmapKey, Set<ManagedBitmapCache.ManagedBitmap>> mMap = new HashMap();
    private int mSizeBytes;

    public void putManagedBitmap(ManagedBitmapKey key, ManagedBitmapCache.ManagedBitmap value) {
        Set<ManagedBitmapCache.ManagedBitmap> set = this.mMap.get(key);
        if (set == null) {
            set = ManagedBitmapUtils.createSet();
            this.mMap.put(key, set);
        }
        set.add(value);
        this.mSizeBytes += ManagedBitmapUtils.getManagedBitmapByteCount(value);
    }

    public void removeManagedBitmap(ManagedBitmapKey key, ManagedBitmapCache.ManagedBitmap value) {
        Set<ManagedBitmapCache.ManagedBitmap> set = this.mMap.get(key);
        if (set == null || !set.remove(value)) {
            return;
        }
        if (set.isEmpty()) {
            this.mMap.remove(key);
        }
        this.mSizeBytes -= ManagedBitmapUtils.getManagedBitmapByteCount(value);
    }

    public int getSizeBytes() {
        return this.mSizeBytes;
    }

    public Set<ManagedBitmapCache.ManagedBitmap> get(ManagedBitmapKey key) {
        return this.mMap.get(key);
    }
}
