package com.google.android.music.ui;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Activity;
import android.view.View;
import com.google.android.music.Factory;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.ui.tutorial.TutorialUtils;

/* loaded from: classes2.dex */
public class SubscriptionUpsellController {
    private Activity mHostActivity;
    private SignupNavigationContext mNavigationContext;
    private SubscriptionUpsellView mSubscriptionUpsellView;
    private SubscriptionUpsellConfig mUpsellConfig;
    private View.OnClickListener noThanksHandler;
    private View.OnClickListener subscribeHandler;

    public SubscriptionUpsellController(SubscriptionUpsellView upsellView, SignupNavigationContext navigationContext, Activity hostActivity) {
        this(upsellView, navigationContext, hostActivity, -1L);
    }

    public SubscriptionUpsellController(SubscriptionUpsellView upsellView, SignupNavigationContext navigationContext, Activity hostActivity, long hideTime) {
        this.subscribeHandler = new View.OnClickListener() { // from class: com.google.android.music.ui.SubscriptionUpsellController.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TutorialUtils.launchUpsell(SubscriptionUpsellController.this.mHostActivity, SubscriptionUpsellController.this.mNavigationContext, false);
            }
        };
        this.noThanksHandler = new View.OnClickListener() { // from class: com.google.android.music.ui.SubscriptionUpsellController.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SubscriptionUpsellController.this.mSubscriptionUpsellView.setVisibility(8);
                Factory.getMusicEventLogger(SubscriptionUpsellController.this.mHostActivity).logUpsellClick(PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.UpsellClickedInfo.UpsellAction.DISMISSED, SubscriptionUpsellController.this.mNavigationContext.getSignupFlowEntryPoint());
                SubscriptionUpsellController.this.mUpsellConfig.setDismissed(SubscriptionUpsellController.this.mNavigationContext);
            }
        };
        this.mNavigationContext = navigationContext;
        this.mSubscriptionUpsellView = upsellView;
        this.mHostActivity = hostActivity;
        SubscriptionUpsellConfig subscriptionUpsellConfig = new SubscriptionUpsellConfig(this.mHostActivity, Factory.getClock());
        this.mUpsellConfig = subscriptionUpsellConfig;
        subscriptionUpsellConfig.setHideTimeMillis(hideTime);
        upsellView.setSubscribeButtonListener(this.subscribeHandler);
        upsellView.setNoThanksButtonListener(this.noThanksHandler);
    }
}
