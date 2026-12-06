package com.google.android.music.cloudclient;

import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class RecordUserActivityResponseJson extends GenericJson {
    @Key("eventResults")
    public List<ActivityEventResultJson> mActivityEventResultList = new ArrayList();
}
