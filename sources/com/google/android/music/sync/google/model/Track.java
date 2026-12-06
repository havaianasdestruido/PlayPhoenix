package com.google.android.music.sync.google.model;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.store.InvalidDataException;
import com.google.android.music.store.MusicFile;
import com.google.android.music.sync.api.MusicUrl;
import com.google.common.base.Strings;
import java.io.IOException;

/* loaded from: classes2.dex */
public class Track extends TrackJson implements MusicQueueableSyncEntity {
    private MusicFile mMusicFile;

    public MusicFile formatAsMusicFile(MusicFile file) {
        char c;
        int i;
        int i2;
        if (file == null) {
            file = new MusicFile();
        }
        String effectiveRemoteId = getEffectiveRemoteId();
        if (effectiveRemoteId != null) {
            file.setSourceId(effectiveRemoteId);
        } else {
            Log.e("MusicSyncAdapter", "Exporting a track to a music file, but no canonical id defined.");
        }
        if (this.mTitle != null) {
            file.setTitle(this.mTitle);
        } else {
            this.mTitle = "";
        }
        if (this.mArtist != null) {
            file.setTrackArtist(this.mArtist);
        }
        if (this.mComposer != null) {
            file.setComposer(this.mComposer);
        }
        if (this.mAlbum != null) {
            file.setAlbumName(this.mAlbum);
        }
        if (this.mAlbumArtist != null) {
            file.setAlbumArtist(this.mAlbumArtist);
        }
        if (this.mYear != -1) {
            file.setYear(Integer.valueOf(this.mYear).shortValue());
        }
        if (this.mTrackNumber != -1) {
            file.setTrackPositionInAlbum(Integer.valueOf(this.mTrackNumber).shortValue());
        }
        if (this.mGenre != null) {
            file.setGenre(this.mGenre);
        }
        if (this.mDurationMillis != -1) {
            file.setDurationInMilliSec(this.mDurationMillis);
        }
        if (this.mCreationTimestamp != -1) {
            file.setAddedTime(this.mCreationTimestamp / 1000);
        }
        if (this.mLastModifiedTimestamp != -1) {
            file.setSourceVersion(Long.toString(this.mLastModifiedTimestamp));
        }
        if (this.mEstimatedSize != -1) {
            file.setSize(this.mEstimatedSize);
        }
        if (this.mTotalDiscCount != -1) {
            file.setDiscCount(Integer.valueOf(this.mTotalDiscCount).shortValue());
        }
        if (this.mDiscNumber != -1) {
            file.setDiscPosition(Integer.valueOf(this.mDiscNumber).shortValue());
        }
        if (this.mTrackOrigin != null && this.mTrackOrigin.size() > 0 && this.mTrackOrigin.get(0).mValue == 4) {
            c = 4;
        } else {
            c = 65535;
        }
        if (this.mTrackType != -1) {
            if (this.mTrackType == 6) {
                if (c == 4) {
                    i2 = 3;
                } else {
                    i2 = 2;
                }
                file.setTrackType(i2);
            } else if (this.mTrackType == 4) {
                if (c == 4) {
                    i = 3;
                } else {
                    i = 1;
                }
                file.setTrackType(i);
            } else if (this.mTrackType == 7) {
                file.setTrackType(4);
            } else if (this.mTrackType == 8) {
                file.setTrackType(5);
            }
        } else if (getDomain() == ContentIdentifier.Domain.NAUTILUS) {
            file.setTrackType(4);
        }
        int ratingAsInt = getRatingAsInt();
        if (ratingAsInt != -1) {
            file.setRating(ratingAsInt);
        }
        if (this.mAlbumArtRef != null && !this.mAlbumArtRef.isEmpty()) {
            file.setAlbumArtLocation(this.mAlbumArtRef.get(0).mUrl);
        }
        if (this.mArtistArtRef != null && !this.mArtistArtRef.isEmpty()) {
            file.setArtistArtLocation(this.mArtistArtRef.get(0).mUrl);
        }
        if (this.mStoreId != null) {
            file.setStoreSongId(this.mStoreId);
        }
        if (this.mAlbumId != null) {
            file.setAlbumMetajamId(this.mAlbumId);
        }
        file.setFileType(5);
        file.setDomain(getDomain());
        file.setClientId(this.mClientId);
        if (hasLockerId()) {
            file.setSourceType(2);
        } else {
            file.setSourceType(3);
        }
        if (hasPodcastEpisodeId()) {
            file.setTrackMetajamId(this.mPodcastEpisodeId);
        } else {
            file.setTrackMetajamId(getNormalizedNautilusId());
        }
        if (this.mArtistId != null && !this.mArtistId.isEmpty()) {
            file.setArtistMetajamId(this.mArtistId.get(0));
        }
        if (this.mLastRatingChangeTimestamp != 0) {
            file.setRatingTimestampMicrosec(this.mLastRatingChangeTimestamp);
        }
        if (this.mPrimaryVideo != null && !TextUtils.isEmpty(this.mPrimaryVideo.mId)) {
            file.setVid(this.mPrimaryVideo.mId);
            if (this.mPrimaryVideo.mThumbnails != null && !this.mPrimaryVideo.mThumbnails.isEmpty() && !TextUtils.isEmpty(this.mPrimaryVideo.mThumbnails.get(0).mUrl)) {
                file.setVThumbnailUrl(this.mPrimaryVideo.mThumbnails.get(0).mUrl);
            }
        }
        file.setTrackExplicitType(ExplicitType.fromCloudType(this.mTrackExplicitType));
        return file;
    }

