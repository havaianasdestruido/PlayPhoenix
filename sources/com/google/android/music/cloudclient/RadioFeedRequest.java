package com.google.android.music.cloudclient;

import android.util.Log;
import com.google.android.music.sync.google.model.RadioSeed;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class RadioFeedRequest extends GenericJson {
    public static final int EXPLICIT_CONTENT_FILTER_VALUE = 2;
    public static final int NO_CONTENT_FILTER_VALUE = 1;
    @Key("mixes")
    public MixRequest mMixes;
    @Key("stations")
    public List<RadioStationRequest> mStations = new ArrayList();
    @Key("contentFilter")
    public int mContentFilter = 1;

    /* loaded from: classes.dex */
    public static class MixRequest extends GenericJson {
        @Key("numEntries")
        public int mNumEntries;
        @Key("numSeeds")
        public int mNumSeeds;
    }

    /* loaded from: classes.dex */
    public static class RadioStationRequest extends GenericJson {
        @Key("numEntries")
        public int mNumEntries;
        @Key("radioId")
        public String mRadioId;
        @Key("searchEntryContext")
        public String mSearchEntryContext;
        @Key("seed")
        public RadioSeed mSeed;
        @Key("sessionToken")
        public String mSessionToken;
        @Key("recentlyPlayed")
        public List<RecentlyPlayedEntryJson> mRecentlyPlayed = new ArrayList();
        @Key("libraryContentOnly")
        public boolean mLibraryContentOnly = false;

        public void setRecentlyPlayedFromMixList(List<RemoteTrackId> in) {
            this.mRecentlyPlayed.clear();
            for (RemoteTrackId remoteTrackId : in) {
                RecentlyPlayedEntryJson recentlyPlayedEntryJson = new RecentlyPlayedEntryJson();
                recentlyPlayedEntryJson.mId = remoteTrackId.getRemoteId();
                recentlyPlayedEntryJson.mType = RemoteTrackId.trackIdTypeToServerType(remoteTrackId.getType());
                this.mRecentlyPlayed.add(recentlyPlayedEntryJson);
            }
        }
    }

    public static byte[] serialize(String radioRemoteId, String sessionToken, int maxEntries, List<RemoteTrackId> recentlyPlayed, int contentFilter, String searchEntryContext, boolean libraryContentOnly) throws IOException {
        int checkContentFilter = checkContentFilter(contentFilter);
        RadioFeedRequest radioFeedRequest = new RadioFeedRequest();
        radioFeedRequest.mContentFilter = checkContentFilter;
        RadioStationRequest radioStationRequest = new RadioStationRequest();
        radioStationRequest.mRadioId = radioRemoteId;
        radioStationRequest.mSessionToken = sessionToken;
        radioStationRequest.mRecentlyPlayed = new LinkedList();
        radioStationRequest.mNumEntries = maxEntries;
        radioStationRequest.mSearchEntryContext = searchEntryContext;
        radioStationRequest.mLibraryContentOnly = libraryContentOnly;
        radioStationRequest.setRecentlyPlayedFromMixList(recentlyPlayed);
        radioFeedRequest.mStations.add(radioStationRequest);
        return LegacyJsonUtils.toJsonByteArray(radioFeedRequest);
    }

    public static byte[] serializeForLuckyRadio(String sessionToken, int maxEntries, List<RemoteTrackId> recentlyPlayed, int contentFilter) throws IOException {
        int checkContentFilter = checkContentFilter(contentFilter);
        RadioFeedRequest radioFeedRequest = new RadioFeedRequest();
        radioFeedRequest.mContentFilter = checkContentFilter;
        RadioStationRequest radioStationRequest = new RadioStationRequest();
        radioStationRequest.mSessionToken = sessionToken;
        radioStationRequest.mSeed = RadioSeed.createRadioSeed(null, 6);
        radioStationRequest.mNumEntries = maxEntries;
        radioStationRequest.setRecentlyPlayedFromMixList(recentlyPlayed);
        radioFeedRequest.mStations.add(radioStationRequest);
        return LegacyJsonUtils.toJsonByteArray(radioFeedRequest);
    }

    public static byte[] serializeForSeed(String remoteSeedId, int remoteSeedType, int maxEntries, int contentFilter, boolean libraryContentOnly) throws IOException {
        int checkContentFilter = checkContentFilter(contentFilter);
        RadioFeedRequest radioFeedRequest = new RadioFeedRequest();
        radioFeedRequest.mContentFilter = checkContentFilter;
        RadioStationRequest radioStationRequest = new RadioStationRequest();
        radioStationRequest.mSeed = RadioSeed.createRadioSeed(remoteSeedId, remoteSeedType);
        radioStationRequest.mNumEntries = maxEntries;
        radioStationRequest.mLibraryContentOnly = libraryContentOnly;
        radioFeedRequest.mStations.add(radioStationRequest);
        return LegacyJsonUtils.toJsonByteArray(radioFeedRequest);
    }

    public static byte[] serialize(int maxMixes, int maxEntries, int contentFilter) throws IOException {
        if (!validateContentFilter(contentFilter)) {
            StringBuilder sb = new StringBuilder(45);
            sb.append("Invalid value for content filter: ");
            sb.append(contentFilter);
            Log.wtf("RadioFeedRequest", sb.toString());
            contentFilter = 1;
        }
        RadioFeedRequest radioFeedRequest = new RadioFeedRequest();
        radioFeedRequest.mContentFilter = contentFilter;
        MixRequest mixRequest = new MixRequest();
        radioFeedRequest.mMixes = mixRequest;
        mixRequest.mNumSeeds = maxMixes;
        radioFeedRequest.mMixes.mNumEntries = maxEntries;
        return LegacyJsonUtils.toJsonByteArray(radioFeedRequest);
    }

    private static int checkContentFilter(int contentFilter) {
        if (!validateContentFilter(contentFilter)) {
            StringBuilder sb = new StringBuilder(45);
            sb.append("Invalid value for content filter: ");
            sb.append(contentFilter);
            Log.wtf("RadioFeedRequest", sb.toString());
            return 1;
        }
        return contentFilter;
    }

    public static boolean validateContentFilter(int contentFilter) {
        return contentFilter == 1 || contentFilter == 2;
    }
}
