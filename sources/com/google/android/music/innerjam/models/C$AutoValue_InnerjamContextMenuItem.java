package com.google.android.music.innerjam.models;

import com.google.android.music.innerjam.models.InnerjamContextMenuItem;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.renderers.RenderContext;

/* renamed from: com.google.android.music.innerjam.models.$AutoValue_InnerjamContextMenuItem  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_InnerjamContextMenuItem extends InnerjamContextMenuItem {
    private final String a11yText;
    private final Action clickAction;
    private final String displayText;
    private final RenderContext renderContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_InnerjamContextMenuItem(RenderContext renderContext, String displayText, String a11yText, Action clickAction) {
        if (renderContext == null) {
            throw new NullPointerException("Null renderContext");
        }
        this.renderContext = renderContext;
        if (displayText == null) {
            throw new NullPointerException("Null displayText");
        }
        this.displayText = displayText;
        if (a11yText == null) {
            throw new NullPointerException("Null a11yText");
        }
        this.a11yText = a11yText;
        if (clickAction == null) {
            throw new NullPointerException("Null clickAction");
        }
        this.clickAction = clickAction;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamContextMenuItem
    public RenderContext getRenderContext() {
        return this.renderContext;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamContextMenuItem
    public String getDisplayText() {
        return this.displayText;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamContextMenuItem
    public String getA11yText() {
        return this.a11yText;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamContextMenuItem
    public Action getClickAction() {
        return this.clickAction;
    }

    public String toString() {
        String valueOf = String.valueOf(this.renderContext);
        String str = this.displayText;
        String str2 = this.a11yText;
        String valueOf2 = String.valueOf(this.clickAction);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 78 + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(valueOf2).length());
        sb.append("InnerjamContextMenuItem{renderContext=");
        sb.append(valueOf);
        sb.append(", displayText=");
        sb.append(str);
        sb.append(", a11yText=");
        sb.append(str2);
        sb.append(", clickAction=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof InnerjamContextMenuItem) {
            InnerjamContextMenuItem innerjamContextMenuItem = (InnerjamContextMenuItem) o;
            return this.renderContext.equals(innerjamContextMenuItem.getRenderContext()) && this.displayText.equals(innerjamContextMenuItem.getDisplayText()) && this.a11yText.equals(innerjamContextMenuItem.getA11yText()) && this.clickAction.equals(innerjamContextMenuItem.getClickAction());
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.renderContext.hashCode() ^ 1000003) * 1000003) ^ this.displayText.hashCode()) * 1000003) ^ this.a11yText.hashCode()) * 1000003) ^ this.clickAction.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.innerjam.models.$AutoValue_InnerjamContextMenuItem$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends InnerjamContextMenuItem.Builder {
        private String a11yText;
        private Action clickAction;
        private String displayText;
        private RenderContext renderContext;

        @Override // com.google.android.music.innerjam.models.InnerjamContextMenuItem.Builder
        public InnerjamContextMenuItem.Builder setRenderContext(RenderContext renderContext) {
            if (renderContext == null) {
                throw new NullPointerException("Null renderContext");
            }
            this.renderContext = renderContext;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamContextMenuItem.Builder
        public InnerjamContextMenuItem.Builder setDisplayText(String displayText) {
            if (displayText == null) {
                throw new NullPointerException("Null displayText");
            }
            this.displayText = displayText;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamContextMenuItem.Builder
        public InnerjamContextMenuItem.Builder setA11yText(String a11yText) {
            if (a11yText == null) {
                throw new NullPointerException("Null a11yText");
            }
            this.a11yText = a11yText;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamContextMenuItem.Builder
        public InnerjamContextMenuItem.Builder setClickAction(Action clickAction) {
            if (clickAction == null) {
                throw new NullPointerException("Null clickAction");
            }
            this.clickAction = clickAction;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamContextMenuItem.Builder
        InnerjamContextMenuItem autoBuild() {
            String concat = this.renderContext == null ? String.valueOf("").concat(" renderContext") : "";
            if (this.displayText == null) {
                concat = String.valueOf(concat).concat(" displayText");
            }
            if (this.a11yText == null) {
                concat = String.valueOf(concat).concat(" a11yText");
            }
            if (this.clickAction == null) {
                concat = String.valueOf(concat).concat(" clickAction");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_InnerjamContextMenuItem(this.renderContext, this.displayText, this.a11yText, this.clickAction);
        }
    }
}
