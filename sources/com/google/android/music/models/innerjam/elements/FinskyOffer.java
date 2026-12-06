package com.google.android.music.models.innerjam.elements;

import android.os.Parcelable;
import com.google.android.music.cloudclient.signup.SignupPurchaseOfferDetailsTemplateJson;
import com.google.android.music.models.ValidationException;
import com.google.android.music.models.innerjam.elements.C$AutoValue_FinskyOffer;
import com.google.internal.play.music.innerjam.v1.elements.PurchaseOptionV1Proto;

/* loaded from: classes2.dex */
public abstract class FinskyOffer implements Parcelable {
    public abstract String getBackendDocId();

    public abstract int getDocType();

    public abstract String getFullDocId();

    public abstract String getOfferId();

    public abstract int getOfferType();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract FinskyOffer autoBuild();

        public abstract Builder setBackendDocId(String backendDocId);

        public abstract Builder setDocType(int docType);

        public abstract Builder setFullDocId(String fullDocId);

        public abstract Builder setOfferId(String offerId);

        public abstract Builder setOfferType(int offerType);

        public FinskyOffer build() {
            FinskyOffer autoBuild = autoBuild();
            autoBuild.validate();
            return autoBuild;
        }
    }

    public static Builder newBuilder() {
        return new C$AutoValue_FinskyOffer.Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void validate() {
        ValidationException.throwIfEmpty("backend doc id", getBackendDocId());
        ValidationException.throwIfEmpty("full doc id", getFullDocId());
    }

    public static FinskyOffer fromProto(PurchaseOptionV1Proto.FinskyOffer finskyOffer) {
        return newBuilder().setBackendDocId(finskyOffer.getBackendDocId()).setOfferId(finskyOffer.getOfferId()).setOfferType(finskyOffer.getOfferType()).setDocType(finskyOffer.getDocType()).setFullDocId(finskyOffer.getFullDocId()).build();
    }

    public static FinskyOffer fromSignupPurchaseOfferDetailsTemplateJson(SignupPurchaseOfferDetailsTemplateJson offerDetailsTemplateJson) {
        return newBuilder().setBackendDocId(offerDetailsTemplateJson.mDocId).setOfferId(offerDetailsTemplateJson.mOfferId).setOfferType(offerDetailsTemplateJson.mOfferType).setDocType(offerDetailsTemplateJson.mDocType).setFullDocId(offerDetailsTemplateJson.mFullDocId).build();
    }
}
