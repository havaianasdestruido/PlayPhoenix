package com.google.android.music.ui.innerjam.actionhandlers;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Activity;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.innerjam.actions.ActionContext;
import com.google.android.music.innerjam.actions.implementations.BaseActionHandler;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.elements.FinskyOffer;
import com.google.android.music.models.innerjam.elements.FoplessOffer;
import com.google.android.music.models.innerjam.elements.PurchaseOption;
import com.google.android.music.models.innerjam.elements.SubscriptionPurchaseInfo;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.purchase.Finsky;
import com.google.android.music.tutorial.FamilyIntentUtils;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.internal.play.music.innerjam.v1.elements.PurchaseOptionV1Proto;

/* loaded from: classes2.dex */
public class SubscriptionPurchaseOptionActionHandler extends BaseActionHandler {
    private MusicEventLogger mMusicEventLogger;
    private MusicPreferences mMusicPreferences;

    public SubscriptionPurchaseOptionActionHandler(MusicPreferences musicPreferences, MusicEventLogger musicEventLogger) {
        this.mMusicPreferences = musicPreferences;
        this.mMusicEventLogger = musicEventLogger;
    }

    @Override // com.google.android.music.innerjam.actions.ActionHandler
    public boolean supports(Action action) {
        PurchaseOption purchaseOption = action.getPurchaseOption();
        return (purchaseOption == null || purchaseOption.getSubscriptionPurchaseInfo() == null) ? false : true;
    }

    @Override // com.google.android.music.innerjam.actions.implementations.BaseActionHandler, com.google.android.music.innerjam.actions.ActionHandler
    public void handle(Action action, ActionContext actionContext) {
        super.handle(action, actionContext);
        SubscriptionPurchaseInfo subscriptionPurchaseInfo = action.getPurchaseOption().getSubscriptionPurchaseInfo();
        if (subscriptionPurchaseInfo == null || !(actionContext.getContext() instanceof Activity)) {
            return;
        }
        if (subscriptionPurchaseInfo.getFoplessOffer() != null) {
            handleFoplessOffer(subscriptionPurchaseInfo.getFoplessOffer(), (Activity) actionContext.getContext());
        } else if (subscriptionPurchaseInfo.getFinskyOffer() != null) {
            handleFinskyOffer(subscriptionPurchaseInfo.getAcquireServiceProvider(), subscriptionPurchaseInfo.getFinskyOffer(), (Activity) actionContext.getContext());
        }
    }

    private void handleFoplessOffer(FoplessOffer offer, Activity activity) {
        TutorialUtils.openEnableNautilusActivity(activity, this.mMusicPreferences.getStreamingAccount(), offer.getOfferId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.innerjam.actionhandlers.SubscriptionPurchaseOptionActionHandler$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$PurchaseOptionV1Proto$AcquireServiceProvider;

        static {
            int[] iArr = new int[PurchaseOptionV1Proto.AcquireServiceProvider.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$PurchaseOptionV1Proto$AcquireServiceProvider = iArr;
            try {
                iArr[PurchaseOptionV1Proto.AcquireServiceProvider.FAMILY_ONBOARDING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$PurchaseOptionV1Proto$AcquireServiceProvider[PurchaseOptionV1Proto.AcquireServiceProvider.FINSKY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private void handleFinskyOffer(PurchaseOptionV1Proto.AcquireServiceProvider acquireServiceProvider, FinskyOffer offer, final Activity activity) {
        boolean startFamilyOnboarding;
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$elements$PurchaseOptionV1Proto$AcquireServiceProvider[acquireServiceProvider.ordinal()];
        if (i == 1) {
            startFamilyOnboarding = FamilyIntentUtils.startFamilyOnboarding(activity, this.mMusicPreferences.getSeletectedAccountForDisplay(), offer);
        } else if (i == 2) {
            this.mMusicEventLogger.logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.IN_APP_BILLING, TutorialUtils.getSignupNavigationContextFromIntent(activity.getIntent()).getSignupFlowEntryPoint());
            startFamilyOnboarding = Finsky.startSubscriptionActivityForResult(activity, this.mMusicPreferences, 1, offer);
        } else {
            int number = acquireServiceProvider.getNumber();
            StringBuilder sb = new StringBuilder(49);
            sb.append("Unsupported acquire service provider: ");
            sb.append(number);
            throw new IllegalArgumentException(sb.toString());
        }
        if (!startFamilyOnboarding) {
            TutorialUtils.finishTutorialPermanently(activity, false, false, this.mMusicPreferences);
        }
    }
}