    public static Track createTrackFromTrackJson(TrackJson trackJson) {
        Track track = new Track();
        track.mAlbum = trackJson.mAlbum;
        track.mAlbumArtist = trackJson.mAlbumArtist;
        track.mAlbumArtRef = trackJson.mAlbumArtRef;
        track.mAlbumId = trackJson.mAlbumId;
        track.mArtist = trackJson.mArtist;
        track.mArtistArtRef = trackJson.mArtistArtRef;
        track.mArtistId = trackJson.mArtistId;
        track.mBeatsPerMinute = trackJson.mBeatsPerMinute;
        track.mClientId = trackJson.mClientId;
        track.mComment = trackJson.mComment;
        track.mComposer = trackJson.mComposer;
        track.mCreationTimestamp = trackJson.mCreationTimestamp;
        track.mDiscNumber = trackJson.mDiscNumber;
        track.mDurationMillis = trackJson.mDurationMillis;
        track.mEstimatedSize = trackJson.mEstimatedSize;
        track.mGenre = trackJson.mGenre;
        track.mIsDeleted = trackJson.mIsDeleted;
        track.mLastModifiedTimestamp = trackJson.mLastModifiedTimestamp;
        track.mLastRatingChangeTimestamp = trackJson.mLastRatingChangeTimestamp;
        track.mNautilusId = trackJson.mNautilusId;
        track.mPlayCount = trackJson.mPlayCount;
        track.mPrimaryVideo = trackJson.mPrimaryVideo;
        track.mRating = trackJson.mRating;
        track.mRemoteId = trackJson.mRemoteId;
        track.mStoreId = trackJson.mStoreId;
        track.mTitle = trackJson.mTitle;
        track.mTotalDiscCount = trackJson.mTotalDiscCount;
        track.mTrackAvailableForPurchase = trackJson.mTrackAvailableForPurchase;
        track.mTrackAvailableForSubscription = trackJson.mTrackAvailableForSubscription;
        track.mTrackNumber = trackJson.mTrackNumber;
        track.mTrackOrigin = trackJson.mTrackOrigin;
        track.mTrackType = trackJson.mTrackType;
        track.mYear = trackJson.mYear;
        track.mTrackExplicitType = trackJson.mTrackExplicitType;
        return track;
    }

