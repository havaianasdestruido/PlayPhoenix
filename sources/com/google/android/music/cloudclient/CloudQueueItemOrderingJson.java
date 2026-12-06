package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class CloudQueueItemOrderingJson extends GenericJson {
    @Key("itemId")
    public String mItemId;
    @Key("precedingItemId")
    public String mPrecedingItemId;
}
