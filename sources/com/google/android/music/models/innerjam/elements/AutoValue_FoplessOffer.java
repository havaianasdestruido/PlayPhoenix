package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_FoplessOffer extends C$AutoValue_FoplessOffer {
    public static final Parcelable.Creator<AutoValue_FoplessOffer> CREATOR = new Parcelable.Creator<AutoValue_FoplessOffer>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_FoplessOffer.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_FoplessOffer createFromParcel(Parcel in) {
            return new AutoValue_FoplessOffer(in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_FoplessOffer[] newArray(int size) {
            return new AutoValue_FoplessOffer[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_FoplessOffer(String offerId) {
        super(offerId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getOfferId());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
