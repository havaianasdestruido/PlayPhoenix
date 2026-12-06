package com.google.android.music.innerjam.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.internal.play.music.innerjam.v1.elements.PlayButtonV1Proto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_InnerjamPlayButton extends C$AutoValue_InnerjamPlayButton {
    public static final Parcelable.Creator<AutoValue_InnerjamPlayButton> CREATOR = new Parcelable.Creator<AutoValue_InnerjamPlayButton>() { // from class: com.google.android.music.innerjam.models.AutoValue_InnerjamPlayButton.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamPlayButton createFromParcel(Parcel in) {
            return new AutoValue_InnerjamPlayButton(in.readInt(), in.readInt(), in.readInt(), (PlayButtonV1Proto.PlayButtonSize) Enum.valueOf(PlayButtonV1Proto.PlayButtonSize.class, in.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamPlayButton[] newArray(int size) {
            return new AutoValue_InnerjamPlayButton[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_InnerjamPlayButton(int backgroundColor, int foregroundColor, int ringColor, PlayButtonV1Proto.PlayButtonSize size) {
        super(backgroundColor, foregroundColor, ringColor, size);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(getBackgroundColor());
        dest.writeInt(getForegroundColor());
        dest.writeInt(getRingColor());
        dest.writeString(getSize().name());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
