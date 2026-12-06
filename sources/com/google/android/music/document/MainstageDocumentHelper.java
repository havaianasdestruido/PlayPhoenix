package com.google.android.music.document;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.LabelUtils;

/* loaded from: classes.dex */
public class MainstageDocumentHelper {
    public static final String[] MAINSTAGE_PROJECTION = {"_id", "album_id", "album_name", "playlist_id", "playlist_name", "playlist_type", "playlist_share_token", "playlist_art_url", "playlist_owner_name", "playlist_owner_profile_photo_url", "album_artist_id", "album_artist", "radio_id", "radio_name", "radio_art", "reason", "StoreAlbumId", "artworkUrl", "hasLocal", "ArtistMetajamId", "radio_seed_source_type", "radio_seed_source_id", "radio_source_id", "reason_text", "mainstage_description", "album_artist_profile_image", "playlist_editor_artwork", "radio_highlight_color", "radio_profile_image", "radio_is_in_library", "radio_art_composite_square", "radio_art_composite_wide", "AlbumExplicitType"};

    public static Document buildMainstageDocument(Context context, Document doc, Cursor cursor) {
        int i;
        String string;
        String string2;
        String string3;
        String str = null;
        if (cursor == null) {
            return null;
        }
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            if (!cursor.isNull(1)) {
                String string4 = cursor.getString(2);
                long j = cursor.getLong(1);
                long j2 = cursor.getLong(10);
                String string5 = cursor.getString(11);
                doc.setType(Document.Type.ALBUM);
                doc.setId(j);
                doc.setTitle(string4);
                doc.setSubTitle(string5);
                doc.setAlbumId(j);
                doc.setAlbumName(string4);
                doc.setArtistName(string5);
                doc.setArtistId(j2);
                if (!cursor.isNull(16)) {
                    doc.setAlbumMetajamId(cursor.getString(16));
                }
                if (!cursor.isNull(19)) {
                    doc.setArtistMetajamId(cursor.getString(19));
                }
            } else if (!cursor.isNull(3)) {
                long j3 = cursor.getLong(3);
                String string6 = cursor.getString(4);
                doc.setId(j3);
                doc.setType(Document.Type.PLAYLIST);
                int i2 = cursor.getInt(5);
                String string7 = cursor.getString(8);
                if ((i2 == 71 || i2 == 70 || i2 == 51) && !TextUtils.isEmpty(string7)) {
                    string3 = context.getString(R.string.by_owner_playlist_label, string7);
                } else {
                    string3 = LabelUtils.getPlaylistSecondaryLabel(context, i2);
                }
                doc.setTitle(string6);
                doc.setPlaylistName(string6);
                doc.setSubTitle(string3);
                doc.setPlaylistType(i2);
                doc.setPlaylistShareToken(cursor.getString(6));
                doc.setArtUrl(cursor.getString(7));
                doc.setPlaylistOwnerName(string7);
                doc.setProfilePhotoUrl(cursor.getString(9));
                doc.setPlaylistEditorArtwork(cursor.getString(26));
                if (!cursor.isNull(21)) {
                    doc.setRadioSeedId(cursor.getString(21));
                }
            } else if (!cursor.isNull(12)) {
                long j4 = cursor.getLong(12);
                String string8 = cursor.getString(13);
                String string9 = cursor.getString(14);
                doc.setType(Document.Type.RADIO);
                doc.setId(j4);
                doc.setTitle(string8);
                doc.setArtUrl(string9);
                doc.setRadioSeedId(cursor.isNull(21) ? null : cursor.getString(21));
                if (!cursor.isNull(20)) {
                    i = cursor.getInt(20);
                } else {
                    i = -1;
                }
                doc.setRadioSeedType(i);
                if (!cursor.isNull(22)) {
                    string = cursor.getString(22);
                } else {
                    string = null;
                }
                doc.setRadioRemoteId(string);
                if (musicPreferences.displayRadioAsInstantMix()) {
                    doc.setSubTitle(context.getString(R.string.mainstage_instant_mix_description));
                } else {
                    doc.setSubTitle(null);
                }
                doc.setRadioHighlightColor(cursor.getString(27));
                doc.setProfilePhotoUrl(cursor.getString(28));
                if (i == 4 || i == 7) {
                    doc.setProfilePhotoUrl(string9);
                }
                boolean isRadioInLibrary = MusicContent.RadioStations.isRadioInLibrary(cursor.getInt(29));
                doc.setCanRemoveFromLibrary(isRadioInLibrary);
                doc.setCanAddToLibrary(!isRadioInLibrary);
                if (!cursor.isNull(30)) {
                    string2 = cursor.getString(30);
                } else {
                    string2 = null;
                }
                doc.setCompositeSquareArtUrl(string2);
                if (!cursor.isNull(31)) {
                    str = cursor.getString(31);
                }
                doc.setCompositeWideArtUrl(str);
            } else if (!cursor.isNull(16)) {
                String string10 = cursor.getString(16);
                String string11 = cursor.getString(2);
                String string12 = cursor.getString(11);
                String string13 = cursor.getString(25);
                doc.setIsNautilus(true);
                doc.setType(Document.Type.ALBUM);
                doc.setAlbumMetajamId(string10);
                if (!cursor.isNull(17)) {
                    doc.setArtUrl(cursor.getString(17));
                }
                doc.setAlbumName(string11);
                doc.setTitle(string11);
                doc.setSubTitle(string12);
                doc.setArtistName(string12);
                if (!cursor.isNull(19)) {
                    doc.setArtistMetajamId(cursor.getString(19));
                }
                doc.setProfilePhotoUrl(string13);
                if (!cursor.isNull(32)) {
                    doc.setExplicitType(ExplicitType.fromSchemaType(cursor.getInt(32)));
                }
            } else {
                Log.wtf("MainstageDocumentHelper", "Unexpected mainstage item", new Exception());
            }
            int i3 = cursor.getInt(15);
            doc.setHasLocal(cursor.getInt(18) != 0);
            doc.setMainstageReason(i3);
            doc.setCanDismiss(true);
            doc.setPosition(cursor.getPosition());
            doc.setDescription(cursor.getString(24));
            String string14 = cursor.getString(23);
            if (TextUtils.isEmpty(string14)) {
                string14 = getReasonString(context, doc);
            }
            doc.setReason1(string14);
            return doc;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public static String getReasonString(Context context, Document doc) {
        int mainstageReason = doc.getMainstageReason();
        if (mainstageReason != 1) {
            if (mainstageReason != 2) {
                if (mainstageReason != 3) {
                    if (mainstageReason != 4) {
                        if (mainstageReason != 7) {
                            if (mainstageReason != 8) {
                                if (mainstageReason == 100) {
                                    return context.getResources().getString(R.string.reason_recommended_suggested_mix);
                                }
                                return context.getResources().getString(R.string.unknown_reason);
                            }
                            return context.getResources().getString(R.string.reason_youtube);
                        }
                        int i = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[doc.getType().ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    return context.getResources().getString(R.string.reason_recommended_playlist);
                                }
                                return context.getResources().getString(R.string.unknown_reason);
                            }
                            return context.getResources().getString(R.string.reason_recommended_radio_station);
                        }
                        return context.getResources().getString(R.string.reason_recommended_album);
                    }
                    return context.getResources().getString(R.string.reason_new_release);
                }
                return context.getResources().getString(R.string.reason_recently_added);
            }
            return context.getResources().getString(R.string.reason_recently_purchased);
        }
        return context.getResources().getString(R.string.reason_recently_played);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.document.MainstageDocumentHelper$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.RADIO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }
}
