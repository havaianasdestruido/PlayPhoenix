package com.google.android.music.innerjam.models;

import com.google.android.music.innerjam.models.InnerjamScreen;
import java.util.List;

/* loaded from: classes2.dex */
final class AutoValue_InnerjamScreen extends InnerjamScreen {
    private final int initialPageIndex;
    private final boolean isStale;
    private final List<InnerjamPage> pageList;
    private final String version;

    private AutoValue_InnerjamScreen(List<InnerjamPage> pageList, int initialPageIndex, boolean isStale, String version) {
        this.pageList = pageList;
        this.initialPageIndex = initialPageIndex;
        this.isStale = isStale;
        this.version = version;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamScreen
    public List<InnerjamPage> getPageList() {
        return this.pageList;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamScreen
    public int getInitialPageIndex() {
        return this.initialPageIndex;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamScreen
    public boolean getIsStale() {
        return this.isStale;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamScreen
    public String getVersion() {
        return this.version;
    }

    public String toString() {
        String valueOf = String.valueOf(this.pageList);
        int i = this.initialPageIndex;
        boolean z = this.isStale;
        String str = this.version;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 80 + String.valueOf(str).length());
        sb.append("InnerjamScreen{pageList=");
        sb.append(valueOf);
        sb.append(", initialPageIndex=");
        sb.append(i);
        sb.append(", isStale=");
        sb.append(z);
        sb.append(", version=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof InnerjamScreen) {
            InnerjamScreen innerjamScreen = (InnerjamScreen) o;
            return this.pageList.equals(innerjamScreen.getPageList()) && this.initialPageIndex == innerjamScreen.getInitialPageIndex() && this.isStale == innerjamScreen.getIsStale() && this.version.equals(innerjamScreen.getVersion());
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.pageList.hashCode() ^ 1000003) * 1000003) ^ this.initialPageIndex) * 1000003) ^ (this.isStale ? 1231 : 1237)) * 1000003) ^ this.version.hashCode();
    }

    /* loaded from: classes2.dex */
    static final class Builder extends InnerjamScreen.Builder {
        private Integer initialPageIndex;
        private Boolean isStale;
        private List<InnerjamPage> pageList;
        private String version;

        @Override // com.google.android.music.innerjam.models.InnerjamScreen.Builder
        public InnerjamScreen.Builder setPageList(List<InnerjamPage> pageList) {
            if (pageList == null) {
                throw new NullPointerException("Null pageList");
            }
            this.pageList = pageList;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamScreen.Builder
        public InnerjamScreen.Builder setInitialPageIndex(int initialPageIndex) {
            this.initialPageIndex = Integer.valueOf(initialPageIndex);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamScreen.Builder
        public InnerjamScreen.Builder setIsStale(boolean isStale) {
            this.isStale = Boolean.valueOf(isStale);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamScreen.Builder
        public InnerjamScreen.Builder setVersion(String version) {
            if (version == null) {
                throw new NullPointerException("Null version");
            }
            this.version = version;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamScreen.Builder
        public InnerjamScreen build() {
            String concat = this.pageList == null ? String.valueOf("").concat(" pageList") : "";
            if (this.initialPageIndex == null) {
                concat = String.valueOf(concat).concat(" initialPageIndex");
            }
            if (this.isStale == null) {
                concat = String.valueOf(concat).concat(" isStale");
            }
            if (this.version == null) {
                concat = String.valueOf(concat).concat(" version");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_InnerjamScreen(this.pageList, this.initialPageIndex.intValue(), this.isStale.booleanValue(), this.version);
        }
    }
}
