package com.google.android.music.download;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.MusicRequest;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.download.DownloadState;
import com.google.android.music.download.artwork.ArtDownloadProgress;
import com.google.android.music.download.artwork.ArtDownloadRequest;
import com.google.android.music.download.artwork.ArtOwner;
import com.google.android.music.download.cache.InternalCacheManager;
import com.google.android.music.log.Log;
import com.google.android.music.net.NetworkBandwidthMonitor;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.FifeImageUrlUtil;
import com.google.android.music.utils.IOUtils;
import com.google.common.io.Closeables;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpRequestBase;

/* loaded from: classes.dex */
public class ArtDownloadTask extends BaseDownloadTask<ArtDownloadRequest, ArtDownloadProgress, ArtOwner> {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private volatile int mBucketedRequestSizeFulfilled;
    private volatile HttpRequestBase mHttpRequest;
    private final String mOriginalArtUrl;
    private String mRewrittenArtUrl;
    private volatile int mSizeToStore;

    public ArtDownloadTask(Context context, ArtDownloadRequest downloadRequest, IDownloadProgressListener downloadProgressListener, NetworkConnectivityMonitor networkConnectivityMonitor, NetworkBandwidthMonitor networkBandwidthMonitor, NetworkPolicyMonitor networkPolicyMonitor, InternalCacheManager cacheManager, int taskNumber) {
        super(context, downloadRequest, downloadProgressListener, networkConnectivityMonitor, networkBandwidthMonitor, networkPolicyMonitor, cacheManager, taskNumber);
        this.mOriginalArtUrl = downloadRequest.getRemoteUrl();
        this.mBucketedRequestSizeFulfilled = MusicPreferences.getBucketedArtSize(downloadRequest.getBucketedSize());
        this.mSizeToStore = this.mBucketedRequestSizeFulfilled;
    }

    @Override // com.google.android.music.download.BaseDownloadTask, com.google.android.music.download.DownloadTask
    public void cancel() {
        HttpRequestBase httpRequestBase = this.mHttpRequest;
        if (httpRequestBase != null) {
            httpRequestBase.abort();
        }
        super.cancel();
    }

    @Override // com.google.android.music.download.BaseDownloadTask
    protected void onFinished() {
    }

