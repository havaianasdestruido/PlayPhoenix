package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.provider.contracts.ArtistContract;

/* loaded from: classes2.dex */
public class AllArtistsList extends ArtistList {
    public static final Parcelable.Creator<AllArtistsList> CREATOR = newParcelableCreator(AllArtistsList.class);

    public AllArtistsList() {
        super(true);
    }

    public AllArtistsList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return ArtistContract.getAllArtistsUri();
    }
}
