package com.google.android.music.sync.google.model;

import android.content.Context;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.sync.google.model.MusicQueueableSyncEntity;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SyncablePlaylistFeed extends GenericJson implements MusicQueueableSyncEntity.Feed<SyncablePlaylist> {
    @Key("apiVersion")
    public String apiVersion;
    @Key("nextPageToken")
    public String nextPageToken;
    @Key("data")
    public PlaylistListData playlistListData;

    /* loaded from: classes.dex */
    public static class PlaylistListData extends GenericJson {
        @Key("items")
        public List<SyncablePlaylist> items = new ArrayList();
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity.Feed
    public List<SyncablePlaylist> getItemList() {
        PlaylistListData playlistListData = this.playlistListData;
        if (playlistListData == null) {
            return null;
        }
        return playlistListData.items;
    }

    public MusicUrl getUrl(Context context) {
        return MusicUrl.forPlaylistsFeed(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity.Feed
    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public static SyncablePlaylistFeed parseFromJsonInputStream(InputStream in) throws IOException {
        return (SyncablePlaylistFeed) LegacyJsonUtils.parseFromJsonInputStream(SyncablePlaylistFeed.class, in);
    }
}
