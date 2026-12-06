package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.internal.play.music.innerjam.v1.elements.PurchaseOptionV1Proto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_SubscriptionPurchaseInfo extends C$AutoValue_SubscriptionPurchaseInfo {
    public static final Parcelable.Creator<AutoValue_SubscriptionPurchaseInfo> CREATOR = new Parcelable.Creator<AutoValue_SubscriptionPurchaseInfo>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_SubscriptionPurchaseInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_SubscriptionPurchaseInfo createFromParcel(Parcel in) {
            return new AutoValue_SubscriptionPurchaseInfo((FoplessOffer) in.readParcelable(SubscriptionPurchaseInfo.class.getClassLoader()), (FinskyOffer) in.readParcelable(SubscriptionPurchaseInfo.class.getClassLoader()), (PurchaseOptionV1Proto.AcquireServiceProvider) Enum.valueOf(PurchaseOptionV1Proto.AcquireServiceProvider.class, in.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_SubscriptionPurchaseInfo[] newArray(int size) {
            return new AutoValue_SubscriptionPurchaseInfo[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_SubscriptionPurchaseInfo(FoplessOffer foplessOffer, FinskyOffer finskyOffer, PurchaseOptionV1Proto.AcquireServiceProvider acquireServiceProvider) {
        super(foplessOffer, finskyOffer, acquireServiceProvider);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getFoplessOffer(), flags);
        dest.writeParcelable(getFinskyOffer(), flags);
        dest.writeString(getAcquireServiceProvider().name());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
