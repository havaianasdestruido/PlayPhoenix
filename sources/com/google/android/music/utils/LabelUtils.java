package com.google.android.music.utils;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.music.R;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class LabelUtils {
    public static String getPlaylistSecondaryLabel(Context context, int playlistType) {
        if (playlistType == 0 || playlistType == 1) {
            return context.getString(R.string.user_playlist_label);
        }
        if (playlistType == 71) {
            return context.getString(R.string.followed_playlist_label);
        }
        if (playlistType == 70) {
            return context.getString(R.string.shared_playlist_label);
        }
        if (playlistType == 100) {
            return context.getString(R.string.auto_playlist_label);
        }
        if (playlistType == 50) {
            return null;
        }
        return context.getString(R.string.default_playlist_label);
    }

    public static String getPlaylistDescription(Context context, String ownerName, int type, MusicPreferences preferences) {
        if (!MusicContent.Playlists.isSharedPlaylist(type) || TextUtils.isEmpty(ownerName)) {
            String playlistSecondaryLabel = getPlaylistSecondaryLabel(context, type);
            if (!TextUtils.isEmpty(playlistSecondaryLabel)) {
                return playlistSecondaryLabel;
            }
            return getRadioDescription(context, preferences);
        }
        return context.getString(R.string.by_owner_playlist_label, ownerName);
    }

    public static String getRadioDescription(Context context, MusicPreferences preferences) {
        int i;
        if (preferences.displayRadioAsInstantMix()) {
            i = R.string.mainstage_instant_mix_description;
        } else {
            i = R.string.mainstage_radio_description;
        }
        return context.getString(i);
    }

    public static String getArtistName(final Context context, final String name) {
        return MusicUtils.isUnknown(name) ? context.getString(R.string.unknown_artist_name) : name;
    }

    public static String getAlbumName(final Context context, final String name) {
        return MusicUtils.isUnknown(name) ? context.getString(R.string.unknown_album_name) : name;
    }
}
