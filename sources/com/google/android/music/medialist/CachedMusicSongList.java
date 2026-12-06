package com.google.android.music.medialist;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.R;
import com.google.android.music.mix.MixDescriptor;

/* loaded from: classes2.dex */
public class CachedMusicSongList extends AutoPlaylistSongList {
    public static final Parcelable.Creator<CachedMusicSongList> CREATOR = newParcelableCreator(CachedMusicSongList.class);
    private static final String TAG = "CachedMusicSongList";

    public CachedMusicSongList(int sortOrder) {
        super(sortOrder, -5L, true);
    }

    public CachedMusicSongList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList
    protected int getTitleResourceId() {
        return R.string.cached_music_list_title;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getDescription(Context context) {
        return context.getResources().getString(R.string.cached_music_container_description);
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList
    protected int getListingNameResourceId() {
        return R.string.cached_music_list;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{Integer.toString(getSortOrder())};
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.SongList
    public boolean supportsOfflineCaching(Context context) {
        return false;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }
}
