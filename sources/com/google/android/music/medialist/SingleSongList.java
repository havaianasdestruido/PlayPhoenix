package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.document.Document;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.ParcelUtils;

/* loaded from: classes2.dex */
public class SingleSongList extends SongList {
    public static final Parcelable.Creator<SingleSongList> CREATOR = newParcelableCreator(SingleSongList.class);
    private long mAlbumId;
    private String mAlbumName;
    private String mArtUrl;
    private long mArtistId;
    private String mArtistName;
    private final long mAudioId;
    private final ContainerDescriptor mContainerDescriptor;
    private String mTrackMetajamId;
    private final String mTrackName;
    private boolean mVariablesResolved;

    public SingleSongList(ContainerDescriptor containerDescriptor, long songId, String trackName) {
        super(0, false, true);
        this.mVariablesResolved = false;
        this.mArtistId = -1L;
        this.mArtistName = null;
        this.mAlbumId = -1L;
        this.mAlbumName = null;
        this.mContainerDescriptor = containerDescriptor;
        this.mAudioId = songId;
        this.mTrackName = trackName;
        if (songId <= 0) {
            long j = this.mAudioId;
            StringBuilder sb = new StringBuilder(43);
            sb.append("Invalid local music id:");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public SingleSongList(Parcel in) {
        super(in);
        this.mVariablesResolved = false;
        this.mArtistId = -1L;
        this.mArtistName = null;
        this.mAlbumId = -1L;
        this.mAlbumName = null;
        this.mContainerDescriptor = (ContainerDescriptor) in.readParcelable(ContainerDescriptor.class.getClassLoader());
        this.mAudioId = in.readLong();
        this.mTrackName = in.readString();
        this.mArtistId = in.readLong();
        this.mArtistName = in.readString();
        this.mAlbumId = in.readLong();
        this.mAlbumName = in.readString();
        this.mTrackMetajamId = in.readString();
        this.mArtUrl = in.readString();
        this.mVariablesResolved = ParcelUtils.readBoolean(in);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeParcelable(this.mContainerDescriptor, 0);
        dest.writeLong(this.mAudioId);
        dest.writeString(this.mTrackName);
        dest.writeLong(this.mArtistId);
        dest.writeString(this.mArtistName);
        dest.writeLong(this.mAlbumId);
        dest.writeString(this.mAlbumName);
        dest.writeString(this.mTrackMetajamId);
        dest.writeString(this.mArtUrl);
        ParcelUtils.writeBoolean(dest, this.mVariablesResolved);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        long j = this.mAudioId;
        StringBuilder sb = new StringBuilder(20);
        sb.append(j);
        return new String[]{this.mContainerDescriptor.toString(), sb.toString(), this.mTrackName};
    }

    private synchronized void resolveNames(Context context) {
        if (this.mVariablesResolved) {
            return;
        }
        ColumnIndexableCursor query = MusicUtils.query(context, getContentUri(context), new String[]{"artist_id", "artist", "album_id", "album"}, null, null, null);
        if (query != null && query.moveToFirst()) {
            this.mArtistId = query.getLong(0);
            this.mArtistName = query.getString(1);
            this.mAlbumId = query.getLong(2);
            this.mAlbumName = query.getString(3);
        }
        IOUtils.safeClose(query);
        this.mVariablesResolved = true;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        return this.mTrackName;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        resolveNames(context);
        return this.mArtistName;
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return this.mContainerDescriptor;
    }

    @Override // com.google.android.music.medialist.MediaList
    public long getAlbumId(Context context) {
        resolveNames(context);
        return this.mAlbumId;
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return AudioContract.getAudioUri(this.mAudioId);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsAppendToPlaylist() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public int appendToPlaylist(Context context, long playlistId) {
        return MusicContent.Playlists.appendItemToPlayList(context.getContentResolver(), playlistId, this.mAudioId, getDupeAction());
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasMultipleEntries() {
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        String valueOf = String.valueOf(getClass().getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "Document creation is not supported for ".concat(valueOf) : new String("Document creation is not supported for "));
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

    public String getArtUrl(Context context) {
        if (this.mArtUrl == null) {
            try {
                ColumnIndexableCursor query = MusicUtils.query(context, getContentUri(context), new String[]{"AlbumArtLocation"}, null, null, null);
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

    public String getTrackMetajamId(Context context) {
        if (this.mTrackMetajamId == null) {
            try {
                ColumnIndexableCursor query = MusicUtils.query(context, getContentUri(context), new String[]{"Nid"}, null, null, null);
                if (query != null && query.moveToFirst() && !query.isNull(0)) {
                    this.mTrackMetajamId = query.getString(0);
                } else {
                    this.mTrackMetajamId = "";
                }
                IOUtils.safeClose(query);
            } catch (Throwable th) {
                IOUtils.safeClose(null);
                throw th;
            }
        }
        return this.mTrackMetajamId;
    }

    public long getId() {
        return this.mAudioId;
    }
}
