package com.google.android.music.models.innerjam.renderers;

import com.google.android.music.models.innerjam.renderers.BottomSheetMessage;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_BottomSheetMessage  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_BottomSheetMessage extends BottomSheetMessage {
    private final boolean allowTapOutside;
    private final AttributedText body;
    private final List<TextButtonDescriptor> buttons;
    private final AttributedText title;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_BottomSheetMessage(AttributedText title, AttributedText body, List<TextButtonDescriptor> buttons, boolean allowTapOutside) {
        if (title == null) {
            throw new NullPointerException("Null title");
        }
        this.title = title;
        if (body == null) {
            throw new NullPointerException("Null body");
        }
        this.body = body;
        if (buttons == null) {
            throw new NullPointerException("Null buttons");
        }
        this.buttons = buttons;
        this.allowTapOutside = allowTapOutside;
    }

    @Override // com.google.android.music.models.innerjam.renderers.BottomSheetMessage
    public AttributedText getTitle() {
        return this.title;
    }

    @Override // com.google.android.music.models.innerjam.renderers.BottomSheetMessage
    public AttributedText getBody() {
        return this.body;
    }

    @Override // com.google.android.music.models.innerjam.renderers.BottomSheetMessage
    public List<TextButtonDescriptor> getButtons() {
        return this.buttons;
    }

    @Override // com.google.android.music.models.innerjam.renderers.BottomSheetMessage
    public boolean getAllowTapOutside() {
        return this.allowTapOutside;
    }

    public String toString() {
        String valueOf = String.valueOf(this.title);
        String valueOf2 = String.valueOf(this.body);
        String valueOf3 = String.valueOf(this.buttons);
        boolean z = this.allowTapOutside;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 66 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append("BottomSheetMessage{title=");
        sb.append(valueOf);
        sb.append(", body=");
        sb.append(valueOf2);
        sb.append(", buttons=");
        sb.append(valueOf3);
        sb.append(", allowTapOutside=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof BottomSheetMessage) {
            BottomSheetMessage bottomSheetMessage = (BottomSheetMessage) o;
            return this.title.equals(bottomSheetMessage.getTitle()) && this.body.equals(bottomSheetMessage.getBody()) && this.buttons.equals(bottomSheetMessage.getButtons()) && this.allowTapOutside == bottomSheetMessage.getAllowTapOutside();
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.title.hashCode() ^ 1000003) * 1000003) ^ this.body.hashCode()) * 1000003) ^ this.buttons.hashCode()) * 1000003) ^ (this.allowTapOutside ? 1231 : 1237);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_BottomSheetMessage$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends BottomSheetMessage.Builder {
        private Boolean allowTapOutside;
        private AttributedText body;
        private List<TextButtonDescriptor> buttons;
        private AttributedText title;

        @Override // com.google.android.music.models.innerjam.renderers.BottomSheetMessage.Builder
        public BottomSheetMessage.Builder setTitle(AttributedText title) {
            if (title == null) {
                throw new NullPointerException("Null title");
            }
            this.title = title;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.BottomSheetMessage.Builder
        public BottomSheetMessage.Builder setBody(AttributedText body) {
            if (body == null) {
                throw new NullPointerException("Null body");
            }
            this.body = body;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.BottomSheetMessage.Builder
        public BottomSheetMessage.Builder setButtons(List<TextButtonDescriptor> buttons) {
            if (buttons == null) {
                throw new NullPointerException("Null buttons");
            }
            this.buttons = buttons;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.BottomSheetMessage.Builder
        public BottomSheetMessage.Builder setAllowTapOutside(boolean allowTapOutside) {
            this.allowTapOutside = Boolean.valueOf(allowTapOutside);
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.BottomSheetMessage.Builder
        public BottomSheetMessage build() {
            String concat = this.title == null ? String.valueOf("").concat(" title") : "";
            if (this.body == null) {
                concat = String.valueOf(concat).concat(" body");
            }
            if (this.buttons == null) {
                concat = String.valueOf(concat).concat(" buttons");
            }
            if (this.allowTapOutside == null) {
                concat = String.valueOf(concat).concat(" allowTapOutside");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_BottomSheetMessage(this.title, this.body, this.buttons, this.allowTapOutside.booleanValue());
        }
    }
}
