package com.google.android.music.cloudclient;

import android.text.TextUtils;
import com.google.android.music.cloudclient.signup.SignupAcquireLinkDetailsTemplateJson;
import com.google.android.music.cloudclient.signup.SignupLinkDetailsTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferListWithActionButtonTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferTemplateJson;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class OffersResponseJson extends GenericJson {
    public static final int COUPON_STATUS_ALREADY_REDEEMED = 3;
    public static final int COUPON_STATUS_EXPIRED = 4;
    public static final int COUPON_STATUS_INVALID = 2;
    public static final int COUPON_STATUS_INVALID_DCB_OFFER = 9;
    public static final int COUPON_STATUS_OFFER_ONLY_AVAILABLE_FOR_NEW_USERS = 7;
    public static final int COUPON_STATUS_OK = 1;
    public static final int COUPON_STATUS_UNKNOWN_ERROR = 6;
    public static final int COUPON_STATUS_USER_NOT_ELIGIBLE = 5;
    public static final int COUPON_STATUS_USER_NOT_ELIGIBLE_FOR_FAMILY_PLAN = 8;
    @Key("gift")
    public GiftOffers giftOffers;
    @Key("countryCode")
    public String mCountryCode;
    @Key("couponStatus")
    public int mCouponStatus;
    @Key("entitlementStatus")
    private EntitlementStatusJson mEntitlementStatus;
    @Key("eTimeSecs")
    public long mNautilusExpirationTimeInSeconds;
    @Key("offerTemplate")
    public List<SignupOfferTemplateJson> mOfferTemplates;
    @Deprecated
    @Key("offers")
    public List<OfferJson> mOffers;
    @Key("offerTemplateLoggingString")
    public String offerTemplateLoggingString;

    /* loaded from: classes.dex */
    public static final class GiftMessages {
        @Key("landingPageTitle")
        public String landingPageTitle;
    }

    /* loaded from: classes.dex */
    public static final class GiftOfferDetail {
        @Key("imageRef")
        public List<ImageRefJson> images;
    }

    /* loaded from: classes.dex */
    public static final class GiftOffers {
        @Key("backendDocid")
        public String backendDocId;
    }

    public boolean isNautilusAvailable() {
        List<OfferJson> list;
        return (!this.mEntitlementStatus.isNautilusUpsellAvailable() || (list = this.mOffers) == null || list.isEmpty() || this.mOffers.get(0) == null) ? false : true;
    }

    public int getCouponStatus() {
        return this.mCouponStatus;
    }

    public SignupOfferTemplateJson getDefaultOffer() {
        List<SignupOfferTemplateJson> list = this.mOfferTemplates;
        if (list != null && !list.isEmpty() && this.mOfferTemplates.get(0) != null && this.mOfferTemplates.get(0).isValid()) {
            return this.mOfferTemplates.get(0);
        }
        return null;
    }

    public EntitlementStatusJson getEntitlementStatus() throws MissingJsonFieldException {
        EntitlementStatusJson entitlementStatusJson = this.mEntitlementStatus;
        if (entitlementStatusJson == null) {
            throw new MissingJsonFieldException("No entitlement info returned from locker.");
        }
        return entitlementStatusJson;
    }

    public SignupOfferTemplateJson getSignupOfferByTemplateId(String templatedId) {
        List<SignupOfferTemplateJson> list = this.mOfferTemplates;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (SignupOfferTemplateJson signupOfferTemplateJson : this.mOfferTemplates) {
            if (signupOfferTemplateJson.isValid() && templatedId.equals(signupOfferTemplateJson.mOfferTemplateId)) {
                return signupOfferTemplateJson;
            }
        }
        return null;
    }

    public boolean isOfferAvailable() {
        List<SignupOfferTemplateJson> list = this.mOfferTemplates;
        return (list == null || list.isEmpty() || !this.mOfferTemplates.get(0).isValid()) ? false : true;
    }

    public void keepConstructorForGiftOffers() {
        GiftOffers giftOffers = new GiftOffers();
        giftOffers.backendDocId = "booProguard";
        new GiftMessages().landingPageTitle = giftOffers.backendDocId;
    }

    public int getAcquireServiceProvider(String templateId) {
        SignupOfferTemplateJson signupOfferTemplateJson;
        SignupOfferListWithActionButtonTemplateJson signupOfferListWithActionButtonTemplateJson;
        SignupLinkDetailsTemplateJson.SignupLinkDetailsJson signupLinkDetailsJson;
        SignupAcquireLinkDetailsTemplateJson signupAcquireLinkDetailsTemplateJson;
        if (!TextUtils.isEmpty(templateId)) {
            signupOfferTemplateJson = getSignupOfferByTemplateId(templateId);
        } else if (!isOfferAvailable()) {
            signupOfferTemplateJson = null;
        } else {
            signupOfferTemplateJson = getDefaultOffer();
        }
        if (signupOfferTemplateJson != null && signupOfferTemplateJson.isValid() && signupOfferTemplateJson.mType == 6 && (signupOfferListWithActionButtonTemplateJson = signupOfferTemplateJson.mSignupOffer.mSignupOfferListWithActionButtonTemplateJson) != null && signupOfferListWithActionButtonTemplateJson.hasValidLinkDetails() && signupOfferListWithActionButtonTemplateJson.continueLink.mType == 2 && (signupLinkDetailsJson = signupOfferListWithActionButtonTemplateJson.continueLink.mLinkDetails) != null && (signupAcquireLinkDetailsTemplateJson = signupLinkDetailsJson.mAcquireLinkDetails) != null && signupAcquireLinkDetailsTemplateJson.isValid()) {
            return signupAcquireLinkDetailsTemplateJson.acquireServiceProvider;
        }
        return 0;
    }
}
