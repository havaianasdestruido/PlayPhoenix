package com.google.android.music.cloudclient;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class ListenNowRecommendationsJson extends GenericJson {
    @Key("listennow_items")
    public List<ListenNowItemJson> mListenNowItems;
}
