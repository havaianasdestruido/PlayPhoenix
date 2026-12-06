package com.google.android.music.ui.url;

import android.net.Uri;
import com.google.android.music.api.MusicLinks;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.ui.mylibrary.RadioPageActivity;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class RadioLinkPlaylistAction implements MusicUrlAction {
    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "music/r/playlist/*";
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public MusicUrlActionResult run(Uri uri, MusicUrlActionContext input) {
        String str = uri.getPathSegments().get(3);
        String shareLinkText = MusicLinks.getShareLinkText(uri);
        boolean isForceSignUpEnabled = MusicLinks.isForceSignUpEnabled(uri);
        boolean isListenNowParamSet = MusicLinks.isListenNowParamSet(uri);
        boolean isAutoPlaySet = MusicLinks.isAutoPlaySet(uri);
        boolean isForceSignUpNonFamilyEnabled = MusicLinks.isForceSignUpNonFamilyEnabled(uri);
        if (!input.getMusicPreferences().isNautilusOrWoodstockUser() && !isForceSignUpEnabled && !isForceSignUpNonFamilyEnabled && input.getMusicPreferences().getSyncAccount() != null) {
            AppNavigation.openRadioStationPreview(input.getActivity(), str, MixDescriptor.Type.PLAYLIST_SEED.ordinal(), shareLinkText);
            return MusicUrlActionResult.newAllowActivityToFinish();
        } else if (input.getMusicPreferences().getSyncAccount() == null) {
            TutorialUtils.launchTutorialToTryWoodstockWithPlaylistDestination(input.getActivity(), SignupNavigationContext.FROM_LINK, str, true, isAutoPlaySet);
            return MusicUrlActionResult.newAllowActivityToFinish();
        } else if (ConfigUtils.shouldForceSignUp(isForceSignUpEnabled, isForceSignUpNonFamilyEnabled)) {
            TutorialUtils.launchTutorialToTryNautilusWithPlaylistDestination(input.getActivity(), SignupNavigationContext.FROM_LINK, str, MusicLinks.getCoupon(uri), true, isAutoPlaySet);
            return MusicUrlActionResult.newAllowActivityToFinish();
        } else if (isAutoPlaySet && isListenNowParamSet) {
            MusicUtils.playPlaylistRadioAndGoListenNow(input.getActivity(), str);
            return MusicUrlActionResult.newAllowActivityToFinish();
        } else {
            RadioPageActivity.launchRadioPageActivityForPlaylist(input.getActivity(), str, true, shareLinkText, isAutoPlaySet);
            return MusicUrlActionResult.newAllowActivityToFinish();
        }
    }
}
