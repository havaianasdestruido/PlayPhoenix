package com.google.android.music.youtube;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.log.Log;
import com.google.android.youtube.player.YouTubeStandalonePlayer;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class YouTubeUtils {
    private static final Pattern YOUTUBE_VIDEO_PATTERN = Pattern.compile("^http[s]?://www.youtube.com/v/([^\\?]+)\\?.*");
    public static final String YOUTUBE_FORMAT_SHOCKWAVE_FLASH_STRING = String.valueOf(5);

    public static List<YouTubeVideo> searchForMatchingVideos(String query, int startIndex, int maxResults) {
        String entityUtils;
        JSONArray entries;
        ArrayList arrayList = new ArrayList();
        try {
            URLEncoder.encode(query, "utf-8");
            String uri = Uri.parse("https://gdata.youtube.com/feeds/api/videos").buildUpon().appendQueryParameter("q", query).appendQueryParameter("alt", "json").appendQueryParameter("format", YOUTUBE_FORMAT_SHOCKWAVE_FLASH_STRING).appendQueryParameter("v", TrackJson.MEDIA_TYPE_PODCAST_EPISODE).appendQueryParameter("key", "AI39si7E6CHtSMfmqL04cFEUgotVb0C6eozj6Nb9M4EsFxZ-hCKWVwpFfRemzEQ0o8pTlkW_U6d6lF23MY1etGLlY18QkfBDeA").appendQueryParameter("orderby", "relevance").appendQueryParameter("start-index", String.valueOf(startIndex)).appendQueryParameter("max-results", String.valueOf(maxResults)).appendQueryParameter("fields", "entry(author,yt:statistics,yt:hd,media:group(media:content,media:title,media:thumbnail))").build().toString();
            try {
                BasicHttpParams basicHttpParams = new BasicHttpParams();
                basicHttpParams.setParameter("http.protocol.handle-redirects", Boolean.TRUE);
                HttpConnectionParams.setConnectionTimeout(basicHttpParams, 10000);
                HttpConnectionParams.setSoTimeout(basicHttpParams, 10000);
                HttpResponse execute = new DefaultHttpClient(basicHttpParams).execute(new HttpGet(uri));
                StatusLine statusLine = execute.getStatusLine();
                if (statusLine != null && statusLine.getStatusCode() == 200 && (entityUtils = EntityUtils.toString(execute.getEntity())) != null && (entries = getEntries(entityUtils)) != null) {
                    parseEntries(entries, arrayList);
                }
            } catch (IOException e) {
                String valueOf = String.valueOf(e.toString());
                Log.v("YouTubeUtils", valueOf.length() != 0 ? "Error querying YouTube gdata API.  ".concat(valueOf) : new String("Error querying YouTube gdata API.  "));
            } catch (JSONException e2) {
                String valueOf2 = String.valueOf(e2.toString());
                Log.v("YouTubeUtils", valueOf2.length() != 0 ? "Error in JSON.  ".concat(valueOf2) : new String("Error in JSON.  "));
            }
            return arrayList;
        } catch (UnsupportedEncodingException e3) {
            Log.e("YouTubeUtils", "Unsupported encoding");
            return arrayList;
        }
    }

    static JSONArray getEntries(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString).getJSONObject("feed");
        if (!jSONObject.has("entry")) {
            return null;
        }
        return jSONObject.getJSONArray("entry");
    }

    static void parseEntries(JSONArray entries, List<YouTubeVideo> videos) throws JSONException {
        for (int i = 0; i < entries.length(); i++) {
            YouTubeVideo youTubeVideo = new YouTubeVideo(entries.getJSONObject(i));
            if (!youTubeVideo.parse()) {
                Log.i("YouTubeUtils", "Error parsing entry in YouTube feed.");
            } else {
                videos.add(youTubeVideo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getVideoId(String videoUrl) {
        Matcher matcher = YOUTUBE_VIDEO_PATTERN.matcher(videoUrl.trim());
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    public static String formatDurationSeconds(Context context, int durationSeconds) {
        int i = durationSeconds / 60;
        int i2 = i / 60;
        if (i2 > 0) {
            i %= 60;
        }
        int i3 = durationSeconds % 60;
        if (i2 > 0) {
            context.getString(R.string.youtube_video_duration_hms);
            return String.format(context.getString(R.string.youtube_video_duration_hms), Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(i3));
        }
        context.getString(R.string.youtube_video_duration_ms);
        return String.format(context.getString(R.string.youtube_video_duration_ms), Integer.valueOf(i), Integer.valueOf(i3));
    }

    public static void startVideo(Activity activity, String videoId, String accountName, int startTimeMs) {
        if (TextUtils.isEmpty(videoId)) {
            Log.e("YouTubeUtils", "Failed to load video id");
            return;
        }
        Factory.getMusicEventLogger(activity).logYouTubeVideoViewed(videoId);
        Intent startVideoIntent = getStartVideoIntent(activity, videoId, startTimeMs);
        startVideoIntent.putExtra("google_account_name", accountName);
        Log.i("YouTubeUtils", String.format("Start video: videoId=%s account=%s startTimeMs=%s", videoId, accountName, Integer.valueOf(startTimeMs)));
        activity.startActivityForResult(startVideoIntent, 1000);
    }

    private static Intent getStartVideoIntent(Activity activity, String videoId, int startTimeMs) {
        return YouTubeStandalonePlayer.createVideoIntent(activity, "AIzaSyCQ8d_gKWCBARS-s47D9rCG9QtnNxxSz-I", videoId, startTimeMs, true, false);
    }

    public static boolean canStartVideo(Context context) {
        boolean z;
        boolean z2 = context.getPackageManager().resolveActivity(new Intent("com.google.android.youtube.api.StandalonePlayerActivity.START"), 65536) != null;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.google.android.youtube", 0);
            if (applicationInfo == null) {
                z = false;
            } else {
                z = applicationInfo.enabled;
            }
        } catch (PackageManager.NameNotFoundException e) {
            z = false;
        }
        return z && z2;
    }
}
