package com.google.android.music.cloudclient;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class TabJson extends GenericJson {
    @Key("data_status")
    public String mDataStatus;
    @Key("groups")
    public List<ExploreEntityGroupJson> mGroups;
    @Key("tab_type")
    public String mTabType;
}
