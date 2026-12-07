package com.google.android.play.image;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;
import com.google.android.play.image.BasicBitmapLoader;
import com.google.android.play.image.BitmapCache;
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.image.ImageExperiments;
import com.google.android.play.utils.ImageDebug;
import com.google.android.play.utils.PlayCommonLog;
import com.google.android.play.utils.config.PlayG;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class BasicBitmapLoader implements BitmapLoader {
    private int mBatchResponseDelayMs;
    private final HashMap<String, RequestListenerWrapper> mBatchedResponses;
    private final BitmapCache mCachedRemoteImages;
    private BitmapLoader.EventLogger mEventLogger;
    private final Handler mHandler;
    private final ImageRequestFactory mImageRequestFactory;
    private final HashMap<String, RequestListenerWrapper> mInFlightRequests;
    private boolean mIsDeliveringBatchResponses;
    private final RequestQueue mRequestQueue;
    private BitmapLoader.RequestTimeoutProvider mRequestTimeoutProvider;
    private Runnable mRunnable;
    private BitmapLoader.StoredBitmapLoader mStoredBitmapLoader;
    private final TentativeGcRunner mTentativeGcRunner;
    private final boolean useCachedLargerImage;

    /* loaded from: classes2.dex */
    public interface ImageRequestFactory {
        ImageRequest create(ImageRequestData imageRequestData, Response.Listener<Bitmap> bitmapListener, Response.ErrorListener errorListener);
    }

    /* loaded from: classes2.dex */
    public static class ImageRequestData {
        public final String cacheKey;
        public final Bitmap.Config config;
        public final int requestHeight;
        public final String requestUrl;
        public final int requestWidth;
        public final ImageView.ScaleType scaleType;
        public final String sizeAdjustedUrl;
        public final boolean skipImageCache;

        public ImageRequestData(String requestUrl, String sizeAdjustedUrl, String cacheKey, int requestWidth, int requestHeight, Bitmap.Config config, ImageView.ScaleType scaleType, boolean skipImageCache) {
            this.requestUrl = requestUrl;
            this.sizeAdjustedUrl = sizeAdjustedUrl;
            this.cacheKey = cacheKey;
            this.requestWidth = requestWidth;
            this.requestHeight = requestHeight;
            this.config = config;
            this.scaleType = scaleType;
            this.skipImageCache = skipImageCache;
        }
    }

    /* loaded from: classes2.dex */
    public static class DebugImageRequest extends ImageRequest {
        private boolean mResponseDelivered;

        public DebugImageRequest(ImageRequestData imageRequestData, Response.Listener<Bitmap> bitmapListener, Response.ErrorListener errorListener) {
            super(imageRequestData.sizeAdjustedUrl, bitmapListener, imageRequestData.requestWidth, imageRequestData.requestHeight, imageRequestData.scaleType, imageRequestData.config, errorListener);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.volley.toolbox.ImageRequest, com.android.volley.Request
        public Response<Bitmap> parseNetworkResponse(NetworkResponse response) {
            Response<Bitmap> parseNetworkResponse = super.parseNetworkResponse(response);
            if (!parseNetworkResponse.isSuccess() || !PlayG.debugImageSizes.get().booleanValue()) {
                return parseNetworkResponse;
            }
            return Response.success(ImageDebug.overlayDebugInfo(parseNetworkResponse.result, getUrl(), response.data.length / 1024), parseNetworkResponse.cacheEntry);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.android.volley.toolbox.ImageRequest, com.android.volley.Request
        public void deliverResponse(Bitmap response) {
            if (this.mResponseDelivered) {
                return;
            }
            this.mResponseDelivered = true;
            super.deliverResponse(response);
        }
    }

    /* loaded from: classes2.dex */
    public class BasicBitmapContainer implements BitmapLoader.BitmapContainer {
        private Bitmap mBitmap;
        private BitmapLoader.BitmapLoadedHandler mBitmapLoadedHandler;
        private boolean mRequestCanceled;
        private final int mRequestHeight;
        private final String mRequestUrl;
        private final int mRequestWidth;
        private final String mSizeAdjustedUrl;

        public BasicBitmapContainer(Bitmap bitmap, ImageRequestData imageRequestData, BitmapLoader.BitmapLoadedHandler handler) {
            this.mBitmap = bitmap;
            this.mRequestUrl = imageRequestData.requestUrl;
            this.mSizeAdjustedUrl = imageRequestData.sizeAdjustedUrl;
            this.mRequestWidth = imageRequestData.requestWidth;
            this.mRequestHeight = imageRequestData.requestHeight;
            this.mBitmapLoadedHandler = handler;
        }

        @Override // com.google.android.play.image.BitmapLoader.BitmapContainer
        public void cancelRequest() {
            if (this.mBitmapLoadedHandler == null) {
                return;
            }
            this.mRequestCanceled = true;
            if (!BasicBitmapLoader.this.mIsDeliveringBatchResponses) {
                RequestListenerWrapper requestListenerWrapper = (RequestListenerWrapper) BasicBitmapLoader.this.mInFlightRequests.get(this.mSizeAdjustedUrl);
                if (requestListenerWrapper == null) {
                    RequestListenerWrapper requestListenerWrapper2 = (RequestListenerWrapper) BasicBitmapLoader.this.mBatchedResponses.get(this.mSizeAdjustedUrl);
                    if (requestListenerWrapper2 != null && requestListenerWrapper2.removeHandlerAndCancelIfNecessary(this)) {
                        BasicBitmapLoader.this.mBatchedResponses.remove(this.mSizeAdjustedUrl);
                        return;
                    }
                    return;
                } else if (requestListenerWrapper.removeHandlerAndCancelIfNecessary(this)) {
                    BasicBitmapLoader.this.mInFlightRequests.remove(this.mSizeAdjustedUrl);
                    return;
                } else {
                    return;
                }
            }
            PlayCommonLog.wtf("Attempt to cancel a bitmap request from BitmapLoadedHandler.onResponse", new Object[0]);
        }

        @Override // com.google.android.play.image.BitmapLoader.BitmapContainer
        public Bitmap getBitmap() {
            return this.mBitmap;
        }

        @Override // com.google.android.play.image.BitmapLoader.BitmapContainer
        public String getRequestUrl() {
            return this.mRequestUrl;
        }

        @Override // com.google.android.play.image.BitmapLoader.BitmapContainer
        public int getRequestWidth() {
            return this.mRequestWidth;
        }

        @Override // com.google.android.play.image.BitmapLoader.BitmapContainer
        public int getRequestHeight() {
            return this.mRequestHeight;
        }
    }

    public BasicBitmapLoader(RequestQueue queue, int screenWidthPx, int screenHeightPx, TentativeGcRunner tentativeGcRunner) {
        this(queue, screenWidthPx, screenHeightPx, tentativeGcRunner, null, false, false);
    }

    public BasicBitmapLoader(RequestQueue queue, int screenWidthPx, int screenHeightPx, TentativeGcRunner tentativeGcRunner, ImageRequestFactory imageRequestFactory, boolean useSoftBitmapCache, boolean useCachedLargerImage) {
        this(queue, tentativeGcRunner, imageRequestFactory, useSoftBitmapCache, getSuggestedCacheSizeInBytes(screenWidthPx, screenHeightPx), useCachedLargerImage);
    }

    public BasicBitmapLoader(RequestQueue queue, TentativeGcRunner tentativeGcRunner, ImageRequestFactory imageRequestFactory, boolean useSoftBitmapCache, int cacheSizeInBytes, boolean useCachedLargerImage) {
        this.mInFlightRequests = new HashMap<>();
        this.mBatchedResponses = new HashMap<>();
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mBatchResponseDelayMs = 100;
        this.mRequestQueue = queue;
        int max = Math.max(PlayG.minImageSizeLimitInLRUCacheBytes.get().intValue(), cacheSizeInBytes / 6);
        if (useSoftBitmapCache) {
            this.mCachedRemoteImages = new SoftBitmapCache(cacheSizeInBytes, max);
        } else {
            this.mCachedRemoteImages = new BasicBitmapCache(cacheSizeInBytes, max);
        }
        this.mTentativeGcRunner = tentativeGcRunner;
        this.mImageRequestFactory = imageRequestFactory;
        this.useCachedLargerImage = useCachedLargerImage;
    }

    public static int getSuggestedCacheSizeInBytes(int screenWidthPx, int screenHeightPx) {
        int intValue = PlayG.bitmapLoaderCacheSizeOverrideMb.get().intValue();
        if (intValue == -1) {
            return Math.max(3145728, (int) (screenWidthPx * screenHeightPx * 4 * PlayG.bitmapLoaderCacheSizeRatioToScreen.get().floatValue()));
        }
        return intValue * 1024 * 1024;
    }

    @Override // com.google.android.play.image.BitmapLoader
    public BitmapLoader.BitmapContainer get(String requestUrl, final int requestWidth, final int requestHeight, boolean useCachedPlaceholder, final BitmapLoader.BitmapLoadedHandler bitmapLoadedHandler, final boolean skipImageCache) {
        return get(requestUrl, (requestWidth > 0 || requestHeight > 0) ? FifeUrlUtils.buildFifeUrl(requestUrl, requestWidth, requestHeight) : requestUrl, requestUrl, requestWidth, requestHeight, useCachedPlaceholder, bitmapLoadedHandler, skipImageCache);
    }

    private BitmapLoader.BitmapContainer get(final String requestUrl, final String sizeAdjustedUrl, String cacheKey, final int requestWidth, final int requestHeight, boolean useCachedPlaceholder, BitmapLoader.BitmapLoadedHandler bitmapLoadedHandler, final boolean skipImageCache) {
        BitmapLoader.StoredBitmapLoader storedBitmapLoader;
        final ImageRequestData imageRequestData = new ImageRequestData(requestUrl, sizeAdjustedUrl, cacheKey, requestWidth, requestHeight, Bitmap.Config.RGB_565, ImageView.ScaleType.CENTER_INSIDE, skipImageCache);
        Bitmap bitmap = null;
        if (TextUtils.isEmpty(requestUrl)) {
            return new BasicBitmapContainer(null, imageRequestData, null);
        }
        BitmapCache.BitmapCacheEntry bitmapCacheEntry = skipImageCache ? null : this.mCachedRemoteImages.get(cacheKey, requestWidth, requestHeight);
        if (bitmapCacheEntry != null && bitmapCacheEntry.bitmap != null && bitmapCacheEntry.bitmap.isRecycled()) {
            bitmapCacheEntry = null;
        }
        if (bitmapCacheEntry != null) {
            boolean z = bitmapCacheEntry.requestedWidth == requestWidth && bitmapCacheEntry.requestedHeight == requestHeight;
            ImageExperiments.ImageCachingExperiment imageCachingExperiment = ImageExperiments.get().getImageCachingExperiment();
            if (imageCachingExperiment != null) {
                z |= imageCachingExperiment.alwaysReuseCachedImage();
            } else if (this.useCachedLargerImage) {
                z |= bitmapCacheEntry.requestedWidth >= requestWidth && bitmapCacheEntry.requestedHeight >= requestHeight;
            }
            if (z) {
                BitmapLoader.EventLogger eventLogger = this.mEventLogger;
                if (eventLogger != null) {
                    eventLogger.onCacheHit();
                }
                return new BasicBitmapContainer(bitmapCacheEntry.bitmap, imageRequestData, null);
            }
        }
        if (useCachedPlaceholder && bitmapCacheEntry != null) {
            bitmap = bitmapCacheEntry.bitmap;
        }
        BitmapLoader.EventLogger eventLogger2 = this.mEventLogger;
        if (eventLogger2 != null) {
            eventLogger2.onCacheMiss(bitmap != null);
        }
        BasicBitmapContainer basicBitmapContainer = new BasicBitmapContainer(bitmap, imageRequestData, bitmapLoadedHandler);
        if (useCachedPlaceholder && bitmap == null && (storedBitmapLoader = this.mStoredBitmapLoader) != null) {
            storedBitmapLoader.tryLoadFromStore(basicBitmapContainer, this.mCachedRemoteImages);
        }
        RequestListenerWrapper requestListenerWrapper = this.mInFlightRequests.get(sizeAdjustedUrl);
        if (requestListenerWrapper != null) {
            requestListenerWrapper.addHandler(basicBitmapContainer);
            return basicBitmapContainer;
        }
        this.mTentativeGcRunner.onAllocatingSoon(requestWidth * requestHeight * 2);
        ImageRequest createImageRequest = createImageRequest(imageRequestData, new Response.Listener() { // from class: com.google.android.play.image.BasicBitmapLoader$$Lambda$0
            private final BasicBitmapLoader arg$1;
            private final BasicBitmapLoader.ImageRequestData arg$2;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = BasicBitmapLoader.this;
                this.arg$2 = imageRequestData;
            }

            @Override // com.android.volley.Response.Listener
            public void onResponse(Object obj) {
                this.arg$1.lambda$get$0$BasicBitmapLoader(this.arg$2, (Bitmap) obj);
            }
        }, new Response.ErrorListener(this, sizeAdjustedUrl) { // from class: com.google.android.play.image.BasicBitmapLoader$$Lambda$1
            private final BasicBitmapLoader arg$1;
            private final String arg$2;

            /* JADX INFO: Access modifiers changed fronew Response.ErrorListener() { // from class: com.google.android.play.image.BasicBitmapLoader$$Lambda$1
            private final BasicBitmapLoader arg$1;
            private final String arg$2;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = BasicBitmapLoader.this;
                this.arg$2 = sizeAdjustedUrl;
            }

            @Override // com.android.volley.Response.ErrorListener
            public void onErrorResponse(VolleyError volleyError) {
                this.arg$1.lambda$get$1$BasicBitmapLoader(this.arg$2, volleyError);
            }
        });
        if (this.mRequestTimeoutProvider != null) {
            createImageRequest.setRetryPolicy(new DefaultRetryPolicy(this.mRequestTimeoutProvider.getRequestTimeoutMs(), 2, 2.0f));
        }
        this.mRequestQueue.add(createImageRequest);
        this.mInFlightRequests.put(sizeAdjustedUrl, new RequestListenerWrapper(createImageRequest, basicBitmapContainer));
        return basicBitmapContainer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$get$1$BasicBitmapLoader(String str, VolleyError volleyError) {
        onGetImageError(str);
    }

    protected ImageRequest createImageRequest(ImageRequestData imageRequestData, Response.Listener<Bitmap> bitmapListener, Response.ErrorListener errorListener) {
        ImageRequestFactory imageRequestFactory = this.mImageRequestFactory;
        if (imageRequestFactory == null) {
            return new DebugImageRequest(imageRequestData, bitmapListener, errorListener);
        }
        return imageRequestFactory.create(imageRequestData, bitmapListener, errorListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onGetImageSuccess */
    public void lambda$get$0$BasicBitmapLoader(Bitmap response, ImageRequestData imageRequestData) {
        if (imageRequestData.skipImageCache) {
            PlayCommonLog.i("%s is not cached", imageRequestData.sizeAdjustedUrl);
        } else {
            this.mCachedRemoteImages.put(imageRequestData.cacheKey, imageRequestData.requestWidth, imageRequestData.requestHeight, response);
        }
        RequestListenerWrapper remove = this.mInFlightRequests.remove(imageRequestData.sizeAdjustedUrl);
        if (remove != null) {
            remove.setResponseBitmap(response);
            if (this.mBatchResponseDelayMs == 0) {
                directlyDeliverResponse(remove);
            } else {
                batchResponse(imageRequestData.sizeAdjustedUrl, remove);
            }
            PlayCommonLog.logTiming("Loaded bitmap %s", remove.getRequest().getUrl());
        }
    }

    private void onGetImageError(final String sizeAdjustedUrl) {
        RequestListenerWrapper remove = this.mInFlightRequests.remove(sizeAdjustedUrl);
        if (remove != null) {
            if (this.mBatchResponseDelayMs == 0) {
                directlyDeliverResponse(remove);
            } else {
                batchResponse(sizeAdjustedUrl, remove);
            }
            Request<?> request = remove.getRequest();
            PlayCommonLog.logTiming("Bitmap error %s", request != null ? request.getUrl() : "<null request>");
        }
    }

    private void batchResponse(String sizeAdjustedUrl, RequestListenerWrapper wrapper) {
        this.mBatchedResponses.put(sizeAdjustedUrl, wrapper);
        if (this.mRunnable == null) {
            Runnable runnable = new Runnable() { // from class: com.google.android.play.image.BasicBitmapLoader.1
                @Override // java.lang.Runnable
                public void run() {
                    BasicBitmapLoader.this.mIsDeliveringBatchResponses = true;
                    for (RequestListenerWrapper requestListenerWrapper : BasicBitmapLoader.this.mBatchedResponses.values()) {
                        BasicBitmapLoader.this.lambda$directlyDeliverResponse$2$BasicBitmapLoader(requestListenerWrapper);
                    }
                    BasicBitmapLoader.this.mBatchedResponses.clear();
                    BasicBitmapLoader.this.mRunnable = null;
                    BasicBitmapLoader.this.mIsDeliveringBatchResponses = false;
                }
            };
            this.mRunnable = runnable;
            this.mHandler.postDelayed(runnable, this.mBatchResponseDelayMs);
        }
    }

    private void directlyDeliverResponse(final RequestListenerWrapper wrapper) {
        this.mHandler.post(new Runnable() { // from class: com.google.android.play.image.BasicBitmapLoader$$Lambda$2
            private final BasicBitmapLoader arg$1;
            private final RequestListenerWrapper arg$2;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = BasicBitmapLoader.this;
                this.arg$2 = wrapper;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$directlyDeliverResponse$2$BasicBitmapLoader(this.arg$2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: runDeliverResponseInternal */
    public void lambda$directlyDeliverResponse$2$BasicBitmapLoader(RequestListenerWrapper wrapper) {
        BitmapLoader.EventLogger eventLogger = this.mEventLogger;
        if (eventLogger != null) {
            eventLogger.onRequestFulfilled(wrapper.getRequest());
        }
        List<BitmapLoader.BitmapContainer> bitmapContainers = wrapper.getBitmapContainers();
        int size = bitmapContainers.size();
        for (int i = 0; i < size; i++) {
            BasicBitmapContainer basicBitmapContainer = (BasicBitmapContainer) bitmapContainers.get(i);
            basicBitmapContainer.mBitmap = wrapper.getResponseBitmap();
            if (basicBitmapContainer.mBitmapLoadedHandler != null) {
                basicBitmapContainer.mBitmapLoadedHandler.onResponse((BitmapLoader.BitmapContainer) basicBitmapContainer);
            }
        }
    }
}
