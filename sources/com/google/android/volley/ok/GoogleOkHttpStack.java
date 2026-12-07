package com.google.android.volley.ok;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.toolbox.HttpStack;
import com.google.android.gsf.Gservices;
import com.google.android.volley.ok.StatRecorderFactory;
import com.google.android.volley.ok.interceptors.CurlLoggingInterceptor;
import com.squareup.okhttp.Call;
import com.squareup.okhttp.CipherSuite;
import com.squareup.okhttp.ConnectionSpec;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.RequestBody;
import com.squareup.okhttp.Response;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolVersion;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;
import org.apache.http.params.HttpConnectionParams;

/* loaded from: classes2.dex */
public class GoogleOkHttpStack implements HttpStack {
    private StatRecorderFactory mNetworkStatCollector;
    private ClientPool mPool;
    private boolean mShouldCollectStats;
    private UrlRewriter mUrlRewriter;
    private static final CipherSuite[] SUPPORTED_CIPHER_SUITES = {CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_ECDHE_ECDSA_WITH_RC4_128_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_RC4_128_SHA, CipherSuite.TLS_DHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_DHE_DSS_WITH_AES_128_CBC_SHA, CipherSuite.TLS_DHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_RC4_128_SHA};
    private static final ProtocolVersion PROTOCOL_HTTP_1_0 = new ProtocolVersion("HTTP", 1, 0);
    private static final ProtocolVersion PROTOCOL_HTTP_1_1 = new ProtocolVersion("HTTP", 1, 1);
    private static final ProtocolVersion PROTOCOL_HTTP_2 = new ProtocolVersion("HTTP", 2, 0);
    private static final ProtocolVersion PROTOCOL_SPDY_3_1 = new ProtocolVersion("SPD", 3, 1);
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    protected GoogleOkHttpStack() {
    }

    public GoogleOkHttpStack(Context context, OkHttpClient clientPrototype, UrlRewriter rewriter, int clientPoolSize, StatRecorderFactory statRecorderFactory, boolean enableSensitiveLogging, int logPriority, String logTag) {
        this(clientPrototype, rewriter, clientPoolSize, statRecorderFactory, Gservices.getBoolean(context.getContentResolver(), "http_stats", false), enableSensitiveLogging, logPriority, logTag);
    }

    private GoogleOkHttpStack(OkHttpClient clientPrototype, UrlRewriter rewriter, int clientPoolSize, StatRecorderFactory statRecorderFactory, boolean enableStatsCollecting, boolean enableSensitiveLogging, int logPriority, String logTag) {
        this.mShouldCollectStats = enableStatsCollecting;
        this.mUrlRewriter = rewriter;
        if (enableStatsCollecting && statRecorderFactory == null) {
            statRecorderFactory = new BasicRecorderFactory();
        }
        this.mNetworkStatCollector = statRecorderFactory;
        if (enableSensitiveLogging) {
            clientPrototype.networkInterceptors().add(new CurlLoggingInterceptor(logPriority, logTag));
        }
        setConnectionSpecs(clientPrototype);
        this.mPool = new ClientPool(clientPrototype, clientPoolSize);
    }

