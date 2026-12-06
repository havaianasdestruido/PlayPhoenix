package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class WoodstockStreamResponseJson extends GenericJson {
    @Key("location")
    public String mLocation;
    @Key("sessionToken")
    public String mSessionToken;
    @Key("streamAuthId")
    public String mStreamAuthId;
}
