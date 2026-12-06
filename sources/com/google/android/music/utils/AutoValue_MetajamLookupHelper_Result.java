package com.google.android.music.utils;

import com.google.android.music.medialist.ArtistAlbumList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.utils.MetajamIdUtils;
import com.google.android.music.utils.MetajamLookupHelper;

/* loaded from: classes2.dex */
final class AutoValue_MetajamLookupHelper_Result extends MetajamLookupHelper.Result {
    private final Long albumId;
    private final String artUrl;
    private final String artist;
    private final ArtistAlbumList artistAlbumList;
    private final Long artistId;
    private final String episodeSeries;
    private final Boolean fromServer;
    private final Long id;
    private final String link;
    private final String linkText;
    private final String metajamId;
    private final MetajamIdUtils.IdType metajamType;
    private final MixDescriptor mixDescriptor;
    private final Integer radioType;
    private final String seedId;
    private final String situationDescription;
    private final SongList songList;
    private final String title;
    private final boolean tutorialLaunched;

    private AutoValue_MetajamLookupHelper_Result(SongList songList, ArtistAlbumList artistAlbumList, Long id, Long albumId, Long artistId, String episodeSeries, String link, String linkText, String seedId, MixDescriptor mixDescriptor, String title, String situationDescription, String artUrl, Boolean fromServer, String metajamId, String artist, Integer radioType, MetajamIdUtils.IdType metajamType, boolean tutorialLaunched) {
        this.songList = songList;
        this.artistAlbumList = artistAlbumList;
        this.id = id;
        this.albumId = albumId;
        this.artistId = artistId;
        this.episodeSeries = episodeSeries;
        this.link = link;
        this.linkText = linkText;
        this.seedId = seedId;
        this.mixDescriptor = mixDescriptor;
        this.title = title;
        this.situationDescription = situationDescription;
        this.artUrl = artUrl;
        this.fromServer = fromServer;
        this.metajamId = metajamId;
        this.artist = artist;
        this.radioType = radioType;
        this.metajamType = metajamType;
        this.tutorialLaunched = tutorialLaunched;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public SongList getSongList() {
        return this.songList;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public ArtistAlbumList getArtistAlbumList() {
        return this.artistAlbumList;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public Long getId() {
        return this.id;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public Long getAlbumId() {
        return this.albumId;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public Long getArtistId() {
        return this.artistId;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public String getEpisodeSeries() {
        return this.episodeSeries;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public String getLink() {
        return this.link;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public String getLinkText() {
        return this.linkText;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public String getSeedId() {
        return this.seedId;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public MixDescriptor getMixDescriptor() {
        return this.mixDescriptor;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public String getTitle() {
        return this.title;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public String getSituationDescription() {
        return this.situationDescription;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public String getArtUrl() {
        return this.artUrl;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public Boolean getFromServer() {
        return this.fromServer;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public String getMetajamId() {
        return this.metajamId;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public String getArtist() {
        return this.artist;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public Integer getRadioType() {
        return this.radioType;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public MetajamIdUtils.IdType getMetajamType() {
        return this.metajamType;
    }

    @Override // com.google.android.music.utils.MetajamLookupHelper.Result
    public boolean getTutorialLaunched() {
        return this.tutorialLaunched;
    }

    public String toString() {
        String valueOf = String.valueOf(this.songList);
        String valueOf2 = String.valueOf(this.artistAlbumList);
        String valueOf3 = String.valueOf(this.id);
        String valueOf4 = String.valueOf(this.albumId);
        String valueOf5 = String.valueOf(this.artistId);
        String str = this.episodeSeries;
        String str2 = this.link;
        String str3 = this.linkText;
        String str4 = this.seedId;
        String valueOf6 = String.valueOf(this.mixDescriptor);
        String str5 = this.title;
        String str6 = this.situationDescription;
        String str7 = this.artUrl;
        String valueOf7 = String.valueOf(this.fromServer);
        String str8 = this.metajamId;
        String str9 = this.artist;
        String valueOf8 = String.valueOf(this.radioType);
        String valueOf9 = String.valueOf(this.metajamType);
        boolean z = this.tutorialLaunched;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 244 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length() + String.valueOf(valueOf5).length() + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(valueOf6).length() + String.valueOf(str5).length() + String.valueOf(str6).length() + String.valueOf(str7).length() + String.valueOf(valueOf7).length() + String.valueOf(str8).length() + String.valueOf(str9).length() + String.valueOf(valueOf8).length() + String.valueOf(valueOf9).length());
        sb.append("Result{songList=");
        sb.append(valueOf);
        sb.append(", artistAlbumList=");
        sb.append(valueOf2);
        sb.append(", id=");
        sb.append(valueOf3);
        sb.append(", albumId=");
        sb.append(valueOf4);
        sb.append(", artistId=");
        sb.append(valueOf5);
        sb.append(", episodeSeries=");
        sb.append(str);
        sb.append(", link=");
        sb.append(str2);
        sb.append(", linkText=");
        sb.append(str3);
        sb.append(", seedId=");
        sb.append(str4);
        sb.append(", mixDescriptor=");
        sb.append(valueOf6);
        sb.append(", title=");
        sb.append(str5);
        sb.append(", situationDescription=");
        sb.append(str6);
        sb.append(", artUrl=");
        sb.append(str7);
        sb.append(", fromServer=");
        sb.append(valueOf7);
        sb.append(", metajamId=");
        sb.append(str8);
        sb.append(", artist=");
        sb.append(str9);
        sb.append(", radioType=");
        sb.append(valueOf8);
        sb.append(", metajamType=");
        sb.append(valueOf9);
        sb.append(", tutorialLaunched=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof MetajamLookupHelper.Result) {
            MetajamLookupHelper.Result result = (MetajamLookupHelper.Result) o;
            SongList songList = this.songList;
            if (songList != null ? songList.equals(result.getSongList()) : result.getSongList() == null) {
                ArtistAlbumList artistAlbumList = this.artistAlbumList;
                if (artistAlbumList != null ? artistAlbumList.equals(result.getArtistAlbumList()) : result.getArtistAlbumList() == null) {
                    Long l = this.id;
                    if (l != null ? l.equals(result.getId()) : result.getId() == null) {
                        Long l2 = this.albumId;
                        if (l2 != null ? l2.equals(result.getAlbumId()) : result.getAlbumId() == null) {
                            Long l3 = this.artistId;
                            if (l3 != null ? l3.equals(result.getArtistId()) : result.getArtistId() == null) {
                                String str = this.episodeSeries;
                                if (str != null ? str.equals(result.getEpisodeSeries()) : result.getEpisodeSeries() == null) {
                                    String str2 = this.link;
                                    if (str2 != null ? str2.equals(result.getLink()) : result.getLink() == null) {
                                        String str3 = this.linkText;
                                        if (str3 != null ? str3.equals(result.getLinkText()) : result.getLinkText() == null) {
                                            String str4 = this.seedId;
                                            if (str4 != null ? str4.equals(result.getSeedId()) : result.getSeedId() == null) {
                                                MixDescriptor mixDescriptor = this.mixDescriptor;
                                                if (mixDescriptor != null ? mixDescriptor.equals(result.getMixDescriptor()) : result.getMixDescriptor() == null) {
                                                    String str5 = this.title;
                                                    if (str5 != null ? str5.equals(result.getTitle()) : result.getTitle() == null) {
                                                        String str6 = this.situationDescription;
                                                        if (str6 != null ? str6.equals(result.getSituationDescription()) : result.getSituationDescription() == null) {
                                                            String str7 = this.artUrl;
                                                            if (str7 != null ? str7.equals(result.getArtUrl()) : result.getArtUrl() == null) {
                                                                Boolean bool = this.fromServer;
                                                                if (bool != null ? bool.equals(result.getFromServer()) : result.getFromServer() == null) {
                                                                    String str8 = this.metajamId;
                                                                    if (str8 != null ? str8.equals(result.getMetajamId()) : result.getMetajamId() == null) {
                                                                        String str9 = this.artist;
                                                                        if (str9 != null ? str9.equals(result.getArtist()) : result.getArtist() == null) {
                                                                            Integer num = this.radioType;
                                                                            if (num != null ? num.equals(result.getRadioType()) : result.getRadioType() == null) {
                                                                                MetajamIdUtils.IdType idType = this.metajamType;
                                                                                if (idType != null ? idType.equals(result.getMetajamType()) : result.getMetajamType() == null) {
                                                                                    if (this.tutorialLaunched == result.getTutorialLaunched()) {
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
            return false;
        }
        return false;
    }

    public int hashCode() {
        SongList songList = this.songList;
        int hashCode = ((songList == null ? 0 : songList.hashCode()) ^ 1000003) * 1000003;
        ArtistAlbumList artistAlbumList = this.artistAlbumList;
        int hashCode2 = (hashCode ^ (artistAlbumList == null ? 0 : artistAlbumList.hashCode())) * 1000003;
        Long l = this.id;
        int hashCode3 = (hashCode2 ^ (l == null ? 0 : l.hashCode())) * 1000003;
        Long l2 = this.albumId;
        int hashCode4 = (hashCode3 ^ (l2 == null ? 0 : l2.hashCode())) * 1000003;
        Long l3 = this.artistId;
        int hashCode5 = (hashCode4 ^ (l3 == null ? 0 : l3.hashCode())) * 1000003;
        String str = this.episodeSeries;
        int hashCode6 = (hashCode5 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.link;
        int hashCode7 = (hashCode6 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.linkText;
        int hashCode8 = (hashCode7 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.seedId;
        int hashCode9 = (hashCode8 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        MixDescriptor mixDescriptor = this.mixDescriptor;
        int hashCode10 = (hashCode9 ^ (mixDescriptor == null ? 0 : mixDescriptor.hashCode())) * 1000003;
        String str5 = this.title;
        int hashCode11 = (hashCode10 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.situationDescription;
        int hashCode12 = (hashCode11 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.artUrl;
        int hashCode13 = (hashCode12 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        Boolean bool = this.fromServer;
        int hashCode14 = (hashCode13 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        String str8 = this.metajamId;
        int hashCode15 = (hashCode14 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.artist;
        int hashCode16 = (hashCode15 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        Integer num = this.radioType;
        int hashCode17 = (hashCode16 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        MetajamIdUtils.IdType idType = this.metajamType;
        return ((hashCode17 ^ (idType != null ? idType.hashCode() : 0)) * 1000003) ^ (this.tutorialLaunched ? 1231 : 1237);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends MetajamLookupHelper.Result.Builder {
        private Long albumId;
        private String artUrl;
        private String artist;
        private ArtistAlbumList artistAlbumList;
        private Long artistId;
        private String episodeSeries;
        private Boolean fromServer;
        private Long id;
        private String link;
        private String linkText;
        private String metajamId;
        private MetajamIdUtils.IdType metajamType;
        private MixDescriptor mixDescriptor;
        private Integer radioType;
        private String seedId;
        private String situationDescription;
        private SongList songList;
        private String title;
        private Boolean tutorialLaunched;

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setSongList(SongList songList) {
            this.songList = songList;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setArtistAlbumList(ArtistAlbumList artistAlbumList) {
            this.artistAlbumList = artistAlbumList;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setId(Long id) {
            this.id = id;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setAlbumId(Long albumId) {
            this.albumId = albumId;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setArtistId(Long artistId) {
            this.artistId = artistId;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setEpisodeSeries(String episodeSeries) {
            this.episodeSeries = episodeSeries;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setLink(String link) {
            this.link = link;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setLinkText(String linkText) {
            this.linkText = linkText;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setSeedId(String seedId) {
            this.seedId = seedId;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setMixDescriptor(MixDescriptor mixDescriptor) {
            this.mixDescriptor = mixDescriptor;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setSituationDescription(String situationDescription) {
            this.situationDescription = situationDescription;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setArtUrl(String artUrl) {
            this.artUrl = artUrl;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setFromServer(Boolean fromServer) {
            this.fromServer = fromServer;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setMetajamId(String metajamId) {
            this.metajamId = metajamId;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setArtist(String artist) {
            this.artist = artist;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setRadioType(Integer radioType) {
            this.radioType = radioType;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setMetajamType(MetajamIdUtils.IdType metajamType) {
            this.metajamType = metajamType;
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result.Builder setTutorialLaunched(boolean tutorialLaunched) {
            this.tutorialLaunched = Boolean.valueOf(tutorialLaunched);
            return this;
        }

        @Override // com.google.android.music.utils.MetajamLookupHelper.Result.Builder
        public MetajamLookupHelper.Result build() {
            String concat = this.tutorialLaunched == null ? String.valueOf("").concat(" tutorialLaunched") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_MetajamLookupHelper_Result(this.songList, this.artistAlbumList, this.id, this.albumId, this.artistId, this.episodeSeries, this.link, this.linkText, this.seedId, this.mixDescriptor, this.title, this.situationDescription, this.artUrl, this.fromServer, this.metajamId, this.artist, this.radioType, this.metajamType, this.tutorialLaunched.booleanValue());
        }
    }
}
