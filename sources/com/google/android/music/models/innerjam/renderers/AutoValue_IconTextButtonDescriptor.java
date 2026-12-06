package com.google.android.music.models.innerjam.renderers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.elements.Icon;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_IconTextButtonDescriptor extends C$AutoValue_IconTextButtonDescriptor {
    public static final Parcelable.Creator<AutoValue_IconTextButtonDescriptor> CREATOR = new Parcelable.Creator<AutoValue_IconTextButtonDescriptor>() { // from class: com.google.android.music.models.innerjam.renderers.AutoValue_IconTextButtonDescriptor.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_IconTextButtonDescriptor createFromParcel(Parcel in) {
            return new AutoValue_IconTextButtonDescriptor((RenderContext) in.readParcelable(IconTextButtonDescriptor.class.getClassLoader()), (AttributedText) in.readParcelable(IconTextButtonDescriptor.class.getClassLoader()), in.readString(), in.readArrayList(IconTextButtonDescriptor.class.getClassLoader()), in.readInt(), (Icon) in.readParcelable(IconTextButtonDescriptor.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_IconTextButtonDescriptor[] newArray(int size) {
            return new AutoValue_IconTextButtonDescriptor[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_IconTextButtonDescriptor(RenderContext renderContext, AttributedText displayText, String accessibilityText, List<Action> clickActions, int backgroundColor, Icon icon) {
        super(renderContext, displayText, accessibilityText, clickActions, backgroundColor, icon);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getRenderContext(), flags);
        dest.writeParcelable(getDisplayText(), flags);
        dest.writeString(getAccessibilityText());
        dest.writeList(getClickActions());
        dest.writeInt(getBackgroundColor());
        dest.writeParcelable(getIcon(), flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
