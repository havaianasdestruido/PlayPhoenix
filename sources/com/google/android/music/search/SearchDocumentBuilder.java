package com.google.android.music.search;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.android.music.R;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.document.Document;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class SearchDocumentBuilder {
    public static final String[] CURSOR_COLUMNS = {"_id", "ListType", "searchName", "Album", "AlbumArtist", "AlbumArtistId", "Artist", "AlbumId", "artworkUrl", "Nid", "StoreAlbumId", "ArtistMetajamId", "genreArtUris", "genreServerId", "name", "parentGenreId", "subgenreCount", "searchType", PublicContentProviderConstants.Account.NAME_COLUMN, "ShareToken", "OwnerName", "Description", "OwnerProfilePhotoUrl", "Vid", "radio_name", "radio_description", "radio_seed_source_id", "radio_seed_source_type", "radio_content_type", "VThumbnailUrl", "videoTitle", "situation_id", "situation_title", "situation_description", "situation_wide_image_url", "situation_image_url", "radio_is_in_library", "radio_art_composite_square", "series_id", "series_title", "series_author", "series_art", "series_explicit_type", "trackAvailableForPurchase", "trackAvailableForSubscription", "explicitType", "searchEntryContext", "radio_content_category"};

    public static Document getAlbumDocument(Cursor cursor) {
        Document document = new Document();
        document.setType(Document.Type.ALBUM);
        Document populateDocument = populateDocument(document, cursor);
        populateDocument.setTitle(populateDocument.getAlbumName());
        populateDocument.setSubTitle(populateDocument.getArtistName());
        if (!cursor.isNull(45)) {
            populateDocument.setExplicitType(ExplicitType.fromContentType(cursor.getInt(45)));
        }
        return populateDocument;
    }

    public static Document getArtistDocument(Cursor cursor) {
        Document document = new Document();
        document.setType(Document.Type.ARTIST);
        Document populateDocument = populateDocument(document, cursor);
        if (populateDocument.getArtistName() != null) {
            populateDocument.setTitle(populateDocument.getArtistName());
        }
        populateDocument.setArtistId(populateDocument.getId());
        return populateDocument;
    }

    public static Document getPlaylistDocument(Context context, Cursor cursor) {
        String str;
        Document document = new Document();
        document.setType(Document.Type.PLAYLIST);
        Document populateDocument = populateDocument(document, cursor);
        String playlistOwnerName = populateDocument.getPlaylistOwnerName();
        if (!TextUtils.isEmpty(playlistOwnerName)) {
            str = context.getResources().getString(R.string.by_owner_playlist_label, playlistOwnerName);
        } else {
            str = "";
        }
        populateDocument.setTitle(populateDocument.getPlaylistName());
        populateDocument.setSubTitle(str);
        return populateDocument;
    }

    public static Document getRadioDocument(Cursor cursor) {
        Document document = new Document();
        if (2 == cursor.getInt(28)) {
            document.setType(Document.Type.PODCAST_PODLIST);
            document.setSituationContainsPodlists(true);
            Document populateDocument = populateDocument(document, cursor);
            if (!cursor.isNull(26)) {
                populateDocument.setPodcastPodlistId(cursor.getString(26));
                return populateDocument;
            }
            return populateDocument;
        }
        document.setType(Document.Type.RADIO);
        Document populateDocument2 = populateDocument(document, cursor);
        boolean isRadioInLibrary = MusicContent.RadioStations.isRadioInLibrary(cursor.getInt(36));
        populateDocument2.setCanRemoveFromLibrary(isRadioInLibrary);
        populateDocument2.setCanAddToLibrary(!isRadioInLibrary);
        return populateDocument2;
    }

    public static Document getTrackDocument(Cursor cursor) {
        Document document = new Document();
        document.setType(Document.Type.TRACK);
        if (!cursor.isNull(43)) {
            document.setAvailableForPurchase(cursor.getInt(43) != 0);
        }
        if (!cursor.isNull(44)) {
            document.setAvailableForSubscription(cursor.getInt(44) != 0);
        }
        Document populateDocument = populateDocument(document, cursor);
        populateDocument.setSubTitle(populateDocument.getArtistName());
        if (!cursor.isNull(45)) {
            populateDocument.setExplicitType(ExplicitType.fromContentType(cursor.getInt(45)));
        }
        return populateDocument;
    }

    public static Document getGenreDocument(Cursor cursor) {
        Document document = new Document();
        document.setType(Document.Type.NAUTILUS_GENRE);
        populateDocument(document, cursor);
        return document;
    }

    public static Document getVideoDocument(Cursor cursor) {
        Document document = new Document();
        document.setType(Document.Type.VIDEO);
        populateDocument(document, cursor);
        return document;
    }

    public static Document getSituationDocument(Cursor cursor) {
        Document document = new Document();
        document.setType(Document.Type.SITUATION);
        document.setIsTopLevelSituation(true);
        populateDocument(document, cursor);
        return document;
    }

    public static Document getPodcastSeriesDocument(Cursor cursor) {
        Document document = new Document();
        document.setType(Document.Type.PODCAST_SERIES);
        populateDocument(document, cursor);
        document.setPodcastSeriesId(cursor.getString(38));
        if (!cursor.isNull(42)) {
            document.setExplicitType(ExplicitType.fromContentType(cursor.getInt(42)));
        }
        return document;
    }

    public static Document getDocument(Context context, Cursor cursor, SearchClusterInfo clusterInfo, String searchQuery) {
        Document artistDocument;
        int i = cursor.getInt(17);
        switch (i) {
            case 1:
            case 2:
            case 6:
                artistDocument = getArtistDocument(cursor);
                break;
            case 3:
            case 7:
                artistDocument = getAlbumDocument(cursor);
                break;
            case 4:
                artistDocument = getPlaylistDocument(context, cursor);
                break;
            case 5:
            case 8:
                artistDocument = getTrackDocument(cursor);
                break;
            case 9:
                artistDocument = getGenreDocument(cursor);
                break;
            case 10:
                artistDocument = getRadioDocument(cursor);
                break;
            case 11:
                artistDocument = getSituationDocument(cursor);
                break;
            case 12:
                artistDocument = getPodcastSeriesDocument(cursor);
                break;
            case 13:
                artistDocument = getVideoDocument(cursor);
                break;
            default:
                StringBuilder sb = new StringBuilder(45);
                sb.append("Cursor row is of an unknown type: ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
        }
        if (clusterInfo != null) {
            artistDocument.setCollectionId(clusterInfo.getId());
            artistDocument.setCollectionPos(clusterInfo.getClusterPosition());
        }
        if (searchQuery != null) {
            artistDocument.setSearchString(searchQuery);
            artistDocument.setIsFromSearch(true);
        }
        if (!cursor.isNull(46)) {
            artistDocument.setSearchEntryContext(cursor.getString(46));
        }
        artistDocument.setRemoteSearchResult(clusterInfo.getClusterOrigin() == 1);
        return artistDocument;
    }

    private static Document populateDocument(Document doc, Cursor cursor) {
        if (!cursor.isNull(0)) {
            doc.setId(cursor.getLong(0));
        }
        if (!cursor.isNull(7)) {
            doc.setAlbumId(cursor.getLong(7));
        }
        if (!cursor.isNull(3)) {
            doc.setAlbumName(cursor.getString(3));
        }
        if (!cursor.isNull(5)) {
            doc.setArtistId(cursor.getLong(5));
        }
        if (!cursor.isNull(4)) {
            doc.setArtistName(cursor.getString(4));
        }
        if (!cursor.isNull(6)) {
            doc.setArtistName(cursor.getString(6));
        }
        if (!cursor.isNull(8)) {
            doc.setArtUrl(cursor.getString(8));
        }
        if (!cursor.isNull(1)) {
            doc.setPlaylistType(cursor.getInt(1));
        }
        if (!cursor.isNull(2)) {
            doc.setTitle(cursor.getString(2));
        }
        if (!cursor.isNull(9)) {
            doc.setTrackMetajamId(cursor.getString(9));
        }
        if (!cursor.isNull(10)) {
            doc.setAlbumMetajamId(cursor.getString(10));
        }
        if (!cursor.isNull(11)) {
            doc.setArtistMetajamId(cursor.getString(11));
        }
        if (!cursor.isNull(12)) {
            doc.setArtUrl(cursor.getString(12));
        }
        if (!cursor.isNull(13)) {
            doc.setGenreId(cursor.getString(13));
        }
        if (!cursor.isNull(14)) {
            doc.setTitle(cursor.getString(14));
        }
        if (!cursor.isNull(15)) {
            doc.setParentGenreId(cursor.getString(15));
        }
        if (!cursor.isNull(16)) {
            doc.setSubgenreCount(cursor.getInt(16));
        }
        if (!cursor.isNull(18)) {
            doc.setPlaylistName(cursor.getString(18));
        }
        if (!cursor.isNull(19)) {
            doc.setPlaylistShareToken(cursor.getString(19));
        }
        if (!cursor.isNull(20)) {
            doc.setPlaylistOwnerName(cursor.getString(20));
        }
        if (!cursor.isNull(21)) {
            doc.setDescription(cursor.getString(21));
        }
        if (!cursor.isNull(22)) {
            doc.setProfilePhotoUrl(cursor.getString(22));
        }
        if (!cursor.isNull(23)) {
            doc.setVideoId(cursor.getString(23));
        }
        if (!cursor.isNull(24)) {
            doc.setTitle(cursor.getString(24));
        }
        if (!cursor.isNull(25)) {
            doc.setSubTitle(cursor.getString(25));
        }
        if (!cursor.isNull(26)) {
            doc.setRadioSeedId(cursor.getString(26));
        }
        if (!cursor.isNull(27)) {
            doc.setRadioSeedType(cursor.getInt(27));
        }
        if (!cursor.isNull(29)) {
            doc.setVideoThumbnailUrl(cursor.getString(29));
        }
        if (!cursor.isNull(30)) {
            doc.setTitle(cursor.getString(30));
        }
        if (!cursor.isNull(31)) {
            doc.setSituationId(cursor.getString(31));
        }
        if (!cursor.isNull(32)) {
            doc.setTitle(cursor.getString(32));
        }
        if (!cursor.isNull(33)) {
            doc.setDescription(cursor.getString(33));
        }
        if (!cursor.isNull(34)) {
            doc.setSituationWideArtUrl(cursor.getString(34));
        }
        if (!cursor.isNull(35)) {
            doc.setArtUrl(cursor.getString(35));
        }
        if (!cursor.isNull(37)) {
            doc.setCompositeSquareArtUrl(cursor.getString(37));
        }
        if (!cursor.isNull(39)) {
            doc.setTitle(cursor.getString(39));
        }
        if (!cursor.isNull(40)) {
            doc.setSubTitle(cursor.getString(40));
        }
        if (!cursor.isNull(41)) {
            doc.setArtUrl(cursor.getString(41));
        }
        if (!cursor.isNull(47)) {
            doc.setRadioContentCategory(cursor.getString(47));
        }
        doc.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.SEARCH);
        return doc;
    }
}
