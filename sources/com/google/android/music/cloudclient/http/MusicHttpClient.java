package com.google.android.music.cloudclient.http;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.common.http.UrlRules;
import com.google.android.music.Factory;
import com.google.android.music.log.Log;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DebugUtils;
import java.io.IOException;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.HttpUriRequest;

/* loaded from: classes.dex */
public class MusicHttpClient {
    private final Clock mClock = Factory.getClock();
    private final Context mContext;
    private final MusicHttpStack mHttpStack;

    public MusicHttpClient(Context context, MusicHttpStack httpStack) {
        this.mContext = context.getApplicationContext();
        this.mHttpStack = httpStack;
    }

    public HttpResponse execute(HttpUriRequest httpUriRequest) throws IOException, ClientProtocolException {
        boolean isLoggable = DebugUtils.isLoggable(DebugUtils.MusicTag.PROFILER);
        long elapsedRealtimeInMilliseconds = isLoggable ? this.mClock.elapsedRealtimeInMilliseconds() : 0L;
        try {
            showRewrittenUrlIfNeeded(httpUriRequest.getURI().toString());
            HttpResponse execute = this.mHttpStack.execute(httpUriRequest);
            if (isLoggable) {
                Log.d(DebugUtils.MusicTag.PROFILER.toString(), String.format("http: duration=%04dms uri=%s", Long.valueOf(this.mClock.elapsedRealtimeInMilliseconds() - elapsedRealtimeInMilliseconds), httpUriRequest.getURI()));
            }
            return execute;
        } catch (Throwable th) {
            if (isLoggable) {
                Log.d(DebugUtils.MusicTag.PROFILER.toString(), String.format("http: duration=%04dms uri=%s", Long.valueOf(this.mClock.elapsedRealtimeInMilliseconds() - elapsedRealtimeInMilliseconds), httpUriRequest.getURI()));
            }
            throw th;
        }
    }

    public void close() {
        this.mHttpStack.close();
    }

    private void showRewrittenUrlIfNeeded(String originalUrl) {
        if (TextUtils.isEmpty(originalUrl)) {
            Log.wtf(DebugUtils.HTTP_TAG, "HTTP request with empty url");
        } else if (DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP)) {
            String rewriteURI = rewriteURI(this.mContext, originalUrl);
            if (!originalUrl.equals(rewriteURI)) {
                Log.d(DebugUtils.HTTP_TAG, String.format("originalUrl=%s rewrittenUrl=%s", originalUrl, rewriteURI));
            }
        }
    }

    public static String rewriteURI(Context context, String original) {
        return UrlRules.getRules(context.getContentResolver()).matchRule(original).apply(original);
    }

    public static String getUserAgent() {
        return "Android-Music/8261";
    }
}
