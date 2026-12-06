package com.google.android.music.innerjam.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.renderers.RenderContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_InnerjamContextMenuItem extends C$AutoValue_InnerjamContextMenuItem {
    public static final Parcelable.Creator<AutoValue_InnerjamContextMenuItem> CREATOR = new Parcelable.Creator<AutoValue_InnerjamContextMenuItem>() { // from class: com.google.android.music.innerjam.models.AutoValue_InnerjamContextMenuItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamContextMenuItem createFromParcel(Parcel in) {
            return new AutoValue_InnerjamContextMenuItem((RenderContext) in.readParcelable(InnerjamContextMenuItem.class.getClassLoader()), in.readString(), in.readString(), (Action) in.readParcelable(InnerjamContextMenuItem.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamContextMenuItem[] newArray(int size) {
            return new AutoValue_InnerjamContextMenuItem[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_InnerjamContextMenuItem(RenderContext renderContext, String displayText, String a11yText, Action clickAction) {
        super(renderContext, displayText, a11yText, clickAction);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getRenderContext(), flags);
        dest.writeString(getDisplayText());
        dest.writeString(getA11yText());
        dest.writeParcelable(getClickAction(), flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
