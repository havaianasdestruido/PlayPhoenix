package com.google.android.music.search;

import com.google.android.music.medialist.AutoPlaylistSongList;
import com.google.android.music.navigation.OpenMetajamItemCallback;

/* loaded from: classes2.dex */
public interface VoiceQueryNavigation {
    void launchSearch(String query);

    void navigateAutoPlaylist(AutoPlaylistSongList autoPlaylist, int queryMode);

    void navigateMetajamId(String metajamId, OpenMetajamItemCallback callback);

    void navigateSearchResult(CursorSearchResult result, int queryMode);
}
