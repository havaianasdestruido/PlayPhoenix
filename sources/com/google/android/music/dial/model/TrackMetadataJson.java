package com.google.android.music.dial.model;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class TrackMetadataJson extends GenericJson {
    @Key("albumArtUrl")
    public String mAlbumArtUrl;
    @Key("albumArtist")
    public String mAlbumArtist;
    @Key("albumTitle")
    public String mAlbumTitle;
    @Key("contentType")
    public String mContentType;
    @Key("durationMillis")
    public long mDurationMillis;
    @Key("trackArtist")
    public String mTrackArtist;
    @Key("trackTitle")
    public String mTrackTitle;
    @Key("trackUrl")
    public String mTrackUrl;
}
