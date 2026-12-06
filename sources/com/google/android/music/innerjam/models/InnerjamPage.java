package com.google.android.music.innerjam.models;

import android.os.Parcelable;
import com.google.android.music.innerjam.models.C$AutoValue_InnerjamPage;
import com.google.android.music.models.ValidationException;
import com.google.android.music.models.innerjam.renderers.TextButtonDescriptor;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class InnerjamPage implements Parcelable {
    public abstract String getA11yText();

    public abstract String getBackgroundArtUrl();

    public abstract int getBackgroundColor();

    public abstract List<InnerjamCluster> getClusterList();

    public abstract boolean getIsLandingPage();

    public abstract String getLogToken();

    public abstract String getModuleToken();

    public abstract int getPageDisplayType();

    public abstract int getPaginationActiveColor();

    public abstract int getPaginationInactiveColor();

    public abstract boolean getShowShuffleButton();

    public abstract String getSubtitle();

    public abstract int getSubtitleColor();

    public abstract List<TextButtonDescriptor> getTextButtons();

    public abstract String getTitle();

    public abstract int getTitleColor();

    public abstract int getUnderlineColor();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract InnerjamPage autoBuild();

        public abstract Builder setA11yText(String a11yText);

        public abstract Builder setBackgroundArtUrl(String backgroundArtUrl);

        public abstract Builder setBackgroundColor(int backgroundColor);

        public abstract Builder setClusterList(List<InnerjamCluster> clusterList);

        public abstract Builder setIsLandingPage(boolean isLandingPage);

        public abstract Builder setLogToken(String logToken);

        public abstract Builder setModuleToken(String moduleToken);

        public abstract Builder setPageDisplayType(int pageDisplayType);

        public abstract Builder setPaginationActiveColor(int paginationActiveColor);

        public abstract Builder setPaginationInactiveColor(int paginationInactiveColor);

        public abstract Builder setShowShuffleButton(boolean showShuffleButton);

        public abstract Builder setSubtitle(String subtitle);

        public abstract Builder setSubtitleColor(int subtitleColor);

        public abstract Builder setTextButtons(List<TextButtonDescriptor> textButtons);

        public abstract Builder setTitle(String title);

        public abstract Builder setTitleColor(int titleColor);

        public abstract Builder setUnderlineColor(int underlineColor);

        public InnerjamPage build() {
            InnerjamPage autoBuild = autoBuild();
            autoBuild.validate();
            return autoBuild;
        }
    }

    void validate() throws ValidationException {
        if (getClusterList().size() == 0) {
            throw new ValidationException("Cluster list size is 0");
        }
        for (InnerjamCluster innerjamCluster : getClusterList()) {
            if (innerjamCluster == null) {
                throw new ValidationException("Cluster is null in list");
            }
        }
    }

    public static Builder newBuilder() {
        return new C$AutoValue_InnerjamPage.Builder().setPageDisplayType(0).setTextButtons(ImmutableList.of()).setTitleColor(Integer.MAX_VALUE).setSubtitleColor(Integer.MAX_VALUE).setUnderlineColor(Integer.MAX_VALUE).setPaginationActiveColor(Integer.MAX_VALUE).setPaginationInactiveColor(Integer.MAX_VALUE).setBackgroundColor(Integer.MAX_VALUE).setShowShuffleButton(false).setIsLandingPage(false);
    }
}
