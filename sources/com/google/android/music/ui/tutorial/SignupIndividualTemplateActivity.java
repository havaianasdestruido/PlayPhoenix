package com.google.android.music.ui.tutorial;

import android.os.Bundle;
import android.widget.Button;
import com.google.android.music.R;
import com.google.android.music.cloudclient.signup.SignupOfferIndividualTemplateJson;

/* loaded from: classes2.dex */
public class SignupIndividualTemplateActivity extends TutorialTryNautilusActivity {
    @Override // com.google.android.music.ui.tutorial.TutorialWarmWelcomeActivity
    protected int getContentViewId() {
        return R.layout.tutorial_try_nautilus_individual;
    }

    @Override // com.google.android.music.ui.tutorial.TutorialTryNautilusActivity, com.google.android.music.ui.tutorial.TutorialWarmWelcomeActivity, com.google.android.music.ui.tutorial.TutorialActivity, com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.mIsValidOffer) {
            SignupOfferIndividualTemplateJson signupOfferIndividualTemplateJson = this.mSelectedOffer.mSignupOffer.mSignupOfferIndividualTemplate;
            TutorialButtonHelper.setupButton(this, (Button) findViewById(R.id.btn_continue), this.mOfferResponse, signupOfferIndividualTemplateJson.mLinkDetails_continue);
            TutorialButtonHelper.setupButton(this, (Button) findViewById(R.id.btn_decline), this.mOfferResponse, signupOfferIndividualTemplateJson.mLinkDetails_decline);
        }
    }
}
