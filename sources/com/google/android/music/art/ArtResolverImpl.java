package com.google.android.music.art;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.util.Pair;
import android.support.v4.util.SimpleArrayMap;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.art.ArtResolver;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.android.music.art.SourceBitmapLoader;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.SystemUtils;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ArtResolverImpl implements ArtResolver {
    static final Bitmap.Config DEFAULT_CONFIG;
    static final boolean LOGV;
    private static final RunnableCleanupThread sCleanupThread;
    private final Context mContext;
    private final SourceBitmapLoader mSourceBitmapLoader;
    private static final ReferenceQueue<NotifyListenersRunnable> sReferenceQueue = new ReferenceQueue<>();
    private static final SimpleArrayMap<Reference<NotifyListenersRunnable>, ArtRequest> sRefToArtRequestMap = new SimpleArrayMap<>();
    private final SimpleArrayMap<Class<? extends ArtDescriptor>, ArtDescriptorHandler> mAvailableHandlers = new SimpleArrayMap<>();
    private final SourceBitmapLoader.OnBitmapsLoadedListener mBitmapsPopulatedListener = new SourceBitmapLoader.OnBitmapsLoadedListener() { // from class: com.google.android.music.art.ArtResolverImpl.2
        @Override // com.google.android.music.art.SourceBitmapLoader.OnBitmapsLoadedListener
        public void onBitmapsPopulated(ArtRequest request, List<ManagedBitmapCache.ManagedBitmap> bitmaps) {
            try {
                ArtResolverImpl.this.mBitmapRenderer.renderRequest(request, bitmaps);
            } finally {
                ArtResolverImpl.this.notifyRequestListeners(request);
            }
        }
    };
    private final ManagedBitmapCache mBitmapCache;
    private final Handler mBackgroundWorker = new LoggableHandler("ArtResolverWorker");
    private final BitmapRenderer mBitmapRenderer;

    private void initHandlers() {
        this.mAvailableHandlers.put(DocumentArtDescriptor.class, new DocumentArtDescriptorHandler(this.mContext));
        this.mAvailableHandlers.put(GiftJsonArtDescriptor.class, new GiftJsonArtDescriptorHandler(this.mContext));
        this.mAvailableHandlers.put(DefaultArtDescriptor.class, new DefaultArtDescriptorHandler(this.mContext));
        this.mAvailableHandlers.put(SignupOfferHeaderArtDescriptor.class, new SignupOfferHeaderArtDescriptorHandler(this.mContext));
    }

    static {
        RunnableCleanupThread runnableCleanupThread = new RunnableCleanupThread();
        sCleanupThread = runnableCleanupThread;
        runnableCleanupThread.start();
        DEFAULT_CONFIG = Bitmap.Config.RGB_565;
        LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ART_RESOLVER);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtResolverImpl(Context appContext) {
        this.mContext = appContext;
        // Instance field initializers run before the constructor assigns mContext.
        this.mBitmapCache = ManagedBitmapCache.createInstance(getBitmapCacheSizeBytes());
        this.mBitmapRenderer = new BitmapRenderer(this.mBitmapCache);
        this.mSourceBitmapLoader = new SourceBitmapLoader(appContext, this.mBitmapCache, this.mBackgroundWorker);
        initHandlers();
    }

    private int getBitmapCacheSizeBytes() {
        float f;
        int i;
        long maxMemory = Runtime.getRuntime().maxMemory();
        ContentResolver contentResolver = this.mContext.getContentResolver();
        if (MusicUtils.isUIProcess(this.mContext)) {
            f = Gservices.getFloat(contentResolver, "music_ui_bitmap_cache_max_memory_percentage", 0.25f);
            i = Gservices.getInt(contentResolver, "music_ui_bitmap_cache_size_adjustment_bytes", 0);
        } else if (SystemUtils.isLowMemory(this.mContext)) {
            f = Gservices.getFloat(contentResolver, "music_low_mem_main_bitmap_cache_max_memory_percentage", 0.0f);
            i = Gservices.getInt(contentResolver, "music_low_mem_main_bitmap_cache_size_adjustment_bytes", 2097152);
        } else {
            f = Gservices.getFloat(contentResolver, "music_main_bitmap_cache_max_memory_percentage", 0.0f);
            i = Gservices.getInt(contentResolver, "music_main_bitmap_cache_size_adjustment_bytes", 16777216);
        }
        return (int) ((((float) maxMemory) * f) + i);
    }

    @Override // com.google.android.music.art.ArtResolver
    public ArtRequest getAndRetainArtIfAvailable(ArtDescriptor descriptor) {
        Pair<ArtRequest, ArtDescriptorHandler> buildRequestAndHandler = buildRequestAndHandler(descriptor);
        ArtRequest artRequest = buildRequestAndHandler.first;
        ArtDescriptorHandler artDescriptorHandler = buildRequestAndHandler.second;
        if (LOGV) {
            String valueOf = String.valueOf(descriptor);
            String valueOf2 = String.valueOf(artDescriptorHandler);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 64 + String.valueOf(valueOf2).length());
            sb.append("ArtResolver.getArt: resolved request for descriptor ");
            sb.append(valueOf);
            sb.append(" to handler ");
            sb.append(valueOf2);
            Log.v("ArtResolver", sb.toString());
        }
        artRequest.retain();
        try {
            ManagedBitmapCache.ManagedBitmap managedBitmapAndRetain = this.mBitmapCache.getManagedBitmapAndRetain(descriptor);
            if (managedBitmapAndRetain != null) {
                if (LOGV) {
                    String valueOf3 = String.valueOf(descriptor.getShortIdentifierString());
                    Log.v("ArtResolver", valueOf3.length() != 0 ? "Bitmap cache hit: ".concat(valueOf3) : new String("Bitmap cache hit: "));
                }
                artRequest.setResultBitmap(managedBitmapAndRetain);
                artRequest.retain();
                return artRequest;
            }
            if (LOGV) {
                String valueOf4 = String.valueOf(descriptor.getShortIdentifierString());
                Log.v("ArtResolver", valueOf4.length() != 0 ? "Bitmap cache miss: ".concat(valueOf4) : new String("Bitmap cache miss: "));
            }
            return null;
        } finally {
            artRequest.release();
        }
    }

    @Override // com.google.android.music.art.ArtResolver
    public ArtRequest getArt(final ArtDescriptor descriptor, ArtResolver.RequestListener listener) {
        Pair<ArtRequest, ArtDescriptorHandler> buildRequestAndHandler = buildRequestAndHandler(descriptor);
        final ArtRequest artRequest = buildRequestAndHandler.first;
        final ArtDescriptorHandler artDescriptorHandler = buildRequestAndHandler.second;
        if (LOGV) {
            String valueOf = String.valueOf(descriptor);
            String valueOf2 = String.valueOf(artDescriptorHandler);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 64 + String.valueOf(valueOf2).length());
            sb.append("ArtResolver.getArt: resolved request for descriptor ");
            sb.append(valueOf);
            sb.append(" to handler ");
            sb.append(valueOf2);
            Log.v("ArtResolver", sb.toString());
        }
        if (listener != null) {
            artRequest.setListener(listener);
            artRequest.setCallbackHandler(new Handler());
        }
        artRequest.retain();
        getBackgroundWorker().post(new Runnable() { // from class: com.google.android.music.art.ArtResolverImpl.1
            @Override // java.lang.Runnable
            public void run() {
                if (!artDescriptorHandler.fillNeededItems(artRequest)) {
                    ArtResolverImpl.this.notifyRequestListeners(artRequest);
                } else {
                    ArtResolverImpl.this.mSourceBitmapLoader.getSourceBitmaps(artRequest, ArtResolverImpl.this.mBitmapsPopulatedListener, false);
                }
            }
        });
        return artRequest;
    }

    private Handler getBackgroundWorker() {
        return this.mBackgroundWorker;
    }

    @Override // com.google.android.music.art.ArtResolver
    @Deprecated
    public ArtRequest getAndRetainArtSync(ArtDescriptor descriptor) {
        MusicUtils.assertNotMainThread();
        Pair<ArtRequest, ArtDescriptorHandler> buildRequestAndHandler = buildRequestAndHandler(descriptor);
        ArtRequest artRequest = buildRequestAndHandler.first;
        ArtDescriptorHandler artDescriptorHandler = buildRequestAndHandler.second;
        artRequest.retain();
        ManagedBitmapCache.ManagedBitmap managedBitmapAndRetain = this.mBitmapCache.getManagedBitmapAndRetain(descriptor);
        if (managedBitmapAndRetain != null) {
            artRequest.setResultBitmap(managedBitmapAndRetain);
        } else {
            artRequest.retain();
            if (artDescriptorHandler.fillNeededItems(artRequest)) {
                this.mSourceBitmapLoader.getSourceBitmaps(artRequest, this.mBitmapsPopulatedListener, true);
            } else {
                artRequest.release();
            }
        }
        return artRequest;
    }

    private Pair<ArtRequest, ArtDescriptorHandler> buildRequestAndHandler(ArtDescriptor descriptor) {
        ArtDescriptorHandler artDescriptorHandler = this.mAvailableHandlers.get(descriptor.getClass());
        return new Pair<>(new ArtRequest(artDescriptorHandler.getPostProcessor(descriptor), descriptor), artDescriptorHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyRequestListeners(final ArtRequest request) {
        if (request.isCancelled() || request.getListener() == null) {
            request.release();
        } else if (request.didRenderSuccessfully() && request.getPalette() == null) {
            throw new IllegalStateException();
        } else {
            Handler originatingHandler = request.getOriginatingHandler();
            NotifyListenersRunnable notifyListenersRunnable = new NotifyListenersRunnable(request);
            if (!originatingHandler.post(notifyListenersRunnable)) {
                if (!request.isCancelled()) {
                    String valueOf = String.valueOf(originatingHandler.getLooper());
                    String valueOf2 = String.valueOf(request);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48 + String.valueOf(valueOf2).length());
                    sb.append("Error posting callbacks to Handler for request:");
                    sb.append(valueOf);
                    sb.append(" ");
                    sb.append(valueOf2);
                    Log.wtf("ArtResolver", sb.toString());
                }
                notifyListenersRunnable.cleanup();
                request.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class NotifyListenersRunnable implements Runnable {
        private final PhantomReference<NotifyListenersRunnable> mRef = new PhantomReference<>(this, ArtResolverImpl.sReferenceQueue);
        private final ArtRequest mRequest;

        public NotifyListenersRunnable(ArtRequest request) {
            this.mRequest = request;
            synchronized (ArtResolverImpl.sRefToArtRequestMap) {
                ArtResolverImpl.sRefToArtRequestMap.put(this.mRef, request);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ArtResolver.RequestListener listener = this.mRequest.getListener();
                if (!this.mRequest.isCancelled() && listener != null) {
                    listener.onArtRequestComplete(this.mRequest);
                }
            } finally {
                this.mRequest.release();
                cleanup();
            }
        }

        public void cleanup() {
            this.mRef.clear();
            synchronized (ArtResolverImpl.sRefToArtRequestMap) {
                ArtResolverImpl.sRefToArtRequestMap.remove(this.mRef);
            }
        }
    }

    @Override // com.google.android.music.art.ArtResolver
    public void setCachingEnabled(boolean enabled) {
        this.mBitmapCache.setPoolUnusedBitmaps(enabled);
        if (!enabled) {
            clearFileDescriptorCache();
        }
    }

    @Override // com.google.android.music.art.ArtResolver
    public void clearFileDescriptorCache() {
        this.mSourceBitmapLoader.clearCache();
    }

    /* loaded from: classes.dex */
    private static class RunnableCleanupThread extends Thread {
        private RunnableCleanupThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArtRequest artRequest;
            Looper looper;
            while (true) {
                try {
                    Reference remove = ArtResolverImpl.sReferenceQueue.remove();
                    synchronized (ArtResolverImpl.sRefToArtRequestMap) {
                        artRequest = (ArtRequest) ArtResolverImpl.sRefToArtRequestMap.remove(remove);
                    }
                    if (artRequest != null) {
                        artRequest.release();
                    }
                    remove.clear();
                    String valueOf = String.valueOf(artRequest.getOriginatingHandler());
                    if (artRequest.getOriginatingHandler() == null) {
                        looper = null;
                    } else {
                        looper = artRequest.getOriginatingHandler().getLooper();
                    }
                    String valueOf2 = String.valueOf(looper);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 58 + String.valueOf(valueOf2).length());
                    sb.append("Handler's Looper was quit before Runnable was processed! ");
                    sb.append(valueOf);
                    sb.append(" ");
                    sb.append(valueOf2);
                    Log.wtf("ArtResolver", sb.toString());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
