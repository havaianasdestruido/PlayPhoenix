package com.google.android.play.dfe.api;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.android.volley.AuthFailureError;
import com.android.volley.Cache;
import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.RetryPolicy;
import com.android.volley.ServerError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.android.finsky.protos.nano.PlayResponse;
import com.google.android.finsky.protos.nano.PreFetch;
import com.google.android.finsky.protos.nano.ServerCommands;
import com.google.android.play.dfe.api.DfeResponseVerifier;
import com.google.android.play.dfe.utils.NanoProtoHelper;
import com.google.android.play.utils.PlayCommonLog;
import com.google.android.play.utils.config.PlayG;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.MessageNano;
import com.google.protobuf.nano.MessageNanoPrinter;
import com.google.wireless.android.finsky.dfe.proto2api.ServerMetadata;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* loaded from: classes2.dex */
public class DfeRequest<T extends MessageNano> extends Request<PlayResponse.PlayResponseWrapper> {
    private static final boolean PROTO_DEBUG = Log.isLoggable("DfeProto", 2);
    private boolean mAllowMultipleResponses;
    private final PlayDfeApiContext mApiContext;
    private boolean mAvoidBulkCancel;
    private StringBuilder mCacheHeadersBuilder;
    private Map<String, String> mExtraHeaders;
    private Response.Listener<T> mListener;
    private final Class<T> mResponseClass;
    private boolean mResponseDelivered;
    private DfeResponseVerifier mResponseVerifier;
    private long mServerLatencyMs;

    public DfeRequest(String url, PlayDfeApiContext apiContext, Class<T> responseClass, Response.Listener<T> listener, Response.ErrorListener errorListener) {
        this(0, url, apiContext, responseClass, listener, errorListener);
    }

    public DfeRequest(int method, String url, PlayDfeApiContext apiContext, Class<T> responseClass, Response.Listener<T> listener, Response.ErrorListener errorListener) {
        super(method, Uri.withAppendedPath(PlayDfeApi.BASE_URI, url).toString(), errorListener);
        this.mAllowMultipleResponses = false;
        this.mServerLatencyMs = -1L;
        this.mAvoidBulkCancel = false;
        if (TextUtils.isEmpty(url)) {
            PlayCommonLog.wtf("Empty DFE URL", new Object[0]);
        }
        setShouldCache(!PlayG.skipAllCaches.get().booleanValue());
        setRetryPolicy(new DfeRetryPolicy(apiContext));
        this.mApiContext = apiContext;
        this.mListener = listener;
        this.mResponseClass = responseClass;
    }

    @Override // com.android.volley.Request
    public String getUrl() {
        String url = super.getUrl();
        boolean z = !TextUtils.isEmpty(PlayG.ipCountryOverride.get());
        boolean z2 = !TextUtils.isEmpty(PlayG.mccMncOverride.get());
        boolean booleanValue = PlayG.skipAllCaches.get().booleanValue();
        boolean booleanValue2 = PlayG.showStagingData.get().booleanValue();
        boolean booleanValue3 = PlayG.prexDisabled.get().booleanValue();
        if (!z && !z2 && !booleanValue && !booleanValue2 && !booleanValue3) {
            return url;
        }
        StringBuilder sb = new StringBuilder(url);
        boolean z3 = url.indexOf(63) != -1;
        if (z) {
            sb.append(z3 ? '&' : '?');
            sb.append("ipCountryOverride=");
            sb.append(PlayG.ipCountryOverride.get());
            z3 = true;
        }
        if (z2) {
            sb.append(z3 ? '&' : '?');
            sb.append("mccmncOverride=");
            sb.append(PlayG.mccMncOverride.get());
            z3 = true;
        }
        if (booleanValue) {
            sb.append(z3 ? '&' : '?');
            sb.append("skipCache=true");
            z3 = true;
        }
        if (booleanValue2) {
            sb.append(z3 ? '&' : '?');
            sb.append("showStagingData=true");
            z3 = true;
        }
        if (booleanValue3) {
            sb.append(z3 ? '&' : '?');
            sb.append("p13n=false");
        }
        return sb.toString();
    }

