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
public class ConfigEntryFeed extends GenericJson implements MusicQueueableSyncEntity.Feed<ConfigEntry> {
    @Key("data")
    public ConfigEntryListData configEntryListData;

    /* loaded from: classes.dex */
    public static class ConfigEntryListData extends GenericJson {
        @Key("entries")
        public List<ConfigEntry> items = new ArrayList();
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity.Feed
    public List<ConfigEntry> getItemList() {
        ConfigEntryListData configEntryListData = this.configEntryListData;
        if (configEntryListData == null) {
            return null;
        }
        return configEntryListData.items;
    }

    public MusicUrl getUrl(Context context) {
        return MusicUrl.forConfigEntriesFeed(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity.Feed
    public String getNextPageToken() {
        return null;
    }

    public static ConfigEntryFeed parseFromJsonInputStream(InputStream in) throws IOException {
        return (ConfigEntryFeed) LegacyJsonUtils.parseFromJsonInputStream(ConfigEntryFeed.class, in);
    }
}
