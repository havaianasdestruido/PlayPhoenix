package com.google.android.volley;

import android.content.ContentResolver;
import android.content.Context;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.util.EventLog;
import android.util.Log;
import com.google.android.common.http.NetworkStatsEntity;
import com.google.android.common.http.UrlRules;
import com.google.android.gsf.Gservices;
import com.google.android.pseudonymous_http.PseudonymousCookieSource;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolException;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.scheme.LayeredSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.scheme.SocketFactory;
import org.apache.http.impl.client.EntityEnclosingRequestWrapper;
import org.apache.http.impl.client.RequestWrapper;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes2.dex */
public class GoogleHttpClient implements HttpClient {
    private final String mAppName;
    private final AndroidHttpClient mClient;
    private final ThreadLocal<Boolean> mConnectionAllocated;
    private final CookieSourceApplier mCookieSourceApplier;
    private final ContentResolver mResolver;

    /* loaded from: classes2.dex */
    public static class BlockedRequestException extends IOException {
        BlockedRequestException(UrlRules.Rule rule) {
            super("Blocked by rule: " + rule.mName);
        }
    }

    public GoogleHttpClient(Context context, String str, boolean z) {
        this(context, str, z, null);
    }

    public GoogleHttpClient(Context context, String str, boolean z, PseudonymousCookieSource pseudonymousCookieSource) {
        this(context, str, z, pseudonymousCookieSource, true);
    }

    public GoogleHttpClient(Context context, String str, boolean z, PseudonymousCookieSource pseudonymousCookieSource, boolean z2) {
        SocketFactory wrappedSocketFactory;
        this.mConnectionAllocated = new ThreadLocal<>();
        String str2 = str + " (" + Build.DEVICE + " " + Build.ID + ")";
        this.mClient = AndroidHttpClient.newInstance(z ? str2 + "; gzip" : str2, context, z2);
        this.mCookieSourceApplier = new CookieSourceApplier(this.mClient, pseudonymousCookieSource);
        this.mResolver = context.getContentResolver();
        this.mAppName = str;
        SchemeRegistry schemeRegistry = getConnectionManager().getSchemeRegistry();
        for (String str3 : schemeRegistry.getSchemeNames()) {
            Scheme unregister = schemeRegistry.unregister(str3);
            SocketFactory socketFactory = unregister.getSocketFactory();
            if (socketFactory instanceof LayeredSocketFactory) {
                wrappedSocketFactory = new WrappedLayeredSocketFactory((LayeredSocketFactory) socketFactory);
            } else {
                wrappedSocketFactory = new WrappedSocketFactory(socketFactory);
            }
            schemeRegistry.register(new Scheme(str3, wrappedSocketFactory, unregister.getDefaultPort()));
        }
    }

    /* loaded from: classes2.dex */
    private class WrappedSocketFactory implements SocketFactory {
        private SocketFactory mDelegate;

        private WrappedSocketFactory(SocketFactory socketFactory) {
            this.mDelegate = socketFactory;
        }

        @Override // org.apache.http.conn.scheme.SocketFactory
        public final Socket createSocket() throws IOException {
            return this.mDelegate.createSocket();
        }

        @Override // org.apache.http.conn.scheme.SocketFactory
        public final boolean isSecure(Socket socket) {
            return this.mDelegate.isSecure(socket);
        }

        @Override // org.apache.http.conn.scheme.SocketFactory
        public final Socket connectSocket(Socket socket, String str, int i, InetAddress inetAddress, int i2, HttpParams httpParams) throws IOException {
            GoogleHttpClient.this.mConnectionAllocated.set(Boolean.TRUE);
            return this.mDelegate.connectSocket(socket, str, i, inetAddress, i2, httpParams);
        }
    }

    /* loaded from: classes2.dex */
    private class WrappedLayeredSocketFactory extends WrappedSocketFactory implements LayeredSocketFactory {
        private LayeredSocketFactory mDelegate;

        private WrappedLayeredSocketFactory(LayeredSocketFactory layeredSocketFactory) {
            super(layeredSocketFactory);
            this.mDelegate = layeredSocketFactory;
        }

