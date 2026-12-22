package com.google.android.music.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.NautilusStatus;
import com.google.android.music.R;
import com.google.android.music.StartupLatencyLogger;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.adaptivehome.AdaptiveHomeFragment;
import com.google.android.music.ui.common.ImmersiveModeUtils;
import com.google.android.music.ui.explore.BrowseStationsTabbedFragment;
import com.google.android.music.ui.explore.NewReleasesFragment;
import com.google.android.music.ui.explore.TopChartsFragment;
import com.google.android.music.ui.mylibrary.MyLibraryFragment;
import com.google.android.music.ui.mylibrary.PodcastsSectionFragment;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.navigation.ShortcutTrampolineActivity;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.FlavorsHelper;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PermissionUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class HomeActivity extends BaseActivity {
    private static boolean sHasAskedForPermissions;
    private Screen mCurrentScreen;
    private NautilusStatus mNautilusStatus;
    private Screen mTargetScreen;
    private boolean mContentObserverRegistered = false;
    private boolean mActivityStarted = false;
    private ContentObserver mContentObserver = new ContentObserver(new Handler()) { // from class: com.google.android.music.ui.HomeActivity.1
        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            HomeActivity.this.updateHasAudioState();
        }
    };

    /* loaded from: classes2.dex */
    public enum Screen {
        MAINSTAGE("mainstage", R.string.top_menu_mainstage, true, R.drawable.ic_drawer_listennow, R.drawable.ic_drawer_listennow_selected, null),
        ADAPTIVE_HOME("adaptive_home", R.string.top_menu_home, true, R.drawable.ic_drawer_home, R.drawable.ic_drawer_home_selected, null),
        RECENTS("recents", R.string.top_menu_recents, true, R.drawable.ic_drawer_recents, R.drawable.ic_drawer_recents_selected, null),
        TOP_CHARTS("top_charts", R.string.top_menu_top_charts, false, R.drawable.ic_drawer_topcharts, R.drawable.ic_drawer_topcharts_selected, null),
        NEW_RELEASES("new_releases", R.string.top_menu_new_releases, false, R.drawable.ic_drawer_newreleases, R.drawable.ic_drawer_newreleases_selected, null),
        PODCASTS("podcasts", R.string.top_menu_podcasts, true, R.drawable.ic_drawer_podcast, R.drawable.ic_drawer_podcast_selected, null),
        BROWSE_STATIONS("radio", R.string.top_menu_browse_stations, false, R.drawable.ic_drawer_radio, R.drawable.ic_drawer_radio_selected, null),
        MY_LIBRARY("library", R.string.top_menu_my_library, true, R.drawable.ic_drawer_mymusiclibrary, R.drawable.ic_drawer_mymusiclibrary_selected, ShortcutTrampolineActivity.StaticShortcut.MY_LIBRARY),
        SHOP("shop", R.string.top_menu_shop, false, R.drawable.ic_drawer_shop, R.drawable.ic_drawer_shop_selected, null),
        NO_CONTENT("nocontent", R.string.app_name, true, 0, 0, null),
        SETTINGS("settings", R.string.settings, true, 0, 0, null),
        HELP("help", R.string.help_title, true, 0, 0, null),
        ACCOUNT(PublicContentProviderConstants.Account.PATH, R.string.app_name, true, 0, 0, null),
        UPGRADE_TO_FAMILY("upgrade_to_family", R.string.upgrade_to_family_plan_title, true, 0, 0, null);
        
        private static final Map<Screen, Class<? extends Fragment>> DEFAULT_FRAGMENTS;
        private static final Map<Screen, Class<? extends Fragment>> EXPERIMENTAL_FRAGMENTS;
        private static final Map<String, Screen> TAG_TO_SCREEN = createTagToScreenMap();
        private final int mIconResourceId;
        private final boolean mInDownloadOnly;
        private final int mSelectedIconResourceId;
        private final String mTag;
        private final int mTitleResId;
        public final ShortcutTrampolineActivity.StaticShortcut shortcut;

        static {
            HashMap newHashMap = Maps.newHashMap();
            addCommonFragments(newHashMap);
            DEFAULT_FRAGMENTS = Collections.unmodifiableMap(newHashMap);
            HashMap newHashMap2 = Maps.newHashMap();
            addCommonFragments(newHashMap2);
            EXPERIMENTAL_FRAGMENTS = Collections.unmodifiableMap(newHashMap2);
        }

        private static void addCommonFragments(Map<Screen, Class<? extends Fragment>> map) {
            map.put(MAINSTAGE, MaterialMainstageFragment.class);
            map.put(ADAPTIVE_HOME, AdaptiveHomeFragment.class);
            map.put(RECENTS, MaterialRecentFragment.class);
            map.put(TOP_CHARTS, TopChartsFragment.class);
            map.put(NEW_RELEASES, NewReleasesFragment.class);
            map.put(MY_LIBRARY, MyLibraryFragment.class);
            map.put(PODCASTS, PodcastsSectionFragment.class);
            map.put(BROWSE_STATIONS, BrowseStationsTabbedFragment.class);
            map.put(NO_CONTENT, EmptyContentFragment.class);
        }

        private static Map<String, Screen> createTagToScreenMap() {
            Screen[] values;
            HashMap newHashMap = Maps.newHashMap();
            for (Screen screen : values()) {
                newHashMap.put(screen.mTag, screen);
            }
            return Collections.unmodifiableMap(newHashMap);
        }

        Screen(String tag, int titleResId, boolean inDownloadOnly, int iconResourceId, int selectedIconResourceId, ShortcutTrampolineActivity.StaticShortcut shortcut) {
            this.mTag = tag;
            this.mTitleResId = titleResId;
            this.mInDownloadOnly = inDownloadOnly;
            this.mIconResourceId = iconResourceId;
            this.mSelectedIconResourceId = selectedIconResourceId;
            this.shortcut = shortcut;
        }

        public String getTag() {
            return this.mTag;
        }

        public static Screen fromTag(String tag, Screen defaultValue) {
            Screen screen = TAG_TO_SCREEN.get(tag);
            return screen != null ? screen : defaultValue;
        }

        public String getTitle(Resources res) {
            return res.getString(this.mTitleResId);
        }

        public boolean isInDownloadOnly() {
            return this.mInDownloadOnly;
        }

        public int getIconResourceId() {
            return this.mIconResourceId;
        }

        private Map<Screen, Class<? extends Fragment>> getCurrentMap(Context context) {
            return Gservices.getBoolean(context.getContentResolver(), "music_enable_experimental_ui", false) ? EXPERIMENTAL_FRAGMENTS : DEFAULT_FRAGMENTS;
        }

        public int getSelectedIconResourceId() {
            return this.mSelectedIconResourceId;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Fragment createFragment(Context context) {
            Class<? extends Fragment> cls = getCurrentMap(context).get(this);
            Preconditions.checkNotNull(cls);
            try {
                return cls.newInstance();
            } catch (IllegalAccessException | InstantiationException e) {
                Log.e("MusicHomeActivity", "showSingleFragmentScreen", e);
                return null;
            }
        }

        public static Screen getLastVisitedScreen(MusicPreferences preferences) {
            return values()[preferences.getLastVisitedPositionInSideDrawer(getHomeScreen().ordinal())];
        }

        public static Screen getHomeScreen() {
            return Feature.get().isAdaptiveHomeEnabled() ? ADAPTIVE_HOME : MAINSTAGE;
        }

        public static Screen getActiveScreen(BaseActivity activity) {
            Bundle extras = activity.getIntent().getExtras();
            Screen screen = null;
            if (extras == null) {
                if (!(activity instanceof HomeActivity)) {
                    return null;
                }
                return getLastVisitedScreen(activity.getPreferences());
            }
            String string = extras.getString("music:home:screen");
            if (activity instanceof HomeActivity) {
                screen = getLastVisitedScreen(activity.getPreferences());
            }
            return fromTag(string, screen);
        }

        public boolean isPrimary() {
            switch (AnonymousClass3.$SwitchMap$com$google$android$music$ui$HomeActivity$Screen[ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return true;
                default:
                    return false;
            }
        }

        public boolean isSecondary() {
            switch (this) {
                case UPGRADE_TO_FAMILY:
                case SETTINGS:
                case HELP:
                    return true;
                default:
                    return false;
            }
        }

        public PlayMusicLogClient.PlaylogMusicClientExtension.Section getLoggingSection() {
            switch (AnonymousClass3.$SwitchMap$com$google$android$music$ui$HomeActivity$Screen[ordinal()]) {
                case 1:
                    return PlayMusicLogClient.PlaylogMusicClientExtension.Section.LISTEN_NOW;
                case 2:
                    return PlayMusicLogClient.PlaylogMusicClientExtension.Section.THRILLER;
                case 3:
                    return PlayMusicLogClient.PlaylogMusicClientExtension.Section.RECENTS;
                case 4:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    return PlayMusicLogClient.PlaylogMusicClientExtension.Section.UNKNOWN_SECTION;
                case 5:
                    return PlayMusicLogClient.PlaylogMusicClientExtension.Section.MY_LIBRARY;
                case 6:
                    return PlayMusicLogClient.PlaylogMusicClientExtension.Section.BROWSE_STATIONS;
                case 7:
                    return PlayMusicLogClient.PlaylogMusicClientExtension.Section.TOP_CHARTS;
                case 8:
                    return PlayMusicLogClient.PlaylogMusicClientExtension.Section.NEW_RELEASES;
                case 9:
                    return PlayMusicLogClient.PlaylogMusicClientExtension.Section.SHOP;
                default:
                    String valueOf = String.valueOf(getTag());
                    android.util.Log.wtf("MusicHomeActivity", valueOf.length() != 0 ? "Unknown navbar section: ".concat(valueOf) : new String("Unknown navbar section: "));
                    return PlayMusicLogClient.PlaylogMusicClientExtension.Section.UNKNOWN_SECTION;
            }
        }
    }

    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        setTheme(R.style.MusicActivityTheme);
        StartupLatencyLogger.getInstance().registerHomeActivityOnCreateBegin();
        super.onCreate(savedInstanceState);
        ImmersiveModeUtils.setupWindowInsetsListener(this);
        Intent intent = getIntent();
        Screen lastVisitedScreen = Screen.getLastVisitedScreen(getPreferences());
        if (intent.getBooleanExtra("homeFromLink", false)) {
            lastVisitedScreen = Screen.getHomeScreen();
            Factory.getMusicPreferences(this).setLastVisitedPosInSideDrawer(lastVisitedScreen.ordinal());
        }
        if (intent != null && (("android.intent.action.MAIN".equals(intent.getAction()) || intent.getBooleanExtra("allowTutorial", false)) && TutorialUtils.launchTutorialOnStartupIfNeeded(this, getPreferences()))) {
            return;
        }
        if (!sHasAskedForPermissions) {
            PermissionUtils.showPermissionsRequestIfNeeded(this);
            sHasAskedForPermissions = true;
        }
        String str = null;
        if (savedInstanceState == null) {
            if (intent != null) {
                savedInstanceState = intent.getExtras();
            } else {
                savedInstanceState = null;
            }
        }
        if (savedInstanceState != null) {
            str = savedInstanceState.getString("music:home:screen");
        }
        this.mTargetScreen = Screen.fromTag(str, lastVisitedScreen);
        handleDestinationIdsIfProvided();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode == 1) {
            PermissionUtils.onRequestPermissionsResult(this);
        }
    }

    @Override // com.google.android.music.ui.BaseActivity, android.app.Activity
    public void onActivityReenter(int resultCode, Intent data) {
        super.onActivityReenter(resultCode, data);
    }

    private void updateUIStateIfNeeded(NautilusStatus newStatus) {
        if (!this.mActivityStarted || this.mNautilusStatus == newStatus) {
            return;
        }
        if (this.mCurrentScreen == Screen.TOP_CHARTS || this.mCurrentScreen == Screen.NEW_RELEASES) {
            this.mTargetScreen = Screen.getHomeScreen();
        }
        this.mNautilusStatus = newStatus;
        registerMusicEventListeners();
        if (shouldShowLibraryForStatus(this.mNautilusStatus)) {
            if (getPreferences().isDownloadedOnlyMode() && !this.mTargetScreen.isInDownloadOnly()) {
                Toast.makeText(this, R.string.content_not_available_offline, 0).show();
                this.mTargetScreen = Screen.getHomeScreen();
                Factory.getMusicPreferences(this).setLastVisitedPosInSideDrawer(this.mTargetScreen.ordinal());
            }
            showSingleFragmentScreen(this.mTargetScreen);
        }
    }

    static boolean shouldShowLibraryForStatus(NautilusStatus status) {
        return status == NautilusStatus.GOT_NAUTILUS || status == NautilusStatus.UNAVAILABLE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        int i = AnonymousClass3.$SwitchMap$com$google$android$music$ui$HomeActivity$Screen[this.mTargetScreen.ordinal()];
        int i2 = 2;
        if (i == 1) {
            i2 = 1;
        } else if (i != 2) {
            i2 = 0;
        }
        StartupLatencyLogger.getInstance().registerHomeActivityStartupType(i2);
        this.mActivityStarted = true;
        updateUIStateIfNeeded(getPreferences().getNautilusStatus());
    }

    private void registerMusicEventListeners() {
        if (!this.mContentObserverRegistered) {
            getContentResolver().registerContentObserver(MusicContent.CONTENT_URI, true, this.mContentObserver);
            this.mContentObserverRegistered = true;
        }
        updateHasAudioState();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        FlavorsHelper.checkApplicationState(this);
        registerMusicEventListeners();
        StartupLatencyLogger.getInstance().registerHomeActivityOnResumeEnd();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.mContentObserverRegistered) {
            getContentResolver().unregisterContentObserver(this.mContentObserver);
            this.mContentObserverRegistered = false;
        }
    }

    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        this.mActivityStarted = false;
        StartupLatencyLogger.getInstance().registerHomeActivityOnStop();
        super.onStop();
    }

    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.google.android.music.ui.BaseActivity
    protected boolean useActionBarHamburger() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity
    public void onNewNautilusStatus(NautilusStatus newStatus) {
        super.onNewNautilusStatus(newStatus);
        updateUIStateIfNeeded(newStatus);
    }

    @Override // com.google.android.music.ui.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle savedInstanceState) {
        super.onSaveInstanceState(savedInstanceState);
        Screen screen = this.mCurrentScreen;
        if (screen != null) {
            savedInstanceState.putString("music:home:screen", screen.getTag());
        }
    }

    @Override // com.google.android.music.ui.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        String stringExtra;
        Intent intent2 = getIntent();
        if (!intent.hasExtra("music:home:screen") && "android.intent.action.MAIN".equals(intent.getAction()) && (stringExtra = intent2.getStringExtra("music:home:screen")) != null) {
            intent.putExtra("music:home:screen", stringExtra);
        }
        if (intent.getBooleanExtra("homeFromLink", false)) {
            this.mTargetScreen = Screen.getHomeScreen();
            Factory.getMusicPreferences(this).setLastVisitedPosInSideDrawer(this.mTargetScreen.ordinal());
        }
        super.onNewIntent(intent);
        if (!AppNavigation.areHomeIntentsEqual(intent2, intent)) {
            Bundle extras = intent.getExtras();
            this.mTargetScreen = Screen.fromTag(extras.getString("music:home:screen"), Screen.getLastVisitedScreen(getPreferences()));
            if (!getPreferences().isDownloadedOnlyMode() || this.mTargetScreen.isInDownloadOnly()) {
                handleMyLibraryTabExtraIfProvided(extras);
                showSingleFragmentScreen(this.mTargetScreen);
                handleDestinationIdsIfProvided();
                return;
            }
            Screen homeScreen = Screen.getHomeScreen();
            this.mTargetScreen = homeScreen;
            showSingleFragmentScreen(homeScreen);
            Factory.getMusicPreferences(this).setLastVisitedPosInSideDrawer(this.mTargetScreen.ordinal());
            Toast.makeText(this, R.string.content_not_available_offline, 0).show();
        }
    }

    private void handleMyLibraryTabExtraIfProvided(Bundle extras) {
        if (this.mTargetScreen == Screen.MY_LIBRARY && extras.containsKey("myLibraryTab")) {
            int i = extras.getInt("myLibraryTab");
            MyLibraryFragment myLibraryFragment = (MyLibraryFragment) getSupportFragmentManager().findFragmentByTag(Screen.MY_LIBRARY.getTag());
            if (myLibraryFragment != null) {
                myLibraryFragment.selectTab(i);
            } else {
                getPreferences().setLastVisitedPosInMyLibrary(i);
            }
        }
    }

    private void handleDestinationIdsIfProvided() {
        String stringExtra = getIntent().getStringExtra("metajamIdDestination");
        String stringExtra2 = getIntent().getStringExtra("playlistShareTokenDestination");
        boolean booleanExtra = getIntent().getBooleanExtra("isRadioDestination", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("autoPlay", false);
        if (!TextUtils.isEmpty(stringExtra)) {
            AppNavigation.openMetajamItem(this, stringExtra, booleanExtra, booleanExtra2);
        } else if (!TextUtils.isEmpty(stringExtra2) && getPreferences().isNautilusEnabled()) {
            AppNavigation.openPlaylist(this, stringExtra2, booleanExtra, booleanExtra2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSingleFragmentScreen(Screen screen) {
        if (getSupportFragmentManager().findFragmentByTag(screen.getTag()) == null) {
            prepareScreenChange(screen);
            replaceContent(screen.createFragment(this), false, screen.getTag());
            if (screen == Screen.NO_CONTENT) {
                setEmptyScreenShowing(true);
            } else {
                setEmptyScreenShowing(false);
                enableSideDrawer(true);
                showDrawerIfRequested();
                autoHideDrawerIfRequested();
            }
            supportInvalidateOptionsMenu();
        } else {
            prepareScreenChange(screen);
        }
        setTitle(this.mTargetScreen.mTitleResId);
    }

    private void prepareScreenChange(Screen newScreen) {
        this.mCurrentScreen = newScreen;
        setTitle(newScreen.mTitleResId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHasAudioState() {
        if (!MusicUtils.isContextValid(this)) {
            Log.v("MusicHomeActivity", "Context not valid, not updating hasAudio.");
        } else if (this.mNautilusStatus == NautilusStatus.GOT_NAUTILUS || ConfigUtils.isWoodstockUser()) {
            showSingleFragmentScreen(this.mTargetScreen);
        } else {
            MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.HomeActivity.2
                private boolean mHasAudio = false;

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void backgroundTask() {
                    boolean hasAudio = AudioContract.hasAudio(HomeActivity.this.getApplicationContext());
                    this.mHasAudio = hasAudio;
                    if (!hasAudio) {
                        boolean hasServerAudio = AudioContract.hasServerAudio(HomeActivity.this.getApplicationContext());
                        StringBuilder sb = new StringBuilder(36);
                        sb.append("No local audio. hasServerAudio=");
                        sb.append(hasServerAudio);
                        Log.i("MusicHomeActivity", sb.toString());
                    }
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void taskCompleted() {
                    boolean z = this.mHasAudio;
                    StringBuilder sb = new StringBuilder(29);
                    sb.append("Task complete. HasAudio=");
                    sb.append(z);
                    Log.v("MusicHomeActivity", sb.toString());
                    if (!MusicUtils.isContextValid(HomeActivity.this)) {
                        Log.v("MusicHomeActivity", "Context not valid, not showing content.");
                    } else if (!this.mHasAudio) {
                        HomeActivity.this.showSingleFragmentScreen(Screen.NO_CONTENT);
                    } else {
                        HomeActivity homeActivity = HomeActivity.this;
                        homeActivity.showSingleFragmentScreen(homeActivity.mTargetScreen);
                    }
                }
            });
        }
    }

    public static Intent newHomeActivityIntent(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.android.music.activitymanagement.TopLevelActivity");
        return intent;
    }

    public static Intent createHomeScreenIntent(Context context) {
        return createHomeScreenIntent(context, false);
    }

    public static Intent createHomeScreenIntent(Context context, boolean allowTutorial) {
        Intent newHomeActivityIntent = newHomeActivityIntent(context);
        newHomeActivityIntent.addFlags(67108864);
        newHomeActivityIntent.putExtra("allowTutorial", allowTutorial);
        return newHomeActivityIntent;
    }

    public static Intent createHomeScreenIntent(Context context, boolean allowTutorial, boolean fromLink) {
        Intent createHomeScreenIntent = createHomeScreenIntent(context, allowTutorial);
        createHomeScreenIntent.putExtra("homeFromLink", fromLink);
        return createHomeScreenIntent;
    }

    public static Intent createHomeScreenIntent(Context context, Screen target) {
        if (Feature.get().isStickyNavigationEnabled(context) && target.isPrimary()) {
            Factory.getMusicPreferences(context).setLastVisitedPosInSideDrawer(target.ordinal());
        }
        return createHomeScreenIntent(context).putExtra("music:home:screen", target.getTag());
    }

    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.ui.utils.HelpFeedbackUtil.HelpContext
    public String getHelpContext() {
        boolean isNautilusEnabled = getPreferences().isNautilusEnabled();
        boolean isNautilusOrWoodstockUser = getPreferences().isNautilusOrWoodstockUser();
        boolean isDownloadedOnlyMode = getPreferences().isDownloadedOnlyMode();
        int i = AnonymousClass3.$SwitchMap$com$google$android$music$ui$HomeActivity$Screen[this.mCurrentScreen.ordinal()];
        if (i == 1 || i == 2) {
            if (isDownloadedOnlyMode) {
                return "mobile_listen_device";
            }
            if (isNautilusOrWoodstockUser) {
                return "mobile_listen_all";
            }
            return "mobile_listen_free";
        } else if (i == 5) {
            if (isDownloadedOnlyMode) {
                return "mobile_library_device";
            }
            if (isNautilusOrWoodstockUser) {
                return "mobile_library_all";
            }
            return "mobile_library_free";
        } else if (i == 6) {
            if (isNautilusEnabled) {
                return "mobile_browse_stations";
            }
            return "mobile_browse_free";
        } else if (i == 7) {
            if (isNautilusEnabled) {
                return "mobile_charts_all";
            }
            return "mobile_charts_free";
        } else if (i == 8) {
            if (isNautilusEnabled) {
                return "mobile_releases_all";
            }
            return "mobile_releases_free";
        } else {
            return super.getHelpContext();
        }
    }

    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$HomeActivity$Screen = new int[Screen.values().length];
        static {
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.MAINSTAGE.ordinal()] = 1; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.ADAPTIVE_HOME.ordinal()] = 2; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.RECENTS.ordinal()] = 3; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.PODCASTS.ordinal()] = 4; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.MY_LIBRARY.ordinal()] = 5; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.BROWSE_STATIONS.ordinal()] = 6; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.TOP_CHARTS.ordinal()] = 7; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.NEW_RELEASES.ordinal()] = 8; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.SHOP.ordinal()] = 9; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.UPGRADE_TO_FAMILY.ordinal()] = 10; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.SETTINGS.ordinal()] = 11; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.HELP.ordinal()] = 12; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.NO_CONTENT.ordinal()] = 13; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$ui$HomeActivity$Screen[Screen.ACCOUNT.ordinal()] = 14; } catch (NoSuchFieldError ignored) {}
        }
    }
}
