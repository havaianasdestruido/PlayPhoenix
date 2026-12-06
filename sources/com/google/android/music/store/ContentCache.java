package com.google.android.music.store;

import android.content.ContentResolver;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.AlbumJson;
import com.google.android.music.cloudclient.ArtistJson;
import com.google.android.music.cloudclient.ExploreEntityGroupJson;
import com.google.android.music.cloudclient.ExploreEntityJson;
import com.google.android.music.cloudclient.FetchRadioStationAnnotationResponseJson;
import com.google.android.music.cloudclient.GetTopChartResponse;
import com.google.android.music.cloudclient.MusicGenresResponseJson;
import com.google.android.music.cloudclient.PodcastBrowseHierarchyJson;
import com.google.android.music.cloudclient.PodcastBrowseResponseJson;
import com.google.android.music.cloudclient.QuerySuggestionResponse;
import com.google.android.music.cloudclient.RecommendedNewReleasesJson;
import com.google.android.music.cloudclient.SearchClientResponseJson;
import com.google.android.music.cloudclient.TabJson;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.sync.google.model.SyncablePlaylistEntry;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.ExpiringCache;
import com.google.android.music.utils.ExpiringObject;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class ContentCache {
    private static ContentCache sInstance;
    private final ExpiringCache<AlbumJson> mAlbumCache;
    private final ExpiringCache<ArtistJson> mArtistCache;
    private final Clock mClock;
    private ExpiringObject<String> mDistilledContextTokenCache;
    private final long mExploreTimeToLiveInMilliseconds;
    private final ExpiringCache<Object> mGenericCache;
    private final ExpiringCache<com.google.android.music.cloudclient.PodcastEpisode> mPodcastEpisodeCache;
    private final ExpiringCache<com.google.android.music.cloudclient.PodcastSeries> mPodcastSeriesCache;
    private final ExpiringCache<FetchRadioStationAnnotationResponseJson> mRadioStationAnnotationCache;
    private final long mSearchTimeToLiveInMilliseconds;
    private final long mSharedPlaylistTimeToLiveInMilliseconds;
    private final ExpiringCache<Track> mTrackCache;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private static final long DISTILLED_CONTEXT_MAX_AGE_MS = TimeUnit.HOURS.toMillis(4);

    ContentCache(Context context, Clock clock) {
        ContentResolver contentResolver = context.getContentResolver();
        this.mClock = clock;
        this.mExploreTimeToLiveInMilliseconds = getTtlInMilliseconds(contentResolver, "music_explore_memory_cache_ttl_sec", 900);
        this.mSearchTimeToLiveInMilliseconds = getTtlInMilliseconds(contentResolver, "music_search_memory_cache_ttl_sec", 900);
        this.mSharedPlaylistTimeToLiveInMilliseconds = getTtlInMilliseconds(contentResolver, "music_shared_playlsits_memory_cache_ttl_sec", 900);
        this.mAlbumCache = newObjectCache(contentResolver, "music_album_memory_cache_ttl_sec", 86400, clock);
        this.mArtistCache = newObjectCache(contentResolver, "music_artist_memory_cache_ttl_sec", 86400, clock);
        this.mGenericCache = new ExpiringCache<>(Gservices.getInt(contentResolver, "music_memory_cache_capacity_small", 20), ExpiringCache.NEVER_EXPIRES, clock);
        this.mPodcastEpisodeCache = newObjectCache(contentResolver, "music_podcast_episode_memory_cache_ttl_sec", 3600, clock);
        this.mPodcastSeriesCache = newSmallObjectCache(contentResolver, "music_podcast_series_memory_cache_ttl_sec", 3600, clock);
        this.mRadioStationAnnotationCache = newObjectCache(contentResolver, "music_radio_station_memory_cache_ttl_sec", 86400, clock);
        this.mTrackCache = newObjectCache(contentResolver, "music_track_memory_cache_ttl_sec", 86400, clock);
        this.mDistilledContextTokenCache = new ExpiringObject<>(DISTILLED_CONTEXT_MAX_AGE_MS, clock);
    }

    public static synchronized ContentCache getInstance(Context context) {
        ContentCache contentCache;
        synchronized (ContentCache.class) {
            if (sInstance == null) {
                sInstance = new ContentCache(context, Factory.getClock());
            }
            contentCache = sInstance;
        }
        return contentCache;
    }

    public ArtistJson getArtist(String nid) {
        if (TextUtils.isEmpty(nid)) {
            String valueOf = String.valueOf(nid);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid nautilus id: ".concat(valueOf) : new String("Invalid nautilus id: "));
        }
        return this.mArtistCache.get(nid);
    }

    public AlbumJson getAlbum(String nid) {
        if (TextUtils.isEmpty(nid)) {
            String valueOf = String.valueOf(nid);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid nautilus id: ".concat(valueOf) : new String("Invalid nautilus id: "));
        }
        return this.mAlbumCache.get(nid);
    }

    public Track getTrack(String nid) {
        return this.mTrackCache.get(nid);
    }

    public FetchRadioStationAnnotationResponseJson getRadioStationAnnotation(String seedId) {
        return this.mRadioStationAnnotationCache.get(getStationAnnotationCacheKey(seedId));
    }

    public com.google.android.music.cloudclient.PodcastSeries getSeries(String seriesId) {
        return this.mPodcastSeriesCache.get(seriesId);
    }

    public com.google.android.music.cloudclient.PodcastEpisode getEpisode(String episodeId) {
        return this.mPodcastEpisodeCache.get(episodeId);
    }

    public void putArtist(ArtistJson artist) {
        if (!isCacheable(artist)) {
            if (LOGV) {
                String valueOf = String.valueOf(artist);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
                sb.append("Not cacheable: ");
                sb.append(valueOf);
                Log.d("ContentCache", sb.toString());
                return;
            }
            return;
        }
        this.mArtistCache.add(artist.mArtistId, artist);
        if (artist.mAlbums != null) {
            for (AlbumJson albumJson : artist.mAlbums) {
                putAlbum(albumJson);
            }
        }
        if (artist.mTopTracks != null) {
            for (Track track : artist.mTopTracks) {
                putTrack(track);
            }
        }
    }

    public void putAlbum(AlbumJson album) {
        if (!isCacheable(album)) {
            if (LOGV) {
                String valueOf = String.valueOf(album);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
                sb.append("Not cacheable: ");
                sb.append(valueOf);
                Log.d("ContentCache", sb.toString());
                return;
            }
            return;
        }
        this.mAlbumCache.add(album.mAlbumId, album);
        if (album.mTracks != null) {
            for (Track track : album.mTracks) {
                putTrack(track);
            }
        }
    }

    public void putTrack(Track track) {
        if (!isCacheable(track)) {
            if (LOGV) {
                String valueOf = String.valueOf(track);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
                sb.append("Not cacheable: ");
                sb.append(valueOf);
                Log.d("ContentCache", sb.toString());
                return;
            }
            return;
        }
        this.mTrackCache.add(track.getNormalizedNautilusId(), track);
    }

    public void putRadioStationAnnotation(String seedId, FetchRadioStationAnnotationResponseJson radioStation) {
        if (TextUtils.isEmpty(seedId)) {
            String valueOf = String.valueOf(seedId);
            Log.d("ContentCache", valueOf.length() != 0 ? "Empty seed id: ".concat(valueOf) : new String("Empty seed id: "));
            return;
        }
        this.mRadioStationAnnotationCache.add(getStationAnnotationCacheKey(seedId), radioStation);
    }

    public void putSeries(com.google.android.music.cloudclient.PodcastSeries series) {
        this.mPodcastSeriesCache.add(series.mSeriesId, series);
        if (series.mEpisodes != null) {
            for (com.google.android.music.cloudclient.PodcastEpisode podcastEpisode : series.mEpisodes) {
                putEpisode(podcastEpisode);
            }
        }
    }

    public void removeSeries(String seriesId) {
        if (TextUtils.isEmpty(seriesId)) {
            Log.w("ContentCache", "Series ID empty.");
        } else {
            this.mPodcastSeriesCache.remove(seriesId);
        }
    }

    public void putEpisode(com.google.android.music.cloudclient.PodcastEpisode episode) {
        this.mPodcastEpisodeCache.add(episode.mEpisodeId, episode);
    }

    public String getArtistArtUrl(String artistId) {
        return (String) this.mGenericCache.get(getArtistArtUrlCacheKey(artistId));
    }

    public void putArtistArtUrl(String artistId, String url) {
        if (TextUtils.isEmpty(artistId) || TextUtils.isEmpty(url)) {
            if (LOGV) {
                Log.d("ContentCache", String.format("Not cacheable. id=%s, url=%s", artistId, url));
                return;
            }
            return;
        }
        putObject(getArtistArtUrlCacheKey(artistId), url, ExpiringCache.NEVER_EXPIRES);
    }

    public void putSearchResponse(String query, SearchClientResponseJson response) {
        if (response == null || response.entries == null) {
            Log.w("ContentCache", "Trying to insert a null search response");
            return;
        }
        putObject(getSearchCacheKey(query), response, this.mSearchTimeToLiveInMilliseconds);
        for (SearchClientResponseJson.SearchClientResponseEntry searchClientResponseEntry : response.entries) {
            if (searchClientResponseEntry.artist == null) {
                if (searchClientResponseEntry.album != null) {
                    putAlbum(searchClientResponseEntry.album);
                } else if (searchClientResponseEntry.track != null) {
                    putTrack(searchClientResponseEntry.track);
                }
            }
        }
    }

    public SearchClientResponseJson getSearchResponse(String query) {
        return (SearchClientResponseJson) this.mGenericCache.get(getSearchCacheKey(query));
    }

    public void putSearchSuggestResponse(String query, QuerySuggestionResponse response) {
        if (response == null || response.suggestions == null) {
            Log.w("ContentCache", "Trying to insert an empty suggestion response");
        } else {
            putObject(getSearchSuggestCacheKey(query), response, this.mSearchTimeToLiveInMilliseconds);
        }
    }

    public QuerySuggestionResponse getSearchSuggestResponse(String query) {
        return (QuerySuggestionResponse) this.mGenericCache.get(getSearchSuggestCacheKey(query));
    }

    public void putTopChartsResponse(String genreId, GetTopChartResponse response) {
        if (response == null || response.mTopChart == null || response.mTopChart.isEmpty()) {
            Log.w("ContentCache", "Trying to insert a null topcharts response");
            return;
        }
        putObject(getTopChartsCacheKey(genreId), response, this.mExploreTimeToLiveInMilliseconds);
        if (response.mTopChart.mAlbums != null && !response.mTopChart.mAlbums.isEmpty()) {
            for (AlbumJson albumJson : response.mTopChart.mAlbums) {
                putAlbum(albumJson);
            }
        }
        if (response.mTopChart.mTracks != null && !response.mTopChart.mTracks.isEmpty()) {
            for (Track track : response.mTopChart.mTracks) {
                putTrack(track);
            }
        }
    }

    public GetTopChartResponse getTopChartsResponse(String genreId) {
        return (GetTopChartResponse) this.mGenericCache.get(getTopChartsCacheKey(genreId));
    }

    public void removeTopChartsResponse(String genreId) {
        removeObject(getTopChartsCacheKey(genreId));
    }

    public void putExploreResponse(MusicUrl.ExploreTabType tabType, String genreId, TabJson response) {
        if (response == null || response.mGroups == null) {
            Log.w("ContentCache", "Trying to insert a null explore response");
            return;
        }
        putObject(getExploreCacheKey(tabType, genreId), response, this.mExploreTimeToLiveInMilliseconds);
        for (ExploreEntityGroupJson exploreEntityGroupJson : response.mGroups) {
            List<ExploreEntityJson> list = exploreEntityGroupJson.mEntities;
            if (list != null) {
                for (ExploreEntityJson exploreEntityJson : list) {
                    if (exploreEntityJson.mTrack != null) {
                        putTrack(exploreEntityJson.mTrack);
                    } else if (exploreEntityJson.mPlaylist == null) {
                        AlbumJson albumJson = exploreEntityJson.mAlbum;
                    }
                }
            }
        }
    }

    public TabJson getExploreResponse(MusicUrl.ExploreTabType tabType, String genreId) {
        return (TabJson) this.mGenericCache.get(getExploreCacheKey(tabType, genreId));
    }

    public void removeExploreResponse(MusicUrl.ExploreTabType tabType, String genreId) {
        removeObject(getExploreCacheKey(tabType, genreId));
    }

    public void putRecommendedNewReleasesResponse(RecommendedNewReleasesJson response) {
        if (response == null || response.mGroups == null || response.mGroups.isEmpty()) {
            Log.w("ContentCache", "Trying to insert a null recommended new release response");
            return;
        }
        putObject("newrelease_key", response, this.mExploreTimeToLiveInMilliseconds);
        List<ExploreEntityJson> list = response.mGroups.get(0).mEntities;
        if (list != null) {
            for (ExploreEntityJson exploreEntityJson : list) {
                putAlbum(exploreEntityJson.mAlbum);
            }
        }
    }

    public RecommendedNewReleasesJson getRecommendedNewReleaseResponse() {
        return (RecommendedNewReleasesJson) this.mGenericCache.get("newrelease_key");
    }

    public void removeNewReleaseResponse() {
        removeObject("newrelease_key");
    }

    public void putSharedPlaylistEntriesResponse(String shareToken, List<SyncablePlaylistEntry> response) {
        if (response == null || response.size() == 0) {
            Log.w("ContentCache", "Trying to insert a null shared playlist entries response");
        } else {
            putObject(getSharedPlaylistEntriesCacheKey(shareToken), response, this.mSharedPlaylistTimeToLiveInMilliseconds);
        }
    }

    public List<SyncablePlaylistEntry> getSharedPlaylistEntriesResponse(String shareToken) {
        return (List) this.mGenericCache.get(getSharedPlaylistEntriesCacheKey(shareToken));
    }

    public void putMusicGenresResponse(String parentGenreId, MusicGenresResponseJson response) {
        if (response == null || response.mGenres == null) {
            Log.w("ContentCache", "Trying to insert a null genres response");
        } else {
            putObject(getGenreCacheKey(parentGenreId), response, this.mExploreTimeToLiveInMilliseconds);
        }
    }

    public MusicGenresResponseJson getMusicGenresResponse(String parentGenreId) {
        return (MusicGenresResponseJson) this.mGenericCache.get(getGenreCacheKey(parentGenreId));
    }

    public void removeSharedPlaylistEntries(String shareToken) {
        removeObject(getSharedPlaylistEntriesCacheKey(shareToken));
    }

    public void putPodcastBrowseResponse(String browseId, PodcastBrowseResponseJson browseResponse) {
        Preconditions.checkNotNull(browseResponse);
        if (!browseResponse.isValid()) {
            Log.wtf("ContentCache", "Trying to insert an invalid browse response.");
        } else {
            putObject(getPodcastBrowseKey(browseId), browseResponse, this.mExploreTimeToLiveInMilliseconds);
        }
    }

    public PodcastBrowseResponseJson getPodcastBrowseResponse(String browseId) {
        return (PodcastBrowseResponseJson) this.mGenericCache.get(getPodcastBrowseKey(browseId));
    }

    public void putPodcastBrowseHierarchy(PodcastBrowseHierarchyJson browseHierarchy) {
        Preconditions.checkNotNull(browseHierarchy);
        putObject("podcast_browse_hierarchy", browseHierarchy, this.mExploreTimeToLiveInMilliseconds);
    }

    public PodcastBrowseHierarchyJson getPodcastBrowseHierarchy() {
        return (PodcastBrowseHierarchyJson) this.mGenericCache.get("podcast_browse_hierarchy");
    }

    public synchronized void setDistilledContextToken(String distilledContextToken) {
        Preconditions.checkArgument(!TextUtils.isEmpty(distilledContextToken));
        String valueOf = String.valueOf(distilledContextToken);
        Log.i("ContentCache", valueOf.length() != 0 ? "Caching new distilledContextToken: ".concat(valueOf) : new String("Caching new distilledContextToken: "));
        this.mDistilledContextTokenCache.set(distilledContextToken);
    }

    public synchronized String getDistilledContextToken() {
        return this.mDistilledContextTokenCache.get();
    }

    private void removeObject(String key) {
        if (TextUtils.isEmpty(key)) {
            Log.w("ContentCache", "Invalid argument");
        } else {
            this.mGenericCache.remove(key);
        }
    }

    private void putObject(String key, Object obj, long ttl) {
        if (TextUtils.isEmpty(key) || obj == null) {
            Log.w("ContentCache", "Invalid arguments");
        } else {
            this.mGenericCache.add(key, obj, ttl);
        }
    }

    private String getTopChartsCacheKey(String genreId) {
        Object[] objArr = new Object[2];
        objArr[0] = "topcharts";
        if (genreId == null) {
            genreId = "ROOT";
        }
        objArr[1] = genreId;
        return String.format("%s:%s", objArr);
    }

    private String getSearchCacheKey(String query) {
        return String.format("%s:%s", "search", query);
    }

    private String getSearchSuggestCacheKey(String query) {
        return String.format("%s:%s", "search_suggest", query);
    }

    private String getExploreCacheKey(MusicUrl.ExploreTabType tabType, String genreId) {
        return String.format("%s:%s:%s", "explore", tabType, genreId);
    }

    private String getSharedPlaylistEntriesCacheKey(String shareToken) {
        return String.format("%s:%s", "shared_playlist", shareToken);
    }

    private String getArtistArtUrlCacheKey(String artistId) {
        return String.format("%s:%s", "artistArtUrl", artistId);
    }

    private String getGenreCacheKey(String parentGenreId) {
        Object[] objArr = new Object[2];
        objArr[0] = "genre";
        if (parentGenreId == null) {
            parentGenreId = "ROOT";
        }
        objArr[1] = parentGenreId;
        return String.format("%s:%s", objArr);
    }

    private String getStationAnnotationCacheKey(String seedId) {
        return String.format("%s:%s", "radio_annotation", seedId);
    }

    private String getPodcastBrowseKey(String browseId) {
        return String.format("%s:%s", "podcast_browse", browseId);
    }

    private boolean isCacheable(Track track) {
        return (track == null || track.mNautilusId == null) ? false : true;
    }

    private boolean isCacheable(AlbumJson album) {
        return (album == null || album.mAlbumId == null || album.mTracks == null) ? false : true;
    }

    private boolean isCacheable(ArtistJson artist) {
        return (artist == null || artist.mArtistId == null || artist.mAlbums == null) ? false : true;
    }

    private static long getTtlInMilliseconds(ContentResolver contentResolver, String key, int defaultValueKey) {
        return TimeUnit.SECONDS.toMillis(Gservices.getInt(contentResolver, key, defaultValueKey));
    }

    private static <T> ExpiringCache<T> newObjectCache(ContentResolver contentResolver, String ttlKey, int ttlDefault, Clock clock) {
        return new ExpiringCache<>(Gservices.getInt(contentResolver, "music_memory_cache_capacity", 200), getTtlInMilliseconds(contentResolver, ttlKey, ttlDefault), clock);
    }

    private static <T> ExpiringCache<T> newSmallObjectCache(ContentResolver contentResolver, String ttlKey, int ttlDefault, Clock clock) {
        return new ExpiringCache<>(Gservices.getInt(contentResolver, "music_memory_cache_capacity_small", 20), getTtlInMilliseconds(contentResolver, ttlKey, ttlDefault), clock);
    }

    public void clear() {
        this.mGenericCache.clear();
        this.mAlbumCache.clear();
        this.mArtistCache.clear();
        this.mTrackCache.clear();
        this.mRadioStationAnnotationCache.clear();
        this.mPodcastEpisodeCache.clear();
        this.mPodcastSeriesCache.clear();
        this.mDistilledContextTokenCache.clear();
    }
}
