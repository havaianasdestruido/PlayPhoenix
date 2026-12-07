package com.google.android.music.cast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Message;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.MusicRequest;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.google.MusicAuthInfo;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;
import org.apache.http.HttpResponse;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;

/* loaded from: classes.dex */
public class CastTokenClientImpl extends LoggableHandler implements CastTokenClient {
    private final BroadcastReceiver mAccountChangeReceiver;
    private final Cache mCastTokenCache;
    private final Context mContext;
    private final MusicPreferences mMusicPreferences;
    private final Object mPreferencesHolder;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Cache extends LinkedHashMap<String, String> {
        private final int mCapacity;

        public Cache(int capacity) {
            this.mCapacity = capacity;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
            return size() > this.mCapacity;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class GetFreshTokenRequest {
        private final SettableFuture<String> mFuture;
        private final String mRemoteEndpointId;
        private final String mRemoteEndpointType;
        private final boolean mUseRemoteEndpointIdAsHostDeviceId;

        public GetFreshTokenRequest(String remoteEndpointType, String remoteEndpointId, boolean useRemoteEndpointIdAsHostDeviceId, SettableFuture<String> future) {
            this.mRemoteEndpointType = remoteEndpointType;
            this.mRemoteEndpointId = remoteEndpointId;
            this.mUseRemoteEndpointIdAsHostDeviceId = useRemoteEndpointIdAsHostDeviceId;
            this.mFuture = future;
        }
    }

    public CastTokenClientImpl(Context context) {
        super("CastTokenClientImpl");
        this.mPreferencesHolder = new Object();
        this.mCastTokenCache = new Cache(20);
        this.mAccountChangeReceiver = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.cast.CastTokenClientImpl.1
            @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                super.onReceive(context2, intent);
                CastTokenClientImpl.this.clearAllCachedCastTokens();
            }
        };
        this.mContext = context;
        this.mMusicPreferences = MusicPreferences.getMusicPreferences(context, this.mPreferencesHolder);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.music.accountchanged");
        this.mContext.registerReceiver(this.mAccountChangeReceiver, intentFilter);
    }

