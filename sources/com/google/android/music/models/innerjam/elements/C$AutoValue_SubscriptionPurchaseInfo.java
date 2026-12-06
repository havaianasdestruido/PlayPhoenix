package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.SubscriptionPurchaseInfo;
import com.google.internal.play.music.innerjam.v1.elements.PurchaseOptionV1Proto;

/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_SubscriptionPurchaseInfo  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_SubscriptionPurchaseInfo extends SubscriptionPurchaseInfo {
    private final PurchaseOptionV1Proto.AcquireServiceProvider acquireServiceProvider;
    private final FinskyOffer finskyOffer;
    private final FoplessOffer foplessOffer;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_SubscriptionPurchaseInfo(FoplessOffer foplessOffer, FinskyOffer finskyOffer, PurchaseOptionV1Proto.AcquireServiceProvider acquireServiceProvider) {
        this.foplessOffer = foplessOffer;
        this.finskyOffer = finskyOffer;
        if (acquireServiceProvider == null) {
            throw new NullPointerException("Null acquireServiceProvider");
        }
        this.acquireServiceProvider = acquireServiceProvider;
    }

    @Override // com.google.android.music.models.innerjam.elements.SubscriptionPurchaseInfo
    public FoplessOffer getFoplessOffer() {
        return this.foplessOffer;
    }

    @Override // com.google.android.music.models.innerjam.elements.SubscriptionPurchaseInfo
    public FinskyOffer getFinskyOffer() {
        return this.finskyOffer;
    }

    @Override // com.google.android.music.models.innerjam.elements.SubscriptionPurchaseInfo
    public PurchaseOptionV1Proto.AcquireServiceProvider getAcquireServiceProvider() {
        return this.acquireServiceProvider;
    }

    public String toString() {
        String valueOf = String.valueOf(this.foplessOffer);
        String valueOf2 = String.valueOf(this.finskyOffer);
        String valueOf3 = String.valueOf(this.acquireServiceProvider);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 78 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append("SubscriptionPurchaseInfo{foplessOffer=");
        sb.append(valueOf);
        sb.append(", finskyOffer=");
        sb.append(valueOf2);
        sb.append(", acquireServiceProvider=");
        sb.append(valueOf3);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubscriptionPurchaseInfo) {
            SubscriptionPurchaseInfo subscriptionPurchaseInfo = (SubscriptionPurchaseInfo) o;
            FoplessOffer foplessOffer = this.foplessOffer;
            if (foplessOffer != null ? foplessOffer.equals(subscriptionPurchaseInfo.getFoplessOffer()) : subscriptionPurchaseInfo.getFoplessOffer() == null) {
                FinskyOffer finskyOffer = this.finskyOffer;
                if (finskyOffer != null ? finskyOffer.equals(subscriptionPurchaseInfo.getFinskyOffer()) : subscriptionPurchaseInfo.getFinskyOffer() == null) {
                    if (this.acquireServiceProvider.equals(subscriptionPurchaseInfo.getAcquireServiceProvider())) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        FoplessOffer foplessOffer = this.foplessOffer;
        int hashCode = ((foplessOffer == null ? 0 : foplessOffer.hashCode()) ^ 1000003) * 1000003;
        FinskyOffer finskyOffer = this.finskyOffer;
        return ((hashCode ^ (finskyOffer != null ? finskyOffer.hashCode() : 0)) * 1000003) ^ this.acquireServiceProvider.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_SubscriptionPurchaseInfo$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends SubscriptionPurchaseInfo.Builder {
        private PurchaseOptionV1Proto.AcquireServiceProvider acquireServiceProvider;
        private FinskyOffer finskyOffer;
        private FoplessOffer foplessOffer;

        @Override // com.google.android.music.models.innerjam.elements.SubscriptionPurchaseInfo.Builder
        public SubscriptionPurchaseInfo.Builder setFoplessOffer(FoplessOffer foplessOffer) {
            this.foplessOffer = foplessOffer;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.SubscriptionPurchaseInfo.Builder
        public SubscriptionPurchaseInfo.Builder setFinskyOffer(FinskyOffer finskyOffer) {
            this.finskyOffer = finskyOffer;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.SubscriptionPurchaseInfo.Builder
        public SubscriptionPurchaseInfo.Builder setAcquireServiceProvider(PurchaseOptionV1Proto.AcquireServiceProvider acquireServiceProvider) {
            if (acquireServiceProvider == null) {
                throw new NullPointerException("Null acquireServiceProvider");
            }
            this.acquireServiceProvider = acquireServiceProvider;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.SubscriptionPurchaseInfo.Builder
        SubscriptionPurchaseInfo autoBuild() {
            String concat = this.acquireServiceProvider == null ? String.valueOf("").concat(" acquireServiceProvider") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_SubscriptionPurchaseInfo(this.foplessOffer, this.finskyOffer, this.acquireServiceProvider);
        }
    }
}
