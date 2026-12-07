package com.google.android.music.art;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.support.v4.util.Pair;
import android.support.v4.util.SimpleArrayMap;
import android.util.Log;
import com.google.android.music.art.ArtFileDescriptorLruCache;
import com.google.android.music.art.ArtLoader;
import com.google.android.music.art.ArtRequest;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.android.music.download.artwork.ArtMonitor;
import com.google.android.music.download.artwork.ArtMonitorFactory;
import com.google.android.music.utils.IOUtils;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ArtRequestItemLoader {
    private static final boolean LOGV = ArtResolverImpl.LOGV;
    private final Handler mBackgroundWorker;
    private final ManagedBitmapCache mBitmapCache;
    private final Context mContext;
    private final ArtFileDescriptorLruCache mFilesCache;
    private final Object mItemRequestLock = new Object();
    private final SimpleArrayMap<String, List<ArtRequest>> mUrlToRequestMap = new SimpleArrayMap<>();
    private final SimpleArrayMap<ArtRequest, List<String>> mRequestToUrlMap = new SimpleArrayMap<>();
    private final Set<ArtRequest> mRequestsLoaded = new HashSet();
    private final SimpleArrayMap<ArtRequest, Listener> mRequestToListenerMap = new SimpleArrayMap<>();
    private final ArtLoader.Listener mArtLoaderListener = new ArtLoader.Listener() { // from class: com.google.android.music.art.ArtRequestItemLoader.1
        @Override // com.google.android.music.art.ArtLoader.Listener
        public void onSuccess(String remoteArtUrl, ParcelFileDescriptor pfd, int requestedSize) {
            if (IOUtils.isParcelFileDescriptorValid(pfd)) {
                ArtRequestItemLoader.this.handleArtLoadSuccessful(remoteArtUrl, pfd, requestedSize);
                return;
            }
            String valueOf = String.valueOf(pfd);
            StringBuilder sb = new StringBuilder(String.valueOf(remoteArtUrl).length() + 81 + String.valueOf(valueOf).length());
            sb.append("Got invalid file descriptor from onSuccess() callback? url=");
            sb.append(remoteArtUrl);
            sb.append(" size=");
            sb.append(requestedSize);
            sb.append(" pfd=");
            sb.append(valueOf);
            Log.wtf("ArtRequestItemLoader", sb.toString(), new Throwable());
            ArtRequestItemLoader.this.handleArtLoadFailed(remoteArtUrl);
        }

        @Override // com.google.android.music.art.ArtLoader.Listener
        public void onFailed(String remoteArtUrl) {
            ArtRequestItemLoader.this.handleArtLoadFailed(remoteArtUrl);
        }
    };

    /* loaded from: classes.dex */
    public interface Listener {
        void onLoadingComplete(ArtRequest request);
    }

    public ArtRequestItemLoader(Context context, ArtFileDescriptorLruCache filesCache, ManagedBitmapCache bitmapCache, Handler backgroundWorker) {
        this.mFilesCache = filesCache;
        this.mBitmapCache = bitmapCache;
        this.mBackgroundWorker = backgroundWorker;
        this.mContext = context;
    }

    public void retrieveNeededItems(ArtRequest request, Listener listener, boolean sync) {
        int requestedSize = request.getDescriptor().getRequestedSize();
        List<Pair<ArtDescriptor, ArtRequest.ItemType>> neededItems = request.getNeededItems();
        synchronized (this.mRequestToListenerMap) {
            this.mRequestToListenerMap.put(request, listener);
        }
        if (neededItems.isEmpty()) {
            onFileDescriptorsObtained(request);
            return;
        }
        synchronized (this.mItemRequestLock) {
            Iterator<Pair<ArtDescriptor, ArtRequest.ItemType>> it = neededItems.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Pair<ArtDescriptor, ArtRequest.ItemType> next = it.next();
                ArtDescriptor artDescriptor = next.first;
                int i = AnonymousClass3.$SwitchMap$com$google$android$music$art$ArtRequest$ItemType[next.second.ordinal()];
                if (i == 1) {
                    String str = (String) artDescriptor.identifier;
                    addRequestForUrl(str, request);
                    ManagedBitmapCache.ManagedBitmap managedBitmapAndRetain = this.mBitmapCache.getManagedBitmapAndRetain(artDescriptor);
                    if (managedBitmapAndRetain != null) {
                        updateRequests(str, true, requestedSize);
                        managedBitmapAndRetain.release();
                    } else {
                        cacheArtUrlFD(str, requestedSize, sync);
                    }
                } else if (i == 2) {
                    request.notifyItemAvailable(artDescriptor);
                    if (request.finishedLoading()) {
                        this.mRequestsLoaded.add(request);
                    }
                } else {
                    throw new IllegalArgumentException();
                }
                if (request.finishedLoading()) {
                    removeAllUrlsForRequest(request);
                    break;
                }
            }
        }
        processLoadedRequests();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.art.ArtRequestItemLoader$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$art$ArtRequest$ItemType;

        static {
            int[] iArr = new int[ArtRequest.ItemType.values().length];
            $SwitchMap$com$google$android$music$art$ArtRequest$ItemType = iArr;
            try {
                iArr[ArtRequest.ItemType.URL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtRequest$ItemType[ArtRequest.ItemType.STATIC_ART.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private void cacheArtUrlFD(String artUrl, int requestedSize, boolean sync) {
        ParcelFileDescriptor artFileDescriptorSync = null;
        ParcelFileDescriptor parcelFileDescriptor = this.mFilesCache.get(artUrl, requestedSize);
        if (parcelFileDescriptor != null) {
            handleArtLoadSuccessful(artUrl, parcelFileDescriptor, requestedSize);
            return;
        }
        final ArtMonitor artMonitor = ArtMonitorFactory.getArtMonitor(this.mContext);
        artMonitor.startMonitoring();
        ArtLoader artLoader = ArtLoaderFactory.getArtLoader(this.mContext, artMonitor);
        if (sync) {
            try {
                artFileDescriptorSync = artLoader.getArtFileDescriptorSync(artUrl, ArtLoader.DownloadMode.DOWNLOAD_AND_WAIT, requestedSize);
            } catch (InterruptedException e) {
                if (parcelFileDescriptor != null) {
                    handleArtLoadSuccessful(artUrl, parcelFileDescriptor, requestedSize);
                }
            } catch (Throwable th) {
                if (parcelFileDescriptor == null) {
                    handleArtLoadFailed(artUrl);
                } else {
                    handleArtLoadSuccessful(artUrl, parcelFileDescriptor, requestedSize);
                }
                logv("Stopping art monitor.");
                artMonitor.stopMonitoring();
                throw th;
            }
            if (artFileDescriptorSync != null) {
                handleArtLoadSuccessful(artUrl, artFileDescriptorSync, requestedSize);
                logv("Stopping art monitor.");
                artMonitor.stopMonitoring();
                return;
            }
            handleArtLoadFailed(artUrl);
            logv("Stopping art monitor.");
            artMonitor.stopMonitoring();
            return;
        }
        artLoader.getArtFileDescriptorAsync(artUrl, ArtLoader.DownloadMode.DOWNLOAD_AND_WAIT, requestedSize, new ArtLoader.Listener() { // from class: com.google.android.music.art.ArtRequestItemLoader.2
            @Override // com.google.android.music.art.ArtLoader.Listener
            public void onSuccess(String remoteArtUrl, ParcelFileDescriptor pfd, int requestedSize2) {
                ArtRequestItemLoader.this.mArtLoaderListener.onSuccess(remoteArtUrl, pfd, requestedSize2);
                ArtRequestItemLoader.this.logv("Stopping art monitor.");
                artMonitor.stopMonitoring();
            }

            @Override // com.google.android.music.art.ArtLoader.Listener
            public void onFailed(String remoteArtUrl) {
                ArtRequestItemLoader.this.mArtLoaderListener.onFailed(remoteArtUrl);
                ArtRequestItemLoader.this.logv("Stopping art monitor.");
                artMonitor.stopMonitoring();
            }
        }, this.mBackgroundWorker);
    }

    private void processLoadedRequests() {
        ArrayList arrayList;
        synchronized (this.mItemRequestLock) {
            arrayList = new ArrayList(this.mRequestsLoaded);
            this.mRequestsLoaded.clear();
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            onFileDescriptorsObtained((ArtRequest) arrayList.get(i));
        }
    }

    private void addRequestForUrl(String url, ArtRequest request) {
        List<ArtRequest> list = this.mUrlToRequestMap.get(url);
        if (list == null) {
            list = Lists.newArrayList();
            this.mUrlToRequestMap.put(url, list);
        }
        if (list.contains(request)) {
            String valueOf = String.valueOf(list);
            String valueOf2 = String.valueOf(request);
            StringBuilder sb = new StringBuilder(String.valueOf(url).length() + 58 + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length());
            sb.append("requestList already contains request! item=");
            sb.append(url);
            sb.append(" list=");
            sb.append(valueOf);
            sb.append(" request=");
            sb.append(valueOf2);
            Log.wtf("ArtRequestItemLoader", sb.toString(), new Throwable());
            return;
        }
        list.add(request);
        List<String> list2 = this.mRequestToUrlMap.get(request);
        if (list2 == null) {
            list2 = Lists.newArrayList();
            this.mRequestToUrlMap.put(request, list2);
        }
        if (list2.contains(url)) {
            String valueOf3 = String.valueOf(list2);
            String valueOf4 = String.valueOf(request);
            StringBuilder sb2 = new StringBuilder(String.valueOf(url).length() + 52 + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length());
            sb2.append("itemList already contains item! item=");
            sb2.append(url);
            sb2.append(" list=");
            sb2.append(valueOf3);
            sb2.append(" request=");
            sb2.append(valueOf4);
            Log.wtf("ArtRequestItemLoader", sb2.toString(), new Throwable());
        }
        list2.add(url);
    }

    private void removeRequestForUrl(String url, ArtRequest request) {
        List<ArtRequest> list = this.mUrlToRequestMap.get(url);
        if (list == null || list.isEmpty()) {
            String valueOf = String.valueOf(request);
            StringBuilder sb = new StringBuilder(String.valueOf(url).length() + 43 + String.valueOf(valueOf).length());
            sb.append("got null/empty requestList! item=");
            sb.append(url);
            sb.append("  request=");
            sb.append(valueOf);
            Log.wtf("ArtRequestItemLoader", sb.toString(), new Throwable());
        }
        if (list != null) {
            if (!list.remove(request)) {
                String valueOf2 = String.valueOf(list);
                String valueOf3 = String.valueOf(request);
                StringBuilder sb2 = new StringBuilder(String.valueOf(url).length() + 48 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
                sb2.append("request not in requestList! item=");
                sb2.append(url);
                sb2.append("  list=");
                sb2.append(valueOf2);
                sb2.append("request=");
                sb2.append(valueOf3);
                Log.wtf("ArtRequestItemLoader", sb2.toString(), new Throwable());
            }
            if (list.isEmpty()) {
                this.mUrlToRequestMap.remove(url);
            } else if (list.contains(request)) {
                String valueOf4 = String.valueOf(list);
                String valueOf5 = String.valueOf(request);
                StringBuilder sb3 = new StringBuilder(String.valueOf(url).length() + 56 + String.valueOf(valueOf4).length() + String.valueOf(valueOf5).length());
                sb3.append("requestList still contains request! item=");
                sb3.append(url);
                sb3.append(" list=");
                sb3.append(valueOf4);
                sb3.append(" request=");
                sb3.append(valueOf5);
                Log.wtf("ArtRequestItemLoader", sb3.toString(), new Throwable());
            }
        }
        List<String> list2 = this.mRequestToUrlMap.get(request);
        if (list2 == null || list2.isEmpty()) {
            String valueOf6 = String.valueOf(request);
            StringBuilder sb4 = new StringBuilder(String.valueOf(url).length() + 40 + String.valueOf(valueOf6).length());
            sb4.append("got null/empty itemList! item=");
            sb4.append(url);
            sb4.append("  request=");
            sb4.append(valueOf6);
            Log.wtf("ArtRequestItemLoader", sb4.toString(), new Throwable());
        }
        if (list2 != null) {
            if (!list2.remove(url)) {
                String valueOf7 = String.valueOf(list2);
                String valueOf8 = String.valueOf(request);
                StringBuilder sb5 = new StringBuilder(String.valueOf(url).length() + 45 + String.valueOf(valueOf7).length() + String.valueOf(valueOf8).length());
                sb5.append("request not in itemList! item=");
                sb5.append(url);
                sb5.append("  list=");
                sb5.append(valueOf7);
                sb5.append("request=");
                sb5.append(valueOf8);
                Log.wtf("ArtRequestItemLoader", sb5.toString(), new Throwable());
            }
            if (list2.isEmpty()) {
                this.mRequestToUrlMap.remove(request);
            } else if (list2.contains(url)) {
                String valueOf9 = String.valueOf(list2);
                String valueOf10 = String.valueOf(request);
                StringBuilder sb6 = new StringBuilder(String.valueOf(url).length() + 50 + String.valueOf(valueOf9).length() + String.valueOf(valueOf10).length());
                sb6.append("itemList still contains item! item=");
                sb6.append(url);
                sb6.append(" list=");
                sb6.append(valueOf9);
                sb6.append(" request=");
                sb6.append(valueOf10);
                Log.wtf("ArtRequestItemLoader", sb6.toString(), new Throwable());
            }
        }
    }

    private void removeAllUrlsForRequest(ArtRequest request) {
        List<String> list = this.mRequestToUrlMap.get(request);
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                removeRequestForUrl(list.get(size), request);
            }
        }
    }

    private void updateRequests(String url, boolean obtained, int sizeFulfilled) {
        synchronized (this.mItemRequestLock) {
            List<ArtRequest> list = this.mUrlToRequestMap.get(url);
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                ArtRequest artRequest = list.get(size);
                ArtDescriptor findMatchingRequiredDescriptor = artRequest.findMatchingRequiredDescriptor(url);
                if (obtained) {
                    if (sizeFulfilled >= findMatchingRequiredDescriptor.getRequestedSize()) {
                        artRequest.notifyItemAvailable(findMatchingRequiredDescriptor);
                        removeRequestForUrl(url, artRequest);
                    }
                } else {
                    artRequest.notifyItemUnavailable(findMatchingRequiredDescriptor);
                    removeRequestForUrl(url, artRequest);
                }
                if (artRequest.finishedLoading()) {
                    removeAllUrlsForRequest(artRequest);
                    this.mRequestsLoaded.add(artRequest);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleArtLoadSuccessful(String remoteArtUrl, ParcelFileDescriptor pfd, int requestedSize) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeFileDescriptor(pfd.getFileDescriptor(), null, options);
        } catch (Exception e) {
            if (e instanceof IOException) {
                handleArtLoadFailed(remoteArtUrl);
            } else {
                throw new RuntimeException(e);
            }
        }
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            int i = options.outWidth;
            int i2 = options.outHeight;
            String str = options.outMimeType;
            StringBuilder sb = new StringBuilder(String.valueOf(remoteArtUrl).length() + 69 + String.valueOf(str).length());
            sb.append("Got unusable art file for ");
            sb.append(remoteArtUrl);
            sb.append(" width=");
            sb.append(i);
            sb.append(" height=");
            sb.append(i2);
            sb.append(" type=");
            sb.append(str);
            Log.e("ArtRequestItemLoader", sb.toString());
            IOUtils.safeClose(pfd);
            handleArtLoadFailed(remoteArtUrl);
            return;
        }
        ArtFileDescriptorLruCache.ArtFileInfo put = this.mFilesCache.put(remoteArtUrl, pfd, requestedSize, Math.max(options.outWidth, options.outHeight));
        updateRequests(remoteArtUrl, true, Math.max(put.requestedSize, put.actualSize));
        processLoadedRequests();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleArtLoadFailed(String remoteArtUrl) {
        updateRequests(remoteArtUrl, false, 0);
        processLoadedRequests();
    }

    private void onFileDescriptorsObtained(ArtRequest request) {
        Listener remove;
        synchronized (this.mRequestToListenerMap) {
            remove = this.mRequestToListenerMap.remove(request);
        }
        remove.onLoadingComplete(request);
    }

    public ParcelFileDescriptor getFileDescriptorForUrl(String url, int width) {
        ParcelFileDescriptor parcelFileDescriptor = this.mFilesCache.get(String.valueOf(url), width);
        if (IOUtils.isParcelFileDescriptorValid(parcelFileDescriptor)) {
            return parcelFileDescriptor;
        }
        if (LOGV) {
            String valueOf = String.valueOf(url);
            Log.v("ArtRequestItemLoader", valueOf.length() != 0 ? "Synchronously obtaining file descriptor for ".concat(valueOf) : new String("Synchronously obtaining file descriptor for "));
        }
        ParcelFileDescriptor artFileDescriptorSync = getArtFileDescriptorSync(url, width);
        if (artFileDescriptorSync == null) {
            if (LOGV) {
                String valueOf2 = String.valueOf(url);
                Log.w("ArtRequestItemLoader", valueOf2.length() != 0 ? "Failed to synchronously obtain file descriptor for ".concat(valueOf2) : new String("Failed to synchronously obtain file descriptor for "));
            }
        } else if (LOGV) {
            String valueOf3 = String.valueOf(url);
            Log.v("ArtRequestItemLoader", valueOf3.length() != 0 ? "Successfully synchronously obtained file descriptor for ".concat(valueOf3) : new String("Successfully synchronously obtained file descriptor for "));
        }
        return artFileDescriptorSync;
    }

    private ParcelFileDescriptor getArtFileDescriptorSync(String url, int width) {
        ArtMonitor artMonitor = ArtMonitorFactory.getArtMonitor(this.mContext);
        artMonitor.startMonitoring();
        try {
            try {
                ParcelFileDescriptor artFileDescriptorSync = ArtLoaderFactory.getArtLoader(this.mContext, artMonitor).getArtFileDescriptorSync(url, ArtLoader.DownloadMode.NO_DOWNLOAD, width);
                logv("Stopping art monitor.");
                artMonitor.stopMonitoring();
                if (IOUtils.isParcelFileDescriptorValid(artFileDescriptorSync)) {
                    handleArtLoadSuccessful(url, artFileDescriptorSync, width);
                    return artFileDescriptorSync;
                }
                String valueOf = String.valueOf(url);
                Log.e("ArtRequestItemLoader", valueOf.length() != 0 ? "Couldn't get file descriptor? item=".concat(valueOf) : new String("Couldn't get file descriptor? item="));
                return null;
            } catch (InterruptedException e) {
                String valueOf2 = String.valueOf(url);
                Log.e("ArtRequestItemLoader", valueOf2.length() != 0 ? "Thread interrupted? item=".concat(valueOf2) : new String("Thread interrupted? item="), e);
                logv("Stopping art monitor.");
                artMonitor.stopMonitoring();
                return null;
            }
        } catch (Throwable th) {
            logv("Stopping art monitor.");
            artMonitor.stopMonitoring();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logv(String message) {
        if (LOGV) {
            Log.d("ArtRequestItemLoader", message);
        }
    }
}
