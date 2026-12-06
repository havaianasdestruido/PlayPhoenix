package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.ShowModule;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_ShowModule  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_ShowModule extends ShowModule {
    private final String moduleToken;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_ShowModule(String moduleToken) {
        if (moduleToken == null) {
            throw new NullPointerException("Null moduleToken");
        }
        this.moduleToken = moduleToken;
    }

    @Override // com.google.android.music.models.innerjam.elements.ShowModule
    public String getModuleToken() {
        return this.moduleToken;
    }

    public String toString() {
        String str = this.moduleToken;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 24);
        sb.append("ShowModule{moduleToken=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ShowModule) {
            return this.moduleToken.equals(((ShowModule) o).getModuleToken());
        }
        return false;
    }

    public int hashCode() {
        return this.moduleToken.hashCode() ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_ShowModule$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends ShowModule.Builder {
        private String moduleToken;

        @Override // com.google.android.music.models.innerjam.elements.ShowModule.Builder
        public ShowModule.Builder setModuleToken(String moduleToken) {
            if (moduleToken == null) {
                throw new NullPointerException("Null moduleToken");
            }
            this.moduleToken = moduleToken;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.ShowModule.Builder
        public ShowModule build() {
            String concat = this.moduleToken == null ? String.valueOf("").concat(" moduleToken") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ShowModule(this.moduleToken);
        }
    }
}
