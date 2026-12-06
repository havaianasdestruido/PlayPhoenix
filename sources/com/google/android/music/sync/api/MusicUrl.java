package com.google.android.music.sync.api;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Feature;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.google.MusicAuthInfo;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Locale;
import repackaged.com.google.api.client.http.GenericUrl;

/* loaded from: classes2.dex */
public class MusicUrl extends GenericUrl {

    /* loaded from: classes2.dex */
    public enum ExploreTabType {
        RECOMMENDED,
        TOP_CHARTS,
        NEW_RELEASES,
        GENRES
    }

    /* loaded from: classes2.dex */
    public enum RadioFeedReason {
        DOWNLOAD,
        AUTO_CACHE,
        START,
        EXTENSION,
        SESSION_RESET,
        TRACK_EXPIRATION,
        ARTIST_SHUFFLE,
        INSTANT_MIX
    }

    MusicUrl(Context context, String encodedPath) {
        this(context, encodedPath, true);
    }

    MusicUrl(Context context, String encodedPath, boolean includeParams) {
        super(encodedPath);
        if (includeParams) {
            put("hl", (Object) getLanguageParam());
            put("tier", (Object) getTierParam(context));
            put("dv", (Object) 8261);
            put("client-build-type", (Object) Feature.get().getBuildType(context).getName());
        }
    }

    private void addPathParts(List<String> pathParts) {
        this.pathParts.addAll(pathParts);
    }

    public static String addLanguageAndTierParams(Context context, String url) {
        return addLanguageAndTierParams(context, Uri.parse(url)).toString();
    }

    public static Uri addLanguageAndTierParams(Context context, Uri url) {
        if (url == null) {
            return null;
        }
        Uri.Builder buildUpon = url.buildUpon();
        buildUpon.appendQueryParameter("hl", getLanguageParam());
        buildUpon.appendQueryParameter("tier", getTierParam(context));
        return buildUpon.build();
    }

