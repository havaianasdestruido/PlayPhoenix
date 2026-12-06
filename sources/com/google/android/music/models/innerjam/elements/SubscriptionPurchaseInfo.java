package com.google.android.music.models.innerjam.elements;

import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.C$AutoValue_SubscriptionPurchaseInfo;
import com.google.internal.play.music.innerjam.v1.elements.PurchaseOptionV1Proto;

/* loaded from: classes2.dex */
public abstract class SubscriptionPurchaseInfo implements Parcelable {
    public abstract PurchaseOptionV1Proto.AcquireServiceProvider getAcquireServiceProvider();

    public abstract FinskyOffer getFinskyOffer();

    public abstract FoplessOffer getFoplessOffer();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract SubscriptionPurchaseInfo autoBuild();

        public abstract Builder setAcquireServiceProvider(PurchaseOptionV1Proto.AcquireServiceProvider acquireServiceProvider);

        public abstract Builder setFinskyOffer(FinskyOffer finskyOffer);

        public abstract Builder setFoplessOffer(FoplessOffer foplessOffer);

        public SubscriptionPurchaseInfo build() {
            SubscriptionPurchaseInfo autoBuild = autoBuild();
            autoBuild.validate();
            return autoBuild;
        }
    }

    public static Builder newBuilder() {
        return new C$AutoValue_SubscriptionPurchaseInfo.Builder();
    }

    public static SubscriptionPurchaseInfo fromProto(PurchaseOptionV1Proto.SubscriptionPurchaseInfo subscriptionPurchaseInfo) {
        Builder newBuilder = newBuilder();
        PurchaseOptionV1Proto.SubscriptionPurchaseInfo.TypeCase typeCase = subscriptionPurchaseInfo.getTypeCase();
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$elements$PurchaseOptionV1Proto$SubscriptionPurchaseInfo$TypeCase[typeCase.ordinal()];
        if (i == 1) {
            newBuilder.setFoplessOffer(FoplessOffer.fromProto(subscriptionPurchaseInfo.getFoplessOffer()));
        } else if (i == 2) {
            newBuilder.setFinskyOffer(FinskyOffer.fromProto(subscriptionPurchaseInfo.getFinskyOffer()));
        } else {
            String valueOf = String.valueOf(typeCase.name());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Cannot parse unsupported sub. purchase type: ".concat(valueOf) : new String("Cannot parse unsupported sub. purchase type: "));
        }
        newBuilder.setAcquireServiceProvider(subscriptionPurchaseInfo.getAcquireServiceProvider());
        return newBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.SubscriptionPurchaseInfo$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$PurchaseOptionV1Proto$SubscriptionPurchaseInfo$TypeCase;

        static {
            int[] iArr = new int[PurchaseOptionV1Proto.SubscriptionPurchaseInfo.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$PurchaseOptionV1Proto$SubscriptionPurchaseInfo$TypeCase = iArr;
            try {
                iArr[PurchaseOptionV1Proto.SubscriptionPurchaseInfo.TypeCase.FOPLESS_OFFER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$PurchaseOptionV1Proto$SubscriptionPurchaseInfo$TypeCase[PurchaseOptionV1Proto.SubscriptionPurchaseInfo.TypeCase.FINSKY_OFFER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void validate() {
        int i;
        if (getFinskyOffer() == null) {
            i = 0;
        } else {
            i = 1;
        }
        if (getFoplessOffer() != null) {
            i++;
        }
        if (i == 0) {
            throw new IllegalStateException("No subscription purchase offer was defined");
        }
        if (i > 1) {
            throw new IllegalStateException("More than one subscription purchase offer was defined.");
        }
    }
}
