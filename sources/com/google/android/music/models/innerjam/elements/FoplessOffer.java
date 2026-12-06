package com.google.android.music.models.innerjam.elements;

import android.os.Parcelable;
import com.google.android.music.models.ValidationException;
import com.google.android.music.models.innerjam.elements.C$AutoValue_FoplessOffer;
import com.google.internal.play.music.innerjam.v1.elements.PurchaseOptionV1Proto;

/* loaded from: classes2.dex */
public abstract class FoplessOffer implements Parcelable {
    public abstract String getOfferId();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract FoplessOffer autoBuild();

        public abstract Builder setOfferId(String offerId);

        public FoplessOffer build() {
            FoplessOffer autoBuild = autoBuild();
            autoBuild.validate();
            return autoBuild;
        }
    }

    public static Builder newBuilder() {
        return new C$AutoValue_FoplessOffer.Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void validate() throws ValidationException {
        ValidationException.throwIfEmpty("Offer id", getOfferId());
    }

    public static FoplessOffer fromProto(PurchaseOptionV1Proto.FoplessOffer foplessOffer) {
        return newBuilder().setOfferId(foplessOffer.getOfferId()).build();
    }
}
