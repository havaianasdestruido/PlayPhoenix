package com.google.android.music.models.innerjam.renderers;

import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.renderers.SystemNotificationMessage;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import java.util.List;

/* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_SystemNotificationMessage  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_SystemNotificationMessage extends SystemNotificationMessage {
    private final AttributedText body;
    private final List<Action> bodyClickActions;
    private final List<IconTextButtonDescriptor> buttons;
    private final String thumbnailImageReference;
    private final AttributedText title;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_SystemNotificationMessage(AttributedText title, AttributedText body, List<IconTextButtonDescriptor> buttons, String thumbnailImageReference, List<Action> bodyClickActions) {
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
        this.thumbnailImageReference = thumbnailImageReference;
        if (bodyClickActions == null) {
            throw new NullPointerException("Null bodyClickActions");
        }
        this.bodyClickActions = bodyClickActions;
    }

    @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage
    public AttributedText getTitle() {
        return this.title;
    }

    @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage
    public AttributedText getBody() {
        return this.body;
    }

    @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage
    public List<IconTextButtonDescriptor> getButtons() {
        return this.buttons;
    }

    @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage
    public String getThumbnailImageReference() {
        return this.thumbnailImageReference;
    }

    @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage
    public List<Action> getBodyClickActions() {
        return this.bodyClickActions;
    }

    public String toString() {
        String valueOf = String.valueOf(this.title);
        String valueOf2 = String.valueOf(this.body);
        String valueOf3 = String.valueOf(this.buttons);
        String str = this.thumbnailImageReference;
        String valueOf4 = String.valueOf(this.bodyClickActions);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 95 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(str).length() + String.valueOf(valueOf4).length());
        sb.append("SystemNotificationMessage{title=");
        sb.append(valueOf);
        sb.append(", body=");
        sb.append(valueOf2);
        sb.append(", buttons=");
        sb.append(valueOf3);
        sb.append(", thumbnailImageReference=");
        sb.append(str);
        sb.append(", bodyClickActions=");
        sb.append(valueOf4);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        if (o == this) {
            return true;
        }
        if (o instanceof SystemNotificationMessage) {
            SystemNotificationMessage systemNotificationMessage = (SystemNotificationMessage) o;
            return this.title.equals(systemNotificationMessage.getTitle()) && this.body.equals(systemNotificationMessage.getBody()) && this.buttons.equals(systemNotificationMessage.getButtons()) && ((str = this.thumbnailImageReference) != null ? str.equals(systemNotificationMessage.getThumbnailImageReference()) : systemNotificationMessage.getThumbnailImageReference() == null) && this.bodyClickActions.equals(systemNotificationMessage.getBodyClickActions());
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((this.title.hashCode() ^ 1000003) * 1000003) ^ this.body.hashCode()) * 1000003) ^ this.buttons.hashCode()) * 1000003;
        String str = this.thumbnailImageReference;
        return ((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.bodyClickActions.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.renderers.$AutoValue_SystemNotificationMessage$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends SystemNotificationMessage.Builder {
        private AttributedText body;
        private List<Action> bodyClickActions;
        private List<IconTextButtonDescriptor> buttons;
        private String thumbnailImageReference;
        private AttributedText title;

        @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage.Builder
        public SystemNotificationMessage.Builder setTitle(AttributedText title) {
            if (title == null) {
                throw new NullPointerException("Null title");
            }
            this.title = title;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage.Builder
        public SystemNotificationMessage.Builder setBody(AttributedText body) {
            if (body == null) {
                throw new NullPointerException("Null body");
            }
            this.body = body;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage.Builder
        public SystemNotificationMessage.Builder setButtons(List<IconTextButtonDescriptor> buttons) {
            if (buttons == null) {
                throw new NullPointerException("Null buttons");
            }
            this.buttons = buttons;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage.Builder
        public SystemNotificationMessage.Builder setThumbnailImageReference(String thumbnailImageReference) {
            this.thumbnailImageReference = thumbnailImageReference;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage.Builder
        public SystemNotificationMessage.Builder setBodyClickActions(List<Action> bodyClickActions) {
            if (bodyClickActions == null) {
                throw new NullPointerException("Null bodyClickActions");
            }
            this.bodyClickActions = bodyClickActions;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.renderers.SystemNotificationMessage.Builder
        public SystemNotificationMessage build() {
            String concat = this.title == null ? String.valueOf("").concat(" title") : "";
            if (this.body == null) {
                concat = String.valueOf(concat).concat(" body");
            }
            if (this.buttons == null) {
                concat = String.valueOf(concat).concat(" buttons");
            }
            if (this.bodyClickActions == null) {
                concat = String.valueOf(concat).concat(" bodyClickActions");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_SystemNotificationMessage(this.title, this.body, this.buttons, this.thumbnailImageReference, this.bodyClickActions);
        }
    }
}
