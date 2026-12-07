package com.google.android.music.ui.tutorial;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.accounts.Account;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.app.AlertDialog;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.music.R;
import com.google.android.music.cloudclient.EntitlementStatusJson;
import com.google.android.music.cloudclient.OffersResponseJson;
import com.google.android.music.cloudclient.signup.SignupLinkDetailsTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferDualSharedTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferIndividualTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferIndividualWithExtraTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferTemplateJson;
import com.google.android.music.log.Log;
import com.google.android.music.models.Coupon;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.tutorial.SelectAccountTask;
import com.google.android.music.ui.common.AccountPickerFragment;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.utils.TypefaceUtil;

/* loaded from: classes2.dex */
public class TutorialTryNautilusSinglePageActivity extends TutorialActivity implements SelectAccountTask.Callbacks, AccountPickerFragment.AccountChangedCallback {
    private View mAccountPicker;
    private ViewGroup mContentView;
    private SelectAccountTask.SelectAccountTaskFragment mGetOffersFragment;
    private OffersResponseJson mOfferResponse;
    private ProgressBar mProgressSpinner;
    private boolean mSelectedAccountChanged;
    private SignupNavigationContext mSignupNavigationContext;
    private SignupOfferTemplateJson mSignupOfferTemplate;
    private TextView mSubtitleText;
    private TextView mSummaryText;
    private TextView mTermsOfServiceText;
    private TextView mTitleText;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.tutorial.TutorialActivity, com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        setContentView(R.layout.tutorial_try_nautilus_single_page);
        this.mProgressSpinner = (ProgressBar) findViewById(R.id.progress_spinner);
        this.mAccountPicker = findViewById(R.id.account_picker);
        this.mContentView = (ViewGroup) findViewById(R.id.container);
        this.mTitleText = (TextView) findViewById(R.id.title);
        this.mSubtitleText = (TextView) findViewById(R.id.subtitle);
        this.mSummaryText = (TextView) findViewById(R.id.summary);
        this.mTermsOfServiceText = (TextView) findViewById(R.id.tos_text);
        SelectAccountTask.SelectAccountTaskFragment selectAccountTaskFragment = (SelectAccountTask.SelectAccountTaskFragment) getSupportFragmentManager().findFragmentByTag(SelectAccountTask.SelectAccountTaskFragment.FRAGMENT_TAG);
        this.mGetOffersFragment = selectAccountTaskFragment;
        if (selectAccountTaskFragment == null) {
            this.mGetOffersFragment = new SelectAccountTask.SelectAccountTaskFragment();
            getSupportFragmentManager().beginTransaction().add(this.mGetOffersFragment, SelectAccountTask.SelectAccountTaskFragment.FRAGMENT_TAG).commit();
        } else {
            selectAccountTaskFragment.checkCompletion();
        }
        Intent intent = getIntent();
        this.mSignupNavigationContext = TutorialUtils.getSignupNavigationContextFromIntent(intent);
        Account syncAccount = getPrefs().getSyncAccount();
        this.mGetOffersFragment.initialize(syncAccount, (Coupon) IntentUtils.getParcelable(intent, "coupon"), false, true, this.mSignupNavigationContext);
    }

    @Override // android.support.v4.app.FragmentActivity
    public void onResumeFragments() {
        super.onResumeFragments();
        if (this.mSelectedAccountChanged) {
            TutorialTryNautilusHelper.finishChangingSelectedAccount(getSupportFragmentManager(), this.mGetOffersFragment);
            this.mSelectedAccountChanged = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.tutorial.TutorialActivity, com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        cancelGetOffers();
        super.onDestroy();
    }

    private void cancelGetOffers() {
        SelectAccountTask.SelectAccountTaskFragment selectAccountTaskFragment = this.mGetOffersFragment;
        if (selectAccountTaskFragment != null) {
            selectAccountTaskFragment.cancelOffersFetch();
            this.mGetOffersFragment = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        TutorialTryNautilusHelper.onResult(this, requestCode, resultCode);
    }

    @Override // com.google.android.music.tutorial.SelectAccountTask.Callbacks
    public void onAccountSelectSuccess(Account account, EntitlementStatusJson entitlements, OffersResponseJson offersResponseJson) {
        if (!entitlements.isNautilusUpsellAvailable() || offersResponseJson == null) {
            logAndFinish();
        } else if (!offersResponseJson.isOfferAvailable()) {
            onAccountSelectError();
        } else {
            this.mOfferResponse = offersResponseJson;
            SignupOfferTemplateJson defaultOffer = offersResponseJson.getDefaultOffer();
            this.mSignupOfferTemplate = defaultOffer;
            if (defaultOffer == null || !defaultOffer.isValid()) {
                return;
            }
            this.mProgressSpinner.setVisibility(8);
            switch (this.mSignupOfferTemplate.mType) {
                case 1:
                case 2:
                case 3:
                    startUpsell();
                    return;
                case 4:
                case 6:
                    startFamilyUpgrade();
                    return;
                case 5:
                    startErrorTempalte();
                    return;
                default:
                    int i = this.mSignupOfferTemplate.mType;
                    StringBuilder sb = new StringBuilder(42);
                    sb.append("unsupported template for upsell");
                    sb.append(i);
                    Log.e("MusicTutorial", sb.toString());
                    finish();
                    return;
            }
        }
    }

    private void startFamilyUpgrade() {
        TutorialUtils.openFamilyTemplateActivity(this.mOfferResponse, this.mSignupOfferTemplate.mOfferTemplateId, this);
        finish();
    }

    private void startErrorTempalte() {
        if (this.mSignupOfferTemplate.mSignupOffer.mSignupOfferErrorTemplateJson == null) {
            return;
        }
        FragmentUtils.addFragment(this, SignupOfferErrorTemplateFragment.createInstance(this.mOfferResponse, this.mSignupOfferTemplate.mOfferTemplateId), null);
    }

    private void startUpsell() {
        if (Build.VERSION.SDK_INT >= 19) {
            TutorialUtils.addFullscreenMarginToView(this, this.mAccountPicker);
        }
        if (TextUtils.isEmpty(this.mSignupOfferTemplate.getOfferTitle())) {
            this.mTitleText.setText(R.string.tutorial_try_nautilus_offer_title);
        } else {
            this.mTitleText.setText(this.mSignupOfferTemplate.getOfferTitle());
        }
        if (TextUtils.isEmpty(this.mSignupOfferTemplate.getOfferSubTitle())) {
            this.mSubtitleText.setVisibility(8);
        } else {
            this.mSubtitleText.setVisibility(0);
            this.mSubtitleText.setText(this.mSignupOfferTemplate.getOfferSubTitle());
        }
        TutorialTryNautilusHelper.formatLegalText(this, this.mTermsOfServiceText);
        setupButtonContainers();
        setSummary();
        setContentVisible(true);
        PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint signupFlowEntryPoint = TutorialUtils.getSignupNavigationContextFromIntent(getIntent()).getSignupFlowEntryPoint();
        SignupOfferTemplateJson signupOfferTemplateJson = this.mSignupOfferTemplate;
        if (signupOfferTemplateJson != null && signupOfferTemplateJson.isValid()) {
            this.mTracker.logSignupWithOfferTemplate(this.mSignupOfferTemplate, signupFlowEntryPoint);
        }
    }

    @Override // com.google.android.music.tutorial.SelectAccountTask.Callbacks
    public void onAccountSelectError() {
        new AlertDialog.Builder(this).setTitle(R.string.setup_server_failure_title).setMessage(R.string.setup_server_failure_body).setPositiveButton(R.string.positive_button_text, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.tutorial.TutorialTryNautilusSinglePageActivity.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                TutorialTryNautilusSinglePageActivity.this.logAndFinish();
            }
        }).show();
    }

    @Override // com.google.android.music.tutorial.SelectAccountTask.Callbacks
    public void onSelectedAccountInvalidOrDisabled() {
        Toast.makeText(this, R.string.tutorial_account_error_toast, 1).show();
        logAndFinish();
    }

    @Override // com.google.android.music.tutorial.SelectAccountTask.Callbacks
    public void onEntitlementCheckFailed(Coupon coupon) {
        openSelectAccountActivity(coupon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logAndFinish() {
        this.mTracker.logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SIGNUP_FINISHED, TutorialUtils.getSignupNavigationContextFromIntent(getIntent()).getSignupFlowEntryPoint());
        finish();
    }

    @Override // com.google.android.music.ui.common.AccountPickerFragment.AccountChangedCallback
    public void onSelectedAccountChanged(Account selectedAccount) {
        setContentVisible(false);
        SelectAccountTask.SelectAccountTaskFragment selectAccountTaskFragment = new SelectAccountTask.SelectAccountTaskFragment();
        this.mGetOffersFragment = selectAccountTaskFragment;
        selectAccountTaskFragment.initialize(selectedAccount, null, false, true, this.mSignupNavigationContext);
        try {
            TutorialTryNautilusHelper.finishChangingSelectedAccount(getSupportFragmentManager(), this.mGetOffersFragment);
        } catch (IllegalStateException e) {
            this.mSelectedAccountChanged = true;
        }
    }

    @Override // com.google.android.music.ui.tutorial.TutorialActivity
    public void showLoading() {
        setContentVisible(false);
    }

    private void setContentVisible(boolean showContent) {
        this.mProgressSpinner.setVisibility(showContent ? 8 : 0);
        this.mContentView.setVisibility(showContent ? 0 : 8);
    }

    private void setupButtonContainers() {
        resetButtonContainersVisibility(R.id.individual_container);
        resetButtonContainersVisibility(R.id.individual_with_extra_container);
        resetButtonContainersVisibility(R.id.dual_shared_container);
        int i = this.mSignupOfferTemplate.mType;
        if (i == 1) {
            setupIndividualOfferButtonContainer(this.mSignupOfferTemplate);
        } else if (i == 2) {
            setupIndidualWithExtraOfferButtonContainer(this.mSignupOfferTemplate);
        } else if (i == 3) {
            setupDualSharedOfferButtonContainer(this.mSignupOfferTemplate);
        } else {
            int i2 = this.mSignupOfferTemplate.mType;
            StringBuilder sb = new StringBuilder(48);
            sb.append("Unsupported template type for upsell ");
            sb.append(i2);
            Log.w("MusicTutorial", sb.toString());
        }
    }

    private void setSummary() {
        if (this.mSignupOfferTemplate.mType == 2 && !TextUtils.isEmpty(this.mSignupOfferTemplate.getOfferLongBody())) {
            this.mSummaryText.setText(this.mSignupOfferTemplate.getOfferLongBody());
        } else {
            this.mSummaryText.setText(R.string.tutorial_try_nautilus_single_summary);
        }
    }

    private void resetButtonContainersVisibility(int layoutId) {
        LinearLayout linearLayout = (LinearLayout) findViewById(layoutId);
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    private void setupIndividualOfferButtonContainer(SignupOfferTemplateJson offer) {
        SignupOfferIndividualTemplateJson signupOfferIndividualTemplateJson = offer.mSignupOffer.mSignupOfferIndividualTemplate;
        setupContinueButtonAndOfferTexts(R.id.individual_container, R.id.continue_button, R.id.offer_text, R.id.extra_offer_text, signupOfferIndividualTemplateJson.mLinkDetails_continue);
        setupDeclineButton(R.id.decline_button, signupOfferIndividualTemplateJson.mLinkDetails_decline);
    }

    private void setupIndidualWithExtraOfferButtonContainer(SignupOfferTemplateJson offer) {
        SignupOfferIndividualWithExtraTemplateJson signupOfferIndividualWithExtraTemplateJson = offer.mSignupOffer.mSignupOfferIndividualWithExtraTemplate;
        setupContinueButtonAndOfferTexts(R.id.individual_with_extra_container, R.id.continue_button, R.id.offer_text, R.id.extra_offer_text, signupOfferIndividualWithExtraTemplateJson.mLinkDetails_continue);
        setupContinueButtonAndOfferTexts(R.id.individual_with_extra_container, R.id.extra_button, -1, -1, signupOfferIndividualWithExtraTemplateJson.mLinkDetails_extra);
        setupDeclineButton(R.id.decline_button, signupOfferIndividualWithExtraTemplateJson.mLinkDetails_decline);
    }

    private void setupDualSharedOfferButtonContainer(SignupOfferTemplateJson offer) {
        SignupOfferDualSharedTemplateJson signupOfferDualSharedTemplateJson = offer.mSignupOffer.mSignupOfferDualSharedTemplate;
        setupContinueButtonAndOfferTexts(R.id.dual_shared_container, R.id.continue_button_1, R.id.offer_text_1, R.id.extra_offer_text_1, signupOfferDualSharedTemplateJson.mLinkDetails_continue_1);
        setupContinueButtonAndOfferTexts(R.id.dual_shared_container, R.id.continue_button_2, R.id.offer_text_2, R.id.extra_offer_text_2, signupOfferDualSharedTemplateJson.mLinkDetails_continue_2);
        setupDeclineButton(R.id.decline_button, signupOfferDualSharedTemplateJson.mLinkDetails_decline);
    }

    private void setupContinueButtonAndOfferTexts(int layoutId, int buttonId, int offerTextId, int extraOfferTextId, SignupLinkDetailsTemplateJson templateJson) {
        SignupLinkDetailsTemplateJson.LinkDisplayDetailsJson linkDisplayDetailsJson;
        if (templateJson == null || !templateJson.isValid() || (linkDisplayDetailsJson = templateJson.mLinkDisplayDetails) == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.mContentView.findViewById(layoutId);
        linearLayout.setVisibility(0);
        TutorialButtonHelper.setupButtonExtraText((TextView) linearLayout.findViewById(offerTextId), (TextView) linearLayout.findViewById(extraOfferTextId), linkDisplayDetailsJson.mLinkExtraTexts);
        Button button = (Button) linearLayout.findViewById(buttonId);
        if (!TextUtils.isEmpty(linkDisplayDetailsJson.mLinkText)) {
            button.setVisibility(0);
            button.setText(linkDisplayDetailsJson.mLinkText);
            button.setTag(templateJson);
            TypefaceUtil.setMediumOrBold(button);
            button.setOnClickListener(new TemplateLinkClickHandler(this, this.mOfferResponse));
            return;
        }
        button.setVisibility(8);
    }

    private void setupDeclineButton(int buttonId, SignupLinkDetailsTemplateJson templateJson) {
        SignupLinkDetailsTemplateJson.LinkDisplayDetailsJson linkDisplayDetailsJson = templateJson.mLinkDisplayDetails;
        if (linkDisplayDetailsJson == null) {
            return;
        }
        Button button = (Button) this.mContentView.findViewById(buttonId);
        if (!TextUtils.isEmpty(linkDisplayDetailsJson.mLinkText)) {
            button.setText(linkDisplayDetailsJson.mLinkText);
        }
        button.setTag(templateJson);
        TypefaceUtil.setMediumOrBold(button);
        button.setOnClickListener(new TemplateLinkClickHandler(this, this.mOfferResponse));
    }
}
