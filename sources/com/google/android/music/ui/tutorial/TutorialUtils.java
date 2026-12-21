package com.google.android.music.ui.tutorial;

import android.accounts.Account;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.MusicGservicesKeys;
import com.google.android.music.NautilusStatus;
import com.google.android.music.cloudclient.EntitlementStatusJson;
import com.google.android.music.cloudclient.OffersResponseJson;
import com.google.android.music.cloudclient.signup.SignupOfferTemplateJson;
import com.google.android.music.models.Coupon;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.purchase.Finsky;
import com.google.android.music.sync.SyncManager;
import com.google.android.music.sync.google.ConfigAlarmBroadcastReceiver;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.sync.ConfigSyncListener;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.common.base.Optional;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class TutorialUtils {
    public static boolean launchTutorialOnStartupIfNeeded(Activity hostActivity, MusicPreferences prefs) {
        boolean z = Gservices.getBoolean(hostActivity.getContentResolver(), "music_no_account_selected_auto_login", false);
        boolean isConnected = Factory.getNetworkConnectivityMonitor(hostActivity).isConnected();
        if (isConnected && Factory.getAnalysisExperimentsManager().isPeriodicallyUpsellFreeUsersActive()
                && shouldLaunchUpsellForFreeNonWoodstockUsers(prefs)) {
            prefs.setTutorialViewed(false);
        }
        if (!shouldLaunchStartupTutorial(isConnected, prefs.getSyncAccount() != null, z,
                prefs.isForceSignupEnabled(), prefs.wasTutorialViewed())) {
            return false;
        }
        startTutorialLaunchActivity(hostActivity, SignupNavigationContext.NEW_USER);
        return true;
    }

    static boolean shouldLaunchStartupTutorial(boolean connected, boolean hasAccount,
            boolean autoLoginWithoutAccount, boolean forceSignup, boolean tutorialViewed) {
        if (!connected) {
            return false;
        }
        return (autoLoginWithoutAccount && !hasAccount) || forceSignup || !tutorialViewed;
    }

    public static boolean shouldLaunchUpsellForFreeNonWoodstockUsers(MusicPreferences prefs) {
        if (prefs == null || prefs.isWoodstockEnabled() || prefs.isNautilusEnabled()) {
            return false;
        }
        int appStartCountForFreeUpsell = ConfigUtils.getAppStartCountForFreeUpsell();
        long appStartCountForFreeUpsellRevisionNumber = ConfigUtils.getAppStartCountForFreeUpsellRevisionNumber();
        if (appStartCountForFreeUpsell <= 0 || appStartCountForFreeUpsellRevisionNumber <= 0) {
            return false;
        }
        int remainingAppStartsForUpsell = prefs.getRemainingAppStartsForUpsell();
        if (remainingAppStartsForUpsell == -1) {
            remainingAppStartsForUpsell = ConfigUtils.getMinimumAppStartCountForFreeUpsell();
            prefs.setRemainingAppStartsForUpsell(remainingAppStartsForUpsell);
        }
        long appStartCountForFreeUpsellRevisionNumber2 = prefs.getAppStartCountForFreeUpsellRevisionNumber();
        if (appStartCountForFreeUpsellRevisionNumber2 <= 0) {
            prefs.setAppStartCountForFreeUpsellRevisionNumber(appStartCountForFreeUpsellRevisionNumber);
            appStartCountForFreeUpsellRevisionNumber2 = appStartCountForFreeUpsellRevisionNumber;
        }
        if (appStartCountForFreeUpsellRevisionNumber2 != appStartCountForFreeUpsellRevisionNumber) {
            prefs.setRemainingAppStartsForUpsell(ConfigUtils.getMinimumAppStartCountForFreeUpsell() - 1);
            return false;
        } else if (remainingAppStartsForUpsell == 0) {
            prefs.setRemainingAppStartsForUpsell(appStartCountForFreeUpsell);
            return true;
        } else {
            prefs.setRemainingAppStartsForUpsell(remainingAppStartsForUpsell - 1);
            return false;
        }
    }

    public static void startTutorialLaunchActivity(Activity hostActivity, SignupNavigationContext signupNavigationContext) {
        Factory.getMusicEventLogger(hostActivity).logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SIGNUP_LAUNCHED, signupNavigationContext.getSignupFlowEntryPoint());
        Intent intent = new Intent(hostActivity, TutorialLaunchActivity.class);
        intent.addFlags(335544320);
        intent.putExtra("signupNavigationContext", signupNavigationContext);
        hostActivity.startActivity(intent);
        hostActivity.finish();
    }

    public static boolean launchTutorialOnDemand(Activity hostActivity, SignupNavigationContext signupNavigationContext, boolean closeHostActivity) {
        return launchTutorialOnDemand(hostActivity, signupNavigationContext, closeHostActivity, Optional.absent());
    }

    public static boolean launchTutorialToTryNautilusWithMetajamIdDestination(Activity hostActivity, SignupNavigationContext signupNavigationContext, Optional<Coupon> coupon, String metajamIdDestination, boolean isRadioDestination, boolean autoPlay) {
        return launchTutorialOnDemand(hostActivity, signupNavigationContext, false, coupon, metajamIdDestination, null, isRadioDestination, autoPlay, true);
    }

    public static boolean launchTutorialToTryWoodstockWithPlaylistDestination(Activity hostActivity, SignupNavigationContext signupNavigationContext, String playlistShareTokenDestination, boolean isRadioDestination, boolean autoPlay) {
        return launchTutorialOnDemand(hostActivity, signupNavigationContext, true, Optional.absent(), null, playlistShareTokenDestination, isRadioDestination, autoPlay, false);
    }

    public static boolean launchTutorialToTryNautilusWithPlaylistDestination(Activity hostActivity, SignupNavigationContext signupNavigationContext, String playlistShareTokenDestination, Optional<Coupon> coupon, boolean isRadioDestination, boolean autoPlay) {
        return launchTutorialOnDemand(hostActivity, signupNavigationContext, true, coupon, null, playlistShareTokenDestination, isRadioDestination, autoPlay, true);
    }

    public static boolean launchTutorialToTryNautilus(Activity hostActivity, SignupNavigationContext signupNavigationContext, Optional<Coupon> coupon) {
        return launchTutorialOnDemand(hostActivity, signupNavigationContext, true, coupon, null, null, false, false, true);
    }

    private static boolean launchTutorialOnDemand(Activity hostActivity, SignupNavigationContext signupNavigationContext, boolean closeHostActivity, Optional<Coupon> coupon) {
        return launchTutorialOnDemand(hostActivity, signupNavigationContext, closeHostActivity, coupon, null, null, false, false, false);
    }

    private static boolean launchTutorialOnDemand(Activity hostActivity, SignupNavigationContext signupNavigationContext, boolean closeHostActivity, Optional<Coupon> coupon, String metajamIdDestination, String playlistShareTokenDestination, boolean isRadioDestination, boolean autoPlay, boolean preferTryNautilus) {
        if (!Factory.getNetworkConnectivityMonitor(hostActivity).isConnected()) {
            Log.i("Tutorial", "Skipping tutorial - no connectivity");
            return false;
        }
        Factory.getMusicEventLogger(hostActivity).logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SIGNUP_LAUNCHED, signupNavigationContext.getSignupFlowEntryPoint());
        hostActivity.startActivity(getTutorialLaunchActivityIntent(hostActivity, signupNavigationContext, coupon, metajamIdDestination, playlistShareTokenDestination, isRadioDestination, autoPlay, preferTryNautilus));
        if (closeHostActivity) {
            hostActivity.finish();
            return true;
        }
        return true;
    }

    public static Intent getTutorialLaunchActivityIntent(Context context, SignupNavigationContext signupNavigationContext, Optional<Coupon> coupon, String metajamIdDestination, String playlistShareTokenDestination, boolean isRadioDestination, boolean autoPlay, boolean preferTryNautilus) {
        Intent intent = new Intent(context, TutorialLaunchActivity.class);
        intent.addFlags(getIntentActivityFlags());
        intent.putExtra("forceTutorial", true);
        TutorialLaunchActivity.putCouponIntoIntent(intent, coupon);
        if (!TextUtils.isEmpty(metajamIdDestination)) {
            intent.putExtra("metajamIdDestination", metajamIdDestination);
        }
        if (!TextUtils.isEmpty(playlistShareTokenDestination)) {
            intent.putExtra("playlistShareTokenDestination", playlistShareTokenDestination);
        }
        intent.putExtra("isRadioDestination", isRadioDestination);
        intent.putExtra("autoPlay", autoPlay);
        intent.putExtra("signupNavigationContext", signupNavigationContext);
        intent.putExtra("preferTryNautilus", preferTryNautilus);
        return intent;
    }

    public static boolean launchTutorialToChooseAccount(Activity hostActivity, boolean changeAccountOnly) {
        Intent prepareChangeAccountIntent = prepareChangeAccountIntent(hostActivity, changeAccountOnly);
        if (prepareChangeAccountIntent == null) {
            return false;
        }
        Factory.getMusicEventLogger(hostActivity).logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SELECT_ACCOUNT, PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint.NEW_USER);
        hostActivity.startActivity(prepareChangeAccountIntent);
        return true;
    }

    public static boolean launchTutorialToChooseAccountForResult(Activity hostActivity, boolean changeAccountOnly, int requestCode) {
        Intent prepareChangeAccountIntent = prepareChangeAccountIntent(hostActivity, changeAccountOnly);
        if (prepareChangeAccountIntent == null) {
            return false;
        }
        Factory.getMusicEventLogger(hostActivity).logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SELECT_ACCOUNT, PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint.NEW_USER);
        hostActivity.startActivityForResult(prepareChangeAccountIntent, requestCode);
        return true;
    }

    public static boolean launchAccountChooserWithAccount(Activity hostActivity, boolean changeAccountOnly, Account account) {
        Intent prepareChangeAccountIntent = prepareChangeAccountIntent(hostActivity, changeAccountOnly);
        if (prepareChangeAccountIntent == null) {
            return false;
        }
        Factory.getMusicEventLogger(hostActivity).logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SELECT_ACCOUNT, PlayMusicLogClient.PlaylogMusicClientExtension.SignupFlowEntryPoint.NEW_USER);
        IntentUtils.setParcelable(prepareChangeAccountIntent, "accountToChangeTo", account);
        hostActivity.startActivity(prepareChangeAccountIntent);
        return true;
    }

    private static Intent prepareChangeAccountIntent(Activity hostActivity, boolean changeAccountsOnly) {
        if (!Factory.getNetworkConnectivityMonitor(hostActivity).isConnected()) {
            Log.i("Tutorial", "Skipping tutorial - no connectivity");
            return null;
        }
        Intent intent = new Intent(hostActivity, TutorialSelectAccountActivity.class);
        intent.putExtra("firstTimeTutorial", false);
        intent.putExtra("changeAccountOnly", changeAccountsOnly);
        intent.addFlags(335544320);
        intent.putExtra("signupNavigationContext", SignupNavigationContext.NEW_USER);
        return intent;
    }

    public static boolean launchUpsell(Activity hostActivity, SignupNavigationContext signupNavigationContext, boolean closeHostActivity) {
        return launchUpsell(hostActivity, signupNavigationContext, closeHostActivity, Optional.absent());
    }

    public static boolean launchUpsell(Context context, SignupNavigationContext signupNavigationContext) {
        return launchUpsell(context, signupNavigationContext, Optional.absent());
    }

    private static boolean launchUpsell(Activity hostActivity, SignupNavigationContext signupNavigationContext, boolean closeHostActivity, Optional<Coupon> coupon) {
        boolean launchUpsell = launchUpsell(hostActivity, signupNavigationContext, coupon);
        if (closeHostActivity) {
            hostActivity.finish();
        }
        return launchUpsell;
    }

    private static boolean launchUpsell(Context context, SignupNavigationContext signupNavigationContext, Optional<Coupon> coupon) {
        Intent intent;
        if (!Factory.getNetworkConnectivityMonitor(context).isConnected()) {
            Log.i("Tutorial", "Skipping upsell - no connectivity");
            return false;
        }
        Factory.getMusicEventLogger(context).logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SIGNUP_LAUNCHED, signupNavigationContext.getSignupFlowEntryPoint());
        if (Feature.get().isAdaptiveSignupEnabled(context, coupon.isPresent() ? coupon.get() : null)) {
            intent = new Intent(context, AdaptiveSignupActivity.class);
        } else {
            intent = new Intent(context, TutorialTryNautilusSinglePageActivity.class);
        }
        intent.addFlags(getIntentActivityFlags());
        intent.putExtra("signupNavigationContext", signupNavigationContext);
        TutorialLaunchActivity.putCouponIntoIntent(intent, coupon);
        context.startActivity(intent);
        return true;
    }

    private static void openTutorialActivity(Intent intent, PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep signupStep, Activity currentActivity) {
        SignupNavigationContext signupNavigationContextFromIntent = getSignupNavigationContextFromIntent(currentActivity.getIntent());
        Factory.getMusicEventLogger(currentActivity).logSignupStep(signupStep, signupNavigationContextFromIntent.getSignupFlowEntryPoint());
        openTutorialActivity(intent, currentActivity, signupNavigationContextFromIntent, true);
    }

    private static void openTutorialActivity(Intent intent, Activity currentActivity, SignupNavigationContext signupNavigationContext, boolean closeCurrentActivity) {
        String stringExtra = currentActivity.getIntent().getStringExtra("metajamIdDestination");
        String stringExtra2 = currentActivity.getIntent().getStringExtra("playlistShareTokenDestination");
        boolean booleanExtra = currentActivity.getIntent().getBooleanExtra("isRadioDestination", false);
        boolean booleanExtra2 = currentActivity.getIntent().getBooleanExtra("autoPlay", false);
        intent.addFlags(getIntentActivityFlags());
        intent.putExtra("signupNavigationContext", signupNavigationContext);
        intent.putExtra("metajamIdDestination", stringExtra);
        intent.putExtra("playlistShareTokenDestination", stringExtra2);
        intent.putExtra("isRadioDestination", booleanExtra);
        intent.putExtra("autoPlay", booleanExtra2);
        currentActivity.startActivity(intent);
        if (closeCurrentActivity) {
            currentActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getIntentActivityFlags() {
        return 335544320;
    }

    public static void openSelectAccountActivity(Activity currentActivity, boolean firstTimeTutorial, Coupon coupon) {
        Intent intent = new Intent(currentActivity, TutorialSelectAccountActivity.class);
        intent.putExtra("firstTimeTutorial", firstTimeTutorial);
        IntentUtils.setParcelable(intent, "coupon", coupon);
        openTutorialActivity(intent, PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SELECT_ACCOUNT, currentActivity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void activateNautilusAndFinishTutorial(final TutorialActivity tutorialActivity) {
        ConfigSyncListener activateNautilusAndStartSync = activateNautilusAndStartSync(tutorialActivity);
        if (activateNautilusAndStartSync != null) {
            activateNautilusAndStartSync.listenWithTimeout(new ConfigSyncListener.OnSyncCompleteCallback() { // from class: com.google.android.music.ui.tutorial.TutorialUtils$$Lambda$0
                private final TutorialActivity arg$1;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = tutorialActivity;
                }

                @Override // com.google.android.music.ui.sync.ConfigSyncListener.OnSyncCompleteCallback
                public void onSyncComplete(MusicPreferences musicPreferences) {
                    TutorialUtils.finishTutorialWithOptionalQuiz(this.arg$1);
                }
            }, Gservices.getLong(tutorialActivity.getContentResolver(), "music_sync_timeout_millis", 5000L), TimeUnit.MILLISECONDS);
            tutorialActivity.showLoading();
            return;
        }
        finishTutorialWithOptionalQuiz(tutorialActivity);
    }

    private static ConfigSyncListener activateNautilusAndStartSync(TutorialActivity currentActivity) {
        ConfigSyncListener configSyncListener;
        MusicPreferences prefs = currentActivity.getPrefs();
        Factory.getMusicEventLogger(currentActivity).logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.ALL_ACCESS_ACTIVATED, getSignupNavigationContextFromIntent(currentActivity.getIntent()).getSignupFlowEntryPoint());
        setStateForEnabledSubscription(currentActivity);
        if (Feature.isWaitForSyncAfterSignupEnabled(currentActivity)) {
            configSyncListener = new ConfigSyncListener(prefs);
            prefs.registerOnSharedPreferenceChangeListener(configSyncListener);
            currentActivity.setConfigSyncListener(configSyncListener);
        } else {
            Log.w("Tutorial", "Not waiting for config sync to finish.");
            configSyncListener = null;
        }
        SyncManager.requestSyncUserInitiatedWithReadStrategy(prefs, "frsf");
        return configSyncListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void finishTutorialWithOptionalQuiz(TutorialActivity currentActivity) {
        MusicPreferences prefs = currentActivity.getPrefs();
        finishTutorialPermanently(currentActivity, true, ConfigUtils.getHasNewUserQuizPermission() && ConfigUtils.isQuizEnabledOnSignUp() && prefs.allowUserQuiz(), prefs);
    }

    public static void openEnableNautilusActivity(Activity currentActivity, Account account, String offerId) {
        Intent buildStartIntent = EnableNautilusActivity.buildStartIntent(currentActivity, account, offerId);
        buildStartIntent.putExtra("signupNavigationContext", getSignupNavigationContextFromIntent(currentActivity.getIntent()));
        currentActivity.startActivityForResult(buildStartIntent, 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void openWarmWelcomeOrFinishTutorial(EntitlementStatusJson entitlements, OffersResponseJson offersResponseJson, Activity currentActivity, MusicPreferences prefs, boolean preferTryNautilus) {
        if (entitlements.isSignedUpForNautilus()) {
            setStateForEnabledSubscription(currentActivity);
            prefs.updateNautilusTimestamp();
            if (entitlements.isNautilusEnabledAndAvailable() && preferTryNautilus) {
                openTryNautilusActivity(offersResponseJson, currentActivity, null, true, true);
            } else if (ConfigUtils.canUpgradeToPartridge() && preferTryNautilus) {
                openFamilyTemplateActivity(offersResponseJson, null, currentActivity);
                currentActivity.finish();
            } else {
                finishTutorialPermanently(currentActivity, true, false, prefs);
            }
        } else if (preferTryNautilus && entitlements.isNautilusUpsellAvailable() && Finsky.isDirectPurchaseAvailable(currentActivity, prefs)) {
            openTryNautilusActivity(offersResponseJson, currentActivity, null, true, true);
        } else if (entitlements.isWoodstockAvailable()) {
            if (ConfigUtils.forceSignup() && Finsky.isDirectPurchaseAvailable(currentActivity, prefs)) {
                openTryNautilusActivity(offersResponseJson, currentActivity, null, false, true);
            } else {
                finishTutorialPermanently(currentActivity, false, false, prefs);
            }
        } else if (entitlements.isNautilusUpsellAvailable() && Finsky.isDirectPurchaseAvailable(currentActivity, prefs)) {
            openTryNautilusActivity(offersResponseJson, currentActivity, null, false, true);
        } else {
            finishTutorialPermanently(currentActivity, false, false, prefs);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void openTryNautilusActivity(OffersResponseJson offersResponseJson, Activity currentActivity, String templateId, boolean preferTryNautilus, boolean closeCurrentActivity) {
        SignupOfferTemplateJson signupOfferByTemplateId;
        Intent intent;
        SignupNavigationContext signupNavigationContextFromIntent = getSignupNavigationContextFromIntent(currentActivity.getIntent());
        if (tryLaunchingAdaptiveSignupActivity(currentActivity, signupNavigationContextFromIntent, closeCurrentActivity)) {
            return;
        }
        if (offersResponseJson == null) {
            Log.e("Tutorial", "Missing offer response");
            finishTutorialTemporarily(currentActivity);
            return;
        }
        if (TextUtils.isEmpty(templateId)) {
            signupOfferByTemplateId = offersResponseJson.getDefaultOffer();
        } else {
            signupOfferByTemplateId = offersResponseJson.getSignupOfferByTemplateId(templateId);
        }
        if (signupOfferByTemplateId == null || !signupOfferByTemplateId.isValid()) {
            Log.e("Tutorial", "Missing offer template or offer template is not valid");
            finishTutorialTemporarily(currentActivity);
            return;
        }
        int i = signupOfferByTemplateId.mType;
        if (i == 1) {
            intent = new Intent(currentActivity, SignupIndividualTemplateActivity.class);
        } else if (i == 2) {
            intent = new Intent(currentActivity, SignupIndividualWithExtraLinkTemplateActivity.class);
        } else if (i == 3) {
            intent = new Intent(currentActivity, SignupDualSharedTemplateActivity.class);
        } else {
            StringBuilder sb = new StringBuilder(58);
            sb.append("Unknown offer type for try nautilus activity : ");
            sb.append(i);
            Log.e("Tutorial", sb.toString());
            return;
        }
        TutorialWarmWelcomeActivity.putOfferIntoIntent(offersResponseJson, intent);
        intent.putExtra("preferTryNautilus", preferTryNautilus);
        intent.putExtra("templateId", templateId);
        TutorialLaunchActivity.putCouponIntoIntent(intent, Optional.fromNullable((Coupon) IntentUtils.getParcelable(currentActivity.getIntent(), "coupon")));
        openTutorialActivity(intent, currentActivity, signupNavigationContextFromIntent, closeCurrentActivity);
        Factory.getMusicEventLogger(currentActivity).logSignupWithOfferTemplate(signupOfferByTemplateId, signupNavigationContextFromIntent.getSignupFlowEntryPoint());
    }

    public static void openFamilyTemplateActivity(OffersResponseJson offersResponseJson, String templateId, Activity currentActivity) {
        SignupNavigationContext signupNavigationContextFromIntent = getSignupNavigationContextFromIntent(currentActivity.getIntent());
        if (tryLaunchingAdaptiveSignupActivity(currentActivity, signupNavigationContextFromIntent, true)) {
            return;
        }
        Intent intent = new Intent(currentActivity, SignupFamilyOnboardingActivity.class);
        SignupFamilyOnboardingActivity.putOfferIntoIntent(offersResponseJson, intent);
        SignupFamilyOnboardingActivity.putTemplateIdToIntent(templateId, intent);
        intent.putExtra("signupNavigationContext", signupNavigationContextFromIntent);
        currentActivity.startActivity(intent);
    }

    private static boolean tryLaunchingAdaptiveSignupActivity(Activity currentActivity, SignupNavigationContext signupNavigationContext, boolean closeCurrentActivity) {
        Coupon coupon = (Coupon) IntentUtils.getParcelable(currentActivity.getIntent(), "coupon");
        if (Feature.get().isAdaptiveSignupEnabled(currentActivity, coupon)) {
            Intent intent = new Intent(currentActivity, AdaptiveSignupActivity.class);
            TutorialLaunchActivity.putCouponIntoIntent(intent, Optional.fromNullable(coupon));
            openTutorialActivity(intent, currentActivity, signupNavigationContext, closeCurrentActivity);
            return true;
        }
        return false;
    }

    public static void finishTutorialPermanently(Activity tutorialActivity, boolean forceNautilus, boolean launchQuiz, MusicPreferences prefs) {
        prefs.setTutorialViewed(true);
        prefs.disableForceSignup();
        if (!forceNautilus) {
            Factory.getMusicEventLogger(tutorialActivity).logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SIGNUP_FINISHED, getSignupNavigationContextFromIntent(tutorialActivity.getIntent()).getSignupFlowEntryPoint());
        }
        TutorialFinishActivity.finishTutorialPermanently(tutorialActivity, forceNautilus, launchQuiz);
        tutorialActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void finishTutorialTemporarily(Activity tutorialActivity) {
        Factory.getMusicEventLogger(tutorialActivity).logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.SIGNUP_FINISHED, getSignupNavigationContextFromIntent(tutorialActivity.getIntent()).getSignupFlowEntryPoint());
        TutorialFinishActivity.finishTutorialTemporary(tutorialActivity);
        tutorialActivity.finish();
    }

    public static SignupNavigationContext getSignupNavigationContextFromIntent(Intent i) {
        if (i.hasExtra("signupNavigationContext")) {
            return (SignupNavigationContext) i.getSerializableExtra("signupNavigationContext");
        }
        Log.e("Tutorial", "Navigation context was not set correctly.");
        return SignupNavigationContext.UNKNOWN_SIGNUP_NAVIGATION_CONTEXT;
    }

    public static void setStateForEnabledSubscription(Context context) {
        Factory.getMusicPreferences(context).setTempNautilusStatus(NautilusStatus.GOT_NAUTILUS);
        ((AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, Factory.getClock().nowAsDate().getTime() + TimeUnit.MINUTES.toMillis(Gservices.getLong(context.getContentResolver(), MusicGservicesKeys.MUSIC_CONFIG_SYNC_ALARM_MIN, 15L)), PendingIntent.getBroadcast(context, 0, new Intent(context, ConfigAlarmBroadcastReceiver.class), 0));
    }

    public static void addFullscreenMarginToView(Context context, View viewToMove) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewToMove.getLayoutParams();
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + ViewUtils.getNotificationBarHeight(context), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        viewToMove.setLayoutParams(marginLayoutParams);
    }
}
