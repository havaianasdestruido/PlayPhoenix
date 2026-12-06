package com.google.android.music.cloudclient;

import com.google.android.music.Feature;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetSituationTreeRequest extends GenericJson {
    public static final int SITUATION_TYPE_MUSIC = 1;
    public static final int SITUATION_TYPE_PODCAST = 2;
    public static final int SITUATION_TYPE_UNKNOWN = 0;
    @Key("requestSignals")
    public RequestSignals mRequestSignals;
    @Key("situationId")
    public String mSituationId;
    @Key("situationType")
    public List<Integer> mSituationType;

    public static byte[] serialize(int timeZoneOffsetSecs, String situationId) throws IOException {
        GetSituationTreeRequest getSituationTreeRequest = new GetSituationTreeRequest();
        RequestSignals requestSignals = new RequestSignals();
        getSituationTreeRequest.mRequestSignals = requestSignals;
        requestSignals.mTimeZoneOffsetSecs = timeZoneOffsetSecs;
        getSituationTreeRequest.mSituationId = situationId;
        getSituationTreeRequest.mSituationType = Feature.get().isPodcastsEnabled() ? ImmutableList.of(1, 2) : ImmutableList.of(1);
        return LegacyJsonUtils.toJsonByteArray(getSituationTreeRequest);
    }
}
