package com.google.android.music.ui.adaptivehome;

import android.content.Context;
import com.google.android.music.innerjam.models.InnerjamPage;

/* loaded from: classes2.dex */
public class AdaptiveHomeSpacerViewModel {
    private final Context mContext;
    private InnerjamPage mInnerjamPage;

    public AdaptiveHomeSpacerViewModel(Context context) {
        this.mContext = context;
    }

    public String getPageTitle() {
        InnerjamPage innerjamPage = this.mInnerjamPage;
        return innerjamPage == null ? "" : innerjamPage.getTitle();
    }

    public String getPageSubtitle() {
        InnerjamPage innerjamPage = this.mInnerjamPage;
        return innerjamPage == null ? "" : innerjamPage.getSubtitle();
    }

    public int getPageTitleColor() {
        InnerjamPage innerjamPage = this.mInnerjamPage;
        if (innerjamPage != null && innerjamPage.getTitleColor() != Integer.MAX_VALUE) {
            return this.mInnerjamPage.getTitleColor();
        }
        return -16777216;
    }

    public int getPageSubtitleColor() {
        InnerjamPage innerjamPage = this.mInnerjamPage;
        if (innerjamPage != null && innerjamPage.getSubtitleColor() != Integer.MAX_VALUE) {
            return this.mInnerjamPage.getSubtitleColor();
        }
        return -16777216;
    }

    public int getUnderlineColor() {
        InnerjamPage innerjamPage = this.mInnerjamPage;
        if (innerjamPage != null && innerjamPage.getUnderlineColor() != Integer.MAX_VALUE) {
            return this.mInnerjamPage.getUnderlineColor();
        }
        return -16777216;
    }

    public String getA11yText() {
        InnerjamPage innerjamPage = this.mInnerjamPage;
        return innerjamPage == null ? "" : innerjamPage.getA11yText();
    }

    public boolean getShuffleButtonVisible() {
        InnerjamPage innerjamPage = this.mInnerjamPage;
        if (innerjamPage == null) {
            return false;
        }
        return innerjamPage.getShowShuffleButton();
    }

    public void setInnerjamPage(final InnerjamPage innerjamPage) {
        if (checkForNewPage(innerjamPage)) {
            this.mInnerjamPage = innerjamPage;
        }
    }

    private boolean checkForNewPage(InnerjamPage newPage) {
        if (newPage == null) {
            return this.mInnerjamPage != null;
        }
        return !newPage.equals(this.mInnerjamPage);
    }
}
