package com.google.android.music.sharedpreview;

import android.content.Context;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.MusicRequest;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.DebugUtils;
import com.google.common.io.ByteStreams;
import com.google.common.io.Closeables;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpRequestBase;

/* loaded from: classes2.dex */
public class SharedPreviewClient {
    private final Context mContext;
    private final MusicHttpClient mHttpClient;
    private final MusicPreferences mMusicPreferences;
    private final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private final boolean mLogHttp = DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP);

    public SharedPreviewClient(Context context) {
        this.mContext = context;
        this.mHttpClient = Factory.getSharedMusicHttpClient(context);
        this.mMusicPreferences = MusicPreferences.getMusicPreferences(context, this);
    }

    public PreviewResponse getPreviewResponse(String url) {
        JsonResponse response = getResponse(url, true);
        if (response == null) {
            Log.w("SharedPreviewClient", "Failed to gret preview response");
            return null;
        } else if (!(response instanceof PreviewResponse)) {
            Log.w("SharedPreviewClient", "Received wrong response");
            return null;
        } else {
            return (PreviewResponse) response;
        }
    }

    public JsonResponse getMetaDataResponse(String url) {
        return getResponse(url, false);
    }

    public JsonResponse getResponse(String url, boolean isStreaming) {
        JsonResponse jsonResponse;
        try {
            HttpRequestBase httpGet = new HttpGet(String.valueOf(url).concat("&o=json&u=0"));
            HttpResponse sendRequest = new MusicRequest(this.mContext, this.mMusicPreferences).sendRequest(httpGet, this.mHttpClient);
            InputStream content = sendRequest.getEntity().getContent();
            try {
                if (isStreaming) {
                    jsonResponse = PreviewResponse.parseFromJsonInputStream(content);
                } else {
                    byte[] byteArray = ByteStreams.toByteArray(content);
                    if (this.mLogHttp) {
                        String str = DebugUtils.HTTP_TAG;
                        String valueOf = String.valueOf(new String(byteArray, "UTF-8"));
                        Log.d(str, valueOf.length() != 0 ? "Response: ".concat(valueOf) : new String("Response: "));
                    }
                    Closeables.closeQuietly(content);
                    try {
                        content = new ByteArrayInputStream(byteArray);
                        SharedAlbumResponse parseFromJsonInputStream = SharedAlbumResponse.parseFromJsonInputStream(content);
                        if (parseFromJsonInputStream.mAlbumArtist != null) {
                            jsonResponse = parseFromJsonInputStream;
                        } else {
                            if (this.LOGV) {
                                Log.d("SharedPreviewClient", "Try to parse as shared song");
                            }
                            Closeables.closeQuietly(content);
                            content = new ByteArrayInputStream(byteArray);
                            jsonResponse = SharedSongResponse.parseFromJsonInputStream(content);
                        }
                    } catch (Throwable th) {
                        th = th;
                        content = null;
                        Closeables.closeQuietly(content);
                        MusicRequest.releaseResponse(httpGet, sendRequest);
                        throw th;
                    }
                }
                if (this.LOGV) {
                    String valueOf2 = String.valueOf(jsonResponse);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 13);
                    sb.append("jsonResponse=");
                    sb.append(valueOf2);
                    Log.d("SharedPreviewClient", sb.toString());
                }
                Closeables.closeQuietly(content);
                MusicRequest.releaseResponse(httpGet, sendRequest);
                return jsonResponse;
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
            }
        } catch (IOException e) {
            Log.e("SharedPreviewClient", "Exception: ", e);
            return null;
        } catch (InterruptedException e2) {
            Log.e("SharedPreviewClient", "Exception: ", e2);
            return null;
        }
        return null;
    }
}
