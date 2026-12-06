package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class RecentPlaylists extends PlaylistsList {
    public static final Parcelable.Creator<RecentPlaylists> CREATOR = newParcelableCreator(RecentPlaylists.class);
    private static final short LIMIT = -1;

    public RecentPlaylists() {
    }

    public RecentPlaylists(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return MusicContent.Playlists.getRecentPlaylistUri(-1, false);
    }
}
