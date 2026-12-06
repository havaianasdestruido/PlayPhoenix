package com.google.android.music.search;

import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.search.CursorSearchResult;

/* loaded from: classes2.dex */
final class AutoValue_CursorSearchResult extends CursorSearchResult {
    private final Long albumId;
    private final String albumMetajamId;
    private final String artUrl;
    private final Long artistId;
    private final String artistMetajamId;
    private final String canonicalId;
    private final String genreArtUrl;
    private final String genreId;
    private final String genreName;
    private final Boolean handlingActivityClosing;
    private final MixDescriptor mixDescriptor;
    private final String normalizedRadioName;
    private final String normalizedTitle;
    private final String podcastSeriesId;
    private final String radioContentCategory;
    private final String radioSeedId;
    private final Integer radioSeedType;
    private final Integer resultType;
    private final String searchName;
    private final SongList songList;
    private final String trackMetajamId;
    private final Long trackSongId;

    private AutoValue_CursorSearchResult(Integer resultType, String searchName, SongList songList, String artUrl, String genreName, Long albumId, MixDescriptor mixDescriptor, String albumMetajamId, String artistMetajamId, Long artistId, Long trackSongId, String trackMetajamId, Boolean handlingActivityClosing, String podcastSeriesId, String genreId, String normalizedRadioName, String radioSeedId, Integer radioSeedType, String radioContentCategory, String genreArtUrl, String normalizedTitle, String canonicalId) {
        this.resultType = resultType;
        this.searchName = searchName;
        this.songList = songList;
        this.artUrl = artUrl;
        this.genreName = genreName;
        this.albumId = albumId;
        this.mixDescriptor = mixDescriptor;
        this.albumMetajamId = albumMetajamId;
        this.artistMetajamId = artistMetajamId;
        this.artistId = artistId;
        this.trackSongId = trackSongId;
        this.trackMetajamId = trackMetajamId;
        this.handlingActivityClosing = handlingActivityClosing;
        this.podcastSeriesId = podcastSeriesId;
        this.genreId = genreId;
        this.normalizedRadioName = normalizedRadioName;
        this.radioSeedId = radioSeedId;
        this.radioSeedType = radioSeedType;
        this.radioContentCategory = radioContentCategory;
        this.genreArtUrl = genreArtUrl;
        this.normalizedTitle = normalizedTitle;
        this.canonicalId = canonicalId;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public Integer resultType() {
        return this.resultType;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String searchName() {
        return this.searchName;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public SongList songList() {
        return this.songList;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String artUrl() {
        return this.artUrl;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String genreName() {
        return this.genreName;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public Long albumId() {
        return this.albumId;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public MixDescriptor mixDescriptor() {
        return this.mixDescriptor;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String albumMetajamId() {
        return this.albumMetajamId;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String artistMetajamId() {
        return this.artistMetajamId;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public Long artistId() {
        return this.artistId;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public Long trackSongId() {
        return this.trackSongId;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String trackMetajamId() {
        return this.trackMetajamId;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public Boolean handlingActivityClosing() {
        return this.handlingActivityClosing;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String podcastSeriesId() {
        return this.podcastSeriesId;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String genreId() {
        return this.genreId;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String normalizedRadioName() {
        return this.normalizedRadioName;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String radioSeedId() {
        return this.radioSeedId;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public Integer radioSeedType() {
        return this.radioSeedType;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String radioContentCategory() {
        return this.radioContentCategory;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String genreArtUrl() {
        return this.genreArtUrl;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String normalizedTitle() {
        return this.normalizedTitle;
    }

    @Override // com.google.android.music.search.CursorSearchResult
    public String canonicalId() {
        return this.canonicalId;
    }

    public String toString() {
        String valueOf = String.valueOf(this.resultType);
        String str = this.searchName;
        String valueOf2 = String.valueOf(this.songList);
        String str2 = this.artUrl;
        String str3 = this.genreName;
        String valueOf3 = String.valueOf(this.albumId);
        String valueOf4 = String.valueOf(this.mixDescriptor);
        String str4 = this.albumMetajamId;
        String str5 = this.artistMetajamId;
        String valueOf5 = String.valueOf(this.artistId);
        String valueOf6 = String.valueOf(this.trackSongId);
        String str6 = this.trackMetajamId;
        String valueOf7 = String.valueOf(this.handlingActivityClosing);
        String str7 = this.podcastSeriesId;
        String str8 = this.genreId;
        String str9 = this.normalizedRadioName;
        String str10 = this.radioSeedId;
        String valueOf8 = String.valueOf(this.radioSeedType);
        String str11 = this.radioContentCategory;
        String str12 = this.genreArtUrl;
        String str13 = this.normalizedTitle;
        String str14 = this.canonicalId;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 354 + String.valueOf(str).length() + String.valueOf(valueOf2).length() + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(valueOf5).length() + String.valueOf(valueOf6).length() + String.valueOf(str6).length() + String.valueOf(valueOf7).length() + String.valueOf(str7).length() + String.valueOf(str8).length() + String.valueOf(str9).length() + String.valueOf(str10).length() + String.valueOf(valueOf8).length() + String.valueOf(str11).length() + String.valueOf(str12).length() + String.valueOf(str13).length() + String.valueOf(str14).length());
        sb.append("CursorSearchResult{resultType=");
        sb.append(valueOf);
        sb.append(", searchName=");
        sb.append(str);
        sb.append(", songList=");
        sb.append(valueOf2);
        sb.append(", artUrl=");
        sb.append(str2);
        sb.append(", genreName=");
        sb.append(str3);
        sb.append(", albumId=");
        sb.append(valueOf3);
        sb.append(", mixDescriptor=");
        sb.append(valueOf4);
        sb.append(", albumMetajamId=");
        sb.append(str4);
        sb.append(", artistMetajamId=");
        sb.append(str5);
        sb.append(", artistId=");
        sb.append(valueOf5);
        sb.append(", trackSongId=");
        sb.append(valueOf6);
        sb.append(", trackMetajamId=");
        sb.append(str6);
        sb.append(", handlingActivityClosing=");
        sb.append(valueOf7);
        sb.append(", podcastSeriesId=");
        sb.append(str7);
        sb.append(", genreId=");
        sb.append(str8);
        sb.append(", normalizedRadioName=");
        sb.append(str9);
        sb.append(", radioSeedId=");
        sb.append(str10);
        sb.append(", radioSeedType=");
        sb.append(valueOf8);
        sb.append(", radioContentCategory=");
        sb.append(str11);
        sb.append(", genreArtUrl=");
        sb.append(str12);
        sb.append(", normalizedTitle=");
        sb.append(str13);
        sb.append(", canonicalId=");
        sb.append(str14);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CursorSearchResult) {
            CursorSearchResult cursorSearchResult = (CursorSearchResult) o;
            Integer num = this.resultType;
            if (num != null ? num.equals(cursorSearchResult.resultType()) : cursorSearchResult.resultType() == null) {
                String str = this.searchName;
                if (str != null ? str.equals(cursorSearchResult.searchName()) : cursorSearchResult.searchName() == null) {
                    SongList songList = this.songList;
                    if (songList != null ? songList.equals(cursorSearchResult.songList()) : cursorSearchResult.songList() == null) {
                        String str2 = this.artUrl;
                        if (str2 != null ? str2.equals(cursorSearchResult.artUrl()) : cursorSearchResult.artUrl() == null) {
                            String str3 = this.genreName;
                            if (str3 != null ? str3.equals(cursorSearchResult.genreName()) : cursorSearchResult.genreName() == null) {
                                Long l = this.albumId;
                                if (l != null ? l.equals(cursorSearchResult.albumId()) : cursorSearchResult.albumId() == null) {
                                    MixDescriptor mixDescriptor = this.mixDescriptor;
                                    if (mixDescriptor != null ? mixDescriptor.equals(cursorSearchResult.mixDescriptor()) : cursorSearchResult.mixDescriptor() == null) {
                                        String str4 = this.albumMetajamId;
                                        if (str4 != null ? str4.equals(cursorSearchResult.albumMetajamId()) : cursorSearchResult.albumMetajamId() == null) {
                                            String str5 = this.artistMetajamId;
                                            if (str5 != null ? str5.equals(cursorSearchResult.artistMetajamId()) : cursorSearchResult.artistMetajamId() == null) {
                                                Long l2 = this.artistId;
                                                if (l2 != null ? l2.equals(cursorSearchResult.artistId()) : cursorSearchResult.artistId() == null) {
                                                    Long l3 = this.trackSongId;
                                                    if (l3 != null ? l3.equals(cursorSearchResult.trackSongId()) : cursorSearchResult.trackSongId() == null) {
                                                        String str6 = this.trackMetajamId;
                                                        if (str6 != null ? str6.equals(cursorSearchResult.trackMetajamId()) : cursorSearchResult.trackMetajamId() == null) {
                                                            Boolean bool = this.handlingActivityClosing;
                                                            if (bool != null ? bool.equals(cursorSearchResult.handlingActivityClosing()) : cursorSearchResult.handlingActivityClosing() == null) {
                                                                String str7 = this.podcastSeriesId;
                                                                if (str7 != null ? str7.equals(cursorSearchResult.podcastSeriesId()) : cursorSearchResult.podcastSeriesId() == null) {
                                                                    String str8 = this.genreId;
                                                                    if (str8 != null ? str8.equals(cursorSearchResult.genreId()) : cursorSearchResult.genreId() == null) {
                                                                        String str9 = this.normalizedRadioName;
                                                                        if (str9 != null ? str9.equals(cursorSearchResult.normalizedRadioName()) : cursorSearchResult.normalizedRadioName() == null) {
                                                                            String str10 = this.radioSeedId;
                                                                            if (str10 != null ? str10.equals(cursorSearchResult.radioSeedId()) : cursorSearchResult.radioSeedId() == null) {
                                                                                Integer num2 = this.radioSeedType;
                                                                                if (num2 != null ? num2.equals(cursorSearchResult.radioSeedType()) : cursorSearchResult.radioSeedType() == null) {
                                                                                    String str11 = this.radioContentCategory;
                                                                                    if (str11 != null ? str11.equals(cursorSearchResult.radioContentCategory()) : cursorSearchResult.radioContentCategory() == null) {
                                                                                        String str12 = this.genreArtUrl;
                                                                                        if (str12 != null ? str12.equals(cursorSearchResult.genreArtUrl()) : cursorSearchResult.genreArtUrl() == null) {
                                                                                            String str13 = this.normalizedTitle;
                                                                                            if (str13 != null ? str13.equals(cursorSearchResult.normalizedTitle()) : cursorSearchResult.normalizedTitle() == null) {
                                                                                                String str14 = this.canonicalId;
                                                                                                if (str14 == null) {
                                                                                                    if (cursorSearchResult.canonicalId() == null) {
                                                                                                        return true;
                                                                                                    }
                                                                                                } else if (str14.equals(cursorSearchResult.canonicalId())) {
                                                                                                    return true;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.resultType;
        int hashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.searchName;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        SongList songList = this.songList;
        int hashCode3 = (hashCode2 ^ (songList == null ? 0 : songList.hashCode())) * 1000003;
        String str2 = this.artUrl;
        int hashCode4 = (hashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.genreName;
        int hashCode5 = (hashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        Long l = this.albumId;
        int hashCode6 = (hashCode5 ^ (l == null ? 0 : l.hashCode())) * 1000003;
        MixDescriptor mixDescriptor = this.mixDescriptor;
        int hashCode7 = (hashCode6 ^ (mixDescriptor == null ? 0 : mixDescriptor.hashCode())) * 1000003;
        String str4 = this.albumMetajamId;
        int hashCode8 = (hashCode7 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.artistMetajamId;
        int hashCode9 = (hashCode8 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        Long l2 = this.artistId;
        int hashCode10 = (hashCode9 ^ (l2 == null ? 0 : l2.hashCode())) * 1000003;
        Long l3 = this.trackSongId;
        int hashCode11 = (hashCode10 ^ (l3 == null ? 0 : l3.hashCode())) * 1000003;
        String str6 = this.trackMetajamId;
        int hashCode12 = (hashCode11 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        Boolean bool = this.handlingActivityClosing;
        int hashCode13 = (hashCode12 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        String str7 = this.podcastSeriesId;
        int hashCode14 = (hashCode13 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.genreId;
        int hashCode15 = (hashCode14 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.normalizedRadioName;
        int hashCode16 = (hashCode15 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.radioSeedId;
        int hashCode17 = (hashCode16 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        Integer num2 = this.radioSeedType;
        int hashCode18 = (hashCode17 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str11 = this.radioContentCategory;
        int hashCode19 = (hashCode18 ^ (str11 == null ? 0 : str11.hashCode())) * 1000003;
        String str12 = this.genreArtUrl;
        int hashCode20 = (hashCode19 ^ (str12 == null ? 0 : str12.hashCode())) * 1000003;
        String str13 = this.normalizedTitle;
        int hashCode21 = (hashCode20 ^ (str13 == null ? 0 : str13.hashCode())) * 1000003;
        String str14 = this.canonicalId;
        return hashCode21 ^ (str14 != null ? str14.hashCode() : 0);
    }

    /* loaded from: classes2.dex */
    static final class Builder extends CursorSearchResult.Builder {
        private Long albumId;
        private String albumMetajamId;
        private String artUrl;
        private Long artistId;
        private String artistMetajamId;
        private String canonicalId;
        private String genreArtUrl;
        private String genreId;
        private String genreName;
        private Boolean handlingActivityClosing;
        private MixDescriptor mixDescriptor;
        private String normalizedRadioName;
        private String normalizedTitle;
        private String podcastSeriesId;
        private String radioContentCategory;
        private String radioSeedId;
        private Integer radioSeedType;
        private Integer resultType;
        private String searchName;
        private SongList songList;
        private String trackMetajamId;
        private Long trackSongId;

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder resultType(Integer resultType) {
            this.resultType = resultType;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder searchName(String searchName) {
            this.searchName = searchName;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder songList(SongList songList) {
            this.songList = songList;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder artUrl(String artUrl) {
            this.artUrl = artUrl;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder genreName(String genreName) {
            this.genreName = genreName;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder albumId(Long albumId) {
            this.albumId = albumId;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder mixDescriptor(MixDescriptor mixDescriptor) {
            this.mixDescriptor = mixDescriptor;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder albumMetajamId(String albumMetajamId) {
            this.albumMetajamId = albumMetajamId;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder artistMetajamId(String artistMetajamId) {
            this.artistMetajamId = artistMetajamId;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder artistId(Long artistId) {
            this.artistId = artistId;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder trackSongId(Long trackSongId) {
            this.trackSongId = trackSongId;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder trackMetajamId(String trackMetajamId) {
            this.trackMetajamId = trackMetajamId;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder handlingActivityClosing(Boolean handlingActivityClosing) {
            this.handlingActivityClosing = handlingActivityClosing;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder podcastSeriesId(String podcastSeriesId) {
            this.podcastSeriesId = podcastSeriesId;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder genreId(String genreId) {
            this.genreId = genreId;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder normalizedRadioName(String normalizedRadioName) {
            this.normalizedRadioName = normalizedRadioName;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder radioSeedId(String radioSeedId) {
            this.radioSeedId = radioSeedId;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder radioSeedType(Integer radioSeedType) {
            this.radioSeedType = radioSeedType;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder radioContentCategory(String radioContentCategory) {
            this.radioContentCategory = radioContentCategory;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder genreArtUrl(String genreArtUrl) {
            this.genreArtUrl = genreArtUrl;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder normalizedTitle(String normalizedTitle) {
            this.normalizedTitle = normalizedTitle;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult.Builder canonicalId(String canonicalId) {
            this.canonicalId = canonicalId;
            return this;
        }

        @Override // com.google.android.music.search.CursorSearchResult.Builder
        public CursorSearchResult build() {
            return new AutoValue_CursorSearchResult(this.resultType, this.searchName, this.songList, this.artUrl, this.genreName, this.albumId, this.mixDescriptor, this.albumMetajamId, this.artistMetajamId, this.artistId, this.trackSongId, this.trackMetajamId, this.handlingActivityClosing, this.podcastSeriesId, this.genreId, this.normalizedRadioName, this.radioSeedId, this.radioSeedType, this.radioContentCategory, this.genreArtUrl, this.normalizedTitle, this.canonicalId);
        }
    }
}
