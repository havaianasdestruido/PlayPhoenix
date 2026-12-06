package com.google.android.music.cloudclient;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetSharedPlaylistEntriesRequestJson extends GenericJson {
    @Key("entries")
    public List<Entry> mEntries = new ArrayList();
    @Key("includeDeleted")
    public boolean mIncludeDeleted;

    /* loaded from: classes.dex */
    public static class Entry extends GenericJson {
        @Key("maxResults")
        public int mMaxResults;
        @Key("shareToken")
        public String mSharePlaylistToken;
        @Key("startToken")
        public String mStartToken;
        @Key("updatedMin")
        public long mUpdateMin;
    }

    public static byte[] serialize(String sharedToken, int maxEntries, String continuationToken, long updateMin) throws IOException {
        GetSharedPlaylistEntriesRequestJson getSharedPlaylistEntriesRequestJson = new GetSharedPlaylistEntriesRequestJson();
        Entry entry = new Entry();
        entry.mSharePlaylistToken = sharedToken;
        entry.mMaxResults = maxEntries;
        entry.mStartToken = continuationToken;
        entry.mUpdateMin = updateMin;
        getSharedPlaylistEntriesRequestJson.mEntries.add(entry);
        return LegacyJsonUtils.toJsonByteArray(getSharedPlaylistEntriesRequestJson);
    }
}
