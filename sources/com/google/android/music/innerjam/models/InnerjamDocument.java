package com.google.android.music.innerjam.models;

import android.os.Parcelable;
import com.google.android.music.document.Document;
import com.google.android.music.innerjam.models.C$AutoValue_InnerjamDocument;
import com.google.android.music.store.ExplicitType;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public abstract class InnerjamDocument implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract InnerjamDocument build();

        public abstract Builder setA11yText(String a11yText);

        public abstract Builder setDescriptionColor(int descriptionColor);

        public abstract Builder setDismissalKey(String dismissalKey);

        public abstract Builder setDocument(Document document);

        public abstract Builder setImageAspectRatio(float imageAspectRatio);

        public abstract Builder setImageRepresentativeColor(int imageRepresentativeColor);

        public abstract Builder setLogToken(String logToken);

        public abstract Builder setModuleHeader(InnerjamDocumentModuleHeader moduleHeader);

        public abstract Builder setNumber(String number);

        public abstract Builder setNumberBackgroundColor(int numberBackgroundColor);

        public abstract Builder setNumberColor(int numberColor);

        public abstract Builder setSubtitleColor(int subtitleColor);

        public abstract Builder setTitleColor(int titleColor);

        public abstract Builder setTitleUnderlineColor(int titleUnderlineColor);

        public abstract Builder setTrackLockerId(String trackLockerId);
    }

    public abstract String getA11yText();

    public abstract int getDescriptionColor();

    public abstract String getDismissalKey();

    public abstract Document getDocument();

    public abstract float getImageAspectRatio();

    public abstract int getImageRepresentativeColor();

    public abstract String getLogToken();

    public abstract InnerjamDocumentModuleHeader getModuleHeader();

    public abstract String getNumber();

    public abstract int getNumberBackgroundColor();

    public abstract int getNumberColor();

    public abstract int getSubtitleColor();

    public abstract int getTitleColor();

    public abstract int getTitleUnderlineColor();

    public abstract String getTrackLockerId();

    public static Builder newBuilder() {
        return new C$AutoValue_InnerjamDocument.Builder().setTitleColor(Integer.MAX_VALUE).setTitleUnderlineColor(Integer.MAX_VALUE).setSubtitleColor(Integer.MAX_VALUE).setDescriptionColor(Integer.MAX_VALUE).setNumberColor(Integer.MAX_VALUE).setNumberBackgroundColor(Integer.MAX_VALUE).setImageAspectRatio(-1.0f).setImageRepresentativeColor(Integer.MAX_VALUE);
    }

    public Document.Type getType() {
        return getDocument().getType();
    }

    public String getSituationId() {
        return getDocument().getSituationId();
    }

    public Optional<String> getRadioContentCategory() {
        return getDocument().getRadioContentCategory();
    }

    public String getTitle() {
        return getDocument().getTitle();
    }

    public String getSubtitle() {
        return getDocument().getSubTitle();
    }

    public String getDescription() {
        return getDocument().getDescription();
    }

    public String getImageUrl() {
        return getDocument().getArtUrl();
    }

    public String getCompositeSquareArtUrl() {
        return getDocument().getCompositeSquareArtUrl();
    }

    public ExplicitType getExplicitType() {
        return getDocument().getExplicitType();
    }
}
