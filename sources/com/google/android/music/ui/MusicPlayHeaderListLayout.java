package com.google.android.music.ui;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.support.v7.widget.Toolbar;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.content.ContentFiltersManager;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.common.MusicSearchToolbar;
import com.google.android.music.ui.search.FirstEntityPaddingDecoration;
import com.google.android.music.ui.search.SearchSuggestionAdapter;
import com.google.android.music.ui.search.SearchUIController;
import com.google.android.music.ui.tutorial.FoplessUpsellHelper;
import com.google.android.music.utils.ApplicationCacheManager;
import com.google.android.music.utils.MusicUtils;
import com.google.android.play.headerlist.PlayHeaderListLayout;
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.search.PlaySearchAdapter;
import com.google.android.play.search.PlaySearchToolbar;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class MusicPlayHeaderListLayout extends PlayHeaderListLayout {
    private volatile boolean mAttachedToWindow;
    private View.OnClickListener mBannerOnClickListener;
    private TextView mBannerTextView;
    protected BaseActivity mBaseActivity;
    ContentFiltersManager mContentFiltersManager;
    MusicEventLogger mEventLogger;
    private FoplessUpsellHelper mFoplessUpsellHelper;
    MusicPreferences mMusicPreferences;
    private SharedPreferences.OnSharedPreferenceChangeListener mPrefChangeListener;
    protected MusicPreferences mPreferences;
    private Runnable mRemoveDownloadOnlyRunnable;
    private View.OnClickListener mRestrictionsEnabledOnClickListener;
    private boolean mTurningOffBanner;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$MusicPlayHeaderListLayout(View view) {
        Context context = getContext();
        Toast.makeText(context, R.string.background_restriction_howto_hints, 1).show();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setFlags(268435456);
        String valueOf = String.valueOf(context.getPackageName());
        intent.setData(Uri.parse(valueOf.length() != 0 ? "package:".concat(valueOf) : new String("package:")));
        context.startActivity(intent);
    }

    public MusicPlayHeaderListLayout(Context context) {
        this(context, null);
    }

    public MusicPlayHeaderListLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MusicPlayHeaderListLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mTurningOffBanner = false;
        this.mAttachedToWindow = false;
        this.mPrefChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.music.ui.MusicPlayHeaderListLayout.1
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, final String key) {
                if (MusicPlayHeaderListLayout.this.mAttachedToWindow) {
                    MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.MusicPlayHeaderListLayout.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MusicPlayHeaderListLayout.this.mAttachedToWindow) {
                                if ("ExplicitRestrictedByParentControl".equals(key) || "DisplayOptions".equals(key) || "lastConfigSync".equals(key)) {
                                    MusicPlayHeaderListLayout.this.configureHeaderBanner();
                                }
                            }
                        }
                    }, MusicPlayHeaderListLayout.this.getContext());
                }
            }
        };
        this.mBannerOnClickListener = new View.OnClickListener() { // from class: com.google.android.music.ui.MusicPlayHeaderListLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (MusicPlayHeaderListLayout.this.mTurningOffBanner) {
                    return;
                }
                if (!MusicPlayHeaderListLayout.this.mPreferences.isExplicitRestrictedByParentControl()) {
                    MusicPlayHeaderListLayout.this.mTurningOffBanner = true;
                    if (MusicPlayHeaderListLayout.this.mRemoveDownloadOnlyRunnable == null) {
                        MusicPlayHeaderListLayout.this.mRemoveDownloadOnlyRunnable = new Runnable() { // from class: com.google.android.music.ui.MusicPlayHeaderListLayout.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (MusicPlayHeaderListLayout.this.mPreferences != null) {
                                    MusicPlayHeaderListLayout.this.mPreferences.setDownloadOnlyMode(false);
                                    MusicPlayHeaderListLayout.this.mTurningOffBanner = false;
                                }
                            }
                        };
                    }
                    MusicPlayHeaderListLayout.this.setTemporaryBannerText(R.string.turning_off_download, MusicPlayHeaderListLayout.this.mRemoveDownloadOnlyRunnable);
                    return;
                }
                MusicPlayHeaderListLayout.this.mContentFiltersManager.getContentFilterActivityIntent(new ContentFiltersManager.Callback() { // from class: com.google.android.music.ui.MusicPlayHeaderListLayout.2.1
                    @Override // com.google.android.music.content.ContentFiltersManager.Callback
                    public void onResult(PendingIntent intent, int requestCode) {
                        if (MusicUtils.isContextValid(MusicPlayHeaderListLayout.this.getContext()) && intent != null) {
                            try {
                                MusicPlayHeaderListLayout.this.getContext().startIntentSender(intent.getIntentSender(), null, 0, 0, 0);
                            } catch (IntentSender.SendIntentException e) {
                                Log.e("MusicPHLL", "Unable to launch the ContentFilterActivity", e);
                            }
                        }
                    }
                });
            }
        };
        this.mRestrictionsEnabledOnClickListener = new View.OnClickListener() { // from class: com.google.android.music.ui.MusicPlayHeaderListLayout$$Lambda$0
            private final MusicPlayHeaderListLayout arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = MusicPlayHeaderListLayout.this;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.arg$1.lambda$new$0$MusicPlayHeaderListLayout(view);
            }
        };
        injectDependencies();
    }

    protected void injectDependencies() {
        if (this.mMusicPreferences == null) {
            this.mMusicPreferences = Factory.getMusicPreferences(getContext());
        }
        if (this.mEventLogger == null) {
            this.mEventLogger = Factory.getMusicEventLogger(getContext());
        }
        if (this.mContentFiltersManager == null) {
            this.mContentFiltersManager = new ContentFiltersManager(getContext(), this.mMusicPreferences, new ApplicationCacheManager(getContext()));
        }
    }

    public void initialize(BaseConfigurator configurator, BaseActivity activity, MusicPreferences prefs) {
        Preconditions.checkNotNull(activity);
        Preconditions.checkNotNull(prefs);
        this.mBaseActivity = activity;
        this.mPreferences = prefs;
        this.mFoplessUpsellHelper = new FoplessUpsellHelper(this.mBaseActivity);
        configure(configurator);
        this.mBannerTextView = (TextView) findViewById(R.id.play_header_banner);
        setFloatingControlsBackground(configurator.getToolbarBackgroundDrawable(), false);
        configureHeaderBanner();
    }

    @Override // com.google.android.play.headerlist.PlayHeaderListLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mPreferences.registerOnSharedPreferenceChangeListener(this.mPrefChangeListener);
        this.mAttachedToWindow = true;
        configureHeaderBanner();
    }

    @Override // com.google.android.play.headerlist.PlayHeaderListLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (this.mTurningOffBanner) {
            this.mRemoveDownloadOnlyRunnable.run();
        }
        this.mPreferences.unregisterOnSharedPreferenceChangeListener(this.mPrefChangeListener);
        this.mAttachedToWindow = false;
        super.onDetachedFromWindow();
    }

    public void configureHeaderBanner() {
        MusicUtils.assertMainThread();
        ActivityManager activityManager = (ActivityManager) getContext().getSystemService("activity");
        if (activityManager != null && Build.VERSION.SDK_INT >= 28 && activityManager.isBackgroundRestricted()) {
            configureBanner(getContext().getString(R.string.background_restriction_enabled), this.mRestrictionsEnabledOnClickListener, null, R.drawable.play_header_list_layout_banner_bg);
        } else if (this.mPreferences.isExplicitRestrictedByParentControl()) {
            configureBanner(getContext().getString(R.string.parental_control_on_banner), this.mBannerOnClickListener, null, R.drawable.play_header_list_layout_banner_bg);
        } else if (this.mPreferences.isDownloadedOnlyMode()) {
            configureBanner(getContext().getString(R.string.downloaded_only_banner), this.mBannerOnClickListener, null, R.drawable.play_header_list_layout_banner_bg);
        } else if (!this.mFoplessUpsellHelper.shouldShowFoplessUpsellBanner()) {
            configureBanner(null, null, null, R.drawable.play_header_list_layout_banner_bg);
        } else {
            configureBanner(this.mFoplessUpsellHelper.getBannerText(), this.mFoplessUpsellHelper.getClickListener(), this.mFoplessUpsellHelper.getTemporaryTextRunnable(), this.mFoplessUpsellHelper.getBackgroundResourceId());
        }
    }

    private void configureBanner(CharSequence bannerText, View.OnClickListener clickListener, Runnable temporaryTextRunnable, int backgroundResourceId) {
        if (temporaryTextRunnable == null) {
            setBannerText(bannerText);
        } else {
            setTemporaryBannerText(bannerText, temporaryTextRunnable);
        }
        setBannerOnClickListener(clickListener);
        this.mBannerTextView.setBackgroundResource(backgroundResourceId);
    }

    public void setActionBarTitleTransparency(float percent) {
        super.setActionBarTitleAlpha(percent);
    }

    /* loaded from: classes2.dex */
    public static abstract class BaseConfigurator extends PlayHeaderListLayout.Configurator {
        protected final BaseActivity mActivity;
        private final MusicEventLogger mEventLogger;
        private final MusicPreferences mMusicPreferences;
        private final PlaybackClientInterface mPlaybackClient;

        public BaseConfigurator(BaseActivity activity) {
            super(activity);
            Preconditions.checkNotNull(activity);
            this.mActivity = activity;
            this.mEventLogger = Factory.getMusicEventLogger(activity);
            this.mMusicPreferences = Factory.getMusicPreferences(activity);
            this.mPlaybackClient = PlaybackClient.getInstance(activity);
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addBackgroundView(LayoutInflater inflater, ViewGroup root) {
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addContentView(LayoutInflater inflater, ViewGroup root) {
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getListViewId() {
            return R.id.fragment_list;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean useBuiltInActionBar() {
            return true;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addHeroView(LayoutInflater inflater, ViewGroup root) {
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        public int getHeaderHeight() {
            return PlayHeaderListLayout.getMinimumHeaderHeight(this.mContext, getTabMode(), getHeaderBottomMargin(), getToolBarHeight(this.mContext));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        public int getToolBarHeight(Context context) {
            if (isSearchToolbarMode()) {
                return PlaySearchToolbar.getToolbarHeight(context);
            }
            return super.getToolBarHeight(context);
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean hasViewPager() {
            return false;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getTabMode() {
            return 2;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getToolbarTitleMode() {
            return 1;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getHeaderMode() {
            return 0;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getHeaderShadowMode() {
            return 1;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean alwaysUseFloatingBackground() {
            return true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public int getPhllBgColorId() {
            return -1;
        }

        protected boolean isSearchToolbarMode() {
            return false;
        }

        protected int getDefaultSearchMode() {
            return 1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public int getToolbarThemeId() {
            return R.style.MusicActivityTheme;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public Drawable getToolbarBackgroundDrawable() {
            return new ColorDrawable(this.mContext.getResources().getColor(R.color.app_color));
        }

        public static View inflateSpacer(LayoutInflater inflater, ViewGroup viewGroup, int height) {
            View inflate = inflater.inflate(R.layout.music_phll_spacer, viewGroup, false);
            inflate.setMinimumHeight(height);
            return inflate;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected Toolbar getToolbar(LayoutInflater inflater, ViewGroup root) {
            Context context = inflater.getContext();
            MusicSearchToolbar musicSearchToolbar = (MusicSearchToolbar) inflater.cloneInContext(new ContextThemeWrapper(context, getToolbarThemeId())).inflate(R.layout.play_music_search_toolbar, root, false);
            final SearchUIController.MusicSearchListener createPlaySearchListener = SearchUIController.createPlaySearchListener(context, musicSearchToolbar, isSearchToolbarMode(), this.mEventLogger, this.mMusicPreferences);
            musicSearchToolbar.configure(new PlaySearchToolbar.Configurator(context) { // from class: com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator.1
                @Override // com.google.android.play.search.PlaySearchToolbar.Configurator
                public BitmapLoader getBitmapLoader() {
                    return null;
                }

                @Override // com.google.android.play.search.PlaySearchToolbar.Configurator
                protected PlaySearchAdapter createAdapter() {
                    SearchSuggestionAdapter searchSuggestionAdapter = new SearchSuggestionAdapter(BaseConfigurator.this.mEventLogger, BaseConfigurator.this.mPlaybackClient, BaseConfigurator.this.mMusicPreferences);
                    searchSuggestionAdapter.setEntityPlaybackListener(createPlaySearchListener);
                    return searchSuggestionAdapter;
                }
            });
            musicSearchToolbar.setMode(isSearchToolbarMode(), getDefaultSearchMode());
            musicSearchToolbar.setPlaySearchListener(createPlaySearchListener);
            musicSearchToolbar.addSuggestionListItemDecoration(new FirstEntityPaddingDecoration());
            return musicSearchToolbar;
        }
    }
}
