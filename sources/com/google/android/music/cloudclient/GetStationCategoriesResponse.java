package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetStationCategoriesResponse extends GenericJson {
    @Key("root")
    public StationCategoryJson mResponse;
}
