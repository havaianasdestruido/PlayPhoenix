package com.google.android.music.cloudclient;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class YoutubeVideoJson extends GenericJson {
    @Key("id")
    public String mId;
    @Key("thumbnails")
    public List<ImageRefJson> mThumbnails;
    @Key("title")
    public String mTitle;
    @Key("uploader")
    public String mUploader;
}
