package com.google.android.music.download.cache;

import android.util.Log;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.utils.IOUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.UUID;

/* loaded from: classes.dex */
public final class CacheLocation {
    private static final Object UUID_LOCK = new Object();
    private final File mPath;
    private final CacheUtils.StorageType mStorageType;

    public CacheLocation(File path, CacheUtils.StorageType storageType) {
        if (path == null) {
            throw new IllegalArgumentException("The path provided is null");
        }
        if (storageType == null) {
            throw new IllegalArgumentException("The storageType provided is null");
        }
        this.mPath = path;
        this.mStorageType = storageType;
    }

    public File getPath() {
        return this.mPath;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CacheLocation cacheLocation = (CacheLocation) o;
        if (this.mPath.equals(cacheLocation.mPath) && this.mStorageType == cacheLocation.mStorageType) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.mPath.hashCode() * 31) + this.mStorageType.hashCode();
    }

    public File getCacheFile(String relativePath) {
        return new File(this.mPath, relativePath);
    }

    public CacheUtils.StorageType getStorageType() {
        return this.mStorageType;
    }

    public int getSchemaValueForStorageType() {
        return CacheUtils.getSchemaValueForStorageType(this.mStorageType);
    }

    public UUID getVolumeId() {
        if (this.mPath.exists()) {
            File file = new File(this.mPath, "._playmusicid");
            if (!file.exists()) {
                file = new File(this.mPath.getParentFile(), "._playmusicid");
            }
            try {
                String str = new String(IOUtils.readSmallStream(new FileInputStream(file), 100), "UTF-8");
                try {
                    return UUID.fromString(str);
                } catch (IllegalArgumentException e) {
                    Log.e("CacheLocation", String.format("Error converting the string %s into a UUID from file %s", str, file));
                    return null;
                }
            } catch (FileNotFoundException e2) {
                return null;
            } catch (IOException e3) {
                Log.e("CacheLocation", String.format("Error getting volumeId for path %s due to: %s", this.mPath, e3));
                return null;
            }
        }
        return null;
    }

    public UUID createVolumeIdIfMissing() {
        OutputStreamWriter outputStreamWriter = null;
        synchronized (UUID_LOCK) {
            UUID volumeId = getVolumeId();
            if (volumeId != null) {
                return volumeId;
            }
            UUID randomUUID = UUID.randomUUID();
            if (this.mPath.exists()) {
                try {
                    try {
                        outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(this.mPath, "._playmusicid").getCanonicalFile()), "UTF-8");
                    } catch (IOException e) {
                        e = e;
                        outputStreamWriter = null;
                    } catch (Throwable th) {
                        th = th;
                        outputStreamWriter = null;
                        IOUtils.safeClose(outputStreamWriter);
                        throw th;
                    }
                    try {
                        outputStreamWriter.write(randomUUID.toString());
                        IOUtils.safeClose(outputStreamWriter);
                    } catch (IOException e) {
                        Log.e("CacheLocation", String.format("Unable to write volume ID file at path: %s, got %s", new File(this.mPath, "._playmusicid"), e));
                        IOUtils.safeClose(outputStreamWriter);
                        randomUUID = null;
                        return randomUUID;
                    }
                    return randomUUID;
                } catch (Throwable th) {
                    IOUtils.safeClose(outputStreamWriter);
                    if (th instanceof RuntimeException) { throw (RuntimeException) th; } if (th instanceof Error) { throw (Error) th; } throw new RuntimeException(th);
                }
            }
            throw new UnsupportedOperationException("Directory needs to be created before attempting to add a volume ID to it");
        }
    }

    public boolean hasMusicFiles() {
        if (this.mPath.exists() && this.mPath.isDirectory()) {
            if (getVolumeId() != null) {
                return true;
            }
            File[] listFiles = this.mPath.listFiles();
            return listFiles != null && listFiles.length > 0;
        }
        return false;
    }

    public String toString() {
        return "path=" + this.mPath.getAbsolutePath() + " type=" + this.mStorageType;
    }
}
