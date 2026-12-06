package com.google.android.music.download;

import android.accounts.Account;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.cloudclient.MusicDroidGuardClient;
import com.google.android.music.cloudclient.MusicRequest;
import com.google.android.music.cloudclient.WoodstockStreamResponseJson;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.io.ThrottledInputStream;
import com.google.android.music.log.Log;
import com.google.android.music.mix.WoodstockManager;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sharedpreview.PreviewResponse;
import com.google.android.music.store.Store;
import com.google.android.music.sync.common.ProviderException;
import com.google.android.music.sync.google.MusicAuthInfo;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.DeviceType;
import java.io.IOException;
import java.io.InputStream;
import java.util.TreeSet;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.methods.HttpRequestBase;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MplayHandler {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private Account mAccount;
    private final String mAndroidId;
    private volatile String mContentType;
    private final Context mContext;
    private final DownloadLatencyLogger mDownloadLatencyLogger;
    private final TrackDownloadRequest mDownloadRequest;
    private final DownloadState mDownloadState;
    private final MusicEventLogger mEventLogger;
    private long mFirstByteLatencyMillis;
    private final MusicHttpClient mHttpClient;
    private InputStream mInputStream;
    private final boolean mIsSmartphone;
    private final MusicAuthInfo mMusicAuthInfo;
    private MusicDroidGuardClient mMusicDroidGuardClient;
    private final MusicPreferences mMusicPreferences;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private TreeSet<String> mPassthroughCookies;
    private volatile HttpRequestBase mRequest;
    private volatile HttpResponse mResponse;
    private final UnGzipper mUnGzipper;
    private final WoodstockManager mWoodstockManager;
    private final boolean mLogHttp = DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP);
    private boolean mDownloadSucceeded = false;
    private long mHttpContentLength = -1;
    private long mPartialLength = -1;
    private int[] mPacketLatencyCounts = new int[16];
    private boolean mIsWoodstockManagerAcquired = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface UnGzipper {
        InputStream getUngzippedContent(HttpEntity entity) throws IOException;
    }

    public MplayHandler(Context context, MusicPreferences preferences, MusicHttpClient httpClient, NetworkConnectivityMonitor networkConnectivityMonitor, TrackDownloadRequest downloadRequest, DownloadState downloadState, WoodstockManager woodstockManager, MusicAuthInfo musicAuthInfo, UnGzipper unGzipper) {
        String[] split;
        this.mContext = context;
        this.mEventLogger = Factory.getMusicEventLogger(context);
        this.mMusicPreferences = preferences;
        this.mHttpClient = httpClient;
        this.mMusicDroidGuardClient = Factory.getMusicDroidGuardClient(context);
        this.mDownloadRequest = downloadRequest;
        this.mDownloadState = downloadState;
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        if (downloadRequest.getId().isWoodstockDomain() && woodstockManager == null) {
            throw new IllegalArgumentException("Missing Woodstock session");
        }
        this.mDownloadLatencyLogger = new DownloadLatencyLogger(context, this.mDownloadRequest.getPriority() == TrackDownloadRequest.PRIORITY_STREAM, this.mEventLogger, Factory.getClock());
        this.mWoodstockManager = woodstockManager;
        this.mAndroidId = getCustomizedDeviceId(context, String.valueOf(Gservices.getLong(context.getContentResolver(), "android_id", 0L)));
        this.mIsSmartphone = DeviceType.isSmartphone(context);
        this.mAccount = this.mMusicPreferences.getStreamingAccount();
        setSyncAccount();
        this.mMusicAuthInfo = musicAuthInfo;
        String string = Gservices.getString(context.getApplicationContext().getContentResolver(), "music_download_passthrough_cookies", "sjsc");
        this.mPassthroughCookies = new TreeSet<>();
        if (string != null) {
            for (String str : string.split(",")) {
                if (str.length() > 0) {
                    this.mPassthroughCookies.add(str);
                }
            }
        }
        this.mUnGzipper = unGzipper;
    }

    private static String getCustomizedDeviceId(Context context, String baseAndroidId) {
        return baseAndroidId;
    }

    public boolean downloadSucceeded() {
        return this.mDownloadSucceeded;
    }

    public void setSyncAccount() {
        if (!this.mDownloadRequest.getId().isDefaultDomain()) {
            return;
        }
        try {
            this.mAccount = Store.getInstance(this.mContext).getAccountByHash(this.mDownloadRequest.getSourceAccount());
        } catch (ProviderException e) {
            int sourceAccount = this.mDownloadRequest.getSourceAccount();
            StringBuilder sb = new StringBuilder(53);
            sb.append("Could not find account for sourceAccount: ");
            sb.append(sourceAccount);
            Log.e("MplayHandler", sb.toString(), e);
        }
    }

    public void releaseConnection() {
        MusicRequest.releaseResponse(this.mRequest, this.mResponse);
    }

    public void prepareInputStream() throws IOException, InterruptedException, QualityTooLowException {
        InputStream wrapInThrottledStreamIfNeed = wrapInThrottledStreamIfNeed(getDownloadStreamWrapper());
        this.mInputStream = wrapInThrottledStreamIfNeed;
        if (wrapInThrottledStreamIfNeed != null && this.mDownloadState.isCpOn()) {
            this.mMusicPreferences.updateNautilusTimestamp();
        }
    }

    private InputStream wrapInThrottledStreamIfNeed(InputStream originalStream) {
        ContentResolver contentResolver = this.mContext.getApplicationContext().getContentResolver();
        if (Gservices.getBoolean(contentResolver, "music_throttle_download", false)) {
            int i = 2048;
            int i2 = Gservices.getInt(contentResolver, "music_throttle_download_kbps", 2048);
            if (i2 >= 512) {
                i = i2;
            } else {
                StringBuilder sb = new StringBuilder(59);
                sb.append("Throttle speed is too low: ");
                sb.append(i2);
                sb.append(". Using default: ");
                sb.append(2048);
                Log.wtf("MplayHandler", sb.toString());
            }
            int i3 = Gservices.getInt(contentResolver, "music_throttle_initial_kb", 320);
            if (i3 < 0 || i3 > 10240) {
                StringBuilder sb2 = new StringBuilder(66);
                sb2.append("Throttle initial chunk is invalid: ");
                sb2.append(i3);
                sb2.append(". Using default: ");
                sb2.append(320);
                Log.wtf("MplayHandler", sb2.toString());
                i3 = 320;
            }
            StringBuilder sb3 = new StringBuilder(69);
            sb3.append("Throttling download at ");
            sb3.append(i);
            sb3.append("kbps. Initial chunk: ");
            sb3.append(i3);
            sb3.append("KB.");
            Log.i("MplayHandler", sb3.toString());
            return new ThrottledInputStream(originalStream, i, i3 * 1024);
        }
        return originalStream;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
        if (com.google.android.music.download.MplayHandler.LOGV == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
        r0 = java.lang.String.valueOf(r21.mDownloadRequest);
        r6 = new java.lang.StringBuilder(java.lang.String.valueOf(r0).length() + 17);
        r6.append("downloadTo: done ");
        r6.append(r0);
        com.google.android.music.log.Log.f("MplayHandler", r6.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
        com.google.common.io.Closeables.close(r21.mInputStream, false);
        r21.mInputStream = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d1, code lost:
        if (r21.mLogHttp == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d3, code lost:
        r0 = com.google.android.music.utils.DebugUtils.HTTP_TAG;
        r5 = java.lang.String.valueOf(r21.mDownloadRequest);
        r6 = java.lang.String.valueOf(r21.mDownloadState);
        r8 = new java.lang.StringBuilder((java.lang.String.valueOf(r5).length() + 26) + java.lang.String.valueOf(r6).length());
        r8.append("Download finished: ");
        r8.append(r5);
        r8.append(" state=");
        r8.append(r6);
        com.google.android.music.log.Log.d(r0, r8.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x010c, code lost:
        r21.mDownloadSucceeded = true;
        r2 = r21.mHttpContentLength;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0113, code lost:
        if (r2 == (-1)) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0127, code lost:
        if (r10 != (r2 + com.google.android.music.download.InitSegmentInjectingInputStream.injectedHeaderSize(r21.mRequest.getURI().toString()))) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0129, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x012b, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x012c, code lost:
        r21.mDownloadSucceeded = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0130, code lost:
        if (r21.mDownloadSucceeded == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0132, code lost:
        com.google.android.music.log.Log.i("MplayHandler", java.lang.String.format("Successfully completed download, mHttpContentLength=%s", java.lang.Long.valueOf(r21.mHttpContentLength)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0148, code lost:
        com.google.android.music.log.Log.w("MplayHandler", java.lang.String.format("Failed to download complete content: mHttpContentLength=%s totalRead=%s", java.lang.Long.valueOf(r21.mHttpContentLength), java.lang.Long.valueOf(r10)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0166, code lost:
        if (com.google.android.music.download.MplayHandler.LOGV == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0168, code lost:
        com.google.android.music.log.Log.f("MplayHandler", "Download finished gracefully");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x016d, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x016e, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x016f, code lost:
        r15 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0171, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0172, code lost:
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:?, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017c A[Catch: all -> 0x019b, TryCatch #4 {all -> 0x019b, blocks: (B:62:0x0178, B:64:0x017c, B:66:0x018c, B:68:0x0197, B:67:0x0191, B:69:0x019a), top: B:82:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void downloadTo(java.io.OutputStream r22) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.download.MplayHandler.downloadTo(java.io.OutputStream):void");
    }

    private int getDownloadChunkSize() {
        int i = Gservices.getInt(this.mContext.getContentResolver(), "music_chunk_size_bytes", 1024);
        if (i < 100 || i > 3145728) {
            StringBuilder sb = new StringBuilder(61);
            sb.append("Invalid download chunk size: ");
            sb.append(i);
            sb.append(". Using default: ");
            sb.append(1024);
            Log.wtf("MplayHandler", sb.toString());
            return 1024;
        }
        return i;
    }

    private void notifySharedPreviewMetadataUpdate(PreviewResponse previewResponse) {
        Intent intent = new Intent("com.android.music.sharedpreviewmetadataupdate");
        intent.putExtra("sharedurl", this.mDownloadRequest.getDomainParam());
        intent.putExtra("duration", previewResponse.mPreviewDurationMillis);
        intent.putExtra("playtype", PreviewResponse.convertPreviewType(previewResponse.mPlayType));
        this.mContext.sendBroadcast(intent);
    }

    protected InputStream getDownloadStreamWrapper() throws IOException, InterruptedException, QualityTooLowException {
        boolean isWoodstockDomain = this.mDownloadRequest.getId().isWoodstockDomain();
        if (isWoodstockDomain) {
            acquireWoodstockLock();
        }
        String str = null;
        if (isWoodstockDomain) {
            try {
                if (this.mWoodstockManager.hasBeenSkipped(this.mDownloadRequest.getRemoteId())) {
                    throw new InterruptedException();
                }
                this.mWoodstockManager.flushSkipEvents(this.mAccount);
                str = this.mWoodstockManager.getSessionToken();
                if (TextUtils.isEmpty(str)) {
                    Log.e("MplayHandler", "Failed to get session token");
                    this.mWoodstockManager.refresh(false, false, "empty session token");
                    throw new WoodstockMissingSessionTokenException();
                }
            } finally {
                if (isWoodstockDomain) {
                    releaseWoodstockLock();
                }
            }
        }
        return getDownloadStream(str);
    }

    private void acquireWoodstockLock() {
        WoodstockManager woodstockManager = this.mWoodstockManager;
        String valueOf = String.valueOf(this.mDownloadRequest);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 7);
        sb.append("wplay: ");
        sb.append(valueOf);
        woodstockManager.acquireLock(sb.toString());
        this.mIsWoodstockManagerAcquired = true;
    }

    private void releaseWoodstockLock() {
        if (this.mIsWoodstockManagerAcquired) {
            WoodstockManager woodstockManager = this.mWoodstockManager;
            String valueOf = String.valueOf(this.mDownloadRequest);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 7);
            sb.append("wplay: ");
            sb.append(valueOf);
            woodstockManager.releaseLock(sb.toString());
            this.mIsWoodstockManagerAcquired = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:298:0x0754, code lost:
        throw new org.apache.http.client.HttpResponseException(r5, "Received 401 Unauthorized from server.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x094c, code lost:
        if (r13 < 10) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0955, code lost:
        throw new java.io.IOException("Unable to download stream due to too many redirects.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x095e, code lost:
        throw new java.io.IOException("Unable to retrieve stream");
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x092f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.io.InputStream getDownloadStream(java.lang.String r31) throws java.io.IOException, java.lang.InterruptedException, com.google.android.music.download.QualityTooLowException {
        /*
            Method dump skipped, instructions count: 2400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.download.MplayHandler.getDownloadStream(java.lang.String):java.io.InputStream");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.download.MplayHandler$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$download$TrackOwner;

        static {
            int[] iArr = new int[TrackOwner.values().length];
            $SwitchMap$com$google$android$music$download$TrackOwner = iArr;
            try {
                iArr[TrackOwner.MUSIC_PLAYBACK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$download$TrackOwner[TrackOwner.KEEPON.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$download$TrackOwner[TrackOwner.AUTOCACHE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    private void setStreamQuality() {
        String firstHeaderValue = getFirstHeaderValue("X-Stream-Quality");
        int i = 0;
        if (firstHeaderValue != null) {
            if (PublicContentProviderConstants.Preferences.QUALITY_HIGH.equalsIgnoreCase(firstHeaderValue)) {
                i = 3;
            } else if (PublicContentProviderConstants.Preferences.QUALITY_MEDIUM.equalsIgnoreCase(firstHeaderValue)) {
                i = 2;
            } else if ("low".equalsIgnoreCase(firstHeaderValue)) {
                i = 1;
            } else {
                String valueOf = String.valueOf(firstHeaderValue);
                Log.w("MplayHandler", valueOf.length() != 0 ? "Server sent unrecognized stream quality value: ".concat(valueOf) : new String("Server sent unrecognized stream quality value: "));
            }
        }
        this.mDownloadState.setStreamQuality(i);
    }

    private void setStreamFidelity() {
        String firstHeaderValue = getFirstHeaderValue("X-Stream-Fidelity");
        if (firstHeaderValue == null) {
            this.mDownloadState.setStreamFidelity(0);
        } else if ("None more high".compareToIgnoreCase(firstHeaderValue) == 0) {
            this.mDownloadState.setStreamFidelity(1);
        } else {
            String valueOf = String.valueOf(firstHeaderValue);
            Log.w("MplayHandler", valueOf.length() != 0 ? "Server sent unrecognized stream fidelity value: ".concat(valueOf) : new String("Server sent unrecognized stream fidelity value: "));
            this.mDownloadState.setStreamFidelity(0);
        }
    }

    private String getFirstHeaderValue(String headerName) {
        Header[] headers = this.mResponse.getHeaders(headerName);
        if (headers == null || headers.length <= 0) {
            return null;
        }
        return headers[0].getValue();
    }

    private boolean isKeepOnRequest() {
        return this.mDownloadRequest.getOwner() == TrackOwner.KEEPON;
    }

    private static String getOptParamFromStreamingQuality(int streamQuality) {
        if (streamQuality != 0) {
            if (streamQuality != 1) {
                if (streamQuality == 2 || streamQuality == 3) {
                    return PublicContentProviderConstants.Preferences.QUALITY_HIGH;
                }
                StringBuilder sb = new StringBuilder(38);
                sb.append("No matching stream quality=");
                sb.append(streamQuality);
                Log.wtf("MplayHandler", sb.toString());
                return PublicContentProviderConstants.Preferences.QUALITY_MEDIUM;
            }
            return PublicContentProviderConstants.Preferences.QUALITY_MEDIUM;
        }
        return "low";
    }

    private static String getOptParamFromDownloadQuality(int downloadQuality) {
        if (downloadQuality != 0) {
            if (downloadQuality != 1) {
                if (downloadQuality != 2) {
                    StringBuilder sb = new StringBuilder(40);
                    sb.append("No matching download quality=");
                    sb.append(downloadQuality);
                    Log.wtf("MplayHandler", sb.toString());
                    return PublicContentProviderConstants.Preferences.QUALITY_HIGH;
                }
                return PublicContentProviderConstants.Preferences.QUALITY_HIGH;
            }
            return PublicContentProviderConstants.Preferences.QUALITY_MEDIUM;
        }
        return "low";
    }

    private String getAuthToken(Account account) throws InterruptedException, HttpResponseException, IOException {
        try {
            return this.mMusicAuthInfo.getAuthToken(account);
        } catch (AuthenticatorException e) {
            if (e.getCause() instanceof OperationCanceledException) {
                Log.w("MplayHandler", "Getting auth token canceled");
                InterruptedException interruptedException = new InterruptedException();
                interruptedException.initCause(e);
                throw interruptedException;
            }
            Log.w("MplayHandler", "Failed to get auth token", e);
            String valueOf = String.valueOf(e.getMessage());
            throw new HttpResponseException(401, valueOf.length() != 0 ? "Unable to obtain auth token for music streaming: ".concat(valueOf) : new String("Unable to obtain auth token for music streaming: "));
        }
    }

    public void cancel() {
        if (this.mRequest != null) {
            this.mRequest.abort();
        }
    }

    private WoodstockStreamResponseJson parseWoodstockResponse(HttpResponse httpResponse) throws IOException {
        return (WoodstockStreamResponseJson) LegacyJsonUtils.parseFromJsonInputStream(WoodstockStreamResponseJson.class, httpResponse.getEntity().getContent());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getFinalStreamingUrl() {
        if (this.mRequest != null) {
            return this.mRequest.getURI().toString();
        }
        return null;
    }

    private void logFirstBufferReceivedEvent() {
        this.mFirstByteLatencyMillis = this.mDownloadState.calculateLatencyMillis();
        this.mEventLogger.logTrackDownloadFirstBufferReceived(this.mDownloadRequest.getId(), this.mDownloadRequest.getRemoteId(), this.mDownloadRequest.getOwner(), this.mRequest.getURI().toString(), this.mDownloadRequest.getPriority(), this.mDownloadRequest.getSeekMillis(), this.mFirstByteLatencyMillis, this.mNetworkConnectivityMonitor.getConnectivityType(), this.mNetworkConnectivityMonitor.getConnectivitySubtype());
    }

    private void logHttpResponse(int responseCode) {
        this.mEventLogger.logTrackDownloadHttpResponse(this.mDownloadRequest.getRemoteId(), responseCode);
    }

    private void logFinalStreamingUrl(String initialUrl, String url, String rangeHeaderValue) {
        this.mEventLogger.logTrackDownloadFinalStreamingUrl(this.mDownloadRequest.getRemoteId(), initialUrl, url, rangeHeaderValue);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstByteLatencyMillis() {
        return this.mFirstByteLatencyMillis;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getFinalRequestUrl() {
        if (this.mRequest != null) {
            return this.mRequest.getURI().toString();
        }
        return "";
    }

    static void addPacketLatencyToArray(long latency, int[] latencyCountsArray) {
        if (latency < 0) {
            Log.w("MplayHandler", "Measured latency is less than 0.");
        } else if (latency >= 32768) {
            latencyCountsArray[15] = latencyCountsArray[15] + 1;
        } else {
            int numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros((int) latency);
            if (numberOfLeadingZeros == -1) {
                numberOfLeadingZeros = 0;
            }
            latencyCountsArray[numberOfLeadingZeros] = latencyCountsArray[numberOfLeadingZeros] + 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] getPacketLatencyCounts() {
        return this.mPacketLatencyCounts;
    }
}
