package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.keepon.KeepOnException;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.PlayList;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.LabelUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class SharedWithMeSongList extends ExternalSongList {
    public static final Parcelable.Creator<SharedWithMeSongList> CREATOR = newParcelableCreator(SharedWithMeSongList.class);
    protected static final String TAG = "SharedWithMeSongList";
    private final String mArtUrl;
    private String mDescription;
    private final long mId;
    private long mLocalPlaylistId;
    private int mLocalPlaylistType;
    private final String mName;
    private final String mOwnerName;
    private final String mOwnerProfilePhotoUrl;
    private final String mShareToken;

    public SharedWithMeSongList(long id, String shareToken, String name, String description, String ownerName, String artLocation, String ownerProfilePhotoUrl) {
        super(ContentIdentifier.Domain.NAUTILUS, false);
        this.mId = id;
        this.mShareToken = shareToken;
        this.mName = name;
        this.mDescription = description;
        this.mOwnerName = ownerName;
        this.mArtUrl = artLocation;
        this.mOwnerProfilePhotoUrl = ownerProfilePhotoUrl;
        this.mLocalPlaylistId = -1L;
        this.mLocalPlaylistType = -1;
    }

    public SharedWithMeSongList(Parcel in) {
        super(in);
        this.mDescription = in.readString();
        this.mId = in.readLong();
        this.mShareToken = in.readString();
        this.mName = in.readString();
        this.mOwnerName = in.readString();
        this.mArtUrl = in.readString();
        this.mOwnerProfilePhotoUrl = in.readString();
        this.mLocalPlaylistId = in.readLong();
        this.mLocalPlaylistType = in.readInt();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeString(this.mDescription);
        dest.writeLong(this.mId);
        dest.writeString(this.mShareToken);
        dest.writeString(this.mName);
        dest.writeString(this.mOwnerName);
        dest.writeString(this.mArtUrl);
        dest.writeString(this.mOwnerProfilePhotoUrl);
        dest.writeLong(this.mLocalPlaylistId);
        dest.writeInt(this.mLocalPlaylistType);
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return MusicContent.SharedWithMePlaylist.Members.getUri(this.mShareToken);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        return this.mName;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getOwnerName() {
        return this.mOwnerName;
    }

    public String getShareToken() {
        return this.mShareToken;
    }

    public String getOwnerProfilePhotoUrl() {
        return this.mOwnerProfilePhotoUrl;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        if (!TextUtils.isEmpty(this.mOwnerName)) {
            return this.mOwnerName;
        }
        return LabelUtils.getPlaylistSecondaryLabel(context, 70);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean containsRemoteItems(Context context) {
        return true;
    }

    @Override // com.google.android.music.medialist.ExternalSongList
    public boolean isAddToStoreSupported() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsAppendToPlaylist() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public int appendToPlaylist(Context context, long playlistId) {
        long[] addToStore = addToStore(context, false);
        if (addToStore == null || addToStore.length <= 0) {
            return 0;
        }
        SelectedSongList selectedSongList = new SelectedSongList(ContainerDescriptor.newSharedWithMePlaylistDescriptor(this.mShareToken, "", null), addToStore);
        selectedSongList.setDupeAction(getDupeAction());
        return selectedSongList.appendToPlaylist(context, playlistId);
    }

    @Override // com.google.android.music.medialist.ExternalSongList
    public String getAlbumArtUrl(Context context) {
        return this.mArtUrl;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        long j = this.mId;
        StringBuilder sb = new StringBuilder(20);
        sb.append(j);
        return new String[]{sb.toString(), this.mShareToken, this.mName, this.mDescription, this.mOwnerName, this.mArtUrl, this.mOwnerProfilePhotoUrl};
    }

    public void followPlaylist(Context context) {
        MusicContent.Playlists.followSharedPlaylist(context.getContentResolver(), this.mName, this.mDescription, this.mOwnerName, this.mShareToken, this.mArtUrl);
        getPlaylistId(context);
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean supportsArt() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public String getAvatar() {
        return getOwnerProfilePhotoUrl();
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        return DocumentFactory.makeSharedWithMeDocument(this.mShareToken, this.mName);
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return ContainerDescriptor.newSharedWithMePlaylistDescriptor(getShareToken(), getName(context), getAlbumArtUrl(context));
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsOfflineCaching(Context context) {
        return true;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getDescription(Context context) {
        if (this.mDescription == null) {
            long j = this.mId;
            if (j > 0) {
                ColumnIndexableCursor query = MusicUtils.query(context, MusicContent.Playlists.getPlaylistUri(j), new String[]{"playlist_description"}, null, null, null);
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
        }
        return this.mDescription;
    }

    @Override // com.google.android.music.medialist.SongList
    public KeepOnManager.Item getKeepOnManagerItem(Context context) throws KeepOnException {
        MusicUtils.assertNotMainThread();
        long playlistId = getPlaylistId(context);
        if (playlistId == -1) {
            throw new KeepOnException("Unable to get local id for shared playlist");
        }
        return KeepOnManager.Item.newBuilder().setType(1).setId(playlistId).build();
    }

    public boolean canFollow(Context context) {
        return getPlaylistId(context) == -1;
    }

    public boolean canStopFollowing(Context context) {
        return getPlaylistId(context) != -1 && this.mLocalPlaylistType == 71;
    }

    public long getPlaylistId(Context context) {
        if (this.mLocalPlaylistId == -1) {
            findPlaylistIdAndType(context);
        }
        return this.mLocalPlaylistId;
    }

    private void findPlaylistIdAndType(Context context) {
        PlayList queryPlaylistByShareToken = MusicContent.Playlists.queryPlaylistByShareToken(context, this.mShareToken);
        if (queryPlaylistByShareToken != null) {
            this.mLocalPlaylistId = queryPlaylistByShareToken.getId();
            this.mLocalPlaylistType = queryPlaylistByShareToken.getType();
        }
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return new CanonicalIdConverter(context, tagNormalizer).generateNewCanonicalId(ContainerDescriptor.Type.SHARED_WITH_ME_PLAYLIST, getPlaylistId(context), getShareToken(), null);
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }
}
