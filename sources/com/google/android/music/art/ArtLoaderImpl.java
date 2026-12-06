package com.google.android.music.art;

import android.content.Context;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.google.android.music.art.ArtLoader;
import com.google.android.music.download.artwork.ArtMonitor;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.ArtContractBase;
import com.google.android.music.provider.contracts.UrlArtContract;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.ThrowingThreadPoolExecutor;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ArtLoaderImpl implements ArtLoader {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ART_RESOLVER);
    private static final Comparator<Runnable> TASK_COMPARATOR = new Comparator<Runnable>() { // from class: com.google.android.music.art.ArtLoaderImpl.1
        @Override // java.util.Comparator
        public int compare(Runnable lhs, Runnable rhs) {
            RequestRunnable extractRequestRunnable = extractRequestRunnable(lhs);
            RequestRunnable extractRequestRunnable2 = extractRequestRunnable(rhs);
            if (extractRequestRunnable.mListener == null && extractRequestRunnable2.mListener != null) {
                return 1;
            }
            if (extractRequestRunnable.mListener != null && extractRequestRunnable2.mListener == null) {
                return -1;
            }
            return extractRequestRunnable2.mRequestNumber - extractRequestRunnable.mRequestNumber;
        }

        private RequestRunnable extractRequestRunnable(Runnable runnable) {
            return ((ArtLoaderImplExecutor.ArtLoaderImplFutureTask) runnable).getRunnable();
        }
    };
    private final ArtMonitor mArtMonitor;
    private final Context mContext;
    private final ExecutorService mExecutor;
    private final AtomicInteger mRequestCount;
    private final FileDescriptorRetriever mRetriever;
    private final Set<RequestRunnable> mRunningTasks;

    public ArtLoaderImpl(Context context, ArtMonitor artMonitor) {
        this(context, artMonitor, new FileDescriptorRetriever(), new ArtLoaderImplExecutor(3, 5, 3L, TimeUnit.SECONDS, new PriorityBlockingQueue(10, TASK_COMPARATOR), new ThreadFactoryBuilder().setNameFormat("ArtLoaderImpl worker %d").setPriority(10).build()));
    }

    ArtLoaderImpl(Context context, ArtMonitor artMonitor, FileDescriptorRetriever retriever, ExecutorService executor) {
        this.mRequestCount = new AtomicInteger(0);
        this.mRunningTasks = Collections.synchronizedSet(new HashSet());
        this.mContext = context;
        this.mArtMonitor = artMonitor;
        this.mRetriever = retriever;
        this.mExecutor = executor;
    }

    @Override // com.google.android.music.art.ArtLoader
    public ParcelFileDescriptor getArtFileDescriptorSync(final String remoteArtUrl, ArtLoader.DownloadMode mode, int requestedSize) throws InterruptedException {
        MusicUtils.assertNotMainThread();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final AtomicReference atomicReference = new AtomicReference();
        getArtFileDescriptorAsync(remoteArtUrl, mode, requestedSize, new ArtLoader.Listener(this) { // from class: com.google.android.music.art.ArtLoaderImpl.2
            @Override // com.google.android.music.art.ArtLoader.Listener
            public void onSuccess(String remoteArtUrl2, ParcelFileDescriptor pfd, int requestedSize2) {
                atomicReference.set(pfd);
                countDownLatch.countDown();
            }

            @Override // com.google.android.music.art.ArtLoader.Listener
            public void onFailed(String remoteArtUrl2) {
                countDownLatch.countDown();
            }
        });
        countDownLatch.await();
        return (ParcelFileDescriptor) atomicReference.get();
    }

    public void getArtFileDescriptorAsync(String remoteArtUrl, ArtLoader.DownloadMode mode, int requestedSize, ArtLoader.Listener listener) {
        getArtFileDescriptorAsync(remoteArtUrl, mode, requestedSize, listener, null);
    }

    @Override // com.google.android.music.art.ArtLoader
    public void getArtFileDescriptorAsync(final String remoteArtUrl, ArtLoader.DownloadMode mode, int requestedSize, final ArtLoader.Listener listener, final Handler listenerHandler) {
        if (requestedSize <= 0) {
            StringBuilder sb = new StringBuilder(48);
            sb.append("requested size must be positive, got ");
            sb.append(requestedSize);
            throw new IllegalArgumentException(sb.toString());
        } else if (TextUtils.isEmpty(remoteArtUrl)) {
            String valueOf = String.valueOf(remoteArtUrl);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "remote art url must be non-empty, got ".concat(valueOf) : new String("remote art url must be non-empty, got "));
        } else if (listenerHandler != null && listener == null) {
            throw new IllegalArgumentException("listenerHandler specified without listener?");
        } else {
            if (!CacheUtils.isRemoteLocationSideLoaded(remoteArtUrl) && !URLUtil.isNetworkUrl(remoteArtUrl)) {
                String valueOf2 = String.valueOf(remoteArtUrl);
                Log.w("ArtLoaderImpl", valueOf2.length() != 0 ? "url must be sideloaded/network url, got: ".concat(valueOf2) : new String("url must be sideloaded/network url, got: "), new Throwable());
                notifyListenerOnHandler(listenerHandler, null, remoteArtUrl, listener, requestedSize);
                return;
            }
            RequestRunnable requestRunnable = new RequestRunnable(remoteArtUrl, mode, requestedSize, listener, listenerHandler);
            this.mRunningTasks.add(requestRunnable);
            this.mExecutor.submit(requestRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class RequestRunnable implements Runnable {
        private ArtMonitor.ArtChangeListener mArtMonitorListener;
        private final ArtLoader.Listener mListener;
        private final Handler mListenerHandler;
        private final ArtLoader.DownloadMode mMode;
        private final String mRemoteArtUrl;
        private final int mRequestNumber;
        private int mRequestedSize;

        public RequestRunnable(String remoteArtUrl, ArtLoader.DownloadMode mode, int requestedSize, ArtLoader.Listener listener, Handler listenerHandler) {
            this.mRemoteArtUrl = remoteArtUrl;
            this.mMode = mode;
            this.mListener = listener;
            this.mListenerHandler = listenerHandler;
            this.mRequestedSize = requestedSize;
            this.mRequestNumber = ArtLoaderImpl.this.mRequestCount.getAndIncrement();
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = this.mMode == ArtLoader.DownloadMode.DOWNLOAD_AND_WAIT;
            ParcelFileDescriptor parcelFileDescriptor = null;
            if (z) {
                this.mArtMonitorListener = new ArtMonitor.ArtChangeListener() { // from class: com.google.android.music.art.ArtLoaderImpl.RequestRunnable.1
                    @Override // com.google.android.music.download.artwork.ArtMonitor.ArtChangeListener
                    public void onArtChanged(String remoteLocation, int fulfilledSize) {
                        ParcelFileDescriptor parcelFileDescriptor2;
                        if (fulfilledSize < MusicPreferences.getBucketedArtSize(RequestRunnable.this.mRequestedSize) || !ArtLoaderImpl.this.mRunningTasks.remove(RequestRunnable.this)) {
                            if (ArtLoaderImpl.LOGV) {
                                StringBuilder sb = new StringBuilder(String.valueOf(remoteLocation).length() + 38);
                                sb.append("ignoring onArtChanged for ");
                                sb.append(remoteLocation);
                                sb.append(" ");
                                sb.append(fulfilledSize);
                                Log.v("ArtLoaderImpl", sb.toString());
                                return;
                            }
                            return;
                        }
                        if (ArtLoaderImpl.LOGV) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(remoteLocation).length() + 40);
                            sb2.append("processing onArtChanged for ");
                            sb2.append(remoteLocation);
                            sb2.append(" ");
                            sb2.append(fulfilledSize);
                            Log.v("ArtLoaderImpl", sb2.toString());
                        }
                        ArtLoaderImpl.this.mArtMonitor.unregisterArtChangeListener(remoteLocation, this);
                        try {
                            parcelFileDescriptor2 = ArtLoaderImpl.this.mRetriever.getFileDescriptor(ArtLoaderImpl.this.mContext, remoteLocation, ArtLoader.DownloadMode.NO_DOWNLOAD, -1);
                        } catch (FileNotFoundException e) {
                            if (ArtLoaderImpl.LOGV) {
                                StringBuilder sb3 = new StringBuilder(String.valueOf(remoteLocation).length() + 50);
                                sb3.append("Failed to obtain art when requerying: ");
                                sb3.append(remoteLocation);
                                sb3.append(" ");
                                sb3.append(fulfilledSize);
                                Log.e("ArtLoaderImpl", sb3.toString());
                            }
                            parcelFileDescriptor2 = null;
                        }
                        ArtLoaderImpl.notifyListenerOnHandler(RequestRunnable.this.mListenerHandler, parcelFileDescriptor2, RequestRunnable.this.mRemoteArtUrl, RequestRunnable.this.mListener, RequestRunnable.this.mRequestedSize);
                    }

                    @Override // com.google.android.music.download.artwork.ArtMonitor.ArtChangeListener
                    public void onError(String remoteLocation, int fulfilledSize) {
                        if (fulfilledSize < MusicPreferences.getBucketedArtSize(RequestRunnable.this.mRequestedSize) || !ArtLoaderImpl.this.mRunningTasks.remove(RequestRunnable.this)) {
                            if (ArtLoaderImpl.LOGV) {
                                StringBuilder sb = new StringBuilder(String.valueOf(remoteLocation).length() + 33);
                                sb.append("ignoring onError for ");
                                sb.append(remoteLocation);
                                sb.append(" ");
                                sb.append(fulfilledSize);
                                Log.v("ArtLoaderImpl", sb.toString());
                                return;
                            }
                            return;
                        }
                        if (ArtLoaderImpl.LOGV) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(remoteLocation).length() + 35);
                            sb2.append("processing onError for ");
                            sb2.append(remoteLocation);
                            sb2.append(" ");
                            sb2.append(fulfilledSize);
                            Log.v("ArtLoaderImpl", sb2.toString());
                        }
                        ArtLoaderImpl.this.mArtMonitor.unregisterArtChangeListener(remoteLocation, this);
                        ArtLoaderImpl.notifyListenerOnHandler(RequestRunnable.this.mListenerHandler, null, RequestRunnable.this.mRemoteArtUrl, RequestRunnable.this.mListener, RequestRunnable.this.mRequestedSize);
                    }
                };
                ArtLoaderImpl.this.mArtMonitor.registerArtChangeListener(this.mRemoteArtUrl, this.mArtMonitorListener);
            } else {
                this.mArtMonitorListener = null;
            }
            try {
                parcelFileDescriptor = ArtLoaderImpl.this.mRetriever.getFileDescriptor(ArtLoaderImpl.this.mContext, this.mRemoteArtUrl, this.mMode, this.mRequestedSize);
            } catch (FileNotFoundException e) {
            }
            if ((parcelFileDescriptor != null || !z) && ArtLoaderImpl.this.mRunningTasks.remove(this)) {
                if (this.mArtMonitorListener != null) {
                    ArtLoaderImpl.this.mArtMonitor.unregisterArtChangeListener(this.mRemoteArtUrl, this.mArtMonitorListener);
                }
                ArtLoaderImpl.notifyListenerOnHandler(this.mListenerHandler, parcelFileDescriptor, this.mRemoteArtUrl, this.mListener, this.mRequestedSize);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyListenerOnHandler(Handler handler, final ParcelFileDescriptor pfd, final String remoteArtUrl, final ArtLoader.Listener listener, final int requestedSize) {
        if (handler == null) {
            notifyListener(remoteArtUrl, pfd, listener, requestedSize);
        } else {
            handler.post(new Runnable() { // from class: com.google.android.music.art.ArtLoaderImpl.3
                @Override // java.lang.Runnable
                public void run() {
                    ArtLoaderImpl.notifyListener(remoteArtUrl, pfd, listener, requestedSize);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyListener(String remoteArtUrl, ParcelFileDescriptor pfd, ArtLoader.Listener listener, int requestedSize) {
        if (pfd != null) {
            listener.onSuccess(remoteArtUrl, pfd, requestedSize);
        } else {
            listener.onFailed(remoteArtUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.art.ArtLoaderImpl$4  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$art$ArtLoader$DownloadMode;

        static {
            int[] iArr = new int[ArtLoader.DownloadMode.values().length];
            $SwitchMap$com$google$android$music$art$ArtLoader$DownloadMode = iArr;
            try {
                iArr[ArtLoader.DownloadMode.NO_DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtLoader$DownloadMode[ArtLoader.DownloadMode.DOWNLOAD_AND_WAIT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtLoader$DownloadMode[ArtLoader.DownloadMode.START_DOWNLOAD_IF_MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArtContractBase.DownloadMode convertMode(ArtLoader.DownloadMode mode) {
        int i = AnonymousClass4.$SwitchMap$com$google$android$music$art$ArtLoader$DownloadMode[mode.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                return ArtContractBase.DownloadMode.DOWNLOAD_IF_MISSING;
            }
            String valueOf = String.valueOf(mode);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
            sb.append("Unsupported DownloadMode: ");
            sb.append(valueOf);
            throw new IllegalArgumentException(sb.toString());
        }
        return ArtContractBase.DownloadMode.NO_DOWNLOAD;
    }

    /* loaded from: classes.dex */
    private static class ArtLoaderImplExecutor extends ThrowingThreadPoolExecutor {
        public ArtLoaderImplExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory) {
            super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory, new RejectedExecutionHandler() { // from class: com.google.android.music.art.ArtLoaderImpl.ArtLoaderImplExecutor.1
                @Override // java.util.concurrent.RejectedExecutionHandler
                public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
                    RequestRunnable requestRunnable = (RequestRunnable) r;
                    ArtLoaderImpl.notifyListenerOnHandler(requestRunnable.mListenerHandler, null, requestRunnable.mRemoteArtUrl, requestRunnable.mListener, requestRunnable.mRequestedSize);
                }
            });
        }

        @Override // java.util.concurrent.AbstractExecutorService
        protected <T> RunnableFuture<T> newTaskFor(Runnable command, T result) {
            return new ArtLoaderImplFutureTask((RequestRunnable) command, result);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class ArtLoaderImplFutureTask<V> extends FutureTask<V> {
            private final RequestRunnable mRunnable;

            public ArtLoaderImplFutureTask(RequestRunnable runnable, V result) {
                super(runnable, result);
                this.mRunnable = runnable;
            }

            public RequestRunnable getRunnable() {
                return this.mRunnable;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class FileDescriptorRetriever {
        public ParcelFileDescriptor getFileDescriptor(Context context, String remoteLocation, ArtLoader.DownloadMode downloadMode, int requestedSize) throws FileNotFoundException {
            return UrlArtContract.openFileDescriptor(context, remoteLocation, ArtLoaderImpl.convertMode(downloadMode), requestedSize, requestedSize);
        }
    }
}
