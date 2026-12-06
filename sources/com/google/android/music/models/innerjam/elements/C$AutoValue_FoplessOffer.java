package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.FoplessOffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_FoplessOffer  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_FoplessOffer extends FoplessOffer {
    private final String offerId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_FoplessOffer(String offerId) {
        if (offerId == null) {
            throw new NullPointerException("Null offerId");
        }
        this.offerId = offerId;
    }

    @Override // com.google.android.music.models.innerjam.elements.FoplessOffer
    public String getOfferId() {
        return this.offerId;
    }

    public String toString() {
        String str = this.offerId;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
        sb.append("FoplessOffer{offerId=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof FoplessOffer) {
            return this.offerId.equals(((FoplessOffer) o).getOfferId());
        }
        return false;
    }

    public int hashCode() {
        return this.offerId.hashCode() ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_FoplessOffer$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends FoplessOffer.Builder {
        private String offerId;

        @Override // com.google.android.music.models.innerjam.elements.FoplessOffer.Builder
        public FoplessOffer.Builder setOfferId(String offerId) {
            if (offerId == null) {
                throw new NullPointerException("Null offerId");
            }
            this.offerId = offerId;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.FoplessOffer.Builder
        FoplessOffer autoBuild() {
            String concat = this.offerId == null ? String.valueOf("").concat(" offerId") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_FoplessOffer(this.offerId);
        }
    }
}
