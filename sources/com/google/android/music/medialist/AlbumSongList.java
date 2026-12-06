package com.google.android.music.medialist;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.appdatasearch.DocumentId;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class AlbumSongList extends SongList {
    public static final Parcelable.Creator<AlbumSongList> CREATOR = newParcelableCreator(AlbumSongList.class);
    private static final String TAG = "AlbumSongList";
    private final long mAlbumId;
    private String mAlbumMetajamId;
    private String mAlbumName;
    private int mAlbumYear;
    private String mArtUrl;
    private long mArtistId;
    private String mArtistName;

    public AlbumSongList(long albumId, boolean shouldFilter) {
        this(albumId, -1L, null, null, shouldFilter);
    }

    public AlbumSongList(long albumId, String albumName, String artistName, boolean shouldFilter) {
        this(albumId, -1L, albumName, artistName, shouldFilter);
    }

    public AlbumSongList(long albumId, long artistId, String albumName, String artistName, boolean shouldFilter) {
        super(0, shouldFilter, false);
        if (albumId < 0) {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Invalid album id: ");
            sb.append(albumId);
            throw new IllegalArgumentException(sb.toString());
        }
        this.mAlbumId = albumId;
        this.mArtistId = artistId;
        this.mAlbumName = albumName;
        this.mArtistName = artistName;
    }

    public AlbumSongList(Parcel in) {
        super(in);
        this.mAlbumId = in.readLong();
        this.mAlbumName = in.readString();
        this.mArtistId = in.readLong();
        this.mArtistName = in.readString();
        this.mAlbumMetajamId = in.readString();
        this.mArtUrl = in.readString();
        this.mAlbumYear = in.readInt();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeLong(this.mAlbumId);
        dest.writeString(this.mAlbumName);
        dest.writeLong(this.mArtistId);
        dest.writeString(this.mArtistName);
        dest.writeString(this.mAlbumMetajamId);
        dest.writeString(this.mArtUrl);
        dest.writeInt(this.mAlbumYear);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return (this.mAlbumName == null || this.mArtistName == null) ? new String[]{Long.toString(this.mAlbumId), Boolean.toString(this.mShouldFilter)} : new String[]{Long.toString(this.mAlbumId), this.mAlbumName, this.mArtistName, Boolean.toString(this.mShouldFilter)};
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return AlbumContract.getAudioInAlbumUri(this.mAlbumId);
    }

    @Override // com.google.android.music.medialist.MediaList
    public DocumentId getSearchDocumentId(Context context) {
        return new DocumentId(context.getPackageName(), "albums", String.valueOf(getAlbumId(context)));
    }

    private void getNames(Context context) {
        if (TextUtils.isEmpty(this.mAlbumName) || TextUtils.isEmpty(this.mArtistName)) {
            ColumnIndexableCursor query = MusicUtils.query(context, AlbumContract.getAlbumsUri(this.mAlbumId), new String[]{"album_name", "album_artist", "album_artist_id", "album_year"}, null, null, null);
            if (query != null) {
                query.moveToFirst();
                if (!query.isAfterLast()) {
                    this.mAlbumName = query.getString(0);
                    this.mArtistName = query.getString(1);
                    this.mArtistId = query.getLong(2);
                    this.mAlbumYear = query.getInt(3);
                }
                query.close();
            }
            if (MusicUtils.isUnknown(this.mAlbumName)) {
                this.mAlbumName = context.getString(R.string.unknown_album_name);
            }
            if (MusicUtils.isUnknown(this.mArtistName)) {
                this.mArtistName = context.getString(R.string.unknown_artist_name);
            }
        }
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return ContainerDescriptor.newAlbumDescriptor(this.mAlbumId, getName(context));
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        getNames(context);
        return this.mAlbumName;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        getNames(context);
        return this.mArtistName;
    }

    @Override // com.google.android.music.medialist.MediaList
    public long getAlbumId(Context context) {
        return this.mAlbumId;
    }

    @Override // com.google.android.music.medialist.MediaList
    public long getArtistId(Context context) {
        getNames(context);
        return this.mArtistId;
    }

    public int getAlbumYear(Context context) {
        getNames(context);
        return this.mAlbumYear;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsOfflineCaching(Context context) {
        return true;
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean hasDifferentTrackArtists(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, AlbumContract.getAlbumsUri(this.mAlbumId), new String[]{"HasDifferentTrackArtists"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return query.getInt(0) == 1;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        long j = this.mAlbumId;
        StringBuilder sb = new StringBuilder(38);
        sb.append("Unknown album id: ");
        sb.append(j);
        Log.e(TAG, sb.toString());
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean containsRemoteItems(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, AlbumContract.getAlbumsUri(this.mAlbumId), new String[]{"hasRemote"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return query.getInt(0) == 1;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        long j = this.mAlbumId;
        StringBuilder sb = new StringBuilder(38);
        sb.append("Unknown album id: ");
        sb.append(j);
        Log.e(TAG, sb.toString());
        return false;
    }

    public boolean hasPersistentNautilus(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, AlbumContract.getAlbumsUri(this.mAlbumId), new String[]{"hasPersistNautilus"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return query.getInt(0) != 0;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        long j = this.mAlbumId;
        StringBuilder sb = new StringBuilder(38);
        sb.append("Unknown album id: ");
        sb.append(j);
        Log.e(TAG, sb.toString());
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsVideoCluster() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public KeepOnManager.Item getKeepOnManagerItem(Context context) {
        return KeepOnManager.Item.newBuilder().setType(0).setId(this.mAlbumId).build();
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsAppendToPlaylist() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public int appendToPlaylist(Context context, long playlistId) {
        return MusicContent.Playlists.appendAlbumToPlayList(context.getContentResolver(), playlistId, this.mAlbumId, getDupeAction());
    }

    @Override // com.google.android.music.medialist.SongList
    public void refreshMetaData(Context context) {
        this.mAlbumName = null;
        getNames(context);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasMetaData() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public void registerMetaDataObserver(Context context, ContentObserver observer) {
        context.getContentResolver().registerContentObserver(AlbumContract.getAlbumsUri(this.mAlbumId), false, observer);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean shouldShowTrackNumbers() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        MusicUtils.assertNotMainThread();
        getNames(context);
        return DocumentFactory.makeAlbumDocument(this.mAlbumId, this.mAlbumMetajamId, this.mAlbumName, this.mArtistName, null, this.mArtUrl, false);
    }

    public String getAlbumMetajamId(Context context) {
        if (this.mAlbumMetajamId == null) {
            try {
                ColumnIndexableCursor query = MusicUtils.query(context, AlbumContract.getAlbumsUri(this.mAlbumId), new String[]{"StoreAlbumId"}, null, null, null);
                if (query != null && query.moveToFirst() && !query.isNull(0)) {
                    this.mAlbumMetajamId = query.getString(0);
                } else {
                    this.mAlbumMetajamId = "";
                }
                IOUtils.safeClose(query);
            } catch (Throwable th) {
                IOUtils.safeClose(null);
                throw th;
            }
        }
        return this.mAlbumMetajamId;
    }

    public String getArtUrl(Context context) {
        if (this.mArtUrl == null) {
            try {
                ColumnIndexableCursor query = MusicUtils.query(context, AlbumContract.getAlbumsUri(this.mAlbumId), new String[]{"artworkUrl"}, null, null, null);
                if (query != null && query.moveToFirst() && !query.isNull(0)) {
                    this.mArtUrl = query.getString(0);
                } else {
                    this.mArtUrl = "";
                }
                IOUtils.safeClose(query);
            } catch (Throwable th) {
                IOUtils.safeClose(null);
                throw th;
            }
        }
        return this.mArtUrl;
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean supportsRemoveFromLibrary() {
        return true;
    }

    @Override // com.google.android.music.medialist.MediaList
    public void removeFromLibrary(Context context) {
        MusicContent.deletePersistentNautilusContentFromAlbum(context, this.mAlbumId);
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return new CanonicalIdConverter(context, tagNormalizer).generateNewCanonicalId(ContainerDescriptor.Type.ALBUM, getAlbumId(context), getAlbumMetajamId(context), null);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }
}
