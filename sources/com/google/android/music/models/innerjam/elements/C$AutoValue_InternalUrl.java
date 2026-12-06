package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.InternalUrl;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_InternalUrl  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_InternalUrl extends InternalUrl {
    private final String url;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_InternalUrl(String url) {
        if (url == null) {
            throw new NullPointerException("Null url");
        }
        this.url = url;
    }

    @Override // com.google.android.music.models.innerjam.elements.InternalUrl
    public String getUrl() {
        return this.url;
    }

    public String toString() {
        String str = this.url;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 17);
        sb.append("InternalUrl{url=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof InternalUrl) {
            return this.url.equals(((InternalUrl) o).getUrl());
        }
        return false;
    }

    public int hashCode() {
        return this.url.hashCode() ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_InternalUrl$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends InternalUrl.Builder {
        private String url;

        @Override // com.google.android.music.models.innerjam.elements.InternalUrl.Builder
        public InternalUrl.Builder setUrl(String url) {
            if (url == null) {
                throw new NullPointerException("Null url");
            }
            this.url = url;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.InternalUrl.Builder
        public InternalUrl build() {
            String concat = this.url == null ? String.valueOf("").concat(" url") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_InternalUrl(this.url);
        }
    }
}
