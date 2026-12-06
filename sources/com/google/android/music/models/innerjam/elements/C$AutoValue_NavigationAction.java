package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.NavigationAction;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_NavigationAction  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_NavigationAction extends NavigationAction {
    private final String moduleToken;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_NavigationAction(String moduleToken) {
        this.moduleToken = moduleToken;
    }

    @Override // com.google.android.music.models.innerjam.elements.NavigationAction
    public String getModuleToken() {
        return this.moduleToken;
    }

    public String toString() {
        String str = this.moduleToken;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 30);
        sb.append("NavigationAction{moduleToken=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof NavigationAction) {
            String str = this.moduleToken;
            String moduleToken = ((NavigationAction) o).getModuleToken();
            return str == null ? moduleToken == null : str.equals(moduleToken);
        }
        return false;
    }

    public int hashCode() {
        String str = this.moduleToken;
        return (str == null ? 0 : str.hashCode()) ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_NavigationAction$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends NavigationAction.Builder {
        private String moduleToken;

        @Override // com.google.android.music.models.innerjam.elements.NavigationAction.Builder
        public NavigationAction.Builder setModuleToken(String moduleToken) {
            this.moduleToken = moduleToken;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.NavigationAction.Builder
        public NavigationAction build() {
            return new AutoValue_NavigationAction(this.moduleToken);
        }
    }
}
