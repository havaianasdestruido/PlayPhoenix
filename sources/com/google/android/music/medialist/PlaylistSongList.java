package com.google.android.music.medialist;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.appdatasearch.DocumentId;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.LabelUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class PlaylistSongList extends SongList {
    public static final Parcelable.Creator<PlaylistSongList> CREATOR = newParcelableCreator(PlaylistSongList.class);
    private static final String TAG = "PlaylistSongList";
    private final String mArtUrl;
    private String mDescription;
    private final long mId;
    private String mName;
    private final String mOwnerName;
    private final String mOwnerProfilePhotoUrl;
    private final int mPlaylistType;
    private final String mShareToken;

    public PlaylistSongList(long playlistId, String name, int playlistType, String description, String ownerName, String shareToken, String artUrl, String ownerProfilePhotoUrl, boolean shouldFilter) {
        super(0, shouldFilter, true);
        this.mId = playlistId;
        this.mName = name;
        this.mPlaylistType = playlistType;
        this.mDescription = description;
        this.mOwnerName = ownerName;
        this.mShareToken = shareToken;
        this.mArtUrl = artUrl;
        this.mOwnerProfilePhotoUrl = ownerProfilePhotoUrl;
        if (playlistId <= 0) {
            StringBuilder sb = new StringBuilder(40);
            sb.append("Invalid playlist id:");
            sb.append(playlistId);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public PlaylistSongList(Parcel in) {
        super(in);
        this.mId = in.readLong();
        this.mName = in.readString();
        this.mDescription = in.readString();
        this.mPlaylistType = in.readInt();
        this.mOwnerName = in.readString();
        this.mShareToken = in.readString();
        this.mArtUrl = in.readString();
        this.mOwnerProfilePhotoUrl = in.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeLong(this.mId);
        dest.writeString(this.mName);
        dest.writeString(this.mDescription);
        dest.writeInt(this.mPlaylistType);
        dest.writeString(this.mOwnerName);
        dest.writeString(this.mShareToken);
        dest.writeString(this.mArtUrl);
        dest.writeString(this.mOwnerProfilePhotoUrl);
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean isEditable() {
        int i = this.mPlaylistType;
        return (i == 50 || i == 71 || i == 70 || i == 80) ? false : true;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        long j = this.mId;
        StringBuilder sb = new StringBuilder(20);
        sb.append(j);
        int i = this.mPlaylistType;
        StringBuilder sb2 = new StringBuilder(11);
        sb2.append(i);
        return new String[]{sb.toString(), this.mName, sb2.toString(), this.mDescription, this.mOwnerName, this.mShareToken, this.mArtUrl, this.mOwnerProfilePhotoUrl, Boolean.toString(this.mShouldFilter)};
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        if (this.mName == null) {
            refreshMetaData(context);
        }
        return this.mName;
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return ContainerDescriptor.newPlaylistDescriptor(this.mId, getName(context));
    }

    public int getPlaylistType() {
        return this.mPlaylistType;
    }

    public String getDescription() {
        return this.mDescription;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getDescription(Context context) {
        if (this.mDescription == null) {
            ColumnIndexableCursor query = MusicUtils.query(context, MusicContent.Playlists.getPlaylistUri(this.mId), new String[]{"playlist_description"}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst() && !query.isNull(0)) {
                        this.mDescription = query.getString(0);
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }
        return this.mDescription;
    }

    public String getOwnerName() {
        return this.mOwnerName;
    }

    public String getShareToken() {
        return this.mShareToken;
    }

    public String getArtUrl() {
        return this.mArtUrl;
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean supportsArt() {
        return true;
    }

    public String getOwnerProfilePhotoUrl() {
        return this.mOwnerProfilePhotoUrl;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        if (this.mPlaylistType == 71 && !TextUtils.isEmpty(this.mOwnerName)) {
            return this.mOwnerName;
        }
        return LabelUtils.getPlaylistSecondaryLabel(context, this.mPlaylistType);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return MusicContent.Playlists.Members.getPlaylistItemsUri(this.mId);
    }

    @Override // com.google.android.music.medialist.MediaList
    public DocumentId getSearchDocumentId(Context context) {
        return new DocumentId(context.getPackageName(), "playlists", getName(context));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.MediaList
    public MediaList.MediaCursor createMediaCursor(Context context, Cursor cursor) {
        return new PlaylistCursor(context, cursor, this.mId);
    }

    /* loaded from: classes2.dex */
    protected static class PlaylistCursor extends MediaList.MediaCursor {
        Cursor mCursor;
        long mId;
        ContentResolver mResolver;

        public PlaylistCursor(Context context, Cursor cursor, long id) {
            super(cursor);
            this.mId = id;
            this.mCursor = cursor;
            this.mResolver = context.getContentResolver();
        }

        @Override // com.google.android.music.medialist.MediaList.MediaCursor
        public void moveItem(int from, int to) {
            long j;
            if (from != to) {
                int columnIndexOrThrow = this.mCursor.getColumnIndexOrThrow("_id");
                if (!this.mCursor.moveToPosition(from)) {
                    int count = this.mCursor.getCount();
                    StringBuilder sb = new StringBuilder(82);
                    sb.append("Failed to move item. Invalid \"from\" position: ");
                    sb.append(from);
                    sb.append(". Cursor size:");
                    sb.append(count);
                    Log.e(PlaylistSongList.TAG, sb.toString());
                    return;
                }
                long j2 = this.mCursor.getLong(columnIndexOrThrow);
                if (to <= 0) {
                    j = 0;
                } else {
                    if (from > to) {
                        to--;
                    }
                    if (!this.mCursor.moveToPosition(to)) {
                        int count2 = this.mCursor.getCount();
                        StringBuilder sb2 = new StringBuilder(80);
                        sb2.append("Failed to move item. Invalid \"to\" position: ");
                        sb2.append(to);
                        sb2.append(". Cursor size:");
                        sb2.append(count2);
                        Log.e(PlaylistSongList.TAG, sb2.toString());
                        return;
                    }
                    j = this.mCursor.getLong(columnIndexOrThrow);
                }
                MusicContent.Playlists.movePlaylistItem(this.mResolver, this.mId, j2, j);
            }
        }
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsAppendToPlaylist() {
        int i = this.mPlaylistType;
        return i == 0 || i == 1 || i == 10 || i == 71;
    }

    @Override // com.google.android.music.medialist.SongList
    public int appendToPlaylist(Context context, long playlistId) {
        return MusicContent.Playlists.appendPlaylistToPlayList(context.getContentResolver(), playlistId, this.mId, getDupeAction());
    }

    @Override // com.google.android.music.medialist.SongList
    public void refreshMetaData(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, MusicContent.Playlists.getPlaylistUri(this.mId), new String[]{"playlist_name", "playlist_description"}, null, null, null);
        if (query != null) {
            query.moveToFirst();
            if (!query.isAfterLast()) {
                this.mName = query.isNull(0) ? "" : query.getString(0);
                this.mDescription = query.isNull(1) ? "" : query.getString(1);
            }
            query.close();
        }
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasMetaData() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public void registerMetaDataObserver(Context context, ContentObserver observer) {
        context.getContentResolver().registerContentObserver(MusicContent.Playlists.getPlaylistUri(this.mId), true, observer);
    }

    public long getId() {
        return this.mId;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsOfflineCaching(Context context) {
        int i = this.mPlaylistType;
        return i == 0 || i == 1 || i == 70 || i == 71 || i == 80 || i == 100;
    }

    private final boolean supportsShuffle() {
        int i = this.mPlaylistType;
        return i == 0 || i == 1 || i == 80 || i == 100;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean containsRemoteItems(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, MusicContent.Playlists.getPlaylistUri(this.mId), new String[]{"hasRemote"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return query.getInt(0) == 1;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        long j = this.mId;
        StringBuilder sb = new StringBuilder(41);
        sb.append("Unknown playlist id: ");
        sb.append(j);
        Log.e(TAG, sb.toString());
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public KeepOnManager.Item getKeepOnManagerItem(Context context) {
        return KeepOnManager.Item.newBuilder().setType(1).setId(this.mId).build();
    }

    @Override // com.google.android.music.medialist.SongList
    public int getSuggestedPositionSearchRadius() {
        return 1000;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasUniqueAudioId() {
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasStablePrimaryIds() {
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public String getAvatar() {
        if (getPlaylistType() == 71) {
            return getOwnerProfilePhotoUrl();
        }
        return null;
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        return DocumentFactory.makePlaylistDocument(this.mId, this.mName, this.mPlaylistType, this.mShareToken, this.mArtUrl);
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return new CanonicalIdConverter(context, tagNormalizer).generateNewCanonicalId(ContainerDescriptor.Type.PLAYLIST, getId(), String.valueOf(getPlaylistType()), null);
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
