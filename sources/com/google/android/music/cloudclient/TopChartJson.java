package com.google.android.music.cloudclient;

import com.google.android.music.sync.google.model.Track;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class TopChartJson extends GenericJson {
    @Key("albums")
    public List<AlbumJson> mAlbums;
    @Key("tracks")
    public List<Track> mTracks;

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        List<Track> list = this.mTracks;
        boolean z = list == null || list.isEmpty();
        List<AlbumJson> list2 = this.mAlbums;
        return z && (list2 == null || list2.isEmpty());
    }
}
