package com.google.android.music.models.innerjam.visuals;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.Action;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_ActionableText extends C$AutoValue_ActionableText {
    public static final Parcelable.Creator<AutoValue_ActionableText> CREATOR = new Parcelable.Creator<AutoValue_ActionableText>() { // from class: com.google.android.music.models.innerjam.visuals.AutoValue_ActionableText.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ActionableText createFromParcel(Parcel in) {
            return new AutoValue_ActionableText((AttributedText) in.readParcelable(ActionableText.class.getClassLoader()), (Action) in.readParcelable(ActionableText.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ActionableText[] newArray(int size) {
            return new AutoValue_ActionableText[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ActionableText(AttributedText attributedText, Action action) {
        super(attributedText, action);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(attributedText(), flags);
        dest.writeParcelable(action(), flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
