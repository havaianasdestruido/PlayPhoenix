package com.google.android.music.cloudclient;

import android.accounts.Account;
import com.google.android.music.cloudclient.signup.SignupFetchFamilyResponseJson;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.models.Coupon;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.sync.google.model.SyncablePlaylist;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.sync.google.model.TrackFeed;
import com.google.android.music.utils.DebugUtils;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.dismissal.v1.DismissalV1Proto;
import com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto;
import com.google.internal.play.music.innerjam.v1.MessageV1Proto;
import com.google.internal.play.music.innerjam.v1.pages.PagesV1Proto;
import com.google.internal.play.music.innerjam.v1.resources.ResourceIdV1Proto;
import com.google.play.music.entitybrowser.v1.BatchGetRootEntitiesResponse;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public interface MusicCloud {
    public static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CLOUD_CLIENT);

    SyncablePlaylist createPlaylist(SyncablePlaylist playlist) throws InterruptedException, IOException;

    RadioEditStationsResponse createRadioStation(SyncableRadioStation syncableRadioStation, boolean includeFeed, int maxEntries, int contentFilter) throws InterruptedException, IOException;

    RadioEditStationsResponse createRadioStation(SyncableRadioStation syncableRadioStation, boolean includeFeed, int maxEntries, int contentFilter, String searchEntryContext) throws InterruptedException, IOException;

    void deleteRecommendationHistory() throws IOException, InterruptedException;

    DeleteSuggestionResponse deleteSuggest(String suggestion) throws InterruptedException, IOException;

    boolean deleteUserDevice(String deviceId) throws InterruptedException, IOException;

    EnableNautilusResponse enableNautilus(String offerId) throws InterruptedException, IOException;

    SignupFetchFamilyResponseJson fetchFamilyOffer(Account account, String familySignupToken, String consistencyToken, boolean isInFamily) throws InterruptedException, IOException;

    InnerJamApiV1Proto.GetHomeResponse getAdaptiveHome(ClientContextV1Proto.ClientType clientType, String previousDistilledContextToken) throws InterruptedException, IOException;

    PagesV1Proto.Page getAdaptivePage(ClientContextV1Proto.ClientType clientType, ResourceIdV1Proto.ResourceId resourceId, String eTag) throws InterruptedException, IOException;

    RadioFeedResponse getArtistShuffleFeed(String remoteSeedId, int maxEntries, int contentFilter) throws InterruptedException, IOException;

    ListenNowBestGuessResponseJson getBestGuess() throws InterruptedException, IOException;

    GetCloudQueueResponseJson getCloudQueue() throws InterruptedException, IOException;

    GetSituationsResponse getDrivingSituations() throws InterruptedException, IOException;

    BatchGetRootEntitiesResponse getEntityBrowserRoot(String caller) throws InterruptedException, IOException;

    TrackFeed getEphemeralTopTracks(int maxResults, String continuationToken, int updateMin, boolean isManualSync) throws InterruptedException, IOException;

    PodcastEpisode getEpisodeById(String episodeId) throws InterruptedException, IOException;

    @Deprecated
    MusicGenresResponseJson getExploreGenres(String parentGenreId) throws InterruptedException, IOException;

    GetSituationsResponse getFitnessSituations() throws InterruptedException, IOException;

    ListenNowRecommendationsJson getListenNowRecommendations(boolean isManualSync) throws InterruptedException, IOException;

    RadioFeedResponse getLuckyRadioFeed(String sessionToken, int maxEntries, List<RemoteTrackId> recentlyPlayedIds, int contentFilter, MusicUrl.RadioFeedReason radioFeedReason) throws InterruptedException, IOException;

    InnerJamApiV1Proto.GetMessagesResponse getMessageById(String messageId, MessageV1Proto.MessageSlot messageSlot, List<MessageV1Proto.MessageType> messageTypes) throws InterruptedException, IOException;

    InnerJamApiV1Proto.GetMessagesResponse getMessages(MessageV1Proto.MessageSlot messageSlot, List<MessageV1Proto.MessageType> messageTypes, int limit) throws InterruptedException, IOException;

    RadioFeedResponse getMixesFeed(int maxMixes, int maxEntries, int contentFilter, MusicUrl.RadioFeedReason reason) throws InterruptedException, IOException;

    AlbumJson getNautilusAlbum(String nid) throws InterruptedException, IOException;

    ArtistJson getNautilusArtist(String nid, int numTopTracks, int numRelatedArtists, boolean includeAlbums) throws InterruptedException, IOException;

    Track getNautilusTrack(String nid) throws InterruptedException, IOException;

    GetNewReleaseGenresResponseJson getNewReleaseGenres() throws InterruptedException, IOException;

    RecommendedNewReleasesJson getNewReleases() throws InterruptedException, IOException;

    GetNotificationResponse getNotification(String notificationId) throws InterruptedException, IOException;

    OffersResponseJson getOffersForAccount(Account account, int navigationOrigin) throws InterruptedException, IOException;

    OffersResponseJson getOffersForAccountAndRedeemCoupon(Account account, Coupon optionalCoupon, int navigationOrigin) throws InterruptedException, IOException;

    SyncablePlaylist getPlaylist(String shareToken) throws InterruptedException, IOException;

    PodcastBrowseHierarchyJson getPodcastBrowseHierarchy() throws InterruptedException, IOException;

    PodcastBrowseResponseJson getPodcastSeriesByBrowseId(String browseId) throws InterruptedException, IOException;

    RadioFeedResponse getRadioFeed(String radioRemoteId, String sessionToken, int maxEntries, List<RemoteTrackId> recentlyPlayedIds, int contentFilter, MusicUrl.RadioFeedReason reason) throws InterruptedException, IOException;

    RadioFeedResponse getRadioFeed(String radioRemoteId, String sessionToken, int maxEntries, List<RemoteTrackId> recentlyPlayedIds, int contentFilter, MusicUrl.RadioFeedReason reason, String searchEntryContext, boolean libraryContentsOnly) throws InterruptedException, IOException;

    FetchRadioStationAnnotationResponseJson getRadioStationAnnotation(String seedId, MixDescriptor.Type seedType) throws InterruptedException, IOException;

    PodcastSeries getSeriesById(String seriesId, String continuationToken) throws InterruptedException, IOException;

    GetSharedPlaylistEntriesResponseJson getSharedEntries(String shareToken, int maxEntries, String continuationToken, long updateMin) throws InterruptedException, IOException;

    GetSituationTreeResponse getSituationById(String situationId) throws InterruptedException, IOException;

    GetSituationsResponse getSituations() throws InterruptedException, IOException;

    GetSoundSearchPlaylistResponseJson getSoundSearchEntries(String continuationToken, int numResults) throws InterruptedException, IOException;

    GetStationCategoriesResponse getStationCategories() throws InterruptedException, IOException;

    GetStationsResponse getStations(String categoryId) throws InterruptedException, IOException;

    TabJson getTab(MusicUrl.ExploreTabType tabType, int numItems, String genreId) throws InterruptedException, IOException;

    TopChartAllGenresJson getTopChartGenres() throws InterruptedException, IOException;

    GetTopChartResponse getTopCharts() throws InterruptedException, IOException;

    GetTopChartResponse getTopCharts(int offset, int maxItems) throws InterruptedException, IOException;

    GetTopChartResponse getTopChartsForGenre(String genreId) throws InterruptedException, IOException;

    UserDevicesListResponseJson getUserDevicesResponseJson() throws InterruptedException, IOException;

    RecommendedArtistsResponseJson getUserQuizArtistList(Collection<String> selectedGenresIds, Collection<String> selectedArtistIds, Collection<String> artistBlackListIds) throws InterruptedException, IOException;

    QuizGenresResponseJson getUserQuizGenresList() throws InterruptedException, IOException;

    ListenNowRecommendationsJson getUserQuizResults(Collection<String> selectedGenresIds, Collection<String> selectedArtistIds, Collection<String> artistBlackListIds) throws InterruptedException, IOException;

    RadioFeedResponse getWSInstantMixFeed(String seedId, int seedType, int maxEntries, int contentFilter) throws InterruptedException, IOException;

    GetWoodstockContinuationInfoResponseJson getWoodstockContinuationInfo() throws InterruptedException, IOException;

    boolean isPlaylistShared(String remoteId) throws InterruptedException, IOException;

    RecordRealTimeUserActivityResponseJson recordRealTimeEvents(List<ActivityEventJson> activityEvents, String sessionToken) throws InterruptedException, IOException;

    RecordRealTimeUserActivityResponseJson recordRealTimePlayPositionEvent(RemoteTrackId trackId, long playPosition, ContainerDescriptor descriptor) throws InterruptedException, IOException;

    RecordRealTimeUserActivityResponseJson recordRealTimeRatingEvent(RemoteTrackId trackId, int rating, ActivityEventContextJson activityEventContextJson) throws InterruptedException, IOException;

    RecordRealTimeUserActivityResponseJson recordRealTimeSkipEvent(RemoteTrackId trackId, String stationId, boolean isIFL, String sessionToken, String wentryId) throws InterruptedException, IOException;

    SearchClientResponseJson search(String query, String continuationToken, int maxResults, String voiceActionFocus) throws InterruptedException, IOException;

    QuerySuggestionResponse searchSuggest(String query) throws InterruptedException, IOException;

    void sendInnerjamDismissal(DismissalV1Proto.Dismissal dismissal) throws InterruptedException, IOException;

    SetCloudQueueResponseJson setCloudQueue(SetCloudQueueRequestJson request) throws InterruptedException, IOException;

    SyncCloudQueueResponseJson syncCloudQueue(SyncCloudQueueRequestJson request) throws InterruptedException, IOException;

    UpdateCloudQueueResponseJson updateCloudQueue(UpdateCloudQueueRequestJson request) throws InterruptedException, IOException;

    SyncablePlaylist updatePlaylist(SyncablePlaylist playlist) throws InterruptedException, IOException;
}
