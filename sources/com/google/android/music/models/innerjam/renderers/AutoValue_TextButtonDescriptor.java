package com.google.android.music.models.innerjam.renderers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_TextButtonDescriptor extends C$AutoValue_TextButtonDescriptor {
    public static final Parcelable.Creator<AutoValue_TextButtonDescriptor> CREATOR = new Parcelable.Creator<AutoValue_TextButtonDescriptor>() { // from class: com.google.android.music.models.innerjam.renderers.AutoValue_TextButtonDescriptor.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_TextButtonDescriptor createFromParcel(Parcel in) {
            return new AutoValue_TextButtonDescriptor((RenderContext) in.readParcelable(TextButtonDescriptor.class.getClassLoader()), (AttributedText) in.readParcelable(TextButtonDescriptor.class.getClassLoader()), in.readString(), in.readArrayList(TextButtonDescriptor.class.getClassLoader()), in.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_TextButtonDescriptor[] newArray(int size) {
            return new AutoValue_TextButtonDescriptor[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_TextButtonDescriptor(RenderContext renderContext, AttributedText displayText, String accessibilityText, List<Action> clickActions, int backgroundColor) {
        super(renderContext, displayText, accessibilityText, clickActions, backgroundColor);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getRenderContext(), flags);
        dest.writeParcelable(getDisplayText(), flags);
        dest.writeString(getAccessibilityText());
        dest.writeList(getClickActions());
        dest.writeInt(getBackgroundColor());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
