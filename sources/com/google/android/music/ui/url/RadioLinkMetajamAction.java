package com.google.android.music.ui.url;

import android.net.Uri;
import com.google.android.music.api.MusicLinks;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.utils.OpenMetajamItemInfo;

/* loaded from: classes2.dex */
public class RadioLinkMetajamAction implements MusicUrlAction {
    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "music/r/m/*";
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
            AppNavigation.openRadioStationPreview(input.getActivity(), str, MusicContent.RadioStations.getTypeFromMetajamId(str).ordinal(), shareLinkText);
            return MusicUrlActionResult.newAllowActivityToFinish();
        }
        OpenMetajamItemInfo openMetajamItemInfo = new OpenMetajamItemInfo();
        openMetajamItemInfo.setItemId(str);
        openMetajamItemInfo.setAutoPlay(isAutoPlaySet);
        openMetajamItemInfo.setIsRadio(true);
        openMetajamItemInfo.setPlayFromListenNow(isListenNowParamSet);
        openMetajamItemInfo.setSignUpForced(isForceSignUpEnabled);
        openMetajamItemInfo.setLink(uri.toString());
        openMetajamItemInfo.setSignUpNonFamily(isForceSignUpNonFamilyEnabled);
        openMetajamItemInfo.setCoupon(MusicLinks.getCoupon(uri));
        input.getAppNavigationMetajamHelper().openMetajamItem(openMetajamItemInfo, input.getOpenMetajamItemCallback());
        return MusicUrlActionResult.newMustKeepActivityOpenForBackgroundWork();
    }
}
