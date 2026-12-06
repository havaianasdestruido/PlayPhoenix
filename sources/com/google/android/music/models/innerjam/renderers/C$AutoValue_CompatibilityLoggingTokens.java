package com.google.android.music.models.innerjam.renderers;

import com.google.android.music.models.innerjam.renderers.CompatibilityLoggingTokens;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_CompatibilityLoggingTokens  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_CompatibilityLoggingTokens extends CompatibilityLoggingTokens {
    private final String infoCardCollectionType;
    private final String notificationPcampaignId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_CompatibilityLoggingTokens(String infoCardCollectionType, String notificationPcampaignId) {
        if (infoCardCollectionType == null) {
            throw new NullPointerException("Null infoCardCollectionType");
        }
        this.infoCardCollectionType = infoCardCollectionType;
        if (notificationPcampaignId == null) {
            throw new NullPointerException("Null notificationPcampaignId");
        }
        this.notificationPcampaignId = notificationPcampaignId;
    }

    @Override // com.google.android.music.models.innerjam.renderers.CompatibilityLoggingTokens
    public String getInfoCardCollectionType() {
        return this.infoCardCollectionType;
    }

    @Override // com.google.android.music.models.innerjam.renderers.CompatibilityLoggingTokens
    public String getNotificationPcampaignId() {
        return this.notificationPcampaignId;
    }

    public String toString() {
        String str = this.infoCardCollectionType;
        String str2 = this.notificationPcampaignId;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 77 + String.valueOf(str2).length());
        sb.append("CompatibilityLoggingTokens{infoCardCollectionType=");
        sb.append(str);
        sb.append(", notificationPcampaignId=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CompatibilityLoggingTokens) {
            CompatibilityLoggingTokens compatibilityLoggingTokens = (CompatibilityLoggingTokens) o;
            return this.infoCardCollectionType.equals(compatibilityLoggingTokens.getInfoCardCollectionType()) && this.notificationPcampaignId.equals(compatibilityLoggingTokens.getNotificationPcampaignId());
        }
        return false;
    }

    public int hashCode() {
        return ((this.infoCardCollectionType.hashCode() ^ 1000003) * 1000003) ^ this.notificationPcampaignId.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_CompatibilityLoggingTokens$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends CompatibilityLoggingTokens.Builder {
        private String infoCardCollectionType;
        private String notificationPcampaignId;

        @Override // com.google.android.music.models.innerjam.renderers.CompatibilityLoggingTokens.Builder
        public CompatibilityLoggingTokens.Builder setInfoCardCollectionType(String infoCardCollectionType) {
            if (infoCardCollectionType == null) {
                throw new NullPointerException("Null infoCardCollectionType");
            }
            this.infoCardCollectionType = infoCardCollectionType;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.CompatibilityLoggingTokens.Builder
        public CompatibilityLoggingTokens.Builder setNotificationPcampaignId(String notificationPcampaignId) {
            if (notificationPcampaignId == null) {
                throw new NullPointerException("Null notificationPcampaignId");
            }
            this.notificationPcampaignId = notificationPcampaignId;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.CompatibilityLoggingTokens.Builder
        public CompatibilityLoggingTokens build() {
            String concat = this.infoCardCollectionType == null ? String.valueOf("").concat(" infoCardCollectionType") : "";
            if (this.notificationPcampaignId == null) {
                concat = String.valueOf(concat).concat(" notificationPcampaignId");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_CompatibilityLoggingTokens(this.infoCardCollectionType, this.notificationPcampaignId);
        }
    }
}