    public static String getLanguageParam() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String country = locale.getCountry();
        if (TextUtils.isEmpty(country)) {
            return language;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(language).length() + 1 + String.valueOf(country).length());
        sb.append(language);
        sb.append("_");
        sb.append(country);
        return sb.toString();
    }

    public static String getRegionParam() {
        return Locale.getDefault().getCountry();
    }

    private static String getTierParam(Context context) {
        String str;
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            if (musicPreferences.isValidAccount() && musicPreferences.isMusicServiceUser()) {
                if (musicPreferences.getNautilusStatus().isNautilusEnabled()) {
                    str = "aa";
                } else if (musicPreferences.isWoodstockEnabled()) {
                    str = "fr";
                } else {
                    str = "basic";
                }
                return str;
            }
            str = "none";
            return str;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public static MusicUrl forTracksFeed(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("tracks"));
        return musicUrl;
    }

    public static MusicUrl forTracksFeedAsPost(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("trackfeed"));
        return musicUrl;
    }

    public static MusicUrl forTrack(Context context, String id) {
        MusicUrl forTracksFeed = forTracksFeed(context);
        forTracksFeed.addPathParts(ImmutableList.of(id));
        return forTracksFeed;
    }

    public static MusicUrl forTrackStatsBatchReport(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("trackstats"));
        return musicUrl;
    }

    public static MusicUrl forPlaylistsFeed(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("playlists"));
        return musicUrl;
    }

    public static MusicUrl forPlaylistsFeedAsPost(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("playlistfeed"));
        return musicUrl;
    }

    public static MusicUrl forPlaylist(Context context, String id) {
        MusicUrl forPlaylistsFeed = forPlaylistsFeed(context);
        forPlaylistsFeed.addPathParts(ImmutableList.of(id));
        return forPlaylistsFeed;
    }

    public static MusicUrl forPlaylistEntriesFeed(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("plentries"));
        return musicUrl;
    }

    public static MusicUrl forPlaylistEntriesFeedAsPost(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("plentryfeed"));
        return musicUrl;
    }

    public static MusicUrl forPlaylistEntry(Context context, String id) {
        MusicUrl forPlaylistEntriesFeed = forPlaylistEntriesFeed(context);
        forPlaylistEntriesFeed.addPathParts(ImmutableList.of(id));
        return forPlaylistEntriesFeed;
    }

    public static MusicUrl forPlaylistsBatchMutation(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("playlistbatch"));
        return musicUrl;
    }

    public static MusicUrl forPlaylistEntriesBatchMutation(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("plentriesbatch"));
        return musicUrl;
    }

    public static MusicUrl forTracksBatchMutation(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("trackbatch"));
        return musicUrl;
    }

    public static MusicUrl forRecommendedNewReleases(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("explore", "newreleases"));
        return musicUrl;
    }

    public static MusicUrl forTab(Context context, ExploreTabType tab, int numItems, String genreId) {
        if (numItems < 1) {
            throw new IllegalArgumentException("Invalid number of max entities requested.");
        }
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("explore", "tabs"));
        musicUrl.put("tabs", (Object) Integer.valueOf(tab.ordinal()));
        musicUrl.put("num-items", (Object) Integer.valueOf(numItems));
        if (genreId != null) {
            musicUrl.put("genre", (Object) genreId);
        }
        return musicUrl;
    }

    public static MusicUrl forGenres(Context context, String parentGenreId) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("explore", "genres"));
        if (parentGenreId != null) {
            musicUrl.put("parent-genre", (Object) parentGenreId);
        }
        return musicUrl;
    }

    public static MusicUrl forRadioGetStations(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("radio", "station"));
        return musicUrl;
    }

    public static MusicUrl forRadioEditStations(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("radio", "editstation"));
        return musicUrl;
    }

    public static MusicUrl forRadioStationFeed(Context context, RadioFeedReason reason) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("radio", "stationfeed"));
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$sync$api$MusicUrl$RadioFeedReason[reason.ordinal()]) {
            case 1:
                musicUrl.put("rz", (Object) "dl");
                break;
            case 2:
                musicUrl.put("rz", (Object) "sc");
                break;
            case 3:
                musicUrl.put("rz", (Object) "start");
                break;
            case 4:
                musicUrl.put("rz", (Object) "ext");
                break;
            case 5:
                musicUrl.put("rz", (Object) "reset");
                break;
            case 6:
                musicUrl.put("rz", (Object) "exp");
                break;
            case 7:
                musicUrl.put("rz", (Object) "ash");
                break;
            case 8:
                musicUrl.put("rz", (Object) "im");
                break;
        }
        return musicUrl;
    }

    /* renamed from: com.google.android.music.sync.api.MusicUrl$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$sync$api$MusicUrl$RadioFeedReason;

        static {
            int[] iArr = new int[RadioFeedReason.values().length];
            $SwitchMap$com$google$android$music$sync$api$MusicUrl$RadioFeedReason = iArr;
            try {
                iArr[RadioFeedReason.DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$api$MusicUrl$RadioFeedReason[RadioFeedReason.AUTO_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$api$MusicUrl$RadioFeedReason[RadioFeedReason.START.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$api$MusicUrl$RadioFeedReason[RadioFeedReason.EXTENSION.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$api$MusicUrl$RadioFeedReason[RadioFeedReason.SESSION_RESET.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$api$MusicUrl$RadioFeedReason[RadioFeedReason.TRACK_EXPIRATION.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$api$MusicUrl$RadioFeedReason[RadioFeedReason.ARTIST_SHUFFLE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$api$MusicUrl$RadioFeedReason[RadioFeedReason.INSTANT_MIX.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    public static MusicUrl forConfigEntriesFeed(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        String cookie = ConfigUtils.getCookie();
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        boolean hasSeenAd = musicPreferences.hasSeenAd();
        MusicPreferences.releaseMusicPreferences(obj);
        if (hasSeenAd) {
            musicUrl.put("use-targeting", (Object) Boolean.TRUE.toString());
        }
        musicUrl.put("dv", (Object) Integer.valueOf(MusicUtils.getBuildNumber(context)));
        musicUrl.put("client-build-type", (Object) Feature.get().getBuildType(context));
        if (!TextUtils.isEmpty(cookie)) {
            musicUrl.put("cookie", (Object) cookie);
        }
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("config"));
        String syncConfigReadStrategy = musicPreferences.getSyncConfigReadStrategy();
        if (syncConfigReadStrategy != null) {
            musicUrl.put("read_strategy", (Object) syncConfigReadStrategy);
            musicPreferences.resetSyncConfigReadStrategy();
        }
        return musicUrl;
    }

    public static MusicUrl forGetSharedPlaylistEntries(Context context, int maxEntries, String continuationToken, long updateMin) {
        if (maxEntries < 1) {
            throw new IllegalArgumentException("Invalid number of max entities requested.");
        }
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("plentries", "shared"));
        return musicUrl;
    }

    public static MusicUrl forNautilusTrack(Context context, String nid) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("fetchtrack"));
        musicUrl.put("nid", (Object) nid);
        return musicUrl;
    }

    public static MusicUrl forNautilusAlbum(Context context, String nid) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("fetchalbum"));
        musicUrl.put("nid", (Object) nid);
        musicUrl.put("include-tracks", (Object) "true");
        musicUrl.put("include-description", (Object) "true");
        return musicUrl;
    }

    public static MusicUrl forNautilusArtist(Context context, String nid, int numTopTracks, int numRelatedArtists, boolean includeAlbums) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("fetchartist"));
        musicUrl.put("nid", (Object) nid);
        musicUrl.put("include-albums", (Object) Boolean.valueOf(includeAlbums));
        if (numTopTracks > 0) {
            musicUrl.put("num-top-tracks", (Object) Integer.valueOf(numTopTracks));
        }
        if (numRelatedArtists > 0) {
            musicUrl.put("num-related-artists", (Object) Integer.valueOf(numRelatedArtists));
        }
        return musicUrl;
    }

    public static MusicUrl forRadioStationAnnotation(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("fetchradiostationannotation"));
        return musicUrl;
    }

    public static MusicUrl forOffers(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("signup", "offers"));
        return musicUrl;
    }

    public static MusicUrl forFetchFamily(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("signup", "family"));
        return musicUrl;
    }

    public static MusicUrl forEphemeralTop(Context context, int updateMin, boolean isManualSync) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("ephemeral", "top"));
        musicUrl.put("updated-min", (Object) Integer.valueOf(updateMin));
        if (isManualSync) {
            musicUrl.put("refresh", (Object) TrackJson.MEDIA_TYPE_TRACK);
        }
        return musicUrl;
    }

    public static MusicUrl forSoundSearchAutoPlaylist(Context context, String continuationToken, int numResults) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("plentries", "soundsearch"));
        if (!TextUtils.isEmpty(continuationToken)) {
            musicUrl.put("start-token", (Object) continuationToken);
        }
        musicUrl.put("num-results", (Object) Integer.valueOf(numResults));
        return musicUrl;
    }

    public static MusicUrl forUserDevicesList(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("devicemanagementinfo"));
        return musicUrl;
    }

    public static MusicUrl forQuizGenreList(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("newuserquiz", "listgenres"));
        return musicUrl;
    }

    public static MusicUrl forQuizArtistList(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("newuserquiz", "getrecommendedartists"));
        return musicUrl;
    }

    public static MusicUrl forQuizResultsList(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("newuserquiz", "processquizresults"));
        return musicUrl;
    }

    public static MusicUrl forGetBlacklistItems(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("listennow", "get_dismissed_items"));
        return musicUrl;
    }

    public static MusicUrl forAddBlacklistItems(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("listennow", "add_dismissed_items"));
        return musicUrl;
    }

    public static MusicUrl forIsPlaylistShared(Context context, String remoteId) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("isplaylistshared"));
        musicUrl.put("id", (Object) remoteId);
        return musicUrl;
    }

    public static MusicUrl forListenNowRecommendations(Context context, boolean isManualSync) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("listennow", "getlistennowitems"));
        if (isManualSync) {
            musicUrl.put("refresh", (Object) TrackJson.MEDIA_TYPE_TRACK);
        }
        return musicUrl;
    }

    public static MusicUrl forEnableNautilusRequest(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("signup", "applyfoplessoffer"));
        return musicUrl;
    }

    public static MusicUrl forCloudQueueRequest(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getCloudQueueSyncUrl(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("queue"));
        addMusicQueueSyncApiKeyWhenNotUsingOAuth2(musicUrl, context);
        return musicUrl;
    }

    public static MusicUrl forCloudQueueSyncRequest(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getCloudQueueSyncUrl(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("queue", "sync"));
        addMusicQueueSyncApiKeyWhenNotUsingOAuth2(musicUrl, context);
        return musicUrl;
    }

    public static MusicUrl forCloudQueueWoodstockContinuationInfoRequest(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getCloudQueueSyncUrl(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("wContinuationInfo"));
        addMusicQueueSyncApiKeyWhenNotUsingOAuth2(musicUrl, context);
        return musicUrl;
    }

    private static void addMusicQueueSyncApiKeyWhenNotUsingOAuth2(MusicUrl url, Context context) {
        if (!MusicAuthInfo.isOAuth2Enabled(context)) {
            url.put("key", (Object) getCloudQueueSyncApiKey(context));
        }
    }

    public static MusicUrl forBrowseStationCategories(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("browse", "stationcategories"));
        return musicUrl;
    }

    public static MusicUrl forBrowseStations(Context context, String categoryId) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("browse", "stations", categoryId));
        return musicUrl;
    }

    public static MusicUrl forListenNowSituations(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("listennow", "situations"));
        return musicUrl;
    }

    public static MusicUrl forTopCharts(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("browse", "topchart"));
        return musicUrl;
    }

    public static MusicUrl forTopCharts(Context context, int offset, int maxItems) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.pathParts.add("browse");
        musicUrl.pathParts.add("topchart");
        musicUrl.put("tracksOffset", (Object) Integer.valueOf(offset));
        musicUrl.put("albumsOffset", (Object) Integer.valueOf(offset));
        musicUrl.put("maxTracks", (Object) Integer.valueOf(maxItems));
        musicUrl.put("maxAlbums", (Object) Integer.valueOf(maxItems));
        return musicUrl;
    }

    public static MusicUrl forTopChartAllGenres(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("browse", "topchartgenres"));
        return musicUrl;
    }

    public static MusicUrl forNewReleaseAllGenres(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("browse", "newreleasegenres"));
        return musicUrl;
    }

    public static MusicUrl forTopChartsForGenre(Context context, String genreId) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("browse", "topchartforgenre", genreId));
        return musicUrl;
    }

    public static MusicUrl forSituationById(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("listennow", "situationtree"));
        return musicUrl;
    }

    public static MusicUrl forRecordRealTimeUserActivity(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("activity", "recordrealtime"));
        return musicUrl;
    }

    public static MusicUrl forRecordUserActivity(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("activity", "record"));
        return musicUrl;
    }

    public static MusicUrl forEpisode(Context context, String episodeId) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("podcast", "fetchepisode"));
        musicUrl.put("nid", (Object) episodeId);
        return musicUrl;
    }

    public static MusicUrl forSeries(Context context, String seriesId, String continuationToken) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("podcast", "fetchseries"));
        musicUrl.put("nid", (Object) seriesId);
        musicUrl.put("num", (Object) 50);
        if (!TextUtils.isEmpty(continuationToken)) {
            musicUrl.put("ct", (Object) continuationToken);
        }
        return musicUrl;
    }

    public static MusicUrl forPodcastBrowseHierarchy(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("podcast", "browsehierarchy"));
        return musicUrl;
    }

    public static MusicUrl forPodcastBrowse(Context context, String browseId) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("podcast", "browse"));
        musicUrl.put("id", (Object) browseId);
        return musicUrl;
    }

    public static MusicUrl forNotification(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("notification", "getnotification"));
        return musicUrl;
    }

    public static MusicUrl forDeleteUserDevice(Context context, String deviceId) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("devicemanagementinfo"));
        musicUrl.put("delete-id", (Object) deviceId);
        return musicUrl;
    }

    public static MusicUrl forSearch(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("query"));
        return musicUrl;
    }

    private static String getApiaryUrlRoot(Context context) {
        Object obj = new Object();
        try {
            String apiaryEndpoint = MusicPreferences.getMusicPreferences(context, obj).getApiaryEndpoint();
            MusicPreferences.releaseMusicPreferences(obj);
            String string = Feature.get().useDogfoodApiaryStack(context) ? Gservices.getString(context.getContentResolver(), "music_dogfood_api_suffix", "") : "";
            if (TextUtils.isEmpty(apiaryEndpoint)) {
                apiaryEndpoint = "https://mclients.googleapis.com";
            }
            StringBuilder sb = new StringBuilder(String.valueOf(apiaryEndpoint).length() + 8 + String.valueOf(string).length());
            sb.append(apiaryEndpoint);
            sb.append("/sj/v2.5");
            sb.append(string);
            return sb.toString();
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(obj);
            throw th;
        }
    }

    private static String getMusicPaUrlRoot(Context context) {
        Object obj = new Object();
        try {
            String musicPaEndpoint = MusicPreferences.getMusicPreferences(context, obj).getMusicPaEndpoint();
            MusicPreferences.releaseMusicPreferences(obj);
            return !TextUtils.isEmpty(musicPaEndpoint) ? musicPaEndpoint : getDefaultMusicPaUrlRoot(context);
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(obj);
            throw th;
        }
    }

    public static String getDefaultMusicPaUrlRoot(Context context) {
        return Feature.get().useDogfoodApiaryStack(context) ? "https://dogfood-music-pa.sandbox.googleapis.com" : "https://music-pa.googleapis.com";
    }

    private static String getCloudQueueSyncUrl(Context context) {
        return new Uri.Builder().scheme("https").authority(Gservices.getString(context.getContentResolver(), "music_cloud_queue_url_authority", "www.googleapis.com")).appendPath("musicqueuesync").appendPath("v1.0").build().toString();
    }

    private static String getCloudQueueSyncApiKey(Context context) {
        return Gservices.getString(context.getContentResolver(), "music_cloud_queue_private_api_key", "AIzaSyDtEV5rwG_F1jvyj6WVlOOzD2vZa8DEpLE");
    }

    public static String forLockerPlay(Context context, String songId) {
        return Uri.parse(forMplay(context)).buildUpon().appendQueryParameter("songid", songId).build().toString();
    }

    public static String forNautilusPlay(Context context, String metajamCompactKey) {
        return Uri.parse(forMplay(context)).buildUpon().appendQueryParameter("mjck", metajamCompactKey).build().toString();
    }

    public static String forMplay(Context context) {
        return Uri.parse(getStreamAuthUrlRoot(context)).buildUpon().appendPath("mplay").build().toString();
    }

    public static String forWoodstockPlay(Context context, String metajamCompactKey) {
        return Uri.parse(forWplay(context)).buildUpon().appendQueryParameter("mjck", metajamCompactKey).build().toString();
    }

    public static String forWplay(Context context) {
        return Uri.parse(getStreamAuthUrlRoot(context)).buildUpon().appendPath("wplay").build().toString();
    }

    public static String forFreePlay(Context context, String metajamCompactKey) {
        return Uri.parse(forFplay(context)).buildUpon().appendQueryParameter("mjck", metajamCompactKey).build().toString();
    }

    public static String forFplay(Context context) {
        return Uri.parse(getStreamAuthUrlRoot(context)).buildUpon().appendPath("fplay").build().toString();
    }

    public static MusicUrl forSearchSuggest(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("querysuggestion"));
        return musicUrl;
    }

    public static MusicUrl forDeleteSuggest(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("deletesuggestions"));
        return musicUrl;
    }

    private static String getStreamAuthUrlRoot(Context context) {
        Object obj = new Object();
        String streamAuthEndpoint = MusicPreferences.getMusicPreferences(context, obj).getStreamAuthEndpoint();
        MusicPreferences.releaseMusicPreferences(obj);
        return !TextUtils.isEmpty(streamAuthEndpoint) ? streamAuthEndpoint : "https://mclients.googleapis.com/music";
    }

    public static MusicUrl forPodcastSeriesFeed(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("podcastseries"));
        return musicUrl;
    }

    public static MusicUrl forPodcastSeriesFeedAsPost(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("podcastseriesfeed"));
        return musicUrl;
    }

    public static MusicUrl forPodcastSeries(Context context, String id) {
        MusicUrl forPodcastSeriesFeed = forPodcastSeriesFeed(context);
        forPodcastSeriesFeed.addPathParts(ImmutableList.of(id));
        return forPodcastSeriesFeed;
    }

    public static MusicUrl forPodcastSeriesBatchMutation(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("podcastseries", "batchmutate"));
        return musicUrl;
    }

    public static MusicUrl forPodcastEpisodeFeed(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("podcastepisode"));
        return musicUrl;
    }

    public static MusicUrl forPodcastEpisodeFeedAsPost(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("podcastepisodefeed"));
        return musicUrl;
    }

    public static MusicUrl forPodcastEpisode(Context context, String id) {
        MusicUrl forPodcastEpisodeFeed = forPodcastEpisodeFeed(context);
        forPodcastEpisodeFeed.addPathParts(ImmutableList.of(id));
        return forPodcastEpisodeFeed;
    }

    public static MusicUrl forPodcastEpisodeBatchMutation(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("podcastepisode", "batchmutate"));
        return musicUrl;
    }

    public static MusicUrl forAdaptiveHome(Context context) {
        String valueOf = String.valueOf(getMusicPaUrlRoot(context));
        String valueOf2 = String.valueOf("/v1/ij");
        MusicUrl musicUrl = new MusicUrl(context, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), false);
        musicUrl.set("alt", "proto");
        musicUrl.addPathParts(ImmutableList.of("gethome"));
        return musicUrl;
    }

    public static MusicUrl forAdaptivePage(Context context) {
        String valueOf = String.valueOf(getMusicPaUrlRoot(context));
        String valueOf2 = String.valueOf("/v1/ij");
        MusicUrl musicUrl = new MusicUrl(context, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), false);
        musicUrl.set("alt", "proto");
        musicUrl.addPathParts(ImmutableList.of("pages"));
        return musicUrl;
    }

    public static MusicUrl forMessages(Context context) {
        String valueOf = String.valueOf(getMusicPaUrlRoot(context));
        String valueOf2 = String.valueOf("/v1/ij");
        MusicUrl musicUrl = new MusicUrl(context, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), false);
        musicUrl.set("alt", "proto");
        musicUrl.addPathParts(ImmutableList.of("getmessages"));
        return musicUrl;
    }

    public static MusicUrl forBestGuess(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context));
        musicUrl.set("alt", "json");
        musicUrl.addPathParts(ImmutableList.of("listennow", "getbestguess"));
        return musicUrl;
    }

    public static MusicUrl forDismissal(Context context) {
        String musicPaUrlRoot = getMusicPaUrlRoot(context);
        StringBuilder sb = new StringBuilder(String.valueOf(musicPaUrlRoot).length() + 20);
        sb.append(musicPaUrlRoot);
        sb.append("/v1/dismissal");
        sb.append(":submit");
        MusicUrl musicUrl = new MusicUrl(context, sb.toString(), false);
        musicUrl.set("alt", "proto");
        return musicUrl;
    }

    public static MusicUrl forEntityBrowserRoot(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, "https://playmusicentitybrowser.googleapis.com/v1/rootEntities:batchGet", false);
        musicUrl.put("key", (Object) getEntityBrowserApiKey(context));
        musicUrl.set("alt", "proto");
        return musicUrl;
    }

    private static String getEntityBrowserApiKey(Context context) {
        return Gservices.getString(context.getContentResolver(), "music_entity_browser_api_key", "AIzaSyBcE-OOIbhjyR83gm4r2MFCu4MJmprNXsw");
    }

    public static MusicUrl forDeleteRecommendations(Context context) {
        MusicUrl musicUrl = new MusicUrl(context, getApiaryUrlRoot(context), true);
        musicUrl.addPathParts(ImmutableList.of("delete", "flushuseractionhistory"));
        musicUrl.set("alt", "json");
        return musicUrl;
    }
}
