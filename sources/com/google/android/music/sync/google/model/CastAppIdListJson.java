package com.google.android.music.sync.google.model;

import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class CastAppIdListJson extends GenericJson {
    @Key("castAppIds")
    public List<CastAppIdJson> mCastAppIds = new ArrayList();

    /* loaded from: classes.dex */
    public static class CastAppIdJson extends GenericJson {
        @Key("castAppId")
        public String mCastAppId;
        @Key("name")
        public String mName;
    }
}
