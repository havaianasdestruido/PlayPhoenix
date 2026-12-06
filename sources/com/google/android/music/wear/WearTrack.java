package com.google.android.music.wear;

import com.google.android.music.wear.util.AbstractImmutableObject;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class WearTrack extends AbstractImmutableObject {
    public final String albumArtistName;
    public final String albumName;
    public final String artistName;
    public final long artworkId;
    public final long durationMs;
    public final int fileType;
    public final long id;
    public final int rating;
    public final long ratingTimestampUs;
    public final long sizeBytes;
    public final String title;

    private WearTrack(Builder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.artistName = builder.artistName;
        this.albumName = builder.albumName;
        this.albumArtistName = builder.albumArtistName;
        this.fileType = builder.fileType;
        this.artworkId = builder.artworkId;
        this.sizeBytes = builder.sizeBytes;
        this.rating = builder.rating;
        this.ratingTimestampUs = builder.ratingTimestampUs;
        this.durationMs = builder.durationMs;
    }

    @Override // com.google.android.music.wear.util.AbstractImmutableObject
    protected void describe(AbstractImmutableObject.DescriptionReceiver receiver) {
        receiver.add("id", Long.valueOf(this.id)).add("title", this.title).add("artistName", this.artistName).add("albumName", this.albumName).add("albumArtistName", this.albumArtistName).add("fileType", Integer.valueOf(this.fileType)).add("artworkId", Long.valueOf(this.artworkId)).add("sizeBytes", Long.valueOf(this.sizeBytes)).add("rating", Integer.valueOf(this.rating)).add("ratingTimestampUs", Long.valueOf(this.ratingTimestampUs)).add("durationMs", Long.valueOf(this.durationMs));
    }

    public static Builder builder() {
        return new Builder();
    }

    /* loaded from: classes2.dex */
    public static final class Builder {
        public String albumArtistName;
        public String albumName;
        public String artistName;
        public long artworkId;
        public long durationMs;
        public int fileType;
        public long id;
        public int rating;
        public long ratingTimestampUs;
        public long sizeBytes;
        public String title;

        private Builder() {
            this.title = "";
            this.artistName = "";
            this.albumName = "";
            this.albumArtistName = "";
            this.fileType = 0;
            this.artworkId = -1L;
            this.rating = 0;
        }

        public Builder setId(long id) {
            Preconditions.checkArgument(this.id >= 0, "id must be non-negative");
            this.id = id;
            return this;
        }

        public Builder setTitle(String title) {
            this.title = (String) Preconditions.checkNotNull(title);
            return this;
        }

        public Builder setArtistName(String artistName) {
            this.artistName = (String) Preconditions.checkNotNull(artistName);
            return this;
        }

        public Builder setAlbumName(String albumName) {
            this.albumName = (String) Preconditions.checkNotNull(albumName);
            return this;
        }

        public Builder setAlbumArtistName(String albumArtistName) {
            this.albumArtistName = (String) Preconditions.checkNotNull(albumArtistName);
            return this;
        }

        public Builder setFileType(int fileType) {
            this.fileType = fileType;
            return this;
        }

        public Builder setArtworkId(long artworkId) {
            Preconditions.checkArgument(artworkId == -1 || artworkId >= 0);
            this.artworkId = artworkId;
            return this;
        }

        public Builder setSizeBytes(long sizeBytes) {
            Preconditions.checkArgument(sizeBytes >= 0);
            this.sizeBytes = sizeBytes;
            return this;
        }

        public Builder setDurationMs(long durationMs) {
            Preconditions.checkArgument(durationMs >= 0);
            this.durationMs = durationMs;
            return this;
        }

        public Builder setRating(int rating) {
            this.rating = rating;
            return this;
        }

        public Builder setRatingTimestampUs(long ratingTimestampUs) {
            this.ratingTimestampUs = ratingTimestampUs;
            return this;
        }

        public WearTrack build() {
            return new WearTrack(this);
        }
    }
}
