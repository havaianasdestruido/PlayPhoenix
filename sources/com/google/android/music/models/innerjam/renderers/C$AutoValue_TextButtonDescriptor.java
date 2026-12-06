package com.google.android.music.models.innerjam.renderers;

import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.renderers.TextButtonDescriptor;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import java.util.List;

/* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_TextButtonDescriptor  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_TextButtonDescriptor extends TextButtonDescriptor {
    private final String accessibilityText;
    private final int backgroundColor;
    private final List<Action> clickActions;
    private final AttributedText displayText;
    private final RenderContext renderContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_TextButtonDescriptor(RenderContext renderContext, AttributedText displayText, String accessibilityText, List<Action> clickActions, int backgroundColor) {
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
    }

    @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor
    public RenderContext getRenderContext() {
        return this.renderContext;
    }

    @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor
    public AttributedText getDisplayText() {
        return this.displayText;
    }

    @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor
    public String getAccessibilityText() {
        return this.accessibilityText;
    }

    @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor
    public List<Action> getClickActions() {
        return this.clickActions;
    }

    @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor
    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public String toString() {
        String valueOf = String.valueOf(this.renderContext);
        String valueOf2 = String.valueOf(this.displayText);
        String str = this.accessibilityText;
        String valueOf3 = String.valueOf(this.clickActions);
        int i = this.backgroundColor;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 114 + String.valueOf(valueOf2).length() + String.valueOf(str).length() + String.valueOf(valueOf3).length());
        sb.append("TextButtonDescriptor{renderContext=");
        sb.append(valueOf);
        sb.append(", displayText=");
        sb.append(valueOf2);
        sb.append(", accessibilityText=");
        sb.append(str);
        sb.append(", clickActions=");
        sb.append(valueOf3);
        sb.append(", backgroundColor=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof TextButtonDescriptor) {
            TextButtonDescriptor textButtonDescriptor = (TextButtonDescriptor) o;
            return this.renderContext.equals(textButtonDescriptor.getRenderContext()) && this.displayText.equals(textButtonDescriptor.getDisplayText()) && this.accessibilityText.equals(textButtonDescriptor.getAccessibilityText()) && this.clickActions.equals(textButtonDescriptor.getClickActions()) && this.backgroundColor == textButtonDescriptor.getBackgroundColor();
        }
        return false;
    }

    public int hashCode() {
        return ((((((((this.renderContext.hashCode() ^ 1000003) * 1000003) ^ this.displayText.hashCode()) * 1000003) ^ this.accessibilityText.hashCode()) * 1000003) ^ this.clickActions.hashCode()) * 1000003) ^ this.backgroundColor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_TextButtonDescriptor$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends TextButtonDescriptor.Builder {
        private String accessibilityText;
        private Integer backgroundColor;
        private List<Action> clickActions;
        private AttributedText displayText;
        private RenderContext renderContext;

        @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor.Builder
        public TextButtonDescriptor.Builder setRenderContext(RenderContext renderContext) {
            if (renderContext == null) {
                throw new NullPointerException("Null renderContext");
            }
            this.renderContext = renderContext;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor.Builder
        public TextButtonDescriptor.Builder setDisplayText(AttributedText displayText) {
            if (displayText == null) {
                throw new NullPointerException("Null displayText");
            }
            this.displayText = displayText;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor.Builder
        public TextButtonDescriptor.Builder setAccessibilityText(String accessibilityText) {
            if (accessibilityText == null) {
                throw new NullPointerException("Null accessibilityText");
            }
            this.accessibilityText = accessibilityText;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor.Builder
        public TextButtonDescriptor.Builder setClickActions(List<Action> clickActions) {
            if (clickActions == null) {
                throw new NullPointerException("Null clickActions");
            }
            this.clickActions = clickActions;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor.Builder
        public TextButtonDescriptor.Builder setBackgroundColor(int backgroundColor) {
            this.backgroundColor = Integer.valueOf(backgroundColor);
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.TextButtonDescriptor.Builder
        public TextButtonDescriptor build() {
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
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_TextButtonDescriptor(this.renderContext, this.displayText, this.accessibilityText, this.clickActions, this.backgroundColor.intValue());
        }
    }
}
