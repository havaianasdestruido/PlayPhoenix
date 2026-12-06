package com.google.android.music.sharedpreview;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import java.io.IOException;
import java.io.InputStream;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class PreviewResponse extends GenericJson implements JsonResponse {
    @Key("nextPlayType")
    public String mNextPlayType;
    @Key("playType")
    public String mPlayType;
    @Key("url")
    public String mUrl;
    @Key("previewDurationMillis")
    public int mPreviewDurationMillis = 0;
    @Key("durationMillis")
    public int mDurationMillis = 0;

    public static PreviewResponse parseFromJsonInputStream(InputStream in) throws IOException {
        return (PreviewResponse) LegacyJsonUtils.parseFromJsonInputStream(PreviewResponse.class, in);
    }

    public static int convertPreviewType(String previewType) {
        if (previewType == null) {
            return 1;
        }
        if (previewType.equalsIgnoreCase("90SP")) {
            return 2;
        }
        if (previewType.equalsIgnoreCase("30SP")) {
            return 3;
        }
        if (previewType.equalsIgnoreCase("FULL")) {
        }
        return 1;
    }

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        return "mPreviewDurationMillis=" + this.mPreviewDurationMillis + " mDurationMillis=" + this.mDurationMillis + " mPlayType=" + this.mPlayType + " mNextPlayType" + this.mNextPlayType + " mUrl=" + this.mUrl;
    }
}