    private void setConnectionSpecs(OkHttpClient clientPrototype) {
        clientPrototype.setConnectionSpecs(Arrays.asList(new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).cipherSuites(SUPPORTED_CIPHER_SUITES).build(), ConnectionSpec.CLEARTEXT));
    }

    @Override // com.android.volley.toolbox.HttpStack
    public HttpResponse performRequest(Request<?> request, Map<String, String> additionalHeaders) throws IOException, AuthFailureError {
        OkHttpClient client = this.mPool.getClient(request.getTimeoutMs(), 5000);
        Map<String, String> headers = request.getHeaders();
        return executeCall(client.newCall(buildRequest(request, headers, additionalHeaders)), headers.get("User-Agent"));
    }

    public HttpResponse execute(HttpUriRequest httpUriRequest, String userAgent) throws IOException {
        return executeCall(this.mPool.getClient(HttpConnectionParams.getSoTimeout(httpUriRequest.getParams()), HttpConnectionParams.getConnectionTimeout(httpUriRequest.getParams())).newCall(buildRequest(httpUriRequest, userAgent)), userAgent);
    }

    private HttpResponse executeCall(Call call, String userAgent) throws IOException {
        StatRecorderFactory.StatRecorder statRecorder;
        if (!this.mShouldCollectStats) {
            statRecorder = null;
        } else {
            statRecorder = this.mNetworkStatCollector.createStatRecorder();
        }
        try {
            Response execute = call.execute();
            HttpEntity entityFromResponse = entityFromResponse(execute);
            int code = execute.code();
            if (this.mShouldCollectStats) {
                entityFromResponse = statRecorder.recordStats(userAgent, code, entityFromResponse);
            }
            BasicHttpResponse basicHttpResponse = new BasicHttpResponse(new BasicStatusLine(translateProtocol(execute.protocol()), code, execute.message()));
            basicHttpResponse.setEntity(entityFromResponse);
            Headers headers = execute.headers();
            int size = headers.size();
            for (int i = 0; i < size; i++) {
                basicHttpResponse.addHeader(headers.name(i), headers.value(i));
            }
            return basicHttpResponse;
        } catch (InterruptedIOException e) {
            throw convertToSocketTimeoutIfNecessary(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterruptedIOException convertToSocketTimeoutIfNecessary(InterruptedIOException e) {
        if ("timeout".equals(e.getMessage())) {
            return new SocketTimeoutException();
        }
        return e;
    }

    private com.squareup.okhttp.Request buildRequest(Request<?> request, Map<String, String> originalHeaders, Map<String, String> additionalHeaders) throws IOException, AuthFailureError {
        ArrayList arrayList = new ArrayList();
        int method = request.getMethod();
        byte[] body = request.getBody();
        String translateHttpMethod = translateHttpMethod(method, body);
        RequestBody requestBody = getRequestBody(method, request.getBodyContentType(), body);
        for (Map.Entry<String, String> entry : originalHeaders.entrySet()) {
            arrayList.add(new Pair<>(entry.getKey(), entry.getValue()));
        }
        if (additionalHeaders != null) {
            for (Map.Entry<String, String> entry2 : additionalHeaders.entrySet()) {
                arrayList.add(new Pair<>(entry2.getKey(), entry2.getValue()));
            }
        }
        return buildRequest(request.getUrl(), translateHttpMethod, requestBody, arrayList);
    }

    private com.squareup.okhttp.Request buildRequest(HttpUriRequest httpUriRequest, String userAgent) throws IOException {
        RequestBody requestBody;
        Header[] allHeaders;
        ArrayList arrayList = new ArrayList();
        String method = httpUriRequest.getMethod();
        if (!(httpUriRequest instanceof HttpEntityEnclosingRequestBase)) {
            requestBody = null;
        } else {
            HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase = (HttpEntityEnclosingRequestBase) httpUriRequest;
            requestBody = getRequestBodyFromHttpEntityEnclosingRequestBase(httpEntityEnclosingRequestBase);
            Header contentEncoding = httpEntityEnclosingRequestBase.getEntity().getContentEncoding();
            if (contentEncoding != null) {
                arrayList.add(new Pair<>(contentEncoding.getName(), contentEncoding.getValue()));
            }
        }
        for (Header header : httpUriRequest.getAllHeaders()) {
            arrayList.add(new Pair<>(header.getName(), header.getValue()));
        }
        if (!TextUtils.isEmpty(userAgent)) {
            arrayList.add(new Pair<>("User-Agent", userAgent));
        }
        return buildRequest(httpUriRequest.getURI().toString(), method, requestBody, arrayList);
    }

    private com.squareup.okhttp.Request buildRequest(String url, String httpMethod, RequestBody requestBody, List<Pair<String, String>> headers) throws IOException {
        UrlRewriter urlRewriter = this.mUrlRewriter;
        if (urlRewriter != null) {
            url = urlRewriter.rewriteUrl(url);
        }
        com.squareup.okhttp.Request.Builder method = new com.squareup.okhttp.Request.Builder().url(url).method(httpMethod, requestBody);
        for (Pair<String, String> pair : headers) {
            method.addHeader((String) pair.first, (String) pair.second);
        }
        return method.build();
    }

    private RequestBody getRequestBodyFromHttpEntityEnclosingRequestBase(HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase) throws IOException {
        HttpEntity entity = httpEntityEnclosingRequestBase.getEntity();
        if (entity == null) {
            throw new IllegalArgumentException("HttpEntity was not set for entity enclosing request.");
        }
        if (entity.isStreaming()) {
            throw new IllegalArgumentException("Streaming HttpEntity objects are not supported.");
        }
        if (entity.getContentLength() > 2147483647L) {
            long contentLength = entity.getContentLength();
            StringBuilder sb = new StringBuilder(59);
            sb.append("HttpEntity content length is too long: ");
            sb.append(contentLength);
            throw new IllegalArgumentException(sb.toString());
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) entity.getContentLength());
        entity.writeTo(byteArrayOutputStream);
        Header contentType = entity.getContentType();
        if (contentType == null) {
            contentType = httpEntityEnclosingRequestBase.getFirstHeader("Content-Type");
        }
        if (contentType == null) {
            throw new IllegalArgumentException("No content-type!");
        }
        return RequestBody.create(MediaType.parse(contentType.getValue()), byteArrayOutputStream.toByteArray());
    }

    private HttpEntity entityFromResponse(Response response) throws IOException {
        BasicHttpEntity basicHttpEntity = new BasicHttpEntity();
        basicHttpEntity.setContent(new WrappedInputStream(response.body().byteStream()));
        basicHttpEntity.setContentLength(response.body().contentLength());
        basicHttpEntity.setContentEncoding(response.header("Content-Encoding"));
        MediaType contentType = response.body().contentType();
        if (contentType != null) {
            basicHttpEntity.setContentType(contentType.toString());
        }
        return basicHttpEntity;
    }

    private static String translateHttpMethod(int method, byte[] body) {
        switch (method) {
            case -1:
                return body == null ? "GET" : "POST";
            case 0:
                return "GET";
            case 1:
                return "POST";
            case 2:
                return "PUT";
            case 3:
                return "DELETE";
            case 4:
                return "HEAD";
            case 5:
                return "OPTIONS";
            case 6:
                return "TRACE";
            case 7:
                return "PATCH";
            default:
                StringBuilder sb = new StringBuilder(38);
                sb.append("Unknown HTTP Method value: ");
                sb.append(method);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    private static RequestBody getRequestBody(int method, String contentType, byte[] body) {
        if (method == -1) {
            if (body == null) {
                return null;
            }
            return RequestBody.create(MediaType.parse(contentType), body);
        } else if (method == 7 || method == 1 || method == 2) {
            if (body == null) {
                return RequestBody.create(null, EMPTY_BYTE_ARRAY);
            }
            return RequestBody.create(MediaType.parse(contentType), body);
        } else {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.volley.ok.GoogleOkHttpStack$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$squareup$okhttp$Protocol;

        static {
            int[] iArr = new int[Protocol.values().length];
            $SwitchMap$com$squareup$okhttp$Protocol = iArr;
            try {
                iArr[Protocol.HTTP_1_0.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$squareup$okhttp$Protocol[Protocol.HTTP_1_1.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$squareup$okhttp$Protocol[Protocol.HTTP_2.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$squareup$okhttp$Protocol[Protocol.SPDY_3.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    private static ProtocolVersion translateProtocol(Protocol protocol) {
        int i = AnonymousClass1.$SwitchMap$com$squareup$okhttp$Protocol[protocol.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return PROTOCOL_SPDY_3_1;
                    }
                    throw new IllegalArgumentException(String.format("Unknown protocol: %s", protocol));
                }
                return PROTOCOL_HTTP_2;
            }
            return PROTOCOL_HTTP_1_1;
        }
        return PROTOCOL_HTTP_1_0;
    }

    /* loaded from: classes2.dex */
    private static class ClientPool {
        private int mMaxPoolSize;
        private Map<Pair<Integer, Integer>, CachedClient> mPool;
        private final OkHttpClient mPrototype;

        ClientPool(OkHttpClient prototype, int maxPoolSize) {
            if (maxPoolSize < 1) {
                throw new IllegalArgumentException("maxPoolSize must be positive");
            }
            this.mPrototype = prototype;
            this.mMaxPoolSize = maxPoolSize;
            this.mPool = new HashMap(maxPoolSize);
        }

        public synchronized OkHttpClient getClient(int socketTimeout, int connectionTimeout) {
            CachedClient cachedClient = this.mPool.get(new Pair(Integer.valueOf(socketTimeout), Integer.valueOf(connectionTimeout)));
            if (cachedClient != null) {
                return cachedClient.getClient();
            }
            if (this.mPool.size() >= this.mMaxPoolSize) {
                long j = Long.MAX_VALUE;
                Pair<Integer, Integer> pair = null;
                for (Map.Entry<Pair<Integer, Integer>, CachedClient> entry : this.mPool.entrySet()) {
                    if (entry.getValue().getLastUsageTime() < j) {
                        j = entry.getValue().getLastUsageTime();
                        pair = entry.getKey();
                    }
                }
                this.mPool.remove(pair);
            }
            OkHttpClient m14clone = this.mPrototype.m14clone();
            long j2 = socketTimeout;
            m14clone.setWriteTimeout(j2, TimeUnit.MILLISECONDS);
            m14clone.setReadTimeout(j2, TimeUnit.MILLISECONDS);
            m14clone.setConnectTimeout(connectionTimeout, TimeUnit.MILLISECONDS);
            this.mPool.put(new Pair<>(Integer.valueOf(socketTimeout), Integer.valueOf(connectionTimeout)), new CachedClient(m14clone));
            return m14clone;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public static class CachedClient {
            private OkHttpClient mClient;
            private long mLastUsed = SystemClock.elapsedRealtime();

            public CachedClient(OkHttpClient client) {
                this.mClient = client;
            }

            public OkHttpClient getClient() {
                this.mLastUsed = SystemClock.elapsedRealtime();
                return this.mClient;
            }

            public long getLastUsageTime() {
                return this.mLastUsed;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class WrappedInputStream extends InputStream {
        private InputStream inputStream;

        public WrappedInputStream(InputStream in) {
            this.inputStream = in;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            try {
                return this.inputStream.read();
            } catch (InterruptedIOException e) {
                throw GoogleOkHttpStack.this.convertToSocketTimeoutIfNecessary(e);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] data) throws IOException {
            try {
                return this.inputStream.read(data);
            } catch (InterruptedIOException e) {
                throw GoogleOkHttpStack.this.convertToSocketTimeoutIfNecessary(e);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int offset, int byteCount) throws IOException {
            try {
                return this.inputStream.read(data, offset, byteCount);
            } catch (InterruptedIOException e) {
                throw GoogleOkHttpStack.this.convertToSocketTimeoutIfNecessary(e);
            }
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.inputStream.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.inputStream.close();
        }

        public String toString() {
            return this.inputStream.toString();
        }

        @Override // java.io.InputStream
        public void mark(int readlimit) {
            this.inputStream.mark(readlimit);
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return this.inputStream.markSupported();
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws IOException {
            this.inputStream.reset();
        }

        @Override // java.io.InputStream
        public long skip(long byteCount) throws IOException {
            return this.inputStream.skip(byteCount);
        }
    }
}
