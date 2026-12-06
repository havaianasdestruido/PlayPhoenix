package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class AllOnDeviceSongsList extends AllSongsList {
    public static final Parcelable.Creator<AllOnDeviceSongsList> CREATOR = newParcelableCreator(AllOnDeviceSongsList.class);

    public AllOnDeviceSongsList(int sortOrder) {
        super(sortOrder, false);
    }

    public AllOnDeviceSongsList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.AllSongsList, com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.AllSongsList, com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }

    @Override // com.google.android.music.medialist.AllSongsList, com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        Uri.Builder buildUpon = super.getContentUri(context).buildUpon();
        buildUpon.appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_AND_EXTERNAL_LOCAL_KEPT_AND_CACHED);
        return buildUpon.build();
    }

    @Override // com.google.android.music.medialist.AllSongsList, com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{Integer.toString(getSortOrder())};
    }
}
