package com.google.android.play.drawer;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.support.v7.app.ActionBarDrawerToggle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.finsky.protos.nano.DocV2;
import com.google.android.play.R;
import com.google.android.play.dfe.api.PlayDfeApiProvider;
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.utils.PlayCommonLog;
import java.util.List;

/* loaded from: classes2.dex */
public class PlayDrawerLayout extends DrawerLayout implements DrawerLayout.DrawerListener {
    private AccountNameSanitizer mAccountNameSanitizer;
    private TextView mDockedActionView;
    private PlayDrawerAdapter mDrawerAdapter;
    private DrawerLayout.DrawerListener mDrawerListener;
    private ViewGroup mDrawerRoot;
    private float mDrawerSlideOffset;
    private int mDrawerState;
    private ActionBarDrawerToggle mDrawerToggle;
    private boolean mIsConfigured;
    private boolean mIsMiniProfile;
    private boolean mShowAccountSwitcher;
    private boolean mUseUserProfileEndpoint;

    /* loaded from: classes2.dex */
    public interface AccountNameSanitizer {
        String sanitize(Account account);
    }

    /* loaded from: classes2.dex */
    public interface DrawerDrawableRetriever {
        Drawable getDrawerDrawable(Resources res, boolean active);
    }

    /* loaded from: classes2.dex */
    public interface PlayDrawerContentClickListener {
        void onAccountListToggleButtonClicked(boolean isListExpanded);

        boolean onCurrentAccountClicked(boolean isLoaded, DocV2 profileDoc);

        void onDownloadToggleClicked(boolean isDownloadOnly);

        boolean onPrimaryActionClicked(PlayDrawerPrimaryAction primaryAction);

        boolean onSecondaryAccountClicked(String accountName);

        boolean onSecondaryActionClicked(PlayDrawerSecondaryAction secondaryAction);
    }

    /* loaded from: classes2.dex */
    public static class PlayDrawerPrimaryAction {
        public final Runnable actionSelectedRunnable;
        public final String actionText;
        public final int activeTextColorResId;
        public final String contentDescription;
        public final int defaultTextColorResId;
        public final int dotNotificationCount;
        public final boolean isActive;
        public final boolean isAvailableInDownloadOnly;
        public final boolean isChild;
        public boolean isDisabled;
        public final boolean isSeparator;
        private final int mActiveIconResId;
        private final int mIconResId;
        private final DrawerDrawableRetriever mRetriever;
        private final DrawerDrawableRetriever mSecondaryRetriever;
        public final int secondaryIconResId;
        public boolean shouldViewEnabledMatchActionEnabled;

        private PlayDrawerPrimaryAction() {
            this.shouldViewEnabledMatchActionEnabled = false;
            this.isDisabled = false;
            this.actionText = null;
            this.contentDescription = null;
            this.mIconResId = -1;
            this.mActiveIconResId = -1;
            this.secondaryIconResId = -1;
            this.defaultTextColorResId = -1;
            this.activeTextColorResId = -1;
            this.isActive = false;
            this.isAvailableInDownloadOnly = false;
            this.actionSelectedRunnable = null;
            this.isSeparator = true;
            this.isChild = false;
            this.dotNotificationCount = 0;
            this.mRetriever = null;
            this.mSecondaryRetriever = null;
        }

        public PlayDrawerPrimaryAction(String actionText, DrawerDrawableRetriever retriever, int defaultTextColorResId, int activeColorResId, boolean isActive, boolean isAvailableInDownloadOnly, Runnable actionSelectedRunnable) {
            this(actionText, retriever, null, defaultTextColorResId, activeColorResId, isActive, isAvailableInDownloadOnly, false, actionSelectedRunnable);
        }

        public PlayDrawerPrimaryAction(String actionText, DrawerDrawableRetriever retriever, DrawerDrawableRetriever secondaryRetriever, int defaultTextColorResId, int activeColorResId, boolean isActive, boolean isAvailableInDownloadOnly, boolean isChild, Runnable actionSelectedRunnable) {
            this(actionText, retriever, secondaryRetriever, defaultTextColorResId, activeColorResId, isActive, isAvailableInDownloadOnly, isChild, 0, actionSelectedRunnable, null);
        }