    @Override // com.google.android.music.download.BaseDownloadTask
    protected int download() throws IOException, InterruptedException {
        if (isOnMobileOrMeteredConnection() && MusicPreferences.shouldLimitArtSizeOnMeteredConnection()) {
            this.mSizeToStore = Math.min(this.mSizeToStore, MusicPreferences.getBucketedArtSize(MusicPreferences.getLimitedArtSizePixels()));
        }
        try {
            boolean isFifeHostedUrl = FifeImageUrlUtil.isFifeHostedUrl(this.mOriginalArtUrl);
            this.mRewrittenArtUrl = prepareArtUrl(this.mOriginalArtUrl, isFifeHostedUrl);
            if (!isFifeHostedUrl) {
                this.mBucketedRequestSizeFulfilled = MusicPreferences.getMaxArtSize();
                this.mSizeToStore = this.mBucketedRequestSizeFulfilled;
            }
            int performDownload = performDownload(this.mRewrittenArtUrl);
            if (performDownload == 4 && isFifeHostedUrl) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(getDownloadRequest().getFileLocation().getFullPath().toString(), options);
                if (options.outWidth >= 0 && options.outWidth < this.mBucketedRequestSizeFulfilled && options.outHeight >= 0 && options.outHeight < this.mBucketedRequestSizeFulfilled) {
                    this.mBucketedRequestSizeFulfilled = MusicPreferences.getMaxArtSize();
                    this.mSizeToStore = this.mBucketedRequestSizeFulfilled;
                }
            }
            return performDownload;
        } catch (IOException e) {
            logIOExceptionEvent();
            if (LOGV) {
                String valueOf = String.valueOf(e.getMessage());
                Log.w("ArtDownloadTask", valueOf.length() != 0 ? "Art download failed because of IO Error: ".concat(valueOf) : new String("Art download failed because of IO Error: "));
            }
            getDownloadRequest().getFileLocation().getFullPath().delete();
            throw e;
        }
            // int statusCode = e2.getStatusCode();
            // logHttpErrorEvent(statusCode);
            // if (LOGV) {
                // String str = this.mRewrittenArtUrl;
                // StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 79);
                // sb.append("Art download request returned HTTP error: statusCode=");
                // sb.append(statusCode);
                // sb.append(", rewrittenUrl=");
                // sb.append(str);
                // Log.w("ArtDownloadTask", sb.toString());
            // }
            // return 1;
        // }
    }

    private int performDownload(String artUrl) throws IOException {
        File parentFile = getDownloadRequest().getFileLocation().getFullPath().getParentFile();
        if (parentFile == null) {
            String valueOf = String.valueOf(getDownloadRequest().getFileLocation().getFullPath());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
            sb.append("Got null parent directory for ");
            sb.append(valueOf);
            Log.e("ArtDownloadTask", sb.toString());
            return 5;
        } else if (!parentFile.exists() && !parentFile.mkdirs()) {
            String valueOf2 = String.valueOf(getDownloadRequest().getFileLocation().getFullPath());
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 36);
            sb2.append("Error creating parent directory for ");
            sb2.append(valueOf2);
            Log.e("ArtDownloadTask", sb2.toString());
            return 5;
        } else {
            MusicHttpClient sharedMusicHttpClient = Factory.getSharedMusicHttpClient(getContext());
            this.mHttpRequest = new HttpGet(artUrl);
            InputStream inputStream = null;
            logArtDownloadHttpRequest(artUrl);
            if (getDownloadState().getState() == DownloadState.State.CANCELED) {
                return 5;
            }
            HttpResponse execute = sharedMusicHttpClient.execute(this.mHttpRequest);
            if (getDownloadState().getState() == DownloadState.State.CANCELED) {
                return 5;
            }
            getDownloadState().setHttpContentType(DownloadUtils.parseContentType(execute));
            getDownloadState().resetCompletedBytes();
            FileOutputStream fileOutputStream = new FileOutputStream(getDownloadRequest().getFileLocation().getFullPath());
            long j = -1;
            try {
                Header[] headers = execute.getHeaders("Content-Length");
                if (headers != null && headers.length > 0) {
                    String value = headers[0].getValue();
                    if (!TextUtils.isEmpty(value) && TextUtils.isDigitsOnly(value)) {
                        j = Long.parseLong(value);
                    }
                }
                inputStream = execute.getEntity().getContent();
                byte[] bArr = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    getDownloadState().incrementCompletedBytes(read);
                    fileOutputStream.write(bArr, 0, read);
                }
                if (j >= 0 && getDownloadState().getCompletedBytes() != j && Gservices.getBoolean(getContext().getContentResolver(), "music_fail_art_download_on_byte_count_mismatch", true)) {
                    throw new IOException(String.format("Download for %s failed: expected %d bytes, got %d bytes", artUrl, Long.valueOf(j), Long.valueOf(getDownloadState().getCompletedBytes())));
                }
                return 4;
            } finally {
                Closeables.closeQuietly(inputStream);
                MusicRequest.releaseResponse(this.mHttpRequest, execute);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
            }
        }
    }

    private String prepareArtUrl(String remoteLocation, boolean isFifeUrl) {
        Uri parse = Uri.parse(remoteLocation);
        if (isFifeUrl) {
            try {
                if (this.mBucketedRequestSizeFulfilled < 0) {
                    int i = this.mBucketedRequestSizeFulfilled;
                    StringBuilder sb = new StringBuilder(61);
                    sb.append("Invalid state (bucketed size cannot be < 0), got: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
                Uri imageUrlSize = FifeImageUrlUtil.setImageUrlSize(this.mBucketedRequestSizeFulfilled, parse);
                if (LOGV) {
                    String valueOf = String.valueOf(imageUrlSize);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 32);
                    sb2.append("Added size to FIFE url, result: ");
                    sb2.append(valueOf);
                    Log.d("ArtDownloadTask", sb2.toString());
                }
                Uri imageUrlQualityBucket = FifeImageUrlUtil.setImageUrlQualityBucket(1, imageUrlSize);
                if (LOGV) {
                    String valueOf2 = String.valueOf(imageUrlQualityBucket);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 37);
                    sb3.append("Set FIFE url quality bucket, result: ");
                    sb3.append(valueOf2);
                    Log.d("ArtDownloadTask", sb3.toString());
                }
                if (Build.VERSION.SDK_INT < 17) {
                    parse = imageUrlQualityBucket;
                } else {
                    Uri requestWebp = FifeImageUrlUtil.setRequestWebp(imageUrlQualityBucket);
                    if (LOGV) {
                        String valueOf3 = String.valueOf(requestWebp);
                        StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf3).length() + 40);
                        sb4.append("Added request WebP to FIFE url, result: ");
                        sb4.append(valueOf3);
                        Log.d("ArtDownloadTask", sb4.toString());
                    }
                    parse = requestWebp;
                }
            } catch (FifeImageUrlUtil.InvalidUrlException e) {
                Log.wtf("ArtDownloadTask", "FIFE hosted url threw InvalidUrlException", e);
                return remoteLocation;
            }
        }
        String rewriteArtUri = IOUtils.rewriteArtUri(parse.toString());
        if (LOGV && !TextUtils.equals(rewriteArtUri, parse.toString())) {
            String valueOf4 = String.valueOf(parse);
            StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf4).length() + 14 + String.valueOf(rewriteArtUri).length());
            sb5.append("Converted ");
            sb5.append(valueOf4);
            sb5.append(" to ");
            sb5.append(rewriteArtUri);
            Log.d("ArtDownloadTask", sb5.toString());
        }
        return rewriteArtUri;
    }

    /* renamed from: com.google.android.music.download.ArtDownloadTask$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$download$artwork$ArtOwner;

        static {
            int[] iArr = new int[ArtOwner.values().length];
            $SwitchMap$com$google$android$music$download$artwork$ArtOwner = iArr;
            try {
                iArr[ArtOwner.ART_OWNER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    @Override // com.google.android.music.download.BaseDownloadTask
    protected boolean networkChangedDuringDownload(long startTime) {
        ArtOwner owner = getDownloadRequest().getOwner();
        if (AnonymousClass1.$SwitchMap$com$google$android$music$download$artwork$ArtOwner[owner.ordinal()] == 1) {
            return getStreamingEnabledChangedTime() > startTime;
        }
        String valueOf = String.valueOf(owner);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
        sb.append("Unsupported owner type: ");
        sb.append(valueOf);
        Log.wtf("ArtDownloadTask", sb.toString());
        return false;
    }

    @Override // com.google.android.music.download.BaseDownloadTask
    protected boolean canDownload() {
        ArtOwner owner = getDownloadRequest().getOwner();
        if (AnonymousClass1.$SwitchMap$com$google$android$music$download$artwork$ArtOwner[owner.ordinal()] == 1) {
            return isNetworkConnected();
        }
        String valueOf = String.valueOf(owner);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
        sb.append("Unsupported owner type: ");
        sb.append(valueOf);
        Log.wtf("ArtDownloadTask", sb.toString());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.BaseDownloadTask
    public ArtDownloadProgress createDownloadProgress(ArtDownloadRequest request, DownloadState state) {
        return new ArtDownloadProgress(request, state, this.mBucketedRequestSizeFulfilled, this.mSizeToStore);
    }

    private void logArtDownloadHttpRequest(String url) {
        getMusicEventLogger().logArtDownload(url);
    }

    private void logHttpErrorEvent(int httpError) {
        getMusicEventLogger().logArtDownloadHttpError(this.mRewrittenArtUrl, getDownloadRequest().getPriority(), httpError, getConnectivityType(), getConnectivitySubtype());
    }

    private void logIOExceptionEvent() {
        getMusicEventLogger().logArtDownloadIOException(this.mRewrittenArtUrl, getDownloadRequest().getPriority(), getConnectivityType(), getConnectivitySubtype());
    }

    @Override // com.google.android.music.download.BaseDownloadTask
    protected void logDownloadCompletedEvent(int downloadAttempts, int waitTime) {
        getMusicEventLogger().logCompletedArtDownload(this.mRewrittenArtUrl, getDownloadState().getCompletedBytes(), getDownloadState().calculateLatencyMillis(), getDownloadRequest().getPriority(), getConnectivityType(), getConnectivitySubtype(), downloadAttempts, waitTime);
    }
}
