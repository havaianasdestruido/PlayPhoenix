package com.google.android.music.cloudclient;

import android.accounts.Account;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.download.ServerRejectionException;
import com.google.android.music.download.ServiceUnavailableException;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.google.MusicAuthInfo;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.ProtoUtils;
import com.google.common.base.Preconditions;
import com.google.protobuf.MessageLite;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.LinkedList;
import java.util.TreeSet;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* loaded from: classes.dex */
public class MusicRequest {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CLOUD_CLIENT);
    private final Account mAccount;
    private final String mAndroidId;
    private final int mConnectionTimeoutMillis;
    private final Context mContext;
    private final boolean mLogHttp;
    private final MusicAuthInfo mMusicAuthInfo;
    protected final MusicPreferences mMusicPreferences;
    private final TreeSet<String> mPassthroughCookies;
    private final int mSocketTimeoutMillis;

    public static byte[] readAndReleaseShortResponse(HttpRequestBase request, HttpResponse response, int maxSize) throws IOException {
        InputStream content;
        HttpEntity entity = response.getEntity();
        try {
            if (DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP) && !ConfigUtils.logAllServerResponses()) {
                content = logInputStreamContents(entity);
            } else {
                content = entity.getContent();
            }
            return IOUtils.readSmallStream(content, maxSize);
        } finally {
            releaseResponse(request, response);
        }
    }

    public static InputStream logInputStreamContents(HttpEntity entity) throws IOException {
        Preconditions.checkNotNull(entity);
        InputStream content = entity.getContent();
        if (content == null) {
            return content;
        }
        if (entity != null && entity.getContentType() != null && "application/x-protobuf".equals(entity.getContentType().getValue())) {
            return content;
        }
        int i = 16384;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(content, 16384);
        bufferedInputStream.mark(16384);
        byte[] bArr = new byte[16384];
        int i2 = 0;
        while (i > 0) {
            int read = bufferedInputStream.read(bArr, i2, i);
            if (read <= 0) {
                break;
            }
            i -= read;
            i2 += read;
        }
        Log.d(DebugUtils.HTTP_TAG, new String(bArr, 0, i2, "UTF-8"));
        bufferedInputStream.reset();
        return bufferedInputStream;
    }

    public MusicRequest(Context context, MusicPreferences prefs) {
        this(context, prefs, prefs.getSyncAccount(), -1, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MusicRequest(Context context, MusicPreferences prefs, Account account, int connectionTimeoutMillis, int socketTimeoutMillis) {
        String[] split;
        this.mLogHttp = DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP);
        this.mPassthroughCookies = new TreeSet<>();
        this.mMusicPreferences = prefs;
        this.mContext = context;
        this.mAndroidId = String.valueOf(Gservices.getLong(context.getContentResolver(), "android_id", 0L));
        this.mAccount = account;
        this.mMusicAuthInfo = new MusicAuthInfo(context);
        this.mConnectionTimeoutMillis = connectionTimeoutMillis;
        this.mSocketTimeoutMillis = socketTimeoutMillis;
        String string = Gservices.getString(context.getApplicationContext().getContentResolver(), "music_download_passthrough_cookies", "sjsc");
        if (string != null) {
            for (String str : string.split(",")) {
                if (str.length() > 0) {
                    this.mPassthroughCookies.add(str);
                }
            }
        }
    }

    public HttpResponse sendRequest(HttpRequestBase request, MusicHttpClient httpClient) throws InterruptedException, IOException {
        return sendRequest(request, httpClient, MusicAuthInfo.isOAuth2Enabled(this.mContext));
    }

    public HttpResponse sendRequest(HttpRequestBase request, MusicHttpClient httpClient, boolean useOAuth2) throws InterruptedException, IOException {
        HttpResponse httpResponse;
        Thread thread;
        ServerRejectionException.RejectionReason rejectionReason;
        int i;
        String authToken = getAuthToken(useOAuth2);
        Account authAccount = getAuthAccount();
        LinkedList linkedList = new LinkedList();
        Thread currentThread = Thread.currentThread();
        HttpRequestBase httpRequestBase = request;
        prepareAuthorizedRequest(httpRequestBase, authToken, useOAuth2);
        onBeforeExecute(request);
        int i2 = 0;
        boolean z = true;
        while (!currentThread.isInterrupted()) {
            if (LOGV) {
                String valueOf = String.valueOf(httpRequestBase.getURI());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 16);
                sb.append("Requesting URL: ");
                sb.append(valueOf);
                Log.i("MusicStreaming", sb.toString());
            }
            try {
                httpResponse = httpClient.execute(httpRequestBase);
            } catch (Throwable th) {
                th = th;
                httpResponse = null;
            }
            try {
                StatusLine statusLine = httpResponse.getStatusLine();
                if (statusLine == null) {
                    Log.w("MusicStreaming", "Stream-download response status line is null.");
                    throw new IOException("StatusLine is null -- should not happen.");
                }
                int statusCode = statusLine.getStatusCode();
                if (!this.mLogHttp) {
                    thread = currentThread;
                } else {
                    String str = DebugUtils.HTTP_TAG;
                    StringBuilder sb2 = new StringBuilder(27);
                    sb2.append("Response status=");
                    sb2.append(statusCode);
                    Log.d(str, sb2.toString());
                    Header[] allHeaders = httpResponse.getAllHeaders();
                    int length = allHeaders.length;
                    int i3 = 0;
                    while (i3 < length) {
                        Header header = allHeaders[i3];
                        Thread thread2 = currentThread;
                        Header[] headerArr = allHeaders;
                        if (header.getName().compareToIgnoreCase("Set-Cookie") == 0) {
                            i = length;
                        } else {
                            String str2 = DebugUtils.HTTP_TAG;
                            String name = header.getName();
                            i = length;
                            String value = header.getValue();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(name).length() + 19 + String.valueOf(value).length());
                            sb3.append("Response header: ");
                            sb3.append(name);
                            sb3.append(": ");
                            sb3.append(value);
                            Log.d(str2, sb3.toString());
                        }
                        i3++;
                        currentThread = thread2;
                        allHeaders = headerArr;
                        length = i;
                    }
                    thread = currentThread;
                    if (ConfigUtils.logAllServerResponses()) {
                        httpResponse.setEntity(createEntityFromStream(httpResponse, logInputStreamContents(httpResponse.getEntity())));
                    }
                }
                if (statusCode >= 200 && statusCode < 300 && (statusCode == 204 || httpResponse.getEntity() != null)) {
                    return httpResponse;
                }
                releaseResponse(httpRequestBase, httpResponse);
                if (statusCode == 302) {
                    if (i2 >= 10) {
                        throw new IOException("Music request failed due to too many redirects.");
                    }
                    i2++;
                    httpRequestBase = prepareRedirectRequestAndUpdateCookies(httpResponse, linkedList);
                    currentThread = thread;
                } else if (statusCode == 401) {
                    if (LOGV) {
                        Log.v("MusicStreaming", "Received 401 Unauthorized from server.");
                    }
                    if (authAccount != null) {
                        this.mMusicAuthInfo.invalidateAuthToken(authAccount, authToken);
                        if (z && i2 == 0) {
                            String authToken2 = getAuthToken(useOAuth2);
                            updateAuthorization(this.mContext, httpRequestBase, authToken2, useOAuth2);
                            if (LOGV) {
                                Log.v("MusicStreaming", "Will retry with updated token");
                            }
                            currentThread = thread;
                            z = false;
                            authToken = authToken2;
                        }
                    }
                    throw new HttpResponseException(statusCode, "Received 401 Unauthorized from server.");
                } else if (statusCode == 403) {
                    Header lastHeader = httpResponse.getLastHeader("X-Rejected-Reason");
                    if (lastHeader != null) {
                        String value2 = lastHeader.getValue();
                        if (!TextUtils.isEmpty(value2)) {
                            if ("DEVICE_NOT_AUTHORIZED".equalsIgnoreCase(value2)) {
                                rejectionReason = ServerRejectionException.RejectionReason.DEVICE_NOT_AUTHORIZED;
                            } else if ("ANOTHER_STREAM_BEING_PLAYED".equalsIgnoreCase(value2)) {
                                rejectionReason = ServerRejectionException.RejectionReason.ANOTHER_STREAM_BEING_PLAYED;
                            } else if ("STREAM_RATE_LIMIT_REACHED".equalsIgnoreCase(value2)) {
                                rejectionReason = ServerRejectionException.RejectionReason.STREAM_RATE_LIMIT_REACHED;
                            } else if (!"DEVICE_VERSION_BLACKLISTED".equalsIgnoreCase(value2)) {
                                rejectionReason = null;
                            } else {
                                rejectionReason = ServerRejectionException.RejectionReason.DEVICE_VERSION_BLACKLISTED;
                            }
                            if (rejectionReason != null) {
                                throw new ServerRejectionException(rejectionReason);
                            }
                            String valueOf2 = String.valueOf(value2);
                            Log.w("MusicStreaming", valueOf2.length() != 0 ? "Server returned an unknown rejection reason: ".concat(valueOf2) : new String("Server returned an unknown rejection reason: "));
                        }
                    }
                    throw new HttpResponseException(statusCode, "Unable to stream due to 403 error");
                } else if (statusCode == 404) {
                    if (LOGV) {
                        Log.v("MusicStreaming", "Music request failed due to 404 (file not found) error");
                    }
                    throw new HttpResponseException(statusCode, "Music request failed due to 404 (file not found) error");
                } else if (statusCode == 503) {
                    if (httpResponse.getFirstHeader("Retry-After") != null) {
                        try {
                            long parseLong = Long.parseLong(httpResponse.getFirstHeader("Retry-After").getValue());
                            StringBuilder sb4 = new StringBuilder(55);
                            sb4.append("Server said to retry after ");
                            sb4.append(parseLong);
                            sb4.append(" seconds");
                            Log.w("MusicStreaming", sb4.toString());
                            StringBuilder sb5 = new StringBuilder(107);
                            sb5.append("Music request failed due to 503 (Service Unavailable) error.  Unavailable for ");
                            sb5.append(parseLong);
                            sb5.append(" seconds.");
                            throw new ServiceUnavailableException(parseLong, sb5.toString());
                        } catch (NumberFormatException e) {
                            throw new HttpResponseException(statusCode, "Music request failed due to 503 error.");
                        }
                    }
                    Log.w("MusicStreaming", "Received 503 with no Retry-After header");
                    throw new HttpResponseException(statusCode, "Music request failed due to 503 with no Retry-After header.");
                } else {
                    if (LOGV) {
                        StringBuilder sb6 = new StringBuilder(50);
                        sb6.append("Music request failed due to HTTP error ");
                        sb6.append(statusCode);
                        Log.e("MusicStreaming", sb6.toString());
                    }
                    StringBuilder sb7 = new StringBuilder(50);
                    sb7.append("Music request failed due to HTTP error ");
                    sb7.append(statusCode);
                    throw new HttpResponseException(statusCode, sb7.toString());
                }
            } catch (Throwable th2) {
                th = th2;
                releaseResponse(httpRequestBase, httpResponse);
                throw th;
            }
        }
        throw new InterruptedException();
    }

    public static HttpEntity createEntityFromStream(final HttpResponse response, final InputStream is) {
        final HttpEntity entity = response.getEntity();
        return new HttpEntity() { // from class: com.google.android.music.cloudclient.MusicRequest.1
            public boolean isRepeatable() {
                return entity.isRepeatable();
            }

            public boolean isChunked() {
                return entity.isChunked();
            }

            public long getContentLength() {
                return entity.getContentLength();
            }

            public Header getContentType() {
                return entity.getContentType();
            }

            public Header getContentEncoding() {
                return entity.getContentEncoding();
            }

            public InputStream getContent() throws IOException, IllegalStateException {
                return is;
            }

            public void writeTo(OutputStream outputStream) throws IOException {
                entity.writeTo(outputStream);
            }

            public boolean isStreaming() {
                return entity.isStreaming();
            }

            public void consumeContent() throws IOException {
                entity.consumeContent();
            }
        };
    }

    private void prepareRequest(HttpRequestBase request) {
        HttpParams params = request.getParams();
        if (params.getIntParameter("http.connection.timeout", -1) == -1) {
            int i = this.mConnectionTimeoutMillis;
            if (i < 0) {
                i = Gservices.getInt(this.mContext.getContentResolver(), "music_http_connection_timeout_ms", 12000);
            }
            HttpConnectionParams.setConnectionTimeout(params, i);
        }
        if (params.getIntParameter("http.socket.timeout", -1) == -1) {
            int i2 = this.mSocketTimeoutMillis;
            if (i2 < 0) {
                i2 = Gservices.getInt(this.mContext.getContentResolver(), "music_http_socket_timeout_ms", 10000);
            }
            HttpConnectionParams.setSoTimeout(params, i2);
        }
        request.setHeader("X-Device-ID", this.mAndroidId);
        request.setHeader("X-Device-Logging-ID", this.mMusicPreferences.getLoggingId());
    }

    private static void updateAuthorization(Context context, HttpRequestBase request, String authToken, boolean useOAuth2) throws IOException {
        if (TextUtils.isEmpty(authToken)) {
            throw new IOException("No auth token available.");
        }
        request.setHeader("Authorization", MusicAuthInfo.getAuthorizationHeaderValue(authToken, useOAuth2));
    }

    private void prepareAuthorizedRequest(HttpRequestBase request, String authToken, boolean useOAuth2) throws IOException {
        prepareRequest(request);
        updateAuthorization(this.mContext, request, authToken, useOAuth2);
    }

    private void prepareUnauthorizedRequest(HttpRequestBase request) throws IOException {
        prepareRequest(request);
        request.removeHeaders("Authorization");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00af A[LOOP:1: B:34:0x00a9->B:36:0x00af, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.apache.http.client.methods.HttpGet prepareRedirectRequestAndUpdateCookies(org.apache.http.HttpResponse r10, java.util.List<java.lang.String> r11) throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r0 = "Location"
            org.apache.http.Header r0 = r10.getFirstHeader(r0)
            java.lang.String r1 = "MusicStreaming"
            if (r0 == 0) goto Lbc
            java.lang.String r2 = r0.getValue()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto Lbc
            r2 = 3
            boolean r2 = com.google.android.music.log.Log.isLoggable(r1, r2)
            if (r2 == 0) goto L39
            java.lang.String r2 = "Following redirect to "
            java.lang.String r3 = r0.getValue()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            int r4 = r3.length()
            if (r4 == 0) goto L30
            java.lang.String r2 = r2.concat(r3)
            goto L36
        L30:
            java.lang.String r3 = new java.lang.String
            r3.<init>(r2)
            r2 = r3
        L36:
            com.google.android.music.log.Log.d(r1, r2)
        L39:
            java.lang.String r0 = r0.getValue()
            org.apache.http.client.methods.HttpGet r2 = new org.apache.http.client.methods.HttpGet
            r2.<init>(r0)
            r9.prepareUnauthorizedRequest(r2)
            java.lang.String r0 = "Set-Cookie"
            org.apache.http.Header[] r10 = r10.getHeaders(r0)
            int r0 = r10.length
            r3 = 0
            r4 = 0
        L4e:
            if (r4 >= r0) goto La5
            r5 = r10[r4]
            java.lang.String r5 = r5.getValue()
            if (r5 == 0) goto La2
            int r6 = r5.length()
            if (r6 != 0) goto L5f
            goto La2
        L5f:
            r6 = 61
            int r6 = r5.indexOf(r6)
            r7 = 59
            int r7 = r5.indexOf(r7)
            r8 = -1
            if (r6 == r8) goto L87
            if (r7 != r8) goto L71
            goto L87
        L71:
            java.lang.String r6 = r5.substring(r3, r6)
            java.util.TreeSet<java.lang.String> r8 = r9.mPassthroughCookies
            boolean r6 = r8.contains(r6)
            if (r6 == 0) goto La2
            int r7 = r7 + 1
            java.lang.String r5 = r5.substring(r3, r7)
            r11.add(r5)
            goto La2
        L87:
            java.lang.String r10 = "Invalid cookie format: "
            java.lang.String r0 = java.lang.String.valueOf(r5)
            int r3 = r0.length()
            if (r3 == 0) goto L98
            java.lang.String r10 = r10.concat(r0)
            goto L9e
        L98:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r10)
            r10 = r0
        L9e:
            com.google.android.music.log.Log.w(r1, r10)
            goto La5
        La2:
            int r4 = r4 + 1
            goto L4e
        La5:
            java.util.Iterator r10 = r11.iterator()
        La9:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto Lbb
            java.lang.Object r11 = r10.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r0 = "Cookie"
            r2.addHeader(r0, r11)
            goto La9
        Lbb:
            return r2
        Lbc:
            java.lang.String r10 = "Redirect requested but no Location specified."
            com.google.android.music.log.Log.e(r1, r10)
            java.io.IOException r11 = new java.io.IOException
            r11.<init>(r10)
            goto Lc8
        Lc7:
            throw r11
        Lc8:
            goto Lc7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.cloudclient.MusicRequest.prepareRedirectRequestAndUpdateCookies(org.apache.http.HttpResponse, java.util.List):org.apache.http.client.methods.HttpGet");
    }

    public static void releaseResponse(HttpUriRequest request, HttpResponse response) {
        if (response != null) {
            HttpEntity entity = response.getEntity();
            if (entity != null) {
                try {
                    entity.consumeContent();
                } catch (IOException e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.w("MusicStreaming", valueOf.length() != 0 ? "Error consuming entity. ".concat(valueOf) : new String("Error consuming entity. "));
                }
            }
        } else if (request != null) {
            request.abort();
        }
    }

    private final Account getAuthAccount() {
        return this.mAccount;
    }

    protected String getAuthToken(boolean useOAuth2) throws InterruptedException, HttpResponseException, IOException {
        try {
            return this.mMusicAuthInfo.getAuthToken(getAuthAccount(), useOAuth2);
        } catch (AuthenticatorException e) {
            if (e.getCause() instanceof OperationCanceledException) {
                Log.w("MusicStreaming", "Getting auth token canceled");
                InterruptedException interruptedException = new InterruptedException();
                interruptedException.initCause(e);
                throw interruptedException;
            }
            Log.w("MusicStreaming", "Failed to get auth token", e);
            String valueOf = String.valueOf(e.getMessage());
            throw new HttpResponseException(401, valueOf.length() != 0 ? "Unable to obtain auth token for music streaming: ".concat(valueOf) : new String("Unable to obtain auth token for music streaming: "));
        }
    }

    protected void onBeforeExecute(HttpRequestBase request) {
    }

    public static void maybeLogProtoResponse(MessageLite messageLite) {
        if (!DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP) || !ConfigUtils.logAllServerResponses()) {
            return;
        }
        if (messageLite == null) {
            Log.d(DebugUtils.HTTP_TAG, "Empty response body");
            return;
        }
        Log.d(DebugUtils.HTTP_TAG, "Non-empty response body");
        ProtoUtils.log(DebugUtils.MusicTag.HTTP, messageLite);
    }

    public static void maybeLogProtoRequest(MessageLite messageLite) {
        if (!DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP)) {
            return;
        }
        if (messageLite == null) {
            Log.d(DebugUtils.HTTP_TAG, "Empty request body");
            return;
        }
        Log.d(DebugUtils.HTTP_TAG, "Non-empty request body");
        ProtoUtils.log(DebugUtils.MusicTag.HTTP, messageLite);
    }
}
