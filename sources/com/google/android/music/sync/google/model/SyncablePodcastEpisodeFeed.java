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
public class SyncablePodcastEpisodeFeed extends GenericJson implements MusicQueueableSyncEntity.Feed<SyncablePodcastEpisode> {
    @Key("nextPageToken")
    public String nextPageToken;
    @Key("data")
    public PodcastEpisodeListData podcastEpisodeListData;

    /* loaded from: classes.dex */
    public static class PodcastEpisodeListData extends GenericJson {
        @Key("items")
        public List<SyncablePodcastEpisode> items = new ArrayList();
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity.Feed
    public List<SyncablePodcastEpisode> getItemList() {
        PodcastEpisodeListData podcastEpisodeListData = this.podcastEpisodeListData;
        if (podcastEpisodeListData == null) {
            return null;
        }
        return podcastEpisodeListData.items;
    }

    public MusicUrl getUrl(Context context) {
        return MusicUrl.forPodcastEpisodeFeed(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity.Feed
    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public static SyncablePodcastEpisodeFeed parseFromJsonInputStream(InputStream in) throws IOException {
        return (SyncablePodcastEpisodeFeed) LegacyJsonUtils.parseFromJsonInputStream(SyncablePodcastEpisodeFeed.class, in);
    }
}
