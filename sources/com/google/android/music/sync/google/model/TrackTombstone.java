package com.google.android.music.sync.google.model;

import android.content.Context;
import android.util.Log;
import com.google.android.music.store.InvalidDataException;
import com.google.android.music.store.MusicFileTombstone;
import com.google.android.music.sync.api.MusicUrl;
import com.google.common.base.Strings;
import repackaged.com.google.api.client.json.GenericJson;

/* loaded from: classes2.dex */
public class TrackTombstone extends GenericJson implements MusicQueueableSyncEntity {
    private long mLocalId = -1;
    private String mRemoteId = null;
    private long mLastModifiedTimestamp = -1;

    public void wipeAllFields() {
        this.mLocalId = -1L;
        this.mRemoteId = null;
        this.mLastModifiedTimestamp = -1L;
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
        throw new UnsupportedOperationException("TrackTombstone: getCreationTimestamp not supported");
    }

    public void setCreationTimestamp(long time) {
        throw new UnsupportedOperationException("TrackTombstone: setCreationTimestamp not supported");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isDeleted() {
        return true;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isInsert() {
        return false;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isUpdate() {
        return false;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void setIsDeleted(boolean isDeleted) {
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getUrl(Context context, String id) {
        return MusicUrl.forTrack(context, id);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrl(Context context) {
        throw new UnsupportedOperationException("TrackTombstone: getFeedUrl not supported");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrlAsPost(Context context) {
        throw new UnsupportedOperationException("TrackTombstone: getFeedUrlAsPost not supported");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getBatchMutationUrl(Context context) {
        return MusicUrl.forTracksBatchMutation(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamInsert() throws InvalidDataException {
        throw new UnsupportedOperationException("TrackTombstone: validateForUpstreamInsert not supported");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamUpdate() throws InvalidDataException {
        throw new UnsupportedOperationException("TrackTombstone: validateForUpstreamInsert not supported");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamDelete() throws InvalidDataException {
        if (Strings.isNullOrEmpty(this.mRemoteId)) {
            throw new InvalidDataException("Invalid track for upstream delete.");
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public byte[] serializeAsJson() throws InvalidDataException {
        throw new UnsupportedOperationException("TrackTombstone: serializeAsJson not supported");
    }

    public static TrackTombstone parse(MusicFileTombstone tombstone) {
        TrackTombstone trackTombstone = new TrackTombstone();
        trackTombstone.mRemoteId = tombstone.getSourceId();
        trackTombstone.mLocalId = tombstone.getLocalId();
        try {
            trackTombstone.mLastModifiedTimestamp = Long.parseLong(tombstone.getSourceVersion());
        } catch (NumberFormatException e) {
            Log.w("MusicSyncAdapter", "Non-numeric version for music tombstone.  Replacing with 0.", e);
            trackTombstone.mLastModifiedTimestamp = 0L;
        }
        return trackTombstone;
    }
}
