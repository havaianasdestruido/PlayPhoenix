package com.google.android.music.cloudclient;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.net.http.AndroidHttpClient;
import android.text.TextUtils;
import com.google.android.music.Feature;
import com.google.android.music.browse.EntityBrowserSource;
import com.google.android.music.cloudclient.GetSituationsRequest;
import com.google.android.music.cloudclient.QuerySuggestionRequest;
import com.google.android.music.cloudclient.adaptivehome.GetHomeRequestFactory;
import com.google.android.music.cloudclient.adaptivehome.GetMessagesRequestFactory;
import com.google.android.music.cloudclient.adaptivehome.GetPageRequestFactory;
import com.google.android.music.cloudclient.adaptivehome.dismissals.SubmitDismissalRequestFactory;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.cloudclient.signup.SignupFetchFamilyRequestJson;
import com.google.android.music.cloudclient.signup.SignupFetchFamilyResponseJson;
import com.google.android.music.log.Log;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.models.Coupon;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.sync.google.model.FeedAsPostRequest;
import com.google.android.music.sync.google.model.RadioEditStationsRequest;
import com.google.android.music.sync.google.model.RadioSeed;
import com.google.android.music.sync.google.model.SyncablePlaylist;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.sync.google.model.TrackFeed;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.SystemUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.dismissal.v1.DismissalV1Proto;
import com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto;
import com.google.internal.play.music.innerjam.v1.MessageV1Proto;
import com.google.internal.play.music.innerjam.v1.pages.PagesV1Proto;
import com.google.internal.play.music.innerjam.v1.resources.ResourceIdV1Proto;
import com.google.play.music.entitybrowser.v1.BatchGetRootEntitiesResponse;
import com.google.protobuf.MessageLite;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.entity.AbstractHttpEntity;
import repackaged.com.google.api.client.json.GenericJson;

/* loaded from: classes.dex */
public class MusicCloudImpl implements MusicCloud {
    private final int mConnectionTimeoutMillis;
    private final Context mContext;
    private final GetHomeRequestFactory mGetHomeRequestFactory;
    private final GetMessagesRequestFactory mGetMessagesRequestFactory;
    private final GetPageRequestFactory mGetPageRequestFactory;
    private final MusicHttpClient mHttpClient;
    private final MusicPreferences mPreferences;
    private final int mSocketTimeoutMillis;
    private final SubmitDismissalRequestFactory mSubmitDismissalRequestFactory;
    private final HashMap<String, Integer> mVoiceActionFocusToSearchContentType = new HashMap<String, Integer>(ImmutableMap.<String, Integer>builder().put("vnd.android.cursor.item/artist", 2).put("vnd.android.cursor.item/album", 3).put("vnd.android.cursor.item/genre", 5).put("vnd.android.cursor.item/playlist", 4).put("vnd.android.cursor.item/audio", 1).put("vnd.android.cursor.item/radio", 6).build());

    /* loaded from: classes.dex */
    public static class Factory implements MusicCloudFactory {
        @Override // com.google.android.music.cloudclient.MusicCloudFactory
        public MusicCloud newInstance(Context context, MusicPreferences preferences, GetHomeRequestFactory getHomeRequestFactory, GetMessagesRequestFactory getMessagesRequestFactory, GetPageRequestFactory getPageRequestFactory, SubmitDismissalRequestFactory submitDismissalRequestFactory) {
            return new MusicCloudImpl(context, preferences, getHomeRequestFactory, getMessagesRequestFactory, getPageRequestFactory, submitDismissalRequestFactory);
        }
    }

    MusicCloudImpl(Context context, MusicPreferences preferences, GetHomeRequestFactory getHomeRequestFactory, GetMessagesRequestFactory getMessagesRequestFactory, GetPageRequestFactory getPageRequestFactory, SubmitDismissalRequestFactory submitDismissalRequestFactory) {
        Preconditions.checkNotNull(context);
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mPreferences = preferences;
        this.mHttpClient = com.google.android.music.Factory.getSharedMusicHttpClient(applicationContext);
        this.mGetHomeRequestFactory = getHomeRequestFactory;
        this.mGetMessagesRequestFactory = getMessagesRequestFactory;
        this.mGetPageRequestFactory = getPageRequestFactory;
        this.mSubmitDismissalRequestFactory = submitDismissalRequestFactory;
        this.mConnectionTimeoutMillis = -1;
        this.mSocketTimeoutMillis = -1;
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public SearchClientResponseJson search(String query, String continuationToken, int maxResults, String voiceActionFocus) throws InterruptedException, IOException {
        if (TextUtils.isEmpty(query)) {
            throw new IllegalArgumentException("Query string must be specified.");
        }
        if (maxResults < 1 || maxResults > 100) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Invalid max results: ");
            sb.append(maxResults);
            throw new IllegalArgumentException(sb.toString());
        }
        Uri.Builder buildUpon = Uri.parse(MusicUrl.forSearch(this.mContext).toString()).buildUpon();
        buildUpon.appendQueryParameter("q", query);
        buildUpon.appendQueryParameter("query-type", String.valueOf(1));
        if (Feature.get().isSearchClusteringEnabled(this.mContext)) {
            buildUpon.appendQueryParameter("ic", String.valueOf(true));
        }
        if (!TextUtils.isEmpty(continuationToken)) {
            buildUpon.appendQueryParameter("start-token", continuationToken);
        }
        Integer num = this.mVoiceActionFocusToSearchContentType.get(voiceActionFocus);
        if (num != null) {
            buildUpon.appendQueryParameter("va-focus", num.toString());
        }
        StringBuilder sb2 = new StringBuilder(11);
        sb2.append(maxResults);
        buildUpon.appendQueryParameter("max-results", sb2.toString());
        attachSearchCapabilities(buildUpon);
        return (SearchClientResponseJson) executeLegacyGet(buildUpon.build().toString(), SearchClientResponseJson.class);
    }

