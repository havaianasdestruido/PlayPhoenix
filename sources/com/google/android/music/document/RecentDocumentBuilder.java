package com.google.android.music.document;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.LabelUtils;

/* loaded from: classes.dex */
public class RecentDocumentBuilder {
    public static final String[] RECENT_PROJECTION = {"_id", "album_id", "album_name", "StoreAlbumId", "album_artist_id", "album_artist", "album_art", "ArtistMetajamId", "artworkUrl", "playlist_id", "playlist_name", "playlist_type", "playlist_share_token", "playlist_art_url", "playlist_owner_name", "radio_seed_source_id", "radio_seed_source_type", "radio_source_id", "radio_id", "radio_name", "radio_art", "RecentReason", "hasLocal", "radio_is_in_library", "radio_art_composite_square", "radio_art_composite_wide", "series_metajam_id", "series_title", "series_author", "series_art", "podlist_metajam_id", "podlist_title", "podlist_composite_art_square", "radio_byline_text", "radio_content_category"};

    public static Document buildSingleDocument(Context context, Cursor cursor, int position) {
        if (cursor == null || !cursor.moveToPosition(position)) {
            return null;
        }
        return buildSingleDocument(context, cursor);
    }

    public static Document buildSingleDocument(Context context, Cursor cursor) {
        String string;
        int i;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String str = null;
        if (cursor == null) {
            return null;
        }
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            Document document = new Document();
            if (!cursor.isNull(1)) {
                String string8 = cursor.getString(2);
                long j = cursor.getLong(1);
                long j2 = cursor.getLong(4);
                String string9 = cursor.getString(5);
                document.setType(Document.Type.ALBUM);
                document.setId(j);
                document.setTitle(string8);
                document.setSubTitle(string9);
                document.setAlbumId(j);
                document.setAlbumName(string8);
                document.setArtistName(string9);
                document.setArtistId(j2);
                if (!cursor.isNull(3)) {
                    document.setAlbumMetajamId(cursor.getString(3));
                }
                if (!cursor.isNull(7)) {
                    document.setArtistMetajamId(cursor.getString(7));
                }
                if (!cursor.isNull(8)) {
                    document.setArtUrl(cursor.getString(8));
                }
            } else if (!cursor.isNull(3)) {
                String string10 = cursor.getString(3);
                String string11 = cursor.getString(2);
                String string12 = cursor.getString(5);
                document.setIsNautilus(true);
                document.setType(Document.Type.ALBUM);
                document.setAlbumMetajamId(string10);
                if (!cursor.isNull(8)) {
                    document.setArtUrl(cursor.getString(8));
                }
                document.setAlbumName(string11);
                document.setTitle(string11);
                document.setSubTitle(string12);
                document.setArtistName(string12);
                if (!cursor.isNull(7)) {
                    document.setArtistMetajamId(cursor.getString(7));
                }
            } else if (!cursor.isNull(9)) {
                long j3 = cursor.getLong(9);
                String string13 = cursor.getString(10);
                document.setId(j3);
                document.setType(Document.Type.PLAYLIST);
                int i2 = cursor.getInt(11);
                String string14 = cursor.getString(14);
                if ((i2 == 71 || i2 == 70 || i2 == 51) && !TextUtils.isEmpty(string14)) {
                    string7 = context.getString(R.string.by_owner_playlist_label, string14);
                } else {
                    string7 = LabelUtils.getPlaylistSecondaryLabel(context, i2);
                }
                document.setTitle(string13);
                document.setPlaylistName(string13);
                document.setSubTitle(string7);
                document.setPlaylistType(i2);
                document.setPlaylistShareToken(cursor.getString(12));
                document.setArtUrl(cursor.getString(13));
                document.setPlaylistOwnerName(string14);
            } else if (!cursor.isNull(26)) {
                document.setType(Document.Type.PODCAST_SERIES);
                document.setPodcastSeriesId(cursor.getString(26));
                if (!cursor.isNull(27)) {
                    string5 = cursor.getString(27);
                } else {
                    string5 = null;
                }
                document.setTitle(string5);
                if (!cursor.isNull(28)) {
                    string6 = cursor.getString(28);
                } else {
                    string6 = null;
                }
                document.setSubTitle(string6);
                if (!cursor.isNull(29)) {
                    str = cursor.getString(29);
                }
                document.setArtUrl(str);
            } else if (!cursor.isNull(30)) {
                document.setType(Document.Type.PODCAST_PODLIST);
                if (!cursor.isNull(30)) {
                    string3 = cursor.getString(30);
                } else {
                    string3 = null;
                }
                document.setPodcastPodlistId(string3);
                if (!cursor.isNull(31)) {
                    string4 = cursor.getString(31);
                } else {
                    string4 = null;
                }
                document.setTitle(string4);
                if (!cursor.isNull(32)) {
                    str = cursor.getString(32);
                }
                document.setCompositeSquareArtUrl(str);
                document.setSubTitle(context.getString(R.string.mainstage_radio_description));
            } else if (!cursor.isNull(18)) {
                long j4 = cursor.getLong(18);
                String string15 = cursor.getString(19);
                String string16 = cursor.getString(20);
                document.setType(Document.Type.RADIO);
                document.setId(j4);
                document.setTitle(string15);
                document.setArtUrl(string16);
                if (!cursor.isNull(15)) {
                    string = cursor.getString(15);
                } else {
                    string = null;
                }
                document.setRadioSeedId(string);
                if (!cursor.isNull(16)) {
                    i = cursor.getInt(16);
                } else {
                    i = -1;
                }
                document.setRadioSeedType(i);
                if (!cursor.isNull(17)) {
                    string2 = cursor.getString(17);
                } else {
                    string2 = null;
                }
                document.setRadioRemoteId(string2);
                if (!cursor.isNull(33)) {
                    String string17 = cursor.getString(33);
                    document.setRadioBylineText(string17);
                    document.setSubTitle(string17);
                } else if (musicPreferences.displayRadioAsInstantMix()) {
                    document.setSubTitle(context.getString(R.string.mainstage_instant_mix_description));
                } else {
                    document.setSubTitle(context.getString(R.string.mainstage_radio_description));
                }
                if (!cursor.isNull(34)) {
                    str = cursor.getString(34);
                }
                document.setRadioContentCategory(str);
                boolean isRadioInLibrary = MusicContent.RadioStations.isRadioInLibrary(cursor.getInt(23));
                document.setCanRemoveFromLibrary(isRadioInLibrary);
                document.setCanAddToLibrary(!isRadioInLibrary);
                if (!cursor.isNull(24)) {
                    document.setCompositeSquareArtUrl(cursor.getString(24));
                }
                if (!cursor.isNull(25)) {
                    document.setCompositeWideArtUrl(cursor.getString(25));
                }
            } else {
                int i3 = cursor.getInt(0);
                StringBuilder sb = new StringBuilder(40);
                sb.append("Invalid item in recents. Id: ");
                sb.append(i3);
                Log.wtf("RecentDocBuilder", sb.toString());
                return null;
            }
            document.setHasLocal(cursor.getInt(22) != 0);
            document.setMainstageReason(cursor.getInt(21));
            document.setCanDismiss(true);
            document.setPosition(cursor.getPosition());
            document.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.LISTEN_NOW);
            document.setCollectionId("listen_now_recent");
            return document;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }
}
