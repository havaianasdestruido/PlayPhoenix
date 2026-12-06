package com.google.android.music.medialist;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.R;
import com.google.android.music.mix.MixDescriptor;

/* loaded from: classes2.dex */
public class AllSideloadedSongsList extends AutoPlaylistSongList {
    public static final Parcelable.Creator<AllSideloadedSongsList> CREATOR = newParcelableCreator(AllSideloadedSongsList.class);
    private static final String TAG = "AllSideloaded";

    public AllSideloadedSongsList(int sortOrder) {
        super(sortOrder, -7L);
    }

    public AllSideloadedSongsList(Parcel in) {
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

    @Override // com.google.android.music.medialist.AutoPlaylistSongList
    protected int getTitleResourceId() {
        return R.string.ij_offline_sideloaded_with_other;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList
    protected int getListingNameResourceId() {
        return R.string.ij_offline_sideloaded_with_other;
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
