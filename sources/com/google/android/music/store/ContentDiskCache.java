package com.google.android.music.store;

import android.content.Context;
import android.util.Log;
import com.google.android.music.api.MediaSessionConstants;
import com.google.android.music.utils.Clock;
import com.google.common.base.Preconditions;
import com.google.common.io.Closeables;
import com.google.protobuf.MessageLite;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class ContentDiskCache {
    private static final Pattern FILE_PATTERN = Pattern.compile("(\\d+)-(\\d+)-(\\d+)-([10])-(.*)");
    private final String SEPARATOR;
    private final int mBuildVersion;
    private final File mCacheDir;
    private final Clock mClock;

    /* loaded from: classes2.dex */
    public static abstract class Entry<T> {
        public abstract long getExpirationTimeMillis();

        public abstract T getObject();

        /* JADX INFO: Access modifiers changed from: private */
        public static <T> Entry<T> create(T object, long expirationTimeMillis) {
            Preconditions.checkNotNull(object);
            Preconditions.checkArgument(expirationTimeMillis >= 0);
            return new AutoValue_ContentDiskCache_Entry(object, expirationTimeMillis);
        }
    }

    ContentDiskCache(File cacheDir, Clock clock, int buildVersion) {
        this.SEPARATOR = "-";
        this.mClock = clock;
        this.mCacheDir = cacheDir;
        if (!cacheDir.exists()) {
            this.mCacheDir.mkdir();
        }
        this.mBuildVersion = buildVersion;
    }

    public ContentDiskCache(Context context, Clock clock) {
        this(new File(context.getCacheDir(), MediaSessionConstants.AUDIO_PREVIEW_CONTENT), clock, 8261);
    }

    public void remove(final String key) {
        Preconditions.checkNotNull(key);
        File[] cacheFilesForKey = getCacheFilesForKey(key);
        if (cacheFilesForKey == null) {
            Log.wtf("ContentDiskCache", "unable to get any files in cache dir");
            return;
        }
        if (cacheFilesForKey.length > 1) {
            Log.wtf("ContentDiskCache", "unexpected # of files matching key, should only be at most one");
        }
        for (File file : cacheFilesForKey) {
            file.delete();
        }
    }

    public synchronized void putProtoLite(final String key, final MessageLite lite, final long expirationMillis) {
        putProtoLite(key, lite, expirationMillis, false);
    }

    private synchronized void putProtoLite(final String key, final MessageLite lite, final long expirationMillis, boolean allowStale) {
        String str;
        String str2;
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(lite);
        Preconditions.checkArgument(expirationMillis >= 0);
        remove(key);
        File file = new File(this.mCacheDir, getFileName(key, expirationMillis, allowStale));
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    lite.writeDelimitedTo(fileOutputStream2);
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    Log.wtf("ContentDiskCache", "error writing to file", e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            str = "ContentDiskCache";
                            str2 = "error closing output file";
                            Log.wtf(str, str2, e2);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            Log.wtf("ContentDiskCache", "error closing output file", e3);
                        }
                    }
                    throw th;
                }
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    str = "ContentDiskCache";
                    str2 = "error closing output file";
                    Log.wtf(str, str2, e4);
                }
            } catch (IOException e5) {
                /* JADX unused: e = e5; */
            }
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
    }

    public synchronized <T extends MessageLite> Entry<T> getProtoLiteCacheEntry(String key, T defaultInstance) {
        FileInputStream fileInputStream;
        Preconditions.checkNotNull(key);
        File cacheFileForKey = getCacheFileForKey(key);
        Entry<T> entry = null;
        try {
            if (cacheFileForKey != null) {
                try {
                    fileInputStream = new FileInputStream(cacheFileForKey);
                } catch (IOException e) {
                    e = e;
                    fileInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    Closeables.closeQuietly((java.io.InputStream) null);
                    throw th;
                }
                try {
                    MessageLite parseDelimitedFrom = defaultInstance.getParserForType().parseDelimitedFrom(fileInputStream);
                    if (parseDelimitedFrom != null) {
                        entry = Entry.create((T) parseDelimitedFrom, getExpirationTimeMillis(cacheFileForKey));
                    }
                    Closeables.closeQuietly(fileInputStream);
                    return entry;
                } catch (IOException e2) {
                    Log.e("ContentDiskCache", "error reading from file", e2);
                    Closeables.closeQuietly(fileInputStream);
                    return null;
                }
            }
            return null;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
        return null;
    }

    public synchronized <T extends MessageLite> T getProtoLite(String key, T defaultInstance) {
        Entry<T> protoLiteCacheEntry;
        protoLiteCacheEntry = getProtoLiteCacheEntry(key, defaultInstance);
        return protoLiteCacheEntry != null ? protoLiteCacheEntry.getObject() : null;
    }

    private File getCacheFileForKey(final String key) {
        File[] cacheFilesForKey = getCacheFilesForKey(key);
        if (cacheFilesForKey == null) {
            Log.wtf("ContentDiskCache", "unable to get any files in cache dir");
            return null;
        } else if (cacheFilesForKey.length == 0) {
            return null;
        } else {
            if (cacheFilesForKey.length != 1) {
                Log.wtf("ContentDiskCache", "unexpected # of files matching key, should only be at most one");
                for (File file : cacheFilesForKey) {
                    file.delete();
                }
            } else if (getBuildVersion(cacheFilesForKey[0]) == this.mBuildVersion && (!isExpired(cacheFilesForKey[0]) || getAllowStale(cacheFilesForKey[0]))) {
                return cacheFilesForKey[0];
            } else {
                cacheFilesForKey[0].delete();
            }
            return null;
        }
    }

    private boolean isExpired(File file) {
        return getExpirationTimeMillis(file) <= this.mClock.nowAsDate().getTime();
    }

    private File[] getCacheFilesForKey(final String key) {
        return this.mCacheDir.listFiles(new FileFilter() { // from class: com.google.android.music.store.ContentDiskCache.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return key.equals(ContentDiskCache.this.getKey(file)) && 2 == ContentDiskCache.this.getFileFormatVersion(file);
            }
        });
    }

    private String getFileName(String key, long expirationMillis, boolean allowStale) {
        long time = this.mClock.nowAsDate().getTime() + expirationMillis;
        int i = this.mBuildVersion;
        StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 47);
        sb.append("2-");
        sb.append(time);
        sb.append("-");
        sb.append(i);
        sb.append("-");
        sb.append(allowStale ? 1 : 0);
        sb.append("-");
        sb.append(key);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getKey(File file) {
        Matcher matcher = FILE_PATTERN.matcher(file.getName());
        if (matcher.matches()) {
            return matcher.group(5);
        }
        return null;
    }

    private long getExpirationTimeMillis(File file) throws NumberFormatException {
        Matcher matcher = FILE_PATTERN.matcher(file.getName());
        if (matcher.matches()) {
            return Long.parseLong(matcher.group(2));
        }
        return 0L;
    }

    public synchronized void clear() {
        File[] listFiles = this.mCacheDir.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
    }

    private int getBuildVersion(File file) {
        Matcher matcher = FILE_PATTERN.matcher(file.getName());
        if (matcher.matches()) {
            return Integer.parseInt(matcher.group(3));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getFileFormatVersion(File file) {
        Matcher matcher = FILE_PATTERN.matcher(file.getName());
        if (matcher.matches()) {
            return Integer.parseInt(matcher.group(1));
        }
        return 0;
    }

    private boolean getAllowStale(File file) {
        Matcher matcher = FILE_PATTERN.matcher(file.getName());
        return matcher.matches() && Integer.parseInt(matcher.group(4)) != 0;
    }

    public void deleteOrphanedFiles() {
        File[] listFiles = this.mCacheDir.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (getFileFormatVersion(file) != 2 || getBuildVersion(file) != this.mBuildVersion) {
                    file.delete();
                }
            }
        }
    }
}
