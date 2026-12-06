package com.google.android.music.sync.google.model;

import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class EndpointListJson extends GenericJson {
    @Key("endpoints")
    public List<EndpointJson> mEndpoints = new ArrayList();

    /* loaded from: classes.dex */
    public static class EndpointJson extends GenericJson {
        @Key("name")
        public String mName;
        @Key("url")
        public String mUrl;
    }
}
