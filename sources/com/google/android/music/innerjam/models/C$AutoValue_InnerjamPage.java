package com.google.android.music.innerjam.models;

import com.google.android.music.innerjam.models.InnerjamPage;
import com.google.android.music.models.innerjam.renderers.TextButtonDescriptor;
import java.util.List;

/* renamed from: com.google.android.music.innerjam.models.$AutoValue_InnerjamPage  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_InnerjamPage extends InnerjamPage {
    private final String a11yText;
    private final String backgroundArtUrl;
    private final int backgroundColor;
    private final List<InnerjamCluster> clusterList;
    private final boolean isLandingPage;
    private final String logToken;
    private final String moduleToken;
    private final int pageDisplayType;
    private final int paginationActiveColor;
    private final int paginationInactiveColor;
    private final boolean showShuffleButton;
    private final String subtitle;
    private final int subtitleColor;
    private final List<TextButtonDescriptor> textButtons;
    private final String title;
    private final int titleColor;
    private final int underlineColor;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_InnerjamPage(String logToken, String moduleToken, List<InnerjamCluster> clusterList, int pageDisplayType, String a11yText, String title, int titleColor, int underlineColor, int paginationActiveColor, int paginationInactiveColor, String subtitle, int subtitleColor, int backgroundColor, String backgroundArtUrl, boolean showShuffleButton, boolean isLandingPage, List<TextButtonDescriptor> textButtons) {
        this.logToken = logToken;
        this.moduleToken = moduleToken;
        if (clusterList == null) {
            throw new NullPointerException("Null clusterList");
        }
        this.clusterList = clusterList;
        this.pageDisplayType = pageDisplayType;
        this.a11yText = a11yText;
        this.title = title;
        this.titleColor = titleColor;
        this.underlineColor = underlineColor;
        this.paginationActiveColor = paginationActiveColor;
        this.paginationInactiveColor = paginationInactiveColor;
        this.subtitle = subtitle;
        this.subtitleColor = subtitleColor;
        this.backgroundColor = backgroundColor;
        this.backgroundArtUrl = backgroundArtUrl;
        this.showShuffleButton = showShuffleButton;
        this.isLandingPage = isLandingPage;
        if (textButtons == null) {
            throw new NullPointerException("Null textButtons");
        }
        this.textButtons = textButtons;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public String getLogToken() {
        return this.logToken;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public String getModuleToken() {
        return this.moduleToken;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public List<InnerjamCluster> getClusterList() {
        return this.clusterList;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public int getPageDisplayType() {
        return this.pageDisplayType;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public String getA11yText() {
        return this.a11yText;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public String getTitle() {
        return this.title;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public int getTitleColor() {
        return this.titleColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public int getUnderlineColor() {
        return this.underlineColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public int getPaginationActiveColor() {
        return this.paginationActiveColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public int getPaginationInactiveColor() {
        return this.paginationInactiveColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public String getSubtitle() {
        return this.subtitle;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public int getSubtitleColor() {
        return this.subtitleColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public String getBackgroundArtUrl() {
        return this.backgroundArtUrl;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public boolean getShowShuffleButton() {
        return this.showShuffleButton;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public boolean getIsLandingPage() {
        return this.isLandingPage;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamPage
    public List<TextButtonDescriptor> getTextButtons() {
        return this.textButtons;
    }

    public String toString() {
        String str = this.logToken;
        String str2 = this.moduleToken;
        String valueOf = String.valueOf(this.clusterList);
        int i = this.pageDisplayType;
        String str3 = this.a11yText;
        String str4 = this.title;
        int i2 = this.titleColor;
        int i3 = this.underlineColor;
        int i4 = this.paginationActiveColor;
        int i5 = this.paginationInactiveColor;
        String str5 = this.subtitle;
        int i6 = this.subtitleColor;
        int i7 = this.backgroundColor;
        String str6 = this.backgroundArtUrl;
        boolean z = this.showShuffleButton;
        boolean z2 = this.isLandingPage;
        String valueOf2 = String.valueOf(this.textButtons);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 369 + String.valueOf(str2).length() + String.valueOf(valueOf).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(str6).length() + String.valueOf(valueOf2).length());
        sb.append("InnerjamPage{logToken=");
        sb.append(str);
        sb.append(", moduleToken=");
        sb.append(str2);
        sb.append(", clusterList=");
        sb.append(valueOf);
        sb.append(", pageDisplayType=");
        sb.append(i);
        sb.append(", a11yText=");
        sb.append(str3);
        sb.append(", title=");
        sb.append(str4);
        sb.append(", titleColor=");
        sb.append(i2);
        sb.append(", underlineColor=");
        sb.append(i3);
        sb.append(", paginationActiveColor=");
        sb.append(i4);
        sb.append(", paginationInactiveColor=");
        sb.append(i5);
        sb.append(", subtitle=");
        sb.append(str5);
        sb.append(", subtitleColor=");
        sb.append(i6);
        sb.append(", backgroundColor=");
        sb.append(i7);
        sb.append(", backgroundArtUrl=");
        sb.append(str6);
        sb.append(", showShuffleButton=");
        sb.append(z);
        sb.append(", isLandingPage=");
        sb.append(z2);
        sb.append(", textButtons=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        String str2;
        String str3;
        String str4;
        if (o == this) {
            return true;
        }
        if (o instanceof InnerjamPage) {
            InnerjamPage innerjamPage = (InnerjamPage) o;
            String str5 = this.logToken;
            if (str5 != null ? str5.equals(innerjamPage.getLogToken()) : innerjamPage.getLogToken() == null) {
                String str6 = this.moduleToken;
                if (str6 != null ? str6.equals(innerjamPage.getModuleToken()) : innerjamPage.getModuleToken() == null) {
                    if (this.clusterList.equals(innerjamPage.getClusterList()) && this.pageDisplayType == innerjamPage.getPageDisplayType() && ((str = this.a11yText) != null ? str.equals(innerjamPage.getA11yText()) : innerjamPage.getA11yText() == null) && ((str2 = this.title) != null ? str2.equals(innerjamPage.getTitle()) : innerjamPage.getTitle() == null) && this.titleColor == innerjamPage.getTitleColor() && this.underlineColor == innerjamPage.getUnderlineColor() && this.paginationActiveColor == innerjamPage.getPaginationActiveColor() && this.paginationInactiveColor == innerjamPage.getPaginationInactiveColor() && ((str3 = this.subtitle) != null ? str3.equals(innerjamPage.getSubtitle()) : innerjamPage.getSubtitle() == null) && this.subtitleColor == innerjamPage.getSubtitleColor() && this.backgroundColor == innerjamPage.getBackgroundColor() && ((str4 = this.backgroundArtUrl) != null ? str4.equals(innerjamPage.getBackgroundArtUrl()) : innerjamPage.getBackgroundArtUrl() == null) && this.showShuffleButton == innerjamPage.getShowShuffleButton() && this.isLandingPage == innerjamPage.getIsLandingPage() && this.textButtons.equals(innerjamPage.getTextButtons())) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        String str = this.logToken;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.moduleToken;
        int hashCode2 = (((((hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003) ^ this.clusterList.hashCode()) * 1000003) ^ this.pageDisplayType) * 1000003;
        String str3 = this.a11yText;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.title;
        int hashCode4 = (((((((((hashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003) ^ this.titleColor) * 1000003) ^ this.underlineColor) * 1000003) ^ this.paginationActiveColor) * 1000003) ^ this.paginationInactiveColor) * 1000003;
        String str5 = this.subtitle;
        int hashCode5 = (((((hashCode4 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003) ^ this.subtitleColor) * 1000003) ^ this.backgroundColor) * 1000003;
        String str6 = this.backgroundArtUrl;
        return ((((((hashCode5 ^ (str6 != null ? str6.hashCode() : 0)) * 1000003) ^ (this.showShuffleButton ? 1231 : 1237)) * 1000003) ^ (this.isLandingPage ? 1231 : 1237)) * 1000003) ^ this.textButtons.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.innerjam.models.$AutoValue_InnerjamPage$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends InnerjamPage.Builder {
        private String a11yText;
        private String backgroundArtUrl;
        private Integer backgroundColor;
        private List<InnerjamCluster> clusterList;
        private Boolean isLandingPage;
        private String logToken;
        private String moduleToken;
        private Integer pageDisplayType;
        private Integer paginationActiveColor;
        private Integer paginationInactiveColor;
        private Boolean showShuffleButton;
        private String subtitle;
        private Integer subtitleColor;
        private List<TextButtonDescriptor> textButtons;
        private String title;
        private Integer titleColor;
        private Integer underlineColor;

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setLogToken(String logToken) {
            this.logToken = logToken;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setModuleToken(String moduleToken) {
            this.moduleToken = moduleToken;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setClusterList(List<InnerjamCluster> clusterList) {
            if (clusterList == null) {
                throw new NullPointerException("Null clusterList");
            }
            this.clusterList = clusterList;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setPageDisplayType(int pageDisplayType) {
            this.pageDisplayType = Integer.valueOf(pageDisplayType);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setA11yText(String a11yText) {
            this.a11yText = a11yText;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setTitleColor(int titleColor) {
            this.titleColor = Integer.valueOf(titleColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setUnderlineColor(int underlineColor) {
            this.underlineColor = Integer.valueOf(underlineColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setPaginationActiveColor(int paginationActiveColor) {
            this.paginationActiveColor = Integer.valueOf(paginationActiveColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setPaginationInactiveColor(int paginationInactiveColor) {
            this.paginationInactiveColor = Integer.valueOf(paginationInactiveColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setSubtitle(String subtitle) {
            this.subtitle = subtitle;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setSubtitleColor(int subtitleColor) {
            this.subtitleColor = Integer.valueOf(subtitleColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setBackgroundColor(int backgroundColor) {
            this.backgroundColor = Integer.valueOf(backgroundColor);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setBackgroundArtUrl(String backgroundArtUrl) {
            this.backgroundArtUrl = backgroundArtUrl;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setShowShuffleButton(boolean showShuffleButton) {
            this.showShuffleButton = Boolean.valueOf(showShuffleButton);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setIsLandingPage(boolean isLandingPage) {
            this.isLandingPage = Boolean.valueOf(isLandingPage);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        public InnerjamPage.Builder setTextButtons(List<TextButtonDescriptor> textButtons) {
            if (textButtons == null) {
                throw new NullPointerException("Null textButtons");
            }
            this.textButtons = textButtons;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamPage.Builder
        InnerjamPage autoBuild() {
            String concat = this.clusterList == null ? String.valueOf("").concat(" clusterList") : "";
            if (this.pageDisplayType == null) {
                concat = String.valueOf(concat).concat(" pageDisplayType");
            }
            if (this.titleColor == null) {
                concat = String.valueOf(concat).concat(" titleColor");
            }
            if (this.underlineColor == null) {
                concat = String.valueOf(concat).concat(" underlineColor");
            }
            if (this.paginationActiveColor == null) {
                concat = String.valueOf(concat).concat(" paginationActiveColor");
            }
            if (this.paginationInactiveColor == null) {
                concat = String.valueOf(concat).concat(" paginationInactiveColor");
            }
            if (this.subtitleColor == null) {
                concat = String.valueOf(concat).concat(" subtitleColor");
            }
            if (this.backgroundColor == null) {
                concat = String.valueOf(concat).concat(" backgroundColor");
            }
            if (this.showShuffleButton == null) {
                concat = String.valueOf(concat).concat(" showShuffleButton");
            }
            if (this.isLandingPage == null) {
                concat = String.valueOf(concat).concat(" isLandingPage");
            }
            if (this.textButtons == null) {
                concat = String.valueOf(concat).concat(" textButtons");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_InnerjamPage(this.logToken, this.moduleToken, this.clusterList, this.pageDisplayType.intValue(), this.a11yText, this.title, this.titleColor.intValue(), this.underlineColor.intValue(), this.paginationActiveColor.intValue(), this.paginationInactiveColor.intValue(), this.subtitle, this.subtitleColor.intValue(), this.backgroundColor.intValue(), this.backgroundArtUrl, this.showShuffleButton.booleanValue(), this.isLandingPage.booleanValue(), this.textButtons);
        }
    }
}
