package com.google.android.music.medialist;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.provider.contracts.GenreContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class GenreSongList extends SongList {
    public static final Parcelable.Creator<GenreSongList> CREATOR = newParcelableCreator(GenreSongList.class);
    private static final String TAG = "GenreSongList";
    long mId;
    String mName;

    public GenreSongList(long genreId, String name, int sortOrder) {
        super(sortOrder, true, false);
        if (genreId < 0) {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Invalid genre id: ");
            sb.append(genreId);
            throw new IllegalArgumentException(sb.toString());
        }
        this.mId = genreId;
        this.mName = name;
    }

    public GenreSongList(Parcel in) {
        super(in);
        this.mId = in.readLong();
        this.mName = in.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeLong(this.mId);
        dest.writeString(this.mName);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        long j = this.mId;
        StringBuilder sb = new StringBuilder(20);
        sb.append(j);
        return new String[]{sb.toString(), this.mName, Integer.toString(getSortOrder())};
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        return this.mName;
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return ContainerDescriptor.newAllSongsInGenreDescriptor(this.mId, getName(context));
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        return context.getResources().getString(R.string.songs_all);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return GenreContract.getGenreMembersUri(this.mId, getSortParam());
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsAppendToPlaylist() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public int appendToPlaylist(Context context, long playlistId) {
        return MusicContent.Playlists.appendGenreToPlayList(context.getContentResolver(), playlistId, this.mId, getDupeAction());
    }

    @Override // com.google.android.music.medialist.SongList
    public void refreshMetaData(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, GenreContract.getGenreUri(Long.valueOf(this.mId)), new String[]{"name"}, null, null, null);
        if (query != null) {
            query.moveToFirst();
            if (!query.isAfterLast()) {
                this.mName = query.getString(0);
            }
            query.close();
        }
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean containsRemoteItems(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, GenreContract.getGenreUri(Long.valueOf(this.mId)), new String[]{"hasRemote"}, null, null, null);
        try {
            if (query.moveToFirst()) {
                return query.getInt(0) == 1;
            }
            long j = this.mId;
            StringBuilder sb = new StringBuilder(38);
            sb.append("Unknown Genre id: ");
            sb.append(j);
            Log.e(TAG, sb.toString());
            return false;
        } finally {
            IOUtils.safeClose(query);
        }
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        return DocumentFactory.makeAllSongsGenreDocument(this.mId, this.mName);
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return null;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasMetaData() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public void registerMetaDataObserver(Context context, ContentObserver observer) {
        context.getContentResolver().registerContentObserver(GenreContract.getGenreUri(Long.valueOf(this.mId)), false, observer);
    }

    public long getGenreId() {
        return this.mId;
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean supportsArt() {
        return true;
    }
}
