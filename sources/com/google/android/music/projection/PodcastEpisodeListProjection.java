package com.google.android.music.projection;

import com.google.android.music.projection.Projection;

/* loaded from: classes2.dex */
public class PodcastEpisodeListProjection extends Projection<PodcastEpisodeListProjection.Fields> {

    /* loaded from: classes2.dex */
    public enum Fields implements Projection.MappedField {
        _ID("_id"),
        PODCAST_EPISODE_ID("episode_id"),
        PODCAST_EPISODE_TITLE("episode_title"),
        PODCAST_EPISODE_SERIES_TITLE("episode_series_title"),
        PODCAST_EPISODE_SERIES_ID("episode_series_id"),
        PODCAST_EPISODE_DESCRIPTION("episode_description"),
        PODCAST_EPISODE_PUBLICATION_TIMESTAMP("episode_publication_timestamp"),
        PODCAST_EPISODE_DURATION_MS("episode_duration_ms"),
        PODCAST_EPISODE_LAST_PLAYED_POSITION_MS("episode_last_played_position_ms"),
        PODCAST_EPISODE_EXPLICIT_TYPE("episode_explicit_type"),
        PODCAST_EPISODE_ART("episode_art"),
        PODCAST_EPISODE_HAS_LOCAL("hasLocal");
        
        private final String mMappedField;

        @Override // com.google.android.music.projection.Projection.MappedField
        public String getMappedField() {
            return this.mMappedField;
        }

        Fields(String mappedField) {
            this.mMappedField = mappedField;
        }
    }

    public PodcastEpisodeListProjection() {
        super(Fields.class);
    }
}
