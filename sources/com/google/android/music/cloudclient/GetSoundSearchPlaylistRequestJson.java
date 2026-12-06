package com.google.android.music.cloudclient;

import java.io.IOException;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetSoundSearchPlaylistRequestJson extends GenericJson {
    @Key("num-results")
    public int mNumResults;
    @Key("start-token")
    public String mStartToken;

    public static byte[] serialize(String startToken, int numResults) throws IOException {
        GetSoundSearchPlaylistRequestJson getSoundSearchPlaylistRequestJson = new GetSoundSearchPlaylistRequestJson();
        getSoundSearchPlaylistRequestJson.mStartToken = startToken;
        getSoundSearchPlaylistRequestJson.mNumResults = numResults;
        return LegacyJsonUtils.toJsonByteArray(getSoundSearchPlaylistRequestJson);
    }
}
