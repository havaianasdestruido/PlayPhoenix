package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.R;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.provider.contracts.AudioContract;

/* loaded from: classes2.dex */
public class AllSongsList extends AutoPlaylistSongList {
    public static final Parcelable.Creator<AllSongsList> CREATOR = newParcelableCreator(AllSongsList.class);
    private static final String TAG = "AllSongsList";

    public AllSongsList(int sortOrder) {
        super(sortOrder, -2L);
    }

    public AllSongsList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }

    public AllSongsList(int sortOrder, boolean shouldFilter) {
        super(sortOrder, -2L, false, shouldFilter);
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList
    protected int getTitleResourceId() {
        return R.string.all_songs_list_title;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList
    protected int getListingNameResourceId() {
        return R.string.all_songs_list;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return AudioContract.getAudioSorted(getSortParam());
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{Integer.toString(getSortOrder())};
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        return "";
    }
}
