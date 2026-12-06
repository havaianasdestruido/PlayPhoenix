package com.google.android.music.cloudclient;

import com.google.android.music.sync.google.model.Track;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class AlbumJson extends GenericJson {
    @Key("albumArtRef")
    public String mAlbumArtRef;
    @Key("albumArtist")
    public String mAlbumArtist;
    @Key("explicitType")
    public int mAlbumExplicitType;
    @Key("albumId")
    public String mAlbumId;
    @Key("artist")
    public String mArtist;
    @Key("artistId")
    public List<String> mArtistId;
    @Key("artist_images")
    public List<ImageRefJson> mArtistImages;
    @Key("creationTimestamp")
    public long mCreationTimestamp;
    @Key("description")
    public String mDescription;
    @Key("description_attribution")
    public DescriptionAttribution mDescriptionAttribution;
    @Key("isCompilation")
    public boolean mIsCompilation;
    @Key("lastTimePlayed")
    public long mLastTimePlayed;
    @Key("name")
    public String mName;
    @Key("trackCount")
    public int mTrackCount;
    @Key("tracks")
    public List<Track> mTracks;
    @Key("year")
    public int mYear;

    /* loaded from: classes.dex */
    public static class DescriptionAttribution extends GenericJson {
        @Key("license_title")
        public String mLicenseTitle;
        @Key("license_url")
        public String mLicenseUrl;
        @Key("source_title")
        public String mSourceTitle;
        @Key("source_url")
        public String mSourceUrl;
    }
}
