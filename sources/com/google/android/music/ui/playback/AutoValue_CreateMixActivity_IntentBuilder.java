package com.google.android.music.ui.playback;

import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.ui.playback.CreateMixActivity;

/* loaded from: classes2.dex */
final class AutoValue_CreateMixActivity_IntentBuilder extends CreateMixActivity.IntentBuilder {
    private final String artLocation;
    private final ContainerStartContext containerStartContext;
    private final String contentCategory;
    private final boolean hasLocalContent;
    private final boolean isRecommendation;
    private final long localId;
    private final int mixTypeOrdinal;
    private final String name;
    private final long radioLocalId;
    private final String remoteSeedId;
    private final String searchEntryContext;

    private AutoValue_CreateMixActivity_IntentBuilder(String remoteSeedId, long localId, int mixTypeOrdinal, String name, String artLocation, String contentCategory, boolean isRecommendation, long radioLocalId, String searchEntryContext, ContainerStartContext containerStartContext, boolean hasLocalContent) {
        this.remoteSeedId = remoteSeedId;
        this.localId = localId;
        this.mixTypeOrdinal = mixTypeOrdinal;
        this.name = name;
        this.artLocation = artLocation;
        this.contentCategory = contentCategory;
        this.isRecommendation = isRecommendation;
        this.radioLocalId = radioLocalId;
        this.searchEntryContext = searchEntryContext;
        this.containerStartContext = containerStartContext;
        this.hasLocalContent = hasLocalContent;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public String getRemoteSeedId() {
        return this.remoteSeedId;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public long getLocalId() {
        return this.localId;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public int getMixTypeOrdinal() {
        return this.mixTypeOrdinal;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public String getName() {
        return this.name;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public String getArtLocation() {
        return this.artLocation;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public String getContentCategory() {
        return this.contentCategory;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public boolean getIsRecommendation() {
        return this.isRecommendation;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public long getRadioLocalId() {
        return this.radioLocalId;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public String getSearchEntryContext() {
        return this.searchEntryContext;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public ContainerStartContext getContainerStartContext() {
        return this.containerStartContext;
    }

    @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder
    public boolean getHasLocalContent() {
        return this.hasLocalContent;
    }

    public String toString() {
        String str = this.remoteSeedId;
        long j = this.localId;
        int i = this.mixTypeOrdinal;
        String str2 = this.name;
        String str3 = this.artLocation;
        String str4 = this.contentCategory;
        boolean z = this.isRecommendation;
        long j2 = this.radioLocalId;
        String str5 = this.searchEntryContext;
        String valueOf = String.valueOf(this.containerStartContext);
        boolean z2 = this.hasLocalContent;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 252 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(valueOf).length());
        sb.append("IntentBuilder{remoteSeedId=");
        sb.append(str);
        sb.append(", localId=");
        sb.append(j);
        sb.append(", mixTypeOrdinal=");
        sb.append(i);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", artLocation=");
        sb.append(str3);
        sb.append(", contentCategory=");
        sb.append(str4);
        sb.append(", isRecommendation=");
        sb.append(z);
        sb.append(", radioLocalId=");
        sb.append(j2);
        sb.append(", searchEntryContext=");
        sb.append(str5);
        sb.append(", containerStartContext=");
        sb.append(valueOf);
        sb.append(", hasLocalContent=");
        sb.append(z2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        String str2;
        String str3;
        String str4;
        ContainerStartContext containerStartContext;
        if (o == this) {
            return true;
        }
        if (o instanceof CreateMixActivity.IntentBuilder) {
            CreateMixActivity.IntentBuilder intentBuilder = (CreateMixActivity.IntentBuilder) o;
            String str5 = this.remoteSeedId;
            if (str5 != null ? str5.equals(intentBuilder.getRemoteSeedId()) : intentBuilder.getRemoteSeedId() == null) {
                if (this.localId == intentBuilder.getLocalId() && this.mixTypeOrdinal == intentBuilder.getMixTypeOrdinal() && ((str = this.name) != null ? str.equals(intentBuilder.getName()) : intentBuilder.getName() == null) && ((str2 = this.artLocation) != null ? str2.equals(intentBuilder.getArtLocation()) : intentBuilder.getArtLocation() == null) && ((str3 = this.contentCategory) != null ? str3.equals(intentBuilder.getContentCategory()) : intentBuilder.getContentCategory() == null) && this.isRecommendation == intentBuilder.getIsRecommendation() && this.radioLocalId == intentBuilder.getRadioLocalId() && ((str4 = this.searchEntryContext) != null ? str4.equals(intentBuilder.getSearchEntryContext()) : intentBuilder.getSearchEntryContext() == null) && ((containerStartContext = this.containerStartContext) != null ? containerStartContext.equals(intentBuilder.getContainerStartContext()) : intentBuilder.getContainerStartContext() == null) && this.hasLocalContent == intentBuilder.getHasLocalContent()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        String str = this.remoteSeedId;
        int hashCode = str == null ? 0 : str.hashCode();
        long j = this.localId;
        int i = (((((hashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.mixTypeOrdinal) * 1000003;
        String str2 = this.name;
        int hashCode2 = (i ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.artLocation;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.contentCategory;
        int hashCode4 = (hashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        int i2 = this.isRecommendation ? 1231 : 1237;
        long j2 = this.radioLocalId;
        int i3 = (((hashCode4 ^ i2) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str5 = this.searchEntryContext;
        int hashCode5 = (i3 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        ContainerStartContext containerStartContext = this.containerStartContext;
        return ((hashCode5 ^ (containerStartContext != null ? containerStartContext.hashCode() : 0)) * 1000003) ^ (this.hasLocalContent ? 1231 : 1237);
    }

    /* loaded from: classes2.dex */
    static final class Builder extends CreateMixActivity.IntentBuilder.Builder {
        private String artLocation;
        private ContainerStartContext containerStartContext;
        private String contentCategory;
        private Boolean hasLocalContent;
        private Boolean isRecommendation;
        private Long localId;
        private Integer mixTypeOrdinal;
        private String name;
        private Long radioLocalId;
        private String remoteSeedId;
        private String searchEntryContext;

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setRemoteSeedId(String remoteSeedId) {
            this.remoteSeedId = remoteSeedId;
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setLocalId(long localId) {
            this.localId = Long.valueOf(localId);
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setMixTypeOrdinal(int mixTypeOrdinal) {
            this.mixTypeOrdinal = Integer.valueOf(mixTypeOrdinal);
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setName(String name) {
            this.name = name;
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setArtLocation(String artLocation) {
            this.artLocation = artLocation;
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setContentCategory(String contentCategory) {
            this.contentCategory = contentCategory;
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setIsRecommendation(boolean isRecommendation) {
            this.isRecommendation = Boolean.valueOf(isRecommendation);
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setRadioLocalId(long radioLocalId) {
            this.radioLocalId = Long.valueOf(radioLocalId);
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setSearchEntryContext(String searchEntryContext) {
            this.searchEntryContext = searchEntryContext;
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setContainerStartContext(ContainerStartContext containerStartContext) {
            this.containerStartContext = containerStartContext;
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder.Builder setHasLocalContent(boolean hasLocalContent) {
            this.hasLocalContent = Boolean.valueOf(hasLocalContent);
            return this;
        }

        @Override // com.google.android.music.ui.playback.CreateMixActivity.IntentBuilder.Builder
        public CreateMixActivity.IntentBuilder build() {
            String concat = this.localId == null ? String.valueOf("").concat(" localId") : "";
            if (this.mixTypeOrdinal == null) {
                concat = String.valueOf(concat).concat(" mixTypeOrdinal");
            }
            if (this.isRecommendation == null) {
                concat = String.valueOf(concat).concat(" isRecommendation");
            }
            if (this.radioLocalId == null) {
                concat = String.valueOf(concat).concat(" radioLocalId");
            }
            if (this.hasLocalContent == null) {
                concat = String.valueOf(concat).concat(" hasLocalContent");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_CreateMixActivity_IntentBuilder(this.remoteSeedId, this.localId.longValue(), this.mixTypeOrdinal.intValue(), this.name, this.artLocation, this.contentCategory, this.isRecommendation.booleanValue(), this.radioLocalId.longValue(), this.searchEntryContext, this.containerStartContext, this.hasLocalContent.booleanValue());
        }
    }
}
