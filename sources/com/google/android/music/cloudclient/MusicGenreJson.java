package com.google.android.music.cloudclient;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class MusicGenreJson extends GenericJson {
    @Key("children")
    public List<String> mChildren;
    @Key("id")
    public String mId;
    @Key("images")
    public List<ImageRefJson> mImages;
    @Key("name")
    public String mName;
    @Key("parentId")
    public String mParentId;
}
