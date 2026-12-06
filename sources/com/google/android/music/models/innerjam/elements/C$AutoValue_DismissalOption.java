package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.DismissalOption;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_DismissalOption  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_DismissalOption extends DismissalOption {
    private final String dismissalToken;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_DismissalOption(String dismissalToken) {
        if (dismissalToken == null) {
            throw new NullPointerException("Null dismissalToken");
        }
        this.dismissalToken = dismissalToken;
    }

    @Override // com.google.android.music.models.innerjam.elements.DismissalOption
    public String getDismissalToken() {
        return this.dismissalToken;
    }

    public String toString() {
        String str = this.dismissalToken;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 32);
        sb.append("DismissalOption{dismissalToken=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof DismissalOption) {
            return this.dismissalToken.equals(((DismissalOption) o).getDismissalToken());
        }
        return false;
    }

    public int hashCode() {
        return this.dismissalToken.hashCode() ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_DismissalOption$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends DismissalOption.Builder {
        private String dismissalToken;

        @Override // com.google.android.music.models.innerjam.elements.DismissalOption.Builder
        public DismissalOption.Builder setDismissalToken(String dismissalToken) {
            if (dismissalToken == null) {
                throw new NullPointerException("Null dismissalToken");
            }
            this.dismissalToken = dismissalToken;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.DismissalOption.Builder
        public DismissalOption build() {
            String concat = this.dismissalToken == null ? String.valueOf("").concat(" dismissalToken") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_DismissalOption(this.dismissalToken);
        }
    }
}
