package com.google.android.music.download.cache;

import android.os.Build;
import android.os.StatFs;
import android.util.Log;
import java.io.File;

/* loaded from: classes.dex */
public class FileSystemImpl implements FileSystem {
    private final FilteredFileDeleter mFilteredFileDeleter;

    public FileSystemImpl(FilteredFileDeleter filteredFileDeleter) {
        this.mFilteredFileDeleter = filteredFileDeleter;
    }

    @Override // com.google.android.music.download.cache.FileSystem
    public long getLength(File f) {
        return f.length();
    }

    @Override // com.google.android.music.download.cache.FileSystem
    public boolean delete(File f) {
        if (!this.mFilteredFileDeleter.shouldFilterFile(f)) {
            String valueOf = String.valueOf(f.getAbsolutePath());
            Log.i("FileSystemImpl", valueOf.length() != 0 ? "Deleting file : ".concat(valueOf) : new String("Deleting file : "));
            if (f.delete()) {
                String valueOf2 = String.valueOf(f.getAbsolutePath());
                Log.i("FileSystemImpl", valueOf2.length() != 0 ? "Deleted file : ".concat(valueOf2) : new String("Deleted file : "));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.google.android.music.download.cache.FileSystem
    public boolean exists(File f) {
        return f.exists();
    }

    @Override // com.google.android.music.download.cache.FileSystem
    public long getFreeSpace(File location) {
        try {
            StatFs statFs = new StatFs(location.getAbsolutePath());
            if (Build.VERSION.SDK_INT < 18) {
                return statFs.getAvailableBlocks() * statFs.getBlockSize();
            }
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } catch (IllegalArgumentException e) {
            Log.e("FileSystemImpl", "error in StatFs", e);
            return 0L;
        }
    }

    @Override // com.google.android.music.download.cache.FileSystem
    public long getTotalSpace(File location) {
        try {
            StatFs statFs = new StatFs(location.getAbsolutePath());
            return statFs.getBlockCount() * statFs.getBlockSize();
        } catch (IllegalArgumentException e) {
            Log.e("FileSystemImpl", "error in StatFs", e);
            return 0L;
        }
    }
}
