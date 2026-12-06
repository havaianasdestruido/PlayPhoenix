package com.google.android.music.playback2;

import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.store.ContainerDescriptor;

/* loaded from: classes2.dex */
public class PlayQueueItem {
    private final String album;
    private final String albumArtLocation;
    private final String albumArtist;
    private final long albumId;
    private final String cloudQueueItemId;
    private final ContainerDescriptor containerDescriptor;
    private final long duration;
    private final String genre;
    private final ContentIdentifier id;
    private final boolean isTrackPrefetched;
    private final int position;
    private final long queueItemId;
    private final int rating;
    private final long size;
    private final int sourceAccount;
    private final String sourceId;
    private final int sourceType;
    private final String title;
    private final String trackArtist;
    private final String trackMetajamId;
    private final String wEntryId;

    public PlayQueueItem(int pos, ContentIdentifier contentIdentifier, String trackMetajamId, String wentryId, String title, String trackArtist, String album, String albumArtist, String albumArtLocation, String genre, long duration, boolean isTrackPrefetched, long queueItemId, int rating, String sourceId, int sourceAccount, int sourceType, long size, ContainerDescriptor container, String cloudQueueItemId, long albumId) {
        if (contentIdentifier != null) {
            this.position = pos;
            this.id = contentIdentifier;
            this.trackMetajamId = trackMetajamId;
            this.wEntryId = wentryId;
            this.title = title;
            this.trackArtist = trackArtist;
            this.album = album;
            this.albumArtist = albumArtist;
            this.albumArtLocation = albumArtLocation;
            this.genre = genre;
            this.duration = duration;
            this.isTrackPrefetched = isTrackPrefetched;
            this.queueItemId = queueItemId;
            this.rating = rating;
            this.sourceId = sourceId;
            this.sourceAccount = sourceAccount;
            this.sourceType = sourceType;
            this.size = size;
            this.containerDescriptor = container;
            this.cloudQueueItemId = cloudQueueItemId;
            this.albumId = albumId;
            return;
        }
        throw new IllegalArgumentException("Missing id");
    }

    public String toString() {
        return "[position=" + getPosition() + ", id=" + getId() + ", trackMetajamId=" + getTrackMetajamId() + ", wEntryId=" + getwEntryId() + ", title=" + getTitle() + ", trackArtist=" + getTrackArtist() + ", album=" + getAlbum() + ", albumArtist=" + getAlbumArtist() + ", albumArtLocation=" + getAlbumArtLocation() + ", isTrackPrefetched=" + isTrackPrefetched() + ", queueItemId=" + getQueueItemId() + ", rating=" + getRating() + ", genre=" + getGenre() + ", duration=" + getDuration() + ", sourceId=" + getSourceId() + ", sourceAccount=" + getSourceAccount() + ", sourceType=" + getSourceType() + ", size=" + getSize() + ", container=" + getContainerDescriptor() + ", cloudQueueItemId=" + getCloudQueueItemId() + "]";
    }

    public int getPosition() {
        return this.position;
    }

    public ContentIdentifier getId() {
        return this.id;
    }

    public String getTrackMetajamId() {
        return this.trackMetajamId;
    }

    public String getwEntryId() {
        return this.wEntryId;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTrackArtist() {
        return this.trackArtist;
    }

    public long getAlbumId() {
        return this.albumId;
    }

    public String getAlbum() {
        return this.album;
    }

    public String getAlbumArtist() {
        return this.albumArtist;
    }

    public String getAlbumArtLocation() {
        return this.albumArtLocation;
    }

    public String getGenre() {
        return this.genre;
    }

    public long getDuration() {
        return this.duration;
    }

    public boolean isTrackPrefetched() {
        return this.isTrackPrefetched;
    }

    public long getQueueItemId() {
        return this.queueItemId;
    }

    public int getRating() {
        return this.rating;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public int getSourceAccount() {
        return this.sourceAccount;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public final boolean isSourceTypeLocker() {
        return this.sourceType == 2;
    }

    public long getSize() {
        return this.size;
    }

    public ContainerDescriptor getContainerDescriptor() {
        return this.containerDescriptor;
    }

    public String getCloudQueueItemId() {
        return this.cloudQueueItemId;
    }

    public final boolean isSideLoadedTrack() {
        return this.sourceAccount == 0;
    }
}
