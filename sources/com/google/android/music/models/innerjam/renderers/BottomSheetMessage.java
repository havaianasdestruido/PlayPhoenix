package com.google.android.music.models.innerjam.renderers;

import android.os.Parcelable;
import com.google.android.music.models.innerjam.renderers.C$AutoValue_BottomSheetMessage;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import com.google.common.collect.ImmutableList;
import com.google.internal.play.music.innerjam.v1.renderers.BottomSheetMessageV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.TextButtonV1Proto;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BottomSheetMessage implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract BottomSheetMessage build();

        public abstract Builder setAllowTapOutside(boolean allowTapOutside);

        public abstract Builder setBody(AttributedText body);

        public abstract Builder setButtons(List<TextButtonDescriptor> buttons);

        public abstract Builder setTitle(AttributedText title);
    }

    public abstract boolean getAllowTapOutside();

    public abstract AttributedText getBody();

    public abstract List<TextButtonDescriptor> getButtons();

    public abstract AttributedText getTitle();

    public static Builder newBuilder() {
        return new C$AutoValue_BottomSheetMessage.Builder();
    }

    public static BottomSheetMessage fromProto(BottomSheetMessageV1Proto.BottomSheetMessage bottomSheetMessageProto) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (TextButtonV1Proto.TextButtonDescriptor textButtonDescriptor : bottomSheetMessageProto.getButtonsList()) {
            builder.add((ImmutableList.Builder) TextButtonDescriptor.fromProto(textButtonDescriptor));
        }
        return newBuilder().setTitle(AttributedText.fromProto(bottomSheetMessageProto.getTitle())).setBody(AttributedText.fromProto(bottomSheetMessageProto.getBody())).setButtons(builder.build()).setAllowTapOutside(bottomSheetMessageProto.getAllowTapOutside()).build();
    }
}
