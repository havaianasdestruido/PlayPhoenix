package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_DismissalOption extends C$AutoValue_DismissalOption {
    public static final Parcelable.Creator<AutoValue_DismissalOption> CREATOR = new Parcelable.Creator<AutoValue_DismissalOption>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_DismissalOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_DismissalOption createFromParcel(Parcel in) {
            return new AutoValue_DismissalOption(in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_DismissalOption[] newArray(int size) {
            return new AutoValue_DismissalOption[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_DismissalOption(String dismissalToken) {
        super(dismissalToken);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getDismissalToken());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
