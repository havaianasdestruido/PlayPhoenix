package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.provider.contracts.GenreContract;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class GenreAlbumList extends AlbumList {
    public static final Parcelable.Creator<GenreAlbumList> CREATOR = newParcelableCreator(GenreAlbumList.class);
    private long mGenreId;
    private String mGenreName;

    public GenreAlbumList(long genreId, boolean shouldFilter) {
        super(shouldFilter);
        if (genreId <= 0) {
            StringBuilder sb = new StringBuilder(40);
            sb.append("Invalid genreId id: ");
            sb.append(genreId);
            throw new IllegalArgumentException(sb.toString());
        }
        this.mGenreId = genreId;
    }

    public GenreAlbumList(Parcel in) {
        super(in);
        this.mGenreId = in.readLong();
        this.mGenreName = in.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeLong(this.mGenreId);
        dest.writeString(this.mGenreName);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        long j = this.mGenreId;
        StringBuilder sb = new StringBuilder(20);
        sb.append(j);
        return new String[]{sb.toString(), Boolean.toString(this.mShouldFilter)};
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return GenreContract.getAlbumsOfGenreUri(this.mGenreId);
    }

    private void getNames(Context context) {
        ColumnIndexableCursor query;
        if (this.mGenreName == null && (query = MusicUtils.query(context, GenreContract.getGenreUri(Long.valueOf(this.mGenreId)), new String[]{"name"}, null, null, null)) != null) {
            query.moveToFirst();
            if (!query.isAfterLast()) {
                this.mGenreName = query.getString(0);
            }
            query.close();
        }
    }

    public long getGenreId() {
        return this.mGenreId;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        getNames(context);
        return this.mGenreName;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        return null;
    }
}
