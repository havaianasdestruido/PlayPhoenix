package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.internal.play.music.innerjam.v1.elements.InnerJamIconV1Proto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_Icon extends C$AutoValue_Icon {
    public static final Parcelable.Creator<AutoValue_Icon> CREATOR = new Parcelable.Creator<AutoValue_Icon>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_Icon.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Icon createFromParcel(Parcel in) {
            return new AutoValue_Icon((InnerJamIconV1Proto.Icon.IconType) Enum.valueOf(InnerJamIconV1Proto.Icon.IconType.class, in.readString()), in.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Icon[] newArray(int size) {
            return new AutoValue_Icon[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_Icon(InnerJamIconV1Proto.Icon.IconType iconType, int color) {
        super(iconType, color);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getIconType().name());
        dest.writeInt(getColor());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
