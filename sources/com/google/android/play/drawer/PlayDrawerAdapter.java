package com.google.android.play.drawer;

import android.accounts.Account;
import android.content.Context;
import com.google.android.play.dfe.api.PlayDfeApiProvider;
import com.google.android.play.drawer.PlayDrawerLayout;
import com.google.android.play.image.BitmapLoader;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public interface PlayDrawerAdapter {
    void collapseAccountListIfNeeded();

    void configure(Context context, boolean isAccountListExpanded, PlayDrawerLayout.PlayDrawerContentClickListener playDrawerContentClickListener, PlayDfeApiProvider playDfeApiProvider, BitmapLoader bitmapLoader, PlayDrawerLayout playDrawerLayout, boolean isMiniProfile, PlayDrawerLayout.AccountNameSanitizer accountNameSanitizer, boolean useUserProfileEndpoint, boolean showAccountSwitcher, int playLogoId);

    void setAccountNameSanitizer(PlayDrawerLayout.AccountNameSanitizer accountNameSanitizer);

    void setCurrentAvatarClickable(boolean clickable);

    void setDisableRpcRequests(boolean disable);

    void updateContent(String currentAccountName, Account[] accounts, List<PlayDrawerLayout.PlayDrawerPrimaryAction> primaryActions, PlayDrawerLayout.PlayDrawerDownloadSwitchConfig downloadSwitchConfig, List<PlayDrawerLayout.PlayDrawerSecondaryAction> secondaryActions);
}
