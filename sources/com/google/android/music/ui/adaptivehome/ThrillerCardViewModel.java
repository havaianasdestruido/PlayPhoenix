package com.google.android.music.ui.adaptivehome;

import android.graphics.drawable.GradientDrawable;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.innerjam.models.InnerjamDocumentModuleHeader;
import com.google.android.music.innerjam.models.InnerjamPlayButton;
import com.google.android.music.utils.ColorUtils;

/* loaded from: classes2.dex */
public class ThrillerCardViewModel {
    private InnerjamDocument mInnerjamDocument;
    private InnerjamPlayButton mInnerjamPlayButton;
    private String mInnerjamVersion;
    private InnerjamDocumentModuleHeader mModuleHeader;
    private static int DEFAULT_HEADER_TITLE_COLOR = -16777216;
    private static int DEFAULT_CONTENT_TITLE_COLOR = -16777216;
    private static int DEFAULT_SCRIM_COLOR = 0;

    public String getModuleHeaderTitle() {
        InnerjamDocumentModuleHeader innerjamDocumentModuleHeader = this.mModuleHeader;
        return innerjamDocumentModuleHeader == null ? "" : innerjamDocumentModuleHeader.getTitle();
    }

    public int getModuleHeaderTitleColor() {
        InnerjamDocumentModuleHeader innerjamDocumentModuleHeader = this.mModuleHeader;
        if (innerjamDocumentModuleHeader == null || innerjamDocumentModuleHeader.getTitleColor() == Integer.MAX_VALUE) {
            return DEFAULT_HEADER_TITLE_COLOR;
        }
        return this.mModuleHeader.getTitleColor();
    }

    public String getModuleHeaderSubtitle() {
        InnerjamDocumentModuleHeader innerjamDocumentModuleHeader = this.mModuleHeader;
        return innerjamDocumentModuleHeader == null ? "" : innerjamDocumentModuleHeader.getSubtitle();
    }

    public int getModuleHeaderSubtitleColor() {
        InnerjamDocumentModuleHeader innerjamDocumentModuleHeader = this.mModuleHeader;
        if (innerjamDocumentModuleHeader == null || innerjamDocumentModuleHeader.getSubtitleColor() == Integer.MAX_VALUE) {
            return DEFAULT_HEADER_TITLE_COLOR;
        }
        return this.mModuleHeader.getSubtitleColor();
    }

    public String getContentTitle() {
        InnerjamDocument innerjamDocument = this.mInnerjamDocument;
        return innerjamDocument == null ? "" : innerjamDocument.getTitle();
    }

    public int getContentTitleColor() {
        InnerjamDocument innerjamDocument = this.mInnerjamDocument;
        if (innerjamDocument == null || innerjamDocument.getTitleColor() == Integer.MAX_VALUE) {
            return DEFAULT_CONTENT_TITLE_COLOR;
        }
        return this.mInnerjamDocument.getTitleColor();
    }

    public String getContentSubtitle() {
        InnerjamDocument innerjamDocument = this.mInnerjamDocument;
        return innerjamDocument == null ? "" : innerjamDocument.getSubtitle();
    }

    public int getContentSubtitleColor() {
        InnerjamDocument innerjamDocument = this.mInnerjamDocument;
        if (innerjamDocument == null || innerjamDocument.getSubtitleColor() == Integer.MAX_VALUE) {
            return DEFAULT_CONTENT_TITLE_COLOR;
        }
        return this.mInnerjamDocument.getSubtitleColor();
    }

    public String getContentDescription() {
        InnerjamDocument innerjamDocument = this.mInnerjamDocument;
        return innerjamDocument == null ? "" : innerjamDocument.getDescription();
    }

    public int getContentDescriptionColor() {
        InnerjamDocument innerjamDocument = this.mInnerjamDocument;
        if (innerjamDocument == null || innerjamDocument.getDescriptionColor() == Integer.MAX_VALUE) {
            return DEFAULT_CONTENT_TITLE_COLOR;
        }
        return this.mInnerjamDocument.getDescriptionColor();
    }

    public int getScrimColor() {
        InnerjamDocumentModuleHeader innerjamDocumentModuleHeader = this.mModuleHeader;
        if (innerjamDocumentModuleHeader == null || innerjamDocumentModuleHeader.getScrimColor() == Integer.MAX_VALUE) {
            return DEFAULT_SCRIM_COLOR;
        }
        return this.mModuleHeader.getScrimColor();
    }

    public InnerjamDocument getInnerjamDocument() {
        return this.mInnerjamDocument;
    }

    public InnerjamPlayButton getInnerjamPlayButton() {
        return this.mInnerjamPlayButton;
    }

    public String getInnerjamVersion() {
        return this.mInnerjamVersion;
    }

    public void setInnerjamDocument(final InnerjamDocument innerjamDocument) {
        if (checkForNewDocument(innerjamDocument)) {
            this.mInnerjamDocument = innerjamDocument;
            this.mModuleHeader = innerjamDocument.getModuleHeader();
        }
    }

    public void setInnerjamVersion(String version) {
        this.mInnerjamVersion = version;
    }

    public void setInnerjamPlayButton(final InnerjamPlayButton innerjamPlayButton) {
        this.mInnerjamPlayButton = innerjamPlayButton;
    }

    private boolean checkForNewDocument(InnerjamDocument newDocument) {
        if (newDocument == null) {
            return this.mInnerjamDocument != null;
        }
        return !newDocument.equals(this.mInnerjamDocument);
    }

    public GradientDrawable getBottomGradient(int backgroundColor) {
        if (backgroundColor != DEFAULT_SCRIM_COLOR) {
            return new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{backgroundColor, ColorUtils.setAlphaComponent(backgroundColor, 84)});
        }
        return null;
    }
}
