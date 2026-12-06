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
public class SyncablePlaylistEntryFeed extends GenericJson implements MusicQueueableSyncEntity.Feed<SyncablePlaylistEntry> {
    @Key("apiVersion")
    public String apiVersion;
    @Key("nextPageToken")
    public String nextPageToken;
    @Key("data")
    public PlaylistEntryListData playlistEntryListData;

    /* loaded from: classes.dex */
    public static class PlaylistEntryListData extends GenericJson {
        @Key("items")
        public List<SyncablePlaylistEntry> items = new ArrayList();
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity.Feed
    public List<SyncablePlaylistEntry> getItemList() {
        PlaylistEntryListData playlistEntryListData = this.playlistEntryListData;
        if (playlistEntryListData == null) {
            return null;
        }
        return playlistEntryListData.items;
    }

    public MusicUrl getUrl(Context context) {
        return MusicUrl.forPlaylistEntriesFeed(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity.Feed
    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public static SyncablePlaylistEntryFeed parseFromJsonInputStream(InputStream in) throws IOException {
        return (SyncablePlaylistEntryFeed) LegacyJsonUtils.parseFromJsonInputStream(SyncablePlaylistEntryFeed.class, in);
    }
}