        @Override // org.apache.http.conn.scheme.LayeredSocketFactory
        public final Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
            return this.mDelegate.createSocket(socket, str, i, z);
        }
    }

    public HttpResponse executeWithoutRewriting(HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        HttpResponse execute;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            HttpEntity httpEntity = null;
            this.mConnectionAllocated.set(null);
            if (Gservices.getBoolean(this.mResolver, "http_stats", false)) {
                int myUid = Process.myUid();
                long uidTxBytes = TrafficStats.getUidTxBytes(myUid);
                long uidRxBytes = TrafficStats.getUidRxBytes(myUid);
                HttpResponse execute2 = this.mCookieSourceApplier.execute(httpUriRequest, httpContext);
                if (execute2 != null) {
                    httpEntity = execute2.getEntity();
                }
                HttpEntity httpEntity2 = httpEntity;
                if (httpEntity2 != null) {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    execute2.setEntity(new NetworkStatsEntity(httpEntity2, this.mAppName, myUid, uidTxBytes, uidRxBytes, elapsedRealtime2 - elapsedRealtime, elapsedRealtime2));
                }
                execute = execute2;
            } else {
                execute = this.mCookieSourceApplier.execute(httpUriRequest, httpContext);
            }
            int statusCode = execute.getStatusLine().getStatusCode();
            try {
                EventLog.writeEvent(203002, Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime), Integer.valueOf(statusCode), this.mAppName, Integer.valueOf((this.mConnectionAllocated.get() != null || statusCode < 0) ? 0 : 1));
            } catch (Exception e) {
                Log.e("GoogleHttpClient", "Error recording stats", e);
            }
            return execute;
        } catch (Throwable th) {
            try {
                long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
                if (this.mConnectionAllocated.get() == null) {
                }
                EventLog.writeEvent(203002, Long.valueOf(elapsedRealtime3), -1, this.mAppName, 0);
            } catch (Exception e2) {
                Log.e("GoogleHttpClient", "Error recording stats", e2);
            }
            throw th;
        }
    }

    public HttpResponse execute(HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        String uri = httpUriRequest.getURI().toString();
        UrlRules.Rule matchRule = UrlRules.getRules(this.mResolver).matchRule(uri);
        String apply = matchRule.apply(uri);
        if (apply == null) {
            Log.w("GoogleHttpClient", "Blocked by " + matchRule.mName + ": " + uri);
            throw new BlockedRequestException(matchRule);
        } else if (apply == uri) {
            return executeWithoutRewriting(httpUriRequest, httpContext);
        } else {
            try {
                URI uri2 = new URI(apply);
                RequestWrapper wrapRequest = wrapRequest(httpUriRequest);
                wrapRequest.setURI(uri2);
                if (Log.isLoggable("GoogleHttpClient", 3)) {
                    Log.d("GoogleHttpClient", "Rule " + matchRule.mName + ": " + uri + " -> " + apply);
                }
                return executeWithoutRewriting(wrapRequest, httpContext);
            } catch (URISyntaxException e) {
                throw new RuntimeException("Bad URL from rule: " + matchRule.mName, e);
            }
        }
    }

    private static RequestWrapper wrapRequest(HttpUriRequest httpUriRequest) throws IOException {
        EntityEnclosingRequestWrapper requestWrapper;
        try {
            if (httpUriRequest instanceof HttpEntityEnclosingRequest) {
                requestWrapper = new EntityEnclosingRequestWrapper((HttpEntityEnclosingRequest) httpUriRequest);
            } else {
                requestWrapper = new RequestWrapper(httpUriRequest);
            }
            requestWrapper.resetHeaders();
            return requestWrapper;
        } catch (ProtocolException e) {
            throw new ClientProtocolException(e);
        }
    }

    public HttpParams getParams() {
        return this.mClient.getParams();
    }

    public ClientConnectionManager getConnectionManager() {
        return this.mClient.getConnectionManager();
    }

    public HttpResponse execute(HttpUriRequest httpUriRequest) throws IOException {
        return execute(httpUriRequest, (HttpContext) null);
    }

    public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        return this.mCookieSourceApplier.execute(httpHost, httpRequest);
    }

    public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        return this.mCookieSourceApplier.execute(httpHost, httpRequest, httpContext);
    }

    public <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler) throws IOException, ClientProtocolException {
        return (T) this.mCookieSourceApplier.execute(httpUriRequest, responseHandler);
    }

    public <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException, ClientProtocolException {
        return (T) this.mCookieSourceApplier.execute(httpUriRequest, responseHandler, httpContext);
    }

    public <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException, ClientProtocolException {
        return (T) this.mCookieSourceApplier.execute(httpHost, httpRequest, responseHandler);
    }

    public <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException, ClientProtocolException {
        return (T) this.mCookieSourceApplier.execute(httpHost, httpRequest, responseHandler, httpContext);
    }

    public void enableCurlLogging(String str, int i) {
        this.mClient.enableCurlLogging(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class CookieSourceApplier {
        private final AndroidHttpClient mClient;
        private final PseudonymousCookieSource mCookieSource;

        private CookieSourceApplier(AndroidHttpClient androidHttpClient, PseudonymousCookieSource pseudonymousCookieSource) {
            this.mClient = androidHttpClient;
            this.mCookieSource = pseudonymousCookieSource;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public HttpResponse execute(HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
            return PseudonymousCookieSource.Helper.updateFromResponseCookie(httpUriRequest, this.mClient.execute(PseudonymousCookieSource.Helper.setRequestCookie(httpUriRequest, this.mCookieSource)), this.mCookieSource);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest) throws IOException {
            return PseudonymousCookieSource.Helper.updateFromResponseCookie(GoogleHttpClient.wrapRequest(httpRequest), this.mClient.execute(httpHost, (HttpRequest) PseudonymousCookieSource.Helper.setRequestCookie(GoogleHttpClient.wrapRequest(httpRequest), this.mCookieSource)), this.mCookieSource);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
            return PseudonymousCookieSource.Helper.updateFromResponseCookie(GoogleHttpClient.wrapRequest(httpRequest), this.mClient.execute(httpHost, (HttpRequest) PseudonymousCookieSource.Helper.setRequestCookie(GoogleHttpClient.wrapRequest(httpRequest), this.mCookieSource), httpContext), this.mCookieSource);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
            return (T) this.mClient.execute(PseudonymousCookieSource.Helper.setRequestCookie(httpUriRequest, this.mCookieSource), new SetCookie(responseHandler, httpUriRequest, this.mCookieSource));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException, ClientProtocolException {
            return (T) this.mClient.execute(httpUriRequest, new SetCookie(responseHandler, httpUriRequest, this.mCookieSource), httpContext);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<T> responseHandler) throws IOException, ClientProtocolException {
            RequestWrapper wrapRequest = GoogleHttpClient.wrapRequest(httpRequest);
            return (T) this.mClient.execute(httpHost, (HttpRequest) PseudonymousCookieSource.Helper.setRequestCookie(wrapRequest, this.mCookieSource), (ResponseHandler<? extends Object>) new SetCookie(responseHandler, wrapRequest, this.mCookieSource));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException, ClientProtocolException {
            RequestWrapper wrapRequest = GoogleHttpClient.wrapRequest(httpRequest);
            return (T) this.mClient.execute(httpHost, PseudonymousCookieSource.Helper.setRequestCookie(wrapRequest, this.mCookieSource), new SetCookie(responseHandler, wrapRequest, this.mCookieSource), httpContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RequestWrapper wrapRequest(HttpRequest httpRequest) throws IOException {
        EntityEnclosingRequestWrapper requestWrapper;
        try {
            if (httpRequest instanceof HttpEntityEnclosingRequest) {
                requestWrapper = new EntityEnclosingRequestWrapper((HttpEntityEnclosingRequest) httpRequest);
            } else {
                requestWrapper = new RequestWrapper(httpRequest);
            }
            requestWrapper.resetHeaders();
            return requestWrapper;
        } catch (ProtocolException e) {
            throw new ClientProtocolException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class SetCookie<T> implements ResponseHandler<T> {
        private final PseudonymousCookieSource mCookieSource;
        private final ResponseHandler<T> mHandler;
        private final HttpUriRequest mRequest;

        private SetCookie(ResponseHandler<T> responseHandler, HttpUriRequest httpUriRequest, PseudonymousCookieSource pseudonymousCookieSource) {
            this.mHandler = responseHandler;
            this.mRequest = httpUriRequest;
            this.mCookieSource = pseudonymousCookieSource;
        }

        public T handleResponse(HttpResponse httpResponse) throws ClientProtocolException, IOException {
            return (T) this.mHandler.handleResponse(PseudonymousCookieSource.Helper.updateFromResponseCookie(this.mRequest, httpResponse, this.mCookieSource));
        }
    }
}