    private String extractToken(HttpRequestBase request, HttpResponse response) throws IOException {
        if (ConfigUtils.logAllServerResponses() && DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP)) {
            response.setEntity(MusicRequest.createEntityFromStream(response, MusicRequest.logInputStreamContents(response.getEntity())));
        }
        byte[] readAndReleaseShortResponse = MusicRequest.readAndReleaseShortResponse(request, response, 65536);
        String contentCharSet = EntityUtils.getContentCharSet(response.getEntity());
        if (contentCharSet == null) {
            contentCharSet = "UTF-8";
        }
        return new String(readAndReleaseShortResponse, contentCharSet);
    }

    @Override // com.google.android.music.cast.CastTokenClient
    public synchronized String getCastToken(String remoteEndpointType, String remoteEndpointId) {
        return getCastToken(remoteEndpointType, remoteEndpointId, false, MusicAuthInfo.isOAuth2Enabled(this.mContext));
    }

    public synchronized String getCastToken(String remoteEndpointType, String remoteEndpointId, boolean useRemoteEndpointIdAsHostDeviceId) {
        return getCastToken(remoteEndpointType, remoteEndpointId, useRemoteEndpointIdAsHostDeviceId, MusicAuthInfo.isOAuth2Enabled(this.mContext));
    }

    @Override // com.google.android.music.cast.CastTokenClient
    public synchronized String getCastToken(String remoteEndpointType, String remoteEndpointId, boolean useRemoteEndpointIdAsHostDeviceId, boolean useOAuth2) {
        if (!this.mCastTokenCache.containsKey(remoteEndpointId)) {
            String fetchCastTokenFromServer = fetchCastTokenFromServer(remoteEndpointType, remoteEndpointId, useRemoteEndpointIdAsHostDeviceId, useOAuth2);
            if (fetchCastTokenFromServer != null) {
                this.mCastTokenCache.put(remoteEndpointId, fetchCastTokenFromServer);
            }
        } else if (isLogVerbose()) {
            Log.v("MusicCast", "Returning cast token from cache.");
        }
        return this.mCastTokenCache.get(remoteEndpointId);
    }

    @Override // com.google.android.music.cast.CastTokenClient
    public String getFreshCastToken(String remoteEndpointType, String remoteEndpointId, boolean useRemoteEndpointIdAsHostDeviceId) {
        clearCachedCastToken(remoteEndpointId);
        return getCastToken(remoteEndpointType, remoteEndpointId, useRemoteEndpointIdAsHostDeviceId);
    }

    @Override // com.google.android.music.cast.CastTokenClient
    public synchronized Future<String> getFreshCastTokenAsync(String remoteEndpointType, String remoteEndpointId, boolean useRemoteEndpointIdAsHostDeviceId) {
        SettableFuture create;
        create = SettableFuture.create();
        Message obtainMessage = obtainMessage(1);
        obtainMessage.obj = new GetFreshTokenRequest(remoteEndpointType, remoteEndpointId, useRemoteEndpointIdAsHostDeviceId, create);
        sendMessage(obtainMessage);
        return create;
    }

    @Override // com.google.android.music.cast.CastTokenClient
    public synchronized boolean hasCachedCastToken(String remoteEndpointId) {
        return this.mCastTokenCache.containsKey(remoteEndpointId);
    }

    @Override // com.google.android.music.cast.CastTokenClient
    public synchronized String getCachedCastToken(String remoteEndpointId) {
        return this.mCastTokenCache.get(remoteEndpointId);
    }

    @Override // com.google.android.music.cast.CastTokenClient
    public synchronized void clearCachedCastToken(String remoteEndpointId) {
        this.mCastTokenCache.remove(remoteEndpointId);
    }

    public synchronized void clearAllCachedCastTokens() {
        this.mCastTokenCache.clear();
    }

    private String fetchCastTokenFromServer(String remoteEndpointType, String remoteEndpointId, boolean useRemoteEndpointIdAsHostDeviceId, boolean useOAuth2) {
        Throwable th;
        HttpResponse httpResponse;
        if (isLogVerbose()) {
            Log.v("MusicCast", "Fetching cast token from server.");
        }
        MusicHttpClient sharedMusicHttpClient = Factory.getSharedMusicHttpClient(this.mContext);
        String valueOf = String.valueOf(Gservices.getLong(this.mContext.getContentResolver(), "android_id", 0L));
        int i = Gservices.getInt(this.mContext.getContentResolver(), "music_cast_token_http_connection_timeout_millis", 3000);
        int i2 = Gservices.getInt(this.mContext.getContentResolver(), "music_cast_token_http_socket_timeout_millis", 3000);
        HttpRequestBase httpPost = new HttpPost("https://android.clients.google.com/music/playon/createtoken");
        HttpParams params = httpPost.getParams();
        HttpConnectionParams.setConnectionTimeout(params, i);
        HttpConnectionParams.setSoTimeout(params, i2);
        ArrayList newArrayList = Lists.newArrayList();
        if (useRemoteEndpointIdAsHostDeviceId) {
            newArrayList.add(new BasicNameValuePair("host_device_id", remoteEndpointId));
            newArrayList.add(new BasicNameValuePair("use_host_device_id_param", TrackJson.MEDIA_TYPE_TRACK));
            newArrayList.add(new BasicNameValuePair("initiator_id", valueOf));
        } else {
            newArrayList.add(new BasicNameValuePair("host_device_id", valueOf));
        }
        newArrayList.add(new BasicNameValuePair("host_device_logging_id", this.mMusicPreferences.getLoggingId()));
        newArrayList.add(new BasicNameValuePair("remote_endpoint_type", remoteEndpointType));
        newArrayList.add(new BasicNameValuePair("remote_endpoint_id", remoteEndpointId));
        String str = null;
        try {
            if (false) { throw (UnsupportedEncodingException) null; }
            try {
                ((HttpPost) httpPost).setEntity(new UrlEncodedFormEntity(newArrayList));
                try {
                    httpResponse = new MusicRequest(this.mContext, MusicPreferences.getMusicPreferences(this.mContext, this.mPreferencesHolder)).sendRequest(httpPost, sharedMusicHttpClient, useOAuth2);
                } catch (IOException e) {
                    e = e;
                    httpResponse = null;
                    Log.w("MusicCast", "Unable to fetch cast token from server!", e);
                    MusicRequest.releaseResponse(httpPost, httpResponse);
                    return null;
                } catch (InterruptedException e) {
                    httpResponse = null;
                    Log.w("MusicCast", "Unable to fetch cast token from server!", e);
                    MusicRequest.releaseResponse(httpPost, httpResponse);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    MusicRequest.releaseResponse(httpPost, (HttpResponse) null);
                    throw th;
                }
                try {
                    if (false) { throw (InterruptedException) null; }
                    String extractToken = extractToken(httpPost, httpResponse);
                    MusicRequest.releaseResponse(httpPost, httpResponse);
                    return extractToken;
                } catch (IOException e) {
                    Log.w("MusicCast", "Unable to fetch cast token from server!", e);
                    MusicRequest.releaseResponse(httpPost, httpResponse);
                    return null;
                } catch (InterruptedException e) {
                    Log.w("MusicCast", "Unable to fetch cast token from server!", e);
                    MusicRequest.releaseResponse(httpPost, httpResponse);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                str = remoteEndpointId;
            }
        } catch (UnsupportedEncodingException e5) {
            Log.w("MusicCast", "Could not encode params -- should not happen!", e5);
            return null;
        }
        throw new AssertionError("Unreachable");
    }

    @Override // com.google.android.music.cast.CastTokenClient
    public void release() {
        MusicPreferences.releaseMusicPreferences(this.mPreferencesHolder);
        this.mContext.unregisterReceiver(this.mAccountChangeReceiver);
    }

    private boolean isLogVerbose() {
        return this.mMusicPreferences.isLogFilesEnabled();
    }

    @Override // android.os.Handler
    public synchronized void handleMessage(Message msg) {
        if (msg.what == 1) {
            handleGetFreshToken((GetFreshTokenRequest) msg.obj);
        }
    }

    private void handleGetFreshToken(GetFreshTokenRequest request) {
        request.mFuture.set(getFreshCastToken(request.mRemoteEndpointType, request.mRemoteEndpointId, request.mUseRemoteEndpointIdAsHostDeviceId));
    }
}
