package com.google.android.music.medialist;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.R;
import com.google.android.music.mix.MixDescriptor;

/* loaded from: classes2.dex */
public class RecentlyAddedSongList extends AutoPlaylistSongList {
    public static final Parcelable.Creator<RecentlyAddedSongList> CREATOR = newParcelableCreator(RecentlyAddedSongList.class);

    public RecentlyAddedSongList(int sortOrder) {
        super(sortOrder, -1L);
    }

    public RecentlyAddedSongList(Parcel in) {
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
        return R.string.recentlyadded_title;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList
    protected int getListingNameResourceId() {
        return R.string.recentlyadded;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{Integer.toString(getSortOrder())};
    }
}
