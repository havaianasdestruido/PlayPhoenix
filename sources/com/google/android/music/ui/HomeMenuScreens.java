package com.google.android.music.ui;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.content.res.AppCompatResources;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.HomeActivity;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.navigation.ShortcutTrampolineActivity;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.play.drawer.PlayDrawerLayout;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeMenuScreens {
    public static List<HomeActivity.Screen> getMenuScreens(final Context context) {
        ArrayList arrayList = new ArrayList();
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            boolean z = true;
            boolean z2 = musicPreferences.hasStreamingAccount() && musicPreferences.isNautilusEnabled();
            boolean z3 = musicPreferences.hasStreamingAccount() && musicPreferences.isWoodstockEnabled();
            if (!z2 && !z3) {
                z = false;
            }
            Feature feature = Feature.get();
            arrayList.add(HomeActivity.Screen.getHomeScreen());
            if (feature.isStickyNavigationEnabled(context)) {
                arrayList.add(HomeActivity.Screen.RECENTS);
            }
            if (feature.isTopChartsEnabled(context)) {
                arrayList.add(HomeActivity.Screen.TOP_CHARTS);
            }
            if (feature.isNewReleasesEnabled(context)) {
                arrayList.add(HomeActivity.Screen.NEW_RELEASES);
            }
            arrayList.add(HomeActivity.Screen.MY_LIBRARY);
            if (musicPreferences.shouldShowPodcastsInHomeMenu()) {
                arrayList.add(HomeActivity.Screen.PODCASTS);
            }
            if (z && Feature.get().isBrowseStationEnabled()) {
                arrayList.add(HomeActivity.Screen.BROWSE_STATIONS);
            }
            if (musicPreferences.isShopEnabled()) {
                arrayList.add(HomeActivity.Screen.SHOP);
            }
            if (musicPreferences.isEligibleForFamilyUpgrade()) {
                arrayList.add(HomeActivity.Screen.UPGRADE_TO_FAMILY);
            }
            arrayList.add(HomeActivity.Screen.SETTINGS);
            arrayList.add(HomeActivity.Screen.HELP);
            return arrayList;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    private static List<PlayDrawerLayout.PlayDrawerPrimaryAction> getPrimaryActions(BaseActivity parent, List<HomeActivity.Screen> screens, HomeActivity.Screen activeScreen) {
        ArrayList arrayList = new ArrayList();
        for (HomeActivity.Screen screen : screens) {
            if (screen.isPrimary()) {
                arrayList.add(new PlayDrawerLayout.PlayDrawerPrimaryAction(screen.getTitle(parent.getResources()), new MusicDrawableRetriever(parent.getApplicationContext(), screen.getIconResourceId(), screen.getSelectedIconResourceId()), -1, R.color.play_music_secondary_text, screen.equals(activeScreen), screen.isInDownloadOnly(), new PlayDrawerScreenShimRunnable(screen, parent)));
            }
        }
        return arrayList;
    }

    private static List<PlayDrawerLayout.PlayDrawerSecondaryAction> getSecondaryActions(BaseActivity parent, List<HomeActivity.Screen> screens) {
        ArrayList arrayList = new ArrayList();
        for (HomeActivity.Screen screen : screens) {
            if (screen.isSecondary()) {
                arrayList.add(new PlayDrawerLayout.PlayDrawerSecondaryAction(screen.getTitle(parent.getResources()), new PlayDrawerScreenShimRunnable(screen, parent)));
            }
        }
        return arrayList;
    }

    private static PlayDrawerLayout.PlayDrawerDownloadSwitchConfig getDownloadSwitchConfig(BaseActivity parent) {
        if (parent.getPreferences().hasStreamingAccount()) {
            Resources resources = parent.getResources();
            return new PlayDrawerLayout.PlayDrawerDownloadSwitchConfig(resources.getString(R.string.downloaded_only), resources.getColor(R.color.app_color), Build.VERSION.SDK_INT >= 21 ? -1 : R.drawable.music_switch_track, Build.VERSION.SDK_INT >= 21 ? -1 : R.drawable.music_switch_thumb, parent.getPreferences().isDownloadedOnlyMode());
        }
        return null;
    }

    public static void configureDrawer(PlayDrawerLayout layout, BaseActivity activity, HomeActivity.Screen activeScreen) {
        String str;
        Account[] availableAccounts;
        PlayDrawerLayout.PlayDrawerDockedAction playDrawerDockedAction;
        String seletectedAccountForDisplay = activity.getPreferences().getSeletectedAccountForDisplay();
        if (TextUtils.isEmpty(seletectedAccountForDisplay)) {
            availableAccounts = new Account[0];
            str = "";
        } else {
            str = seletectedAccountForDisplay;
            availableAccounts = MusicUtils.getAvailableAccounts(activity);
        }
        List<HomeActivity.Screen> menuScreens = getMenuScreens(activity);
        if (!TextUtils.isEmpty(str) && Factory.getMusicPreferences(activity).isEligibleForSubscription()) {
            playDrawerDockedAction = new PlayDrawerLayout.PlayDrawerDockedAction(ConfigUtils.getUpsellDrawerCtaMessage(activity), null, new ColorDrawable(activity.getResources().getColor(R.color.upsell_background)), new LaunchTutorialDockedActionRunnable(activity, activity.getPreferences().isWoodstockEnabled()));
        } else {
            playDrawerDockedAction = null;
        }
        layout.updateContent(str, availableAccounts, getPrimaryActions(activity, menuScreens, activeScreen), getDownloadSwitchConfig(activity), getSecondaryActions(activity, menuScreens), playDrawerDockedAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class PlayDrawerScreenShimRunnable implements Runnable {
        private final BaseActivity mBaseActivity;
        private final HomeActivity.Screen mTargetScreen;

        private PlayDrawerScreenShimRunnable(HomeActivity.Screen targetScreen, BaseActivity baseActivity) {
            this.mTargetScreen = targetScreen;
            this.mBaseActivity = baseActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.mBaseActivity.getPreferences().isDownloadedOnlyMode() || this.mTargetScreen.isInDownloadOnly()) {
                if (Build.VERSION.SDK_INT >= 25 && this.mTargetScreen.shortcut != null) {
                    ShortcutTrampolineActivity.logShortcutActionTaken(this.mBaseActivity, this.mTargetScreen.shortcut);
                }
                Factory.getMusicEventLogger(this.mBaseActivity).logNavBarItemClicked(this.mTargetScreen.getLoggingSection());
                AppNavigation.showHomeScreen(this.mBaseActivity, this.mTargetScreen, false);
                return;
            }
            Toast.makeText(this.mBaseActivity, R.string.content_not_available_offline, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class LaunchTutorialDockedActionRunnable implements Runnable {
        private final BaseActivity mBaseActivity;
        private final boolean mIsWoodstock;

        private LaunchTutorialDockedActionRunnable(BaseActivity baseActivity, boolean isWoodstock) {
            this.mBaseActivity = baseActivity;
            this.mIsWoodstock = isWoodstock;
        }

        @Override // java.lang.Runnable
        public void run() {
            SignupNavigationContext signupNavigationContext;
            BaseActivity baseActivity = this.mBaseActivity;
            if (this.mIsWoodstock) {
                signupNavigationContext = SignupNavigationContext.UPSELL_DRAWER;
            } else {
                signupNavigationContext = SignupNavigationContext.FROM_DRAWER;
            }
            TutorialUtils.launchUpsell((Activity) baseActivity, signupNavigationContext, false);
            this.mBaseActivity.closeSideDrawer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class MusicDrawableRetriever implements PlayDrawerLayout.DrawerDrawableRetriever {
        private final int mActiveIconResId;
        private final Context mContext;
        private final int mIconResId;

        public MusicDrawableRetriever(Context context, int iconResId, int activeIconResId) {
            Preconditions.checkNotNull(context);
            this.mContext = context;
            this.mIconResId = iconResId;
            this.mActiveIconResId = activeIconResId;
        }

        @Override // com.google.android.play.drawer.PlayDrawerLayout.DrawerDrawableRetriever
        public Drawable getDrawerDrawable(Resources res, boolean active) {
            if (active) {
                return AppCompatResources.getDrawable(this.mContext, this.mActiveIconResId);
            }
            return AppCompatResources.getDrawable(this.mContext, this.mIconResId);
        }
    }
}
