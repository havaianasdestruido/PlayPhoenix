package com.google.android.music.cloudclient;

import com.google.android.music.sync.google.model.SyncablePlaylist;
import com.google.android.music.sync.google.model.Track;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class ExploreEntityJson extends GenericJson {
    @Key("album")
    public AlbumJson mAlbum;
    @Key("playlist")
    public SyncablePlaylist mPlaylist;
    @Key("track")
    public Track mTrack;
}
