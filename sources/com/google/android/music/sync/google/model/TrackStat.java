package com.google.android.music.sync.google.model;

import android.content.Context;
import android.database.Cursor;
import android.util.Log;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.store.InvalidDataException;
import com.google.android.music.store.MusicFile;
import com.google.android.music.sync.api.MusicUrl;
import com.google.common.base.Strings;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class TrackStat extends GenericJson implements MusicQueueableSyncEntity {
    public static final int LOCKER_TYPE = 1;
    public static final int NAUTILUS_TYPE = 2;
    public static final int UNKNOWN_TYPE = 0;
    @Key("id")
    public String mRemoteId;
    @Key("incremental_plays")
    public int mIncrementalPlays = 0;
    @Key("last_play_time_millis")
    public long mLastPlayTimeMillis = 0;
    @Key("type")
    public int mType = 0;
    @Key("track_events")
    public List<TrackEvent> mTrackEvents = new ArrayList();
    private long mLocalId = 0;

    /* loaded from: classes.dex */
    public static class TrackEvent extends GenericJson {
        @Key("context_id")
        public String mContextId;
        @Key("context_type")
        public int mContextType;
        @Key("event_timestamp_micros")
        public long mEventTimestampMicros = 0;
        @Key("event_type")
        public int mEventType;

        public static TrackEvent parse(Cursor c) {
            TrackEvent trackEvent = new TrackEvent();
            trackEvent.mEventType = c.getInt(c.getColumnIndex("EventType"));
            trackEvent.mContextType = c.getInt(c.getColumnIndex("EventContextType"));
            int columnIndex = c.getColumnIndex("EventContextSourceId");
            if (!c.isNull(columnIndex)) {
                trackEvent.mContextId = c.getString(columnIndex);
            }
            trackEvent.mEventTimestampMicros = c.getLong(c.getColumnIndex("EventTimestampMillisec")) * 1000;
            return trackEvent;
        }
    }

    public int getIncrementalPlays() {
        return this.mIncrementalPlays;
    }

    public void wipeAllFields() {
        this.mRemoteId = null;
        this.mIncrementalPlays = 0;
        this.mLastPlayTimeMillis = 0L;
        this.mLocalId = 0L;
        this.mType = 0;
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
        throw new UnsupportedOperationException("mLastModifiedTimestamp is not defined for this type.");
    }

    public void setLastModifiedTimestamp(long time) {
        throw new UnsupportedOperationException("mLastModifiedTimestamp is not defined for this type.");
    }

    public long getCreationTimestamp() {
        throw new UnsupportedOperationException("mCreationTimestamp is not defined for this type.");
    }

    public void setCreationTimestamp(long time) {
        throw new UnsupportedOperationException("mCreationTimestamp is not defined for this type.");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isDeleted() {
        throw new UnsupportedOperationException("mIsDeleted is not defined for this type.");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void setIsDeleted(boolean isDeleted) {
        throw new UnsupportedOperationException("mIsDeleted is not defined for this type.");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public byte[] serializeAsJson() throws InvalidDataException {
        try {
            return LegacyJsonUtils.toJsonByteArray(this);
        } catch (IOException e) {
            String trackStat = toString();
            StringBuilder sb = new StringBuilder(String.valueOf(trackStat).length() + 43);
            sb.append("Unable to serialize a TrackStat as JSON: ");
            sb.append(trackStat);
            sb.append(": ");
            Log.e("MusicSyncAdapter", sb.toString(), e);
            throw new InvalidDataException("Unable to serialize track stat for upstream sync.", e);
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getUrl(Context context, String id) {
        throw new UnsupportedOperationException("Only BatchMutationUrl is supported on this type.");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrl(Context context) {
        throw new UnsupportedOperationException("Only BatchMutationUrl is supported on this type.");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrlAsPost(Context context) {
        throw new UnsupportedOperationException("Only BatchMutationUrl is supported on this type.");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getBatchMutationUrl(Context context) {
        return MusicUrl.forTrackStatsBatchReport(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamInsert() throws InvalidDataException {
        if (Strings.isNullOrEmpty(this.mRemoteId)) {
            throw new InvalidDataException("mRemoteId should not be null or empty.");
        }
        if (this.mIncrementalPlays == 0) {
            throw new InvalidDataException("mIncrementalPlays should be a positive int.");
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamUpdate() throws InvalidDataException {
        throw new UnsupportedOperationException("Upstream update is not defined for this type.");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamDelete() throws InvalidDataException {
        throw new UnsupportedOperationException("Upstream deletion is not defined for this type.");
    }

    public static TrackStat parse(MusicFile musicFile) {
        TrackStat trackStat = new TrackStat();
        trackStat.mRemoteId = musicFile.getSourceId();
        trackStat.mIncrementalPlays = musicFile.getPlayCount();
        trackStat.mLastPlayTimeMillis = musicFile.getLastPlayDate();
        trackStat.mLocalId = musicFile.getLocalId();
        trackStat.mType = convertSourceTypeToTrackStatType(musicFile.getSourceType());
        return trackStat;
    }

    public static TrackStat parse(Cursor cursor) {
        TrackStat trackStat = new TrackStat();
        trackStat.mLocalId = cursor.getLong(0);
        trackStat.mRemoteId = cursor.getString(2);
        trackStat.mIncrementalPlays = cursor.getInt(3);
        trackStat.mLastPlayTimeMillis = cursor.getLong(4);
        trackStat.mType = convertSourceTypeToTrackStatType(cursor.getInt(5));
        return trackStat;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isInsert() {
        return this.mRemoteId == null;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isUpdate() {
        return this.mRemoteId != null;
    }

    private static int convertSourceTypeToTrackStatType(int sourceType) {
        if (sourceType == 2) {
            return 1;
        }
        if (sourceType == 3) {
            return 2;
        }
        StringBuilder sb = new StringBuilder(31);
        sb.append("Invalid sourceType: ");
        sb.append(sourceType);
        throw new IllegalArgumentException(sb.toString());
    }
}
