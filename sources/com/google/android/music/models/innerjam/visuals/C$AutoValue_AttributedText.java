package com.google.android.music.models.innerjam.visuals;

import com.google.android.music.models.innerjam.visuals.AttributedText;
import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.visuals.$AutoValue_AttributedText  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_AttributedText extends AttributedText {
    private final int color;
    private final List<AttributedTextV1Proto.TextDecoration> decorations;
    private final String text;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_AttributedText(String text, int color, List<AttributedTextV1Proto.TextDecoration> decorations) {
        if (text == null) {
            throw new NullPointerException("Null text");
        }
        this.text = text;
        this.color = color;
        this.decorations = decorations;
    }

    @Override // com.google.android.music.models.innerjam.visuals.AttributedText
    public String getText() {
        return this.text;
    }

    @Override // com.google.android.music.models.innerjam.visuals.AttributedText
    public int getColor() {
        return this.color;
    }

    @Override // com.google.android.music.models.innerjam.visuals.AttributedText
    public List<AttributedTextV1Proto.TextDecoration> getDecorations() {
        return this.decorations;
    }

    public String toString() {
        String str = this.text;
        int i = this.color;
        String valueOf = String.valueOf(this.decorations);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 54 + String.valueOf(valueOf).length());
        sb.append("AttributedText{text=");
        sb.append(str);
        sb.append(", color=");
        sb.append(i);
        sb.append(", decorations=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof AttributedText) {
            AttributedText attributedText = (AttributedText) o;
            if (this.text.equals(attributedText.getText()) && this.color == attributedText.getColor()) {
                List<AttributedTextV1Proto.TextDecoration> list = this.decorations;
                if (list == null) {
                    if (attributedText.getDecorations() == null) {
                        return true;
                    }
                } else if (list.equals(attributedText.getDecorations())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((this.text.hashCode() ^ 1000003) * 1000003) ^ this.color) * 1000003;
        List<AttributedTextV1Proto.TextDecoration> list = this.decorations;
        return hashCode ^ (list == null ? 0 : list.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.visuals.$AutoValue_AttributedText$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends AttributedText.Builder {
        private Integer color;
        private List<AttributedTextV1Proto.TextDecoration> decorations;
        private String text;

        @Override // com.google.android.music.models.innerjam.visuals.AttributedText.Builder
        public AttributedText.Builder setText(String text) {
            if (text == null) {
                throw new NullPointerException("Null text");
            }
            this.text = text;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.visuals.AttributedText.Builder
        public AttributedText.Builder setColor(int color) {
            this.color = Integer.valueOf(color);
            return this;
        }

        @Override // com.google.android.music.models.innerjam.visuals.AttributedText.Builder
        public AttributedText.Builder setDecorations(List<AttributedTextV1Proto.TextDecoration> decorations) {
            this.decorations = decorations;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.visuals.AttributedText.Builder
        public AttributedText build() {
            String concat = this.text == null ? String.valueOf("").concat(" text") : "";
            if (this.color == null) {
                concat = String.valueOf(concat).concat(" color");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_AttributedText(this.text, this.color.intValue(), this.decorations);
        }
    }
}
