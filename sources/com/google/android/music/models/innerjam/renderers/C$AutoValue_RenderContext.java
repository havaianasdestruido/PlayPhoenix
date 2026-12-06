package com.google.android.music.models.innerjam.renderers;

import com.google.android.music.models.innerjam.renderers.RenderContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_RenderContext  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_RenderContext extends RenderContext {
    private final String logToken;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_RenderContext(String logToken) {
        if (logToken == null) {
            throw new NullPointerException("Null logToken");
        }
        this.logToken = logToken;
    }

    @Override // com.google.android.music.models.innerjam.renderers.RenderContext
    public String getLogToken() {
        return this.logToken;
    }

    public String toString() {
        String str = this.logToken;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 24);
        sb.append("RenderContext{logToken=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof RenderContext) {
            return this.logToken.equals(((RenderContext) o).getLogToken());
        }
        return false;
    }

    public int hashCode() {
        return this.logToken.hashCode() ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_RenderContext$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends RenderContext.Builder {
        private String logToken;

        @Override // com.google.android.music.models.innerjam.renderers.RenderContext.Builder
        public RenderContext.Builder setLogToken(String logToken) {
            if (logToken == null) {
                throw new NullPointerException("Null logToken");
            }
            this.logToken = logToken;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.RenderContext.Builder
        public RenderContext build() {
            String concat = this.logToken == null ? String.valueOf("").concat(" logToken") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_RenderContext(this.logToken);
        }
    }
}
