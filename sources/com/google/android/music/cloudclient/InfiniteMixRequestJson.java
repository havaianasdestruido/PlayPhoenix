package com.google.android.music.cloudclient;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class InfiniteMixRequestJson extends GenericJson {
    @Key("numEntries")
    public int mNumEntries;
    @Key("recentlyPlayed")
    public List<RecentlyPlayedEntryJson> mRecentlyPlayed;
    @Key("seedId")
    public String mSeedId;
    @Key("seedType")
    public int mSeedType;

    public static byte[] serialize(RemoteTrackId seedId, int maxEntries, List<RemoteTrackId> recentlyPlayed) throws IOException {
        InfiniteMixRequestJson infiniteMixRequestJson = new InfiniteMixRequestJson();
        infiniteMixRequestJson.mSeedId = seedId.getRemoteId();
        infiniteMixRequestJson.mSeedType = RemoteTrackId.trackIdTypeToServerType(seedId.getType());
        infiniteMixRequestJson.mRecentlyPlayed = new LinkedList();
        infiniteMixRequestJson.mNumEntries = maxEntries;
        for (RemoteTrackId remoteTrackId : recentlyPlayed) {
            RecentlyPlayedEntryJson recentlyPlayedEntryJson = new RecentlyPlayedEntryJson();
            recentlyPlayedEntryJson.mId = remoteTrackId.getRemoteId();
            recentlyPlayedEntryJson.mType = RemoteTrackId.trackIdTypeToServerType(remoteTrackId.getType());
            infiniteMixRequestJson.mRecentlyPlayed.add(recentlyPlayedEntryJson);
        }
        return LegacyJsonUtils.toJsonByteArray(infiniteMixRequestJson);
    }
}
