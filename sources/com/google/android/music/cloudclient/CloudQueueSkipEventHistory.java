package com.google.android.music.cloudclient;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class CloudQueueSkipEventHistory extends GenericJson {
    @Key("skipEvents")
    public List<SkipEvent> mSkipEvents;
}
