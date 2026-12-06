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
public class SyncablePodcastSeriesFeed extends GenericJson implements MusicQueueableSyncEntity.Feed<SyncablePodcastSeries> {
    @Key("nextPageToken")
    public String nextPageToken;
    @Key("data")
    public PodcastSeriesListData podcastSeriesListData;

    /* loaded from: classes.dex */
    public static class PodcastSeriesListData extends GenericJson {
        @Key("items")
        public List<SyncablePodcastSeries> items = new ArrayList();
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity.Feed
    public List<SyncablePodcastSeries> getItemList() {
        PodcastSeriesListData podcastSeriesListData = this.podcastSeriesListData;
        if (podcastSeriesListData == null) {
            return null;
        }
        return podcastSeriesListData.items;
    }

    public MusicUrl getUrl(Context context) {
        return MusicUrl.forPodcastSeriesFeed(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity.Feed
    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public static SyncablePodcastSeriesFeed parseFromJsonInputStream(InputStream in) throws IOException {
        return (SyncablePodcastSeriesFeed) LegacyJsonUtils.parseFromJsonInputStream(SyncablePodcastSeriesFeed.class, in);
    }
}
