package com.google.android.music.sync.google.model;

import android.content.Context;
import android.util.Log;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.store.InvalidDataException;
import com.google.android.music.store.PlayListDatabaseRepository;
import com.google.android.music.sync.api.MusicUrl;
import com.google.common.base.Strings;
import java.io.IOException;
import java.io.InputStream;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SyncablePlaylistEntry extends GenericJson implements MusicQueueableSyncEntity {
    public static final int LOCKER_SOURCE = 1;
    public static final int NAUTILUS_SOURCE = 2;
    @Key("absolutePosition")
    public String mAbsolutePosition;
    @Key("clientId")
    public String mClientId;
    @Key("followingEntryId")
    public String mFollowingEntryId;
    @Key("deleted")
    public boolean mIsDeleted;
    @Key("precedingEntryId")
    public String mPrecedingEntryId;
    @Key("id")
    public String mRemoteId;
    @Key("playlistId")
    public String mRemotePlaylistId;
    @Key("track")
    public Track mTrack;
    @Key("trackId")
    public String mTrackId;
    @Key("creationTimestamp")
    public long mCreationTimestamp = -1;
    @Key("lastModifiedTimestamp")
    public long mLastModifiedTimestamp = -1;
    @Key("source")
    public int mSource = -1;
    public long mLocalId = -1;
    public long mLocalMusicId = -1;
    public long mLocalPlaylistId = -1;
    public PlayListDatabaseRepository.Item mItem = null;

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public byte[] serializeAsJson() throws InvalidDataException {
        try {
            return LegacyJsonUtils.toJsonByteArray(this);
        } catch (IOException e) {
            String syncablePlaylistEntry = toString();
            StringBuilder sb = new StringBuilder(String.valueOf(syncablePlaylistEntry).length() + 48);
            sb.append("Unable to serialize a playlist entry as JSON: ");
            sb.append(syncablePlaylistEntry);
            sb.append(": ");
            Log.e("MusicSyncAdapter", sb.toString(), e);
            throw new InvalidDataException("Unable to serialize playlist entry for upstream sync.", e);
        }
    }

    public static SyncablePlaylistEntry parseFromJsonInputStream(InputStream in) throws IOException {
        return (SyncablePlaylistEntry) LegacyJsonUtils.parseFromJsonInputStream(SyncablePlaylistEntry.class, in);
    }

    public void wipeAllFields() {
        this.mRemoteId = null;
        this.mRemotePlaylistId = null;
        this.mAbsolutePosition = null;
        this.mTrackId = null;
        this.mCreationTimestamp = -1L;
        this.mLastModifiedTimestamp = -1L;
        this.mIsDeleted = false;
        this.mLocalPlaylistId = -1L;
        this.mItem = null;
        this.mLocalId = -1L;
        this.mLocalMusicId = -1L;
        this.mClientId = null;
        this.mSource = -1;
        this.mTrack = null;
    }

    public PlayListDatabaseRepository.Item formatAsPlayListItem(PlayListDatabaseRepository.Item item) {
        if (item == null) {
            item = new PlayListDatabaseRepository.Item();
        }
        item.setMusicId(this.mLocalMusicId);
        item.setSourceId(this.mRemoteId);
        String str = this.mAbsolutePosition;
        if (str == null) {
            String str2 = this.mRemoteId;
            String str3 = this.mRemotePlaylistId;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 47 + String.valueOf(str3).length());
            sb.append("Server provided no position for id ");
            sb.append(str2);
            sb.append(" in playlist");
            sb.append(str3);
            throw new InvalidDataException(sb.toString());
        }
        item.setServerPosition(str);
        item.setSourceVersion(Long.toString(this.mLastModifiedTimestamp));
        if (item.getClientId() != null) {
            this.mClientId = item.getClientId();
        }
        return item;
    }

    public PlayListDatabaseRepository.Item getEncapsulatedItem() {
        return this.mItem;
    }

    public static SyncablePlaylistEntry parse(PlayListDatabaseRepository.Item item) {
        return parse(null, -1, item);
    }

    public static SyncablePlaylistEntry parse(String sourceId, int clientSourceType, PlayListDatabaseRepository.Item item) {
        SyncablePlaylistEntry syncablePlaylistEntry = new SyncablePlaylistEntry();
        syncablePlaylistEntry.mItem = item;
        syncablePlaylistEntry.mTrackId = sourceId;
        syncablePlaylistEntry.mRemoteId = item.getSourceId();
        syncablePlaylistEntry.mLocalId = item.getId();
        syncablePlaylistEntry.mLocalMusicId = item.getMusicId();
        if (!Strings.isNullOrEmpty(item.getClientId())) {
            syncablePlaylistEntry.mClientId = item.getClientId();
        }
        try {
            syncablePlaylistEntry.mLastModifiedTimestamp = Long.parseLong(item.getSourceVersion());
        } catch (NumberFormatException e) {
            syncablePlaylistEntry.mLastModifiedTimestamp = 0L;
        }
        syncablePlaylistEntry.mLocalPlaylistId = item.getListId();
        syncablePlaylistEntry.setServerSourceFromClientSourceType(clientSourceType);
        return syncablePlaylistEntry;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamInsert() {
        if (Strings.isNullOrEmpty(this.mRemotePlaylistId) || Strings.isNullOrEmpty(this.mTrackId)) {
            throw new InvalidDataException("Invalid playlist entry for upstream insert.");
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamUpdate() {
        if (Strings.isNullOrEmpty(this.mRemotePlaylistId) || Strings.isNullOrEmpty(this.mTrackId) || Strings.isNullOrEmpty(this.mRemoteId)) {
            throw new InvalidDataException("Invalid playlist entry for upstream update.");
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamDelete() {
        if (Strings.isNullOrEmpty(this.mRemoteId)) {
            throw new InvalidDataException("Invalid playlist entry for upstream delete.");
        }
    }

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        return "; remoteid:" + this.mRemoteId + "; ctime:" + this.mCreationTimestamp + "; mtime:" + this.mLastModifiedTimestamp + "; isDeleted: " + this.mIsDeleted + "; remote entry id: " + this.mRemoteId + "; remote playlist id: " + this.mRemotePlaylistId + "; local playlist id: " + this.mLocalPlaylistId + "; absolute position: " + this.mAbsolutePosition + "; preceding id: " + this.mPrecedingEntryId + "; following id: " + this.mFollowingEntryId + "; remote track id: " + this.mTrackId + "; source id: " + this.mRemoteId + "; client id: " + this.mClientId + "; source: " + this.mSource + "; track: " + this.mTrack;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getUrl(Context context, String id) {
        return MusicUrl.forPlaylistEntry(context, id);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrl(Context context) {
        return MusicUrl.forPlaylistEntriesFeed(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrlAsPost(Context context) {
        return MusicUrl.forPlaylistEntriesFeedAsPost(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getBatchMutationUrl(Context context) {
        return MusicUrl.forPlaylistEntriesBatchMutation(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public long getLocalId() {
        return this.mLocalId;
    }

    public long getLocalMusicId() {
        return this.mLocalMusicId;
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
    public String getRemoteId() {
        return this.mRemoteId;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isDeleted() {
        return this.mIsDeleted;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void setIsDeleted(boolean isDeleted) {
        this.mIsDeleted = isDeleted;
    }

    public void setTrackId(String trackId) {
        this.mTrackId = trackId;
    }

    public void setServerSourceFromClientSourceType(int clientSourceType) {
        if (clientSourceType != -1) {
            this.mSource = convertClientSourceTypeToServerSource(clientSourceType);
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isInsert() {
        return !this.mIsDeleted && this.mRemoteId == null;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isUpdate() {
        return (this.mIsDeleted || this.mRemoteId == null) ? false : true;
    }

    public Track getTrack() {
        return this.mTrack;
    }

    public int getSource() {
        return this.mSource;
    }

    private static int convertClientSourceTypeToServerSource(int sourceType) {
        if (sourceType != 2) {
            if (sourceType == 3) {
                return 2;
            }
            StringBuilder sb = new StringBuilder(37);
            sb.append("Not a syncable sourceType=");
            sb.append(sourceType);
            throw new IllegalArgumentException(sb.toString());
        }
        return 1;
    }

    public static int convertServerSourceToClientSourceType(int source) {
        if (source != 1) {
            if (source == 2) {
                return 3;
            }
            StringBuilder sb = new StringBuilder(26);
            sb.append("Invalid source=");
            sb.append(source);
            throw new IllegalArgumentException(sb.toString());
        }
        return 2;
    }
}
