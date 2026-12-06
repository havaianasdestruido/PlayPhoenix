package com.google.android.music.models.innerjam.visuals;

import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.visuals.ActionableText;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.visuals.$AutoValue_ActionableText  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_ActionableText extends ActionableText {
    private final Action action;
    private final AttributedText attributedText;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_ActionableText(AttributedText attributedText, Action action) {
        if (attributedText == null) {
            throw new NullPointerException("Null attributedText");
        }
        this.attributedText = attributedText;
        this.action = action;
    }

    @Override // com.google.android.music.models.innerjam.visuals.ActionableText
    public AttributedText attributedText() {
        return this.attributedText;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.models.innerjam.visuals.ActionableText
    public Action action() {
        return this.action;
    }

    public String toString() {
        String valueOf = String.valueOf(this.attributedText);
        String valueOf2 = String.valueOf(this.action);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 40 + String.valueOf(valueOf2).length());
        sb.append("ActionableText{attributedText=");
        sb.append(valueOf);
        sb.append(", action=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ActionableText) {
            ActionableText actionableText = (ActionableText) o;
            if (this.attributedText.equals(actionableText.attributedText())) {
                Action action = this.action;
                if (action == null) {
                    if (actionableText.action() == null) {
                        return true;
                    }
                } else if (action.equals(actionableText.action())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.attributedText.hashCode() ^ 1000003) * 1000003;
        Action action = this.action;
        return hashCode ^ (action == null ? 0 : action.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.visuals.$AutoValue_ActionableText$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends ActionableText.Builder {
        private Action action;
        private AttributedText attributedText;

        @Override // com.google.android.music.models.innerjam.visuals.ActionableText.Builder
        public ActionableText.Builder setAttributedText(AttributedText attributedText) {
            if (attributedText == null) {
                throw new NullPointerException("Null attributedText");
            }
            this.attributedText = attributedText;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.visuals.ActionableText.Builder
        public ActionableText.Builder setAction(Action action) {
            this.action = action;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.visuals.ActionableText.Builder
        public ActionableText build() {
            String concat = this.attributedText == null ? String.valueOf("").concat(" attributedText") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ActionableText(this.attributedText, this.action);
        }
    }
}
