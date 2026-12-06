package com.google.android.music.innerjam.models;

import android.os.Parcelable;
import com.google.android.music.innerjam.models.C$AutoValue_InnerjamDocumentModuleHeader;

/* loaded from: classes2.dex */
public abstract class InnerjamDocumentModuleHeader implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract InnerjamDocumentModuleHeader build();

        public abstract Builder setA11yText(String A11yText);

        public abstract Builder setImageUrl(String ImageUrl);

        public abstract Builder setLogToken(String LogToken);

        public abstract Builder setScrimColor(int ScrimColor);

        public abstract Builder setSubtitle(String Subtitle);

        public abstract Builder setSubtitleColor(int SubtitleColor);

        public abstract Builder setTitle(String Title);

        public abstract Builder setTitleColor(int TitleColor);

        public abstract Builder setToken(String Token);
    }

    public abstract String getA11yText();

    public abstract String getImageUrl();

    public abstract String getLogToken();

    public abstract int getScrimColor();

    public abstract String getSubtitle();

    public abstract int getSubtitleColor();

    public abstract String getTitle();

    public abstract int getTitleColor();

    public abstract String getToken();

    public static Builder newBuilder() {
        return new C$AutoValue_InnerjamDocumentModuleHeader.Builder().setTitleColor(Integer.MAX_VALUE).setSubtitleColor(Integer.MAX_VALUE).setScrimColor(Integer.MAX_VALUE);
    }
}
