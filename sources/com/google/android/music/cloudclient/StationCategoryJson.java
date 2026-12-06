package com.google.android.music.cloudclient;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class StationCategoryJson extends GenericJson {
    @Key("display_name")
    public String mDisplayName;
    @Key("id")
    public String mId;
    @Key("subcategories")
    public List<StationCategoryJson> mSubCategories;

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        List<StationCategoryJson> list = this.mSubCategories;
        return list == null || list.isEmpty();
    }

    public boolean isShortResponse() {
        return this.mSubCategories.size() == 1;
    }
}
