package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.ExternalUrl;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_ExternalUrl  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_ExternalUrl extends ExternalUrl {
    private final String url;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_ExternalUrl(String url) {
        if (url == null) {
            throw new NullPointerException("Null url");
        }
        this.url = url;
    }

    @Override // com.google.android.music.models.innerjam.elements.ExternalUrl
    public String getUrl() {
        return this.url;
    }

    public String toString() {
        String str = this.url;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 17);
        sb.append("ExternalUrl{url=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ExternalUrl) {
            return this.url.equals(((ExternalUrl) o).getUrl());
        }
        return false;
    }

    public int hashCode() {
        return this.url.hashCode() ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_ExternalUrl$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends ExternalUrl.Builder {
        private String url;

        @Override // com.google.android.music.models.innerjam.elements.ExternalUrl.Builder
        public ExternalUrl.Builder setUrl(String url) {
            if (url == null) {
                throw new NullPointerException("Null url");
            }
            this.url = url;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.ExternalUrl.Builder
        public ExternalUrl build() {
            String concat = this.url == null ? String.valueOf("").concat(" url") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ExternalUrl(this.url);
        }
    }
}
