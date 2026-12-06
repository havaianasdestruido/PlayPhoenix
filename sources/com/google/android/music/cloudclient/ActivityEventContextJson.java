package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class ActivityEventContextJson extends GenericJson {
    @Key("albumId")
    public AlbumIdJson mAlbumId;
    @Key("artistShuffleId")
    public ArtistShuffleIdJson mArtistShuffleId;
    @Key("autoPlaylistId")
    public AutoPlaylistIdJson mAutoPlaylistId;
    @Key("distilledContextToken")
    public String mDistilledContextToken;
    @Key("libraryId")
    public MyLibraryIdJson mLibraryId;
    @Key("playlistId")
    public PlaylistIdJson mPlaylistId;
    @Key("podcastEpisodeId")
    public PodcastEpisodeIdJson mPodcastEpisodeId;
    @Key("podlistId")
    public PodlistIdJson mPodlistId;
    @Key("radioId")
    public RadioIdJson mRadioIdJson;
    @Key("searchId")
    public SearchIdJson mSearchId;
    @Key("podcastSeriesId")
    public SeriesIdJson mSeriesId;
    @Key("topSongsId")
    public TopSongsIdJson mTopSongsId;

    /* loaded from: classes.dex */
    public static class AlbumIdJson extends GenericJson {
        @Key("metajamCompactKey")
        public String mMetajamCompactKey;
    }

    /* loaded from: classes.dex */
    public static class ArtistIdJson extends GenericJson {
        @Key("lockerArtistName")
        public String mLockerArtistName;
        @Key("metajamCompactKey")
        public String mMetajamCompactKey;
    }

    /* loaded from: classes.dex */
    public static class ArtistShuffleIdJson extends GenericJson {
        @Key("artistId")
        public ArtistIdJson mArtistId;
    }

    /* loaded from: classes.dex */
    public static class AutoPlaylistIdJson extends GenericJson {
        @Key("autoPlaylistType")
        public int mAutoPlaylistType;
    }

    /* loaded from: classes.dex */
    public static class MyLibraryIdJson extends GenericJson {
    }

    /* loaded from: classes.dex */
    public static class PlaylistIdJson extends GenericJson {
        @Key("lockerPlaylistId")
        public String mLockerPlaylistId;
        @Key("playlistShareToken")
        public String mPlaylistShareToken;
    }

    /* loaded from: classes.dex */
    public static class PodcastEpisodeIdJson extends GenericJson {
        @Key("metajamCompactKey")
        public String mMetajamCompactKey;
    }

    /* loaded from: classes.dex */
    public static class PodlistIdJson extends GenericJson {
        @Key("metajamCompactKey")
        public String mMetajamCompactKey;
    }

    /* loaded from: classes.dex */
    public static class RadioIdJson extends GenericJson {
        public static final String LUCKY_VALUE = "IFL";
        @Key("feelingLucky")
        public String mFeelingLucky;
        @Key("radioId")
        public String mRadioId;
        @Key("seedInfo")
        public SeedInfo mSeedInfo;

        /* loaded from: classes.dex */
        public static class SeedInfo extends GenericJson {
            @Key("albumReleaseMetajamCompactKey")
            public String mAlbumReleaseMetajamCompactKey;
            @Key("artistMetajamCompactKey")
            public String mArtistMetajamCompactKey;
            @Key("curatedStationMetajamCompactKey")
            public String mCuratedStationMetajamCompactKey;
            @Key("genreId")
            public String mGenreId;
            @Key("playlistShareToken")
            public String mPlaylistShareToken;
            @Key("trackLockerId")
            public String mTrackLockerId;
            @Key("trackMetajamCompactKey")
            public String mTrackMetajamCompactKey;
        }
    }

    /* loaded from: classes.dex */
    public static class SearchIdJson extends GenericJson {
        @Key("bestMatchId")
        public BestMatchIdJson mBestMatchId;
        @Key("songsId")
        public SongsIdJson mSongsId;

        /* loaded from: classes.dex */
        public static class BestMatchIdJson extends GenericJson {
        }

        /* loaded from: classes.dex */
        public static class SongsIdJson extends GenericJson {
        }
    }

    /* loaded from: classes.dex */
    public static class SeriesIdJson extends GenericJson {
        @Key("metajamCompactKey")
        public String mMetajamCompactKey;
    }

    /* loaded from: classes.dex */
    public static class TopSongsIdJson extends GenericJson {
        @Key("allSongsId")
        public AllSongsIdJson mAllSongsId;
        @Key("artistId")
        public ArtistIdJson mArtistId;
        @Key("genreId")
        public GenreIdJson mGenreId;

        /* loaded from: classes.dex */
        public static class AllSongsIdJson extends GenericJson {
        }

        /* loaded from: classes.dex */
        public static class GenreIdJson extends GenericJson {
            @Key("genreName")
            public String mGenreName;
        }
    }

    @Deprecated
    public static ActivityEventContextJson createRadioContext(String remoteRadioId) {
        ActivityEventContextJson activityEventContextJson = new ActivityEventContextJson();
        RadioIdJson radioIdJson = new RadioIdJson();
        activityEventContextJson.mRadioIdJson = radioIdJson;
        radioIdJson.mRadioId = remoteRadioId;
        return activityEventContextJson;
    }

    @Deprecated
    public static ActivityEventContextJson createIFLRadioContext() {
        ActivityEventContextJson activityEventContextJson = new ActivityEventContextJson();
        RadioIdJson radioIdJson = new RadioIdJson();
        activityEventContextJson.mRadioIdJson = radioIdJson;
        radioIdJson.mFeelingLucky = RadioIdJson.LUCKY_VALUE;
        return activityEventContextJson;
    }
}
