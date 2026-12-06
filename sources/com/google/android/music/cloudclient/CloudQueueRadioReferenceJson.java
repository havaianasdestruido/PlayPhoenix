package com.google.android.music.cloudclient;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class CloudQueueRadioReferenceJson extends GenericJson {
    @Key("id")
    public String mId;
    @Key("seeds")
    public List<CloudQueueRadioSeedJson> mSeeds;
}
