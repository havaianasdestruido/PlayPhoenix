package com.google.android.music.ui.url;

import android.net.Uri;
import android.widget.Toast;
import com.google.android.music.R;
import com.google.android.music.api.MusicLinks;
import com.google.android.music.models.Coupon;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class ListenNowAction implements MusicUrlAction {
    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "music/listen";
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public MusicUrlActionResult run(Uri uri, MusicUrlActionContext input) {
        if (MusicLinks.isForceSignUpEnabled(uri)) {
            return handleSignUp(uri, input);
        }
        if (MusicLinks.isForceSignUpNonFamilyEnabled(uri)) {
            return handleSignUpNonFamily(uri, input);
        }
        if (MusicLinks.isManageDeviceParameterSet(uri)) {
            return handleSettings(uri, input);
        }
        if (MusicLinks.isManageFormOfPaymentParameterSet(uri)) {
            return handleManageFop(input);
        }
        return handleDefault(uri, input);
    }

    private MusicUrlActionResult handleDefault(Uri uri, MusicUrlActionContext input) {
        AppNavigation.goHome(input.getActivity(), !MusicLinks.isSkipWarmWelcomeSet(uri));
        return MusicUrlActionResult.newAllowActivityToFinish();
    }

    private MusicUrlActionResult handleSignUpNonFamily(Uri uri, MusicUrlActionContext input) {
        return handleSignup(uri, input, ConfigUtils.isNautilusPurchaseAvailable());
    }

    private MusicUrlActionResult handleSignUp(Uri uri, MusicUrlActionContext input) {
        return handleSignup(uri, input, ConfigUtils.isNautilusPurchaseAvailable() || ConfigUtils.canUpgradeToPartridge());
    }

    private MusicUrlActionResult handleSignup(Uri uri, MusicUrlActionContext input, boolean userElligibleForSignup) {
        Optional<Coupon> coupon = MusicLinks.getCoupon(uri);
        if (userElligibleForSignup) {
            if (!TutorialUtils.launchTutorialToTryNautilus(input.getActivity(), SignupNavigationContext.FROM_LINK, coupon)) {
                AppNavigation.goHome(input.getActivity());
            }
            return MusicUrlActionResult.newAllowActivityToFinish();
        }
        if (input.getMusicPreferences().isNautilusEnabled() && coupon.isPresent()) {
            Toast.makeText(input.getActivity(), input.getActivity().getString(R.string.coupon_toast_already_nautilus), 1).show();
        }
        AppNavigation.goHome(input.getActivity());
        return MusicUrlActionResult.newAllowActivityToFinish();
    }

    private MusicUrlActionResult handleSettings(Uri uri, MusicUrlActionContext input) {
        AppNavigationHelper.tryStartManageDevices(input.getActivity(), false);
        return MusicUrlActionResult.newAllowActivityToFinish();
    }

    private MusicUrlActionResult handleManageFop(MusicUrlActionContext input) {
        AppNavigationHelper.tryStartSettings(input.getActivity(), true);
        return MusicUrlActionResult.newAllowActivityToFinish();
    }
}
