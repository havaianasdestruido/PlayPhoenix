package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class AllAutoPlaylists extends PlaylistsList {
    public static final Parcelable.Creator<AllAutoPlaylists> CREATOR = newParcelableCreator(AllAutoPlaylists.class);

    public AllAutoPlaylists() {
    }

    public AllAutoPlaylists(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return MusicContent.AutoPlaylists.CONTENT_URI;
    }
}
