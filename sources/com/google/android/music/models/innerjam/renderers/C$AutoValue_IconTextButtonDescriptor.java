package com.google.android.music.models.innerjam.renderers;

import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.elements.Icon;
import com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_IconTextButtonDescriptor  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_IconTextButtonDescriptor extends IconTextButtonDescriptor {
    private final String accessibilityText;
    private final int backgroundColor;
    private final List<Action> clickActions;
    private final AttributedText displayText;
    private final Icon icon;
    private final RenderContext renderContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_IconTextButtonDescriptor(RenderContext renderContext, AttributedText displayText, String accessibilityText, List<Action> clickActions, int backgroundColor, Icon icon) {
        if (renderContext == null) {
            throw new NullPointerException("Null renderContext");
        }
        this.renderContext = renderContext;
        if (displayText == null) {
            throw new NullPointerException("Null displayText");
        }
        this.displayText = displayText;
        if (accessibilityText == null) {
            throw new NullPointerException("Null accessibilityText");
        }
        this.accessibilityText = accessibilityText;
        if (clickActions == null) {
            throw new NullPointerException("Null clickActions");
        }
        this.clickActions = clickActions;
        this.backgroundColor = backgroundColor;
        if (icon == null) {
            throw new NullPointerException("Null icon");
        }
        this.icon = icon;
    }

    @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor
    public RenderContext getRenderContext() {
        return this.renderContext;
    }

    @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor
    public AttributedText getDisplayText() {
        return this.displayText;
    }

    @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor
    public String getAccessibilityText() {
        return this.accessibilityText;
    }

    @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor
    public List<Action> getClickActions() {
        return this.clickActions;
    }

    @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor
    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor
    public Icon getIcon() {
        return this.icon;
    }

    public String toString() {
        String valueOf = String.valueOf(this.renderContext);
        String valueOf2 = String.valueOf(this.displayText);
        String str = this.accessibilityText;
        String valueOf3 = String.valueOf(this.clickActions);
        int i = this.backgroundColor;
        String valueOf4 = String.valueOf(this.icon);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 125 + String.valueOf(valueOf2).length() + String.valueOf(str).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length());
        sb.append("IconTextButtonDescriptor{renderContext=");
        sb.append(valueOf);
        sb.append(", displayText=");
        sb.append(valueOf2);
        sb.append(", accessibilityText=");
        sb.append(str);
        sb.append(", clickActions=");
        sb.append(valueOf3);
        sb.append(", backgroundColor=");
        sb.append(i);
        sb.append(", icon=");
        sb.append(valueOf4);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof IconTextButtonDescriptor) {
            IconTextButtonDescriptor iconTextButtonDescriptor = (IconTextButtonDescriptor) o;
            return this.renderContext.equals(iconTextButtonDescriptor.getRenderContext()) && this.displayText.equals(iconTextButtonDescriptor.getDisplayText()) && this.accessibilityText.equals(iconTextButtonDescriptor.getAccessibilityText()) && this.clickActions.equals(iconTextButtonDescriptor.getClickActions()) && this.backgroundColor == iconTextButtonDescriptor.getBackgroundColor() && this.icon.equals(iconTextButtonDescriptor.getIcon());
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((this.renderContext.hashCode() ^ 1000003) * 1000003) ^ this.displayText.hashCode()) * 1000003) ^ this.accessibilityText.hashCode()) * 1000003) ^ this.clickActions.hashCode()) * 1000003) ^ this.backgroundColor) * 1000003) ^ this.icon.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_IconTextButtonDescriptor$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends IconTextButtonDescriptor.Builder {
        private String accessibilityText;
        private Integer backgroundColor;
        private List<Action> clickActions;
        private AttributedText displayText;
        private Icon icon;
        private RenderContext renderContext;

        @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor.Builder
        public IconTextButtonDescriptor.Builder setRenderContext(RenderContext renderContext) {
            if (renderContext == null) {
                throw new NullPointerException("Null renderContext");
            }
            this.renderContext = renderContext;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor.Builder
        public IconTextButtonDescriptor.Builder setDisplayText(AttributedText displayText) {
            if (displayText == null) {
                throw new NullPointerException("Null displayText");
            }
            this.displayText = displayText;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor.Builder
        public IconTextButtonDescriptor.Builder setAccessibilityText(String accessibilityText) {
            if (accessibilityText == null) {
                throw new NullPointerException("Null accessibilityText");
            }
            this.accessibilityText = accessibilityText;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor.Builder
        public IconTextButtonDescriptor.Builder setClickActions(List<Action> clickActions) {
            if (clickActions == null) {
                throw new NullPointerException("Null clickActions");
            }
            this.clickActions = clickActions;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor.Builder
        public IconTextButtonDescriptor.Builder setBackgroundColor(int backgroundColor) {
            this.backgroundColor = Integer.valueOf(backgroundColor);
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor.Builder
        public IconTextButtonDescriptor.Builder setIcon(Icon icon) {
            if (icon == null) {
                throw new NullPointerException("Null icon");
            }
            this.icon = icon;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor.Builder
        public IconTextButtonDescriptor build() {
            String concat = this.renderContext == null ? String.valueOf("").concat(" renderContext") : "";
            if (this.displayText == null) {
                concat = String.valueOf(concat).concat(" displayText");
            }
            if (this.accessibilityText == null) {
                concat = String.valueOf(concat).concat(" accessibilityText");
            }
            if (this.clickActions == null) {
                concat = String.valueOf(concat).concat(" clickActions");
            }
            if (this.backgroundColor == null) {
                concat = String.valueOf(concat).concat(" backgroundColor");
            }
            if (this.icon == null) {
                concat = String.valueOf(concat).concat(" icon");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_IconTextButtonDescriptor(this.renderContext, this.displayText, this.accessibilityText, this.clickActions, this.backgroundColor.intValue(), this.icon);
        }
    }
}