        public PlayDrawerPrimaryAction(String actionText, DrawerDrawableRetriever retriever, DrawerDrawableRetriever secondaryRetriever, int defaultTextColorResId, int activeColorResId, boolean isActive, boolean isAvailableInDownloadOnly, boolean isChild, int dotNotificationCount, Runnable actionSelectedRunnable, String contentDescription) {
            this.shouldViewEnabledMatchActionEnabled = false;
            this.isDisabled = false;
            this.actionText = actionText;
            this.defaultTextColorResId = defaultTextColorResId;
            this.activeTextColorResId = activeColorResId;
            this.secondaryIconResId = -1;
            this.isActive = isActive;
            this.isAvailableInDownloadOnly = isAvailableInDownloadOnly;
            this.actionSelectedRunnable = actionSelectedRunnable;
            this.mIconResId = 0;
            this.mActiveIconResId = 0;
            this.isSeparator = false;
            this.isChild = isChild;
            this.dotNotificationCount = dotNotificationCount;
            this.contentDescription = contentDescription;
            this.mRetriever = retriever;
            this.mSecondaryRetriever = secondaryRetriever;
        }

        public Drawable getDrawable(Resources res, boolean active) {
            int i;
            DrawerDrawableRetriever drawerDrawableRetriever = this.mRetriever;
            if (drawerDrawableRetriever != null) {
                return drawerDrawableRetriever.getDrawerDrawable(res, active);
            }
            if (active && (i = this.mActiveIconResId) > 0) {
                return res.getDrawable(i);
            }
            int i2 = this.mIconResId;
            if (i2 > 0) {
                return res.getDrawable(i2);
            }
            return null;
        }

        public Drawable getSecondaryDrawable(Resources res) {
            DrawerDrawableRetriever drawerDrawableRetriever = this.mSecondaryRetriever;
            if (drawerDrawableRetriever != null) {
                return drawerDrawableRetriever.getDrawerDrawable(res, true);
            }
            int i = this.secondaryIconResId;
            if (i > 0) {
                return res.getDrawable(i);
            }
            return null;
        }
    }

    /* loaded from: classes2.dex */
    public static class PlayDrawerSecondaryAction {
        public final Runnable actionSelectedRunnable;
        public final String actionText;
        public boolean isDisabled;

        public PlayDrawerSecondaryAction(String actionText, Runnable actionSelectedRunnable) {
            this.actionText = actionText;
            this.actionSelectedRunnable = actionSelectedRunnable;
        }
    }

    /* loaded from: classes2.dex */
    public static class PlayDrawerDockedAction {
        public final Runnable actionSelectedRunnable;
        public final String actionText;
        public final Drawable backgroundDrawable;
        public final Integer textColor;

        public PlayDrawerDockedAction(String actionText, Integer textColor, Drawable background, Runnable actionSelectedRunnable) {
            this.actionText = actionText;
            this.textColor = textColor;
            this.backgroundDrawable = background;
            this.actionSelectedRunnable = actionSelectedRunnable;
        }
    }

    /* loaded from: classes2.dex */
    public static class PlayDrawerDownloadSwitchConfig {
        public final String actionText;
        public final int checkedTextColor;
        public final boolean isChecked;
        public final int thumbDrawableId;
        public final int trackDrawableId;
        public final int uncheckedTextColor = 0;

        public PlayDrawerDownloadSwitchConfig(String actionText, int checkedTextColor, int trackDrawableId, int thumbDrawableId, boolean isChecked) {
            this.actionText = actionText;
            this.checkedTextColor = checkedTextColor;
            this.trackDrawableId = trackDrawableId;
            this.thumbDrawableId = thumbDrawableId;
            this.isChecked = isChecked;
        }
    }

    public PlayDrawerLayout(Context context) {
        this(context, null);
    }

