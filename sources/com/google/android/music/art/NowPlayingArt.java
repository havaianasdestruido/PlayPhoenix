package com.google.android.music.art;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.music.Factory;
import com.google.android.music.art.ArtResolver;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.ChangeNotifier;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.FeedbackBucketType;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.SilentFeedbackType;
import com.google.android.music.utils.SystemUtils;
import com.google.common.base.Preconditions;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class NowPlayingArt {
    private long mAlbumId;
    private final ArtDescriptorFactory mArtDescriptorFactory;
    private final ArtStatusListener mArtListener;
    private ArtRequest mArtRequest;
    private final ArtResolver mArtResolver;
    protected final int mArtSizePixels;
    protected final Context mContext;
    private ArtRequest mDefaultArtRequest;
    private boolean mDestroyed;
    private final Handler mHandler;
    private final ArtResolver.RequestListener mListener;
    private final int mMaxReadyDelayMillis;
    private boolean mMayUseDefaultArt;

    /* loaded from: classes.dex */
    public interface ArtStatusListener {
        void onArtCleared(Context context);

        void onArtLoaded(Context context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class DefaultArtForcedUpdateRunnable implements Runnable {
        private final ArtRequest mOriginalRequest;

        DefaultArtForcedUpdateRunnable(ArtRequest r) {
            this.mOriginalRequest = r;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArtRequest artRequest = this.mOriginalRequest;
            if (artRequest != null && artRequest == NowPlayingArt.this.mArtRequest) {
                NowPlayingArt.this.mMayUseDefaultArt = true;
                NowPlayingArt.this.notifyArtLoaded(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyArtLoaded(boolean isRealArt) {
        this.mHandler.removeCallbacksAndMessages(null);
        ArtStatusListener artStatusListener = this.mArtListener;
        if (artStatusListener != null) {
            artStatusListener.onArtLoaded(this.mContext);
        }
    }

    public NowPlayingArt(Context context, ArtStatusListener artListener) {
        this(context, artListener, Factory.getClock(), Factory.getArtDescriptorFactory(), Factory.getArtResolver(context));
    }

    public NowPlayingArt(Context context, final ChangeNotifier changeNotifier) {
        this(context, new ArtStatusListener() { // from class: com.google.android.music.art.NowPlayingArt.2
            @Override // com.google.android.music.art.NowPlayingArt.ArtStatusListener
            public void onArtLoaded(Context context2) {
                ChangeNotifier.this.notifyArtLoaded();
            }

            @Override // com.google.android.music.art.NowPlayingArt.ArtStatusListener
            public void onArtCleared(Context context2) {
            }
        }, Factory.getClock(), Factory.getArtDescriptorFactory(), Factory.getArtResolver(context));
    }

    public NowPlayingArt(Context context, ArtStatusListener artListener, Clock clock, ArtDescriptorFactory artDescriptorFactory, ArtResolver artResolver) {
        this.mDestroyed = false;
        this.mAlbumId = -1L;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mListener = new ArtResolver.RequestListener() { // from class: com.google.android.music.art.NowPlayingArt.1
            @Override // com.google.android.music.art.ArtResolver.RequestListener
            public void onArtRequestComplete(ArtRequest request) {
                if (request != NowPlayingArt.this.mDefaultArtRequest) {
                    if (request == NowPlayingArt.this.mArtRequest) {
                        NowPlayingArt.this.notifyArtLoaded(true);
                        return;
                    }
                    String valueOf = String.valueOf(request);
                    String valueOf2 = String.valueOf(NowPlayingArt.this.mArtRequest);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 45 + String.valueOf(valueOf2).length());
                    sb.append("this should not happen: request=");
                    sb.append(valueOf);
                    sb.append(" mArtRequest=");
                    sb.append(valueOf2);
                    throw new IllegalStateException(sb.toString());
                } else if (!request.didRenderSuccessfully()) {
                    Log.wtf("NowPlayingArt", "Getting the default art failed");
                    NowPlayingArt.this.mDefaultArtRequest.release();
                    NowPlayingArt.this.mDefaultArtRequest = null;
                }
            }
        };
        MusicUtils.assertMainProcess(context, "Can only be created in main process");
        checkState();
        this.mContext = context;
        this.mArtListener = artListener;
        this.mArtDescriptorFactory = artDescriptorFactory;
        this.mArtResolver = artResolver;
        this.mMaxReadyDelayMillis = ConfigUtils.getMaxUpdateNotificationDelayMillis();
        if (Build.VERSION.SDK_INT < 19 || SystemUtils.isLowMemory(context)) {
            this.mArtSizePixels = 256;
        } else {
            this.mArtSizePixels = 1024;
        }
        ArtRequest art = this.mArtResolver.getArt(this.mArtDescriptorFactory.createDefaultArtDescriptor(ArtType.NOTIFICATION, this.mArtSizePixels, 1.0f), this.mListener);
        this.mDefaultArtRequest = art;
        art.retain();
    }

    public void destroy() {
        checkState();
        clearLoadedArt();
        ArtRequest artRequest = this.mDefaultArtRequest;
        if (artRequest != null) {
            artRequest.cancelRequest();
            this.mDefaultArtRequest.release();
            this.mDefaultArtRequest = null;
        }
        this.mDestroyed = true;
    }

    public void loadArt(PlayQueueItem item) {
        String valueOf = String.valueOf(item);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
        sb.append("loadArt called for ");
        sb.append(valueOf);
        Log.d("NowPlayingArt", sb.toString());
        checkState();
        if (item == null) {
            clearLoadedArt();
        } else if (this.mArtRequest != null && item.getAlbumId() == this.mAlbumId) {
            if (this.mArtRequest.isInFinalState()) {
                notifyArtLoaded(true);
            }
        } else {
            this.mAlbumId = item.getAlbumId();
            Document document = new Document();
            document.setType(Document.Type.ALBUM);
            document.setId(this.mAlbumId);
            ArtDescriptor createArtDescriptor = this.mArtDescriptorFactory.createArtDescriptor(ArtType.NOTIFICATION, this.mArtSizePixels, 1.0f, document);
            clearLoadedArt();
            ArtRequest andRetainArtIfAvailable = this.mArtResolver.getAndRetainArtIfAvailable(createArtDescriptor);
            this.mArtRequest = andRetainArtIfAvailable;
            if (andRetainArtIfAvailable != null) {
                notifyArtLoaded(true);
                return;
            }
            this.mMayUseDefaultArt = false;
            ArtRequest art = this.mArtResolver.getArt(createArtDescriptor, this.mListener);
            this.mArtRequest = art;
            art.retain();
            this.mHandler.postDelayed(new DefaultArtForcedUpdateRunnable(this.mArtRequest), this.mMaxReadyDelayMillis);
        }
    }

    private void clearLoadedArt() {
        checkState();
        this.mHandler.removeCallbacksAndMessages(null);
        this.mMayUseDefaultArt = false;
        ArtRequest artRequest = this.mArtRequest;
        if (artRequest != null) {
            artRequest.cancelRequest();
            this.mArtRequest.release();
            this.mArtRequest = null;
        }
        ArtStatusListener artStatusListener = this.mArtListener;
        if (artStatusListener != null) {
            artStatusListener.onArtCleared(this.mContext);
        }
    }

    public boolean isArtReady() {
        checkState();
        ArtRequest artRequest = this.mArtRequest;
        if (artRequest == null) {
            return false;
        }
        if (artRequest.isInFinalState()) {
            return true;
        }
        return this.mMayUseDefaultArt;
    }

    public Bitmap getArt() {
        checkState();
        if (!isArtReady()) {
            Factory.getSilentFeedbackHandler(this.mContext).reportError(SilentFeedbackType.NOW_PLAYING_ART_ILLEGAL_STATE, FeedbackBucketType.OTHER_REPORT);
            String valueOf = String.valueOf(this.mArtRequest);
            boolean z = this.mMayUseDefaultArt;
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 73);
            sb.append("getArt() called before art is ready. mArtRequest=");
            sb.append(valueOf);
            sb.append(",mMayUseDefaultArt=");
            sb.append(z);
            Log.wtf("NowPlayingArt", sb.toString());
        }
        ArtRequest artRequest = this.mArtRequest;
        if (artRequest != null && artRequest.didRenderSuccessfully()) {
            return this.mArtRequest.getResultBitmap();
        }
        ArtRequest artRequest2 = this.mDefaultArtRequest;
        if (artRequest2 != null && artRequest2.didRenderSuccessfully()) {
            return this.mDefaultArtRequest.getResultBitmap();
        }
        return null;
    }

    private void checkState() {
        MusicUtils.assertMainThread();
        Preconditions.checkState(!this.mDestroyed);
    }

    public void dump(PrintWriter writer) {
        writer.println("NowPlayingArt:");
        String valueOf = String.valueOf(this.mArtRequest);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 12);
        sb.append("mArtRequest=");
        sb.append(valueOf);
        writer.println(sb.toString());
        String valueOf2 = String.valueOf(this.mDefaultArtRequest);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 19);
        sb2.append("mDefaultArtRequest=");
        sb2.append(valueOf2);
        writer.println(sb2.toString());
        boolean z = this.mDestroyed;
        StringBuilder sb3 = new StringBuilder(16);
        sb3.append("mDestroyed=");
        sb3.append(z);
        writer.println(sb3.toString());
    }
}
