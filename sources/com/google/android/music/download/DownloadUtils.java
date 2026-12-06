package com.google.android.music.download;

import android.content.Context;
import com.google.android.music.Factory;
import com.google.android.music.log.Log;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.Store;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.common.collect.ImmutableMap;
import org.apache.http.Header;
import org.apache.http.HttpResponse;

/* loaded from: classes.dex */
public class DownloadUtils {
    private static long DELAY_PURGE_MS = 30000;
    public static final ImmutableMap<String, String> MimeToExtensionMap = new ImmutableMap.Builder().put("audio/mpeg", "mp3").put("audio/mp3", "mp3").put("audio/aac", "aac").put("audio/ogg", "ogg").put("audio/mp4", "m4a").put("audio/x-wav", "wav").put("audio/x-ms-wma", "wma").put("audio/flac", "flac").put("audio/x-matroska", "mka").put("image/jpeg", "jpg").put("image/png", "png").put("image/webp", "webp").build();
    public static final ImmutableMap<String, String> ExtensionToMimeMap = new ImmutableMap.Builder().put("mp3", "audio/mpeg").put("aac", "audio/aac").put("ogg", "audio/ogg").put("m4a", "audio/mp4").put("wav", "audio/x-wav").put("wma", "audio/x-ms-wma").put("flac", "audio/flac").put("mka", "audio/x-matroska").put("jpg", "image/jpeg").put("png", "image/png").put("webp", "image/webp").build();

    public static void purgeNautilusTrackByLocalId(final Context context, final ContentIdentifier id) {
        if (id.isNautilusDomain() || id.isDefaultDomain()) {
            AsyncWorkers.getBackendServiceWorker().postDelayed(new Runnable() { // from class: com.google.android.music.download.DownloadUtils.1
                @Override // java.lang.Runnable
                public void run() {
                    Store.getInstance(context).purgeNautilusTrackByLocalId(context, id.getId());
                }
            }, DELAY_PURGE_MS);
        } else {
            Log.w("DownloadUtils", "Purge request for track not in Nautilus or Default domain");
        }
    }

    public static boolean isStreamingAvailable(Context context) {
        Object obj = new Object();
        try {
            return isStreamingAvailable(context, MusicPreferences.getMusicPreferences(context, obj).isStreamOnlyOnWifi(), false);
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public static boolean isStreamingAvailable(Context context, boolean streamOnWifiOnly, boolean requireSignup) {
        boolean isConnected;
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        boolean z = false;
        if (requireSignup) {
            try {
                if (!musicPreferences.isMusicServiceUser()) {
                    return false;
                }
            } finally {
                MusicPreferences.releaseMusicPreferences(obj);
            }
        }
        NetworkConnectivityMonitor networkConnectivityMonitor = Factory.getNetworkConnectivityMonitor(context);
        if (streamOnWifiOnly) {
            isConnected = networkConnectivityMonitor.isUnmeteredWifiOrEthernetConnected();
        } else {
            isConnected = networkConnectivityMonitor.isConnected();
        }
        if (isConnected) {
            if (musicPreferences.hasStreamingAccount()) {
                z = true;
            }
        }
        return z;
    }

    public static String parseContentType(HttpResponse response) {
        Header[] headers = response.getHeaders("Content-Type");
        if (headers != null && headers.length != 0) {
            return headers[0].getValue().split(";")[0].trim();
        }
        return null;
    }

    public static int requestedAudioQualityToLocalCopyQuality(int requested) {
        if (requested != 0) {
            if (requested != 1) {
                if (requested == 2 || requested == 3) {
                    return 3;
                }
                StringBuilder sb = new StringBuilder(46);
                sb.append("Got unsupported requested quality: ");
                sb.append(requested);
                throw new IllegalArgumentException(sb.toString());
            }
            return 2;
        }
        return 1;
    }

    public static int getCurrentRequestedQuality(MusicPreferences musicPreferences, NetworkConnectivityMonitor networkConnectivityMonitor) {
        if (networkConnectivityMonitor.isUnmeteredWifiOrEthernetConnected()) {
            return musicPreferences.getStreamWifiQuality();
        }
        return musicPreferences.getStreamMobileQuality();
    }
}
