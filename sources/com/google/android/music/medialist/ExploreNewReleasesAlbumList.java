package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class ExploreNewReleasesAlbumList extends NautilusAlbumList {
    public static final Parcelable.Creator<ExploreNewReleasesAlbumList> CREATOR = newParcelableCreator(ExploreNewReleasesAlbumList.class);
    private final String mGenreId;

    public ExploreNewReleasesAlbumList(String genreId) {
        this.mGenreId = genreId;
    }

    public ExploreNewReleasesAlbumList(Parcel in) {
        super(in);
        this.mGenreId = in.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeString(this.mGenreId);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mGenreId};
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return MusicContent.Explore.getExploreNewReleasesUri(0L, this.mGenreId);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        return this.mGenreId;
    }

    @Override // com.google.android.music.medialist.NautilusMediaList
    public String getNautilusId() {
        return this.mGenreId;
    }
}
