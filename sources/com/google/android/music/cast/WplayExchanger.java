package com.google.android.music.cast;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.cast.WplayResponse;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.cloudclient.WoodstockStreamResponseJson;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;
import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* loaded from: classes.dex */
public class WplayExchanger {
    private final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CAST);
    private Context mContext;
    private MusicHttpClient mHttpClient;

    public WplayExchanger(MusicHttpClient httpClient, Context context) {
        Preconditions.checkNotNull(httpClient);
        Preconditions.checkNotNull(context);
        this.mHttpClient = httpClient;
        this.mContext = context;
    }

    public WplayResponse makeWplayRequest(String castToken, String wplayUrl) throws IOException {
        Preconditions.checkArgument(!TextUtils.isEmpty(castToken));
        Preconditions.checkArgument(!TextUtils.isEmpty(wplayUrl));
        int i = Gservices.getInt(this.mContext.getContentResolver(), "music_wplay_exchanger_http_connection_timeout_millis", 5000);
        int i2 = Gservices.getInt(this.mContext.getContentResolver(), "music_wplay_exchanger_http_socket_timeout_millis", 5000);
        HttpUriRequest httpGet = new HttpGet(wplayUrl);
        HttpParams params = httpGet.getParams();
        HttpConnectionParams.setConnectionTimeout(params, i);
        HttpConnectionParams.setSoTimeout(params, i2);
        String valueOf = String.valueOf(castToken);
        httpGet.addHeader("Authorization", valueOf.length() != 0 ? "playon=".concat(valueOf) : new String("playon="));
        if (this.LOGV) {
            Log.v("WplayExchanger", String.format("Making /wplay request: %s", wplayUrl));
        }
        HttpResponse execute = this.mHttpClient.execute(httpGet);
        StatusLine statusLine = execute.getStatusLine();
        if (statusLine == null) {
            throw new IOException("Error making /wplay request");
        }
        WplayResponse.Builder builder = new WplayResponse.Builder();
        int statusCode = statusLine.getStatusCode();
        builder.setResponseCode(statusCode);
        if (statusCode == 200) {
            WoodstockStreamResponseJson parseWoodstockResponse = parseWoodstockResponse(execute);
            if (this.LOGV) {
                Log.v("WplayExchanger", String.format("Received 200 response from /wplay: location=%s, sessionToken=%s, streamAuthId=%s", parseWoodstockResponse.mLocation, parseWoodstockResponse.mSessionToken, parseWoodstockResponse.mStreamAuthId));
            }
            builder.setBandaidUrl(parseWoodstockResponse.mLocation);
            builder.setSessionToken(parseWoodstockResponse.mSessionToken);
            builder.setStreamAuthId(parseWoodstockResponse.mStreamAuthId);
        } else if (statusCode == 401 || statusCode == 403 || statusCode == 404) {
            Header firstHeader = execute.getFirstHeader("X-Rejected-Reason");
            String value = firstHeader == null ? null : firstHeader.getValue();
            Log.w("WplayExchanger", String.format("Received %d response from /wplay: reason=%s", Integer.valueOf(statusCode), value));
            if (value != null) {
                builder.setRejectedReason(value);
            }
        } else {
            Log.e("WplayExchanger", String.format("Received %d response from /wplay", Integer.valueOf(statusCode)));
        }
        return builder.build();
    }

    private WoodstockStreamResponseJson parseWoodstockResponse(HttpResponse httpResponse) throws IOException {
        return (WoodstockStreamResponseJson) LegacyJsonUtils.parseFromJsonInputStream(WoodstockStreamResponseJson.class, httpResponse.getEntity().getContent());
    }
}