    void attachSearchCapabilities(Uri.Builder builder) {
        boolean z = false;
        boolean z2 = ConfigUtils.isYouTubeSearchEnabled() && Feature.get().isYouTubeContentAvailable(this.mContext);
        z = (!ConfigUtils.isWoodstockUser() || this.mPreferences.isNautilusEnabled()) ? true : true;
        boolean isPodcastsEnabled = this.mPreferences.isPodcastsEnabled();
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(6);
        arrayList.add(7);
        if (z2) {
            arrayList.add(8);
        }
        if (z) {
            arrayList.add(4);
        }
        if (isPodcastsEnabled) {
            arrayList.add(9);
        }
        builder.appendQueryParameter("ct", TextUtils.join(",", arrayList.toArray()));
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public QuerySuggestionResponse searchSuggest(String query) throws InterruptedException, IOException {
        QuerySuggestionRequest.SuggestCapabilities suggestCapabilities = new QuerySuggestionRequest.SuggestCapabilities();
        if (Feature.get().isEntitySuggestEnabled(this.mContext)) {
            suggestCapabilities.entitySuggest = true;
            suggestCapabilities.contentTypes = new ArrayList();
            suggestCapabilities.contentTypes.add(1);
            suggestCapabilities.contentTypes.add(2);
            suggestCapabilities.contentTypes.add(3);
            suggestCapabilities.contentTypes.add(4);
            suggestCapabilities.contentTypes.add(5);
            suggestCapabilities.contentTypes.add(6);
        }
        Uri parse = Uri.parse(MusicUrl.forSearchSuggest(this.mContext).toString());
        return (QuerySuggestionResponse) executeJsonPost(parse.toString(), QuerySuggestionRequest.serialize(query, suggestCapabilities), QuerySuggestionResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public DeleteSuggestionResponse deleteSuggest(String suggestion) throws InterruptedException, IOException {
        Uri parse = Uri.parse(MusicUrl.forDeleteSuggest(this.mContext).toString());
        return (DeleteSuggestionResponse) executeJsonPost(parse.toString(), DeleteSuggestionRequest.serialize(suggestion), DeleteSuggestionResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public ArtistJson getNautilusArtist(String nid, int numTopTracks, int numRelatedArtists, boolean includeAlbums) throws InterruptedException, IOException {
        if (TextUtils.isEmpty(nid)) {
            throw new IllegalArgumentException("Nautilus id must be specified.");
        }
        if (numTopTracks < 0 || numTopTracks > 100 || numRelatedArtists < 0 || numRelatedArtists > 100) {
            throw new IllegalArgumentException("Invalid top tracks or related artists params");
        }
        return (ArtistJson) executeLegacyGet(MusicUrl.forNautilusArtist(this.mContext, nid, numTopTracks, numRelatedArtists, includeAlbums).toString(), ArtistJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public AlbumJson getNautilusAlbum(String nid) throws InterruptedException, IOException {
        if (TextUtils.isEmpty(nid)) {
            throw new IllegalArgumentException("Nautilus id must be specified.");
        }
        return (AlbumJson) executeLegacyGet(MusicUrl.forNautilusAlbum(this.mContext, nid).toString(), AlbumJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public Track getNautilusTrack(String nid) throws InterruptedException, IOException {
        if (TextUtils.isEmpty(nid)) {
            throw new IllegalArgumentException("Nautilus id must be specified.");
        }
        return (Track) executeLegacyGet(MusicUrl.forNautilusTrack(this.mContext, nid).toString(), Track.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public FetchRadioStationAnnotationResponseJson getRadioStationAnnotation(String seedId, MixDescriptor.Type seedType) throws InterruptedException, IOException {
        if (TextUtils.isEmpty(seedId)) {
            throw new IllegalArgumentException("Missing seed id of the radio station.");
        }
        if (seedType == null) {
            throw new IllegalArgumentException("Missing seed type of the radio station.");
        }
        MusicUrl forRadioStationAnnotation = MusicUrl.forRadioStationAnnotation(this.mContext);
        return (FetchRadioStationAnnotationResponseJson) executeJsonPost(forRadioStationAnnotation.toString(), FetchRadioStationAnnotationRequestJson.serialize(seedId, seedType), FetchRadioStationAnnotationResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public TabJson getTab(MusicUrl.ExploreTabType tabType, int numItems, String genreId) throws InterruptedException, IOException {
        if (numItems < 1 || numItems > 100) {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Invalid max entities: ");
            sb.append(numItems);
            throw new IllegalArgumentException(sb.toString());
        } else if ((tabType == MusicUrl.ExploreTabType.RECOMMENDED || tabType == MusicUrl.ExploreTabType.GENRES) && !TextUtils.isEmpty(genreId)) {
            throw new IllegalArgumentException("Scoping by genre is not allowed for tab typeRECOMMENDED and GENRES");
        } else {
            TabsResponseJson tabsResponseJson = (TabsResponseJson) executeLegacyGet(MusicUrl.forTab(this.mContext, tabType, numItems, genreId).toString(), TabsResponseJson.class);
            if (tabsResponseJson != null && tabsResponseJson.mTabs != null && !tabsResponseJson.mTabs.isEmpty()) {
                return tabsResponseJson.mTabs.get(0);
            }
            return null;
        }
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public MusicGenresResponseJson getExploreGenres(String parentGenreId) throws InterruptedException, IOException {
        return (MusicGenresResponseJson) executeLegacyGet(MusicUrl.forGenres(this.mContext, parentGenreId).toString(), MusicGenresResponseJson.class);
    }

    private <T extends GenericJson> T executeLegacyGet(String url, Class<T> clazz) throws IOException, InterruptedException {
        Context context = this.mContext;
        MusicPreferences musicPreferences = this.mPreferences;
        return (T) executeLegacyGet(url, clazz, new MusicRequest(context, musicPreferences, musicPreferences.getSyncAccount(), this.mConnectionTimeoutMillis, this.mSocketTimeoutMillis));
    }

    private <T extends com.google.api.client.json.GenericJson> T executeGet(String url, Class<T> clazz) throws IOException, InterruptedException {
        Context context = this.mContext;
        MusicPreferences musicPreferences = this.mPreferences;
        return (T) executeGet(url, clazz, new MusicRequest(context, musicPreferences, musicPreferences.getSyncAccount(), this.mConnectionTimeoutMillis, this.mSocketTimeoutMillis));
    }

    private <T extends GenericJson> T executeLegacyGet(String url, Class<T> clazz, MusicRequest musicRequest) throws IOException, InterruptedException {
        HttpGet httpGet = new HttpGet(url);
        return (T) LegacyJsonUtils.parseFromJsonData(clazz, MusicRequest.readAndReleaseShortResponse(httpGet, musicRequest.sendRequest(httpGet, this.mHttpClient), 5242880));
    }

    private byte[] executeGet(String url) throws IOException, InterruptedException {
        Context context = this.mContext;
        MusicPreferences musicPreferences = this.mPreferences;
        MusicRequest musicRequest = new MusicRequest(context, musicPreferences, musicPreferences.getSyncAccount(), this.mConnectionTimeoutMillis, this.mSocketTimeoutMillis);
        HttpGet httpGet = new HttpGet(url);
        return MusicRequest.readAndReleaseShortResponse(httpGet, musicRequest.sendRequest(httpGet, this.mHttpClient), 5242880);
    }

    private <T extends com.google.api.client.json.GenericJson> T executeGet(String url, Class<T> clazz, MusicRequest musicRequest) throws IOException, InterruptedException {
        HttpGet httpGet = new HttpGet(url);
        return (T) JsonUtils.parseFromJsonData(clazz, MusicRequest.readAndReleaseShortResponse(httpGet, musicRequest.sendRequest(httpGet, this.mHttpClient), 5242880));
    }

    private byte[] executePost(String url, HttpEntity entity) throws IOException, InterruptedException {
        Context context = this.mContext;
        MusicPreferences musicPreferences = this.mPreferences;
        return executePost(url, entity, new MusicRequest(context, musicPreferences, musicPreferences.getSyncAccount(), this.mConnectionTimeoutMillis, this.mSocketTimeoutMillis));
    }

    private byte[] executePost(String url, HttpEntity entity, Account account) throws IOException, InterruptedException {
        return executePost(url, entity, new MusicRequest(this.mContext, this.mPreferences, account, this.mConnectionTimeoutMillis, this.mSocketTimeoutMillis));
    }

    private byte[] executePost(String url, HttpEntity entity, MusicRequest musicRequest) throws IOException, InterruptedException {
        HttpPost httpPost = new HttpPost(url);
        httpPost.setEntity(entity);
        return MusicRequest.readAndReleaseShortResponse(httpPost, musicRequest.sendRequest(httpPost, this.mHttpClient), 5242880);
    }

    private <T extends GenericJson> T executeJsonPost(String url, byte[] jsonData, Class<T> clazz) throws IOException, InterruptedException {
        AbstractHttpEntity compressedEntity = AndroidHttpClient.getCompressedEntity(jsonData, this.mContext.getContentResolver());
        compressedEntity.setContentType("application/json");
        return (T) LegacyJsonUtils.parseFromJsonData(clazz, executePost(url, compressedEntity));
    }

    private <T extends GenericJson> T executeJsonPost(String url, byte[] jsonData, Class<T> clazz, Account account) throws IOException, InterruptedException {
        AbstractHttpEntity compressedEntity = AndroidHttpClient.getCompressedEntity(jsonData, this.mContext.getContentResolver());
        compressedEntity.setContentType("application/json");
        return (T) LegacyJsonUtils.parseFromJsonData(clazz, executePost(url, (HttpEntity) compressedEntity, account));
    }

    private <T extends GenericJson> T executePut(String url, HttpEntity entity, Class<T> clazz, MusicRequest musicRequest) throws IOException, InterruptedException {
        HttpPut httpPut = new HttpPut(url);
        httpPut.setEntity(entity);
        return (T) LegacyJsonUtils.parseFromJsonData(clazz, MusicRequest.readAndReleaseShortResponse(httpPut, musicRequest.sendRequest(httpPut, this.mHttpClient), 5242880));
    }

    private <T extends GenericJson> T executePut(String url, HttpEntity entity, Class<T> clazz) throws IOException, InterruptedException {
        Context context = this.mContext;
        MusicPreferences musicPreferences = this.mPreferences;
        return (T) executePut(url, entity, clazz, new MusicRequest(context, musicPreferences, musicPreferences.getSyncAccount(), this.mConnectionTimeoutMillis, this.mSocketTimeoutMillis));
    }

    private <T extends GenericJson> T executeJsonPut(String url, byte[] jsonData, Class<T> clazz) throws IOException, InterruptedException {
        AbstractHttpEntity compressedEntity = AndroidHttpClient.getCompressedEntity(jsonData, this.mContext.getContentResolver());
        compressedEntity.setContentType("application/json");
        return (T) executePut(url, compressedEntity, clazz);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RadioFeedResponse getLuckyRadioFeed(String sessionToken, int maxEntries, List<RemoteTrackId> recentlyPlayedIds, int contentFilter, MusicUrl.RadioFeedReason radioFeedReason) throws InterruptedException, IOException {
        if (maxEntries > 100) {
            StringBuilder sb = new StringBuilder(39);
            sb.append("Too many entries requested: ");
            sb.append(maxEntries);
            throw new IllegalArgumentException(sb.toString());
        }
        MusicUrl forRadioStationFeed = MusicUrl.forRadioStationFeed(this.mContext, radioFeedReason);
        return (RadioFeedResponse) executeJsonPost(forRadioStationFeed.toString(), RadioFeedRequest.serializeForLuckyRadio(sessionToken, maxEntries, recentlyPlayedIds, contentFilter), RadioFeedResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RadioFeedResponse getArtistShuffleFeed(String remoteSeedId, int maxEntries, int contentFilter) throws InterruptedException, IOException {
        if (maxEntries > 100) {
            StringBuilder sb = new StringBuilder(39);
            sb.append("Too many entries requested: ");
            sb.append(maxEntries);
            throw new IllegalArgumentException(sb.toString());
        }
        MusicUrl forRadioStationFeed = MusicUrl.forRadioStationFeed(this.mContext, MusicUrl.RadioFeedReason.ARTIST_SHUFFLE);
        return (RadioFeedResponse) executeJsonPost(forRadioStationFeed.toString(), RadioFeedRequest.serializeForSeed(remoteSeedId, RadioSeed.remoteSeedTypeToSchemaValue(7), maxEntries, contentFilter, false), RadioFeedResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RadioFeedResponse getWSInstantMixFeed(String seedId, int seedType, int maxEntries, int contentFilter) throws InterruptedException, IOException {
        if (maxEntries > 100) {
            StringBuilder sb = new StringBuilder(39);
            sb.append("Too many entries requested: ");
            sb.append(maxEntries);
            throw new IllegalArgumentException(sb.toString());
        }
        MusicUrl forRadioStationFeed = MusicUrl.forRadioStationFeed(this.mContext, MusicUrl.RadioFeedReason.INSTANT_MIX);
        return (RadioFeedResponse) executeJsonPost(forRadioStationFeed.toString(), RadioFeedRequest.serializeForSeed(seedId, seedType, maxEntries, contentFilter, true), RadioFeedResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RadioFeedResponse getRadioFeed(String radioRemoteId, String sessionToken, int maxEntries, List<RemoteTrackId> recentlyPlayedIds, int contentFilter, MusicUrl.RadioFeedReason reason) throws InterruptedException, IOException {
        return getRadioFeed(radioRemoteId, sessionToken, maxEntries, recentlyPlayedIds, contentFilter, reason, null, false);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RadioFeedResponse getRadioFeed(String radioRemoteId, String sessionToken, int maxEntries, List<RemoteTrackId> recentlyPlayedIds, int contentFilter, MusicUrl.RadioFeedReason reason, String searchEntryContext, boolean libraryContentsOnly) throws InterruptedException, IOException {
        if (radioRemoteId == null) {
            throw new IllegalArgumentException("Null radio station id");
        }
        if (maxEntries > 100) {
            StringBuilder sb = new StringBuilder(39);
            sb.append("Too many entries requested: ");
            sb.append(maxEntries);
            throw new IllegalArgumentException(sb.toString());
        }
        MusicUrl forRadioStationFeed = MusicUrl.forRadioStationFeed(this.mContext, reason);
        return (RadioFeedResponse) executeJsonPost(forRadioStationFeed.toString(), RadioFeedRequest.serialize(radioRemoteId, sessionToken, maxEntries, recentlyPlayedIds, contentFilter, searchEntryContext, libraryContentsOnly), RadioFeedResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RecordRealTimeUserActivityResponseJson recordRealTimeSkipEvent(RemoteTrackId trackId, String stationId, boolean isIFL, String sessionToken, String wentryId) throws InterruptedException, IOException {
        Preconditions.checkNotNull(stationId, "Missing stationId");
        Preconditions.checkNotNull(sessionToken, "Missing sessionToken");
        Preconditions.checkNotNull(wentryId, "Missing wentryId");
        MusicUrl forRecordRealTimeUserActivity = MusicUrl.forRecordRealTimeUserActivity(this.mContext);
        return (RecordRealTimeUserActivityResponseJson) executeJsonPost(forRecordRealTimeUserActivity.toString(), RecordRealTimeUserActivityRequestJson.serializeSkipEvent(trackId, stationId, isIFL, sessionToken, wentryId), RecordRealTimeUserActivityResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RecordRealTimeUserActivityResponseJson recordRealTimePlayPositionEvent(RemoteTrackId trackId, long playPosition, ContainerDescriptor descriptor) throws InterruptedException, IOException {
        MusicUrl forRecordRealTimeUserActivity = MusicUrl.forRecordRealTimeUserActivity(this.mContext);
        return (RecordRealTimeUserActivityResponseJson) executeJsonPost(forRecordRealTimeUserActivity.toString(), RecordRealTimeUserActivityRequestJson.serializePlayPositionEvent(trackId, playPosition, descriptor), RecordRealTimeUserActivityResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RecordRealTimeUserActivityResponseJson recordRealTimeEvents(List<ActivityEventJson> activityEvents, String sessionToken) throws InterruptedException, IOException {
        Preconditions.checkNotNull(activityEvents, "Missing activity events");
        Preconditions.checkArgument(!activityEvents.isEmpty(), "Empty list of activity events");
        Preconditions.checkNotNull(sessionToken, "Missing sessionToken");
        MusicUrl forRecordRealTimeUserActivity = MusicUrl.forRecordRealTimeUserActivity(this.mContext);
        return (RecordRealTimeUserActivityResponseJson) executeJsonPost(forRecordRealTimeUserActivity.toString(), RecordRealTimeUserActivityRequestJson.serializeEvents(activityEvents, sessionToken), RecordRealTimeUserActivityResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RecordRealTimeUserActivityResponseJson recordRealTimeRatingEvent(RemoteTrackId trackId, int rating, ActivityEventContextJson activityEventContextJson) throws InterruptedException, IOException {
        Preconditions.checkNotNull(trackId, "Missing trackId");
        MusicUrl forRecordRealTimeUserActivity = MusicUrl.forRecordRealTimeUserActivity(this.mContext);
        return (RecordRealTimeUserActivityResponseJson) executeJsonPost(forRecordRealTimeUserActivity.toString(), RecordRealTimeUserActivityRequestJson.serializeRatingEvent(trackId, rating, activityEventContextJson), RecordRealTimeUserActivityResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RadioFeedResponse getMixesFeed(int maxMixes, int maxEntries, int contentFilter, MusicUrl.RadioFeedReason reason) throws InterruptedException, IOException {
        if (maxMixes > 100) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Too many seeds requested: ");
            sb.append(maxMixes);
            throw new IllegalArgumentException(sb.toString());
        } else if (maxEntries > 100) {
            StringBuilder sb2 = new StringBuilder(39);
            sb2.append("Too many entries requested: ");
            sb2.append(maxEntries);
            throw new IllegalArgumentException(sb2.toString());
        } else {
            MusicUrl forRadioStationFeed = MusicUrl.forRadioStationFeed(this.mContext, reason);
            return (RadioFeedResponse) executeJsonPost(forRadioStationFeed.toString(), RadioFeedRequest.serialize(maxMixes, maxEntries, contentFilter), RadioFeedResponse.class);
        }
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RadioEditStationsResponse createRadioStation(SyncableRadioStation syncableRadiostation, boolean includeFeed, int maxEntries, int contentFilter) throws InterruptedException, IOException {
        return createRadioStation(syncableRadiostation, includeFeed, maxEntries, contentFilter, null);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RadioEditStationsResponse createRadioStation(SyncableRadioStation syncableRadiostation, boolean includeFeed, int maxEntries, int contentFilter, String searchEntryContext) throws InterruptedException, IOException {
        if (syncableRadiostation == null) {
            throw new IllegalArgumentException("Missing radio station");
        }
        if (maxEntries > 100) {
            StringBuilder sb = new StringBuilder(39);
            sb.append("Too many entries requested: ");
            sb.append(maxEntries);
            throw new IllegalArgumentException(sb.toString());
        }
        MusicUrl forRadioEditStations = MusicUrl.forRadioEditStations(this.mContext);
        return (RadioEditStationsResponse) executeJsonPost(forRadioEditStations.toString(), RadioEditStationsRequest.serialize(this.mContext, syncableRadiostation, includeFeed, maxEntries, contentFilter, searchEntryContext), RadioEditStationsResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RecommendedNewReleasesJson getNewReleases() throws InterruptedException, IOException {
        return (RecommendedNewReleasesJson) executeGet(MusicUrl.forRecommendedNewReleases(this.mContext).toString(), RecommendedNewReleasesJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetNewReleaseGenresResponseJson getNewReleaseGenres() throws InterruptedException, IOException {
        return (GetNewReleaseGenresResponseJson) executeGet(MusicUrl.forNewReleaseAllGenres(this.mContext).toString(), GetNewReleaseGenresResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetSharedPlaylistEntriesResponseJson getSharedEntries(String sharedToken, int maxEntries, String continuationToken, long updateMin) throws InterruptedException, IOException {
        MusicUrl forGetSharedPlaylistEntries = MusicUrl.forGetSharedPlaylistEntries(this.mContext, maxEntries, continuationToken, updateMin);
        return (GetSharedPlaylistEntriesResponseJson) executeJsonPost(forGetSharedPlaylistEntries.toString(), GetSharedPlaylistEntriesRequestJson.serialize(sharedToken, maxEntries, continuationToken, updateMin), GetSharedPlaylistEntriesResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public SyncablePlaylist getPlaylist(String shareToken) throws InterruptedException, IOException {
        if (TextUtils.isEmpty(shareToken)) {
            throw new IllegalArgumentException("Playlist id must be specified.");
        }
        return (SyncablePlaylist) executeLegacyGet(MusicUrl.forPlaylist(this.mContext, shareToken).toString(), SyncablePlaylist.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public OffersResponseJson getOffersForAccountAndRedeemCoupon(Account account, Coupon optionalCoupon, int navigationOrigin) throws InterruptedException, IOException {
        return (OffersResponseJson) executeJsonPost(MusicUrl.forOffers(this.mContext).toString(), OffersRequestJson.serialize(optionalCoupon, SystemUtils.getPhoneskyVersionCode(this.mContext), SystemUtils.getGmsCoreVersionCode(this.mContext), navigationOrigin), OffersResponseJson.class, account);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public OffersResponseJson getOffersForAccount(Account account, int navigationOrigin) throws InterruptedException, IOException {
        return (OffersResponseJson) executeJsonPost(MusicUrl.forOffers(this.mContext).toString(), OffersRequestJson.serialize(null, SystemUtils.getPhoneskyVersionCode(this.mContext), SystemUtils.getGmsCoreVersionCode(this.mContext), navigationOrigin), OffersResponseJson.class, account);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public SignupFetchFamilyResponseJson fetchFamilyOffer(Account account, String familySignupToken, String consistencyToken, boolean isInFamily) throws InterruptedException, IOException {
        return (SignupFetchFamilyResponseJson) executeJsonPost(MusicUrl.forFetchFamily(this.mContext).toString(), SignupFetchFamilyRequestJson.serialize(familySignupToken, consistencyToken, SystemUtils.getPhoneskyVersionCode(this.mContext), SystemUtils.getGmsCoreVersionCode(this.mContext), isInFamily), SignupFetchFamilyResponseJson.class, account);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public TrackFeed getEphemeralTopTracks(int maxResults, String continuationToken, int updateMin, boolean isManualSync) throws InterruptedException, IOException {
        FeedAsPostRequest feedAsPostRequest = new FeedAsPostRequest();
        if (continuationToken != null) {
            feedAsPostRequest.mStartToken = continuationToken;
        }
        feedAsPostRequest.mMaxResults = maxResults;
        return (TrackFeed) executeJsonPost(MusicUrl.forEphemeralTop(this.mContext, updateMin, isManualSync).toString(), feedAsPostRequest.serializeAsJson(), TrackFeed.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetSoundSearchPlaylistResponseJson getSoundSearchEntries(String continuationToken, int numResults) throws InterruptedException, IOException {
        return (GetSoundSearchPlaylistResponseJson) executeJsonPost(MusicUrl.forSoundSearchAutoPlaylist(this.mContext, continuationToken, numResults).toString(), GetSoundSearchPlaylistRequestJson.serialize(continuationToken, numResults), GetSoundSearchPlaylistResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public UserDevicesListResponseJson getUserDevicesResponseJson() throws InterruptedException, IOException {
        return (UserDevicesListResponseJson) executeLegacyGet(MusicUrl.forUserDevicesList(this.mContext).toString(), UserDevicesListResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public boolean deleteUserDevice(String deviceId) throws InterruptedException, IOException {
        String musicUrl = MusicUrl.forDeleteUserDevice(this.mContext, deviceId).toString();
        Context context = this.mContext;
        MusicPreferences musicPreferences = this.mPreferences;
        int statusCode = new MusicRequest(context, musicPreferences, musicPreferences.getSyncAccount(), this.mConnectionTimeoutMillis, this.mSocketTimeoutMillis).sendRequest(new HttpDelete(musicUrl), com.google.android.music.Factory.getSharedMusicHttpClient(this.mContext)).getStatusLine().getStatusCode();
        return statusCode == 204 || statusCode == 200;
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public QuizGenresResponseJson getUserQuizGenresList() throws InterruptedException, IOException {
        return (QuizGenresResponseJson) executeLegacyGet(MusicUrl.forQuizGenreList(this.mContext).toString(), QuizGenresResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public RecommendedArtistsResponseJson getUserQuizArtistList(Collection<String> selectedGenresIds, Collection<String> selectedArtistIds, Collection<String> artistBlackListIds) throws InterruptedException, IOException {
        MusicUrl forQuizArtistList = MusicUrl.forQuizArtistList(this.mContext);
        return (RecommendedArtistsResponseJson) executeJsonPost(forQuizArtistList.toString(), GetRecommendedArtistsRequestJson.serialize(selectedGenresIds, selectedArtistIds, artistBlackListIds), RecommendedArtistsResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public ListenNowRecommendationsJson getUserQuizResults(Collection<String> selectedGenresIds, Collection<String> selectedArtistIds, Collection<String> artistBlackListIds) throws InterruptedException, IOException {
        MusicUrl forQuizResultsList = MusicUrl.forQuizResultsList(this.mContext);
        return (ListenNowRecommendationsJson) executeJsonPost(forQuizResultsList.toString(), GetQuizResultsRequestJson.serialize(selectedGenresIds, selectedArtistIds, artistBlackListIds), ListenNowRecommendationsJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public ListenNowRecommendationsJson getListenNowRecommendations(boolean isManualSync) throws InterruptedException, IOException {
        return (ListenNowRecommendationsJson) executeLegacyGet(MusicUrl.forListenNowRecommendations(this.mContext, isManualSync).toString(), ListenNowRecommendationsJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public boolean isPlaylistShared(String remoteId) throws InterruptedException, IOException {
        return ((IsSharedResponseJson) executeLegacyGet(MusicUrl.forIsPlaylistShared(this.mContext, remoteId).toString(), IsSharedResponseJson.class)).mIsShared;
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public SyncablePlaylist updatePlaylist(SyncablePlaylist playlist) throws InterruptedException, IOException {
        MusicUrl url = playlist.getUrl(this.mContext, playlist.getRemoteId());
        return (SyncablePlaylist) executeJsonPut(url.toString(), LegacyJsonUtils.toJsonByteArray(playlist), SyncablePlaylist.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public SyncablePlaylist createPlaylist(SyncablePlaylist playlist) throws InterruptedException, IOException {
        MusicUrl feedUrl = playlist.getFeedUrl(this.mContext);
        return (SyncablePlaylist) executeJsonPost(feedUrl.toString(), LegacyJsonUtils.toJsonByteArray(playlist), SyncablePlaylist.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public EnableNautilusResponse enableNautilus(String offerId) throws InterruptedException, IOException {
        MusicUrl forEnableNautilusRequest = MusicUrl.forEnableNautilusRequest(this.mContext);
        return (EnableNautilusResponse) executeJsonPost(forEnableNautilusRequest.toString(), EnableNautilusRequest.serialize(offerId), EnableNautilusResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public SetCloudQueueResponseJson setCloudQueue(SetCloudQueueRequestJson request) throws InterruptedException, IOException {
        return (SetCloudQueueResponseJson) executeJsonPost(MusicUrl.forCloudQueueRequest(this.mContext).toString(), LegacyJsonUtils.toJsonByteArray(request), SetCloudQueueResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public UpdateCloudQueueResponseJson updateCloudQueue(UpdateCloudQueueRequestJson request) throws InterruptedException, IOException {
        return (UpdateCloudQueueResponseJson) executeJsonPut(MusicUrl.forCloudQueueRequest(this.mContext).toString(), LegacyJsonUtils.toJsonByteArray(request), UpdateCloudQueueResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetCloudQueueResponseJson getCloudQueue() throws InterruptedException, IOException {
        return (GetCloudQueueResponseJson) executeLegacyGet(MusicUrl.forCloudQueueRequest(this.mContext).toString(), GetCloudQueueResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public SyncCloudQueueResponseJson syncCloudQueue(SyncCloudQueueRequestJson request) throws InterruptedException, IOException {
        return (SyncCloudQueueResponseJson) executeJsonPost(MusicUrl.forCloudQueueSyncRequest(this.mContext).toString(), LegacyJsonUtils.toJsonByteArray(request), SyncCloudQueueResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetWoodstockContinuationInfoResponseJson getWoodstockContinuationInfo() throws InterruptedException, IOException {
        return (GetWoodstockContinuationInfoResponseJson) executeLegacyGet(MusicUrl.forCloudQueueWoodstockContinuationInfoRequest(this.mContext).toString(), GetWoodstockContinuationInfoResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetSituationsResponse getSituations() throws InterruptedException, IOException {
        return getSituations(null, null);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetSituationsResponse getDrivingSituations() throws InterruptedException, IOException {
        GetSituationsRequest.TransportationSignals transportationSignals = new GetSituationsRequest.TransportationSignals();
        transportationSignals.mTransportationMode = "DRIVING";
        return getSituations(transportationSignals, null);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetSituationsResponse getFitnessSituations() throws InterruptedException, IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(GetSituationsFreeTextSignals.FITNESS_MODE);
        return getSituations(null, arrayList);
    }

    private GetSituationsResponse getSituations(GetSituationsRequest.TransportationSignals transportationSignals, List<String> freeTextSignals) throws InterruptedException, IOException {
        MusicUrl forListenNowSituations = MusicUrl.forListenNowSituations(this.mContext);
        int offset = TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000;
        if (LOGV) {
            StringBuilder sb = new StringBuilder(42);
            sb.append("getSituations with tzOffsetSec=");
            sb.append(offset);
            Log.d("MusicCloud", sb.toString());
        }
        return (GetSituationsResponse) executeJsonPost(forListenNowSituations.toString(), GetSituationsRequest.serialize(offset, transportationSignals, freeTextSignals), GetSituationsResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetSituationTreeResponse getSituationById(String situationId) throws InterruptedException, IOException {
        MusicUrl forSituationById = MusicUrl.forSituationById(this.mContext);
        return (GetSituationTreeResponse) executeJsonPost(forSituationById.toString(), GetSituationTreeRequest.serialize(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000, situationId), GetSituationTreeResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public TopChartAllGenresJson getTopChartGenres() throws InterruptedException, IOException {
        return (TopChartAllGenresJson) executeLegacyGet(MusicUrl.forTopChartAllGenres(this.mContext).toString(), TopChartAllGenresJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetTopChartResponse getTopCharts() throws InterruptedException, IOException {
        return (GetTopChartResponse) executeLegacyGet(MusicUrl.forTopCharts(this.mContext).toString(), GetTopChartResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetTopChartResponse getTopCharts(int offset, int maxItems) throws InterruptedException, IOException {
        return (GetTopChartResponse) executeLegacyGet(MusicUrl.forTopCharts(this.mContext, offset, maxItems).toString(), GetTopChartResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetTopChartResponse getTopChartsForGenre(String genreId) throws InterruptedException, IOException {
        return (GetTopChartResponse) executeLegacyGet(MusicUrl.forTopChartsForGenre(this.mContext, genreId).toString(), GetTopChartResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetStationCategoriesResponse getStationCategories() throws InterruptedException, IOException {
        return (GetStationCategoriesResponse) executeLegacyGet(MusicUrl.forBrowseStationCategories(this.mContext).toString(), GetStationCategoriesResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetStationsResponse getStations(String categoryId) throws InterruptedException, IOException {
        return (GetStationsResponse) executeLegacyGet(MusicUrl.forBrowseStations(this.mContext, categoryId).toString(), GetStationsResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public PodcastEpisode getEpisodeById(String episodeId) throws InterruptedException, IOException {
        return (PodcastEpisode) executeLegacyGet(MusicUrl.forEpisode(this.mContext, episodeId).toString(), PodcastEpisode.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public PodcastSeries getSeriesById(String seriesId, String continuationToken) throws InterruptedException, IOException {
        return (PodcastSeries) executeLegacyGet(MusicUrl.forSeries(this.mContext, seriesId, continuationToken).toString(), PodcastSeries.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public PodcastBrowseHierarchyJson getPodcastBrowseHierarchy() throws InterruptedException, IOException {
        return (PodcastBrowseHierarchyJson) executeLegacyGet(MusicUrl.forPodcastBrowseHierarchy(this.mContext).toString(), PodcastBrowseHierarchyJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public PodcastBrowseResponseJson getPodcastSeriesByBrowseId(String browseId) throws InterruptedException, IOException {
        PodcastBrowseResponseJson podcastBrowseResponseJson = (PodcastBrowseResponseJson) executeLegacyGet(MusicUrl.forPodcastBrowse(this.mContext, browseId).toString(), PodcastBrowseResponseJson.class);
        if (podcastBrowseResponseJson == null || !podcastBrowseResponseJson.isValid()) {
            throw new IOException("Browse response was invalid.");
        }
        return podcastBrowseResponseJson;
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public GetNotificationResponse getNotification(String notificationId) throws InterruptedException, IOException {
        MusicUrl forNotification = MusicUrl.forNotification(this.mContext);
        return (GetNotificationResponse) executeJsonPost(forNotification.toString(), GetNotificationRequest.serialize(notificationId), GetNotificationResponse.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public ListenNowBestGuessResponseJson getBestGuess() throws InterruptedException, IOException {
        MusicUrl forBestGuess = MusicUrl.forBestGuess(this.mContext);
        int offset = TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000;
        if (LOGV) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("getBestGuess with tzOffsetSec=");
            sb.append(offset);
            Log.d("MusicCloud", sb.toString());
        }
        return (ListenNowBestGuessResponseJson) executeJsonPost(forBestGuess.toString(), ListenNowBestGuessRequestJson.serialize(offset), ListenNowBestGuessResponseJson.class);
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public BatchGetRootEntitiesResponse getEntityBrowserRoot(String callingPackage) throws InterruptedException, IOException {
        return (BatchGetRootEntitiesResponse) executeProtoLiteGet(EntityBrowserSource.buildUrl(this.mContext, MusicUrl.forEntityBrowserRoot(this.mContext), TimeZone.getDefault().getID(), MusicUrl.getRegionParam(), MusicUrl.getLanguageParam(), callingPackage).toString(), BatchGetRootEntitiesResponse.getDefaultInstance());
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public InnerJamApiV1Proto.GetHomeResponse getAdaptiveHome(ClientContextV1Proto.ClientType clientType, String previousDistilledContextToken) throws InterruptedException, IOException {
        MusicUrl forAdaptiveHome = MusicUrl.forAdaptiveHome(this.mContext);
        return (InnerJamApiV1Proto.GetHomeResponse) executeProtoLitePost(forAdaptiveHome.toString(), this.mGetHomeRequestFactory.create(clientType, previousDistilledContextToken), InnerJamApiV1Proto.GetHomeResponse.getDefaultInstance());
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public PagesV1Proto.Page getAdaptivePage(ClientContextV1Proto.ClientType clientType, ResourceIdV1Proto.ResourceId resourceId, String eTag) throws InterruptedException, IOException {
        MusicUrl forAdaptivePage = MusicUrl.forAdaptivePage(this.mContext);
        return (PagesV1Proto.Page) executeProtoLitePost(forAdaptivePage.toString(), this.mGetPageRequestFactory.create(clientType, resourceId, eTag), PagesV1Proto.Page.getDefaultInstance());
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public InnerJamApiV1Proto.GetMessagesResponse getMessages(MessageV1Proto.MessageSlot messageSlot, List<MessageV1Proto.MessageType> messageTypes, int limit) throws InterruptedException, IOException {
        InnerJamApiV1Proto.GetMessagesResponse getMessagesResponse = (InnerJamApiV1Proto.GetMessagesResponse) executeProtoLitePost(MusicUrl.forMessages(this.mContext).toString(), this.mGetMessagesRequestFactory.create(ClientContextV1Proto.ClientType.ANDROID, messageSlot, messageTypes, limit), InnerJamApiV1Proto.GetMessagesResponse.getDefaultInstance());
        if (LOGV) {
            String valueOf = String.valueOf(getMessagesResponse.toString());
            Log.d("MusicCloud", valueOf.length() != 0 ? "getMessages response: ".concat(valueOf) : new String("getMessages response: "));
        }
        return getMessagesResponse;
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public InnerJamApiV1Proto.GetMessagesResponse getMessageById(String messageId, MessageV1Proto.MessageSlot messageSlot, List<MessageV1Proto.MessageType> messageTypes) throws InterruptedException, IOException {
        InnerJamApiV1Proto.GetMessagesResponse getMessagesResponse = (InnerJamApiV1Proto.GetMessagesResponse) executeProtoLitePost(MusicUrl.forMessages(this.mContext).toString(), this.mGetMessagesRequestFactory.create(ClientContextV1Proto.ClientType.ANDROID, messageId, messageSlot, messageTypes), InnerJamApiV1Proto.GetMessagesResponse.getDefaultInstance());
        if (LOGV) {
            String valueOf = String.valueOf(getMessagesResponse.toString());
            Log.d("MusicCloud", valueOf.length() != 0 ? "getMessagesById response: ".concat(valueOf) : new String("getMessagesById response: "));
        }
        return getMessagesResponse;
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public void sendInnerjamDismissal(DismissalV1Proto.Dismissal dismissal) throws InterruptedException, IOException {
        MusicUrl forDismissal = MusicUrl.forDismissal(this.mContext);
        executeProtoLitePost(forDismissal.toString(), this.mSubmitDismissalRequestFactory.create(ClientContextV1Proto.ClientType.ANDROID, dismissal), DismissalV1Proto.Dismissal.getDefaultInstance());
    }

    @Override // com.google.android.music.cloudclient.MusicCloud
    public void deleteRecommendationHistory() throws IOException, InterruptedException {
        executeGet(MusicUrl.forDeleteRecommendations(this.mContext).toString());
    }

    private <T extends MessageLite> T executeProtoLitePost(String url, MessageLite request, T defaultInstance) throws IOException, InterruptedException {
        MusicRequest.maybeLogProtoRequest(request);
        AbstractHttpEntity compressedEntity = AndroidHttpClient.getCompressedEntity(request.toByteArray(), this.mContext.getContentResolver());
        compressedEntity.setContentType("application/x-protobuf");
        T t = (T) defaultInstance.getParserForType().parseFrom(executePost(url, compressedEntity));
        MusicRequest.maybeLogProtoResponse(t);
        return t;
    }

    private <T extends MessageLite> T executeProtoLiteGet(String url, T defaultInstance) throws IOException, InterruptedException {
        T t = (T) defaultInstance.getParserForType().parseFrom(executeGet(url));
        MusicRequest.maybeLogProtoResponse(t);
        return t;
    }
}
