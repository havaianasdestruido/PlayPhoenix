package com.google.android.music.ui;

import android.accounts.Account;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.SharedElementCallback;
import android.support.v4.content.ContextCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.view.MenuItemCompat;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.mediarouter.app.MediaRouteActionProvider;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.finsky.protos.nano.DocV2;
import com.google.android.music.Factory;
import com.google.android.music.NautilusStatus;
import com.google.android.music.R;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.document.Document;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackState;
import com.google.android.music.playback2.client.PlaybackStateListener;
import com.google.android.music.playback2.players.PlayerConstants;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.ui.HomeActivity;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.ads.BaseActivityBannerAdsView;
import com.google.android.music.ui.common.BackPressedListeningFragment;
import com.google.android.music.ui.common.ExpandingScrollView;
import com.google.android.music.ui.common.MusicSearchToolbar;
import com.google.android.music.ui.dialogs.AccountSwitchWarningDialogFragment;
import com.google.android.music.ui.dialogs.WoodstockUpsellDialogFragment;
import com.google.android.music.ui.mrp.UiMediaRouterController;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment;
import com.google.android.music.ui.playback.PlaybackKeyEventController;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.ui.utils.HelpFeedbackUtil;
import com.google.android.music.utils.AccessibilityUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.android.play.drawer.PlayDrawerLayout;
import com.google.android.play.utils.PlayCommonNetworkStack;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class BaseActivity extends LifecycleLoggedAppCompatActivity implements AccountSwitchWarningDialogFragment.OnAccountSwitchListener, HelpFeedbackUtil.HelpContext {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private BaseActivityBannerAdsView mBannerAdsView;
    private CloudQueuePromptManager mCloudQueuePromptManager;
    private Document mDocument;
    private boolean mDrawerRestoredStateOpen;
    private boolean mIsMediaRouterIntegrationEnabled;
    NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private boolean mNowPlayingScreenDisabled;
    private boolean mOnCreateHasRun;
    private PlayDrawerLayout mPlayDrawerLayout;
    private MusicSearchToolbar mPlaySearchToolbar;
    private PlaybackKeyEventController mPlaybackKeyEventController;
    private boolean mShowMrpVolumeDialog;
    private NoConnectionSnackbarManager mSnackbarManager;
    UIStateManager mUIStateManager;
    private UiMediaRouterControllerCallbackImpl mUiMediaRouterControllerCallback;
    protected Fragment mContentFragment = null;
    private NowPlayingController mNowPlayingControllerFragment = null;
    private boolean mSideDrawerEnabled = true;
    private boolean mEmptyScreenShowing = false;
    private boolean mDrawerAutoHide = true;
    private boolean mShowingFailureAlert = false;
    private ContentIdentifier mCurrentFailureDialogsMusicId = null;
    private Optional<UiMediaRouterController> mUiMediaRouterController = Optional.absent();
    private final PlayDrawerLayout.PlayDrawerContentClickListener mDrawerListener = new PlayDrawerLayout.PlayDrawerContentClickListener() { // from class: com.google.android.music.ui.BaseActivity.1
        @Override // com.google.android.play.drawer.PlayDrawerLayout.PlayDrawerContentClickListener
        public boolean onCurrentAccountClicked(boolean isLoaded, DocV2 profileDoc) {
            return false;
        }

        @Override // com.google.android.play.drawer.PlayDrawerLayout.PlayDrawerContentClickListener
        public boolean onSecondaryAccountClicked(String accountName) {
            BaseActivity.this.showAccountSwitchWarningDialog(accountName);
            return true;
        }

        @Override // com.google.android.play.drawer.PlayDrawerLayout.PlayDrawerContentClickListener
        public boolean onPrimaryActionClicked(PlayDrawerLayout.PlayDrawerPrimaryAction primaryAction) {
            primaryAction.actionSelectedRunnable.run();
            return true;
        }

        @Override // com.google.android.play.drawer.PlayDrawerLayout.PlayDrawerContentClickListener
        public boolean onSecondaryActionClicked(PlayDrawerLayout.PlayDrawerSecondaryAction secondaryAction) {
            secondaryAction.actionSelectedRunnable.run();
            return true;
        }

        @Override // com.google.android.play.drawer.PlayDrawerLayout.PlayDrawerContentClickListener
        public void onAccountListToggleButtonClicked(boolean isListExpanded) {
        }

        @Override // com.google.android.play.drawer.PlayDrawerLayout.PlayDrawerContentClickListener
        public void onDownloadToggleClicked(boolean isDownloadOnly) {
            BaseActivity baseActivity = BaseActivity.this;
            baseActivity.showUpsellOrFinishToggle(isDownloadOnly, baseActivity.getPreferences());
        }
    };
    private final PlaybackStateListener mPlaybackStateListener = new PlaybackStateListener() { // from class: com.google.android.music.ui.BaseActivity.2
        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onPlayStateChanged(int playerState) {
            if (!PlayerConstants.isError(playerState)) {
                if (BaseActivity.this.mShowingFailureAlert) {
                    BaseActivity.this.removeDialog(108);
                    return;
                }
                return;
            }
            BaseActivity.this.alertFailureIfNecessary(null, PlayerConstants.convertPlayerErrorToDownloadErrorType(playerState));
        }

        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onMediaSessionTokenChanged() {
            if (Build.VERSION.SDK_INT >= 21) {
                BaseActivity.this.setMediaControllerForActivity();
            }
        }

        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onTrackChanged(PlaybackState playbackState) {
            if (BaseActivity.this.mBannerAdsView != null) {
                BaseActivity.this.mBannerAdsView.onTrackChanged();
            }
        }
    };
    private DrawerLayout.SimpleDrawerListener mSimpleDrawerListener = new DrawerLayout.SimpleDrawerListener() { // from class: com.google.android.music.ui.BaseActivity.4
        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerClosed(View drawerView) {
            MusicPreferences preferences = BaseActivity.this.getPreferences();
            if (!preferences.wasSidePannelClosedOnce()) {
                preferences.setSidePannelWasClosedOnce(true);
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerOpened(View drawerView) {
            Factory.getMusicEventLogger().logNavBarOpened();
            AccessibilityUtils.announceTextForAccessibility((AccessibilityManager) BaseActivity.this.getSystemService("accessibility"), drawerView, BaseActivity.this.getResources().getString(R.string.drawer_open), DrawerLayout.class.getName(), BaseActivity.this.getPackageName());
            BaseActivity.this.mDrawerAutoHide = false;
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerStateChanged(int newState) {
            BaseActivity.this.supportInvalidateOptionsMenu();
        }
    };
    private final UIStateManager.UIStateChangeListener mUIStateChangeListener = new UIStateManager.UIStateChangeListener() { // from class: com.google.android.music.ui.BaseActivity.5
        @Override // com.google.android.music.ui.UIStateManager.UIStateChangeListener
        public void onAccountStatusUpdate(Account account, NautilusStatus newStatus) {
            BaseActivity.this.onNewNautilusStatus(newStatus);
            BaseActivity.this.updateMusicDrawer();
        }
    };
    private final BroadcastReceiver mVersionBlacklistBroadcastReceiver = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.ui.BaseActivity.11
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            if ("com.google.android.music.DEVICE_VERSION_BLACKLISTED".equals(intent.getAction())) {
                BaseActivity.this.getPreferences().setLastSeenBlacklistNotification(0L);
                BaseActivity.this.displayBlacklistAlertIfNecessary(true);
            }
        }
    };
    protected SharedPreferences.OnSharedPreferenceChangeListener mPrefChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.music.ui.BaseActivity.12
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
            if ("DisplayOptions".equals(key)) {
                BaseActivity.this.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.BaseActivity.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BaseActivity.this.updateMusicDrawer();
                    }
                });
            } else if ("EndpointApiary".equals(key) || "EndpointStreamAuth".equals(key) || "CastAppId".equals(key)) {
                BaseActivity.this.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.BaseActivity.12.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!BaseActivity.this.isActivityDestroyed()) {
                            BaseActivity.this.configureStatusBar(BaseActivity.this.mPlayDrawerLayout);
                        }
                    }
                });
            }
        }
    };

    @Override // com.google.android.music.ui.utils.HelpFeedbackUtil.HelpContext
    public String getHelpContext() {
        return "mobile_music_default";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUpsellOrFinishToggle(final boolean isDownloadOnly, final MusicPreferences prefs) {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.BaseActivity.3
            private volatile boolean mShouldShowUpsell = false;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mShouldShowUpsell = isDownloadOnly && prefs.isWoodstockUserAndEligibleForSubscription() && BaseActivity.this.mNetworkConnectivityMonitor.isConnected() && !AudioContract.hasAudio(BaseActivity.this);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (!BaseActivity.this.isActivityDestroyed() && this.mShouldShowUpsell) {
                    WoodstockUpsellDialogFragment.newInstance(ConfigUtils.getUpsellDrawerDownloadMessage(BaseActivity.this), ConfigUtils.getUpsellDrawerDownloadCta(BaseActivity.this), R.string.upsell_no_thanks, SignupNavigationContext.UPSELL_DRAWER_DOWNLOAD).show(BaseActivity.this.getSupportFragmentManager(), WoodstockUpsellDialogFragment.TAG);
                    BaseActivity.this.updateMusicDrawer();
                    return;
                }
                prefs.setDownloadOnlyMode(isDownloadOnly);
                BaseActivity.this.setResult(-2);
            }
        });
    }

    protected boolean getDrawerStateOpenDefault() {
        return false;
    }

    protected boolean getDrawerAutoHideDefault() {
        return getPreferences().wasSidePannelClosedOnce();
    }

    protected boolean usesActionBarOverlay() {
        return true;
    }

    protected boolean useActionBarHamburger() {
        return false;
    }

    protected boolean alwaysSupportsBannerAds() {
        return false;
    }

    protected void addBannerAdsView() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ad_content);
        if (viewGroup != null) {
            BaseActivityBannerAdsView baseActivityBannerAdsView = new BaseActivityBannerAdsView(this);
            this.mBannerAdsView = baseActivityBannerAdsView;
            viewGroup.addView(baseActivityBannerAdsView);
        }
    }

    protected void setBannerAdsForegroundState(BaseActivityBannerAdsView bannerAdsView) {
    }

    protected void setBannerAdsBackgroundState(BaseActivityBannerAdsView bannerAdsView) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Fragment getContent() {
        return getSupportFragmentManager().findFragmentById(R.id.content);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void replaceContent(Fragment fragment, boolean addToStack) {
        replaceContent(fragment, addToStack, null, -1, -1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void replaceContent(Fragment fragment, boolean addToStack, String tag) {
        replaceContent(fragment, addToStack, tag, -1, -1);
    }

    protected void replaceContent(Fragment fragment, boolean addToStack, String tag, int inAnim, int outAnim) {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        if (inAnim != -1 && outAnim != -1) {
            beginTransaction.setCustomAnimations(inAnim, outAnim);
        }
        if (tag != null) {
            beginTransaction.replace(R.id.content, fragment, tag);
        } else {
            beginTransaction.replace(R.id.content, fragment);
        }
        if (addToStack) {
            beginTransaction.addToBackStack(fragment.getClass().getSimpleName());
        }
        beginTransaction.commitAllowingStateLoss();
        this.mContentFragment = fragment;
        loadDocumentFromIntent();
        if (Build.VERSION.SDK_INT >= 21) {
            this.mPlayDrawerLayout.requestApplyInsets();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getBottomDrawer().getLayoutParams();
            marginLayoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.negative_shadow_height);
            getBottomDrawer().setLayoutParams(marginLayoutParams);
        }
    }

    private void loadDocumentFromIntent() {
        Bundle arguments;
        Fragment fragment = this.mContentFragment;
        if (fragment != null && (arguments = fragment.getArguments()) != null) {
            setFragmentDocument((Document) arguments.getParcelable("document"));
        }
    }

    protected void setFragmentDocument(Document doc) {
        this.mDocument = doc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Document getFragmentDocument() {
        return this.mDocument;
    }

    protected void setupNowPlayingBar() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag("nowplaying");
        if (findFragmentByTag == null) {
            FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
            if (this.mNowPlayingControllerFragment == null) {
                findFragmentByTag = new NowPlayingControllerFragment();
            }
            beginTransaction.add(findFragmentByTag, "nowplaying");
            beginTransaction.commit();
        } else {
            Preconditions.checkState(findFragmentByTag instanceof NowPlayingController);
        }
        this.mNowPlayingControllerFragment = (NowPlayingController) findFragmentByTag;
        ExpandingScrollView bottomDrawer = getBottomDrawer();
        bottomDrawer.getBackground().setAlpha(0);
        bottomDrawer.addListener(new ExpandingScrollView.ExpandingScrollViewListener() { // from class: com.google.android.music.ui.BaseActivity.6
            @Override // com.google.android.music.ui.common.ExpandingScrollView.ExpandingScrollViewListener
            public void onExpandingStateChanged(ExpandingScrollView drawer, ExpandingScrollView.ExpandingState oldState, ExpandingScrollView.ExpandingState newState) {
                int i;
                int dimensionPixelSize;
                if (BaseActivity.LOGV) {
                    String valueOf = String.valueOf(newState);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
                    sb.append("Bottom state changed: ");
                    sb.append(valueOf);
                    Log.d("MusicBaseActivity", sb.toString());
                }
                if (BaseActivity.this.mBannerAdsView != null) {
                    BaseActivity.this.mBannerAdsView.updateAdsState(newState);
                }
                if (newState != ExpandingScrollView.ExpandingState.HIDDEN) {
                    i = 262144;
                } else {
                    i = 393216;
                }
                BaseActivity.this.getContentContainer().setDescendantFocusability(newState != ExpandingScrollView.ExpandingState.FULLY_EXPANDED ? 262144 : 393216);
                drawer.setDescendantFocusability(i);
                if (newState == ExpandingScrollView.ExpandingState.HIDDEN) {
                    dimensionPixelSize = 0;
                } else {
                    dimensionPixelSize = BaseActivity.this.getResources().getDimensionPixelSize(R.dimen.nowplaying_screen_info_block_height);
                }
                ViewGroup viewGroup = (ViewGroup) BaseActivity.this.findViewById(R.id.parent_content);
                if (viewGroup != null && dimensionPixelSize != viewGroup.getPaddingBottom()) {
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), dimensionPixelSize);
                    viewGroup.requestLayout();
                }
            }

            @Override // com.google.android.music.ui.common.ExpandingScrollView.ExpandingScrollViewListener
            public void onMoving(ExpandingScrollView source, ExpandingScrollView.ExpandingState baseState, float ratio) {
            }

            @Override // com.google.android.music.ui.common.ExpandingScrollView.ExpandingScrollViewListener
            public void onDragStarted(ExpandingScrollView source, ExpandingScrollView.ExpandingState currentState) {
            }

            @Override // com.google.android.music.ui.common.ExpandingScrollView.ExpandingScrollViewListener
            public void onDragEnded(ExpandingScrollView source, ExpandingScrollView.ExpandingState endState) {
            }
        });
    }

    @Override // android.support.v7.app.AppCompatActivity
    public void setSupportActionBar(Toolbar toolbar) {
        super.setSupportActionBar(toolbar);
        if (toolbar == null) {
            return;
        }
        getSupportActionBar().setDisplayShowHomeEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        this.mPlayDrawerLayout.setDrawerToggle(new ActionBarDrawerToggle(this, this.mPlayDrawerLayout, R.string.play_drawer_open, R.string.play_drawer_close));
        this.mPlayDrawerLayout.setDrawerIndicatorEnabled(useActionBarHamburger());
        configureStatusBar(this.mPlayDrawerLayout);
        if (toolbar instanceof MusicSearchToolbar) {
            this.mPlaySearchToolbar = (MusicSearchToolbar) toolbar;
        }
    }

    protected void configureStatusBar(DrawerLayout drawer) {
        int i;
        if (getPreferences().isAnyDeveloperOverrideActive()) {
            i = R.color.play_books_primary;
        } else {
            i = R.color.app_color_primary;
        }
        drawer.setStatusBarBackgroundColor(ContextCompat.getColor(this, i));
    }

    public static void putExtraDrawerState(Intent intent, boolean startOpen, boolean autoHide) {
        intent.putExtra("music:base:drawer_state_open", startOpen);
        intent.putExtra("music:base:drawer_auto_hide", autoHide);
    }

    private void syncActionBarIconState() {
        this.mPlayDrawerLayout.syncDrawerIndicator();
    }

    private void updateDrawerLockMode() {
        this.mPlayDrawerLayout.setDrawerLockMode(this.mSideDrawerEnabled ? 0 : 1, 8388611);
    }

    public void enableSideDrawer(boolean enabled) {
        if (this.mSideDrawerEnabled != enabled) {
            this.mSideDrawerEnabled = enabled;
            updateDrawerLockMode();
        }
    }

    protected void updateMusicDrawer() {
        HomeMenuScreens.configureDrawer(this.mPlayDrawerLayout, this, HomeActivity.Screen.getActiveScreen(this));
    }

    public boolean isSideDrawerOpen() {
        return this.mPlayDrawerLayout.isDrawerOpen();
    }

    protected void openSideDrawer() {
        this.mPlayDrawerLayout.openDrawer();
    }

    public void closeSideDrawer() {
        this.mPlayDrawerLayout.closeDrawer();
    }

    public void closeSideDrawer(boolean animate) {
        this.mPlayDrawerLayout.closeDrawer(animate);
    }

    private void initializeDrawerState(Bundle bundle) {
        if (bundle != null) {
            this.mDrawerRestoredStateOpen = bundle.getBoolean("music:base:drawer_state_open", getDrawerStateOpenDefault());
            this.mDrawerAutoHide = bundle.getBoolean("music:base:drawer_auto_hide", true);
        }
        if (Log.isLoggable("MusicBaseActivity", 3)) {
            boolean z = this.mDrawerRestoredStateOpen;
            StringBuilder sb = new StringBuilder(34);
            sb.append("initializeDrawerState, open: ");
            sb.append(z);
            Log.d("MusicBaseActivity", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showDrawerIfRequested() {
        if (this.mDrawerRestoredStateOpen) {
            openSideDrawer();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void autoHideDrawerIfRequested() {
        if (this.mDrawerRestoredStateOpen && this.mDrawerAutoHide) {
            if (Log.isLoggable("MusicBaseActivity", 3)) {
                Log.d("MusicBaseActivity", "Scheduling side drawer to be closed");
            }
            this.mDrawerAutoHide = false;
            this.mPlayDrawerLayout.postDelayed(new Runnable() { // from class: com.google.android.music.ui.BaseActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    BaseActivity.this.closeSideDrawer();
                }
            }, 100L);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (isSideDrawerOpen()) {
            closeSideDrawer();
        } else if (getBottomDrawer().getExpandingState() == ExpandingScrollView.ExpandingState.FULLY_EXPANDED) {
            getBottomDrawer().collapse();
        } else if (getContent() instanceof BackPressedListeningFragment) {
            BackPressedListeningFragment backPressedListeningFragment = (BackPressedListeningFragment) getContent();
            if (backPressedListeningFragment.shouldHandleOnBackPressed()) {
                backPressedListeningFragment.handleOnBackPressed();
            } else {
                super.onBackPressed();
            }
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ViewGroup getContentContainer() {
        return (ViewGroup) findViewById(R.id.content);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MusicPreferences getPreferences() {
        return this.mUIStateManager.getPrefs();
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        this.mPlayDrawerLayout.onConfigurationChanged(newConfig);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void injectDependencies() {
        if (this.mUIStateManager == null) {
            this.mUIStateManager = UIStateManager.getInstance(this);
        }
        if (this.mNetworkConnectivityMonitor == null) {
            this.mNetworkConnectivityMonitor = Factory.getNetworkConnectivityMonitor(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedState) {
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        super.onCreate(savedState);
        injectDependencies();
        boolean z = true;
        this.mOnCreateHasRun = true;
        if (usesActionBarOverlay()) {
            supportRequestWindowFeature(9);
        }
        getWindow().setType(1);
        getWindow().setSoftInputMode(32);
        boolean showMrpVolumeDialog = CastUtils.showMrpVolumeDialog(this);
        this.mShowMrpVolumeDialog = showMrpVolumeDialog;
        if (!showMrpVolumeDialog) {
            setVolumeControlStream(3);
        }
        setContentView(R.layout.base_activity_content);
        if (!this.mNowPlayingScreenDisabled) {
            setupNowPlayingBar();
        }
        if (alwaysSupportsBannerAds()) {
            addBannerAdsView();
        }
        this.mUIStateManager.registerUIStateChangeListener(this.mUIStateChangeListener);
        PlayDrawerLayout playDrawerLayout = (PlayDrawerLayout) findViewById(R.id.drawer_container);
        this.mPlayDrawerLayout = playDrawerLayout;
        playDrawerLayout.setDrawerShadow(R.drawable.drawer_shadow, 8388611);
        PlayCommonNetworkStack playCommonNetworkStack = this.mUIStateManager.getPlayCommonNetworkStack();
        this.mPlayDrawerLayout.configureNoToggle(this, false, 0, playCommonNetworkStack.getPlayDfeApiProvider(), playCommonNetworkStack.getBitmapLoader(), this.mDrawerListener);
        this.mPlayDrawerLayout.setDrawerListener(this.mSimpleDrawerListener);
        updateDrawerLockMode();
        updateMusicDrawer();
        if (!getDrawerStateOpenDefault() && getPreferences().wasSidePannelClosedOnce()) {
            z = false;
        }
        this.mDrawerRestoredStateOpen = z;
        this.mDrawerAutoHide = getDrawerAutoHideDefault();
        if (savedState == null) {
            savedState = getIntent().getExtras();
        }
        initializeDrawerState(savedState);
        getPreferences().registerOnSharedPreferenceChangeListener(this.mPrefChangeListener);
        if (Build.VERSION.SDK_INT >= 21) {
            setMediaControllerForActivity();
        }
        if (this.mCloudQueuePromptManager == null) {
            this.mCloudQueuePromptManager = new CloudQueuePromptManager(this, getFragmentManager());
        }
        if (this.mSnackbarManager == null) {
            this.mSnackbarManager = new NoConnectionSnackbarManager(this, getContentContainer(), getPreferences(), this.mNetworkConnectivityMonitor);
        }
        if (this.mPlaybackKeyEventController == null) {
            this.mPlaybackKeyEventController = new PlaybackKeyEventController(this, PlaybackClient.getInstance(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMediaControllerForActivity() {
        this.mUIStateManager.addRunOnPlaybackServiceConnected(new Runnable() { // from class: com.google.android.music.ui.BaseActivity.8
            @Override // java.lang.Runnable
            public void run() {
                MediaSessionCompat.Token token;
                if (!BaseActivity.this.isActivityDestroyed() && (token = PlaybackClient.getInstance(BaseActivity.this).getPlaybackState().token) != null && token.getToken() != null) {
                    BaseActivity.this.setMediaController(new MediaController(BaseActivity.this, (MediaSession.Token) token.getToken()));
                }
            }
        });
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.app.Activity
    protected void onRestart() {
        super.onRestart();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        startMediaRouter();
    }

    private void startMediaRouter() {
        boolean z = getPreferences().isMediaRouteSupportEnabled() && getPreferences().hasStreamingAccount();
        this.mIsMediaRouterIntegrationEnabled = z;
        if (z && !this.mUiMediaRouterController.isPresent()) {
            Optional<UiMediaRouterController> uiMediaRouterController = this.mUIStateManager.getUiMediaRouterController();
            this.mUiMediaRouterController = uiMediaRouterController;
            if (uiMediaRouterController.isPresent()) {
                this.mUiMediaRouterControllerCallback = new UiMediaRouterControllerCallbackImpl();
                this.mUiMediaRouterController.get().addCallback(this.mUiMediaRouterControllerCallback);
            } else {
                Log.e("MusicBaseActivity", "UI MRP controller is absent.");
            }
        }
        if (PlaybackClient.getInstance(this).getPlaybackState().isInCloudQueue()) {
            setVolumeControlStream(RecyclerView.UNDEFINED_DURATION);
        } else {
            setVolumeControlStream(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        this.mUIStateManager.onResume();
        PlaybackClient.getInstance(this).registerListener(this.mPlaybackStateListener);
        if (Build.VERSION.SDK_INT >= 21) {
            setMediaControllerForActivity();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.music.DEVICE_VERSION_BLACKLISTED");
        registerReceiver(this.mVersionBlacklistBroadcastReceiver, intentFilter);
        displayBlacklistAlertIfNecessary(false);
        CloudQueuePromptManager cloudQueuePromptManager = this.mCloudQueuePromptManager;
        if (cloudQueuePromptManager != null) {
            cloudQueuePromptManager.registerReceiver();
        }
        this.mCloudQueuePromptManager.displayCloudQueuePromptIfNecessary();
        syncActionBarIconState();
        updateMusicDrawer();
        if (getSupportActionBar() != null && this.mPlayDrawerLayout == null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(!useActionBarHamburger());
        }
        BaseActivityBannerAdsView baseActivityBannerAdsView = this.mBannerAdsView;
        if (baseActivityBannerAdsView != null) {
            setBannerAdsForegroundState(baseActivityBannerAdsView);
            this.mBannerAdsView.onResume();
        }
        boolean clearNowPlayingOnNextResume = this.mUIStateManager.clearNowPlayingOnNextResume();
        if (!this.mNowPlayingScreenDisabled) {
            Preconditions.checkNotNull(this.mNowPlayingControllerFragment, "now playing screen should not be null by onResume.");
            if (clearNowPlayingOnNextResume) {
                requestOpenNowPlayingScreen();
            } else {
                getBottomDrawer().requestRedraw();
            }
        }
        this.mSnackbarManager.startMonitoring();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        this.mUIStateManager.onPause();
        PlaybackClient.getInstance(this).unregisterListener(this.mPlaybackStateListener);
        unregisterReceiver(this.mVersionBlacklistBroadcastReceiver);
        CloudQueuePromptManager cloudQueuePromptManager = this.mCloudQueuePromptManager;
        if (cloudQueuePromptManager != null) {
            cloudQueuePromptManager.unregisterReceiver();
        }
        BaseActivityBannerAdsView baseActivityBannerAdsView = this.mBannerAdsView;
        if (baseActivityBannerAdsView != null) {
            setBannerAdsBackgroundState(baseActivityBannerAdsView);
            this.mBannerAdsView.onPause();
        }
        this.mSnackbarManager.stopMonitoring();
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        super.onStop();
        if (this.mUiMediaRouterController.isPresent()) {
            if (this.mUiMediaRouterControllerCallback != null) {
                this.mUiMediaRouterController.get().removeCallback(this.mUiMediaRouterControllerCallback);
            }
            this.mUiMediaRouterController = Optional.absent();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        this.mUIStateManager.unregisterUIStateChangeListener(this.mUIStateChangeListener);
        getPreferences().unregisterOnSharedPreferenceChangeListener(this.mPrefChangeListener);
        BaseActivityBannerAdsView baseActivityBannerAdsView = this.mBannerAdsView;
        if (baseActivityBannerAdsView != null) {
            baseActivityBannerAdsView.onDestroyView();
        }
        if (this.mCloudQueuePromptManager != null) {
            this.mCloudQueuePromptManager = null;
        }
        super.onDestroy();
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle savedInstanceState) {
        super.onSaveInstanceState(savedInstanceState);
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        boolean isSideDrawerOpen = isSideDrawerOpen();
        this.mDrawerRestoredStateOpen = isSideDrawerOpen;
        savedInstanceState.putBoolean("music:base:drawer_state_open", isSideDrawerOpen);
        savedInstanceState.putBoolean("music:base:drawer_auto_hide", this.mDrawerAutoHide);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        super.onNewIntent(intent);
        setIntent(intent);
        initializeDrawerState(intent.getExtras());
        updateMusicDrawer();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.home_activity, menu);
        createMediaRouterOptionsMenu(menu);
        MusicSearchToolbar musicSearchToolbar = this.mPlaySearchToolbar;
        if (musicSearchToolbar != null) {
            musicSearchToolbar.configureSearchMenuItem(menu, R.id.search);
        }
        return super.onCreateOptionsMenu(menu);
    }

    private void createMediaRouterOptionsMenu(Menu menu) {
        if (!this.mIsMediaRouterIntegrationEnabled) {
            return;
        }
        ((MediaRouteActionProvider) MenuItemCompat.getActionProvider(menu.findItem(R.id.media_route_picker))).setRouteSelector(CastUtils.getMediaRouteSelector(this));
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        if (this.mEmptyScreenShowing) {
            setMenuVisibility(menu, R.id.search, false, false);
        }
        boolean showShareMenuItem = showShareMenuItem();
        setMenuVisibility(menu, R.id.share, showShareMenuItem, showShareMenuItem);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (this.mPlayDrawerLayout.onOptionsItemSelected(item)) {
            return true;
        }
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            if (isTaskRoot() && !(this instanceof HomeActivity)) {
                startActivity(HomeActivity.createHomeScreenIntent(this));
                finish();
            } else {
                onBackPressed();
            }
            return true;
        } else if (itemId == R.id.share) {
            Document document = this.mDocument;
            if (document != null) {
                AppNavigation.shareMetajamItem(this, document);
            } else {
                Toast.makeText(this, R.string.share_failure, 0).show();
                String valueOf = String.valueOf(toString());
                Log.e("MusicBaseActivity", valueOf.length() != 0 ? "Invalid document object found in ".concat(valueOf) : new String("Invalid document object found in "));
            }
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data == null) {
            Log.e("MusicBaseActivity", String.format("onActivityResult: received null Intent. requestCode=%s resultCode=%s", Integer.valueOf(requestCode), Integer.valueOf(resultCode)));
            return;
        }
        Bundle extras = data.getExtras();
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(requestCode);
        objArr[1] = Integer.valueOf(resultCode);
        objArr[2] = data;
        objArr[3] = extras == null ? "null" : DebugUtils.bundleToString(extras);
        Log.i("MusicBaseActivity", String.format("onActivityResult: requestCode=%s resultCode=%s data=%s extras=%s", objArr));
    }

    protected void setMenuVisibility(Menu menu, int id, boolean visible, boolean enabled) {
        MenuItem findItem = menu.findItem(id);
        if (findItem != null) {
            findItem.setVisible(visible);
            findItem.setEnabled(enabled);
        }
    }

    public ExpandingScrollView getBottomDrawer() {
        return (ExpandingScrollView) findViewById(R.id.bottom_drawer);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.app.Dialog onCreateDialog(final int r4, android.os.Bundle r5) {
        /*
            r3 = this;
            r0 = 108(0x6c, float:1.51E-43)
            if (r4 != r0) goto L40
            java.lang.String r0 = "errorType"
            int r0 = r5.getInt(r0)
            java.lang.String r1 = "musicId"
            android.os.Parcelable r5 = r5.getParcelable(r1)
            com.google.android.music.download.ContentIdentifier r5 = (com.google.android.music.download.ContentIdentifier) r5
            com.google.android.music.net.NetworkConnectivityMonitor r1 = r3.mNetworkConnectivityMonitor
            boolean r1 = r1.isUnmeteredWifiOrEthernetConnected()
            com.google.android.music.playback.ErrorInfo r0 = com.google.android.music.playback.ErrorInfo.createErrorInfo(r0, r3, r1)
            boolean r1 = r0.canShowAlert()
            if (r1 == 0) goto L40
            r3.mCurrentFailureDialogsMusicId = r5
            r5 = 1
            r3.mShowingFailureAlert = r5
            com.google.android.music.ui.BaseActivity$9 r5 = new com.google.android.music.ui.BaseActivity$9
            r5.<init>()
            android.support.v7.app.AlertDialog r5 = r0.createAlert(r3, r5)
            if (r5 != 0) goto L41
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>()
            java.lang.String r1 = "MusicBaseActivity"
            java.lang.String r2 = "Unexpected null alert"
            android.util.Log.wtf(r1, r2, r0)
            goto L41
        L40:
            r5 = 0
        L41:
            if (r5 == 0) goto L4b
            com.google.android.music.ui.BaseActivity$10 r0 = new com.google.android.music.ui.BaseActivity$10
            r0.<init>()
            r5.setOnDismissListener(r0)
        L4b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.ui.BaseActivity.onCreateDialog(int, android.os.Bundle):android.app.Dialog");
    }

    public void alertFailureIfNecessary(ContentIdentifier musicId, int errorType) {
        if (this.mShowingFailureAlert || isFinishing()) {
            return;
        }
        if (musicId != null && musicId.equals(this.mCurrentFailureDialogsMusicId)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("musicId", musicId);
        bundle.putInt("errorType", errorType);
        showDialog(108, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void displayBlacklistAlertIfNecessary(boolean bypassThrottle) {
        if (this.mShowingFailureAlert || isFinishing() || !ConfigUtils.isDeviceVersionBlacklisted()) {
            return;
        }
        MusicPreferences preferences = getPreferences();
        if (preferences.isDownloadedOnlyMode()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (!bypassThrottle && currentTimeMillis - preferences.getLastSeenBlacklistNotification() < 86400000) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("errorType", 17);
        preferences.setLastSeenBlacklistNotification(currentTimeMillis);
        showDialog(108, bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setNowPlayingScreenDisabled(boolean nowPlayingScreenDisabled) {
        Preconditions.checkState(!this.mOnCreateHasRun, "setNowPlayingScreenDisabled must be called before BaseActivity.onCreate runs");
        this.mNowPlayingScreenDisabled = nowPlayingScreenDisabled;
    }

    public boolean isEmptyScreenShowing() {
        return this.mEmptyScreenShowing;
    }

    public void setEmptyScreenShowing(boolean emptyScreenShowing) {
        this.mEmptyScreenShowing = emptyScreenShowing;
    }

    protected boolean showShareMenuItem() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onNewNautilusStatus(NautilusStatus newStatus) {
        if (Log.isLoggable("MusicBaseActivity", 4)) {
            String valueOf = String.valueOf(newStatus);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28);
            sb.append("onNewNautilusStatus status: ");
            sb.append(valueOf);
            Log.i("MusicBaseActivity", sb.toString());
        }
        supportInvalidateOptionsMenu();
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.SupportActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Optional<MusicSearchToolbar> musicSearchToolbar = getMusicSearchToolbar();
        if ((!musicSearchToolbar.isPresent() || musicSearchToolbar.get().isToolbarClosed()) && this.mPlaybackKeyEventController.handleDispatchKeyEvent(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (!this.mShowMrpVolumeDialog && this.mUiMediaRouterController.isPresent() && this.mUiMediaRouterController.get().onKeyDown(keyCode, event)) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    public void setRootVisibility(int visibility) {
        if (Build.VERSION.SDK_INT >= 21) {
            getWindow().setStatusBarColor(getResources().getColor(visibility == 0 ? R.color.overlay_status_bar_color : R.color.music_banner_color));
        }
        getContentContainer().setVisibility(visibility);
        BaseActivityBannerAdsView baseActivityBannerAdsView = this.mBannerAdsView;
        if (baseActivityBannerAdsView != null) {
            baseActivityBannerAdsView.setVisibility(visibility);
        }
    }

    public void forceImmersiveMode() {
        if (Build.VERSION.SDK_INT >= 21) {
            getContentContainer().requestApplyInsets();
        }
    }

    public void requestOpenNowPlayingScreen() {
        NowPlayingController nowPlayingController = this.mNowPlayingControllerFragment;
        if (nowPlayingController != null) {
            nowPlayingController.requestOpenNowPlayingScreen(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAccountSwitchWarningDialog(String selectedAccountName) {
        BaseAccountSwitchWarningDialogFragment baseAccountSwitchWarningDialogFragment = new BaseAccountSwitchWarningDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("accountName", selectedAccountName);
        FragmentUtils.addFragment(getSupportFragmentManager(), baseAccountSwitchWarningDialogFragment, bundle, "AccountSwitchWarningDialogFragment");
    }

    @Override // com.google.android.music.ui.dialogs.AccountSwitchWarningDialogFragment.OnAccountSwitchListener
    public void onAccountSwitch() {
        Account[] availableAccounts;
        AccountSwitchWarningDialogFragment accountSwitchWarningDialogFragment = (AccountSwitchWarningDialogFragment) getSupportFragmentManager().findFragmentByTag("AccountSwitchWarningDialogFragment");
        if (accountSwitchWarningDialogFragment == null) {
            return;
        }
        String string = accountSwitchWarningDialogFragment.getArguments().getString("accountName");
        for (Account account : MusicUtils.getAvailableAccounts(this)) {
            if (account.name.equals(string)) {
                TutorialUtils.launchAccountChooserWithAccount(this, false, account);
                return;
            }
        }
        Log.e("MusicBaseActivity", "The user clicked an account in the account switcher which does not appear in the available accounts.");
    }

    /* loaded from: classes2.dex */
    public static class BaseAccountSwitchWarningDialogFragment extends AccountSwitchWarningDialogFragment {
        private BaseActivity mParentActivity;

        @Override // android.support.v4.app.Fragment
        public void onAttach(Activity activity) {
            super.onAttach(activity);
            if (activity instanceof BaseActivity) {
                this.mParentActivity = (BaseActivity) activity;
                return;
            }
            throw new IllegalArgumentException("This dialog can only be attached to a BaseActivity derivative");
        }

        @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            super.onDismiss(dialog);
            this.mParentActivity.updateMusicDrawer();
        }

        @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialog) {
            super.onCancel(dialog);
            this.mParentActivity.updateMusicDrawer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class UiMediaRouterControllerCallbackImpl implements UiMediaRouterController.Callback {
        private UiMediaRouterControllerCallbackImpl() {
        }

        @Override // com.google.android.music.ui.mrp.UiMediaRouterController.Callback
        public void onVolumeControlStreamChangeRequested(int streamType) {
            BaseActivity.this.setVolumeControlStream(streamType);
        }

        @Override // com.google.android.music.ui.mrp.UiMediaRouterController.Callback
        public void onInvalidRouteSelected(MediaRouter.RouteInfo route) {
        }

        @Override // com.google.android.music.ui.mrp.UiMediaRouterController.Callback
        public void onRouteAvailabilityChange(boolean isAvailable) {
        }
    }

    @Override // android.app.Activity
    public void onActivityReenter(int resultCode, Intent data) {
        if ((Build.VERSION.SDK_INT == 21 || Build.VERSION.SDK_INT == 22) && resultCode == -2) {
            postponeEnterTransition();
            setExitSharedElementCallback(new SharedElementCallback(this) { // from class: com.google.android.music.ui.BaseActivity.13
                @Override // android.support.v4.app.SharedElementCallback
                public void onMapSharedElements(List<String> names, Map<String, View> sharedElements) {
                    sharedElements.clear();
                }
            });
            startPostponedEnterTransition();
        }
    }

    public Optional<MusicSearchToolbar> getMusicSearchToolbar() {
        return Optional.fromNullable(this.mPlaySearchToolbar);
    }

    public void openSearchToolbar() {
        Optional<MusicSearchToolbar> musicSearchToolbar = getMusicSearchToolbar();
        if (musicSearchToolbar.isPresent()) {
            musicSearchToolbar.get().openToolbar();
        }
    }
}
