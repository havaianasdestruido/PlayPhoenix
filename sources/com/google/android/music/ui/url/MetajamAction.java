package com.google.android.music.ui.url;

import android.net.Uri;
import com.google.android.music.api.MusicLinks;
import com.google.android.music.models.Coupon;
import com.google.android.music.utils.OpenMetajamItemInfo;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class MetajamAction implements MusicUrlAction {
    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "music/m/*";
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public MusicUrlActionResult run(Uri uri, MusicUrlActionContext input) {
        String lastPathSegment = uri.getLastPathSegment();
        boolean isForceSignUpEnabled = MusicLinks.isForceSignUpEnabled(uri);
        boolean isSignUpIfNeededSet = MusicLinks.isSignUpIfNeededSet(uri);
        boolean isAutoPlaySet = MusicLinks.isAutoPlaySet(uri);
        boolean isListenNowParamSet = MusicLinks.isListenNowParamSet(uri);
        boolean isGSASoundSearchResult = MusicLinks.isGSASoundSearchResult(uri);
        boolean isForceSignUpNonFamilyEnabled = MusicLinks.isForceSignUpNonFamilyEnabled(uri);
        Optional<Coupon> coupon = MusicLinks.getCoupon(uri);
        OpenMetajamItemInfo openMetajamItemInfo = new OpenMetajamItemInfo();
        openMetajamItemInfo.setItemId(lastPathSegment);
        openMetajamItemInfo.setSignUpForced(isForceSignUpEnabled);
        openMetajamItemInfo.setSignUpIfNeeded(isSignUpIfNeededSet);
        openMetajamItemInfo.setLink(uri.toString());
        openMetajamItemInfo.setAutoPlay(isAutoPlaySet);
        openMetajamItemInfo.setCoupon(coupon);
        openMetajamItemInfo.setPlayFromListenNow(isListenNowParamSet);
        openMetajamItemInfo.setIsGSASoundSearch(isGSASoundSearchResult);
        openMetajamItemInfo.setSignUpNonFamily(isForceSignUpNonFamilyEnabled);
        input.getAppNavigationMetajamHelper().openMetajamItem(openMetajamItemInfo, input.getOpenMetajamItemCallback());
        return MusicUrlActionResult.newMustKeepActivityOpenForBackgroundWork();
    }
}
