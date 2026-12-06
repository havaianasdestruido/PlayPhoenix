package com.google.android.music;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import java.io.IOException;
import java.io.InputStream;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SharePreviewResponse extends GenericJson {
    public static final String TAG = "SharePreviewResponse";
    @Key("externalId")
    public String mExternalId;
    @Key("url")
    public String mUrl;

    public static SharePreviewResponse parseFromJsonInputStream(InputStream in) throws IOException {
        return (SharePreviewResponse) LegacyJsonUtils.parseFromJsonInputStream(SharePreviewResponse.class, in);
    }

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        return "externalId=" + this.mExternalId + " url=";
    }
}
