package com.google.android.music.innerjam.models;

import com.google.android.music.document.Document;
import com.google.android.music.innerjam.models.InnerjamDocument;

/* renamed from: com.google.android.music.innerjam.models.$AutoValue_InnerjamDocument  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_InnerjamDocument extends InnerjamDocument {
    private final String a11yText;
    private final int descriptionColor;
    private final String dismissalKey;
    private final Document document;
    private final float imageAspectRatio;
    private final int imageRepresentativeColor;
    private final String logToken;
    private final InnerjamDocumentModuleHeader moduleHeader;
    private final String number;
    private final int numberBackgroundColor;
    private final int numberColor;
    private final int subtitleColor;
    private final int titleColor;
    private final int titleUnderlineColor;
    private final String trackLockerId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_InnerjamDocument(Document document, int titleColor, int titleUnderlineColor, int subtitleColor, int descriptionColor, String number, int numberColor, int numberBackgroundColor, float imageAspectRatio, int imageRepresentativeColor, String a11yText, String logToken, String dismissalKey, String trackLockerId, InnerjamDocumentModuleHeader moduleHeader) {
        if (document == null) {
            throw new NullPointerException("Null document");
        }
        this.document = document;
        this.titleColor = titleColor;
        this.titleUnderlineColor = titleUnderlineColor;
        this.subtitleColor = subtitleColor;
        this.descriptionColor = descriptionColor;
        this.number = number;
        this.numberColor = numberColor;
        this.numberBackgroundColor = numberBackgroundColor;
        this.imageAspectRatio = imageAspectRatio;
        this.imageRepresentativeColor = imageRepresentativeColor;
        this.a11yText = a11yText;
        this.logToken = logToken;
        this.dismissalKey = dismissalKey;
        this.trackLockerId = trackLockerId;
        this.moduleHeader = moduleHeader;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public Document getDocument() {
        return this.document;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public int getTitleColor() {
        return this.titleColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public int getTitleUnderlineColor() {
        return this.titleUnderlineColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public int getSubtitleColor() {
        return this.subtitleColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public int getDescriptionColor() {
        return this.descriptionColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public String getNumber() {
        return this.number;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public int getNumberColor() {
        return this.numberColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public int getNumberBackgroundColor() {
        return this.numberBackgroundColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public float getImageAspectRatio() {
        return this.imageAspectRatio;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public int getImageRepresentativeColor() {
        return this.imageRepresentativeColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public String getA11yText() {
        return this.a11yText;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public String getLogToken() {
        return this.logToken;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public String getDismissalKey() {
        return this.dismissalKey;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public String getTrackLockerId() {
        return this.trackLockerId;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDocument
    public InnerjamDocumentModuleHeader getModuleHeader() {
        return this.moduleHeader;
    }

    public String toString() {
        String valueOf = String.valueOf(this.document);
        int i = this.titleColor;
        int i2 = this.titleUnderlineColor;
        int i3 = this.subtitleColor;
        int i4 = this.descriptionColor;
        String str = this.number;
        int i5 = this.numberColor;
        int i6 = this.numberBackgroundColor;
        float f = this.imageAspectRatio;
        int i7 = this.imageRepresentativeColor;
        String str2 = this.a11yText;
        String str3 = this.logToken;
        String str4 = this.dismissalKey;
        String str5 = this.trackLockerId;
        String valueOf2 = String.valueOf(this.moduleHeader);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 350 + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(valueOf2).length());
        sb.append("InnerjamDocument{document=");
        sb.append(valueOf);
        sb.append(", titleColor=");
        sb.append(i);
        sb.append(", titleUnderlineColor=");
        sb.append(i2);
        sb.append(", subtitleColor=");
        sb.append(i3);
        sb.append(", descriptionColor=");
        sb.append(i4);
        sb.append(", number=");
        sb.append(str);
        sb.append(", numberColor=");
        sb.append(i5);
        sb.append(", numberBackgroundColor=");
        sb.append(i6);
        sb.append(", imageAspectRatio=");
        sb.append(f);
        sb.append(", imageRepresentativeColor=");
        sb.append(i7);
        sb.append(", a11yText=");
        sb.append(str2);
        sb.append(", logToken=");
        sb.append(str3);
        sb.append(", dismissalKey=");
        sb.append(str4);
        sb.append(", trackLockerId=");
        sb.append(str5);
        sb.append(", moduleHeader=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (o == this) {
            return true;
        }
        if (o instanceof InnerjamDocument) {
            InnerjamDocument innerjamDocument = (InnerjamDocument) o;
            if (this.document.equals(innerjamDocument.getDocument()) && this.titleColor == innerjamDocument.getTitleColor() && this.titleUnderlineColor == innerjamDocument.getTitleUnderlineColor() && this.subtitleColor == innerjamDocument.getSubtitleColor() && this.descriptionColor == innerjamDocument.getDescriptionColor() && ((str = this.number) != null ? str.equals(innerjamDocument.getNumber()) : innerjamDocument.getNumber() == null) && this.numberColor == innerjamDocument.getNumberColor() && this.numberBackgroundColor == innerjamDocument.getNumberBackgroundColor() && Float.floatToIntBits(this.imageAspectRatio) == Float.floatToIntBits(innerjamDocument.getImageAspectRatio()) && this.imageRepresentativeColor == innerjamDocument.getImageRepresentativeColor() && ((str2 = this.a11yText) != null ? str2.equals(innerjamDocument.getA11yText()) : innerjamDocument.getA11yText() == null) && ((str3 = this.logToken) != null ? str3.equals(innerjamDocument.getLogToken()) : innerjamDocument.getLogToken() == null) && ((str4 = this.dismissalKey) != null ? str4.equals(innerjamDocument.getDismissalKey()) : innerjamDocument.getDismissalKey() == null) && ((str5 = this.trackLockerId) != null ? str5.equals(innerjamDocument.getTrackLockerId()) : innerjamDocument.getTrackLockerId() == null)) {
                InnerjamDocumentModuleHeader innerjamDocumentModuleHeader = this.moduleHeader;
                if (innerjamDocumentModuleHeader == null) {
                    if (innerjamDocument.getModuleHeader() == null) {
                        return true;
                    }
                } else if (innerjamDocumentModuleHeader.equals(innerjamDocument.getModuleHeader())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((((((this.document.hashCode() ^ 1000003) * 1000003) ^ this.titleColor) * 1000003) ^ this.titleUnderlineColor) * 1000003) ^ this.subtitleColor) * 1000003) ^ this.descriptionColor) * 1000003;
        String str = this.number;
        int hashCode2 = (((((((((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.numberColor) * 1000003) ^ this.numberBackgroundColor) * 1000003) ^ Float.floatToIntBits(this.imageAspectRatio)) * 1000003) ^ this.imageRepresentativeColor) * 1000003;
        String str2 = this.a11yText;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.logToken;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.dismissalKey;
        int hashCode5 = (hashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.trackLockerId;
        int hashCode6 = (hashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        InnerjamDocumentModuleHeader innerjamDocumentModuleHeader = this.moduleHeader;
        return hashCode6 ^ (innerjamDocumentModuleHeader != null ? innerjamDocumentModuleHeader.hashCode() : 0);
    }

    /* renamed from: com.google.android.music.innerjam.models.$AutoValue_InnerjamDocument$Builder */
    /* loaded from: classes2.dex */
    static class Builder extends InnerjamDocument.Builder {
        private String a11yText;
        private Integer descriptionColor;
        private String dismissalKey;
        private Document document;
        private Float imageAspectRatio;
        private Integer imageRepresentativeColor;
        private String logToken;
        private InnerjamDocumentModuleHeader moduleHeader;
        private String number;
        private Integer numberBackgroundColor;
        private Integer numberColor;
        private Integer subtitleColor;
        private Integer titleColor;
        private Integer titleUnderlineColor;
        private String trackLockerId;

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setDocument(Document document) {
            if (document == null) {
                throw new NullPointerException("Null document");
            }
            this.document = document;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setTitleColor(int titleColor) {
            this.titleColor = Integer.valueOf(titleColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setTitleUnderlineColor(int titleUnderlineColor) {
            this.titleUnderlineColor = Integer.valueOf(titleUnderlineColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setSubtitleColor(int subtitleColor) {
            this.subtitleColor = Integer.valueOf(subtitleColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setDescriptionColor(int descriptionColor) {
            this.descriptionColor = Integer.valueOf(descriptionColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setNumber(String number) {
            this.number = number;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setNumberColor(int numberColor) {
            this.numberColor = Integer.valueOf(numberColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setNumberBackgroundColor(int numberBackgroundColor) {
            this.numberBackgroundColor = Integer.valueOf(numberBackgroundColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setImageAspectRatio(float imageAspectRatio) {
            this.imageAspectRatio = Float.valueOf(imageAspectRatio);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setImageRepresentativeColor(int imageRepresentativeColor) {
            this.imageRepresentativeColor = Integer.valueOf(imageRepresentativeColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setA11yText(String a11yText) {
            this.a11yText = a11yText;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setLogToken(String logToken) {
            this.logToken = logToken;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setDismissalKey(String dismissalKey) {
            this.dismissalKey = dismissalKey;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setTrackLockerId(String trackLockerId) {
            this.trackLockerId = trackLockerId;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument.Builder setModuleHeader(InnerjamDocumentModuleHeader moduleHeader) {
            this.moduleHeader = moduleHeader;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDocument.Builder
        public InnerjamDocument build() {
            String concat = this.document == null ? String.valueOf("").concat(" document") : "";
            if (this.titleColor == null) {
                concat = String.valueOf(concat).concat(" titleColor");
            }
            if (this.titleUnderlineColor == null) {
                concat = String.valueOf(concat).concat(" titleUnderlineColor");
            }
            if (this.subtitleColor == null) {
                concat = String.valueOf(concat).concat(" subtitleColor");
            }
            if (this.descriptionColor == null) {
                concat = String.valueOf(concat).concat(" descriptionColor");
            }
            if (this.numberColor == null) {
                concat = String.valueOf(concat).concat(" numberColor");
            }
            if (this.numberBackgroundColor == null) {
                concat = String.valueOf(concat).concat(" numberBackgroundColor");
            }
            if (this.imageAspectRatio == null) {
                concat = String.valueOf(concat).concat(" imageAspectRatio");
            }
            if (this.imageRepresentativeColor == null) {
                concat = String.valueOf(concat).concat(" imageRepresentativeColor");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_InnerjamDocument(this.document, this.titleColor.intValue(), this.titleUnderlineColor.intValue(), this.subtitleColor.intValue(), this.descriptionColor.intValue(), this.number, this.numberColor.intValue(), this.numberBackgroundColor.intValue(), this.imageAspectRatio.floatValue(), this.imageRepresentativeColor.intValue(), this.a11yText, this.logToken, this.dismissalKey, this.trackLockerId, this.moduleHeader);
        }
    }
}
