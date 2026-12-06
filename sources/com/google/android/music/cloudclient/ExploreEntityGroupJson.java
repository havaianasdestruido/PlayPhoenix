package com.google.android.music.cloudclient;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class ExploreEntityGroupJson extends GenericJson {
    @Key("description")
    public String mDescription;
    @Key("entities")
    public List<ExploreEntityJson> mEntities;
    public long mId;
    @Key("title")
    public String mTitle;
}
