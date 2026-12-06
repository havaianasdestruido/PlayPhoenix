package com.google.android.music.cloudclient;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class RecordUserActivityRequestJson extends GenericJson {
    @Key("clientTimeMillis")
    public long mClientTimeMillis;
    @Key("events")
    public List<ActivityEventJson> mEvents = new ArrayList();

    public static byte[] serialize(List<ActivityEventJson> activityEvents) throws IOException {
        RecordUserActivityRequestJson recordUserActivityRequestJson = new RecordUserActivityRequestJson();
        for (ActivityEventJson activityEventJson : activityEvents) {
            recordUserActivityRequestJson.mEvents.add(activityEventJson);
        }
        recordUserActivityRequestJson.mClientTimeMillis = System.currentTimeMillis();
        return LegacyJsonUtils.toJsonByteArray(recordUserActivityRequestJson);
    }
}
