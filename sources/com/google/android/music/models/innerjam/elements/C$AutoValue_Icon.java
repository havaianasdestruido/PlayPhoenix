package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.Icon;
import com.google.internal.play.music.innerjam.v1.elements.InnerJamIconV1Proto;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_Icon  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_Icon extends Icon {
    private final int color;
    private final InnerJamIconV1Proto.Icon.IconType iconType;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_Icon(InnerJamIconV1Proto.Icon.IconType iconType, int color) {
        if (iconType == null) {
            throw new NullPointerException("Null iconType");
        }
        this.iconType = iconType;
        this.color = color;
    }

    @Override // com.google.android.music.models.innerjam.elements.Icon
    public InnerJamIconV1Proto.Icon.IconType getIconType() {
        return this.iconType;
    }

    @Override // com.google.android.music.models.innerjam.elements.Icon
    public int getColor() {
        return this.color;
    }

    public String toString() {
        String valueOf = String.valueOf(this.iconType);
        int i = this.color;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
        sb.append("Icon{iconType=");
        sb.append(valueOf);
        sb.append(", color=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Icon) {
            Icon icon = (Icon) o;
            return this.iconType.equals(icon.getIconType()) && this.color == icon.getColor();
        }
        return false;
    }

    public int hashCode() {
        return ((this.iconType.hashCode() ^ 1000003) * 1000003) ^ this.color;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_Icon$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends Icon.Builder {
        private Integer color;
        private InnerJamIconV1Proto.Icon.IconType iconType;

        @Override // com.google.android.music.models.innerjam.elements.Icon.Builder
        public Icon.Builder setIconType(InnerJamIconV1Proto.Icon.IconType iconType) {
            if (iconType == null) {
                throw new NullPointerException("Null iconType");
            }
            this.iconType = iconType;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.Icon.Builder
        public Icon.Builder setColor(int color) {
            this.color = Integer.valueOf(color);
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.Icon.Builder
        public Icon build() {
            String concat = this.iconType == null ? String.valueOf("").concat(" iconType") : "";
            if (this.color == null) {
                concat = String.valueOf(concat).concat(" color");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_Icon(this.iconType, this.color.intValue());
        }
    }
}
