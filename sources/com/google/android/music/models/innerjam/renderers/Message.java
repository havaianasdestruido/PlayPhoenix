package com.google.android.music.models.innerjam.renderers;

import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.DismissalOption;
import com.google.android.music.models.innerjam.renderers.C$AutoValue_Message;
import com.google.internal.play.music.innerjam.v1.MessageV1Proto;

/* loaded from: classes2.dex */
public abstract class Message implements Parcelable {
    public abstract BottomSheetMessage getBottomSheetMessage();

    public abstract CompatibilityLoggingTokens getCompatibilityLoggingTokens();

    public abstract String getDismissalKey();

    public abstract DismissalOption getDismissalOption();

    public abstract RenderContext getRenderContext();

    public abstract SystemNotificationMessage getSystemNotificationMessage();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract Message autoBuild();

        public abstract Builder setBottomSheetMessage(BottomSheetMessage bottomSheetMesage);

        public abstract Builder setCompatibilityLoggingTokens(CompatibilityLoggingTokens compatibilityLoggingTokens);

        public abstract Builder setDismissalKey(String dismissalKey);

        public abstract Builder setDismissalOption(DismissalOption dismissalOption);

        public abstract Builder setRenderContext(RenderContext renderContext);

        public abstract Builder setSystemNotificationMessage(SystemNotificationMessage systemNotificationMessage);

        public Message build() {
            Message autoBuild = autoBuild();
            autoBuild.validate();
            return autoBuild;
        }
    }

    public static Builder newBuilder() {
        return new C$AutoValue_Message.Builder();
    }

    void validate() {
        int i;
        if (getBottomSheetMessage() == null) {
            i = 0;
        } else {
            i = 1;
        }
        if (getSystemNotificationMessage() != null) {
            i++;
        }
        if (i != 1) {
            StringBuilder sb = new StringBuilder(56);
            sb.append("Expected to find 1 valid message type. Found:");
            sb.append(i);
            throw new IllegalStateException(sb.toString());
        }
    }

    public static Message fromProto(MessageV1Proto.Message messageProto) {
        Builder dismissalOption = newBuilder().setRenderContext(RenderContext.fromProto(messageProto.getRenderContext())).setDismissalKey(messageProto.getDismissalKey()).setDismissalOption(DismissalOption.fromProto(messageProto.getDismissalOption()));
        MessageV1Proto.Message.RendererCase rendererCase = messageProto.getRendererCase();
        if (MessageV1Proto.Message.RendererCase.BOTTOM_SHEET_MESSAGE.equals(rendererCase)) {
            dismissalOption.setBottomSheetMessage(BottomSheetMessage.fromProto(messageProto.getBottomSheetMessage()));
        } else if (MessageV1Proto.Message.RendererCase.SYSTEM_NOTIFICATION_MESSAGE.equals(rendererCase)) {
            dismissalOption.setSystemNotificationMessage(SystemNotificationMessage.fromProto(messageProto.getSystemNotificationMessage()));
        } else {
            String valueOf = String.valueOf(rendererCase.name());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Unsupported message type: ".concat(valueOf) : new String("Unsupported message type: "));
        }
        if (messageProto.hasCompatibilityLoggingTokens()) {
            dismissalOption.setCompatibilityLoggingTokens(CompatibilityLoggingTokens.fromProto(messageProto.getCompatibilityLoggingTokens()));
        }
        return dismissalOption.build();
    }
}
