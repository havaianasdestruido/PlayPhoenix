package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_PurchaseOption extends C$AutoValue_PurchaseOption {
    public static final Parcelable.Creator<AutoValue_PurchaseOption> CREATOR = new Parcelable.Creator<AutoValue_PurchaseOption>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_PurchaseOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_PurchaseOption createFromParcel(Parcel in) {
            return new AutoValue_PurchaseOption((SubscriptionPurchaseInfo) in.readParcelable(PurchaseOption.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_PurchaseOption[] newArray(int size) {
            return new AutoValue_PurchaseOption[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_PurchaseOption(SubscriptionPurchaseInfo subscriptionPurchaseInfo) {
        super(subscriptionPurchaseInfo);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getSubscriptionPurchaseInfo(), flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
