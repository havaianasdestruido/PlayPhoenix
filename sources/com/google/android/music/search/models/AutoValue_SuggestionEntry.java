package com.google.android.music.search.models;

import com.google.android.music.search.models.SuggestionEntry;

/* loaded from: classes2.dex */
final class AutoValue_SuggestionEntry extends SuggestionEntry {
    private final String albumMetajamId;
    private final int category;
    private final boolean isPlayable;
    private final long localId;
    private final String metajamId;
    private final int searchType;
    private final String stationSeedId;
    private final int stationSeedType;
    private final String subtitle;
    private final String suggestion;
    private final SearchSuggestionSource suggestionSource;
    private final String thumbnailUrl;
    private final int trackNumber;
    private final String wideArtUrl;

    private AutoValue_SuggestionEntry(String suggestion, SearchSuggestionSource suggestionSource, int category, String subtitle, String thumbnailUrl, boolean isPlayable, int searchType, String metajamId, long localId, String albumMetajamId, String stationSeedId, int stationSeedType, int trackNumber, String wideArtUrl) {
        this.suggestion = suggestion;
        this.suggestionSource = suggestionSource;
        this.category = category;
        this.subtitle = subtitle;
        this.thumbnailUrl = thumbnailUrl;
        this.isPlayable = isPlayable;
        this.searchType = searchType;
        this.metajamId = metajamId;
        this.localId = localId;
        this.albumMetajamId = albumMetajamId;
        this.stationSeedId = stationSeedId;
        this.stationSeedType = stationSeedType;
        this.trackNumber = trackNumber;
        this.wideArtUrl = wideArtUrl;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public String suggestion() {
        return this.suggestion;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public SearchSuggestionSource suggestionSource() {
        return this.suggestionSource;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public int category() {
        return this.category;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public String subtitle() {
        return this.subtitle;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public String thumbnailUrl() {
        return this.thumbnailUrl;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public boolean isPlayable() {
        return this.isPlayable;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public int searchType() {
        return this.searchType;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public String metajamId() {
        return this.metajamId;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public long localId() {
        return this.localId;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public String albumMetajamId() {
        return this.albumMetajamId;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public String stationSeedId() {
        return this.stationSeedId;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public int stationSeedType() {
        return this.stationSeedType;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public int trackNumber() {
        return this.trackNumber;
    }

    @Override // com.google.android.music.search.models.SuggestionEntry
    public String wideArtUrl() {
        return this.wideArtUrl;
    }

    public String toString() {
        String str = this.suggestion;
        String valueOf = String.valueOf(this.suggestionSource);
        int i = this.category;
        String str2 = this.subtitle;
        String str3 = this.thumbnailUrl;
        boolean z = this.isPlayable;
        int i2 = this.searchType;
        String str4 = this.metajamId;
        long j = this.localId;
        String str5 = this.albumMetajamId;
        String str6 = this.stationSeedId;
        int i3 = this.stationSeedType;
        int i4 = this.trackNumber;
        String str7 = this.wideArtUrl;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 279 + String.valueOf(valueOf).length() + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(str6).length() + String.valueOf(str7).length());
        sb.append("SuggestionEntry{suggestion=");
        sb.append(str);
        sb.append(", suggestionSource=");
        sb.append(valueOf);
        sb.append(", category=");
        sb.append(i);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", thumbnailUrl=");
        sb.append(str3);
        sb.append(", isPlayable=");
        sb.append(z);
        sb.append(", searchType=");
        sb.append(i2);
        sb.append(", metajamId=");
        sb.append(str4);
        sb.append(", localId=");
        sb.append(j);
        sb.append(", albumMetajamId=");
        sb.append(str5);
        sb.append(", stationSeedId=");
        sb.append(str6);
        sb.append(", stationSeedType=");
        sb.append(i3);
        sb.append(", trackNumber=");
        sb.append(i4);
        sb.append(", wideArtUrl=");
        sb.append(str7);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (o == this) {
            return true;
        }
        if (o instanceof SuggestionEntry) {
            SuggestionEntry suggestionEntry = (SuggestionEntry) o;
            if (this.suggestion.equals(suggestionEntry.suggestion()) && this.suggestionSource.equals(suggestionEntry.suggestionSource()) && this.category == suggestionEntry.category() && ((str = this.subtitle) != null ? str.equals(suggestionEntry.subtitle()) : suggestionEntry.subtitle() == null) && ((str2 = this.thumbnailUrl) != null ? str2.equals(suggestionEntry.thumbnailUrl()) : suggestionEntry.thumbnailUrl() == null) && this.isPlayable == suggestionEntry.isPlayable() && this.searchType == suggestionEntry.searchType() && ((str3 = this.metajamId) != null ? str3.equals(suggestionEntry.metajamId()) : suggestionEntry.metajamId() == null) && this.localId == suggestionEntry.localId() && ((str4 = this.albumMetajamId) != null ? str4.equals(suggestionEntry.albumMetajamId()) : suggestionEntry.albumMetajamId() == null) && ((str5 = this.stationSeedId) != null ? str5.equals(suggestionEntry.stationSeedId()) : suggestionEntry.stationSeedId() == null) && this.stationSeedType == suggestionEntry.stationSeedType() && this.trackNumber == suggestionEntry.trackNumber()) {
                String str6 = this.wideArtUrl;
                if (str6 == null) {
                    if (suggestionEntry.wideArtUrl() == null) {
                        return true;
                    }
                } else if (str6.equals(suggestionEntry.wideArtUrl())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((this.suggestion.hashCode() ^ 1000003) * 1000003) ^ this.suggestionSource.hashCode()) * 1000003) ^ this.category) * 1000003;
        String str = this.subtitle;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.thumbnailUrl;
        int hashCode3 = (((((hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003) ^ (this.isPlayable ? 1231 : 1237)) * 1000003) ^ this.searchType) * 1000003;
        String str3 = this.metajamId;
        int hashCode4 = str3 == null ? 0 : str3.hashCode();
        long j = this.localId;
        int i = (((hashCode3 ^ hashCode4) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        String str4 = this.albumMetajamId;
        int hashCode5 = (i ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.stationSeedId;
        int hashCode6 = (((((hashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003) ^ this.stationSeedType) * 1000003) ^ this.trackNumber) * 1000003;
        String str6 = this.wideArtUrl;
        return hashCode6 ^ (str6 != null ? str6.hashCode() : 0);
    }

    /* loaded from: classes2.dex */
    static final class Builder extends SuggestionEntry.Builder {
        private String albumMetajamId;
        private Integer category;
        private Boolean isPlayable;
        private Long localId;
        private String metajamId;
        private Integer searchType;
        private String stationSeedId;
        private Integer stationSeedType;
        private String subtitle;
        private String suggestion;
        private SearchSuggestionSource suggestionSource;
        private String thumbnailUrl;
        private Integer trackNumber;
        private String wideArtUrl;

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setSuggestion(String suggestion) {
            if (suggestion == null) {
                throw new NullPointerException("Null suggestion");
            }
            this.suggestion = suggestion;
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setSuggestionSource(SearchSuggestionSource suggestionSource) {
            if (suggestionSource == null) {
                throw new NullPointerException("Null suggestionSource");
            }
            this.suggestionSource = suggestionSource;
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setCategory(int category) {
            this.category = Integer.valueOf(category);
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setSubtitle(String subtitle) {
            this.subtitle = subtitle;
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setThumbnailUrl(String thumbnailUrl) {
            this.thumbnailUrl = thumbnailUrl;
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setIsPlayable(boolean isPlayable) {
            this.isPlayable = Boolean.valueOf(isPlayable);
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setSearchType(int searchType) {
            this.searchType = Integer.valueOf(searchType);
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setMetajamId(String metajamId) {
            this.metajamId = metajamId;
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setLocalId(long localId) {
            this.localId = Long.valueOf(localId);
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setAlbumMetajamId(String albumMetajamId) {
            this.albumMetajamId = albumMetajamId;
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setStationSeedId(String stationSeedId) {
            this.stationSeedId = stationSeedId;
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setStationSeedType(int stationSeedType) {
            this.stationSeedType = Integer.valueOf(stationSeedType);
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setTrackNumber(int trackNumber) {
            this.trackNumber = Integer.valueOf(trackNumber);
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry.Builder setWideArtUrl(String wideArtUrl) {
            this.wideArtUrl = wideArtUrl;
            return this;
        }

        @Override // com.google.android.music.search.models.SuggestionEntry.Builder
        public SuggestionEntry build() {
            String concat = this.suggestion == null ? String.valueOf("").concat(" suggestion") : "";
            if (this.suggestionSource == null) {
                concat = String.valueOf(concat).concat(" suggestionSource");
            }
            if (this.category == null) {
                concat = String.valueOf(concat).concat(" category");
            }
            if (this.isPlayable == null) {
                concat = String.valueOf(concat).concat(" isPlayable");
            }
            if (this.searchType == null) {
                concat = String.valueOf(concat).concat(" searchType");
            }
            if (this.localId == null) {
                concat = String.valueOf(concat).concat(" localId");
            }
            if (this.stationSeedType == null) {
                concat = String.valueOf(concat).concat(" stationSeedType");
            }
            if (this.trackNumber == null) {
                concat = String.valueOf(concat).concat(" trackNumber");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_SuggestionEntry(this.suggestion, this.suggestionSource, this.category.intValue(), this.subtitle, this.thumbnailUrl, this.isPlayable.booleanValue(), this.searchType.intValue(), this.metajamId, this.localId.longValue(), this.albumMetajamId, this.stationSeedId, this.stationSeedType.intValue(), this.trackNumber.intValue(), this.wideArtUrl);
        }
    }
}
