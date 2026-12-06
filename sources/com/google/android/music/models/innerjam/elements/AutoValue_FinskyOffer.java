package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_FinskyOffer extends C$AutoValue_FinskyOffer {
    public static final Parcelable.Creator<AutoValue_FinskyOffer> CREATOR = new Parcelable.Creator<AutoValue_FinskyOffer>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_FinskyOffer.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_FinskyOffer createFromParcel(Parcel in) {
            return new AutoValue_FinskyOffer(in.readString(), in.readInt() == 0 ? in.readString() : null, in.readInt(), in.readInt(), in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_FinskyOffer[] newArray(int size) {
            return new AutoValue_FinskyOffer[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_FinskyOffer(String backendDocId, String offerId, int offerType, int docType, String fullDocId) {
        super(backendDocId, offerId, offerType, docType, fullDocId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getBackendDocId());
        if (getOfferId() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getOfferId());
        }
        dest.writeInt(getOfferType());
        dest.writeInt(getDocType());
        dest.writeString(getFullDocId());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
