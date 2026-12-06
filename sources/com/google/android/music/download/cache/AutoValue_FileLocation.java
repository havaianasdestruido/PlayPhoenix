package com.google.android.music.download.cache;

import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.download.cache.FileLocation;
import java.io.File;

/* loaded from: classes.dex */
final class AutoValue_FileLocation extends FileLocation {
    private final int cacheType;
    private final File fullPath;
    private final boolean isHighestFidelity;
    private final int quality;
    private final CacheUtils.StorageType storageType;

    private AutoValue_FileLocation(File fullPath, CacheUtils.StorageType storageType, int cacheType, int quality, boolean isHighestFidelity) {
        this.fullPath = fullPath;
        this.storageType = storageType;
        this.cacheType = cacheType;
        this.quality = quality;
        this.isHighestFidelity = isHighestFidelity;
    }

    @Override // com.google.android.music.download.cache.FileLocation
    public File getFullPath() {
        return this.fullPath;
    }

    @Override // com.google.android.music.download.cache.FileLocation
    public CacheUtils.StorageType getStorageType() {
        return this.storageType;
    }

    @Override // com.google.android.music.download.cache.FileLocation
    public int getCacheType() {
        return this.cacheType;
    }

    @Override // com.google.android.music.download.cache.FileLocation
    public int getQuality() {
        return this.quality;
    }

    @Override // com.google.android.music.download.cache.FileLocation
    public boolean getIsHighestFidelity() {
        return this.isHighestFidelity;
    }

    public String toString() {
        String valueOf = String.valueOf(this.fullPath);
        String valueOf2 = String.valueOf(this.storageType);
        int i = this.cacheType;
        int i2 = this.quality;
        boolean z = this.isHighestFidelity;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 106 + String.valueOf(valueOf2).length());
        sb.append("FileLocation{fullPath=");
        sb.append(valueOf);
        sb.append(", storageType=");
        sb.append(valueOf2);
        sb.append(", cacheType=");
        sb.append(i);
        sb.append(", quality=");
        sb.append(i2);
        sb.append(", isHighestFidelity=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof FileLocation) {
            FileLocation fileLocation = (FileLocation) o;
            return this.fullPath.equals(fileLocation.getFullPath()) && this.storageType.equals(fileLocation.getStorageType()) && this.cacheType == fileLocation.getCacheType() && this.quality == fileLocation.getQuality() && this.isHighestFidelity == fileLocation.getIsHighestFidelity();
        }
        return false;
    }

    public int hashCode() {
        return ((((((((this.fullPath.hashCode() ^ 1000003) * 1000003) ^ this.storageType.hashCode()) * 1000003) ^ this.cacheType) * 1000003) ^ this.quality) * 1000003) ^ (this.isHighestFidelity ? 1231 : 1237);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Builder extends FileLocation.Builder {
        private Integer cacheType;
        private File fullPath;
        private Boolean isHighestFidelity;
        private Integer quality;
        private CacheUtils.StorageType storageType;

        @Override // com.google.android.music.download.cache.FileLocation.Builder
        public FileLocation.Builder setFullPath(File fullPath) {
            if (fullPath == null) {
                throw new NullPointerException("Null fullPath");
            }
            this.fullPath = fullPath;
            return this;
        }

        @Override // com.google.android.music.download.cache.FileLocation.Builder
        public FileLocation.Builder setStorageType(CacheUtils.StorageType storageType) {
            if (storageType == null) {
                throw new NullPointerException("Null storageType");
            }
            this.storageType = storageType;
            return this;
        }

        @Override // com.google.android.music.download.cache.FileLocation.Builder
        public FileLocation.Builder setCacheType(int cacheType) {
            this.cacheType = Integer.valueOf(cacheType);
            return this;
        }

        @Override // com.google.android.music.download.cache.FileLocation.Builder
        public FileLocation.Builder setQuality(int quality) {
            this.quality = Integer.valueOf(quality);
            return this;
        }

        @Override // com.google.android.music.download.cache.FileLocation.Builder
        public FileLocation.Builder setIsHighestFidelity(boolean isHighestFidelity) {
            this.isHighestFidelity = Boolean.valueOf(isHighestFidelity);
            return this;
        }

        @Override // com.google.android.music.download.cache.FileLocation.Builder
        public FileLocation build() {
            String concat = this.fullPath == null ? String.valueOf("").concat(" fullPath") : "";
            if (this.storageType == null) {
                concat = String.valueOf(concat).concat(" storageType");
            }
            if (this.cacheType == null) {
                concat = String.valueOf(concat).concat(" cacheType");
            }
            if (this.quality == null) {
                concat = String.valueOf(concat).concat(" quality");
            }
            if (this.isHighestFidelity == null) {
                concat = String.valueOf(concat).concat(" isHighestFidelity");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_FileLocation(this.fullPath, this.storageType, this.cacheType.intValue(), this.quality.intValue(), this.isHighestFidelity.booleanValue());
        }
    }
}
