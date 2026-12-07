package com.google.android.music.store;

import android.content.Context;
import android.content.UriMatcher;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.support.v4.util.SimpleArrayMap;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.google.android.music.R;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.artwork.ArtDownloader;
import com.google.android.music.download.cache.ArtCacheManager;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.download.cache.FilteredFileDeleter;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumArtContract;
import com.google.android.music.provider.contracts.ArtContractBase;
import com.google.android.music.provider.contracts.UrlArtContract;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.FifeImageUrlUtil;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class ArtContentProviderHelper {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private final Context mAppContext;
    private final ArtCacheManager mArtCacheManager;
    private final ArtDownloader mArtDownloader;
    private final Handler mCloseListenerHandler;
    private final FilteredFileDeleter mFilteredFileDeleter = new FilteredFileDeleter() { // from class: com.google.android.music.store.ArtContentProviderHelper.1
        @Override // com.google.android.music.download.cache.FilteredFileDeleter
        public Set<ContentIdentifier> getFilteredIds() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.music.download.cache.FilteredFileDeleter
        public boolean shouldFilterFile(File file) {
            boolean z;
            synchronized (ArtContentProviderHelper.this.mFilteredFileDeleter) {
                z = ArtContentProviderHelper.this.mOpenFileRefCount != null && ArtContentProviderHelper.this.mOpenFileRefCount.containsKey(file.getAbsolutePath());
                if (ArtContentProviderHelper.LOGV && z) {
                    String valueOf = String.valueOf(file);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
                    sb.append("shouldFilter file = ");
                    sb.append(valueOf);
                    Log.i("ArtCPHelper", sb.toString());
                }
            }
            return z;
        }
    };
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private final SimpleArrayMap<String, Integer> mOpenFileRefCount;
    private final Store mStore;
    private final UriMatcher mUriMatcher;

    public ArtContentProviderHelper(Context context, Store store, UriMatcher uriMatcher, NetworkConnectivityMonitor networkConnectivityMonitor, ArtDownloader artDownloader, Handler closeListenerHandler, ArtCacheManager artCacheManager) {
        Preconditions.checkNotNull(closeListenerHandler);
        this.mAppContext = context.getApplicationContext();
        this.mStore = store;
        this.mUriMatcher = uriMatcher;
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        this.mArtDownloader = artDownloader;
        this.mCloseListenerHandler = closeListenerHandler;
        if (Build.VERSION.SDK_INT >= 19) {
            this.mArtCacheManager = artCacheManager;
            this.mOpenFileRefCount = new SimpleArrayMap<>();
            this.mArtCacheManager.registerDeleteFilter(this.mFilteredFileDeleter);
            return;
        }
        this.mArtCacheManager = null;
        this.mOpenFileRefCount = null;
    }

    private static ParcelFileDescriptor getMusicUserContentPromoteNautilusPipe(Context context) {
        ParcelFileDescriptor[] parcelFileDescriptorArr;
        final Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.nautilus_play_widget);
        if (decodeResource == null) {
            Log.e("ArtCPHelper", "Could not create bitmap");
            return null;
        }
        try {
            parcelFileDescriptorArr = ParcelFileDescriptor.createPipe();
            try {
                if (false) { throw (IOException) null; }
                final ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorArr[1]);
                AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.store.ArtContentProviderHelper.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!decodeResource.compress(Bitmap.CompressFormat.PNG, 100, autoCloseOutputStream)) {
                                Log.e("ArtCPHelper", "Could not compress bitmap.");
                            }
                        } finally {
                            IOUtils.safeClose(autoCloseOutputStream);
                        }
                    }
                });
            } catch (IOException e) {
                e = e;
                Log.e("ArtCPHelper", "Could not create pipe", e);
                if (parcelFileDescriptorArr != null) {
                }
                return null;
            }
        } catch (IOException e) {
            parcelFileDescriptorArr = null;
        }
        if (parcelFileDescriptorArr != null || parcelFileDescriptorArr.length <= 0) {
            return null;
        }
        return parcelFileDescriptorArr[0];
    }

    public ParcelFileDescriptor openArtFile(Uri uri) throws FileNotFoundException {
        int match = this.mUriMatcher.match(uri);
        int i = -1;
        int width = UrlArtContract.getWidth(uri, -1);
        int height = UrlArtContract.getHeight(uri, -1);
        if (width > 0 || height > 0) {
            i = Math.max(width, height);
        }
        ParcelFileDescriptor parcelFileDescriptor = null;
        if (match == 800 || match == 803 || match == 805) {
            long parseLong = Long.parseLong(uri.getLastPathSegment());
            if (parseLong <= 0) {
                if (LOGV) {
                    Log.w("ArtCPHelper", "Unknown album art requested");
                }
            } else {
                String artLocationForAlbum = this.mStore.getArtLocationForAlbum(parseLong);
                ArtContractBase.DownloadMode mode = UrlArtContract.getMode(uri);
                if (mode == null) {
                    mode = ArtContractBase.DownloadMode.DOWNLOAD_IF_MISSING;
                }
                parcelFileDescriptor = handleUrlArt(this.mAppContext, artLocationForAlbum, i, mode);
            }
        } else if (match == 806) {
            parcelFileDescriptor = handleUrlArt(this.mAppContext, UrlArtContract.getRemoteUrl(uri), i, UrlArtContract.getMode(uri));
        } else if (match == 2100) {
            parcelFileDescriptor = getMusicUserContentPromoteNautilusPipe(this.mAppContext);
        } else {
            String valueOf = String.valueOf(uri.toString());
            Log.e("ArtCPHelper", valueOf.length() != 0 ? "Unrecognized openFile request: ".concat(valueOf) : new String("Unrecognized openFile request: "));
        }
        if (parcelFileDescriptor == null) {
            throw new FileNotFoundException();
        }
        if (!parcelFileDescriptor.getFileDescriptor().valid()) {
            String valueOf2 = String.valueOf(uri.toString());
            Log.e("ArtCPHelper", valueOf2.length() != 0 ? "Invalid file descriptor for ".concat(valueOf2) : new String("Invalid file descriptor for "));
            throw new FileNotFoundException();
        }
        return parcelFileDescriptor;
    }

    private ParcelFileDescriptor handleUrlArt(Context context, String url, int requestedSize, ArtContractBase.DownloadMode mode) throws FileNotFoundException {
        int i;
        ParcelFileDescriptor parcelFileDescriptor = null;
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        boolean isRemoteLocationSideLoaded = CacheUtils.isRemoteLocationSideLoaded(url);
        boolean z = !this.mNetworkConnectivityMonitor.isUnmeteredWifiOrEthernetConnected();
        if (!z) {
            i = 0;
        } else {
            z = MusicPreferences.shouldLimitArtSizeOnMeteredConnection();
            if (!z) {
                i = 0;
            } else {
                i = MusicPreferences.getLimitedArtSizePixels();
            }
        }
        ArtInfo artFileDescriptor = getArtFileDescriptor(url);
        if (artFileDescriptor != null) {
            if (isRemoteLocationSideLoaded || mode != ArtContractBase.DownloadMode.DOWNLOAD_IF_MISSING || requestedSize == -1) {
                parcelFileDescriptor = artFileDescriptor.pfd;
            } else if (!FifeImageUrlUtil.isFifeHostedUrl(url)) {
                parcelFileDescriptor = artFileDescriptor.pfd;
            } else if (Math.min(MusicPreferences.getBucketedArtSize(requestedSize), MusicPreferences.getMaxArtSize()) <= MusicPreferences.getBucketedArtSize(artFileDescriptor.bucketedSize)) {
                parcelFileDescriptor = artFileDescriptor.pfd;
            } else if (z && artFileDescriptor.bucketedSize >= i) {
                parcelFileDescriptor = artFileDescriptor.pfd;
            }
        }
        if (parcelFileDescriptor == null && mode == ArtContractBase.DownloadMode.DOWNLOAD_IF_MISSING && !isRemoteLocationSideLoaded) {
            if (MusicUtils.getStreamingAccount(context) != null) {
                if (requestedSize == -1) {
                    requestedSize = MusicPreferences.getDefaultBucketedArtSize();
                }
                startArtDownload(url, requestedSize, false);
            }
        }
        return parcelFileDescriptor;
    }

    private ArtInfo getArtFileDescriptor(String remoteLocation) throws FileNotFoundException {
        ArtFileInfo artFileInfo;
        int i;
        File resolveArtPath;
        Uri mediaStoreAlbumArt;
        ArtDownloader.LowMemoryArtInfo lowMemoryArtInfo;
        ParcelFileDescriptor parcelFileDescriptor = null;
        if (!(MusicUtils.getStreamingAccount(this.mAppContext) != null)) {
            artFileInfo = null;
        } else {
            artFileInfo = this.mStore.getArtFileInfo(remoteLocation);
            if ((artFileInfo == null || artFileInfo.localLocation == null) && (lowMemoryArtInfo = this.mArtDownloader.getLowMemoryArtInfo(remoteLocation)) != null) {
                return new ArtInfo(openParcelFileDescriptor(lowMemoryArtInfo.getFile()), lowMemoryArtInfo.getBucketedSize());
            }
        }
        if (artFileInfo == null) {
            i = -1;
        } else {
            i = artFileInfo.bucketedSize;
        }
        if (artFileInfo == null) {
            resolveArtPath = null;
        } else {
            resolveArtPath = CacheUtils.resolveArtPath(this.mAppContext, artFileInfo.localLocation, artFileInfo.localLocationStorageType, artFileInfo.volumeUUID);
        }
        if (resolveArtPath == null || !resolveArtPath.exists() || resolveArtPath.length() == 0) {
            if (remoteLocation != null && CacheUtils.isRemoteLocationSideLoaded(remoteLocation) && (mediaStoreAlbumArt = AlbumArtContract.getMediaStoreAlbumArt(Long.parseLong(remoteLocation.substring("mediastore:".length())))) != null) {
                try {
                    parcelFileDescriptor = this.mAppContext.getContentResolver().openFileDescriptor(mediaStoreAlbumArt, "r");
                } catch (Exception e) {
                }
            }
        } else {
            parcelFileDescriptor = openParcelFileDescriptor(resolveArtPath);
        }
        return new ArtInfo(parcelFileDescriptor, i);
    }

    private ParcelFileDescriptor openParcelFileDescriptor(File file) throws FileNotFoundException {
        if (Build.VERSION.SDK_INT < 19) {
            return ParcelFileDescriptor.open(file, 268435456);
        }
        return openParcelFileDescriptorApi19(file);
    }

    private ParcelFileDescriptor openParcelFileDescriptorApi19(File file) throws FileNotFoundException {
        ParcelFileDescriptor open;
        final String absolutePath = file.getAbsolutePath();
        synchronized (this.mFilteredFileDeleter) {
            try {
                try {
                    open = ParcelFileDescriptor.open(file, 268435456, this.mCloseListenerHandler, new ParcelFileDescriptor.OnCloseListener() { // from class: com.google.android.music.store.ArtContentProviderHelper.3
                        @Override // android.os.ParcelFileDescriptor.OnCloseListener
                        public void onClose(IOException e) {
                            if (e != null) {
                                Log.w("ArtCPHelper", "File descriptor not closed cleanly", e);
                            }
                            synchronized (ArtContentProviderHelper.this.mFilteredFileDeleter) {
                                Integer num = (Integer) ArtContentProviderHelper.this.mOpenFileRefCount.get(absolutePath);
                                if (num.intValue() == 1) {
                                    ArtContentProviderHelper.this.mOpenFileRefCount.remove(absolutePath);
                                } else {
                                    ArtContentProviderHelper.this.mOpenFileRefCount.put(absolutePath, Integer.valueOf(num.intValue() - 1));
                                }
                            }
                        }
                    });
                    Integer num = this.mOpenFileRefCount.get(absolutePath);
                    if (num != null) {
                        this.mOpenFileRefCount.put(absolutePath, Integer.valueOf(num.intValue() + 1));
                    } else {
                        this.mOpenFileRefCount.put(absolutePath, 1);
                    }
                } catch (IOException e) {
                    String valueOf = String.valueOf(absolutePath);
                    FileNotFoundException fileNotFoundException = new FileNotFoundException(valueOf.length() != 0 ? "IOException when opening fd for ".concat(valueOf) : new String("IOException when opening fd for "));
                    fileNotFoundException.initCause(e);
                    throw fileNotFoundException;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return open;
    }

    private void startArtDownload(String remoteUrl, int requestedSize, boolean prefetch) {
        if (requestedSize <= 0) {
            StringBuilder sb = new StringBuilder(39);
            sb.append("size must be positive, got: ");
            sb.append(requestedSize);
            throw new IllegalArgumentException(sb.toString());
        } else if (TextUtils.isEmpty(remoteUrl)) {
            String valueOf = String.valueOf(remoteUrl);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "url must be non-empty, got: ".concat(valueOf) : new String("url must be non-empty, got: "));
        } else if (CacheUtils.isRemoteLocationSideLoaded(remoteUrl)) {
            String valueOf2 = String.valueOf(remoteUrl);
            throw new IllegalArgumentException(valueOf2.length() != 0 ? "url must not be sideloaded, got: ".concat(valueOf2) : new String("url must not be sideloaded, got: "));
        } else if (!URLUtil.isNetworkUrl(remoteUrl)) {
            String valueOf3 = String.valueOf(remoteUrl);
            throw new IllegalArgumentException(valueOf3.length() != 0 ? "url must be network url, got: ".concat(valueOf3) : new String("url must be network url, got: "));
        } else {
            this.mArtDownloader.download(remoteUrl, requestedSize, prefetch);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ArtInfo {
        final int bucketedSize;
        final ParcelFileDescriptor pfd;

        public ArtInfo(ParcelFileDescriptor pfd, int bucketedSize) {
            this.pfd = pfd;
            this.bucketedSize = bucketedSize;
        }
    }
}
