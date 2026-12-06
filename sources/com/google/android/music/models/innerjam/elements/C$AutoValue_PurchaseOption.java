package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.PurchaseOption;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_PurchaseOption  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_PurchaseOption extends PurchaseOption {
    private final SubscriptionPurchaseInfo subscriptionPurchaseInfo;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_PurchaseOption(SubscriptionPurchaseInfo subscriptionPurchaseInfo) {
        this.subscriptionPurchaseInfo = subscriptionPurchaseInfo;
    }

    @Override // com.google.android.music.models.innerjam.elements.PurchaseOption
    public SubscriptionPurchaseInfo getSubscriptionPurchaseInfo() {
        return this.subscriptionPurchaseInfo;
    }

    public String toString() {
        String valueOf = String.valueOf(this.subscriptionPurchaseInfo);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 41);
        sb.append("PurchaseOption{subscriptionPurchaseInfo=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PurchaseOption) {
            SubscriptionPurchaseInfo subscriptionPurchaseInfo = this.subscriptionPurchaseInfo;
            SubscriptionPurchaseInfo subscriptionPurchaseInfo2 = ((PurchaseOption) o).getSubscriptionPurchaseInfo();
            return subscriptionPurchaseInfo == null ? subscriptionPurchaseInfo2 == null : subscriptionPurchaseInfo.equals(subscriptionPurchaseInfo2);
        }
        return false;
    }

    public int hashCode() {
        SubscriptionPurchaseInfo subscriptionPurchaseInfo = this.subscriptionPurchaseInfo;
        return (subscriptionPurchaseInfo == null ? 0 : subscriptionPurchaseInfo.hashCode()) ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_PurchaseOption$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends PurchaseOption.Builder {
        private SubscriptionPurchaseInfo subscriptionPurchaseInfo;

        @Override // com.google.android.music.models.innerjam.elements.PurchaseOption.Builder
        public PurchaseOption.Builder setSubscriptionPurchaseInfo(SubscriptionPurchaseInfo subscriptionPurchaseInfo) {
            this.subscriptionPurchaseInfo = subscriptionPurchaseInfo;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.PurchaseOption.Builder
        public PurchaseOption build() {
            return new AutoValue_PurchaseOption(this.subscriptionPurchaseInfo);
        }
    }
}
