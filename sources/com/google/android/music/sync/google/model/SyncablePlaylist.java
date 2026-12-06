package com.google.android.music.sync.google.model;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.ImageRefJson;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.cloudclient.PlaylistWithShareStateJson;
import com.google.android.music.store.InvalidDataException;
import com.google.android.music.store.PlayList;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Strings;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SyncablePlaylist extends GenericJson implements MusicQueueableSyncEntity {
    public static final String MAGIC = "MAGIC";
    public static final String SHARED = "SHARED";
    public static final String SOUND_SEARCH = "AUTO";
    public static final String USER = "USER_GENERATED";
    @Key("albumArtRef")
    public List<ImageRefJson> mArtUrls;
    @Key("clientId")
    public String mClientId;
    @Key("description")
    public String mDescription;
    @Key("deleted")
    public boolean mIsDeleted;
    @Key("name")
    public String mName;
    @Key("ownerName")
    public String mOwnerName;
    @Key("ownerProfilePhotoUrl")
    public String mOwnerProfilePhotoUrl;
    private PlayList mPlayList;
    @Key("id")
    public String mRemoteId;
    @Key("shareToken")
    public String mShareToken;
    @Key("creationTimestamp")
    public long mCreationTimestamp = -1;
    @Key("lastModifiedTimestamp")
    public long mLastModifiedTimestamp = -1;
    @Key("type")
    public String mType = USER;
    public long mLocalId = -1;

    public void wipeAllFields() {
        this.mRemoteId = null;
        this.mCreationTimestamp = -1L;
        this.mLastModifiedTimestamp = -1L;
        this.mIsDeleted = false;
        this.mName = null;
        this.mPlayList = null;
        this.mLocalId = -1L;
        this.mClientId = null;
        this.mType = USER;
        this.mShareToken = null;
        this.mOwnerName = null;
        this.mDescription = null;
        this.mArtUrls = null;
        this.mOwnerProfilePhotoUrl = null;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public byte[] serializeAsJson() throws InvalidDataException {
        try {
            return LegacyJsonUtils.toJsonByteArray(this);
        } catch (IOException e) {
            String syncablePlaylist = toString();
            StringBuilder sb = new StringBuilder(String.valueOf(syncablePlaylist).length() + 42);
            sb.append("Unable to serialize a playlist as JSON: ");
            sb.append(syncablePlaylist);
            sb.append(": ");
            Log.e("MusicSyncAdapter", sb.toString(), e);
            throw new InvalidDataException("Unable to serialize playlist for upstream sync.", e);
        }
    }

    public static SyncablePlaylist parseFromJsonInputStream(InputStream in) throws IOException {
        return (SyncablePlaylist) LegacyJsonUtils.parseFromJsonInputStream(SyncablePlaylist.class, in);
    }

    public PlayList formatAsPlayList(PlayList playlist) {
        if (playlist == null) {
            playlist = new PlayList();
        }
        playlist.setSourceId(this.mRemoteId);
        playlist.setName(this.mName);
        playlist.setSourceVersion(Long.toString(this.mLastModifiedTimestamp));
        if (MAGIC.equals(this.mType)) {
            playlist.setType(1);
        } else if (SHARED.equals(this.mType)) {
            playlist.setType(71);
        } else if (SOUND_SEARCH.equals(this.mType)) {
            playlist.setType(80);
        } else {
            playlist.setType(0);
        }
        playlist.setShareToken(this.mShareToken);
        playlist.setOwnerName(this.mOwnerName);
        playlist.setDescription(this.mDescription);
        List<ImageRefJson> list = this.mArtUrls;
        if (list != null && !list.isEmpty()) {
            int size = this.mArtUrls.size();
            String[] strArr = new String[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = this.mArtUrls.get(i).mUrl;
            }
            playlist.setArtworkLocation(MusicUtils.encodeStringArray(strArr));
        }
        playlist.setOwnerProfilePhotoUrl(this.mOwnerProfilePhotoUrl);
        return playlist;
    }

    public PlayList getEncapsulatedPlayList() {
        return this.mPlayList;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamInsert() {
        if (Strings.isNullOrEmpty(this.mName)) {
            throw new InvalidDataException("Invalid playlist for upstream insert.");
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamUpdate() {
        if (Strings.isNullOrEmpty(this.mName) || Strings.isNullOrEmpty(this.mRemoteId)) {
            throw new InvalidDataException("Invalid playlist for upstream update.");
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamDelete() {
        if (Strings.isNullOrEmpty(this.mRemoteId)) {
            throw new InvalidDataException("Invalid playlist for upstream delete.");
        }
    }

    public static PlaylistWithShareStateJson parseAndSetShareState(PlayList playList, int shareState) {
        PlaylistWithShareStateJson playlistWithShareStateJson = new PlaylistWithShareStateJson();
        playlistWithShareStateJson.mShareState = PlaylistWithShareStateJson.localShareStateToRemote(shareState);
        populateSyncablePlaylist(playlistWithShareStateJson, playList);
        return playlistWithShareStateJson;
    }

    public static SyncablePlaylist parse(PlayList playList) {
        SyncablePlaylist syncablePlaylist = new SyncablePlaylist();
        populateSyncablePlaylist(syncablePlaylist, playList);
        return syncablePlaylist;
    }

    private static SyncablePlaylist populateSyncablePlaylist(SyncablePlaylist syncable, PlayList playList) {
        syncable.mPlayList = playList;
        syncable.mRemoteId = playList.getSourceId();
        syncable.mLocalId = playList.getId();
        if (playList.getName() != null) {
            syncable.mName = playList.getName();
        }
        if (playList.getType() == 1) {
            syncable.mType = MAGIC;
        } else if (playList.getType() == 71) {
            syncable.mType = SHARED;
        } else if (playList.getType() == 80) {
            syncable.mType = SOUND_SEARCH;
        } else {
            syncable.mType = USER;
        }
        try {
            syncable.mLastModifiedTimestamp = Long.parseLong(playList.getSourceVersion());
        } catch (NumberFormatException e) {
            syncable.mLastModifiedTimestamp = 0L;
        }
        syncable.mShareToken = playList.getShareToken();
        syncable.mOwnerName = playList.getOwnerName();
        syncable.mDescription = playList.getDescription();
        String artworkLocation = playList.getArtworkLocation();
        if (!TextUtils.isEmpty(artworkLocation)) {
            String[] decodeStringArray = MusicUtils.decodeStringArray(artworkLocation);
            ImageRefJson[] imageRefJsonArr = new ImageRefJson[decodeStringArray.length];
            for (int i = 0; i < decodeStringArray.length; i++) {
                ImageRefJson imageRefJson = new ImageRefJson();
                imageRefJson.mUrl = decodeStringArray[i];
                imageRefJsonArr[i] = imageRefJson;
            }
            syncable.mArtUrls = Arrays.asList(imageRefJsonArr);
        }
        syncable.mOwnerProfilePhotoUrl = playList.getOwnerProfilePhotoUrl();
        return syncable;
    }

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        return "; localid:" + this.mLocalId + "; remoteid:" + this.mRemoteId + "; ctime:" + this.mCreationTimestamp + "; mtime:" + this.mLastModifiedTimestamp + "; isDeleted: " + this.mIsDeleted + "; name: " + this.mName + "; clientId: " + this.mClientId + "; type: " + this.mType + "; shareToken: " + this.mShareToken + "; ownerName: " + this.mOwnerName + "; description: " + this.mDescription + "; artUrls: " + this.mArtUrls + "; ownerProfilePhotoUrl: " + this.mOwnerProfilePhotoUrl;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getUrl(Context context, String id) {
        return MusicUrl.forPlaylist(context, id);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrl(Context context) {
        return MusicUrl.forPlaylistsFeed(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrlAsPost(Context context) {
        return MusicUrl.forPlaylistsFeedAsPost(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getBatchMutationUrl(Context context) {
        return MusicUrl.forPlaylistsBatchMutation(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public long getLocalId() {
        return this.mLocalId;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public String getRemoteId() {
        return this.mRemoteId;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void setRemoteId(String remoteId) {
        this.mRemoteId = remoteId;
    }

    public long getLastModifiedTimestamp() {
        return this.mLastModifiedTimestamp;
    }

    public void setLastModifiedTimestamp(long time) {
        this.mLastModifiedTimestamp = time;
    }

    public long getCreationTimestamp() {
        return this.mCreationTimestamp;
    }

    public void setCreationTimestamp(long time) {
        this.mCreationTimestamp = time;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isDeleted() {
        return this.mIsDeleted;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void setIsDeleted(boolean isDeleted) {
        this.mIsDeleted = isDeleted;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isInsert() {
        return !this.mIsDeleted && this.mRemoteId == null;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isUpdate() {
        return (this.mIsDeleted || this.mRemoteId == null) ? false : true;
    }
}
