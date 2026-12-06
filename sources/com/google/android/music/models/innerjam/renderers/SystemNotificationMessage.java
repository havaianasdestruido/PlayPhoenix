package com.google.android.music.models.innerjam.renderers;

import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.renderers.C$AutoValue_SystemNotificationMessage;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import com.google.common.collect.ImmutableList;
import com.google.internal.play.music.innerjam.v1.elements.ActionListV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.IconTextButtonV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.SystemNotificationMessageV1Proto;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class SystemNotificationMessage implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract SystemNotificationMessage build();

        public abstract Builder setBody(AttributedText body);

        public abstract Builder setBodyClickActions(List<Action> actions);

        public abstract Builder setButtons(List<IconTextButtonDescriptor> buttons);

        public abstract Builder setThumbnailImageReference(String imageReferenceUrl);

        public abstract Builder setTitle(AttributedText title);
    }

    public abstract AttributedText getBody();

    public abstract List<Action> getBodyClickActions();

    public abstract List<IconTextButtonDescriptor> getButtons();

    public abstract String getThumbnailImageReference();

    public abstract AttributedText getTitle();

    public static Builder newBuilder() {
        return new C$AutoValue_SystemNotificationMessage.Builder();
    }

    public static SystemNotificationMessage fromProto(SystemNotificationMessageV1Proto.SystemNotificationMessage systemNotificationMessageProto) {
        String str;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (IconTextButtonV1Proto.IconTextButtonDescriptor iconTextButtonDescriptor : systemNotificationMessageProto.getButtonsList()) {
            builder.add((ImmutableList.Builder) IconTextButtonDescriptor.fromProto(iconTextButtonDescriptor));
        }
        ImmutableList.Builder builder2 = new ImmutableList.Builder();
        for (ActionListV1Proto.Action action : systemNotificationMessageProto.getBodyClickActionsList()) {
            builder2.add((ImmutableList.Builder) Action.fromProto(action));
        }
        if (systemNotificationMessageProto.hasThumbnailImageReference()) {
            str = systemNotificationMessageProto.getThumbnailImageReference().getUrl();
        } else {
            str = null;
        }
        return newBuilder().setTitle(AttributedText.fromProto(systemNotificationMessageProto.getTitle())).setBody(AttributedText.fromProto(systemNotificationMessageProto.getBody())).setButtons(builder.build()).setThumbnailImageReference(str).setBodyClickActions(builder2.build()).build();
    }
}
