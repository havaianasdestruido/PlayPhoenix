package com.google.android.music.ui.tutorial;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.text.TextUtils;
import android.view.View;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.cloudclient.OffersResponseJson;
import com.google.android.music.cloudclient.signup.SignupAcquireLinkDetailsTemplateJson;
import com.google.android.music.cloudclient.signup.SignupFetchFamilyResponseJson;
import com.google.android.music.cloudclient.signup.SignupFoplessOfferDetailsTemplateJson;
import com.google.android.music.cloudclient.signup.SignupLinkDetailsTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferTemplateJson;
import com.google.android.music.cloudclient.signup.SignupPurchaseOfferDetailsTemplateJson;
import com.google.android.music.cloudclient.signup.SignupTemplateLinkDetailsTemplateJson;
import com.google.android.music.log.Log;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.purchase.Finsky;
import com.google.android.music.tutorial.FamilyIntentUtils;
import com.google.android.music.ui.SubscriptionUpsellConfig;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.ui.utils.HelpFeedbackUtil;
import com.google.android.music.utils.ConfigUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class TemplateLinkClickHandler implements View.OnClickListener {
    private SignupFetchFamilyResponseJson mFamilyOfferResponse;
    private OffersResponseJson mOffersResponseJson;
    private final TutorialActivity mParentActivity;
    private SignupOfferTemplateJson mSignupOfferTemplate;

    public TemplateLinkClickHandler(TutorialActivity activity, OffersResponseJson offersResponseJson) {
        this(activity, offersResponseJson, null);
    }

    public TemplateLinkClickHandler(TutorialActivity activity, OffersResponseJson offersResponseJson, String templateId) {
        Preconditions.checkNotNull(activity);
        Preconditions.checkNotNull(offersResponseJson);
        this.mParentActivity = activity;
        this.mOffersResponseJson = offersResponseJson;
        if (TextUtils.isEmpty(templateId)) {
            this.mSignupOfferTemplate = offersResponseJson.getDefaultOffer();
        } else {
            this.mSignupOfferTemplate = offersResponseJson.getSignupOfferByTemplateId(templateId);
        }
        Preconditions.checkNotNull(this.mSignupOfferTemplate);
    }

    public TemplateLinkClickHandler(TutorialActivity activity, SignupFetchFamilyResponseJson familyOfferResponse) {
        Preconditions.checkNotNull(activity);
        Preconditions.checkNotNull(familyOfferResponse);
        this.mParentActivity = activity;
        this.mFamilyOfferResponse = familyOfferResponse;
        this.mSignupOfferTemplate = familyOfferResponse.getDefaultOffer();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!this.mSignupOfferTemplate.isValid()) {
            Log.e("TemplateLinkClickHandler", "The selected offer template is not valid");
            return;
        }
        SignupLinkDetailsTemplateJson signupLinkDetailsTemplateJson = (SignupLinkDetailsTemplateJson) view.getTag();
        if (signupLinkDetailsTemplateJson == null) {
            Log.e("TemplateLinkClickHandler", "Tag is missing for the clicked Button");
            return;
        }
        Factory.getMusicEventLogger(this.mParentActivity).logOfferTemplateLinkClicked(signupLinkDetailsTemplateJson);
        onLinkTemplateClicked(signupLinkDetailsTemplateJson);
    }

    private void onLinkTemplateClicked(SignupLinkDetailsTemplateJson linkDetailsTemplate) {
        switch (linkDetailsTemplate.mType) {
            case 1:
                onDeclineLinkClicked(this.mParentActivity);
                return;
            case 2:
                onAcquireLinkClicked(linkDetailsTemplate.mLinkDetails.mAcquireLinkDetails);
                return;
            case 3:
                onTemplateLinkClicked(linkDetailsTemplate.mLinkDetails.mTemplateLinkDetails);
                return;
            case 4:
                onUnicornLinkClicked();
                return;
            case 5:
                onHomerLinkClicked(linkDetailsTemplate.mLinkDetails);
                return;
            case 6:
                onContactSupportLinkClicked();
                return;
            default:
                int i = linkDetailsTemplate.mType;
                StringBuilder sb = new StringBuilder(54);
                sb.append("Cannot handle onClick(). Wrong link type : ");
                sb.append(i);
                Log.e("TemplateLinkClickHandler", sb.toString());
                return;
        }
    }

    private void onAcquireLinkClicked(SignupAcquireLinkDetailsTemplateJson acquireLinkDetails) {
        if (this.mParentActivity.getPrefs() == null) {
            return;
        }
        int i = acquireLinkDetails.mAcquireLinkType;
        if (i == 1) {
            onPurchaseLinkClicked(acquireLinkDetails.mAcquireLinkDetails.mPurchaseOfferDetails, acquireLinkDetails.acquireServiceProvider);
        } else if (i == 2) {
            onFoplessLinkClicked(acquireLinkDetails.mAcquireLinkDetails.mFoplessOfferDetails);
        } else {
            int i2 = acquireLinkDetails.mAcquireLinkType;
            StringBuilder sb = new StringBuilder(41);
            sb.append("Unsupported acquireLinkType : ");
            sb.append(i2);
            Log.e("TemplateLinkClickHandler", sb.toString());
        }
    }

    private void onFoplessLinkClicked(SignupFoplessOfferDetailsTemplateJson foplessOffer) {
        MusicPreferences prefs = this.mParentActivity.getPrefs();
        if (TextUtils.isEmpty(foplessOffer.mFoplessOfferId)) {
            Log.e("TemplateLinkClickHandler", "Attempted to subscribe, but offer is missing store docId");
            TutorialUtils.finishTutorialPermanently(this.mParentActivity, false, false, prefs);
            return;
        }
        TutorialUtils.openEnableNautilusActivity(this.mParentActivity, prefs.getStreamingAccount(), foplessOffer.mFoplessOfferId);
    }

    private void onPurchaseLinkClicked(SignupPurchaseOfferDetailsTemplateJson purchaseOffer, int serviceProvider) {
        boolean startSubscriptionActivityForResult;
        if (purchaseOffer.isValid()) {
            MusicPreferences prefs = this.mParentActivity.getPrefs();
            if (serviceProvider == 2) {
                startSubscriptionActivityForResult = FamilyIntentUtils.startFamilyOnboarding(this.mParentActivity, prefs.getSeletectedAccountForDisplay(), purchaseOffer);
            } else {
                this.mParentActivity.mTracker.logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.IN_APP_BILLING, TutorialUtils.getSignupNavigationContextFromIntent(this.mParentActivity.getIntent()).getSignupFlowEntryPoint());
                startSubscriptionActivityForResult = Finsky.startSubscriptionActivityForResult(this.mParentActivity, prefs, 1, purchaseOffer);
            }
            if (!startSubscriptionActivityForResult) {
                TutorialUtils.finishTutorialPermanently(this.mParentActivity, false, false, prefs);
            }
        }
    }

    public static void onDeclineLinkClicked(TutorialActivity activity) {
        MusicPreferences prefs = activity.getPrefs();
        if (prefs == null) {
            return;
        }
        Factory.getMusicEventLogger(activity.getApplicationContext()).logSubscriptionDeclined();
        SubscriptionUpsellConfig subscriptionUpsellConfig = new SubscriptionUpsellConfig(activity, Factory.getClock());
        SignupNavigationContext signupNavigationContextFromIntent = TutorialUtils.getSignupNavigationContextFromIntent(activity.getIntent());
        Factory.getMusicEventLogger(activity.getApplicationContext()).logUpsellClick(PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo.UpsellAction.DISMISSED, signupNavigationContextFromIntent.getSignupFlowEntryPoint());
        subscriptionUpsellConfig.setDismissed(signupNavigationContextFromIntent);
        TutorialUtils.finishTutorialPermanently(activity, false, Feature.get().isNewUserQuizRequiredForFreeRadioSignup() && ConfigUtils.getHasNewUserQuizPermission(), prefs);
    }

    private void onUnicornLinkClicked() {
        FamilyIntentUtils.launchFamilyCreation(this.mParentActivity, this.mParentActivity.getPrefs().getSeletectedAccountForDisplay());
    }

    private void onTemplateLinkClicked(SignupTemplateLinkDetailsTemplateJson templateLink) {
        SignupOfferTemplateJson signupOfferByTemplateId = this.mOffersResponseJson.getSignupOfferByTemplateId(templateLink.mTemplateId);
        if (signupOfferByTemplateId == null) {
            Log.e("TemplateLinkClickHandler", "template cannot be null");
            return;
        }
        int i = signupOfferByTemplateId.mType;
        if (i == 1 || i == 3) {
            TutorialUtils.openTryNautilusActivity(this.mOffersResponseJson, this.mParentActivity, templateLink.mTemplateId, false, false);
            return;
        }
        if (i != 4) {
            if (i == 5) {
                onErrorTemplateLinkClicked(signupOfferByTemplateId.mOfferTemplateId);
                return;
            } else if (i != 6) {
                int i2 = signupOfferByTemplateId.mType;
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unsupported template: ");
                sb.append(i2);
                Log.e("TemplateLinkClickHandler", sb.toString());
                return;
            }
        }
        TutorialUtils.openFamilyTemplateActivity(this.mOffersResponseJson, signupOfferByTemplateId.mOfferTemplateId, this.mParentActivity);
    }

    private void onHomerLinkClicked(SignupLinkDetailsTemplateJson.SignupLinkDetailsJson homerLink) {
        String str;
        if (homerLink != null && homerLink.mHomerLinkDetails != null) {
            str = homerLink.mHomerLinkDetails.mHomerUrl;
        } else {
            str = null;
        }
        TutorialActivity tutorialActivity = this.mParentActivity;
        Finsky.startFinskyHomer(tutorialActivity, str, tutorialActivity.getPrefs().getSyncAccount());
    }

    private void onErrorTemplateLinkClicked(String offerTemplateId) {
        FragmentUtils.addFragment(this.mParentActivity, SignupOfferErrorTemplateFragment.createInstance(this.mOffersResponseJson, offerTemplateId), null);
    }

    private void onContactSupportLinkClicked() {
        HelpFeedbackUtil.launchHelpFeedback(this.mParentActivity);
    }
}
