package com.google.android.music.document;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ProjectionUtils;

/* loaded from: classes.dex */
public class DocumentFactory {
    public static Document makeAlbumDocument(long albumId, String albumMetajamId, String albumName, String artistName, String artistMetajamId, String artUrl, boolean isNautilus, boolean showDefaultSubtitle, final long artistId) {
        Document document = new Document();
        document.setType(Document.Type.ALBUM);
        document.setAlbumMetajamId(albumMetajamId);
        document.setAlbumName(albumName);
        document.setTitle(albumName);
        document.setArtistName(artistName);
        document.setArtUrl(artUrl);
        document.setIsNautilus(isNautilus);
        document.setId(albumId);
        document.setAlbumId(albumId);
        document.setArtistId(artistId);
        if (!TextUtils.isEmpty(artistMetajamId)) {
            document.setArtistMetajamId(artistMetajamId);
        }
        document.setShowDefaultSubtitle(showDefaultSubtitle);
        return document;
    }

    public static Document makeAlbumDocument(long albumId, String albumMetajamId, String albumName, String artistName, String artistMetajamId, String artUrl, boolean isNautilus) {
        return makeAlbumDocument(albumId, albumMetajamId, albumName, artistName, artistMetajamId, artUrl, isNautilus, true, -1L);
    }

    public static Document makeAllSongsArtistDocument(long artistId, String artistMetajamId, String artistName, String artUrl, boolean isNautilus) {
        Document document = new Document();
        document.setType(Document.Type.ALL_SONGS_ARTIST);
        setCommonArtistFields(document, artistId, artistMetajamId, artistName, artUrl, isNautilus);
        return document;
    }

    public static Document makeArtistDocument(long artistId, String artistMetajamId, String artistName, String artUrl, boolean isNautilus) {
        Document document = new Document();
        document.setType(Document.Type.ARTIST);
        setCommonArtistFields(document, artistId, artistMetajamId, artistName, artUrl, isNautilus);
        return document;
    }

    private static void setCommonArtistFields(Document doc, long artistId, String artistMetajamId, String artistName, String artUrl, boolean isNautilus) {
        doc.setId(artistId);
        doc.setArtistId(artistId);
        doc.setArtistMetajamId(artistMetajamId);
        doc.setArtistName(artistName);
        doc.setTitle(artistName);
        doc.setArtUrl(artUrl);
        doc.setIsNautilus(isNautilus);
    }

    public static Document makePlaylistDocument(long playlistId, String playlistName, int playlistType, String shareToken, String artUrl) {
        Document document = new Document();
        document.setType(Document.Type.PLAYLIST);
        document.setId(playlistId);
        document.setTitle(playlistName);
        document.setPlaylistName(playlistName);
        document.setPlaylistType(playlistType);
        document.setPlaylistShareToken(shareToken);
        document.setArtUrl(artUrl);
        return document;
    }

    public static Document makeAutoPlaylistDocument(long autoPlaylistId) {
        Document document = new Document();
        document.setType(Document.Type.PLAYLIST);
        document.setPlaylistType(100);
        document.setId(autoPlaylistId);
        return document;
    }

    public static Document makeAllSongsGenreDocument(long genreId, String genreName) {
        Document document = new Document();
        document.setType(Document.Type.ALL_SONGS_GENRE);
        setCommonGenreFields(document, genreId, genreName);
        return document;
    }

    private static void setCommonGenreFields(Document doc, long genreId, String genreName) {
        doc.setId(genreId);
        doc.setTitle(genreName);
        doc.setGenreId(genreName);
    }

    public static Document makeSharedWithMeDocument(String shareToken, String playlistName) {
        Document document = new Document();
        document.setIsNautilus(true);
        document.setType(Document.Type.PLAYLIST);
        document.setPlaylistType(70);
        document.setPlaylistShareToken(shareToken);
        document.setPlaylistName(playlistName);
        document.setTitle(playlistName);
        return document;
    }

    public static Document makeRadioStationDocument(Context context, long radioId, String radioSourceId, String radioSeedId, int radioSeedType, String radioName, String radioDescription, String artUrl, String compositeSquareArtUrl, String compositeWideArtUrl, boolean isNautilus, boolean showDefaultSubtitle) {
        Document document = new Document();
        document.setType(Document.Type.RADIO);
        document.setTitle(radioName);
        document.setDescription(radioDescription);
        document.setArtUrl(artUrl);
        document.setCompositeSquareArtUrl(compositeSquareArtUrl);
        document.setCompositeWideArtUrl(compositeWideArtUrl);
        document.setIsNautilus(isNautilus);
        document.setRadioRemoteId(radioSourceId);
        if (!TextUtils.isEmpty(radioSeedId)) {
            document.setRadioSeedId(radioSeedId);
        }
        document.setRadioSeedType(radioSeedType);
        if (!ProjectionUtils.isFauxNautilusId(radioId)) {
            document.setId(radioId);
        }
        if (showDefaultSubtitle) {
            Object obj = new Object();
            try {
                if (MusicPreferences.getMusicPreferences(context, obj).displayRadioAsInstantMix()) {
                    document.setSubTitle(context.getString(R.string.mainstage_instant_mix_description));
                } else {
                    document.setSubTitle(context.getString(R.string.mainstage_radio_description));
                }
            } finally {
                MusicPreferences.releaseMusicPreferences(obj);
            }
        }
        return document;
    }

    public static Document makeRadioStationDocument(Context context, long radioId, String radioSourceId, String radioSeedId, int radioSeedType, String radioName, String radioDescription, String artUrl, String compositeSquareArtUrl, String compositeWideArtUrl, boolean isNautilus) {
        return makeRadioStationDocument(context, radioId, radioSourceId, radioSeedId, radioSeedType, radioName, radioDescription, artUrl, compositeSquareArtUrl, compositeWideArtUrl, isNautilus, true);
    }

    public static Document makeSinglePodcastEpisodeDocument(String episodeId, String seriesId, String title, String artUrl) {
        Document document = new Document();
        document.setIsNautilus(true);
        document.setType(Document.Type.PODCAST_EPISODE);
        document.setPodcastEpisodeId(episodeId);
        document.setPodcastSeriesId(seriesId);
        document.setTitle(title);
        document.setArtUrl(artUrl);
        return document;
    }

    public static Document makePodcastSeriesDocument(String seriesId, String title, String artUrl) {
        Document document = new Document();
        document.setIsNautilus(true);
        document.setType(Document.Type.PODCAST_SERIES);
        document.setPodcastSeriesId(seriesId);
        document.setTitle(title);
        document.setArtUrl(artUrl);
        return document;
    }

    public static Document makePodcastPodlistDocument(String podlistId, String title, String artCompositeSquare, String artCompositeWide) {
        Document document = new Document();
        document.setIsNautilus(true);
        document.setType(Document.Type.PODCAST_PODLIST);
        document.setPodcastPodlistId(podlistId);
        document.setTitle(title);
        document.setCompositeSquareArtUrl(artCompositeSquare);
        document.setCompositeWideArtUrl(artCompositeWide);
        return document;
    }

    public static Document makeSubscriptionTrackDocument(String metajamId, String title, String artUrl) {
        Document document = new Document();
        document.setType(Document.Type.TRACK);
        document.setIsNautilus(true);
        document.setTrackMetajamId(metajamId);
        document.setTitle(title);
        document.setArtUrl(artUrl);
        return document;
    }
}
