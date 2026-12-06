package com.google.android.music.search.models;

import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.search.models.AutoValue_SuggestionEntry;

/* loaded from: classes2.dex */
public abstract class SuggestionEntry {
    private boolean hasDuplicate;

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract SuggestionEntry build();

        public abstract Builder setAlbumMetajamId(String albumMetajamId);

        public abstract Builder setCategory(int value);

        public abstract Builder setIsPlayable(boolean value);

        public abstract Builder setLocalId(long localId);

        public abstract Builder setMetajamId(String metajamId);

        public abstract Builder setSearchType(int searchType);

        public abstract Builder setStationSeedId(String stationSeedId);

        public abstract Builder setStationSeedType(int stationSeedType);

        public abstract Builder setSubtitle(String value);

        public abstract Builder setSuggestion(String value);

        public abstract Builder setSuggestionSource(SearchSuggestionSource value);

        public abstract Builder setThumbnailUrl(String value);

        public abstract Builder setTrackNumber(int trackNumber);

        public abstract Builder setWideArtUrl(String value);
    }

    public abstract String albumMetajamId();

    public abstract int category();

    public abstract boolean isPlayable();

    public abstract long localId();

    public abstract String metajamId();

    public abstract int searchType();

    public abstract String stationSeedId();

    public abstract int stationSeedType();

    public abstract String subtitle();

    public abstract String suggestion();

    public abstract SearchSuggestionSource suggestionSource();

    public abstract String thumbnailUrl();

    public abstract int trackNumber();

    public abstract String wideArtUrl();

    public final void setHasDuplicate(boolean hasDuplicate) {
        this.hasDuplicate = hasDuplicate;
    }

    public static Builder builder() {
        return new AutoValue_SuggestionEntry.Builder().setIsPlayable(false).setSearchType(0).setStationSeedType(0).setTrackNumber(0).setLocalId(-1L);
    }

    public Document.Type getDocumentType() {
        int searchType = searchType();
        if (searchType != 1) {
            if (searchType != 2) {
                if (searchType != 3) {
                    if (searchType != 6) {
                        if (searchType != 7) {
                            if (searchType == 9) {
                                return Document.Type.PODCAST_SERIES;
                            }
                            int searchType2 = searchType();
                            StringBuilder sb = new StringBuilder(36);
                            sb.append("Unsupported entity type: ");
                            sb.append(searchType2);
                            Log.e("SuggestionEntry", sb.toString());
                            return Document.Type.UNKNOWN;
                        }
                        return Document.Type.SITUATION;
                    }
                    return Document.Type.RADIO;
                }
                return Document.Type.ALBUM;
            }
            return Document.Type.ARTIST;
        }
        return Document.Type.TRACK;
    }
}
