package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class CloudQueueAlbumReferenceJson extends GenericJson {
    @Key("artist")
    public String mArtist;
    @Key("metajamCompactKey")
    public String mMetajamCompactKey;
    @Key("title")
    public String mTitle;
}
