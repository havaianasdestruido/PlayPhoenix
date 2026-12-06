package com.google.android.music.models.innerjam.renderers;

import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.renderers.C$AutoValue_TextButtonDescriptor;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import com.google.android.music.utils.ColorUtils;
import com.google.internal.play.music.innerjam.v1.renderers.TextButtonV1Proto;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class TextButtonDescriptor implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract TextButtonDescriptor build();

        public abstract Builder setAccessibilityText(String accessibilityText);

        public abstract Builder setBackgroundColor(int backgroundColor);

        public abstract Builder setClickActions(List<Action> clickActions);

        public abstract Builder setDisplayText(AttributedText displayText);

        public abstract Builder setRenderContext(RenderContext renderContext);
    }

    public abstract String getAccessibilityText();

    public abstract int getBackgroundColor();

    public abstract List<Action> getClickActions();

    public abstract AttributedText getDisplayText();

    public abstract RenderContext getRenderContext();

    public static Builder newBuilder() {
        return new C$AutoValue_TextButtonDescriptor.Builder();
    }

    public static TextButtonDescriptor fromProto(TextButtonV1Proto.TextButtonDescriptor textButtonDescriptorProto) {
        return newBuilder().setRenderContext(RenderContext.fromProto(textButtonDescriptorProto.getRenderContext())).setDisplayText(AttributedText.fromProto(textButtonDescriptorProto.getDisplayText())).setAccessibilityText(textButtonDescriptorProto.getA11YText()).setClickActions(Action.fromProtoList(textButtonDescriptorProto.getClickActionsList())).setBackgroundColor(ColorUtils.getArgbColor(textButtonDescriptorProto.getBackgroundColor())).build();
    }
}
