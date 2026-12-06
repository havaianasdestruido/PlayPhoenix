package com.google.android.music.download.cache;

import com.google.android.music.download.cache.AutoValue_FileLocation;
import com.google.android.music.download.cache.CacheUtils;
import java.io.File;

/* loaded from: classes.dex */
public abstract class FileLocation {

    /* loaded from: classes.dex */
    static abstract class Builder {
        public abstract FileLocation build();

        public abstract Builder setCacheType(int cacheType);

        public abstract Builder setFullPath(File file);

        public abstract Builder setIsHighestFidelity(boolean isHighestFidelity);

        public abstract Builder setQuality(int quality);

        public abstract Builder setStorageType(CacheUtils.StorageType storageType);
    }

    public abstract int getCacheType();

    public abstract File getFullPath();

    public abstract boolean getIsHighestFidelity();

    public abstract int getQuality();

    public abstract CacheUtils.StorageType getStorageType();

    public static Builder newBuilder() {
        return new AutoValue_FileLocation.Builder();
    }

    public int getSchemaValueForStorageType() {
        return CacheUtils.getSchemaValueForStorageType(getStorageType());
    }

    public int getSchemaValueForCacheType() {
        int cacheType = getCacheType();
        if (cacheType == 2) {
            return 100;
        }
        if (cacheType != 3) {
            return 0;
        }
        return 200;
    }

    public static int getCacheTypeForSchemaValue(int schemaValue) {
        if (schemaValue != 0) {
            if (schemaValue != 100) {
                if (schemaValue == 200 || schemaValue == 300) {
                    return 3;
                }
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unknown schema value: ");
                sb.append(schemaValue);
                throw new IllegalArgumentException(sb.toString());
            }
            return 2;
        }
        return 1;
    }
}
