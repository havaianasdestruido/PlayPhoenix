package com.google.android.music.models.innerjam.renderers;

import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.elements.Icon;
import com.google.android.music.models.innerjam.renderers.C$AutoValue_IconTextButtonDescriptor;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import com.google.android.music.utils.ColorUtils;
import com.google.internal.play.music.innerjam.v1.renderers.IconTextButtonV1Proto;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class IconTextButtonDescriptor implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract IconTextButtonDescriptor build();

        public abstract Builder setAccessibilityText(String accessibilityText);

        public abstract Builder setBackgroundColor(int backgroundColor);

        public abstract Builder setClickActions(List<Action> clickAction);

        public abstract Builder setDisplayText(AttributedText displayText);

        public abstract Builder setIcon(Icon icon);

        public abstract Builder setRenderContext(RenderContext renderContext);
    }

    public abstract String getAccessibilityText();

    public abstract int getBackgroundColor();

    public abstract List<Action> getClickActions();

    public abstract AttributedText getDisplayText();

    public abstract Icon getIcon();

    public abstract RenderContext getRenderContext();

    public static Builder newBuilder() {
        return new C$AutoValue_IconTextButtonDescriptor.Builder();
    }

    public static IconTextButtonDescriptor fromProto(IconTextButtonV1Proto.IconTextButtonDescriptor iconTextButtonDescriptorProto) {
        return newBuilder().setRenderContext(RenderContext.fromProto(iconTextButtonDescriptorProto.getRenderContext())).setDisplayText(AttributedText.fromProto(iconTextButtonDescriptorProto.getDisplayText())).setAccessibilityText(iconTextButtonDescriptorProto.getA11YText()).setClickActions(Action.fromProtoList(iconTextButtonDescriptorProto.getClickActionsList())).setBackgroundColor(ColorUtils.getArgbColor(iconTextButtonDescriptorProto.getBackgroundColor())).setIcon(Icon.fromProto(iconTextButtonDescriptorProto.getIcon())).build();
    }
}
