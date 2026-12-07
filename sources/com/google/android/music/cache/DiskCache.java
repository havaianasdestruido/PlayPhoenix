package com.google.android.music.cache;

import android.util.Log;
import com.google.android.music.cache.nano.MusicCacheMetadata;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.IOUtils;
import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import com.google.protobuf.MessageLite;
import com.google.protobuf.nano.MessageNano;
import com.jakewharton.disklrucache.DiskLruCache;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class DiskCache implements Cache {
    private final File mCacheDir;
    private final Clock mClock;
    private DiskLruCache mDiskLruCache;
    private final int mMaxBytes;
    private final ReadContextFactory mReadContextFactory;

    public DiskCache(File cacheDir, int maxBytes, Clock clock, ReadContextFactory readContextFactory) {
        this.mCacheDir = cacheDir;
        this.mMaxBytes = maxBytes;
        this.mClock = clock;
        this.mReadContextFactory = readContextFactory;
    }

    private synchronized DiskLruCache getDiskLruCache() throws IOException {
        if (this.mDiskLruCache == null) {
            this.mDiskLruCache = DiskLruCache.open(this.mCacheDir, 8261, 2, this.mMaxBytes);
        }
        return this.mDiskLruCache;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        if (r0 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        r0.abortUnlessCommitted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
        if (r0 == null) goto L16;
     */
    @Override // com.google.android.music.cache.Cache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void putString(java.lang.String r5, java.lang.String r6, long r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.common.base.Preconditions.checkNotNull(r5)     // Catch: java.lang.Throwable -> L41
            com.google.common.base.Preconditions.checkNotNull(r6)     // Catch: java.lang.Throwable -> L41
            r0 = 0
            r2 = 0
            int r3 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r3 >= 0) goto L17
            r0 = -1
            int r3 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r3 != 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L18
        L17:
            r0 = 1
        L18:
            com.google.common.base.Preconditions.checkArgument(r0)     // Catch: java.lang.Throwable -> L41
            r0 = 0
            com.jakewharton.disklrucache.DiskLruCache$Editor r0 = r4.newEditorWithMetadata(r5, r7)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e
            r0.set(r2, r6)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e
            r0.commit()     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e
            if (r0 == 0) goto L39
        L28:
            r0.abortUnlessCommitted()     // Catch: java.lang.Throwable -> L41
            goto L39
        L2c:
            r5 = move-exception
            goto L3b
        L2e:
            r5 = move-exception
            java.lang.String r6 = "DiskCache"
            java.lang.String r7 = "Error saving value to disk cache: "
            android.util.Log.e(r6, r7, r5)     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L39
            goto L28
        L39:
            monitor-exit(r4)
            return
        L3b:
            if (r0 == 0) goto L40
            r0.abortUnlessCommitted()     // Catch: java.lang.Throwable -> L41
        L40:
            throw r5     // Catch: java.lang.Throwable -> L41
        L41:
            r5 = move-exception
            monitor-exit(r4)
            goto L45
        L44:
            throw r5
        L45:
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.cache.DiskCache.putString(java.lang.String, java.lang.String, long):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:2|3|(10:8|9|10|11|12|13|14|15|(1:17)|18)|42|9|10|11|12|13|14|15|(0)|18) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
        r7 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
        r7 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
        r4 = r0;
        r0 = r6;
        r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
        r7 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003f, code lost:
        r7 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
        android.util.Log.e("DiskCache", "Error saving value to disk cache: ", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
        com.google.android.music.utils.IOUtils.safeClose(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
        if (r0 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004d, code lost:
        r0.abortUnlessCommitted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0052, code lost:
        r7 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0053, code lost:
        r4 = r0;
        r0 = r6;
        r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0056, code lost:
        com.google.android.music.utils.IOUtils.safeClose(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0059, code lost:
        if (r6 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005b, code lost:
        r6.abortUnlessCommitted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005e, code lost:
        throw r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #5 {, blocks: (B:3:0x0001, B:10:0x0018, B:14:0x002c, B:16:0x0031, B:34:0x0056, B:36:0x005b, B:37:0x005e, B:27:0x0048, B:29:0x004d), top: B:43:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b A[Catch: all -> 0x005f, TryCatch #5 {, blocks: (B:3:0x0001, B:10:0x0018, B:14:0x002c, B:16:0x0031, B:34:0x0056, B:36:0x005b, B:37:0x005e, B:27:0x0048, B:29:0x004d), top: B:43:0x0001 }] */
    @Override // com.google.android.music.cache.Cache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void putProtoLite(java.lang.String r6, com.google.protobuf.MessageLite r7, long r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            com.google.common.base.Preconditions.checkNotNull(r6)     // Catch: java.lang.Throwable -> L5f
            com.google.common.base.Preconditions.checkNotNull(r7)     // Catch: java.lang.Throwable -> L5f
            r0 = 0
            r2 = 0
            int r3 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r3 >= 0) goto L17
            r0 = -1
            int r3 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r3 != 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L18
        L17:
            r0 = 1
        L18:
            com.google.common.base.Preconditions.checkArgument(r0)     // Catch: java.lang.Throwable -> L5f
            r0 = 0
            com.jakewharton.disklrucache.DiskLruCache$Editor r6 = r5.newEditorWithMetadata(r6, r8)     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3f
            java.io.OutputStream r0 = r6.newOutputStream(r2)     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
            r7.writeTo(r0)     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
            r6.commit()     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
            com.google.android.music.utils.IOUtils.safeClose(r0)     // Catch: java.lang.Throwable -> L5f
            if (r6 == 0) goto L50
            r6.abortUnlessCommitted()     // Catch: java.lang.Throwable -> L5f
            goto L50
        L35:
            r7 = move-exception
            goto L56
        L37:
            r7 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
            goto L41
        L3c:
            r7 = move-exception
            r6 = r0
            goto L56
        L3f:
            r7 = move-exception
            r6 = r0
        L41:
            java.lang.String r8 = "DiskCache"
            java.lang.String r9 = "Error saving value to disk cache: "
            android.util.Log.e(r8, r9, r7)     // Catch: java.lang.Throwable -> L52
            com.google.android.music.utils.IOUtils.safeClose(r6)     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L50
            r0.abortUnlessCommitted()     // Catch: java.lang.Throwable -> L5f
        L50:
            monitor-exit(r5)
            return
        L52:
            r7 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
        L56:
            com.google.android.music.utils.IOUtils.safeClose(r0)     // Catch: java.lang.Throwable -> L5f
            if (r6 == 0) goto L5e
            r6.abortUnlessCommitted()     // Catch: java.lang.Throwable -> L5f
        L5e:
            throw r7     // Catch: java.lang.Throwable -> L5f
        L5f:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.cache.DiskCache.putProtoLite(java.lang.String, com.google.protobuf.MessageLite, long):void");
    }

    @Override // com.google.android.music.cache.Cache
    public synchronized Entry<String> getStringEntry(String key, ReadPolicy readPolicy) {
        DiskLruCache.Snapshot snapshot;
        Preconditions.checkNotNull(key);
        try {
            snapshot = getDiskLruCache().get(key);
            if (snapshot == null) {
                IOUtils.safeClose(snapshot);
                return null;
            }
            try {
                try {
                    Entry<String> newEntry = newEntry(key, snapshot.getString(0), snapshot, readPolicy);
                    IOUtils.safeClose(snapshot);
                    return newEntry;
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(snapshot);
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                Log.e("DiskCache", "Unable to read from cache", e);
                IOUtils.safeClose(snapshot);
                return null;
            }
        } catch (IOException e) {
            snapshot = null;
        } catch (Throwable th) {
            snapshot = null;
            IOUtils.safeClose(snapshot);
            if (th instanceof RuntimeException) { throw (RuntimeException) th; } if (th instanceof Error) { throw (Error) th; } throw new RuntimeException(th);
        }
        throw new AssertionError("Unreachable");
    }

    @Override // com.google.android.music.cache.Cache
    public synchronized <T extends MessageLite> Entry<T> getProtoLiteEntry(String key, T defaultInstance, ReadPolicy readPolicy) {
        DiskLruCache.Snapshot snapshot;
        Closeable closeable;
        InputStream inputStream;
        Preconditions.checkNotNull(key);
        try {
            try {
                snapshot = getDiskLruCache().get(key);
                if (snapshot == null) {
                    IOUtils.safeClose(null);
                    IOUtils.safeClose(snapshot);
                    return null;
                }
                try {
                    if (false) { throw (IOException) null; }
                    inputStream = snapshot.getInputStream(0);
                } catch (IOException e) {
                    e = e;
                    inputStream = null;
                } catch (Throwable th) {
                    th = th;
                    closeable = null;
                    IOUtils.safeClose(closeable);
                    IOUtils.safeClose(snapshot);
                    throw th;
                }
                try {
                    Entry<T> newEntry = (Entry<T>) newEntry(key, defaultInstance.getParserForType().parseFrom(inputStream), snapshot, readPolicy);
                    IOUtils.safeClose(inputStream);
                    IOUtils.safeClose(snapshot);
                    return newEntry;
                } catch (IOException e) {
                    Log.e("DiskCache", "Unable to read from cache", e);
                    IOUtils.safeClose(inputStream);
                    IOUtils.safeClose(snapshot);
                    return null;
                }
            } catch (IOException e) {
                snapshot = null;
                inputStream = null;
            } catch (Throwable th) {
                snapshot = null;
                closeable = null;
            }
        } catch (Throwable th) {
        }
        throw new AssertionError("Unreachable");
    }

    @Override // com.google.android.music.cache.Cache
    public void setExpirationForKey(String key, long expirationMillis) {
        DiskLruCache.Editor editor;
        InputStream inputStream = null;
        try {
            editor = newEditor(key);
            try {
                inputStream = editor.newInputStream(1);
                if (inputStream == null) {
                    return;
                }
                MusicCacheMetadata.CacheMetadata parseFrom = MusicCacheMetadata.CacheMetadata.parseFrom(ByteStreams.toByteArray(inputStream));
                parseFrom.setCreationTime(this.mClock.nowAsDate().getTime());
                parseFrom.setExpirationMilliseconds(expirationMillis);
                OutputStream newOutputStream = editor.newOutputStream(1);
                newOutputStream.write(MessageNano.toByteArray(parseFrom));
                IOUtils.safeClose(newOutputStream);
                editor.commit();
            } catch (IOException e) {
                e = e;
                Log.e("DiskCache", "Error setting new expiration for entry: ", e);
                if (editor != null) {
                    editor.abortUnlessCommitted();
                }
                IOUtils.safeClose(inputStream);
            }
        } catch (IOException e) {
            editor = null;
        }
    }

    @Override // com.google.android.music.cache.Cache
    public synchronized void removeAll() {
        try {
            getDiskLruCache().delete();
        } catch (IOException e) {
            Log.e("DiskCache", "Error clearing the cache", e);
        }
        this.mDiskLruCache = null;
    }

    private DiskLruCache.Editor newEditorWithMetadata(String key, long expireMilliseconds) throws IOException {
        ReadContext currentReadContext = this.mReadContextFactory.getCurrentReadContext();
        MusicCacheMetadata.CacheMetadata expirationMilliseconds = new MusicCacheMetadata.CacheMetadata().setAccountId(currentReadContext.accountId()).setBuildVersion(currentReadContext.buildVersion()).setCreationTime(currentReadContext.time()).setExpirationMilliseconds(expireMilliseconds);
        DiskLruCache.Editor newEditor = newEditor(key);
        OutputStream newOutputStream = newEditor.newOutputStream(1);
        try {
            newOutputStream.write(MessageNano.toByteArray(expirationMilliseconds));
            return newEditor;
        } finally {
            IOUtils.safeClose(newOutputStream);
        }
    }

    private DiskLruCache.Editor newEditor(String key) throws IOException {
        DiskLruCache.Editor edit = getDiskLruCache().edit(key);
        if (edit == null) {
            throw new IllegalStateException("Concurrent edit detected for key.");
        }
        return edit;
    }

    private <T> Entry<T> newEntry(String key, T value, DiskLruCache.Snapshot snapshot, ReadPolicy readPolicy) throws IOException {
        InputStream inputStream = snapshot.getInputStream(1);
        try {
            MusicCacheMetadata.CacheMetadata parseFrom = MusicCacheMetadata.CacheMetadata.parseFrom(ByteStreams.toByteArray(inputStream));
            IOUtils.safeClose(inputStream);
            Entry<T> build = Entry.<T>newBuilder().key(key).value(value).accountId(parseFrom.getAccountId()).buildVersion(parseFrom.getBuildVersion()).creationTime(parseFrom.getCreationTime()).expirationMilliseconds(parseFrom.getExpirationMilliseconds()).build();
            if (readPolicy.isReadAllowed(this.mReadContextFactory.getCurrentReadContext(), build)) {
                return build;
            }
            return null;
        } catch (Throwable th) {
            IOUtils.safeClose(inputStream);
            throw th;
        }
    }
}
