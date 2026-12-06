package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
final class AutoValue_StartFeedback extends C$AutoValue_StartFeedback {
    public static final Parcelable.Creator<AutoValue_StartFeedback> CREATOR = new Parcelable.Creator<AutoValue_StartFeedback>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_StartFeedback.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_StartFeedback createFromParcel(Parcel in) {
            return new AutoValue_StartFeedback(in.readString(), in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_StartFeedback[] newArray(int size) {
            return new AutoValue_StartFeedback[size];
        }
    };

    AutoValue_StartFeedback(String categoryTag, String defaultDescription) {
        super(categoryTag, defaultDescription);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getCategoryTag());
        dest.writeString(getDefaultDescription());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