    @Override // com.android.volley.Request
    public Map<String, String> getHeaders() throws AuthFailureError {
        Map<String, String> headers = this.mApiContext.getHeaders();
        Map<String, String> map = this.mExtraHeaders;
        if (map != null) {
            headers.putAll(map);
        }
        DfeResponseVerifier dfeResponseVerifier = this.mResponseVerifier;
        if (dfeResponseVerifier != null) {
            try {
                headers.put("X-DFE-Signature-Request", dfeResponseVerifier.getSignatureRequest());
            } catch (DfeResponseVerifier.DfeResponseVerifierException e) {
                PlayCommonLog.w("Couldn't create signature request: %s", e);
                cancel();
            }
        }
        RetryPolicy retryPolicy = getRetryPolicy();
        int currentTimeout = retryPolicy.getCurrentTimeout();
        StringBuilder sb = new StringBuilder(21);
        sb.append("timeoutMs=");
        sb.append(currentTimeout);
        String sb2 = sb.toString();
        int currentRetryCount = retryPolicy.getCurrentRetryCount();
        if (currentRetryCount > 0) {
            String valueOf = String.valueOf(sb2);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 26);
            sb3.append(valueOf);
            sb3.append("; retryAttempt=");
            sb3.append(currentRetryCount);
            sb2 = sb3.toString();
        }
        headers.put("X-DFE-Request-Params", sb2);
        return headers;
    }

    @Override // com.android.volley.Request
    public Response<PlayResponse.PlayResponseWrapper> parseNetworkResponse(NetworkResponse response) {
        Cache.Entry parseCacheHeaders;
        int i;
        if (Log.isLoggable("PlayCommon", 2)) {
            if (response.headers != null && response.headers.containsKey("X-DFE-Content-Length")) {
                i = Integer.parseInt(response.headers.get("X-DFE-Content-Length")) / 1024;
            } else {
                i = 0;
            }
            PlayCommonLog.v("Parsed response for url=[%s] contentLength=[%d KB]", getUrl(), Integer.valueOf(i));
        }
        PlayResponse.PlayResponseWrapper parseWrapperAndVerifySignature = parseWrapperAndVerifySignature(response, false);
        if (parseWrapperAndVerifySignature == null) {
            return Response.error(new ParseError(response));
        }
        if (PROTO_DEBUG) {
            logProtoResponse(parseWrapperAndVerifySignature);
        }
        Response<PlayResponse.PlayResponseWrapper> handleServerCommands = handleServerCommands(parseWrapperAndVerifySignature);
        if (handleServerCommands != null) {
            return handleServerCommands;
        }
        if (parseWrapperAndVerifySignature.serverMetadata != null) {
            ServerMetadata serverMetadata = parseWrapperAndVerifySignature.serverMetadata;
            if (serverMetadata.hasLatencyMillis()) {
                this.mServerLatencyMs = serverMetadata.getLatencyMillis();
            }
        }
        if (this.mResponseVerifier != null) {
            parseCacheHeaders = null;
        } else {
            parseCacheHeaders = parseCacheHeaders(response);
        }
        if (parseCacheHeaders != null) {
            stripForCache(parseWrapperAndVerifySignature, parseCacheHeaders);
        }
        Response<PlayResponse.PlayResponseWrapper> success = Response.success(parseWrapperAndVerifySignature, parseCacheHeaders);
        PlayCommonLog.logTiming("DFE response %s", getUrl());
        return success;
    }

    private void logProtoResponse(PlayResponse.PlayResponseWrapper wrapper) {
        String str = PlayG.protoLogUrlRegexp.get();
        if (getUrl().matches(str)) {
            synchronized (MessageNanoPrinter.class) {
                String valueOf = String.valueOf(getUrl());
                Log.v("DfeProto", valueOf.length() != 0 ? "Response for ".concat(valueOf) : new String("Response for "));
                for (String str2 : MessageNanoPrinter.print(wrapper).split("\n")) {
                    String valueOf2 = String.valueOf(str2);
                    Log.v("DfeProto", valueOf2.length() != 0 ? "| ".concat(valueOf2) : new String("| "));
                }
            }
            return;
        }
        String url = getUrl();
        StringBuilder sb = new StringBuilder(String.valueOf(url).length() + 41 + String.valueOf(str).length());
        sb.append("Url does not match regexp: url=");
        sb.append(url);
        sb.append(" / regexp=");
        sb.append(str);
        Log.v("DfeProto", sb.toString());
    }

    void stripForCache(PlayResponse.PlayResponseWrapper wrapper, Cache.Entry rootEntry) {
        PreFetch[] preFetchArr;
        if (wrapper.preFetch.length < 1 && wrapper.commands == null) {
            return;
        }
        Cache cache = this.mApiContext.getCache();
        long currentTimeMillis = System.currentTimeMillis();
        for (PreFetch preFetch : wrapper.preFetch) {
            Cache.Entry entry = new Cache.Entry();
            entry.data = preFetch.getResponse();
            entry.etag = preFetch.getEtag();
            entry.serverDate = rootEntry.serverDate;
            entry.ttl = preFetch.getTtl() + currentTimeMillis;
            entry.softTtl = preFetch.getSoftTtl() + currentTimeMillis;
            cache.put(makeCacheKey(Uri.withAppendedPath(PlayDfeApi.BASE_URI, preFetch.getUrl()).toString()), entry);
        }
        wrapper.preFetch = PreFetch.emptyArray();
        wrapper.commands = null;
        rootEntry.data = MessageNano.toByteArray(wrapper);
    }

    private PlayResponse.PlayResponseWrapper parseWrapperAndVerifySignature(NetworkResponse response, boolean manuallyUnzip) {
        GZIPInputStream gZIPInputStream;
        try {
            String signatureResponse = getSignatureResponse(response);
            if (manuallyUnzip) {
                try {
                    gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(response.data));
                    try {
                        PlayResponse.PlayResponseWrapper parseWrapperAndVerifySignatureFromIs = parseWrapperAndVerifySignatureFromIs(gZIPInputStream, signatureResponse);
                        gZIPInputStream.close();
                        return parseWrapperAndVerifySignatureFromIs;
                    } catch (Throwable th) {
                        th = th;
                        if (gZIPInputStream != null) {
                            gZIPInputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    /* JADX unused: th = th2; */
                    gZIPInputStream = null;
                }
            } else {
                return parseWrapperAndVerifyFromBytes(response, signatureResponse);
            }
        } catch (DfeResponseVerifier.DfeResponseVerifierException e) {
            addMarker("signature-verification-failed");
            PlayCommonLog.e("Could not verify request: %s, exception %s", this, e);
            return null;
        } catch (InvalidProtocolBufferNanoException e2) {
            if (!manuallyUnzip) {
                return parseWrapperAndVerifySignature(response, true);
            }
            PlayCommonLog.w("Cannot parse response as PlayResponseWrapper proto.", new Object[0]);
            return null;
        } catch (IOException e3) {
            PlayCommonLog.w("IOException while manually unzipping request.", new Object[0]);
            return null;
        }
        return null;
    }

    private PlayResponse.PlayResponseWrapper parseWrapperAndVerifyFromBytes(NetworkResponse response, String signatureResponse) throws InvalidProtocolBufferNanoException, DfeResponseVerifier.DfeResponseVerifierException {
        PlayResponse.PlayResponseWrapper parseFrom = PlayResponse.PlayResponseWrapper.parseFrom(response.data);
        DfeResponseVerifier dfeResponseVerifier = this.mResponseVerifier;
        if (dfeResponseVerifier != null) {
            dfeResponseVerifier.verify(response.data, signatureResponse);
            addMarker("signature-verification-succeeded");
        }
        return parseFrom;
    }

    private PlayResponse.PlayResponseWrapper parseWrapperAndVerifySignatureFromIs(InputStream in, String signatureResponse) throws IOException, DfeResponseVerifier.DfeResponseVerifierException {
        byte[] readBytes = readBytes(in);
        PlayResponse.PlayResponseWrapper parseFrom = PlayResponse.PlayResponseWrapper.parseFrom(readBytes);
        DfeResponseVerifier dfeResponseVerifier = this.mResponseVerifier;
        if (dfeResponseVerifier != null) {
            dfeResponseVerifier.verify(readBytes, signatureResponse);
        }
        return parseFrom;
    }

    private String getSignatureResponse(NetworkResponse networkResponse) {
        return networkResponse.headers.get("X-DFE-Signature-Response");
    }

    public static Cache.Entry parseCacheHeaders(NetworkResponse response) {
        Cache.Entry parseCacheHeaders = HttpHeaderParser.parseCacheHeaders(response);
        if (parseCacheHeaders == null) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            String str = response.headers.get("X-DFE-Soft-TTL");
            if (str != null) {
                parseCacheHeaders.softTtl = Long.parseLong(str) + currentTimeMillis;
            }
            String str2 = response.headers.get("X-DFE-Hard-TTL");
            if (str2 != null) {
                parseCacheHeaders.ttl = currentTimeMillis + Long.parseLong(str2);
            }
        } catch (NumberFormatException e) {
            PlayCommonLog.w("Invalid TTL: %s", response.headers);
            parseCacheHeaders.softTtl = 0L;
            parseCacheHeaders.ttl = 0L;
        }
        parseCacheHeaders.ttl = Math.max(parseCacheHeaders.ttl, parseCacheHeaders.softTtl);
        return parseCacheHeaders;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    public VolleyError parseNetworkError(VolleyError volleyError) {
        String str;
        if ((volleyError instanceof ServerError) && volleyError.networkResponse != null) {
            if (volleyError.networkResponse.statusCode == 502 && this.mApiContext.debugEnabled && (str = volleyError.networkResponse.headers.get("x-obscura-nonce")) != null) {
                PlayDfeApiContext.setObscuraNonce(str);
                PlayCommonLog.w("Obscura nonce updated. Authorize the session from the console and retry", new Object[0]);
            }
            PlayResponse.PlayResponseWrapper parseWrapperAndVerifySignature = parseWrapperAndVerifySignature(volleyError.networkResponse, false);
            if (parseWrapperAndVerifySignature != null) {
                Response<PlayResponse.PlayResponseWrapper> handleServerCommands = handleServerCommands(parseWrapperAndVerifySignature);
                if (handleServerCommands != null) {
                    return handleServerCommands.error;
                }
                PlayCommonLog.e("Received a null response in ResponseWrapper, error %d", Integer.valueOf(volleyError.networkResponse.statusCode));
            }
        }
        return volleyError;
    }

    private Response<PlayResponse.PlayResponseWrapper> handleServerCommands(PlayResponse.PlayResponseWrapper wrapper) {
        if (wrapper.commands == null) {
            return null;
        }
        ServerCommands serverCommands = wrapper.commands;
        if (serverCommands.hasLogErrorStacktrace()) {
            PlayCommonLog.i("%s", serverCommands.getLogErrorStacktrace());
        }
        if (serverCommands.getClearCache()) {
            this.mApiContext.getCache().clear();
        }
        if (serverCommands.hasDisplayErrorMessage()) {
            return Response.error(new DfeServerError(serverCommands.getDisplayErrorMessage()));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.volley.Request
    public void deliverResponse(PlayResponse.PlayResponseWrapper PlayResponseWrapper) {
        try {
            MessageNano parsedResponseFromWrapper = NanoProtoHelper.getParsedResponseFromWrapper(PlayResponseWrapper.payload, PlayResponse.PlayPayload.class, this.mResponseClass);
            if (parsedResponseFromWrapper != null) {
                if (this.mAllowMultipleResponses || !this.mResponseDelivered) {
                    Response.Listener<T> listener = this.mListener;
                    if (listener != null) {
                        listener.onResponse((T) parsedResponseFromWrapper);
                    }
                    this.mResponseDelivered = true;
                    return;
                }
                PlayCommonLog.i("Not delivering second response for request=[%s]", this);
                return;
            }
            PlayCommonLog.e("Null parsed response for request=[%s]", this);
            deliverError(new VolleyError());
        } catch (Exception e) {
            PlayCommonLog.e("Null wrapper parsed for request=[%s]", this);
            deliverError(new ParseError(e));
        }
    }

    @Override // com.android.volley.Request
    public void deliverError(VolleyError error) {
        if (error instanceof AuthFailureError) {
            this.mApiContext.invalidateAuthToken();
        }
        if (!this.mResponseDelivered) {
            super.deliverError(error);
        } else {
            PlayCommonLog.i("Not delivering error response for request=[%s], error=[%s] because response already delivered.", this, error);
        }
    }

    private String makeCacheKey(String url) {
        StringBuilder sb = new StringBuilder(256);
        sb.append(url);
        sb.append("/account=");
        sb.append(this.mApiContext.getAccountName());
        StringBuilder sb2 = this.mCacheHeadersBuilder;
        if (sb2 != null) {
            sb.append((CharSequence) sb2);
        }
        return sb.toString();
    }

    @Override // com.android.volley.Request
    public String getCacheKey() {
        return makeCacheKey(super.getUrl());
    }

    @Override // com.android.volley.Request
    public void cancel() {
        super.cancel();
        this.mListener = null;
    }

    public static byte[] readBytes(InputStream in) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            copy(in, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } finally {
            byteArrayOutputStream.close();
        }
    }

    public static void copy(InputStream in, OutputStream out) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = in.read(bArr);
                if (read != -1) {
                    out.write(bArr, 0, read);
                } else {
                    return;
                }
            } finally {
                in.close();
            }
        }
    }
}