    public PlayDrawerLayout(final Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mIsMiniProfile = false;
        this.mUseUserProfileEndpoint = false;
        this.mShowAccountSwitcher = true;
        setDrawerShadow(R.drawable.drawer_shadow, 8388611);
        super.setDrawerListener(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mDrawerRoot = (ViewGroup) findViewById(R.id.play_drawer_root);
        this.mDrawerAdapter = PlayDrawerAdapterFactory.createAdapter(findViewById(R.id.play_drawer_list));
        TextView textView = (TextView) findViewById(R.id.play_drawer_docked_action);
        this.mDockedActionView = textView;
        textView.setVisibility(8);
        if (Build.VERSION.SDK_INT >= 21) {
            this.mDrawerRoot.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener(this) { // from class: com.google.android.play.drawer.PlayDrawerLayout.1
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                    return insets.consumeSystemWindowInsets();
                }
            });
        }
    }

    public void configureNoToggle(Activity activity, boolean isAccountListExpanded, int actionBarHeight, PlayDfeApiProvider playDfeApiProvider, BitmapLoader bitmapLoader, PlayDrawerContentClickListener playDrawerContentClickListener) {
        if (this.mIsConfigured) {
            PlayCommonLog.wtf("PlayDrawer is already configured", new Object[0]);
        }
        this.mIsConfigured = true;
        setActionBarHeight(actionBarHeight);
        this.mDrawerAdapter.configure(activity, isAccountListExpanded, playDrawerContentClickListener, playDfeApiProvider, bitmapLoader, this, this.mIsMiniProfile, this.mAccountNameSanitizer, this.mUseUserProfileEndpoint, this.mShowAccountSwitcher, getPlayLogoId());
        setDrawerTitle(8388611, activity.getString(R.string.play_drawer_title));
    }

    public void updateContent(String currentAccountName, Account[] accounts, List<PlayDrawerPrimaryAction> primaryActions, PlayDrawerDownloadSwitchConfig downloadSwitchConfig, List<PlayDrawerSecondaryAction> secondaryActions, PlayDrawerDockedAction dockedAction) {
        checkIsConfigured();
        this.mDrawerAdapter.updateContent(currentAccountName, accounts, primaryActions, downloadSwitchConfig, secondaryActions);
        updateDockedAction(dockedAction);
    }

    private void updateDockedAction(final PlayDrawerDockedAction dockedAction) {
        Drawable drawable;
        if (dockedAction != null) {
            this.mDockedActionView.setVisibility(0);
            if (dockedAction.backgroundDrawable == null) {
                TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.colorPrimary});
                int color = obtainStyledAttributes.getColor(0, 0);
                obtainStyledAttributes.recycle();
                drawable = new ColorDrawable(color);
            } else {
                drawable = dockedAction.backgroundDrawable;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                this.mDockedActionView.setBackground(new RippleDrawable(ColorStateList.valueOf(getResources().getColor(R.color.play_ripple_light)), drawable, null));
            } else {
                this.mDockedActionView.setBackgroundDrawable(drawable);
            }
            if (dockedAction.textColor == null) {
                this.mDockedActionView.setTextColor(getResources().getColor(R.color.play_white));
            } else {
                this.mDockedActionView.setTextColor(dockedAction.textColor.intValue());
            }
            this.mDockedActionView.setText(dockedAction.actionText);
            this.mDockedActionView.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.play.drawer.PlayDrawerLayout.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    dockedAction.actionSelectedRunnable.run();
                }
            });
            return;
        }
        this.mDockedActionView.setVisibility(8);
        this.mDockedActionView.setOnClickListener(null);
    }

    public void setActionBarHeight(int customActionBarHeight) {
        checkIsConfigured();
        Resources resources = getResources();
        int i = resources.getDisplayMetrics().widthPixels;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.play_drawer_max_width);
        this.mDrawerRoot.getLayoutParams().width = Math.min(dimensionPixelSize, i - customActionBarHeight);
        this.mDrawerRoot.requestLayout();
    }

    public void setIsMiniProfile(boolean isMiniProfile) {
        this.mIsMiniProfile = isMiniProfile;
    }

    public void setUseUserProfileEndpoint(boolean useUserProfileEndpoint) {
        this.mUseUserProfileEndpoint = useUserProfileEndpoint;
    }

    public void setCurrentAvatarClickable(boolean clickable) {
        checkIsConfigured();
        this.mDrawerAdapter.setCurrentAvatarClickable(clickable);
    }

    private void checkIsConfigured() {
        if (!this.mIsConfigured) {
            PlayCommonLog.wtf("Play Drawer configure was not called", new Object[0]);
        }
    }

    public boolean isDrawerOpen() {
        checkIsConfigured();
        return isDrawerOpen(this.mDrawerRoot);
    }

    public void setDrawerToggle(ActionBarDrawerToggle toggle) {
        this.mDrawerToggle = toggle;
        if (toggle != null) {
            toggle.syncState();
        }
    }

    public void closeDrawer() {
        closeDrawer(true);
    }

    public void closeDrawer(boolean animate) {
        checkIsConfigured();
        if (isDrawerOpen(this.mDrawerRoot)) {
            closeDrawer(this.mDrawerRoot, animate);
        }
    }

    public void openDrawer() {
        checkIsConfigured();
        if (!isDrawerOpen(this.mDrawerRoot)) {
            openDrawer(this.mDrawerRoot);
        }
    }

    public void setDrawerIndicatorEnabled(boolean enabled) {
        checkIsConfigured();
        ActionBarDrawerToggle actionBarDrawerToggle = this.mDrawerToggle;
        if (actionBarDrawerToggle != null) {
            actionBarDrawerToggle.setDrawerIndicatorEnabled(enabled);
        }
    }

    public void syncDrawerIndicator() {
        checkIsConfigured();
        ActionBarDrawerToggle actionBarDrawerToggle = this.mDrawerToggle;
        if (actionBarDrawerToggle != null) {
            actionBarDrawerToggle.syncState();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        ActionBarDrawerToggle actionBarDrawerToggle;
        super.onConfigurationChanged(newConfig);
        if (this.mIsConfigured && (actionBarDrawerToggle = this.mDrawerToggle) != null) {
            actionBarDrawerToggle.onConfigurationChanged(newConfig);
        }
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        checkIsConfigured();
        ActionBarDrawerToggle actionBarDrawerToggle = this.mDrawerToggle;
        return actionBarDrawerToggle != null && actionBarDrawerToggle.onOptionsItemSelected(item);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerClosed(View drawerView) {
        ActionBarDrawerToggle actionBarDrawerToggle = this.mDrawerToggle;
        if (actionBarDrawerToggle != null) {
            actionBarDrawerToggle.onDrawerClosed(drawerView);
        }
        PlayDrawerAdapter playDrawerAdapter = this.mDrawerAdapter;
        if (playDrawerAdapter != null) {
            playDrawerAdapter.collapseAccountListIfNeeded();
        }
        DrawerLayout.DrawerListener drawerListener = this.mDrawerListener;
        if (drawerListener != null) {
            drawerListener.onDrawerClosed(drawerView);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerOpened(View drawerView) {
        ActionBarDrawerToggle actionBarDrawerToggle = this.mDrawerToggle;
        if (actionBarDrawerToggle != null) {
            actionBarDrawerToggle.onDrawerOpened(drawerView);
        }
        DrawerLayout.DrawerListener drawerListener = this.mDrawerListener;
        if (drawerListener != null) {
            drawerListener.onDrawerOpened(drawerView);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerSlide(View drawerView, float slideOffset) {
        if (this.mIsConfigured && this.mDrawerState == 2 && slideOffset < this.mDrawerSlideOffset) {
            this.mDrawerAdapter.collapseAccountListIfNeeded();
        }
        this.mDrawerSlideOffset = slideOffset;
        ActionBarDrawerToggle actionBarDrawerToggle = this.mDrawerToggle;
        if (actionBarDrawerToggle != null) {
            actionBarDrawerToggle.onDrawerSlide(drawerView, slideOffset);
        }
        DrawerLayout.DrawerListener drawerListener = this.mDrawerListener;
        if (drawerListener != null) {
            drawerListener.onDrawerSlide(drawerView, slideOffset);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerStateChanged(int newState) {
        this.mDrawerState = newState;
        ActionBarDrawerToggle actionBarDrawerToggle = this.mDrawerToggle;
        if (actionBarDrawerToggle != null) {
            actionBarDrawerToggle.onDrawerStateChanged(newState);
        }
        DrawerLayout.DrawerListener drawerListener = this.mDrawerListener;
        if (drawerListener != null) {
            drawerListener.onDrawerStateChanged(newState);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public final void setDrawerListener(DrawerLayout.DrawerListener listener) {
        this.mDrawerListener = listener;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        try {
            return super.onInterceptTouchEvent(ev);
        } catch (NullPointerException e) {
            return false;
        }
    }

    public void setAccountNameSanitizer(AccountNameSanitizer accountNameSanitizer) {
        this.mAccountNameSanitizer = accountNameSanitizer;
        PlayDrawerAdapter playDrawerAdapter = this.mDrawerAdapter;
        if (playDrawerAdapter != null) {
            playDrawerAdapter.setAccountNameSanitizer(accountNameSanitizer);
        }
    }

    protected void setDisableRpcRequests(boolean disable) {
        PlayDrawerAdapter playDrawerAdapter = this.mDrawerAdapter;
        if (playDrawerAdapter != null) {
            playDrawerAdapter.setDisableRpcRequests(disable);
        }
    }

    public int getPlayLogoId() {
        return R.layout.play_drawer_logo;
    }
}
