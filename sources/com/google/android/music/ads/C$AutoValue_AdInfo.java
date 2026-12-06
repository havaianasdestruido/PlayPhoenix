package com.google.android.music.ads;

import com.google.android.music.ads.AdInfo;

/* renamed from: com.google.android.music.ads.$AutoValue_AdInfo  reason: invalid class name */
/* loaded from: classes.dex */
abstract class C$AutoValue_AdInfo extends AdInfo {
    private final String companionClickthroughUrl;
    private final String companionSrcUrl;
    private final long durationMillis;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_AdInfo(String companionSrcUrl, String companionClickthroughUrl, long durationMillis) {
        if (companionSrcUrl == null) {
            throw new NullPointerException("Null companionSrcUrl");
        }
        this.companionSrcUrl = companionSrcUrl;
        this.companionClickthroughUrl = companionClickthroughUrl;
        this.durationMillis = durationMillis;
    }

    @Override // com.google.android.music.ads.AdInfo
    public String companionSrcUrl() {
        return this.companionSrcUrl;
    }

    @Override // com.google.android.music.ads.AdInfo
    public String companionClickthroughUrl() {
        return this.companionClickthroughUrl;
    }

    @Override // com.google.android.music.ads.AdInfo
    public long durationMillis() {
        return this.durationMillis;
    }

    public String toString() {
        String str = this.companionSrcUrl;
        String str2 = this.companionClickthroughUrl;
        long j = this.durationMillis;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 88 + String.valueOf(str2).length());
        sb.append("AdInfo{companionSrcUrl=");
        sb.append(str);
        sb.append(", companionClickthroughUrl=");
        sb.append(str2);
        sb.append(", durationMillis=");
        sb.append(j);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        if (o == this) {
            return true;
        }
        if (o instanceof AdInfo) {
            AdInfo adInfo = (AdInfo) o;
            return this.companionSrcUrl.equals(adInfo.companionSrcUrl()) && ((str = this.companionClickthroughUrl) != null ? str.equals(adInfo.companionClickthroughUrl()) : adInfo.companionClickthroughUrl() == null) && this.durationMillis == adInfo.durationMillis();
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.companionSrcUrl.hashCode() ^ 1000003) * 1000003;
        String str = this.companionClickthroughUrl;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.durationMillis;
        return ((hashCode ^ hashCode2) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    /* renamed from: com.google.android.music.ads.$AutoValue_AdInfo$Builder */
    /* loaded from: classes.dex */
    static class Builder extends AdInfo.Builder {
        private String companionClickthroughUrl;
        private String companionSrcUrl;
        private Long durationMillis;

        @Override // com.google.android.music.ads.AdInfo.Builder
        public AdInfo.Builder companionSrcUrl(String companionSrcUrl) {
            if (companionSrcUrl == null) {
                throw new NullPointerException("Null companionSrcUrl");
            }
            this.companionSrcUrl = companionSrcUrl;
            return this;
        }

        @Override // com.google.android.music.ads.AdInfo.Builder
        public AdInfo.Builder companionClickthroughUrl(String companionClickthroughUrl) {
            this.companionClickthroughUrl = companionClickthroughUrl;
            return this;
        }

        @Override // com.google.android.music.ads.AdInfo.Builder
        public AdInfo.Builder durationMillis(long durationMillis) {
            this.durationMillis = Long.valueOf(durationMillis);
            return this;
        }

        @Override // com.google.android.music.ads.AdInfo.Builder
        public AdInfo build() {
            String concat = this.companionSrcUrl == null ? String.valueOf("").concat(" companionSrcUrl") : "";
            if (this.durationMillis == null) {
                concat = String.valueOf(concat).concat(" durationMillis");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_AdInfo(this.companionSrcUrl, this.companionClickthroughUrl, this.durationMillis.longValue());
        }
    }
}
