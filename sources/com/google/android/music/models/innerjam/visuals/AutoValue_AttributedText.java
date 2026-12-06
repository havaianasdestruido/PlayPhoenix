package com.google.android.music.models.innerjam.visuals;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_AttributedText extends C$AutoValue_AttributedText {
    public static final Parcelable.Creator<AutoValue_AttributedText> CREATOR = new Parcelable.Creator<AutoValue_AttributedText>() { // from class: com.google.android.music.models.innerjam.visuals.AutoValue_AttributedText.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_AttributedText createFromParcel(Parcel in) {
            return new AutoValue_AttributedText(in.readString(), in.readInt(), in.readArrayList(AttributedText.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_AttributedText[] newArray(int size) {
            return new AutoValue_AttributedText[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_AttributedText(String text, int color, List<AttributedTextV1Proto.TextDecoration> decorations) {
        super(text, color, decorations);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getText());
        dest.writeInt(getColor());
        dest.writeList(getDecorations());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
