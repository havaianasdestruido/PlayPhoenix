package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class SideloadedAlbumsList extends AlbumList {
    public static final Parcelable.Creator<SideloadedAlbumsList> CREATOR = newParcelableCreator(SideloadedAlbumsList.class);

    public SideloadedAlbumsList() {
        super(false);
    }

    public SideloadedAlbumsList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return AlbumContract.getAllAlbumsUri().buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_LOCAL).build();
    }
}
