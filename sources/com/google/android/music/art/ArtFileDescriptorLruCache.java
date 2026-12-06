package com.google.android.music.art;

import android.os.ParcelFileDescriptor;
import android.support.v4.util.LruCache;
import com.google.android.music.log.Log;
import com.google.android.music.utils.IOUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ArtFileDescriptorLruCache {
    private static final boolean LOGV = ArtResolverFactory.LOGV;
    private final LruCache<String, ArtFileInfo> mCache;

    public ArtFileDescriptorLruCache(int maxSize) {
        this.mCache = new ArtFileInfoLruCache(maxSize);
    }

    public synchronized ParcelFileDescriptor get(String key, int minSize) {
        ArtFileInfo artFileInfo = this.mCache.get(key);
        if (artFileInfo != null && (artFileInfo.requestedSize >= minSize || artFileInfo.actualSize >= minSize)) {
            if (!IOUtils.isParcelFileDescriptorValid(artFileInfo.pfd)) {
                this.mCache.remove(key);
                return null;
            }
            return artFileInfo.pfd;
        }
        return null;
    }

    public synchronized ArtFileInfo put(String key, ParcelFileDescriptor pfd, int requestedSize, int actualSize) {
        ArtFileInfo artFileInfo;
        artFileInfo = this.mCache.get(key);
        if (artFileInfo == null) {
            artFileInfo = new ArtFileInfo(pfd, requestedSize, actualSize);
            this.mCache.put(key, artFileInfo);
        } else if (requestedSize > artFileInfo.requestedSize) {
            if (artFileInfo.actualSize >= actualSize) {
                artFileInfo.requestedSize = requestedSize;
                IOUtils.safeClose(pfd);
            } else {
                artFileInfo = new ArtFileInfo(pfd, requestedSize, actualSize);
                this.mCache.put(key, artFileInfo);
            }
        } else if (actualSize > artFileInfo.actualSize) {
            artFileInfo = new ArtFileInfo(pfd, requestedSize, actualSize);
            this.mCache.put(key, artFileInfo);
        } else if (artFileInfo.pfd != pfd) {
            IOUtils.safeClose(pfd);
        }
        return artFileInfo;
    }

    public void clear() {
        this.mCache.evictAll();
    }

    /* loaded from: classes.dex */
    private static class ArtFileInfoLruCache extends LruCache<String, ArtFileInfo> {
        public ArtFileInfoLruCache(int maxSize) {
            super(maxSize);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.support.v4.util.LruCache
        public void entryRemoved(boolean evicted, String key, ArtFileInfo oldValue, ArtFileInfo newValue) {
            if (oldValue != null && (newValue == null || oldValue.pfd != newValue.pfd)) {
                if (ArtFileDescriptorLruCache.LOGV) {
                    String valueOf = String.valueOf(key);
                    Log.v("FileDescriptorCache", valueOf.length() != 0 ? "Evicting entry: ".concat(valueOf) : new String("Evicting entry: "));
                }
                IOUtils.safeClose(oldValue.pfd);
            }
            super.entryRemoved(evicted, (boolean) key, oldValue, newValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ArtFileInfo {
        public final int actualSize;
        public final ParcelFileDescriptor pfd;
        public int requestedSize;

        public ArtFileInfo(ParcelFileDescriptor pfd, int requestedSize, int actualSize) {
            this.pfd = pfd;
            this.requestedSize = requestedSize;
            this.actualSize = actualSize;
        }
    }
}
