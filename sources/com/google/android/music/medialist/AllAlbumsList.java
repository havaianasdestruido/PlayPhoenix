package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.provider.contracts.AlbumContract;

/* loaded from: classes2.dex */
public class AllAlbumsList extends AlbumList {
    public static final Parcelable.Creator<AllAlbumsList> CREATOR = newParcelableCreator(AllAlbumsList.class);

    public AllAlbumsList() {
        super(true);
    }

    public AllAlbumsList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return AlbumContract.getAllAlbumsUri();
    }
}
