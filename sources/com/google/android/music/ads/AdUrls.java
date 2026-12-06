package com.google.android.music.ads;

import android.content.Context;
import android.net.Uri;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.doubleclick.PublisherAdRequest;
import com.google.android.gsf.Gservices;
import com.google.android.music.utils.ConfigUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AdUrls {

    /* loaded from: classes.dex */
    public static class ImaCustParamsBuilder {
        private ArrayMap<String, String> params = new ArrayMap<>();

        public ImaCustParamsBuilder addKeyValue(String key, String value) {
            if (TextUtils.isEmpty(key) || TextUtils.isEmpty(value)) {
                return this;
            }
            this.params.put(key, value);
            return this;
        }

        public ImaCustParamsBuilder addJson(String json) throws JSONException {
            if (TextUtils.isEmpty(json)) {
                Log.w("AdUrls", "Attempted to add empty custom targeting JSON");
                return this;
            }
            JSONObject jSONObject = new JSONObject(json);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String valueOf = String.valueOf(keys.next());
                addKeyValue(valueOf, jSONObject.getString(valueOf));
            }
            return this;
        }

        public String buildQueryParam() {
            Uri.Builder builder = new Uri.Builder();
            for (Map.Entry<String, String> entry : this.params.entrySet()) {
                builder.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            return builder.build().getEncodedQuery();
        }
    }

    public static String getVideoAdTagUrl(Context context, boolean isTablet) {
        return getAdTagUrl(context, isTablet, "video");
    }

    public static String getAudioAdTagUrl(Context context, boolean isTablet) {
        return getAdTagUrl(context, isTablet, "audio");
    }

    private static String getAdTagUrl(Context context, boolean isTablet, String adMediaType) {
        String str;
        if (Gservices.getBoolean(context.getContentResolver(), "music_use_test_ad_network", false)) {
            str = "57433053";
        } else if (TextUtils.isEmpty(ConfigUtils.getCustomAdUnitId())) {
            str = "14588645";
        } else {
            str = ConfigUtils.getCustomAdUnitId();
        }
        return String.format("http://pubads.g.doubleclick.net/gampad/ads?sz=%s&iu=%s&ciu_szs=300x250&impl=s&gdfp_req=1&env=vp&output=xml_vast2&unviewed_position_start=1&url=[referrer_url]&description_url=http%%3A%%2F%%2Fplay.google.com%%2Fmusic%%2F&correlator=[timestamp]", isTablet ? "640x480" : "400x300", String.format("/%s/GPM/gpm//%s//%s", str, isTablet ? "tablet" : "mobile", adMediaType));
    }

    public static void addCustomTargetingToAdRequest(String customTargetingJson, PublisherAdRequest.Builder adRequest) {
        if (TextUtils.isEmpty(customTargetingJson)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(customTargetingJson);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String valueOf = String.valueOf(keys.next());
                adRequest.addCustomTargeting(valueOf, jSONObject.getString(valueOf));
            }
        } catch (JSONException e) {
            Log.e("AdUrls", "Unable to parse custom target json", e);
        }
    }

    public static void addSituationIdToAdRequest(String situationId, PublisherAdRequest.Builder adRequest) {
        if (TextUtils.isEmpty(situationId)) {
            return;
        }
        adRequest.addCustomTargeting("sitid", situationId);
    }

    public static void addStationIdToAdRequest(String stationId, PublisherAdRequest.Builder adRequest) {
        if (TextUtils.isEmpty(stationId)) {
            return;
        }
        adRequest.addCustomTargeting("staid", stationId);
    }

    public static void addContentCategoryToAdRequest(String contentCategory, PublisherAdRequest.Builder adRequest) {
        if (TextUtils.isEmpty(contentCategory)) {
            return;
        }
        adRequest.addCustomTargeting("kw", contentCategory);
    }
}
