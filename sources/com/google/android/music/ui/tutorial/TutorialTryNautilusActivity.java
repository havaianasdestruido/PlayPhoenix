package com.google.android.music.ui.tutorial;

import android.accounts.Account;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v7.app.AlertDialog;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.cloudclient.EntitlementStatusJson;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.cloudclient.OffersResponseJson;
import com.google.android.music.cloudclient.signup.SignupOfferTemplateJson;
import com.google.android.music.models.Coupon;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.tutorial.SelectAccountTask;
import com.google.android.music.ui.common.AccountPickerFragment;
import com.google.common.base.Preconditions;
import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class TutorialTryNautilusActivity extends TutorialWarmWelcomeActivity implements SelectAccountTask.Callbacks, AccountPickerFragment.AccountChangedCallback {
    private View mAccountPicker;
    private View mContainer;
    private SelectAccountTask.SelectAccountTaskFragment mGetOffersFragment;
    protected boolean mIsValidOffer;
    private ImageView mLoadingBackground;
    protected OffersResponseJson mOfferResponse;
    private boolean mPreferTryNautilus;
    private ProgressBar mProgressSpinner;
    private View mRootView;
    private boolean mSelectedAccountChanged;
    protected SignupOfferTemplateJson mSelectedOffer;
    private SignupNavigationContext mSignupNavigationContext;
    private static final int[] TITLE_RESOURCE_ID = {R.string.tutorial_subscription_title_1, R.string.tutorial_subscription_title_2};
    private static final int[] SUMMARY_RESOURCE_ID = {R.string.tutorial_subscription_summary_1, R.string.tutorial_subscription_summary_2};
    private static final int[] BACKGROUND_RESOURCE_ID = {R.drawable.tutorial_bg_offline, R.drawable.tutorial_bg_music_note};

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.tutorial.TutorialWarmWelcomeActivity, com.google.android.music.ui.tutorial.TutorialActivity, com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Intent intent = getIntent();
        this.mPreferTryNautilus = intent.getBooleanExtra("preferTryNautilus", false);
        boolean validateOffer = validateOffer(intent.getStringExtra("offerResponseJson"), intent.getStringExtra("templateId"));
        this.mIsValidOffer = validateOffer;
        if (!validateOffer) {
            TutorialUtils.finishTutorialTemporarily(this);
            return;
        }
        super.onCreate(savedInstanceState);
        this.mRootView = findViewById(R.id.try_nautilus_root);
        this.mContainer = findViewById(R.id.container);
        this.mAccountPicker = findViewById(R.id.account_picker);
        this.mLoadingBackground = (ImageView) findViewById(R.id.loading_background);
        this.mProgressSpinner = (ProgressBar) findViewById(R.id.progress_spinner);
        SelectAccountTask.SelectAccountTaskFragment selectAccountTaskFragment = (SelectAccountTask.SelectAccountTaskFragment) getSupportFragmentManager().findFragmentByTag(SelectAccountTask.SelectAccountTaskFragment.FRAGMENT_TAG);
        this.mGetOffersFragment = selectAccountTaskFragment;
        if (selectAccountTaskFragment != null) {
            showLoading();
        }
        this.mSignupNavigationContext = TutorialUtils.getSignupNavigationContextFromIntent(intent);
        if (Build.VERSION.SDK_INT >= 19) {
            TutorialUtils.addFullscreenMarginToView(this, this.mAccountPicker);
            TutorialUtils.addFullscreenMarginToView(this, this.mLoadingBackground);
        }
        TutorialTryNautilusHelper.formatLegalText(this, (TextView) findViewById(R.id.tos_text));
    }

    private boolean validateOffer(String offerResponseString, String templateId) {
        if (TextUtils.isEmpty(offerResponseString)) {
            Log.e("MusicTutorial", "No offer response string received");
            return false;
        }
        try {
            this.mOfferResponse = (OffersResponseJson) LegacyJsonUtils.parseFromJsonString(OffersResponseJson.class, offerResponseString);
            if (!TextUtils.isEmpty(templateId)) {
                this.mSelectedOffer = this.mOfferResponse.getSignupOfferByTemplateId(templateId);
            } else if (!this.mOfferResponse.isOfferAvailable()) {
                Log.e("MusicTutorial", "Invalid offer response.");
                return false;
            } else {
                this.mSelectedOffer = this.mOfferResponse.getDefaultOffer();
            }
            SignupOfferTemplateJson signupOfferTemplateJson = this.mSelectedOffer;
            if (signupOfferTemplateJson == null || !signupOfferTemplateJson.isValid()) {
                Log.e("MusicTutorial", "Invalid offer template.");
                return false;
            }
            return true;
        } catch (IOException e) {
            Log.wtf("MusicTutorial", "Failure to parse offers json", e);
            return false;
        }
    }

    @Override // com.google.android.music.ui.tutorial.TutorialWarmWelcomeActivity
    protected FragmentPagerAdapter getPagerAdapter() {
        return new TryNautilusFragmentPageAdapter(getSupportFragmentManager());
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
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TutorialTryNautilusHelper.onResult(this, requestCode, resultCode);
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.google.android.music.ui.common.AccountPickerFragment.AccountChangedCallback
    public void onSelectedAccountChanged(Account selectedAccount) {
        showLoading();
        SelectAccountTask.SelectAccountTaskFragment selectAccountTaskFragment = new SelectAccountTask.SelectAccountTaskFragment();
        this.mGetOffersFragment = selectAccountTaskFragment;
        selectAccountTaskFragment.initialize(selectedAccount, null, false, false, this.mSignupNavigationContext);
        try {
            TutorialTryNautilusHelper.finishChangingSelectedAccount(getSupportFragmentManager(), this.mGetOffersFragment);
        } catch (IllegalStateException e) {
            this.mSelectedAccountChanged = true;
        }
    }

    @Override // com.google.android.music.tutorial.SelectAccountTask.Callbacks
    public void onAccountSelectSuccess(Account account, EntitlementStatusJson entitlements, OffersResponseJson offersResponseJson) {
        TutorialUtils.openWarmWelcomeOrFinishTutorial(entitlements, offersResponseJson, this, getPrefs(), this.mPreferTryNautilus);
    }

    @Override // com.google.android.music.tutorial.SelectAccountTask.Callbacks
    public void onAccountSelectError() {
        new AlertDialog.Builder(this).setTitle(R.string.setup_server_failure_title).setMessage(R.string.setup_server_failure_body).setPositiveButton(R.string.positive_button_text, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.tutorial.TutorialTryNautilusActivity.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                TutorialUtils.finishTutorialTemporarily(TutorialTryNautilusActivity.this);
            }
        }).show();
    }

    @Override // com.google.android.music.tutorial.SelectAccountTask.Callbacks
    public void onSelectedAccountInvalidOrDisabled() {
        TutorialUtils.finishTutorialPermanently(this, false, false, getPrefs());
    }

    @Override // com.google.android.music.tutorial.SelectAccountTask.Callbacks
    public void onEntitlementCheckFailed(Coupon coupon) {
        openSelectAccountActivity(coupon);
    }

    /* loaded from: classes2.dex */
    private class TryNautilusFragmentPageAdapter extends FragmentPagerAdapter {
        public TryNautilusFragmentPageAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override // android.support.v4.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            boolean z = position >= 0 && position < getCount();
            StringBuilder sb = new StringBuilder(55);
            sb.append("Unexpected item for Try Nautilus ViewPager: ");
            sb.append(position);
            Preconditions.checkState(z, sb.toString());
            if (position == 0) {
                String offerTitle = TutorialTryNautilusActivity.this.mSelectedOffer.getOfferTitle();
                if (TextUtils.isEmpty(offerTitle)) {
                    offerTitle = TutorialTryNautilusActivity.this.getResources().getString(R.string.tutorial_try_nautilus_offer_title);
                }
                return TryNautilusOfferFragment.newInstance(offerTitle, TutorialTryNautilusActivity.this.mSelectedOffer.getOfferSubTitle(), TutorialTryNautilusActivity.this.mSelectedOffer.getOfferLongBody());
            }
            int i = position - 1;
            return TutorialWarmWelcomeFragment.newInstance(TutorialTryNautilusActivity.TITLE_RESOURCE_ID[i], TutorialTryNautilusActivity.SUMMARY_RESOURCE_ID[i], TutorialTryNautilusActivity.BACKGROUND_RESOURCE_ID[i]);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return TutorialTryNautilusActivity.TITLE_RESOURCE_ID.length + 1;
        }
    }

    /* loaded from: classes2.dex */
    public static class TryNautilusOfferFragment extends Fragment {
        public static TryNautilusOfferFragment newInstance(String offerTitle, String offerSubtitle, String offerLongBody) {
            TryNautilusOfferFragment tryNautilusOfferFragment = new TryNautilusOfferFragment();
            Bundle bundle = new Bundle();
            bundle.putString("offerTitle", offerTitle);
            if (!TextUtils.isEmpty(offerSubtitle)) {
                bundle.putString("offerSubtitle", offerSubtitle);
            }
            if (!TextUtils.isEmpty(offerLongBody)) {
                bundle.putString("offerLongBody", offerLongBody);
            }
            tryNautilusOfferFragment.setArguments(bundle);
            return tryNautilusOfferFragment;
        }

        @Override // android.support.v4.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            ViewGroup viewGroup = (ViewGroup) inflater.inflate(R.layout.tutorial_try_nautilus_offer, container, false);
            TextView textView = (TextView) viewGroup.findViewById(R.id.subtitle);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.summary);
            ImageView imageView = (ImageView) viewGroup.findViewById(R.id.background);
            Bundle arguments = getArguments();
            Preconditions.checkState(arguments.containsKey("offerTitle"));
            ((TextView) viewGroup.findViewById(R.id.title)).setText(arguments.getString("offerTitle"));
            if (arguments.containsKey("offerSubtitle")) {
                textView.setText(arguments.getString("offerSubtitle"));
            } else {
                textView.setVisibility(8);
            }
            if (arguments.containsKey("offerLongBody")) {
                textView2.setText(arguments.getString("offerLongBody"));
            } else {
                textView2.setVisibility(8);
            }
            if (Build.VERSION.SDK_INT >= 19) {
                TutorialUtils.addFullscreenMarginToView(getActivity(), imageView);
            }
            return viewGroup;
        }
    }

    @Override // com.google.android.music.ui.tutorial.TutorialWarmWelcomeActivity
    protected String getAccessibilityText(int position) {
        if (position == 0) {
            String offerTitle = this.mSelectedOffer.getOfferTitle();
            String offerSubTitle = this.mSelectedOffer.getOfferSubTitle();
            String offerLongBody = this.mSelectedOffer.getOfferLongBody();
            if (TextUtils.isEmpty(offerTitle)) {
                offerTitle = getResources().getString(R.string.tutorial_try_nautilus_offer_title);
            }
            if (TextUtils.isEmpty(offerSubTitle) && TextUtils.isEmpty(offerLongBody)) {
                return offerTitle;
            }
            return TextUtils.isEmpty(offerSubTitle) ? getResources().getString(R.string.accessibility_concatenation, offerTitle, offerLongBody) : TextUtils.isEmpty(offerLongBody) ? getResources().getString(R.string.accessibility_concatenation, offerTitle, offerSubTitle) : getResources().getString(R.string.accessibility_concatenation_three_strings, offerTitle, offerSubTitle, offerLongBody);
        }
        int i = position - 1;
        return getResources().getString(R.string.accessibility_concatenation, getResources().getString(TITLE_RESOURCE_ID[i]), getResources().getString(SUMMARY_RESOURCE_ID[i]));
    }

    @Override // com.google.android.music.ui.tutorial.TutorialActivity
    public void showLoading() {
        int i;
        stopAutoScroll();
        int currentItem = this.mViewPager.getCurrentItem();
        if (currentItem == 0) {
            i = R.drawable.tutorial_bg_play_fab;
        } else {
            i = BACKGROUND_RESOURCE_ID[currentItem - 1];
        }
        TutorialWarmWelcomeFragment.setupBackgroundBannerImage(this, this.mRootView, this.mLoadingBackground, i);
        this.mContainer.setVisibility(8);
        this.mViewPager.setVisibility(8);
        this.mAccountPicker.setVisibility(8);
        this.mLoadingBackground.setVisibility(0);
        this.mProgressSpinner.setVisibility(0);
    }
}
