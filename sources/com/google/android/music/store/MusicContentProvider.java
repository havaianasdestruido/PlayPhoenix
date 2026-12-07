package com.google.android.music.store;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import com.google.android.music.ApplicationSetup;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.LazyProvider;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.cache.DiskCache;
import com.google.android.music.cache.VersionedCache;
import com.google.android.music.cloudclient.ActivityEventResultJson;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.RadioEditStationsResponse;
import com.google.android.music.cloudclient.RecordRealTimeUserActivityResponseJson;
import com.google.android.music.cloudclient.RemoteTrackId;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.content.providers.DelegatedContentProvider;
import com.google.android.music.content.providers.DelegatedContentProviderRegistry;
import com.google.android.music.download.cache.CacheLocationManager;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.icing.database.TopAlbumsDatabaseRepository;
import com.google.android.music.icing.database.TopArtistsDatabaseRepository;
import com.google.android.music.icing.database.TopTracksDatabaseRepository;
import com.google.android.music.innerjam.database.InnerjamDismissalsDatabaseRepository;
import com.google.android.music.keepon.provider.BestGuessDelegatedContentProvider;
import com.google.android.music.keepon.provider.KeepOnDelegatedContentProvider;
import com.google.android.music.log.Log;
import com.google.android.music.messages.MessagesCloudRepository;
import com.google.android.music.messages.MessagesLocalRepository;
import com.google.android.music.messages.provider.MessagesDelegatedContentProvider;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.LazyInitializedContentProvider;
import com.google.android.music.provider.contracts.AdaptiveHomeContract;
import com.google.android.music.provider.contracts.KeepOnWearOptOutContract;
import com.google.android.music.provider.contracts.MainstageContract;
import com.google.android.music.provider.implementations.AdaptiveHomeDelegatedContentProvider;
import com.google.android.music.provider.implementations.AdaptivePageDelegatedContentProvider;
import com.google.android.music.provider.implementations.UserQuizDelegatedContentProvider;
import com.google.android.music.search.RemoteSearchSuggestHandler;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.utils.DatabaseWrapperProvider;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.DistilledContextTokenProvider;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MetajamIdUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async2.MusicExecutors;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class MusicContentProvider extends LazyInitializedContentProvider {
    private static final Set<String> AUDIO_FALLBACK_ON_MERGE_COLS;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    static HashMap<String, String> sAlbumArtistsProjectionMap;
    static HashMap<String, String> sAlbumsProjectionMap;
    private static HashMap<String, String> sAutoPlaylistMembersProjectionMap;
    private static HashMap<String, String> sAutoPlaylistsProjectionMap;
    static HashMap<String, String> sCloudQueueProjection;
    private static HashMap<String, String> sGenresProjectionMap;
    private static HashMap<String, String> sGroupedMusicProjectionMap;
    private static HashMap<String, String> sKeepOnMembersProjectionMap;
    private static HashMap<String, String> sKeepOnProjectionMap;
    private static HashMap<String, String> sKeepOnWearOptOutsProjectionMap;
    private static HashMap<String, String> sMusicProjectionMap;
    private static HashMap<String, String> sPlaylistMembersProjectionMap;
    private static HashMap<String, String> sPlaylistsProjectionMap;
    static HashMap<String, String> sQueueProjection;
    private static HashMap<String, String> sRadioProjectionMap;
    private static HashMap<String, String> sSideloadedWearOptInsProjectionMap;
    private static HashMap<String, String> sSuggestedSeedsMap;
    static HashMap<String, String> sTrackArtistsProjectionMap;
    private static final UriMatcher sUriMatcher;
    private VersionedCache mAdaptiveHomeCache;
    private VersionedCache mAdaptiveHomeFilesCache;
    private LazyProvider<ArtContentProviderHelper> mArtContentProviderHelperProvider;
    private BrowseStationsCache mBrowseStationsCache;
    private BrowseStationsContentProviderHelper mBrowseStationsContentProviderHelper;
    private Clock mClock;
    private ContentCache mContentCache;
    private ContentDiskCache mContentDiskCache;
    private DiskCache mEntityBrowserCache;
    private ExecutorService mExecutor;
    private InnerjamDismissalsContentProviderHelper mInnerjamDismissalsContentProviderHelper;
    MusicCloud mMusicCloud;
    LazyProvider<MusicEventLogger> mMusicEventLoggerProvider;
    private MusicPreferences mMusicPreferences;
    private NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private PlaylistContentProviderHelper mPlaylistContentProviderHelper;
    private LazyProvider<SharedContentProviderHelper> mSharedContentProviderHelperProvider;
    private SituationsCache mSituationsCache;
    private SituationsContentProviderHelper mSituationsContentProviderHelper;
    private Store mStore;
    private TopChartsContentProviderHelper mTopChartsContentProviderHelper;
    private final Object mSetAccountLock = new Object();
    private DelegatedContentProviderRegistry mDelegatedContentProviderRegistry = new DelegatedContentProviderRegistry();

    static {
        HashSet hashSet = new HashSet();
        AUDIO_FALLBACK_ON_MERGE_COLS = hashSet;
        hashSet.add("trackAvailableForSubscription");
        AUDIO_FALLBACK_ON_MERGE_COLS.add("trackAvailableForPurchase");
        UriMatcher uriMatcher = new UriMatcher(-1);
        sUriMatcher = uriMatcher;
        uriMatcher.addURI("com.google.android.music.MusicContent", "audio", 300);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "audio/selected/*", 306);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "audio/*", 301);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "DownloadQueue/music", 1000);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "DownloadQueue/podcasts", 1001);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "play", 305);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "search/clustered/*", 1160);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "search/clustered", 1161);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "search_suggest_regex_query/*", 1124);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "search_suggest_regex_query", 1125);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "searchsuggest/local", 1113);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "searchsuggest/local/*", 1112);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "searchsuggest/remote", 1123);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "searchsuggest/remote/*", 1122);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "soundsearchresult", 1150);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "topcharts/*", 4001);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "album/*/audio", 302);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "artists/*/audio", 303);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "playlists", 600);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "playlists/suggested", 604);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "playlists/recent", 605);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "playlists/#", 601);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "playlists/#/members", 602);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "playlists/#/members/#", 603);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "auto_playlists", 620);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "auto_playlists/#", 621);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "auto_playlists/#/members", 622);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "genres", 700);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "genres/#/members", 701);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "genres/#/album", 702);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "genres/#", 704);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "albumart/#", 800);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "playlistfauxart/#", 802);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "artistfauxart/#", 801);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "albumorfauxart/#", 803);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "largealbumart/#", 805);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "albumfauxart/#", 804);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "urlart", 806);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "Recent", 900);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "Mainstage", 1800);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "KeepOn", 950);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "KeepOn/#", 951);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "KeepOn/album/*", 953);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "KeepOn/auto_playlists/*", 954);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "KeepOn/radio_stations/#", 955);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "KeepOn/playlists/#", 956);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "KeepOn/#/members", 952);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "KeepOnWearOptOuts", 960);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "KeepOnWearOptOuts/KeepOn/#", 961);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "KeepOnWearOptOuts/KeepOn/#/nodeid/*", 962);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "SideloadedWearOptIns", 970);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "SideloadedWearOptIns/album/#", 971);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "SideloadedWearOptIns/album/#/nodeid/*", 972);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "SideloadedWearOptIns/playlists/#", 973);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "SideloadedWearOptIns/playlists/#/nodeid/*", 974);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "MediaStore/audio/#", 1200);
        sUriMatcher.addURI("com.google.android.music.MusicContent", PublicContentProviderConstants.Account.PATH, 1300);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "isNautilusEnabled", 1301);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "isAcceptedUser", 1302);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "setAccount", 1303);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "clearCaches", 1304);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "seeds", 1400);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "seeds/#", 1401);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "remote", 1500);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "explore/recommended", 1600);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "explore/recommended/#", 1601);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "explore/topcharts", 1610);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "explore/topcharts/#", 1611);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "explore/newreleases", 1620);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "explore/newreleases/#", 1621);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "explore/genres", 1630);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "explore/genres/*", 1631);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "explore/recommended_newreleases", 1640);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "radio_stations", 1700);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "radio_stations/#", 1701);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "radio_stations/recent", 1702);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "radio_stations/radio_annotation", 1703);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "radio_stations/artist_cluster", 1704);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "radio_stations/station_cluster", 1705);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "radio_stations/seed", 1706);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "radio_stations/radio_annotation/clusters", 1707);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "shared_with_me_playlist/members/*", 1901);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "shared_with_me_playlist/*", 1900);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "queue", 2000);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "queue/#", 2001);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "playlist_share_state/#", 3001);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "music_user_content", 2100);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "podcast/series/*", 2201);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "podcast/episode/byid/*", 2203);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "podcast/episode/byseries/*", 2202);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "podcast/series", 2200);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "podlist/*", 2204);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "podcast/episode/bypodlist/*", 2205);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "podcast/browse/*", 2206);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "situations/situation-id/*", 3107);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "situations/topsituationheader", 3101);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "situations/topsituation", 3102);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "situations/subsituations/*/", 3103);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "situations/radio_stations/*/", 3104);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "situations/driving_situation", 3105);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "situations/fitness_situation", 3106);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "distilledcontext", 5200);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "innerjam/*", 3200);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "innerjam/*/*", 3200);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "browse_stations/top_categories", 5000);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "browse_stations/sub_categories/*/", 5001);
        sUriMatcher.addURI("com.google.android.music.MusicContent", "browse_stations/radio_stations/*/", 5002);
        HashMap<String, String> hashMap = new HashMap<>();
        sMusicProjectionMap = hashMap;
        addMapping(hashMap, "_id", "MUSIC.Id");
        addMapping(sMusicProjectionMap, "audio_id", "MUSIC.Id");
        addMapping(sMusicProjectionMap, "playCount", "PlayCount");
        addAudioMapping(sMusicProjectionMap, false);
        addExistsAndCountMapping(sMusicProjectionMap, "count(*)");
        addCategoryMappings(sMusicProjectionMap, true, false);
        HashMap<String, String> hashMap2 = new HashMap<>();
        sGroupedMusicProjectionMap = hashMap2;
        addMapping(hashMap2, "_id", "MUSIC.Id");
        addMapping(sGroupedMusicProjectionMap, "audio_id", "MUSIC.Id");
        addMapping(sGroupedMusicProjectionMap, "playCount", "PlayCount");
        addAudioMapping(sGroupedMusicProjectionMap, true);
        addExistsAndCountMapping(sGroupedMusicProjectionMap, "count(distinct(SongId))");
        addCategoryMappings(sGroupedMusicProjectionMap, true, true);
        HashMap<String, String> hashMap3 = new HashMap<>();
        sGenresProjectionMap = hashMap3;
        addMapping(hashMap3, "_id", "GenreId");
        addMapping(sGenresProjectionMap, "name", "Genre");
        addMapping(sGenresProjectionMap, "CanonicalGenre");
        addMapping(sGenresProjectionMap, "album", "Album");
        addMapping(sGenresProjectionMap, "AlbumArtist", "AlbumArtist");
        addMapping(sGenresProjectionMap, "album_id", "AlbumId");
        addMapping(sGenresProjectionMap, "SongCount", "count(distinct MUSIC.SongId)");
        addMapping(sGenresProjectionMap, "genreServerId", "null");
        addMapping(sGenresProjectionMap, "subgenreCount", "null");
        addExistsAndCountMapping(sGenresProjectionMap, "count(distinct GenreId)");
        addCategoryMappings(sGenresProjectionMap, false, true);
        HashMap<String, String> hashMap4 = new HashMap<>();
        sAlbumArtistsProjectionMap = hashMap4;
        addMapping(hashMap4, "_id", "AlbumArtistId");
        addMapping(sAlbumArtistsProjectionMap, "artist", "AlbumArtist");
        addMapping(sAlbumArtistsProjectionMap, "artistSort", "CanonicalAlbumArtist");
        addMapping(sAlbumArtistsProjectionMap, "isTrackOnly", "0");
        addExistsAndCountMapping(sAlbumArtistsProjectionMap, "count(distinct AlbumArtistId)");
        addCategoryMappings(sAlbumArtistsProjectionMap, false, true);
        addMapping(sAlbumArtistsProjectionMap, "ArtistMetajamId", "(SELECT m1.ArtistMetajamId FROM MUSIC as m1  WHERE m1.ArtistId=MUSIC.AlbumArtistId AND m1.ArtistMetajamId NOT NULL  GROUP BY m1.ArtistMetajamId ORDER BY count(1) DESC LIMIT 1)");
        addMapping(sAlbumArtistsProjectionMap, "artworkUrl", "(SELECT m1.ArtistArtLocation FROM MUSIC as m1  WHERE m1.ArtistId=MUSIC.AlbumArtistId AND m1.ArtistMetajamId NOT NULL AND m1.ArtistArtLocation NOT NULL GROUP BY m1.ArtistMetajamId ORDER BY count(1) DESC LIMIT 1)");
        addNullArtistDescMappings(sAlbumArtistsProjectionMap);
        HashMap<String, String> hashMap5 = new HashMap<>();
        sTrackArtistsProjectionMap = hashMap5;
        addMapping(hashMap5, "_id", "ArtistId");
        addMapping(sTrackArtistsProjectionMap, "artist", "Artist");
        addMapping(sTrackArtistsProjectionMap, "artistSort", "CanonicalArtist");
        addMapping(sTrackArtistsProjectionMap, "isTrackOnly", TrackJson.MEDIA_TYPE_TRACK);
        addMapping(sTrackArtistsProjectionMap, "artworkUrl", "max(ArtistArtLocation)");
        addExistsAndCountMapping(sTrackArtistsProjectionMap, "count(distinct ArtistId)");
        addCategoryMappings(sTrackArtistsProjectionMap, false, true);
        addMapping(sTrackArtistsProjectionMap, "KeepOnId", "null");
        addMapping(sTrackArtistsProjectionMap, "ArtistMetajamId", "max(ArtistMetajamId)");
        addNullArtistDescMappings(sTrackArtistsProjectionMap);
        HashMap<String, String> hashMap6 = new HashMap<>();
        sAlbumsProjectionMap = hashMap6;
        addMapping(hashMap6, "_id", "MUSIC.AlbumId");
        addMapping(sAlbumsProjectionMap, "album_id", "MUSIC.AlbumId");
        addMapping(sAlbumsProjectionMap, "album_name", "Album");
        addMapping(sAlbumsProjectionMap, "album_sort", "CanonicalAlbum");
        addMapping(sAlbumsProjectionMap, "album_art", "(SELECT AlbumArtLocation FROM MUSIC as t1 WHERE t1.AlbumId=MUSIC.AlbumId AND t1.AlbumArtLocation NOT NULL ORDER BY LocalCopyType DESC LIMIT 1)");
        addMapping(sAlbumsProjectionMap, "album_artist", "AlbumArtist");
        addMapping(sAlbumsProjectionMap, "album_artist_sort", "CanonicalAlbumArtist");
        addMapping(sAlbumsProjectionMap, "album_artist_id", "AlbumArtistId");
        addMapping(sAlbumsProjectionMap, "SongCount", "count(distinct MUSIC.SongId)");
        addMapping(sAlbumsProjectionMap, "HasDifferentTrackArtists", "((min(MUSIC.ArtistId) != MUSIC.AlbumArtistId) OR (max(MUSIC.ArtistId) != MUSIC.AlbumArtistId))");
        addMapping(sAlbumsProjectionMap, "isAllLocal", "NOT EXISTS(select 1 from MUSIC AS m  WHERE MUSIC.AlbumId=m.AlbumId GROUP BY m.SongId HAVING MAX(m.LocalCopyType = 0) LIMIT 1)");
        addMapping(sAlbumsProjectionMap, "StoreAlbumId", "max(StoreAlbumId)");
        addMapping(sAlbumsProjectionMap, "ArtistMetajamId", "(SELECT m1.ArtistMetajamId FROM MUSIC as m1  WHERE m1.ArtistId=MUSIC.AlbumArtistId AND m1.ArtistMetajamId NOT NULL  GROUP BY m1.ArtistMetajamId ORDER BY count(1) DESC LIMIT 1)");
        addMapping(sAlbumsProjectionMap, "hasPersistNautilus", "EXISTS(select 1 from MUSIC AS m  WHERE MUSIC.AlbumId=m.AlbumId AND +m.TrackType = 5 LIMIT 1)");
        addNullNautilusMappings(sAlbumsProjectionMap);
        addExistsAndCountMapping(sAlbumsProjectionMap, "count(distinct MUSIC.AlbumId)");
        addCategoryMappings(sAlbumsProjectionMap, true, true);
        addMapping(sAlbumsProjectionMap, "album_year", "max(Year)");
        addMapping(sAlbumsProjectionMap, "album_description", "null");
        addMapping(sAlbumsProjectionMap, "album_description_attr_source_title", "null");
        addMapping(sAlbumsProjectionMap, "album_description_attr_source_url", "null");
        addMapping(sAlbumsProjectionMap, "album_description_attr_license_title", "null");
        addMapping(sAlbumsProjectionMap, "album_description_attr_license_url", "null");
        addMapping(sAlbumsProjectionMap, "AlbumExplicitType", "null");
        addMapping(sAlbumsProjectionMap, "ArtistId", "MUSIC.ArtistId");
        HashMap<String, String> hashMap7 = new HashMap<>();
        sPlaylistsProjectionMap = hashMap7;
        addMapping(hashMap7, "_id", "LISTS.Id");
        addMapping(sPlaylistsProjectionMap, "playlist_name", "LISTS.Name");
        addMapping(sPlaylistsProjectionMap, "playlist_name_sort", "LISTS.NameSort");
        addMapping(sPlaylistsProjectionMap, "playlist_description", "Description");
        addMapping(sPlaylistsProjectionMap, "playlist_owner_name", "OwnerName");
        addMapping(sPlaylistsProjectionMap, "playlist_share_token", "ShareToken");
        addMapping(sPlaylistsProjectionMap, "playlist_art_url", "ListArtworkLocation");
        addMapping(sPlaylistsProjectionMap, "playlist_owner_profile_photo_url", "OwnerProfilePhotoUrl");
        addMapping(sPlaylistsProjectionMap, "playlist_id", "LISTS.Id");
        addExistsAndCountMapping(sPlaylistsProjectionMap, "count(*)");
        addMapping(sPlaylistsProjectionMap, "isAllLocal", "NOT EXISTS(select 1 from MUSIC AS m, LISTITEMS as i WHERE i.ListId=LISTS.Id AND m.Id=i.MusicId GROUP BY m.SongId HAVING MAX(m.LocalCopyType = 0) LIMIT 1)");
        addMapping(sPlaylistsProjectionMap, "hasLocal", "EXISTS (SELECT 1 FROM LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE (ListId=LISTS.Id) AND LocalCopyType IN (100,200,300) LIMIT 1)");
        addMapping(sPlaylistsProjectionMap, "hasRemote", "EXISTS (SELECT 1 FROM LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE (ListId=LISTS.Id) AND LocalCopyType != 300 LIMIT 1)");
        addMapping(sPlaylistsProjectionMap, "playlist_type", "ListType");
        addMapping(sPlaylistsProjectionMap, "SourceAccount", "SourceAccount");
        addMapping(sPlaylistsProjectionMap, "SourceId", "SourceId");
        addKeepOnMapping(sPlaylistsProjectionMap);
        HashMap<String, String> hashMap8 = new HashMap<>();
        sPlaylistMembersProjectionMap = hashMap8;
        addMapping(hashMap8, "_id", "LISTITEMS.Id");
        addMapping(sPlaylistMembersProjectionMap, "audio_id", "MUSIC.Id");
        addMapping(sPlaylistMembersProjectionMap, "playlist_id", "LISTS.Id");
        addAudioMapping(sPlaylistMembersProjectionMap, false);
        addExistsAndCountMapping(sPlaylistMembersProjectionMap, "count(*)");
        addCategoryMappings(sPlaylistMembersProjectionMap, false, false);
        HashMap<String, String> hashMap9 = new HashMap<>();
        sAutoPlaylistsProjectionMap = hashMap9;
        addExistsAndCountMapping(hashMap9, "count(*)");
        addKeepOnMapping(sAutoPlaylistsProjectionMap);
        addMapping(sAutoPlaylistsProjectionMap, "playlist_type", "ListType");
        HashMap<String, String> hashMap10 = new HashMap<>();
        sAutoPlaylistMembersProjectionMap = hashMap10;
        addMapping(hashMap10, "_id", "MUSIC.Id");
        addMapping(sAutoPlaylistMembersProjectionMap, "audio_id", "MUSIC.Id");
        addAudioMapping(sAutoPlaylistMembersProjectionMap, false);
        addExistsAndCountMapping(sAutoPlaylistMembersProjectionMap, "count(distinct MUSIC.SongId)");
        addCategoryMappings(sAutoPlaylistMembersProjectionMap, false, true);
        HashMap<String, String> hashMap11 = new HashMap<>();
        sKeepOnProjectionMap = hashMap11;
        addMapping(hashMap11, "KeepOnId", "KEEPON.KeepOnId");
        addMapping(sKeepOnProjectionMap, "ListId", "KEEPON.ListId");
        addMapping(sKeepOnProjectionMap, "AlbumId", "KEEPON.AlbumId");
        addMapping(sKeepOnProjectionMap, "AutoListId", "KEEPON.AutoListId");
        addMapping(sKeepOnProjectionMap, "RadioStationId", "KEEPON.RadioStationId");
        addMapping(sKeepOnProjectionMap, "DateAdded", "KEEPON.DateAdded");
        addMapping(sKeepOnProjectionMap, "songCount", "SongCount");
        addMapping(sKeepOnProjectionMap, "downloadedSongCount", "DownloadedSongCount");
        addExistsAndCountMapping(sKeepOnProjectionMap, "count(*)");
        HashMap<String, String> hashMap12 = new HashMap<>();
        sKeepOnMembersProjectionMap = hashMap12;
        addAudioMapping(hashMap12, false);
        addMapping(sKeepOnMembersProjectionMap, "audio_id", "MUSIC.Id");
        addExistsAndCountMapping(sKeepOnMembersProjectionMap, "count(*)");
        addCategoryMappings(sKeepOnMembersProjectionMap, false, false);
        HashMap<String, String> hashMap13 = new HashMap<>();
        sKeepOnWearOptOutsProjectionMap = hashMap13;
        addMapping(hashMap13, "KeepOnId", "KEEP_ON_WEAR_OPT_OUTS.KeepOnId");
        addMapping(sKeepOnWearOptOutsProjectionMap, "WearNodeId", "KEEP_ON_WEAR_OPT_OUTS.WearNodeId");
        addExistsAndCountMapping(sKeepOnWearOptOutsProjectionMap, "count(*)");
        HashMap<String, String> hashMap14 = new HashMap<>();
        sSideloadedWearOptInsProjectionMap = hashMap14;
        addMapping(hashMap14, "AlbumId", "SIDELOADED_WEAR_OPT_INS.AlbumId");
        addMapping(sSideloadedWearOptInsProjectionMap, "ListId", "SIDELOADED_WEAR_OPT_INS.ListId");
        addMapping(sSideloadedWearOptInsProjectionMap, "WearNodeId", "SIDELOADED_WEAR_OPT_INS.WearNodeId");
        addExistsAndCountMapping(sSideloadedWearOptInsProjectionMap, "count(*)");
        HashMap<String, String> hashMap15 = new HashMap<>();
        sSuggestedSeedsMap = hashMap15;
        addMapping(hashMap15, "_id", "SUGGESTED_SEEDS.Id");
        addMapping(sSuggestedSeedsMap, "SeedAudioId", "MUSIC.Id");
        addAudioMapping(sSuggestedSeedsMap, false);
        addMapping(sSuggestedSeedsMap, "SeedListId");
        addExistsAndCountMapping(sSuggestedSeedsMap, "count(*)");
        addMapping(sSuggestedSeedsMap, "hasLocal", "LocalCopyType IN (100,200,300)");
        addMapping(sSuggestedSeedsMap, "hasRemote", TrackJson.MEDIA_TYPE_TRACK);
        addMapping(sSuggestedSeedsMap, "SeedTrackSourceId", "SeedTrackSourceId");
        HashMap<String, String> hashMap16 = new HashMap<>();
        sRadioProjectionMap = hashMap16;
        addMapping(hashMap16, "_id", "Id");
        addExistsAndCountMapping(sRadioProjectionMap, "count(*)");
        addDefaultRadioMappings(sRadioProjectionMap);
        addKeepOnMapping(sRadioProjectionMap);
        addMapping(sRadioProjectionMap, "hasLocal", "EXISTS (SELECT 1 FROM RADIO_SONGS JOIN MUSIC ON (RADIO_SONGS.MusicId=MUSIC.Id)  WHERE (RadioStationId=RADIO_STATIONS.Id) AND LocalCopyType IN (100,200,300) LIMIT 1)");
        addMapping(sRadioProjectionMap, "hasRemote", TrackJson.MEDIA_TYPE_TRACK);
        HashMap<String, String> hashMap17 = new HashMap<>();
        sQueueProjection = hashMap17;
        addMapping(hashMap17, "_id", "QUEUE_ITEMS.Id");
        addMapping(sQueueProjection, "audio_id", "MUSIC.Id");
        addAudioMapping(sQueueProjection, false);
        addMapping(sQueueProjection, "trackId", "MusicId");
        addMapping(sQueueProjection, "itemState", "State");
        addMapping(sQueueProjection, "containerId", "QUEUE_CONTAINERS.ContainerId");
        addMapping(sQueueProjection, "containerType", "QUEUE_CONTAINERS.Type");
        addMapping(sQueueProjection, "containerName", "QUEUE_CONTAINERS.Name");
        addMapping(sQueueProjection, "containerExtId", "QUEUE_CONTAINERS.ExtId");
        addMapping(sQueueProjection, "containerExtData", "QUEUE_CONTAINERS.ExtData");
        addMapping(sQueueProjection, "wentryId", "QUEUE_ITEMS.WentryId");
        addMapping(sQueueProjection, "CloudQueueId", "QUEUE_ITEMS.CloudQueueId");
        addMapping(sQueueProjection, "localCopyType", "MUSIC.LocalCopyType");
        addMapping(sQueueProjection, "sourceAccount", "MUSIC.SourceAccount");
        addMapping(sQueueProjection, "sourceId", "MUSIC.SourceId");
        addCategoryMappings(sQueueProjection, false, false);
        addExistsAndCountMapping(sQueueProjection, "count(*)");
        HashMap<String, String> hashMap18 = new HashMap<>();
        sCloudQueueProjection = hashMap18;
        addMapping(hashMap18, "_id", "CLOUD_QUEUE_ITEMS.Id");
        addMapping(sCloudQueueProjection, "audio_id", "MUSIC.Id");
        addAudioMapping(sCloudQueueProjection, false);
        addMapping(sCloudQueueProjection, "trackId", "MusicId");
        addMapping(sCloudQueueProjection, "itemState", "State");
        addMapping(sCloudQueueProjection, "containerId", "CLOUD_QUEUE_CONTAINERS.ContainerId");
        addMapping(sCloudQueueProjection, "containerType", "CLOUD_QUEUE_CONTAINERS.Type");
        addMapping(sCloudQueueProjection, "containerName", "CLOUD_QUEUE_CONTAINERS.Name");
        addMapping(sCloudQueueProjection, "wentryId", "CLOUD_QUEUE_ITEMS.WentryId");
        addMapping(sCloudQueueProjection, "CloudQueueId", "CLOUD_QUEUE_ITEMS.CloudQueueId");
        addMapping(sCloudQueueProjection, "localCopyType", "MUSIC.LocalCopyType");
        addMapping(sCloudQueueProjection, "sourceAccount", "MUSIC.SourceAccount");
        addMapping(sCloudQueueProjection, "sourceId", "MUSIC.SourceId");
        addCategoryMappings(sCloudQueueProjection, false, false);
        addExistsAndCountMapping(sCloudQueueProjection, "count(*)");
    }

    private void injectDependencies() {
        if (this.mClock == null) {
            this.mClock = Factory.getClock();
        }
        if (this.mMusicCloud == null) {
            this.mMusicCloud = Factory.getMusicCloud(getContext());
        }
        if (this.mMusicEventLoggerProvider == null) {
            this.mMusicEventLoggerProvider = Factory.getMusicEventLoggerProvider(getContext());
        }
        if (this.mStore == null) {
            this.mStore = Store.getInstance(getContext());
        }
        if (this.mNetworkConnectivityMonitor == null) {
            this.mNetworkConnectivityMonitor = Factory.getNetworkConnectivityMonitor(getContext());
        }
        if (this.mMusicPreferences == null) {
            this.mMusicPreferences = Factory.getMusicPreferences(getContext());
        }
        if (this.mAdaptiveHomeCache == null) {
            this.mAdaptiveHomeCache = Factory.getAdaptiveHomeCache(getContext());
        }
        if (this.mAdaptiveHomeFilesCache == null) {
            this.mAdaptiveHomeFilesCache = Factory.getAdaptiveHomeFilesCache(getContext());
        }
        if (this.mEntityBrowserCache == null) {
            this.mEntityBrowserCache = Factory.getEntityBrowserCache(getContext());
        }
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected void initialize() {
        ApplicationSetup.init(getContext());
        injectDependencies();
        this.mExecutor = MusicExecutors.newFullyConfiguredThreadPoolExecutorService(1, 2, 3L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryBuilder().setNameFormat("MusicContentProvider worker thread: %d").build());
        this.mContentCache = ContentCache.getInstance(getContext());
        this.mContentDiskCache = new ContentDiskCache(getContext(), this.mClock);
        this.mSituationsCache = new SituationsCache(getContext(), this.mNetworkConnectivityMonitor, this.mMusicCloud, this.mClock, this.mContentCache);
        this.mBrowseStationsCache = new BrowseStationsCache(getContext(), this.mNetworkConnectivityMonitor);
        this.mBrowseStationsContentProviderHelper = new BrowseStationsContentProviderHelper(getContext(), this.mBrowseStationsCache);
        this.mInnerjamDismissalsContentProviderHelper = new InnerjamDismissalsContentProviderHelper(getContext(), new InnerjamDismissalsDatabaseRepository(this.mStore, this.mClock));
        this.mArtContentProviderHelperProvider = new LazyProvider<ArtContentProviderHelper>() { // from class: com.google.android.music.store.MusicContentProvider.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.music.LazyProvider
            public ArtContentProviderHelper create() {
                return new ArtContentProviderHelper(MusicContentProvider.this.getContext(), MusicContentProvider.this.mStore, MusicContentProvider.sUriMatcher, MusicContentProvider.this.mNetworkConnectivityMonitor, Factory.getArtDownloader(MusicContentProvider.this.getContext()), new LoggableHandler("ArtCPHelperHandler"), Factory.getArtCacheManager(MusicContentProvider.this.getContext()));
            }
        };
        this.mPlaylistContentProviderHelper = new PlaylistContentProviderHelper(getContext(), this.mMusicCloud, this.mNetworkConnectivityMonitor, this.mStore, new PlayListDatabaseRepository(getContext()));
        this.mSharedContentProviderHelperProvider = new LazyProvider<SharedContentProviderHelper>() { // from class: com.google.android.music.store.MusicContentProvider.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.music.LazyProvider
            public SharedContentProviderHelper create() {
                return new SharedContentProviderHelper(MusicContentProvider.this.getContext(), MusicContentProvider.this.mContentCache, MusicContentProvider.this.mMusicCloud, MusicContentProvider.this.mMusicEventLoggerProvider.get(), MusicContentProvider.this.mStore);
            }
        };
        this.mSituationsContentProviderHelper = new SituationsContentProviderHelper(getContext(), this.mSituationsCache, this.mContentCache);
        this.mTopChartsContentProviderHelper = new TopChartsContentProviderHelper(getContext(), this.mContentCache, this.mMusicCloud);
        CacheLocationManager.getInstance(getContext());
        this.mDelegatedContentProviderRegistry.register(new KeepOnDelegatedContentProvider(getContext(), this.mStore));
        this.mDelegatedContentProviderRegistry.register(new BestGuessDelegatedContentProvider(this.mMusicCloud));
        this.mDelegatedContentProviderRegistry.register(new MessagesDelegatedContentProvider(new MessagesCloudRepository(getContext(), this.mContentDiskCache, new InnerjamDismissalsDatabaseRepository(this.mStore, this.mClock), this.mMusicCloud), new MessagesLocalRepository(getContext(), KeepOnManager.getInstance(getContext()), this.mNetworkConnectivityMonitor), this.mNetworkConnectivityMonitor));
        this.mDelegatedContentProviderRegistry.register(new AlbumDelegatedContentProvider(getContext(), this.mStore, this.mExecutor, this.mMusicPreferences));
        this.mDelegatedContentProviderRegistry.register(new ArtistDelegatedContentProvider(getContext(), this.mStore, this.mExecutor, this.mMusicPreferences));
        this.mDelegatedContentProviderRegistry.register(new UserQuizDelegatedContentProvider(getContext(), this.mMusicCloud));
        this.mDelegatedContentProviderRegistry.register(new AdaptiveHomeDelegatedContentProvider(new ActivityEventsUtils(this.mStore), Factory.getAdaptiveHomeCloudRepository(getContext()), this.mClock, new InnerjamOfflineScreenBuilder(getContext()), getContext(), this.mMusicPreferences));
        this.mDelegatedContentProviderRegistry.register(new AdaptivePageDelegatedContentProvider(Factory.getAdaptivePageCloudRepository(getContext())));
        this.mDelegatedContentProviderRegistry.register(new MediaArtDelegatedContentProvider(getContext(), Factory.getArtDescriptorFactory(), Factory.getArtResolver(getContext())));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isValidInteger(String value) {
        if (TextUtils.isEmpty(value)) {
            return false;
        }
        try {
            Integer.parseInt(value);
            return true;
        } catch (NumberFormatException e) {
            String valueOf = String.valueOf(value);
            Log.w("MusicContentProvider", valueOf.length() != 0 ? "Invalid integer: ".concat(valueOf) : new String("Invalid integer: "));
            return false;
        }
    }

    private Optional<DelegatedContentProvider> getDelegatedContentProvider(Uri uri) {
        return this.mDelegatedContentProviderRegistry.get(uri);
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected ParcelFileDescriptor openFileImpl(Uri uri, String mode) throws FileNotFoundException {
        Optional<DelegatedContentProvider> delegatedContentProvider = getDelegatedContentProvider(uri);
        if (delegatedContentProvider.isPresent()) {
            return delegatedContentProvider.get().openFile(uri, mode);
        }
        return this.mArtContentProviderHelperProvider.get().openArtFile(uri);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean hasCount(String[] projection) {
        boolean z;
        if (projection != null) {
            for (int i = 0; i < projection.length; i++) {
                if (projection[i].contains("count(") || "_count".equals(projection[i])) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z && projection.length > 1) {
            int length = projection.length;
            String str = projection[0];
            String str2 = projection[1];
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
            sb.append("Count can be the only column in the projection. ");
            sb.append(length);
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            throw new IllegalArgumentException(sb.toString());
        }
        return z;
    }

    private Pair<String, Boolean> getSortOrderFromQueryParam(String sortParam, boolean inGroup) {
        String str;
        boolean z = true;
        if (sortParam != null && sortParam.length() > 0) {
            if ("name".equals(sortParam)) {
                str = "MUSIC.CanonicalName";
            } else if ("album".equals(sortParam)) {
                str = "CanonicalAlbum, DiscNumber, TrackNumber, CanonicalName";
            } else if ("artist".equals(sortParam)) {
                str = "CanonicalArtist, CanonicalName";
            } else if ("date".equals(sortParam)) {
                str = inGroup ? "MAX(MUSIC.FileDate) DESC " : "MUSIC.FileDate DESC ";
                z = false;
            } else if ("ratingTimestamp".equals(sortParam)) {
                str = inGroup ? "MAX(MUSIC.RatingTimestampMicrosec) DESC, MUSIC.CanonicalName" : "MUSIC.RatingTimestampMicrosec DESC, MUSIC.CanonicalName";
            } else if ("cacheDate".equals(sortParam)) {
                str = "MUSIC.CacheDate DESC ";
            } else {
                String valueOf = String.valueOf(sortParam);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "invalid sort param ".concat(valueOf) : new String("invalid sort param "));
            }
        } else {
            str = null;
        }
        return new Pair<>(str, Boolean.valueOf(z));
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected Cursor queryImpl(Uri uri, String[] projectionIn, String selection, String[] selectionArgs, String sortOrder) {
        Optional<DelegatedContentProvider> delegatedContentProvider = getDelegatedContentProvider(uri);
        if (delegatedContentProvider.isPresent()) {
            return delegatedContentProvider.get().query(uri, projectionIn, selection, selectionArgs, sortOrder);
        }
        return query(uri, projectionIn, selection, selectionArgs, sortOrder, new CancellationSignal());
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected Cursor queryImpl(Uri uri, String[] projectionIn, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal) {
        Optional<DelegatedContentProvider> delegatedContentProvider = getDelegatedContentProvider(uri);
        if (delegatedContentProvider.isPresent()) {
            return delegatedContentProvider.get().query(uri, projectionIn, selection, selectionArgs, sortOrder, cancellationSignal);
        }
        MusicContentQuery musicContentQuery = new MusicContentQuery(uri, projectionIn, selection, selectionArgs, sortOrder, cancellationSignal);
        return query(musicContentQuery, new MusicContentQueryState(musicContentQuery));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:648:0x1241 A[Catch: all -> 0x1276, TryCatch #1 {all -> 0x1276, blocks: (B:633:0x11ad, B:634:0x11b9, B:636:0x11bf, B:637:0x11c9, B:639:0x11cf, B:642:0x11f4, B:644:0x11fa, B:646:0x1200, B:648:0x1241, B:650:0x1253, B:652:0x1259), top: B:921:0x11ad }] */
    /* JADX WARN: Removed duplicated region for block: B:937:0x1251 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v112, types: [com.google.android.music.store.CloudQueuePlayQueue] */
    /* JADX WARN: Type inference failed for: r0v173, types: [java.lang.Throwable, java.lang.InterruptedException] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.database.Cursor query(com.google.android.music.store.MusicContentQuery r22, com.google.android.music.store.MusicContentQueryState r23) {
        /*
            Method dump skipped, instructions count: 7130
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.MusicContentProvider.query(com.google.android.music.store.MusicContentQuery, com.google.android.music.store.MusicContentQueryState):android.database.Cursor");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor executeQueryWithState(Context context, Store store, MusicContentQuery query, MusicContentQueryState queryState) {
        if (store == null) {
            Log.w("MusicContentProvider", "Store null, returning null cursor.");
            return null;
        }
        if (queryState.projection != null) {
            queryState.qb.setProjectionMap(queryState.projection);
            if (LOGV) {
                String valueOf = String.valueOf(queryState.projection);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
                sb.append("projectionMap=");
                sb.append(valueOf);
                Log.d("MusicContentProvider", sb.toString());
            }
        }
        appendAndCondition(queryState.conditions, queryState.excludeClause);
        if (queryState.conditions.length() > 0) {
            String sb2 = queryState.conditions.toString();
            if (LOGV) {
                String valueOf2 = String.valueOf(sb2);
                Log.i("MusicContentProvider", valueOf2.length() != 0 ? "Append Where: ".concat(valueOf2) : new String("Append Where: "));
            }
            queryState.qb.appendWhere(sb2);
        }
        if (queryState.ignoreSelection) {
            if (query.selection != null && query.selection.length() > 0) {
                String str = query.selection;
                StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 41);
                sb3.append("Selection is not supported. '");
                sb3.append(str);
                sb3.append("' is ignored");
                throw new IllegalArgumentException(sb3.toString());
            }
            query.selection = null;
            query.selectionArgs = null;
        }
        if (LOGV) {
            String arrayToString = DebugUtils.arrayToString(query.projectionIn);
            String arrayToString2 = DebugUtils.arrayToString(query.selectionArgs);
            String valueOf3 = String.valueOf(query.uri);
            String tables = queryState.qb.getTables();
            String str2 = query.selection;
            String str3 = query.sortOrder;
            StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf3).length() + 80 + String.valueOf(tables).length() + String.valueOf(arrayToString).length() + String.valueOf(str2).length() + String.valueOf(arrayToString2).length() + String.valueOf(str3).length());
            sb4.append("Running Query: ");
            sb4.append(valueOf3);
            sb4.append(", table: ");
            sb4.append(tables);
            sb4.append(", projection: ");
            sb4.append(arrayToString);
            sb4.append(", selection: ");
            sb4.append(str2);
            sb4.append(", select args: ");
            sb4.append(arrayToString2);
            sb4.append(", sort order: ");
            sb4.append(str3);
            Log.d("MusicContentProvider", sb4.toString());
        }
        queryState.qb.setDistinct(queryState.distinct);
        DatabaseWrapper beginRead = store.beginRead();
        try {
            Cursor query2 = beginRead.query(queryState.qb, query.projectionIn, query.selection, query.selectionArgs, queryState.groupBy, queryState.having, query.sortOrder, queryState.limit, query.cancellationSignal);
            if (queryState.nautilusCursor != null) {
                query2 = queryState.mergeOnColumn != null ? NautilusContentProviderHelper.merge(queryState.nautilusCursor, query2, queryState.mergeOnColumn, queryState.fallbackOnMergeColsIdx) : NautilusContentProviderHelper.merge(queryState.nautilusCursor, query2);
            }
            if (query2 != null) {
                query2.setNotificationUri(context.getContentResolver(), query.uri);
                query2.getCount();
            }
            return query2;
        } finally {
            store.endRead(beginRead);
        }
    }

    private int getSearchResultType(boolean isGlobalSearch, boolean isDownloadedOnly) {
        boolean isConnected = this.mNetworkConnectivityMonitor.isConnected();
        int connectivityType = this.mNetworkConnectivityMonitor.getConnectivityType();
        StringBuilder sb = new StringBuilder(149);
        sb.append("getSearchResultType, Internet connection state, isConnected = ");
        sb.append(isConnected);
        sb.append(", connectivityType = ");
        sb.append(connectivityType);
        sb.append(", isGlobalSearch = ");
        sb.append(isGlobalSearch);
        sb.append(", isDownloadedOnly = ");
        sb.append(isDownloadedOnly);
        Log.d("MusicContentProvider", sb.toString());
        if (isGlobalSearch || !isConnected || isDownloadedOnly) {
            return 3;
        }
        if (isNautilusUser() || isWoodstockUser()) {
            return 2;
        }
        if (!Feature.get().isRemoteSearchToFreeUsersEnabled(getContext(), this.mMusicPreferences)) {
            return 3;
        }
        return 1;
    }

    private Account getStreamingAccount() {
        return MusicUtils.getStreamingAccount(getContext());
    }

    private boolean isNautilusUser() {
        if (!Feature.get().useDeveloperChecksMode(getContext()) && Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("isNautilusUser can only be accessed on from within music app");
        }
        checkSignatureOrSystem();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return Factory.getMusicPreferences(getContext()).isNautilusEnabled();
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    private boolean shouldShowServerSuggestions() {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return ConfigUtils.shouldShowServerSuggestions();
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    private boolean shouldShowLocalSuggestions() {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return ConfigUtils.shouldShowLocalSuggestions();
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    private boolean isWoodstockUser() {
        if (!Feature.get().useDeveloperChecksMode(getContext()) && Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("isWoodstockUser can only be accessed on from within music app");
        }
        checkSignatureOrSystem();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return Factory.getMusicPreferences(getContext()).isWoodstockEnabled();
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    private boolean isDownloadedOnlyMode() {
        Object obj = new Object();
        try {
            return MusicPreferences.getMusicPreferences(getContext(), obj).isDownloadedOnlyMode();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    private boolean isAcceptedUser() {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("isAcceptedUser can only be accessed on from within music app");
        }
        checkSignatureOrSystem();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        Object obj = new Object();
        try {
            MusicPreferences.getMusicPreferences(getContext(), obj);
            return ConfigUtils.isAcceptedUser();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor countGroups(Store store, String table, String groupByColumn) {
        return countGroups(store, table, groupByColumn, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor countGroups(Store store, String table, String groupByColumn, String condition) {
        return countGroups(store, table, groupByColumn, condition, null, null);
    }

    private static Cursor countGroups(Store store, String table, String groupByColumn, String condition, String selection, String[] selectionArgs) {
        boolean z = !TextUtils.isEmpty(condition);
        String str = "";
        if (!TextUtils.isEmpty(selection)) {
            if (z) {
                StringBuilder sb = new StringBuilder(String.valueOf(condition).length() + 8);
                sb.append(" AND (");
                sb.append(condition);
                sb.append(") ");
                str = sb.toString();
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(table).length() + 67 + String.valueOf(selection).length() + String.valueOf(str).length() + String.valueOf(groupByColumn).length());
            sb2.append("SELECT COUNT(1) AS _count FROM (SELECT 1 FROM ");
            sb2.append(table);
            sb2.append(" WHERE (");
            sb2.append(selection);
            sb2.append(") ");
            sb2.append(str);
            sb2.append(" GROUP BY ");
            sb2.append(groupByColumn);
            sb2.append(")");
            return store.executeRawQuery(sb2.toString(), selectionArgs);
        }
        if (z) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(condition).length() + 10);
            sb3.append(" WHERE (");
            sb3.append(condition);
            sb3.append(") ");
            str = sb3.toString();
        }
        StringBuilder sb4 = new StringBuilder(String.valueOf(table).length() + 57 + String.valueOf(str).length() + String.valueOf(groupByColumn).length());
        sb4.append("SELECT COUNT(1) AS _count FROM (SELECT 1 FROM ");
        sb4.append(table);
        sb4.append(str);
        sb4.append(" GROUP BY ");
        sb4.append(groupByColumn);
        sb4.append(")");
        return store.executeRawQuery(sb4.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StringBuilder appendAndCondition(StringBuilder buffer, String condition) {
        if (!TextUtils.isEmpty(condition)) {
            if (buffer.length() > 0) {
                buffer.append(" AND ");
            }
            buffer.append('(');
            buffer.append(condition);
            buffer.append(')');
        }
        return buffer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getMusicFilterIndex(Uri uri) {
        String queryParameter = uri.getQueryParameter("filter");
        if (queryParameter != null) {
            try {
                return Integer.parseInt(queryParameter);
            } catch (NumberFormatException e) {
                Log.w("MusicContentProvider", e.getMessage(), e);
                return 0;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void appendMusicFilteringCondition(StringBuilder out, Uri uri, boolean suppressDomainIndex, boolean filterExplicitTrack) {
        appendMusicFilteringCondition(out, getMusicFilterIndex(uri), suppressDomainIndex, filterExplicitTrack);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void appendMusicFilteringCondition(StringBuilder out, int filter, boolean suppressDomainIndex, boolean filterExplicitTrack) {
        if (filter != 0) {
            if (filter == 3) {
                appendAndCondition(out, Filters.appendUserAllFilter(suppressDomainIndex));
            } else {
                appendAndCondition(out, Filters.getFilter(filter));
            }
        }
        if (filterExplicitTrack) {
            appendAndCondition(out, "TrackExplicitType!=1");
        }
    }

    static void appendPlaylistFilteringCondition(StringBuilder out, Uri uri) {
        appendPlaylistFilteringCondition(out, getMusicFilterIndex(uri));
    }

    static void appendRadioFilteringCondition(StringBuilder out, Uri uri) {
        appendRadioFilteringCondition(out, getMusicFilterIndex(uri));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void appendPlaylistFilteringCondition(StringBuilder out, int filter) {
        if (filter != 0) {
            String filter2 = Filters.getFilter(filter);
            if (!TextUtils.isEmpty(filter2)) {
                appendAndCondition(out, "EXISTS (SELECT 1 FROM LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE (ListId=LISTS.Id) AND " + filter2 + " LIMIT 1)");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void appendIgnoreRecommendedPlaylistCondition(StringBuilder out) {
        appendAndCondition(out, "ListType<>51");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void appendRadioFilteringCondition(StringBuilder out, int filter) {
        if (filter != 0) {
            String filter2 = Filters.getFilter(filter);
            if (!TextUtils.isEmpty(filter2)) {
                appendAndCondition(out, "KEEPON.RadioStationId NOT NULL AND EXISTS (SELECT 1 FROM RADIO_SONGS JOIN MUSIC ON (RADIO_SONGS.MusicId=MUSIC.Id)  WHERE (RadioStationId=RADIO_STATIONS.Id) AND " + filter2 + " LIMIT 1)");
            }
        }
    }

    static void appendIgnoreRecommendedRadioCondition(StringBuilder out) {
        appendAndCondition(out, "SourceId NOT NULL ");
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected String getTypeImpl(Uri uri) {
        Optional<DelegatedContentProvider> delegatedContentProvider = getDelegatedContentProvider(uri);
        if (delegatedContentProvider.isPresent()) {
            return delegatedContentProvider.get().getType(uri);
        }
        int match = sUriMatcher.match(uri);
        if (match != 1000 && match != 1001) {
            switch (match) {
                case 300:
                case 301:
                case 302:
                case 303:
                case 304:
                case 305:
                case 306:
                case 1150:
                case 1200:
                    return "vnd.android.cursor.item/vnd.google.xaudio";
                case 704:
                    return "vnd.android.cursor.item/vnd.google.music.genre";
                case 800:
                    return "vnd.android.cursor.item/vnd.google.music.albumart";
                case 900:
                    return "vnd.android.cursor.dir/vnd.google.music.recent";
                case 1400:
                    return "vnd.android.cursor.dir/vnd.google.music.seeds";
                case 1401:
                    return "vnd.android.cursor.item/vnd.google.music.seeds";
                case 1500:
                    return "vnd.android.cursor.dir/vnd.google.xaudio";
                case 1700:
                case 1702:
                    return "vnd.android.cursor.dir/vnd.google.music.radio_stations";
                case 1701:
                case 1703:
                case 1704:
                case 1705:
                case 1706:
                case 1707:
                    return "vnd.android.cursor.item/vnd.google.music.radio_stations";
                case 1800:
                    return "vnd.android.cursor.item/vnd.google.music.mainstage";
                case 1900:
                    return "vnd.android.cursor.dir/vnd.google.music.shared_with_me_playlist";
                case 1901:
                    return "vnd.android.cursor.dir/vnd.google.music.shared_with_me_playlist.members";
                case 2200:
                case 2201:
                    return "vnd.android.cursor.dir/vnd.google.music.series";
                case 2202:
                case 2205:
                    return "vnd.android.cursor.dir/vnd.google.music.episode";
                case 2204:
                    return "vnd.android.cursor.dir/vnd.google.music.podlist";
                case 2206:
                    return "vnd.android.cursor.dir/vnd.google.music.podcastbrowse";
                case 3001:
                    return "vnd.android.cursor.dir/vnd.google.music.playlist_share_state";
                default:
                    switch (match) {
                        case 600:
                        case 604:
                        case 605:
                            return "vnd.android.cursor.dir/vnd.google.music.playlist";
                        case 601:
                            return "vnd.android.cursor.item/vnd.google.music.playlist";
                        case 602:
                            return "vnd.android.cursor.dir/vnd.google.listitems";
                        case 603:
                            return "vnd.android.cursor.item/vnd.google.listitems";
                        default:
                            switch (match) {
                                case 620:
                                    return "vnd.android.cursor.dir/vnd.google.music.autoplaylist";
                                case 621:
                                    return "vnd.android.cursor.item/vnd.google.music.autoplaylist";
                                case 622:
                                    return "vnd.android.cursor.dir/vnd.google.autolistitems";
                                default:
                                    switch (match) {
                                        case 700:
                                            return "vnd.android.cursor.dir/vnd.google.music.genre";
                                        case 701:
                                            return "vnd.android.cursor.item/vnd.google.xaudio";
                                        case 702:
                                            return "vnd.android.cursor.dir/vnd.google.music.album";
                                        default:
                                            switch (match) {
                                                case 803:
                                                case 804:
                                                case 805:
                                                    return "vnd.android.cursor.item/vnd.google.music.albumart";
                                                case 806:
                                                    return "vnd.android.cursor.item/vnd.google.music.cachedart";
                                                default:
                                                    switch (match) {
                                                        case 950:
                                                            return "vnd.android.cursor.dir/vnd.google.music.keepon";
                                                        case 951:
                                                        case 953:
                                                        case 954:
                                                        case 955:
                                                        case 956:
                                                            return "vnd.android.cursor.item/vnd.google.music.keepon";
                                                        case 952:
                                                            return "vnd.android.cursor.item/vnd.google.music.keepon.member";
                                                        default:
                                                            switch (match) {
                                                                case 960:
                                                                case 961:
                                                                case 962:
                                                                    return "vnd.android.cursor.dir/vnd.google.music.keeponwearoptout";
                                                                default:
                                                                    switch (match) {
                                                                        case 970:
                                                                        case 971:
                                                                        case 972:
                                                                        case 973:
                                                                        case 974:
                                                                            return "vnd.android.cursor.dir/vnd.google.music.sideloadedwearoptin";
                                                                        default:
                                                                            switch (match) {
                                                                                case 1300:
                                                                                case 1303:
                                                                                    return "vnd.android.cursor.item/vnd.google.music.account";
                                                                                case 1301:
                                                                                    return "vnd.android.cursor.item/vnd.google.music.config";
                                                                                case 1302:
                                                                                    return "vnd.android.cursor.item/vnd.google.music.config";
                                                                                case 1304:
                                                                                    return "vnd.android.cursor.item/vnd.google.music.clearcaches";
                                                                                default:
                                                                                    String valueOf = String.valueOf(uri);
                                                                                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 12);
                                                                                    sb.append("Unknown URI ");
                                                                                    sb.append(valueOf);
                                                                                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException(sb.toString());
                                                                                    String valueOf2 = String.valueOf(uri);
                                                                                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 31);
                                                                                    sb2.append("getType called on Unknown Uri: ");
                                                                                    sb2.append(valueOf2);
                                                                                    Log.e("MusicContentProvider", sb2.toString(), illegalArgumentException);
                                                                                    throw illegalArgumentException;
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }
        return "vnd.android.cursor.dir/vnd.google.music.downloadqueue";
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected Bundle callImpl(String method, String arg, Bundle extras) {
        checkWritePermission();
        String[] split = method.split("/");
        if (split.length != 2) {
            throw new IllegalArgumentException("Method does not match pattern: namespace/method");
        }
        Optional<DelegatedContentProvider> forCall = this.mDelegatedContentProviderRegistry.getForCall(split[0]);
        if (forCall.isPresent()) {
            return forCall.get().call(method, arg, extras);
        }
        String valueOf = String.valueOf(method);
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "Call is not supported for method: ".concat(valueOf) : new String("Call is not supported for method: "));
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected Uri insertImpl(Uri uri, ContentValues values) {
        boolean isNautilusId;
        Uri insert;
        long createPlaylist;
        checkWritePermission();
        Optional<DelegatedContentProvider> delegatedContentProvider = getDelegatedContentProvider(uri);
        if (delegatedContentProvider.isPresent()) {
            return delegatedContentProvider.get().insert(uri, values);
        }
        Context context = getContext();
        int match = sUriMatcher.match(uri);
        long j = 0;
        if (match == 306) {
            String lastPathSegment = uri.getLastPathSegment();
            int indexOf = lastPathSegment.indexOf(",");
            if (indexOf > -1) {
                isNautilusId = MusicUtils.isNautilusId(lastPathSegment.substring(0, indexOf));
            } else {
                isNautilusId = MusicUtils.isNautilusId(lastPathSegment);
            }
            if (!isNautilusId) {
                String valueOf = String.valueOf(lastPathSegment);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Cannot insert local items: ".concat(valueOf) : new String("Cannot insert local items: "));
            }
            insert = NautilusContentProviderHelper.insert(context, this.mStore, match, uri, lastPathSegment);
        } else if (match == 600) {
            String asString = values.getAsString("playlist_name");
            int intValue = values.containsKey("playlist_type") ? values.getAsInteger("playlist_type").intValue() : 0;
            String asString2 = values.getAsString("playlist_description");
            Account streamingAccount = getStreamingAccount();
            if (intValue == 71) {
                createPlaylist = this.mSharedContentProviderHelperProvider.get().createFollowedSharedPlaylist(streamingAccount, asString, asString2, values.getAsString("playlist_owner_name"), values.getAsString("playlist_share_token"), values.getAsString("playlist_art_url"), values.getAsString("playlist_owner_profile_photo_url"), values.getAsString("playlist_editor_artwork"));
            } else {
                createPlaylist = this.mPlaylistContentProviderHelper.createPlaylist(streamingAccount, asString, asString2, getShareStateParam(uri));
            }
            if (createPlaylist == 0) {
                j = createPlaylist;
                insert = null;
            } else {
                insert = MusicContent.Playlists.getPlaylistUri(createPlaylist);
                j = createPlaylist;
            }
        } else if (match == 602) {
            Long asLong = values.getAsLong("audio_id");
            int parseInt = Integer.parseInt(uri.getQueryParameter("dupeAction"));
            if (asLong == null || asLong.longValue() == 0 || values.size() != 1) {
                throw new IllegalArgumentException("When inserting playlist items, the music id must be provided and nothing else");
            }
            long parseLong = Long.parseLong(uri.getPathSegments().get(1));
            try {
                long appendPlaylistItem = this.mStore.appendPlaylistItem(parseLong, asLong.longValue(), parseInt);
                if (appendPlaylistItem < 0) {
                    insert = null;
                } else {
                    try {
                        insert = MusicContent.Playlists.Members.getPlaylistItemUri(parseLong, appendPlaylistItem);
                } catch (Throwable th) {
                        j = appendPlaylistItem;
                        Log.e("MusicContentProvider", "Failed to insert playlist item", th);
                        insert = null;
                        if (insert != null) {
                            context.getContentResolver().notifyChange(insert, (ContentObserver) null, true);
                        }
                        return insert = null;
                    }
                }
                j = appendPlaylistItem;
            } catch (FileNotFoundException e2) {
            }
        } else if (match == 960) {
            String asString3 = values.getAsString("WearNodeId");
            long longValue = values.getAsLong("KeepOnId").longValue();
            this.mStore.addKeepOnWearOptOut(asString3, longValue);
            insert = KeepOnWearOptOutContract.getKeeponWearOptOutKeepOnId(longValue);
        } else if (match == 970) {
            String asString4 = values.getAsString("WearNodeId");
            Long asLong2 = values.getAsLong("AlbumId");
            Long asLong3 = values.getAsLong("ListId");
            if ((asLong2 == null ? 1 : 0) == (asLong3 == null ? 1 : 0)) {
                throw new IllegalArgumentException("Exactly one of (album ID, list ID) must be specified");
            }
            if (asLong2 == null) {
                this.mStore.addSideloadedWearOptInForList(asString4, asLong3.longValue());
                insert = MusicContent.SideloadedWearOptIns.getSideloadedWearOptInsListIdNodeId(asString4, asLong3.longValue());
            } else {
                this.mStore.addSideloadedWearOptInForAlbum(asString4, asLong2.longValue());
                insert = MusicContent.SideloadedWearOptIns.getSideloadedWearOptInsNodeIdAlbumId(asString4, asLong2.longValue());
            }
        } else if (match == 1700) {
            long createRadioStation = this.mStore.createRadioStation(context, values.getAsString("radio_name"), values.getAsString("radio_seed_source_id"), values.getAsInteger("radio_seed_source_type").intValue(), values.getAsString("radio_art"), values.getAsString("radio_byline_text"), values.getAsString("radio_content_category"));
            if (createRadioStation == 0) {
                j = createRadioStation;
                insert = null;
            } else {
                insert = MusicContent.RadioStations.getRadioStationUri(createRadioStation);
                j = createRadioStation;
            }
        } else if (match == 1901) {
            insert = this.mSharedContentProviderHelperProvider.get().insert(match, uri);
        } else if (match == 2205) {
            insert = makePodcastContentProviderHerlper(uri, isDownloadedOnlyMode()).insertPodlist(this.mStore, uri.getLastPathSegment());
        } else if (match == 3200) {
            return this.mInnerjamDismissalsContentProviderHelper.insert(uri, values);
        } else {
            if (match == 2202) {
                String lastPathSegment2 = uri.getLastPathSegment();
                if (!MetajamIdUtils.isPodcastSeries(lastPathSegment2)) {
                    String valueOf2 = String.valueOf(lastPathSegment2);
                    throw new IllegalArgumentException(valueOf2.length() != 0 ? "Cannot insert local items: ".concat(valueOf2) : new String("Cannot insert local items: "));
                }
                insert = makePodcastContentProviderHerlper(uri, isDownloadedOnlyMode()).insertSeries(this.mStore, lastPathSegment2);
            } else if (match != 2203) {
                switch (match) {
                    case 301:
                        String lastPathSegment3 = uri.getLastPathSegment();
                        if (!MusicUtils.isNautilusId(lastPathSegment3)) {
                            String valueOf3 = String.valueOf(lastPathSegment3);
                            throw new IllegalArgumentException(valueOf3.length() != 0 ? "Cannot insert a local item: ".concat(valueOf3) : new String("Cannot insert a local item: "));
                        }
                        insert = NautilusContentProviderHelper.insert(context, this.mStore, match, uri, lastPathSegment3);
                        break;
                    case 302:
                    case 303:
                        String str = uri.getPathSegments().get(1);
                        if (!MusicUtils.isNautilusId(str)) {
                            String valueOf4 = String.valueOf(str);
                            throw new IllegalArgumentException(valueOf4.length() != 0 ? "Cannot insert a local item: ".concat(valueOf4) : new String("Cannot insert a local item: "));
                        }
                        insert = NautilusContentProviderHelper.insert(context, this.mStore, match, uri, str);
                        break;
                    default:
                        String uri2 = uri.toString();
                        StringBuilder sb = new StringBuilder(String.valueOf(uri2).length() + 49);
                        sb.append("Insert not supported on URI: ");
                        sb.append(uri2);
                        sb.append(" (match=");
                        sb.append(match);
                        sb.append(")");
                        throw new UnsupportedOperationException(sb.toString());
                }
            } else {
                String lastPathSegment4 = uri.getLastPathSegment();
                if (!MetajamIdUtils.isPodcastEpisode(lastPathSegment4)) {
                    String valueOf5 = String.valueOf(lastPathSegment4);
                    throw new IllegalArgumentException(valueOf5.length() != 0 ? "Attempted to insert an invalid episode:".concat(valueOf5) : new String("Attempted to insert an invalid episode:"));
                }
                insert = makePodcastContentProviderHerlper(uri, isDownloadedOnlyMode()).insertEpisodes(this.mStore, lastPathSegment4);
            }
        }
        if (insert != null && j != 2147483647L) {
            context.getContentResolver().notifyChange(insert, (ContentObserver) null, true);
        }
        return insert;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected int deleteImpl(Uri uri, String userWhere, String[] whereArgs) {
        int i;
        checkWritePermission();
        Optional<DelegatedContentProvider> delegatedContentProvider = getDelegatedContentProvider(uri);
        if (delegatedContentProvider.isPresent()) {
            return delegatedContentProvider.get().delete(uri, userWhere, whereArgs);
        }
        Context context = getContext();
        boolean areUpstreamTrackDeletesEnabled = MusicUtils.areUpstreamTrackDeletesEnabled(context);
        boolean z = true;
        boolean z2 = !"false".equals(uri.getQueryParameter("notify_on_delete"));
        int match = sUriMatcher.match(uri);
        ContentResolver contentResolver = context.getContentResolver();
        if (match == 301) {
            long parseLong = Long.parseLong(uri.getLastPathSegment());
            if (areUpstreamTrackDeletesEnabled) {
                int deleteAllDefaultDomainMatchingMusicFiles = this.mStore.deleteAllDefaultDomainMatchingMusicFiles(parseLong);
                i = deleteAllDefaultDomainMatchingMusicFiles;
                if (deleteAllDefaultDomainMatchingMusicFiles <= 0) {
                    z = false;
                    i = deleteAllDefaultDomainMatchingMusicFiles;
                }
            } else {
                z = false;
                i = this.mStore.deleteAllMatchingLocalMusicFiles(parseLong);
            }
        } else if (match == 601) {
            boolean deletePlaylist = this.mStore.deletePlaylist(context, Long.parseLong(uri.getLastPathSegment()));
            i = (deletePlaylist) ? 1 : 0;
            if (z2) {
                contentResolver.notifyChange(MusicContent.Playlists.RECENTS_URI, (ContentObserver) null, false);
                i = (deletePlaylist) ? 1 : 0;
            }
        } else if (match == 603) {
            i = (this.mStore.deletePlaylistItem(Long.parseLong(uri.getPathSegments().get(1)), Long.parseLong(uri.getPathSegments().get(3)))) ? 1 : 0;
        } else if (match == 962) {
            i = this.mStore.removeKeepOnWearOptOut(uri.getPathSegments().get(4), Long.parseLong(uri.getPathSegments().get(2)));
        } else if (match == 972) {
            i = this.mStore.removeSideloadedWearOptInForAlbum(uri.getPathSegments().get(4), Long.parseLong(uri.getPathSegments().get(2)));
        } else if (match == 974) {
            i = this.mStore.removeSideloadedWearOptInForList(uri.getPathSegments().get(4), Long.parseLong(uri.getPathSegments().get(2)));
        } else if (match == 1122) {
            i = new RemoteSearchSuggestHandler(getContext(), this.mStore, this.mExecutor, uri.getLastPathSegment(), 0, null, 0, new CancellationSignal()).deleteSuggest();
        } else if (match == 1500) {
            z = false;
            i = (this.mStore.deleteRemoteMusicAndPlaylists(false)) ? 1 : 0;
        } else if (match == 1701) {
            boolean deleteById = RadioStation.deleteById(this.mStore, Long.parseLong(uri.getLastPathSegment()));
            i = (deleteById) ? 1 : 0;
            if (z2) {
                contentResolver.notifyChange(MusicContent.RadioStations.RECENTS_URI, (ContentObserver) null, false);
                i = (deleteById) ? 1 : 0;
            }
        } else {
            String valueOf = String.valueOf(uri.toString());
            throw new UnsupportedOperationException(valueOf.length() != 0 ? "Delete not supported on URI: ".concat(valueOf) : new String("Delete not supported on URI: "));
        }
        if (z2) {
            contentResolver.notifyChange(uri, (ContentObserver) null, z);
            if (match == 301) {
                contentResolver.notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
            } else {
                contentResolver.notifyChange(MusicContent.Recent.CONTENT_URI, (ContentObserver) null, false);
                contentResolver.notifyChange(MainstageContract.CONTENT_URI, (ContentObserver) null, false);
            }
        }
        return i;
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected int updateImpl(Uri uri, ContentValues values, String userWhere, String[] whereArgs) {
        RadioEditStationsResponse createRemoteRadioStation;
        int match = sUriMatcher.match(uri);
        if (match != 1300) {
            checkWritePermission();
        }
        Optional<DelegatedContentProvider> delegatedContentProvider = getDelegatedContentProvider(uri);
        if (delegatedContentProvider.isPresent()) {
            return delegatedContentProvider.get().update(uri, values, userWhere, whereArgs);
        }
        Context context = getContext();
        int i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        if (match == 301) {
            i = updateAudio(values, Long.parseLong(uri.getLastPathSegment()), this.mStore);
        } else if (match == 601) {
            long parseLong = Long.parseLong(uri.getLastPathSegment());
            int dupeActionParam = getDupeActionParam(uri);
            String queryParameter = uri.getQueryParameter("action");
            if (queryParameter == null || queryParameter.length() == 0) {
                i = this.mPlaylistContentProviderHelper.updatePlaylist(getStreamingAccount(), parseLong, values.getAsString("playlist_name"), values.getAsString("playlist_description"), getShareStateParam(uri));
            } else if ("album".equals(queryParameter)) {
                i = this.mStore.appendAlbumToPlaylist(parseLong, values.getAsLong("album_id").longValue(), dupeActionParam);
            } else if ("artist".equals(queryParameter)) {
                i = this.mStore.appendArtistToPlaylist(parseLong, values.getAsLong("AlbumArtistId").longValue(), dupeActionParam);
            } else if ("genre".equals(queryParameter)) {
                long longValue = values.getAsLong("GenreId").longValue();
                if (values.containsKey("album_id")) {
                    i = this.mStore.appendGenreToPlaylist(parseLong, longValue, values.getAsLong("album_id").longValue(), dupeActionParam);
                } else {
                    i = this.mStore.appendGenreToPlaylist(parseLong, longValue, dupeActionParam);
                }
            } else if ("playlist".equals(queryParameter)) {
                i = this.mStore.appendPlaylistToPlaylist(parseLong, values.getAsLong("playlist_id").longValue(), dupeActionParam);
            } else if ("playqueue".equals(queryParameter)) {
                i = this.mStore.caqAppendPlayQueueToPlaylist(parseLong, "true".equals(uri.getQueryParameter("isInCloudQueueMode")), dupeActionParam);
            }
        } else if (match != 603) {
            if (match != 1300) {
                if (match == 1701) {
                    long parseLong2 = Long.parseLong(uri.getLastPathSegment());
                    int intValue = values.getAsInteger("radio_is_in_library").intValue();
                    if (intValue == 1) {
                        RadioStation read = RadioStation.read(context, parseLong2);
                        if (read == null) {
                            StringBuilder sb = new StringBuilder(48);
                            sb.append("Request radio is not found: ");
                            sb.append(parseLong2);
                            Log.w("MusicContentProvider", sb.toString());
                            return 0;
                        } else if (TextUtils.isEmpty(read.getSourceId()) && ((createRemoteRadioStation = DownloadRadioStationHelper.createRemoteRadioStation(context, read)) == null || createRemoteRadioStation.mMutateResponses == null || createRemoteRadioStation.mMutateResponses.isEmpty() || TextUtils.isEmpty(createRemoteRadioStation.mMutateResponses.get(0).mId))) {
                            return 0;
                        }
                    }
                    i = (this.mStore.setIsRadioStationInLibrary(parseLong2, intValue)) ? 1 : 0;
                } else if (match == 1800) {
                    MainstageContentProviderHelper.dismissItem(context, this.mStore, uri, getStreamingAccount());
                    context.getContentResolver().notifyChange(MusicContent.Recent.CONTENT_URI, null);
                    context.getContentResolver().notifyChange(AdaptiveHomeContract.getBaseUri(), null);
                } else if (match == 3001) {
                    i = this.mPlaylistContentProviderHelper.update(match, uri, values);
                } else if (match != 1303) {
                    if (match == 1304) {
                        handleClearInternalCaches();
                        emptyTopChartsIcingTables();
                    } else if (match == 2200) {
                        String queryParameter2 = uri.getQueryParameter("action");
                        PodcastContentProviderHelper makePodcastContentProviderHerlper = makePodcastContentProviderHerlper(uri, isDownloadedOnlyMode());
                        if ("updateNewness".equals(queryParameter2)) {
                            i = (makePodcastContentProviderHerlper.updateSeriesNewness()) ? 1 : 0;
                        } else {
                            String valueOf = String.valueOf(queryParameter2);
                            Log.w("MusicContentProvider", valueOf.length() != 0 ? "update on PODCAST_SERIES: unidentified action: ".concat(valueOf) : new String("update on PODCAST_SERIES: unidentified action: "));
                        }
                    } else if (match == 2201) {
                        String queryParameter3 = uri.getQueryParameter("action");
                        PodcastContentProviderHelper makePodcastContentProviderHerlper2 = makePodcastContentProviderHerlper(uri, isDownloadedOnlyMode());
                        if ("subscribe".equals(queryParameter3)) {
                            i = (makePodcastContentProviderHerlper2.subscribeToSeries()) ? 1 : 0;
                        } else if ("unsubscribe".equals(queryParameter3)) {
                            i = (makePodcastContentProviderHerlper2.unsubscribeFromSeries()) ? 1 : 0;
                        } else if ("updateNewness".equals(queryParameter3)) {
                            i = (makePodcastContentProviderHerlper2.updateSeriesNewness()) ? 1 : 0;
                        } else if ("update".equals(queryParameter3)) {
                            i = (makePodcastContentProviderHerlper2.updateSeriesSubscription()) ? 1 : 0;
                        } else {
                            String valueOf2 = String.valueOf(queryParameter3);
                            Log.w("MusicContentProvider", valueOf2.length() != 0 ? "update on PODCAST_SERIES_ID: unidentified action: ".concat(valueOf2) : new String("update on PODCAST_SERIES_ID: unidentified action: "));
                        }
                    } else {
                        String valueOf3 = String.valueOf(uri.toString());
                        throw new UnsupportedOperationException(valueOf3.length() != 0 ? "Update not supported on URI: ".concat(valueOf3) : new String("Update not supported on URI: "));
                    }
                } else if (Feature.get().isNonUiTestSafeDbOperationsAllowed(getContext())) {
                    handleSetAccount(uri, values);
                }
            } else if (Binder.getCallingUid() != Process.myUid()) {
                String valueOf4 = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf4).length() + 46);
                sb2.append(valueOf4);
                sb2.append(" can only be accessed on from within music app");
                throw new SecurityException(sb2.toString());
            } else {
                checkHasGetAccountsPermission();
                checkSignatureOrSystem();
                String asString = values.getAsString("name");
                String asString2 = values.getAsString("type");
                if (TextUtils.isEmpty(asString) || TextUtils.isEmpty(asString2)) {
                    Log.e("MusicContentProvider", "Not given name and type.  Not updating account.");
                } else {
                    try {
                        MusicPreferences.getMusicPreferences(getContext(), asString).setStreamingAccountAsync(new Account(asString, asString2));
                        MusicPreferences.releaseMusicPreferences(asString);
                        i = 1;
                    } catch (Throwable th) {
                        MusicPreferences.releaseMusicPreferences(asString);
                        throw th;
                    }
                }
            }
        } else {
            this.mStore.movePlaylistItem(Long.parseLong(uri.getPathSegments().get(1)), Long.parseLong(uri.getPathSegments().get(3)), Long.parseLong(uri.getQueryParameter("moveBefore")));
        }
        context.getContentResolver().notifyChange(uri, (ContentObserver) null, true);
        return i;
    }

    private void handleClearInternalCaches() {
        if (LOGV) {
            Log.i("MusicContentProvider", "Clearing caches for Nautilus/situations/stations");
        }
        this.mContentCache.clear();
        this.mContentDiskCache.clear();
        this.mSituationsCache.clear();
        this.mBrowseStationsCache.clear();
        this.mAdaptiveHomeCache.removeAll();
        this.mAdaptiveHomeFilesCache.removeAll();
        this.mEntityBrowserCache.removeAll();
    }

    private void emptyTopChartsIcingTables() {
        if (!Feature.get().isTopChartsIcingEnabled(getContext())) {
            return;
        }
        if (LOGV) {
            Log.d("MusicContentProvider", "Emptying Top Charts Icing tables");
        }
        DatabaseWrapperProvider newDatabaseWrapperProvider = this.mStore.newDatabaseWrapperProvider();
        TopAlbumsDatabaseRepository topAlbumsDatabaseRepository = new TopAlbumsDatabaseRepository(newDatabaseWrapperProvider);
        TopArtistsDatabaseRepository topArtistsDatabaseRepository = new TopArtistsDatabaseRepository(newDatabaseWrapperProvider);
        TopTracksDatabaseRepository topTracksDatabaseRepository = new TopTracksDatabaseRepository(newDatabaseWrapperProvider);
        topAlbumsDatabaseRepository.clean();
        topArtistsDatabaseRepository.clean();
        topTracksDatabaseRepository.clean();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00eb A[Catch: all -> 0x016a, TryCatch #4 {, blocks: (B:34:0x008c, B:36:0x0091, B:38:0x00a3, B:40:0x00ae, B:67:0x0121, B:39:0x00a8, B:68:0x0124, B:70:0x0126, B:72:0x0130, B:74:0x0142, B:76:0x014d, B:75:0x0147, B:77:0x0169, B:60:0x00e1, B:62:0x00eb, B:64:0x00fd, B:66:0x0108, B:65:0x0102), top: B:84:0x002d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void handleSetAccount(android.net.Uri r7, android.content.ContentValues r8) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.MusicContentProvider.handleSetAccount(android.net.Uri, android.content.ContentValues):void");
    }

    private int getShareStateParam(Uri uri) {
        String queryParameter = uri.getQueryParameter("sharedstate");
        if (TextUtils.isEmpty(queryParameter)) {
            return 1;
        }
        int parseInt = Integer.parseInt(queryParameter);
        if (parseInt != 2 && parseInt != 3 && parseInt != 1) {
            String valueOf = String.valueOf(queryParameter);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid share state: ".concat(valueOf) : new String("Invalid share state: "));
        }
        return parseInt;
    }

    private int getDupeActionParam(Uri uri) {
        String queryParameter = uri.getQueryParameter("dupeAction");
        if (TextUtils.isEmpty(queryParameter)) {
            return 1;
        }
        int parseInt = Integer.parseInt(queryParameter);
        if (parseInt != 0 && parseInt != 1 && parseInt != 2) {
            String valueOf = String.valueOf(queryParameter);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid dupe action: ".concat(valueOf) : new String("Invalid dupe action: "));
        }
        return parseInt;
    }

    private int updateAudio(ContentValues values, long audioId, Store store) {
        boolean z;
        if (values.size() == 1) {
            Integer asInteger = values.getAsInteger("Rating");
            if (asInteger != null) {
                long currentTimeMillis = 1000 * System.currentTimeMillis();
                DatabaseWrapper beginRead = this.mStore.beginRead();
                try {
                    try {
                        long songId = Store.getSongId(beginRead, audioId);
                        store.endRead(beginRead);
                        int updateRatingBySongId = this.mStore.getMusicFileDatabaseRepository().updateRatingBySongId(songId, asInteger.intValue(), currentTimeMillis);
                        if (updateRatingBySongId > 1) {
                            z = false;
                            reportRatingsForDuplicates(audioId, songId, currentTimeMillis, asInteger.intValue(), updateRatingBySongId, store);
                        } else {
                            z = false;
                        }
                        if (updateRatingBySongId > 0) {
                            getContext().getContentResolver().notifyChange(MusicContent.AutoPlaylists.getAutoPlaylistUri(-4L), (ContentObserver) null, z);
                        }
                        return updateRatingBySongId;
                    } catch (FileNotFoundException e) {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Music file not found. Id: ");
                        sb.append(audioId);
                        Log.w("MusicContentProvider", sb.toString());
                        store.endRead(beginRead);
                        return 0;
                    }
                } catch (Throwable th) {
                    store.endRead(beginRead);
                    throw th;
                }
            }
            throw new IllegalArgumentException("Missing value for rating");
        }
        throw new IllegalArgumentException("Only rating can be update");
    }

    private void reportRatingsForDuplicates(long musicId, long songId, long timestampMicrosec, int rating, int duplicateCount, Store store) {
        if (LOGV) {
            Log.d("MusicContentProvider", String.format("reportRatingsForDuplicates for songId=%s id=%s count=%s", Long.valueOf(songId), Long.valueOf(musicId), Integer.valueOf(duplicateCount)));
        }
        Object obj = new Object();
        try {
            if (MusicPreferences.getMusicPreferences(getContext(), obj).isMusicServiceUser()) {
                ArrayList<RemoteTrackId> arrayList = new ArrayList<>();
                store.getRemoteDuplicateTracks(songId, musicId, timestampMicrosec, arrayList);
                if (!arrayList.isEmpty()) {
                    reportRatings(arrayList, rating, musicId);
                }
            }
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    private void reportRatings(ArrayList<RemoteTrackId> trackIds, int rating, long musicId) {
        boolean z;
        int size = trackIds.size();
        for (int i = 0; i < size; i++) {
            RemoteTrackId remoteTrackId = trackIds.get(i);
            try {
                RecordRealTimeUserActivityResponseJson recordRealTimeRatingEvent = this.mMusicCloud.recordRealTimeRatingEvent(remoteTrackId, rating, null);
                if (LOGV) {
                    Log.d("MusicContentProvider", String.format("reported real time event for %s", remoteTrackId));
                }
                List<ActivityEventResultJson> list = recordRealTimeRatingEvent.mEventResults;
                if (list != null && !list.isEmpty() && list.get(0) != null) {
                    z = ActivityEventResultJson.OK.equals(recordRealTimeRatingEvent.mEventResults.get(0).mCode);
                } else {
                    z = false;
                }
            } catch (IOException | InterruptedException e) {
                String valueOf = String.valueOf(e.getMessage());
                Log.w("MusicContentProvider", valueOf.length() != 0 ? "Failed to send rating: ".concat(valueOf) : new String("Failed to send rating: "));
                z = false;
            }
            if (!z) {
                if (LOGV) {
                    Log.d("MusicContentProvider", String.format("reportDuplicates: storing rating event for %s", Long.valueOf(musicId)));
                }
                ActivityEventsUtils.storeRatingActivityEvent(getContext(), musicId, rating, null, new DistilledContextTokenProvider(getContext()).getDistilledContext());
            }
        }
    }

    private static void checkWritePermission() {
        if (Binder.getCallingUid() != Process.myUid()) {
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            StringBuilder sb = new StringBuilder(87);
            sb.append("Another application (uid: ");
            sb.append(callingUid);
            sb.append(", pid:");
            sb.append(callingPid);
            sb.append(") is attempting a write operation");
            Log.e("MusicContentProvider", sb.toString());
            throw new SecurityException("Music content provider access is not allowed.");
        }
    }

    private void checkHasGetAccountsPermission() {
        if (Build.VERSION.SDK_INT < 23 && getContext().checkCallingOrSelfPermission("android.permission.GET_ACCOUNTS") != 0) {
            Log.e("MusicContentProvider", "Not enough permissions");
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            StringBuilder sb = new StringBuilder(99);
            sb.append("Caller (uid:");
            sb.append(callingUid);
            sb.append(", pid:");
            sb.append(callingPid);
            sb.append(") does not have ");
            sb.append("android.permission.GET_ACCOUNTS");
            sb.append(" permission.");
            throw new SecurityException(sb.toString());
        }
    }

    private void checkSignatureOrSystem() {
        if (Feature.get().useDeveloperChecksMode(getContext())) {
            return;
        }
        boolean z = getContext().getPackageManager().checkSignatures(Binder.getCallingUid(), Process.myUid()) == 0;
        boolean isPackageFromSystem = isPackageFromSystem(getCallerPackages());
        if (!z && !isPackageFromSystem) {
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            int myUid = Process.myUid();
            int myUid2 = Process.myUid();
            StringBuilder sb = new StringBuilder(112);
            sb.append("Calling process (");
            sb.append(callingUid);
            sb.append("/");
            sb.append(callingPid);
            sb.append(") does not have same signature as this process (");
            sb.append(myUid);
            sb.append("/");
            sb.append(myUid2);
            sb.append(")");
            throw new SecurityException(sb.toString());
        }
    }

    private String[] getCallerPackages() {
        String[] packagesForUid = getContext().getPackageManager().getPackagesForUid(Binder.getCallingUid());
        if (packagesForUid == null) {
            int callingUid = Binder.getCallingUid();
            StringBuilder sb = new StringBuilder(57);
            sb.append("Calling binder id (");
            sb.append(callingUid);
            sb.append(") did not have any packages");
            Log.e("MusicContentProvider", sb.toString());
        }
        return packagesForUid;
    }

    private boolean isPackageFromSystem(String[] packages) {
        if (packages == null) {
            return false;
        }
        PackageManager packageManager = getContext().getPackageManager();
        for (String str : packages) {
            {
            }
                // String valueOf = String.valueOf(str);
                // Log.w("MusicContentProvider", valueOf.length() != 0 ? "Could not find ApplicationInfo for package: ".concat(valueOf) : new String("Could not find ApplicationInfo for package: "));
            // }
            boolean pkgSystem = false;
            try {
                pkgSystem = (packageManager.getApplicationInfo(str, 0).flags & 1) != 0;
            } catch (PackageManager.NameNotFoundException e2) {
            }
            if (pkgSystem) {
                return true;
            }
        }
        return false;
    }

    private PodcastContentProviderHelper makePodcastContentProviderHerlper(Uri uri, boolean downloadedOnly) {
        return new PodcastContentProviderHelper(getContext(), this.mContentCache, this.mMusicCloud, this.mStore, uri, downloadedOnly);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addExistsAndCountMapping(HashMap<String, String> map, String countExpression) {
        addMapping(map, "_count", countExpression);
        StringBuilder sb = new StringBuilder(String.valueOf(countExpression).length() + 10);
        sb.append(countExpression);
        sb.append(" AS ");
        sb.append("_count");
        map.put("count(*)", sb.toString());
        addMapping(map, "hasAny", TrackJson.MEDIA_TYPE_TRACK);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addCategoryMappings(HashMap<String, String> map, boolean keepOn, boolean group) {
        if (keepOn) {
            addKeepOnMapping(map);
        }
        addMapping(map, "hasLocal", group ? "(MAX(LocalCopyType)  IN (100,200,300))" : "LocalCopyType IN (100,200,300)");
        addMapping(map, "hasRemote", group ? "(MIN(LocalCopyType)  != 300)" : "LocalCopyType != 300");
    }

    static void addKeepOnMapping(HashMap<String, String> map) {
        addMapping(map, "KeepOnId", "KEEPON.KeepOnId");
        addMapping(map, "keeponSongCount", "SongCount");
        addMapping(map, "keeponDownloadedSongCount", "DownloadedSongCount");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void addNullMapping(HashMap<String, String> map, String column) {
        String valueOf = String.valueOf(column);
        map.put(column, valueOf.length() != 0 ? "null AS ".concat(valueOf) : new String("null AS "));
    }

    protected static void addMapping(HashMap<String, String> map, String column) {
        map.put(column, column);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addMapping(HashMap<String, String> map, String name, String sql) {
        StringBuilder sb = new StringBuilder(String.valueOf(sql).length() + 4 + String.valueOf(name).length());
        sb.append(sql);
        sb.append(" AS ");
        sb.append(name);
        map.put(name, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addMappings(HashMap<String, String> map, String... nameSqlPairs) {
        Preconditions.checkArgument(nameSqlPairs.length % 2 == 0);
        for (int i = 0; i < nameSqlPairs.length; i += 2) {
            addMapping(map, nameSqlPairs[i], nameSqlPairs[i + 1]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void addNotNullCaseMapping(HashMap<String, String> map, String name, String... cases) {
        StringBuilder sb = new StringBuilder("CASE");
        for (int i = 0; i < cases.length - 1; i += 2) {
            sb.append(" WHEN ");
            sb.append(cases[i]);
            sb.append(" IS NOT NULL THEN ");
            sb.append(cases[i + 1]);
        }
        sb.append(" END");
        addMapping(map, name, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void addNotNullCaseMappingWithDefault(HashMap<String, String> map, String name, String defaultValue, String... cases) {
        StringBuilder sb = new StringBuilder("CASE");
        for (int i = 0; i < cases.length - 1; i += 2) {
            sb.append(" WHEN ");
            sb.append(cases[i]);
            sb.append(" IS NOT NULL THEN ");
            sb.append(cases[i + 1]);
        }
        sb.append(" ELSE ");
        sb.append(defaultValue);
        sb.append(" END");
        addMapping(map, name, sb.toString());
    }

    private static void addAudioMapping(HashMap<String, String> map, boolean isGrouped) {
        addMapping(map, "title", "MUSIC.Title");
        addMapping(map, "CanonicalName");
        addMapping(map, "album", "Album");
        addMapping(map, "CanonicalAlbum");
        addMapping(map, "album_id", "MUSIC.AlbumId");
        addMapping(map, "artist", "Artist");
        addMapping(map, "artist_id", "ArtistId");
        addMapping(map, "artistSort", "CanonicalAlbumArtist");
        addMapping(map, "StoreAlbumId");
        addMapping(map, "AlbumArtistId", "MUSIC.AlbumArtistId");
        addMapping(map, "AlbumArtist");
        addMapping(map, "AlbumArtistId");
        addMapping(map, "composer", "Composer");
        addMapping(map, "Genre", "Genre");
        addMapping(map, "GenreId");
        addMapping(map, "year", "Year");
        addMapping(map, "duration", "Duration");
        addMapping(map, "TrackCount");
        addMapping(map, "track", "TrackNumber");
        addMapping(map, "DiscCount");
        addMapping(map, "DiscNumber");
        addMapping(map, "Compilation");
        addMapping(map, "BitRate");
        addMapping(map, "FileDate");
        addMapping(map, "Size");
        addMapping(map, "FileType");
        addMapping(map, "Rating");
        addMapping(map, "RatingTimestampMicrosec");
        addMapping(map, "TrackExplicitType", "TrackExplicitType");
        addMapping(map, "AlbumExplicitType", "AlbumExplicitType");
        addMapping(map, "StoreId");
        addMapping(map, "SongId");
        addMapping(map, "Domain");
        addMapping(map, "domainParam", "null");
        addMapping(map, "bookmark", "0");
        addMapping(map, "is_podcast", "0");
        addMapping(map, "is_music", TrackJson.MEDIA_TYPE_TRACK);
        addMapping(map, "mime_type", "'audio/*'");
        addMapping(map, "SourceId", "MUSIC.SourceId");
        addMapping(map, "SourceType", "MUSIC.SourceType");
        addMapping(map, "SourceAccount", "MUSIC.SourceAccount");
        addMapping(map, "isAllPersistentNautilus", "NOT EXISTS(select 1 from MUSIC AS m WHERE MUSIC.SongId=m.SongId AND +m.TrackType != 5 LIMIT 1)");
        addMapping(map, "trackAvailableForPurchase", "null");
        addMapping(map, "trackAvailableForSubscription", "null");
        addNullNautilusMappings(map);
        if (isGrouped) {
            addMapping(map, "Nid", "max(Nid)");
            addMapping(map, "StoreAlbumId", "max(StoreAlbumId)");
            addMapping(map, "ArtistMetajamId", "max(ArtistMetajamId)");
            addMapping(map, "ArtistArtLocation", "max(ArtistArtLocation)");
            addMapping(map, "AlbumArtLocation", "max(AlbumArtLocation)");
            addMapping(map, "Vid", "max(Vid)");
            addMapping(map, "VThumbnailUrl", "max(VThumbnailUrl)");
        } else {
            addMapping(map, "Nid", "Nid");
            addMapping(map, "StoreAlbumId", "StoreAlbumId");
            addMapping(map, "ArtistMetajamId", "ArtistMetajamId");
            addMapping(map, "ArtistArtLocation", "ArtistArtLocation");
            addMapping(map, "AlbumArtLocation", "AlbumArtLocation");
            addMapping(map, "Vid", "Vid");
            addMapping(map, "VThumbnailUrl", "VThumbnailUrl");
        }
        addMapping(map, "itemState", null);
        addMapping(map, "containerId", null);
        addMapping(map, "containerType", null);
        addMapping(map, "containerName", null);
        addMapping(map, "wentryId", null);
        addMapping(map, "LocalCopyStreamAuthIdExists", "LocalCopyStreamAuthId NOT NULL");
        addMapping(map, "LocalCopyPathExists", "LocalCopyPath NOT NULL");
        addMapping(map, "LocalCopySize");
        addMapping(map, "localCopyExists", "LocalCopyType IN (100,200,300)");
        addMapping(map, "tracksInArtistCount", "(SELECT count(*) from MUSIC as m2 where m2.AlbumArtistId = MUSIC.AlbumArtistId)");
        addMapping(map, "tracksInAlbumCount", "(SELECT count(*) from MUSIC as m2 where m2.AlbumId = MUSIC.AlbumId)");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addDefaultRadioMappings(HashMap<String, String> map) {
        addMapping(map, "radio_id", "RADIO_STATIONS.Id");
        addMapping(map, "radio_name", "RADIO_STATIONS.Name");
        addMapping(map, "radio_description", "RADIO_STATIONS.Description");
        addMapping(map, "radio_art", "RADIO_STATIONS.ArtworkLocation");
        addMapping(map, "radio_seed_source_id", "RADIO_STATIONS.SeedSourceId");
        addMapping(map, "radio_seed_source_type", "RADIO_STATIONS.SeedSourceType");
        addMapping(map, "radio_source_id", "RADIO_STATIONS.SourceId");
        addMapping(map, "radio_highlight_color", "RADIO_STATIONS.HighlightColor");
        addMapping(map, "radio_profile_image", "RADIO_STATIONS.ProfileImage");
        addMapping(map, "radio_is_in_library", "RADIO_STATIONS.IsInLibrary");
        addMapping(map, "radio_art_composite_square", "RADIO_STATIONS.ArtCompositeSquare");
        addMapping(map, "radio_art_composite_wide", "RADIO_STATIONS.ArtCompositeWide");
        addMapping(map, "radio_byline_text", "RADIO_STATIONS.BylineText");
        addMapping(map, "radio_content_category", "RADIO_STATIONS.ContentCategory");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addNullRadioMappings(HashMap<String, String> map) {
        addNullMapping(map, "radio_id");
        addNullMapping(map, "radio_name");
        addNullMapping(map, "radio_description");
        addNullMapping(map, "radio_art");
        addNullMapping(map, "radio_seed_source_id");
        addNullMapping(map, "radio_seed_source_type");
        addNullMapping(map, "radio_source_id");
        addNullMapping(map, "radio_is_in_library");
        addNullMapping(map, "radio_art_composite_square");
        addNullMapping(map, "radio_art_composite_wide");
        addNullMapping(map, "radio_byline_text");
        addNullMapping(map, "radio_content_category");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addNullAlbumMappings(HashMap<String, String> map) {
        addNullMapping(map, "album_id");
        addNullMapping(map, "album_name");
        addNullMapping(map, "album_sort");
        addNullMapping(map, "album_art");
        addNullMapping(map, "album_artist");
        addNullMapping(map, "album_artist_id");
        addNullMapping(map, "album_artist_sort");
        addNullMapping(map, "StoreAlbumId");
        addNullMapping(map, "album_year");
        addNullMapping(map, "album_description");
        addNullMapping(map, "album_description_attr_source_title");
        addNullMapping(map, "album_description_attr_source_url");
        addNullMapping(map, "album_description_attr_license_title");
        addNullMapping(map, "album_description_attr_license_url");
        addNullMapping(map, "AlbumExplicitType");
        addNullNautilusMappings(map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addDefaultPlaylistMappings(HashMap<String, String> map) {
        addMapping(map, "playlist_id", "LISTS.Id");
        addMapping(map, "playlist_name", "LISTS.Name");
        addMapping(map, "playlist_type", "ListType");
        addMapping(map, "playlist_owner_name", "OwnerName");
        addMapping(map, "playlist_description", "Description");
        addMapping(map, "playlist_share_token", "ShareToken");
        addMapping(map, "playlist_art_url", "ListArtworkLocation");
        addMapping(map, "playlist_owner_profile_photo_url", "OwnerProfilePhotoUrl");
        addMapping(map, "playlist_editor_artwork", "EditorArtworkUrl");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addDefaultSeriesMappings(HashMap<String, String> map) {
        addMapping(map, "series_art", "PODCAST_SERIES.SeriesArt");
        addMapping(map, "series_author", "PODCAST_SERIES.Author");
        addMapping(map, "series_continuation_token", "PODCAST_SERIES.ContinuationToken");
        addMapping(map, "series_copyright", "PODCAST_SERIES.ContinuationToken");
        addMapping(map, "series_description", "PODCAST_SERIES.Description");
        addMapping(map, "series_id", "PODCAST_SERIES.Id");
        addMapping(map, "series_link", "PODCAST_SERIES.Link");
        addMapping(map, "series_metajam_id", "PODCAST_SERIES.SourceId");
        addMapping(map, "series_subscribed", "PODCAST_SERIES.Subscribed");
        addMapping(map, "series_title", "PODCAST_SERIES.Title");
        addMapping(map, "series_total_num_episodes", "PODCAST_SERIES.TotalNumEpisodes");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addDefaultEpisodeMappings(HashMap<String, String> map) {
        addMapping(map, "_id", "PODCAST_EPISODE.Id");
        addMapping(map, "episode_art", "PODCAST_EPISODE.EpisodeArt");
        addMapping(map, "episode_author", "PODCAST_EPISODE.Author");
        addMapping(map, "episode_description", "PODCAST_EPISODE.Description");
        addMapping(map, "episode_duration_ms", "PODCAST_EPISODE.DurationMillis");
        addMapping(map, "episode_explicit_type", "PODCAST_EPISODE.ExplicitType");
        addMapping(map, "episode_id", "PODCAST_EPISODE.SourceId");
        addMapping(map, "episode_order", "PODCAST_EPISODE.EpisodeOrder");
        addMapping(map, "episode_publication_timestamp", "PODCAST_EPISODE.PublicationTimestampMillis");
        addMapping(map, "episode_series_id", "PODCAST_EPISODE.SeriesSourceId");
        addMapping(map, "episode_title", "PODCAST_EPISODE.Title");
        addMapping(map, "episode_series_title", "PODCAST_EPISODE.SeriesTitle");
    }

    static void addNullNautilusMappings(HashMap<String, String> map) {
        addNullMapping(map, "artworkUrl");
    }

    static void addNullArtistDescMappings(HashMap<String, String> map) {
        addMapping(map, "description", "null");
        addMapping(map, "artist_description_attr_license_title", "null");
        addMapping(map, "artist_description_attr_license_url", "null");
        addMapping(map, "artist_description_attr_source_title", "null");
        addMapping(map, "artist_description_attr_source_url", "null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addNullInnerjamMappings(HashMap<String, String> map) {
        addMapping(map, "innerjam_a11y_text", "null");
        addMapping(map, "innerjam_description", "null");
        addMapping(map, "innerjam_description_color", "null");
        addMapping(map, "innerjam_image_aspect_ratio", "null");
        addMapping(map, "innerjam_image_representative_color", "null");
        addMapping(map, "innerjam_imageUrl", "null");
        addMapping(map, "innerjam_image_source", "null");
        addMapping(map, "innerjam_log_token", "null");
        addMapping(map, "innerjam_number", "null");
        addMapping(map, "innerjam_number_color", "null");
        addMapping(map, "innerjam_number_background_color", "null");
        addMapping(map, "innerjam_subtitle", "null");
        addMapping(map, "innerjam_subtitle_color", "null");
        addMapping(map, "innerjam_title", "null");
        addMapping(map, "innerjam_title_color", "null");
        addMapping(map, "innerjam_dismissal_key", "null");
        addMapping(map, "innerjam_track_locker_id", "null");
        addMapping(map, "innerjam_page_token", "null");
        addMapping(map, "innerjam_page_pos", "null");
        addMapping(map, "innerjam_pos_in_page", "null");
        addMapping(map, "innerjam_module_header_a11y_text", "null");
        addMapping(map, "innerjam_module_header_image_url", "null");
        addMapping(map, "innerjam_module_header_subtitle", "null");
        addMapping(map, "innerjam_module_header_subtitle_color", "null");
        addMapping(map, "innerjam_module_header_title", "null");
        addMapping(map, "innerjam_module_header_title_color", "null");
        addMapping(map, "innerjam_module_header_token", "null");
        addMapping(map, "innerjam_module_header_scrim_color", "null");
        addMapping(map, "innerjam_module_header_log_token", "null");
        addMapping(map, "innerjam_explicitness_icon_type", "null");
        addMapping(map, "innerjam_module_title_underline_color", "null");
        addMapping(map, "innerjam_ad_info", "null");
        addMapping(map, "browsable_card", "null");
    }
}
