package com.google.android.music.art;

import android.content.Context;
import android.os.Handler;
import android.support.v4.util.SimpleArrayMap;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.art.ArtRequestItemLoader;
import com.google.android.music.art.ManagedBitmapCache;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class SourceBitmapLoader {
    private final SourceBitmapCreator mBitmapLoaderHelper;
    private final ArtRequestItemLoader mFileDescriptorLoader;
    private final ArtFileDescriptorLruCache mFilesCache;
    private static final boolean LOGV = ArtResolverImpl.LOGV;
    private static final List<ManagedBitmapCache.ManagedBitmap> EMPTY_LIST = Collections.emptyList();
    private final SimpleArrayMap<ArtRequest, OnBitmapsLoadedListener> mRequestToListenerMap = new SimpleArrayMap<>();
    private final ArtRequestItemLoader.Listener mPartOneListener = new ArtRequestItemLoader.Listener() { // from class: com.google.android.music.art.SourceBitmapLoader.1
        @Override // com.google.android.music.art.ArtRequestItemLoader.Listener
        public void onLoadingComplete(ArtRequest request) {
            List<ManagedBitmapCache.ManagedBitmap> list = SourceBitmapLoader.EMPTY_LIST;
            try {
                if (request.externalChangeState(20)) {
                    list = SourceBitmapLoader.this.mBitmapLoaderHelper.getBitmaps(request);
                }
            } finally {
                SourceBitmapLoader.this.notifyRequestListener(request, list);
            }
        }
    };

    /* loaded from: classes.dex */
    public interface OnBitmapsLoadedListener {
        void onBitmapsPopulated(ArtRequest request, List<ManagedBitmapCache.ManagedBitmap> bitmaps);
    }

    public SourceBitmapLoader(Context context, ManagedBitmapCache bitmapCache, Handler backgroundWorker) {
        this.mFilesCache = new ArtFileDescriptorLruCache(Gservices.getInt(context.getContentResolver(), "music_artresolver_max_file_descriptors", 60));
        this.mFileDescriptorLoader = new ArtRequestItemLoader(context, this.mFilesCache, bitmapCache, backgroundWorker);
        this.mBitmapLoaderHelper = new SourceBitmapCreator(context, bitmapCache, this.mFileDescriptorLoader);
    }

    public void getSourceBitmaps(final ArtRequest request, OnBitmapsLoadedListener listener, boolean sync) {
        if (LOGV) {
            String valueOf = String.valueOf(request);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
            sb.append("processRequest: request=");
            sb.append(valueOf);
            Log.v("SourceBitmapLoader", sb.toString());
        }
        if (!request.externalChangeState(12)) {
            listener.onBitmapsPopulated(request, EMPTY_LIST);
            return;
        }
        synchronized (this.mRequestToListenerMap) {
            this.mRequestToListenerMap.put(request, listener);
        }
        this.mFileDescriptorLoader.retrieveNeededItems(request, this.mPartOneListener, sync);
    }

    public void clearCache() {
        this.mFilesCache.clear();
        this.mBitmapLoaderHelper.clearCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyRequestListener(ArtRequest request, List<ManagedBitmapCache.ManagedBitmap> bitmaps) {
        OnBitmapsLoadedListener remove;
        synchronized (this.mRequestToListenerMap) {
            remove = this.mRequestToListenerMap.remove(request);
        }
        if (remove == null) {
            for (ManagedBitmapCache.ManagedBitmap managedBitmap : bitmaps) {
                managedBitmap.release();
            }
            throw new IllegalStateException();
        }
        remove.onBitmapsPopulated(request, bitmaps);
    }
}