    public static Track parse(MusicFile file) {
        Track track = new Track();
        track.mMusicFile = file;
        if (file.getSourceType() == 2) {
            track.mRemoteId = file.getSourceId();
        } else if (file.getSourceType() == 3) {
            track.mNautilusId = file.getSourceId();
        }
        try {
            String sourceVersion = file.getSourceVersion();
            if (sourceVersion == null) {
                track.mLastModifiedTimestamp = 0L;
            } else {
                track.mLastModifiedTimestamp = Long.parseLong(sourceVersion);
            }
        } catch (NumberFormatException e) {
            Log.w("MusicSyncAdapter", String.format("Non-numeric version for music file with remoteId=%s.  Replacing with 0.", track.mRemoteId), e);
            track.mLastModifiedTimestamp = 0L;
        }
        track.mTitle = file.getTitle();
        track.mArtist = file.getTrackArtist();
        track.mComposer = file.getComposer();
        track.mAlbum = file.getAlbumName();
        track.mAlbumArtist = file.getAlbumArtist();
        track.mYear = file.getYear();
        track.mTrackNumber = file.getTrackPositionInAlbum();
        track.mGenre = file.getGenre();
        track.mDurationMillis = file.getDurationInMilliSec();
        track.mEstimatedSize = file.getSize();
        track.mDiscNumber = file.getDiscPosition();
        track.mTotalDiscCount = file.getDiscCount();
        if (file.getTrackType() == 2 || file.getTrackType() == 3) {
            track.mTrackType = 6;
        } else if (file.getTrackType() == 1) {
            track.mTrackType = 4;
        } else if (file.getTrackType() == 4) {
            track.mTrackType = 7;
        } else if (file.getTrackType() == 5) {
            track.mTrackType = 8;
        } else {
            track.mTrackType = file.getTrackType();
        }
        track.mRating = Integer.toString(file.getRating());
        track.mStoreId = file.getStoreSongId();
        track.mAlbumId = file.getAlbumMetajamId();
        track.mClientId = file.getClientId();
        track.mLastRatingChangeTimestamp = file.getRatingTimestampMicrosec();
        track.mTrackExplicitType = file.getTrackExplicitType().getCloudType();
        return track;
    }

    public static Track filterForRatingsUpdate(Track track) {
        track.validateForUpstreamUpdate();
        Track track2 = new Track();
        if (track.hasLockerId()) {
            track2.mRemoteId = track.mRemoteId;
        } else {
            track2.mNautilusId = track.getNormalizedNautilusId();
        }
        track2.mRating = track.mRating;
        track2.mLastModifiedTimestamp = track.mLastModifiedTimestamp;
        track2.mTrackType = track.mTrackType;
        return track2;
    }

    public MusicFile getEncapsulatedMusicFile() {
        return this.mMusicFile;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamInsert() {
        if (hasLockerId() || !hasNautilusId()) {
            throw new UnsupportedOperationException("Only nautilus track can sync upstream.");
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamUpdate() {
        if ((Strings.isNullOrEmpty(this.mRemoteId) && !hasNautilusId()) || getRatingAsInt() < 0 || getRatingAsInt() > 5) {
            throw new InvalidDataException("Invalid track for upstream update.");
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamDelete() {
        throw new UnsupportedOperationException("Track deletes should be done through TrackTombstone.");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public byte[] serializeAsJson() throws InvalidDataException {
        try {
            return LegacyJsonUtils.toJsonByteArray(this);
        } catch (IOException e) {
            String track = toString();
            StringBuilder sb = new StringBuilder(String.valueOf(track).length() + 39);
            sb.append("Unable to serialize a track as JSON: ");
            sb.append(track);
            sb.append(": ");
            Log.e("MusicSyncAdapter", sb.toString(), e);
            throw new InvalidDataException("Unable to serialize track for upstream sync.", e);
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getUrl(Context context, String id) {
        return MusicUrl.forTrack(context, id);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrl(Context context) {
        return MusicUrl.forTracksFeed(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrlAsPost(Context context) {
        return MusicUrl.forTracksFeedAsPost(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getBatchMutationUrl(Context context) {
        return MusicUrl.forTracksBatchMutation(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public long getLocalId() {
        MusicFile musicFile = this.mMusicFile;
        if (musicFile == null) {
            return -1L;
        }
        return musicFile.getLocalId();
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public String getRemoteId() {
        return this.mRemoteId;
    }

    public int getTrackNumber() {
        return this.mTrackNumber;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void setRemoteId(String remoteId) {
        this.mRemoteId = remoteId;
    }

    public void setNautilusId(String nid) {
        this.mNautilusId = nid;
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

    public long getRatingTimestamp() {
        return this.mLastRatingChangeTimestamp;
    }

    public void setRatingTimestamp(long time) {
        this.mLastRatingChangeTimestamp = time;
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
        return !hasLockerId() && this.mTrackType == 8;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isUpdate() {
        return !this.mIsDeleted && (hasLockerId() || hasNautilusId());
    }
}
