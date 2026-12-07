package com.google.android.music.ui.nowplaying2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentStatePagerAdapter;
import android.support.v4.view.AccessibilityDelegateCompat;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.accessibility.AccessibilityEventCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.mediarouter.app.MediaRouteButton;
import androidx.mediarouter.media.MediaRouter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.document.Document;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.CaqPlayQueueSongList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.SharedSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.playback2.client.PlaybackState;
import com.google.android.music.playback2.client.PlaybackStateListener;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.BaseFragment;
import com.google.android.music.ui.BaseTrackListView;
import com.google.android.music.ui.MusicFragment;
import com.google.android.music.ui.NowPlayingAdsHeaderPageFragment;
import com.google.android.music.ui.NowPlayingArtPageFragment;
import com.google.android.music.ui.NowPlayingBaseHeaderPageFragment;
import com.google.android.music.ui.NowPlayingController;
import com.google.android.music.ui.NowPlayingHeaderPageFragment;
import com.google.android.music.ui.NowPlayingTabletHeaderView;
import com.google.android.music.ui.QueuePlayingFromHeaderView;
import com.google.android.music.ui.QueueTrackListAdapter;
import com.google.android.music.ui.ScreenMenuHandler;
import com.google.android.music.ui.SubscriptionUpsellConfig;
import com.google.android.music.ui.SubscriptionUpsellController;
import com.google.android.music.ui.SubscriptionUpsellView;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.ads.NowPlayingCompanionAdsView;
import com.google.android.music.ui.ads.NowPlayingOverlayAdsView;
import com.google.android.music.ui.common.ExpandingScrollView;
import com.google.android.music.ui.common.LinkableViewPager;
import com.google.android.music.ui.common.PlayPauseButton;
import com.google.android.music.ui.common.RatingSelector;
import com.google.android.music.ui.common.StatefulAlphaAnimation;
import com.google.android.music.ui.mrp.UiMediaRouterController;
import com.google.android.music.utils.AccessibilityUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MediaRouterWrapper;
import com.google.android.music.utils.MetajamIdUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.StringUtils;
import com.google.android.music.utils.async.ContextAwareRunnable;
import com.google.android.music.utils.async2.MusicExecutors;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class NowPlayingControllerFragment extends BaseFragment implements View.OnClickListener, MusicFragment, NowPlayingController, ExpandingScrollView.ExpandingScrollViewListener, RatingSelector.RatingListener {
    private static final boolean DEBUG = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private static final boolean DEBUG_QUEUE = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private LinkableViewPager mArtPager;
    private PagerAdapter mArtPagerAdapter;
    private BufferProgressUpdater mBufferProgressUpdater;
    private NowPlayingCompanionAdsView mCompanionAdsView;
    private ContentIdentifier mCurrentAudioId;
    private ContainerDescriptor mCurrentContainer;
    private TextView mCurrentTime;
    private long mDuration;
    private View mHeaderButtonsWrapper;
    private LinkableViewPager mHeaderPager;
    private PagerAdapter mHeaderPagerAdapter;
    private PlayPauseButton mHeaderPauseButton;
    private boolean mIsMediaRouterIntegrationEnabled;
    private boolean mIsRestrictedPlaybackMode;
    private boolean mIsStarted;
    private boolean mIsTablet;
    private MediaRouteButton mMediaRouteButton;
    private View mMediaRouteButtonWrapper;
    private ExpandingScrollView.ExpandingState mOnMovingState;
    private ImageButton mOverflowMenu;
    private NowPlayingOverlayAdsView mOverlayAdsView;
    private PlaybackControls mPlaybackControls;
    private PlaybackState mPlaybackState;
    private SeekBar mProgress;
    private ExecutorService mQueryExecutor;
    private BaseTrackListView mQueue;
    private QueueTrackListAdapter mQueueAdapter;
    private Cursor mQueueCursor;
    private Animation mQueueFadeInAnimation;
    private Animation mQueueFadeOutAnimation;
    private QueuePlayingFromHeaderView mQueuePlayingFromHeaderView;
    private ImageButton mQueueSwitcher;
    private View mQueueWrapper;
    private RatingSelector mRatings;
    private long mRefreshDelayMs;
    private ImageView mRepeatButton;
    private boolean mRestoreOverflowVisibility;
    private View mRootView;
    private ImageView mShuffleButton;
    private ViewGroup mSkipTimeControls;
    private SongList mSongList;
    private View mTabletAdsHeaderView;
    private PlaybackControls mTabletCollapsedPlaybackControls;
    private View mTabletHeaderAdsWrapper;
    private View mTabletHeaderPlaybackControlsWrapper;
    private RatingSelector mTabletHeaderRatings;
    private NowPlayingTabletHeaderView mTabletHeaderView;
    private ViewGroup mTabletSkipTimeButtons;
    private TextView mTotalTime;
    private UiMediaRouterControllerCallbackImpl mUiMediaRouterControllerCallback;
    private SubscriptionUpsellConfig mUpsellConfig;
    private SubscriptionUpsellView mUpsellNowPlaying;
    private long secondsOfLastTimestampRefresh;
    private boolean mQueueShown = false;
    private boolean mIsRadioMode = false;
    private boolean mLockNowPlayingScreen = false;
    private long mPosOverride = -1;
    private final Animation.AnimationListener mQueueSlideDownAnimationListener = new Animation.AnimationListener() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.1
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation arg0) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    };
    private final Animation.AnimationListener mQueueSlideUpAnimationListener = new Animation.AnimationListener() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.2
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation arg0) {
            NowPlayingControllerFragment.this.mQueueWrapper.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    };
    private BroadcastReceiver mUIInteractionListener = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.3
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            String action = intent.getAction();
            if ("com.google.android.music.nowplaying.HEADER_CLICKED".equals(action) && NowPlayingControllerFragment.this.isResumed()) {
                ExpandingScrollView bottomDrawer = NowPlayingControllerFragment.this.getBottomDrawer();
                if (bottomDrawer != null) {
                    if (bottomDrawer.getExpandingState() == ExpandingScrollView.ExpandingState.FULLY_EXPANDED) {
                        bottomDrawer.moveToExpandingState(ExpandingScrollView.ExpandingState.COLLAPSED);
                    } else {
                        bottomDrawer.moveToExpandingState(ExpandingScrollView.ExpandingState.FULLY_EXPANDED);
                    }
                }
            } else if ("com.google.android.music.nowplaying.HEADER_ART_CLICKED".equals(action) && NowPlayingControllerFragment.this.isResumed()) {
                if (NowPlayingControllerFragment.this.mCurrentState != ExpandingScrollView.ExpandingState.FULLY_EXPANDED) {
                    ExpandingScrollView bottomDrawer2 = NowPlayingControllerFragment.this.getBottomDrawer();
                    if (bottomDrawer2 != null) {
                        bottomDrawer2.moveToExpandingState(ExpandingScrollView.ExpandingState.FULLY_EXPANDED);
                        return;
                    }
                    return;
                }
                NowPlayingControllerFragment nowPlayingControllerFragment = NowPlayingControllerFragment.this;
                nowPlayingControllerFragment.showQueue(!nowPlayingControllerFragment.mQueueShown, true);
            }
        }
    };
    private AdapterView.OnItemClickListener mQueueItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.4
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> lv, View view, int position, long id) {
            if (lv instanceof BaseTrackListView) {
                BaseTrackListView baseTrackListView = (BaseTrackListView) lv;
                baseTrackListView.handleItemClick(baseTrackListView, view, position, id);
                return;
            }
            Log.w("NowPlayingController", "Unknown listview type");
        }
    };
    private ExpandingScrollView.ExpandingState mCurrentState = ExpandingScrollView.ExpandingState.COLLAPSED;
    private Optional<UiMediaRouterController> mUiMediaRouterController = Optional.absent();
    private QueuePlayingFromHeaderView.QueuePlayingFromHeaderListener mQueueHeaderListener = new QueuePlayingFromHeaderView.QueuePlayingFromHeaderListener() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.5
        @Override // com.google.android.music.ui.QueuePlayingFromHeaderView.QueuePlayingFromHeaderListener
        public void onRefreshClicked() {
            if (!NowPlayingControllerFragment.this.mLockNowPlayingScreen && !NowPlayingControllerFragment.this.isWoodstockRadioMode()) {
                NowPlayingControllerFragment.this.lockNowPlayingScreen();
                PlaybackClient.getInstance(NowPlayingControllerFragment.this.getContext()).refreshRadio();
            }
        }
    };
    private final PlaybackStateListener mPlaybackStateListener = new PlaybackStateListener() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.6
        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            int i = playbackState.playerState;
            if (i == 3) {
                NowPlayingControllerFragment nowPlayingControllerFragment = NowPlayingControllerFragment.this;
                nowPlayingControllerFragment.queueNextRefresh(nowPlayingControllerFragment.refreshNow());
            }
            NowPlayingControllerFragment.this.mPlaybackState = playbackState;
            if (NowPlayingControllerFragment.DEBUG) {
                StringBuilder sb = new StringBuilder(34);
                sb.append("onPlaybackStateChanged ");
                sb.append(i);
                Log.d("NowPlayingController", sb.toString());
            }
            NowPlayingControllerFragment.this.refreshNow();
            NowPlayingControllerFragment.this.refreshPlaybackControls();
            NowPlayingControllerFragment.this.updateButtonsVisibility();
        }

        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onTrackChanged(PlaybackState playbackState) {
            NowPlayingControllerFragment.this.mPlaybackState = playbackState;
            NowPlayingControllerFragment.this.updateTrackInfo();
            if (NowPlayingControllerFragment.DEBUG) {
                String valueOf = String.valueOf(NowPlayingControllerFragment.this.mPlaybackState);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
                sb.append("onTrackChanged ");
                sb.append(valueOf);
                Log.d("NowPlayingController", sb.toString());
            }
            NowPlayingControllerFragment nowPlayingControllerFragment = NowPlayingControllerFragment.this;
            nowPlayingControllerFragment.queueNextRefresh(nowPlayingControllerFragment.refreshNow());
            NowPlayingControllerFragment.this.refreshPlaybackControls();
            NowPlayingControllerFragment.this.updateButtonsVisibility();
            NowPlayingControllerFragment.this.refreshTabletHeader();
            if (NowPlayingControllerFragment.this.isWoodstockRadioMode()) {
                if (NowPlayingControllerFragment.this.isCurrentTrackAudioAd()) {
                    NowPlayingControllerFragment.this.skipLimitReached(true, false);
                    if (NowPlayingControllerFragment.this.mOverflowMenu.getVisibility() == 0) {
                        NowPlayingControllerFragment.this.mOverflowMenu.setVisibility(4);
                        NowPlayingControllerFragment.this.mRestoreOverflowVisibility = true;
                        return;
                    }
                    return;
                }
                if (!playbackState.isSkipLimitReached) {
                    NowPlayingControllerFragment.this.skipLimitReached(false, true);
                }
                if (NowPlayingControllerFragment.this.mRestoreOverflowVisibility) {
                    if (NowPlayingControllerFragment.this.mCurrentState == ExpandingScrollView.ExpandingState.FULLY_EXPANDED) {
                        NowPlayingControllerFragment.this.mOverflowMenu.setVisibility(0);
                    }
                    NowPlayingControllerFragment.this.mRestoreOverflowVisibility = false;
                }
            }
        }

        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onRatingChanged(int rating) {
            if (NowPlayingControllerFragment.DEBUG) {
                StringBuilder sb = new StringBuilder(27);
                sb.append("onRatingChanged ");
                sb.append(rating);
                Log.d("NowPlayingController", sb.toString());
            }
            NowPlayingControllerFragment.this.setRatings(rating);
            NowPlayingControllerFragment.this.refreshQueueContents();
        }

        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onQueueChanged() {
            NowPlayingControllerFragment nowPlayingControllerFragment = NowPlayingControllerFragment.this;
            nowPlayingControllerFragment.mPlaybackState = PlaybackClient.getInstance(nowPlayingControllerFragment.getContext()).getPlaybackState();
            NowPlayingControllerFragment nowPlayingControllerFragment2 = NowPlayingControllerFragment.this;
            nowPlayingControllerFragment2.mIsRadioMode = nowPlayingControllerFragment2.mPlaybackState.isRadio;
            NowPlayingControllerFragment nowPlayingControllerFragment3 = NowPlayingControllerFragment.this;
            nowPlayingControllerFragment3.updatePlaybackMode(nowPlayingControllerFragment3.isWoodstockRadioMode());
            if (NowPlayingControllerFragment.DEBUG) {
                String valueOf = String.valueOf(NowPlayingControllerFragment.this.mPlaybackState);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
                sb.append("onQueueChanged ");
                sb.append(valueOf);
                Log.d("NowPlayingController", sb.toString());
            }
            NowPlayingControllerFragment.this.refreshPlaybackControls();
            NowPlayingControllerFragment.this.updateButtonsVisibility();
            if (NowPlayingControllerFragment.this.mLockNowPlayingScreen) {
                NowPlayingControllerFragment.this.unlockNowPlayingScreen();
            }
            if (NowPlayingControllerFragment.this.mQueueCursor != null) {
                NowPlayingControllerFragment.this.refreshQueueContents();
            } else {
                NowPlayingControllerFragment.this.requestPlayQueueSetup();
            }
        }

        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onSkipLimitReached(boolean isSkipLimitReached) {
            if (!NowPlayingControllerFragment.this.isWoodstockRadioMode() || !NowPlayingControllerFragment.this.isCurrentTrackAudioAd()) {
                NowPlayingControllerFragment.this.skipLimitReached(isSkipLimitReached, true);
            } else {
                NowPlayingControllerFragment.this.skipLimitReached(true, false);
            }
        }

        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onRefresh(boolean success) {
            NowPlayingControllerFragment.this.unlockNowPlayingScreen();
        }
    };
    private SeekBar.OnSeekBarChangeListener mSeekListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.9
        private int mCurrentProgress;
        private boolean mFromTouch = false;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar bar) {
            NowPlayingControllerFragment.this.accessibilityAnnounceSeekTime();
            this.mFromTouch = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar bar, int progress, boolean fromuser) {
            if (bar.getAnimation() != null) {
                ((View) bar.getParent()).postInvalidate();
            }
            if (!fromuser) {
                return;
            }
            this.mCurrentProgress = progress;
            NowPlayingControllerFragment nowPlayingControllerFragment = NowPlayingControllerFragment.this;
            nowPlayingControllerFragment.mPosOverride = (nowPlayingControllerFragment.mDuration * this.mCurrentProgress) / 1000;
            if (!this.mFromTouch && fromuser) {
                onStopTrackingTouch(bar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar bar) {
            PlaybackClient.getInstance(NowPlayingControllerFragment.this.getContext()).seek(NowPlayingControllerFragment.this.mPosOverride);
            NowPlayingControllerFragment.this.accessibilityAnnounceSeekTime();
            this.mFromTouch = false;
            NowPlayingControllerFragment.this.mPosOverride = -1L;
        }
    };
    private AccessibilityDelegateCompat mProgressAccessibilityDelegate = new AccessibilityDelegateCompat() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.10
        @Override // android.support.v4.view.AccessibilityDelegateCompat
        public void sendAccessibilityEvent(View host, int eventType) {
            if (eventType == 32768 || eventType == 128 || eventType == 8) {
                long progress = (NowPlayingControllerFragment.this.mDuration * NowPlayingControllerFragment.this.mProgress.getProgress()) / NowPlayingControllerFragment.this.mProgress.getMax();
                FragmentActivity activity = (FragmentActivity) NowPlayingControllerFragment.this.getActivity();
                if (activity == null) {
                    return;
                }
                String makeAccessibilityTimeString = AccessibilityUtils.makeAccessibilityTimeString(activity, progress);
                String makeAccessibilityTimeString2 = AccessibilityUtils.makeAccessibilityTimeString(activity, NowPlayingControllerFragment.this.mDuration);
                AccessibilityManager accessibilityManager = (AccessibilityManager) activity.getSystemService("accessibility");
                if (!accessibilityManager.isEnabled()) {
                    return;
                }
                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                obtain.setEnabled(true);
                obtain.setClassName(getClass().getName());
                obtain.setPackageName(activity.getPackageName());
                AccessibilityEventCompat.asRecord(obtain).setSource(NowPlayingControllerFragment.this.mProgress);
                obtain.getText().add(String.format(activity.getResources().getString(R.string.elapsed_time_of), makeAccessibilityTimeString, makeAccessibilityTimeString2));
                accessibilityManager.sendAccessibilityEvent(obtain);
            }
        }
    };
    private final Handler mHandler = new NowPlayingHandler(new WeakReference(this));
    private final Runnable mOpenDrawerRunnable = new Runnable() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.13
        @Override // java.lang.Runnable
        public void run() {
            ExpandingScrollView bottomDrawer = NowPlayingControllerFragment.this.getBottomDrawer();
            if (bottomDrawer != null) {
                NowPlayingControllerFragment.this.setCurrentState(ExpandingScrollView.ExpandingState.FULLY_EXPANDED);
                bottomDrawer.moveToExpandingState(ExpandingScrollView.ExpandingState.FULLY_EXPANDED);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentState(ExpandingScrollView.ExpandingState newState) {
        this.mCurrentState = newState;
        if (!getBaseActivity().isEmptyScreenShowing()) {
            getBaseActivity().enableSideDrawer(this.mCurrentState != ExpandingScrollView.ExpandingState.FULLY_EXPANDED);
        }
        ExpandingScrollView.ExpandingState expandingState = ExpandingScrollView.ExpandingState.HIDDEN;
    }

    @Override // com.google.android.music.ui.BaseFragment, com.google.android.music.ui.MusicFragment
    public MediaList getFragmentMediaList() {
        return this.mSongList;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectDependencies();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseFragment
    public void injectDependencies() {
        super.injectDependencies();
        this.mQueryExecutor = MusicExecutors.newSingleThreadExecutorService(new ThreadFactoryBuilder().setNameFormat("NowPlayingControllerFragment queue query thread: %d").build());
        this.mPlaybackState = PlaybackClient.getInstance(getContext()).getPlaybackState();
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        super.onCreateView(inflater, container, savedInstanceState);
        boolean z = false;
        this.mRootView = inflater.inflate(R.layout.nowplaying_screen, container, false);
        initializeView();
        PlaybackState playbackState = this.mPlaybackState;
        if (playbackState != null) {
            if (DEBUG) {
                String valueOf = String.valueOf(playbackState);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 42);
                sb.append("onCreateView: requesting play queue setup ");
                sb.append(valueOf);
                Log.d("NowPlayingController", sb.toString());
            }
            requestPlayQueueSetup();
        }
        PlaybackClientInterface playbackClient = PlaybackClient.getInstance(getContext());
        playbackClient.registerListener(this.mPlaybackStateListener);
        playbackClient.startService();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.music.nowplaying.HEADER_CLICKED");
        intentFilter.addAction("com.google.android.music.nowplaying.HEADER_ART_CLICKED");
        LocalBroadcastManager.getInstance(getActivity()).registerReceiver(this.mUIInteractionListener, intentFilter);
        boolean isTabletMusicExperience = getPreferences().isTabletMusicExperience();
        this.mIsTablet = isTabletMusicExperience;
        if (isTabletMusicExperience && this.mTabletHeaderView != null) {
            z = true;
        }
        this.mIsTablet = z;
        refreshPlaybackControls();
        updateButtonsVisibility();
        return this.mRootView;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (DEBUG) {
            Log.d("NowPlayingController", "Activity created");
        }
        super.onActivityCreated(bundle);
        ExpandingScrollView bottomDrawer = getBottomDrawer();
        bottomDrawer.setContent(this.mRootView);
        bottomDrawer.setViewIdForSizingCollapsedState(this.mIsTablet ? R.id.tablet_collapsed_play_controls : R.id.top_wrapper_right);
        if (bundle != null) {
            setCurrentState(ExpandingScrollView.ExpandingState.valueOf(bundle.getString("expandingState")));
            boolean z = bundle.getBoolean("queueShown");
            this.mQueueShown = z;
            if (DEBUG) {
                Log.d("NowPlayingController", String.format("Restoring states: state=%s, queueShown=%s", this.mCurrentState, Boolean.valueOf(z)));
            }
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        Cursor cursor;
        super.onStart();
        if (DEBUG) {
            Log.d("NowPlayingController", "onStart");
        }
        ExpandingScrollView bottomDrawer = getBottomDrawer();
        if (this.mPlaybackState == null || (cursor = this.mQueueCursor) == null || cursor.getCount() == 0) {
            if (DEBUG) {
                Log.d("NowPlayingController", "Play queue not available");
            }
            bottomDrawer.setHidden(true);
            setCurrentState(ExpandingScrollView.ExpandingState.HIDDEN);
        } else {
            if (this.mCurrentState == ExpandingScrollView.ExpandingState.HIDDEN) {
                setCurrentState(ExpandingScrollView.ExpandingState.COLLAPSED);
            }
            bottomDrawer.moveToExpandingState(this.mCurrentState);
        }
        showQueue(this.mQueueShown, false);
        bottomDrawer.addListener(this);
        if (bottomDrawer.getContent() == null) {
            bottomDrawer.setContent(this.mRootView);
            bottomDrawer.setViewIdForSizingCollapsedState(this.mIsTablet ? R.id.tablet_collapsed_play_controls : R.id.top_wrapper_right);
        }
        PlaybackState playbackState = PlaybackClient.getInstance(getContext()).getPlaybackState();
        this.mPlaybackState = playbackState;
        if (DEBUG) {
            String valueOf = String.valueOf(playbackState);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
            sb.append("state on start ");
            sb.append(valueOf);
            Log.d("NowPlayingController", sb.toString());
        }
        updateTrackInfo();
        this.mRootView.post(new Runnable() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.7
            @Override // java.lang.Runnable
            public void run() {
                NowPlayingControllerFragment.this.setTabletMetadataWidth();
            }
        });
        if (this.mIsMediaRouterIntegrationEnabled) {
            if (this.mUiMediaRouterController.isPresent()) {
                this.mUiMediaRouterControllerCallback = new UiMediaRouterControllerCallbackImpl();
                this.mUiMediaRouterController.get().addCallback(this.mUiMediaRouterControllerCallback);
            } else {
                Log.e("NowPlayingController", "UI MRP controller is absent in onStart.");
            }
        }
        if (Feature.get().isUpsellNowPlayingActive() && Factory.getMusicPreferences(getContext()).isEligibleForSubscription() && !this.mUpsellConfig.shouldHideUpsell(SignupNavigationContext.UPSELL_NOW_PLAYING)) {
            this.mOverlayAdsView.onPause();
            this.mUpsellNowPlaying.setVisibilityOfNoThanksButton(true);
            setUpsellText();
            this.mUpsellNowPlaying.setVisibility(0);
        }
        this.mIsStarted = true;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (DEBUG) {
            Log.d("NowPlayingController", "onResume");
        }
        if (this.mPlaybackState.playerState == 3) {
            queueNextRefresh(refreshNow());
        }
        if (!Feature.get().isUpsellNowPlayingActive() || !Factory.getMusicPreferences(getContext()).isEligibleForSubscription() || this.mUpsellConfig.shouldHideUpsell(SignupNavigationContext.UPSELL_NOW_PLAYING)) {
            this.mUpsellNowPlaying.setVisibility(8);
        }
        if (this.mOverlayAdsView != null && this.mUpsellNowPlaying.getVisibility() != 0) {
            this.mOverlayAdsView.onResume();
        }
        NowPlayingCompanionAdsView nowPlayingCompanionAdsView = this.mCompanionAdsView;
        if (nowPlayingCompanionAdsView != null) {
            nowPlayingCompanionAdsView.onResume();
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (DEBUG) {
            Log.d("NowPlayingController", "onPause");
        }
        super.onPause();
        NowPlayingOverlayAdsView nowPlayingOverlayAdsView = this.mOverlayAdsView;
        if (nowPlayingOverlayAdsView != null) {
            nowPlayingOverlayAdsView.onPause();
        }
        NowPlayingCompanionAdsView nowPlayingCompanionAdsView = this.mCompanionAdsView;
        if (nowPlayingCompanionAdsView != null) {
            nowPlayingCompanionAdsView.onPause();
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (DEBUG) {
            Log.d("NowPlayingController", "onStop");
        }
        this.mIsStarted = false;
        ExpandingScrollView bottomDrawer = getBottomDrawer();
        if (bottomDrawer != null) {
            bottomDrawer.setContent(null);
            bottomDrawer.removeListener(this);
        }
        clearDisplay();
        this.mHandler.removeMessages(1);
        if (this.mIsMediaRouterIntegrationEnabled && this.mUiMediaRouterController.isPresent() && this.mUiMediaRouterControllerCallback != null) {
            this.mUiMediaRouterController.get().removeCallback(this.mUiMediaRouterControllerCallback);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        if (DEBUG) {
            Log.d("NowPlayingController", "onDestroyView");
        }
        PlaybackClient.getInstance(getContext()).unregisterListener(this.mPlaybackStateListener);
        LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(this.mUIInteractionListener);
        NowPlayingTabletHeaderView nowPlayingTabletHeaderView = this.mTabletHeaderView;
        if (nowPlayingTabletHeaderView != null) {
            nowPlayingTabletHeaderView.onDestroyView();
        }
        NowPlayingOverlayAdsView nowPlayingOverlayAdsView = this.mOverlayAdsView;
        if (nowPlayingOverlayAdsView != null) {
            nowPlayingOverlayAdsView.onDestroyView();
        }
        NowPlayingCompanionAdsView nowPlayingCompanionAdsView = this.mCompanionAdsView;
        if (nowPlayingCompanionAdsView != null) {
            nowPlayingCompanionAdsView.onDestroyView();
        }
        if (this.mIsMediaRouterIntegrationEnabled && this.mUiMediaRouterController.isPresent()) {
            this.mUiMediaRouterController.get().removeButton(this.mMediaRouteButton);
        }
        this.mUiMediaRouterController = Optional.absent();
        BufferProgressUpdater bufferProgressUpdater = this.mBufferProgressUpdater;
        if (bufferProgressUpdater != null) {
            bufferProgressUpdater.reset(false, 0L);
            PlaybackClient.getInstance(getContext()).unregisterBufferProgressListener(this.mBufferProgressUpdater);
            this.mBufferProgressUpdater = null;
        }
        this.mHandler.removeMessages(1);
        super.onDestroyView();
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        outState.putString("expandingState", this.mCurrentState.toString());
        outState.putBoolean("queueShown", this.mQueueShown);
    }

    private void initializeView() {
        this.mCurrentTime = (TextView) findViewById(R.id.currenttime);
        this.mTotalTime = (TextView) findViewById(R.id.totaltime);
        this.mProgress = (SeekBar) findViewById(16908301);
        enableScrubber(true);
        this.mRefreshDelayMs = MusicUtils.getRefreshDelay(this.mProgress);
        this.mQueueSwitcher = (ImageButton) findViewById(R.id.queue_switcher);
        this.mOverflowMenu = (ImageButton) findViewById(R.id.overflow);
        PlayPauseButton playPauseButton = (PlayPauseButton) findViewById(R.id.play_pause_header);
        this.mHeaderPauseButton = playPauseButton;
        if (playPauseButton != null) {
            playPauseButton.setOnClickListener(this);
            this.mHeaderPauseButton.setVisibility(0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            setExclusionRectsForSeekBar();
        }
        this.mProgress.setOnSeekBarChangeListener(this.mSeekListener);
        this.mProgress.setMax(1000);
        ViewCompat.setAccessibilityDelegate(this.mProgress, this.mProgressAccessibilityDelegate);
        this.mHeaderButtonsWrapper = findViewById(R.id.top_wrapper_right);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.play_controls);
        this.mShuffleButton = (ImageView) findViewById(R.id.shuffle);
        this.mRepeatButton = (ImageView) findViewById(R.id.repeat);
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R.id.prev);
        PlayPauseButton playPauseButton2 = (PlayPauseButton) viewGroup.findViewById(R.id.pause);
        ImageButton imageButton2 = (ImageButton) viewGroup.findViewById(R.id.next);
        RatingSelector ratingSelector = (RatingSelector) viewGroup.findViewById(R.id.rating_views);
        this.mRatings = ratingSelector;
        ratingSelector.setRatingListener(this);
        this.mSkipTimeControls = (ViewGroup) viewGroup.findViewById(R.id.skip_time_controls);
        this.mPlaybackControls = new PlaybackControls(getActivity(), imageButton, playPauseButton2, imageButton2, this.mRepeatButton, this.mShuffleButton, (ImageView) this.mSkipTimeControls.findViewById(R.id.skip_forward), (ImageView) this.mSkipTimeControls.findViewById(R.id.skip_backward), getPreferences().isWoodstockUserAndEligibleForSubscription(), PlaybackClient.getInstance(getActivity()));
        this.mArtPager = (LinkableViewPager) findViewById(R.id.art_pager);
        LinkableViewPager linkableViewPager = (LinkableViewPager) findViewById(R.id.header_pager);
        this.mHeaderPager = linkableViewPager;
        if (linkableViewPager != null) {
            this.mArtPager.link(linkableViewPager);
        }
        this.mTabletHeaderView = (NowPlayingTabletHeaderView) findViewById(R.id.tablet_header);
        this.mTabletHeaderAdsWrapper = findViewById(R.id.tablet_collapsed_ad_view);
        View findViewById = findViewById(R.id.tablet_ads_header);
        this.mTabletAdsHeaderView = findViewById;
        if (findViewById != null && this.mTabletHeaderAdsWrapper != null) {
            findViewById.setVisibility(8);
            this.mTabletHeaderAdsWrapper.setVisibility(8);
        }
        View findViewById2 = findViewById(R.id.tablet_collapsed_play_controls);
        this.mTabletHeaderPlaybackControlsWrapper = findViewById2;
        if (findViewById2 != null) {
            initializeTabletHeaderControls();
        }
        this.mOverlayAdsView = (NowPlayingOverlayAdsView) findViewById(R.id.overlay_ads_view);
        if (Feature.get().isAudioAdsEnabled(getContext())) {
            NowPlayingCompanionAdsView nowPlayingCompanionAdsView = (NowPlayingCompanionAdsView) findViewById(R.id.companion_ads_view);
            this.mCompanionAdsView = nowPlayingCompanionAdsView;
            if (nowPlayingCompanionAdsView != null) {
                nowPlayingCompanionAdsView.setBackgroundView(findViewById(R.id.companion_ads_background));
            }
        }
        this.mQueue = (BaseTrackListView) findViewById(R.id.play_queue);
        this.mQueueWrapper = findViewById(R.id.play_queue_wrapper);
        this.mBufferProgressUpdater = new BufferProgressUpdater(this.mProgress);
        PlaybackClient.getInstance(getContext()).registerBufferProgressListener(this.mBufferProgressUpdater);
        this.mQueueSwitcher.setOnClickListener(this);
        this.mOverflowMenu.setOnClickListener(this);
        showQueue(false, false);
        this.mOverflowMenu.setVisibility(4);
        this.mQueueFadeInAnimation = AnimationUtils.loadAnimation(getActivity(), R.anim.grow_fade_in);
        this.mQueueFadeOutAnimation = AnimationUtils.loadAnimation(getActivity(), R.anim.shrink_fade_out);
        this.mMediaRouteButton = (MediaRouteButton) this.mRootView.findViewById(R.id.media_route_picker);
        this.mMediaRouteButtonWrapper = this.mRootView.findViewById(R.id.cast_icon_wrapper);
        if (this.mMediaRouteButton != null) {
            if (getPreferences().isMediaRouteSupportEnabled() && getPreferences().hasStreamingAccount()) {
                this.mIsMediaRouterIntegrationEnabled = true;
                Optional<UiMediaRouterController> uiMediaRouterController = UIStateManager.getInstance(getContext()).getUiMediaRouterController();
                this.mUiMediaRouterController = uiMediaRouterController;
                if (uiMediaRouterController.isPresent()) {
                    this.mUiMediaRouterController.get().addButton(this.mMediaRouteButton);
                }
                this.mMediaRouteButton.setRouteSelector(CastUtils.getMediaRouteSelector(getContext()));
            } else {
                this.mIsMediaRouterIntegrationEnabled = false;
                this.mMediaRouteButton.setVisibility(8);
            }
        } else {
            this.mIsMediaRouterIntegrationEnabled = false;
        }
        this.mRootView.setOnKeyListener(new View.OnKeyListener() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.8
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (NowPlayingControllerFragment.this.mIsMediaRouterIntegrationEnabled && event.getAction() == 0) {
                    return NowPlayingControllerFragment.this.onKeyDownMediaRouterHandling(keyCode, event);
                }
                return false;
            }
        });
        QueuePlayingFromHeaderView queuePlayingFromHeaderView = (QueuePlayingFromHeaderView) findViewById(R.id.queue_header_view);
        this.mQueuePlayingFromHeaderView = queuePlayingFromHeaderView;
        if (queuePlayingFromHeaderView != null) {
            queuePlayingFromHeaderView.setQueuePlayingFromHeaderListener(this.mQueueHeaderListener);
        }
        this.mUpsellNowPlaying = (SubscriptionUpsellView) findViewById(R.id.upsell_now_playing);
        this.mUpsellConfig = new SubscriptionUpsellConfig(getContext(), Factory.getClock());
        new SubscriptionUpsellController(this.mUpsellNowPlaying, SignupNavigationContext.UPSELL_NOW_PLAYING, getActivity(), 1814400000L);
    }

    private void setExclusionRectsForSeekBar() {
        final int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.gesture_exclusion_box_size);
        this.mProgress.addOnLayoutChangeListener(new View.OnLayoutChangeListener(dimensionPixelSize) { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment$$Lambda$0
            private final int arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = dimensionPixelSize;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                NowPlayingControllerFragment.lambda$setExclusionRectsForSeekBar$0$NowPlayingControllerFragment(this.arg$1, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$setExclusionRectsForSeekBar$0$NowPlayingControllerFragment(int i, View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = i5 - i3;
        int max = (Math.max(i, i10) - i10) / 2;
        int i11 = -max;
        view.setSystemGestureExclusionRects(ImmutableList.of(new Rect(i11, i11, (i4 - i2) + max, i10 + max)));
    }

    private void initializeTabletHeaderControls() {
        this.mTabletCollapsedPlaybackControls = new PlaybackControls(getActivity(), (ImageButton) this.mTabletHeaderPlaybackControlsWrapper.findViewById(R.id.prev), (PlayPauseButton) this.mTabletHeaderPlaybackControlsWrapper.findViewById(R.id.pause), (ImageButton) this.mTabletHeaderPlaybackControlsWrapper.findViewById(R.id.next), null, null, (ImageView) this.mTabletHeaderPlaybackControlsWrapper.findViewById(R.id.skip_forward), (ImageView) this.mTabletHeaderPlaybackControlsWrapper.findViewById(R.id.skip_backward), false, PlaybackClient.getInstance(getActivity()));
        RatingSelector ratingSelector = (RatingSelector) this.mTabletHeaderPlaybackControlsWrapper.findViewById(R.id.header_rating_views);
        this.mTabletHeaderRatings = ratingSelector;
        ratingSelector.setRatingListener(this);
        this.mTabletSkipTimeButtons = (ViewGroup) this.mTabletHeaderPlaybackControlsWrapper.findViewById(R.id.skip_time_controls);
    }

    private View findViewById(int id) {
        return this.mRootView.findViewById(id);
    }

    private boolean shouldHideShuffleAndRepeat() {
        return this.mIsRadioMode || isCurrentContentFromStoreUrl() || isCurrentTrackAudioAd();
    }

    private boolean isCurrentContentFromStoreUrl() {
        SongList songList = this.mSongList;
        return (songList == null || songList.getStoreUrl() == null) ? false : true;
    }

    public boolean isWoodstockRadioMode() {
        PlaybackState playbackState = this.mPlaybackState;
        return playbackState != null && playbackState.isRadio && ConfigUtils.isWoodstockUser() && this.mPlaybackState.isWoodstockMode;
    }

    private boolean isCurrentTrackPodcast() {
        Cursor cursor = this.mQueueCursor;
        if (cursor == null || this.mPlaybackState == null || cursor.getCount() < 1) {
            return false;
        }
        String str = null;
        int position = this.mQueueCursor.getPosition();
        if (this.mQueueCursor.moveToPosition(this.mPlaybackState.queuePosition)) {
            str = this.mQueueCursor.getString(this.mQueueCursor.getColumnIndexOrThrow("Nid"));
        }
        this.mQueueCursor.moveToPosition(position);
        return str != null && MetajamIdUtils.isPodcastEpisode(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCurrentTrackAudioAd() {
        return this.mPlaybackState.isAudioAd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateButtonsVisibility() {
        SongList songList;
        if (isCurrentTrackAudioAd()) {
            this.mHeaderButtonsWrapper.setVisibility(4);
        } else {
            this.mHeaderButtonsWrapper.setVisibility(0);
        }
        boolean isCurrentTrackPodcast = isCurrentTrackPodcast();
        if (shouldHideShuffleAndRepeat() || isCurrentTrackPodcast) {
            this.mShuffleButton.setVisibility(4);
            this.mShuffleButton.setEnabled(false);
            this.mRepeatButton.setVisibility(4);
            this.mRepeatButton.setEnabled(false);
        } else {
            this.mShuffleButton.setVisibility(0);
            this.mShuffleButton.setEnabled(true);
            this.mRepeatButton.setVisibility(0);
            this.mRepeatButton.setEnabled(true);
        }
        setRatingsVisibility((isCurrentTrackAudioAd() || isCurrentTrackPodcast || !((songList = this.mSongList) == null || songList.isAlbumInfoExpandableInMediaPlayback())) ? 8 : 0);
        setSkipTimeControlsVisibility(isCurrentTrackPodcast ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void accessibilityAnnounceSeekTime() {
        this.mProgressAccessibilityDelegate.sendAccessibilityEvent(this.mProgress, 8);
    }

    private void clearDisplay() {
        MusicUtils.assertUiThread();
        this.mProgress.setProgress(0);
        this.mProgress.setSecondaryProgress(0);
        setRatings(0);
        this.mTotalTime.setText((CharSequence) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRatings(int rating) {
        this.mRatings.setRating(rating);
        RatingSelector ratingSelector = this.mTabletHeaderRatings;
        if (ratingSelector != null) {
            ratingSelector.setRating(rating);
        }
    }

    private void setupNormalPlaybackMode() {
        this.mIsRestrictedPlaybackMode = false;
        this.mTotalTime.setVisibility(0);
        this.mCurrentTime.setVisibility(0);
        if (!this.mQueueShown && !isWoodstockRadioMode()) {
            enableScrubber(true);
        }
    }

    private void setupRestrictedPlaybackMode() {
        this.mIsRestrictedPlaybackMode = true;
        this.mTotalTime.setVisibility(8);
        this.mCurrentTime.setVisibility(8);
        enableScrubber(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlaybackMode(boolean isWoodstockMode) {
        if (DEBUG) {
            StringBuilder sb = new StringBuilder(24);
            sb.append("updatePlaybackMode ");
            sb.append(isWoodstockMode);
            Log.d("NowPlayingController", sb.toString());
        }
        this.mPlaybackControls.setPreviousDisabled(isWoodstockMode);
        PlaybackControls playbackControls = this.mTabletCollapsedPlaybackControls;
        if (playbackControls != null) {
            playbackControls.setPreviousDisabled(isWoodstockMode);
        }
        this.mArtPager.disablePrev(isWoodstockMode);
        this.mArtPager.disableNext(isWoodstockMode);
        LinkableViewPager linkableViewPager = this.mHeaderPager;
        if (linkableViewPager != null) {
            linkableViewPager.disablePrev(isWoodstockMode);
            this.mHeaderPager.disableNext(isWoodstockMode);
        }
        if (isWoodstockMode) {
            this.mQueue.disableDragDrop();
            enableScrubber(false);
            this.mPlaybackControls.setShowUpsells(true);
            PlaybackControls playbackControls2 = this.mTabletCollapsedPlaybackControls;
            if (playbackControls2 != null) {
                playbackControls2.setShowUpsells(true);
                return;
            }
            return;
        }
        this.mQueue.resetDragDropState();
        enableScrubber(true);
        this.mPlaybackControls.setNextDisabled(false, true);
        PlaybackControls playbackControls3 = this.mTabletCollapsedPlaybackControls;
        if (playbackControls3 != null) {
            playbackControls3.setNextDisabled(false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void skipLimitReached(boolean isAtLimit, boolean showUpsell) {
        this.mPlaybackControls.setNextDisabled(isAtLimit, showUpsell);
        this.mPlaybackControls.setShowUpsells(showUpsell);
        PlaybackControls playbackControls = this.mTabletCollapsedPlaybackControls;
        if (playbackControls != null) {
            playbackControls.setNextDisabled(isAtLimit, showUpsell);
            this.mTabletCollapsedPlaybackControls.setShowUpsells(showUpsell);
        }
    }

    private void enableScrubber(final boolean isEnabled) {
        this.mProgress.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.11
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return !isEnabled;
            }
        });
        this.mProgress.getThumb().mutate().setAlpha(isEnabled ? 255 : 0);
    }

    private void setRatingsVisibility(int visibility) {
        this.mRatings.setVisibility(visibility);
        RatingSelector ratingSelector = this.mTabletHeaderRatings;
        if (ratingSelector != null) {
            ratingSelector.setVisibility(visibility);
        }
    }

    private void setSkipTimeControlsVisibility(int visibility) {
        this.mSkipTimeControls.setVisibility(visibility);
        ViewGroup viewGroup = this.mTabletSkipTimeButtons;
        if (viewGroup != null) {
            viewGroup.setVisibility(visibility);
        }
    }

    private void setUpsellText() {
        if (Factory.getAnalysisExperimentsManager().isUpsellNowPlayingPopActive()) {
            this.mUpsellNowPlaying.setSubscriptionUpsellText(getString(R.string.now_playing_upsell_genre_million_songs, "850,000", "7", getString(R.string.now_playing_upsell_pop)));
        } else if (Factory.getAnalysisExperimentsManager().isUpsellNowPlayingArenaRockActive()) {
            this.mUpsellNowPlaying.setSubscriptionUpsellText(getString(R.string.now_playing_upsell_genre, "100,000", "900,000", getString(R.string.now_playing_upsell_arena_rock)));
        } else {
            this.mUpsellNowPlaying.setSubscriptionUpsellText(R.string.now_playing_upsell_generic_text);
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        ExecutorService executorService = this.mQueryExecutor;
        if (executorService != null) {
            executorService.shutdown();
        }
        Cursor cursor = this.mQueueCursor;
        if (cursor != null) {
            cursor.close();
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshQueueContents() {
        this.mQueryExecutor.execute(new ContextAwareRunnable<Cursor>(getActivity()) { // from class: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment.12
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.music.utils.async.ContextAwareRunnable
            public Cursor runInBackground(Context context) {
                return UIQueueContents.getCursor(context);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.music.utils.async.ContextAwareRunnable
            public void runInForeground(Context context, Cursor cursor) {
                ExpandingScrollView bottomDrawer;
                Cursor cursor2 = NowPlayingControllerFragment.this.mQueueCursor;
                NowPlayingControllerFragment.this.mQueueCursor = cursor;
                if (NowPlayingControllerFragment.this.mQueueCursor != null) {
                    if (NowPlayingControllerFragment.this.mQueueCursor.getCount() == 0) {
                        NowPlayingControllerFragment.this.showQueue(false, false);
                        ExpandingScrollView bottomDrawer2 = NowPlayingControllerFragment.this.getBottomDrawer();
                        if (bottomDrawer2 != null) {
                            bottomDrawer2.setHidden(true);
                        }
                        NowPlayingControllerFragment.this.mTotalTime.setText("");
                        NowPlayingControllerFragment.this.mCurrentTime.setText("");
                        NowPlayingControllerFragment.this.mCurrentTime.setTag(null);
                        NowPlayingControllerFragment.this.mProgress.setProgress(0);
                        NowPlayingControllerFragment.this.mQueueCursor.close();
                        NowPlayingControllerFragment.this.mQueueCursor = null;
                    } else if (NowPlayingControllerFragment.this.mCurrentState == ExpandingScrollView.ExpandingState.HIDDEN && (bottomDrawer = NowPlayingControllerFragment.this.getBottomDrawer()) != null) {
                        bottomDrawer.setHidden(false);
                        NowPlayingControllerFragment.this.setCurrentState(ExpandingScrollView.ExpandingState.COLLAPSED);
                    }
                }
                NowPlayingControllerFragment.this.setupViewPager();
                NowPlayingControllerFragment.this.updateButtonsVisibility();
                NowPlayingControllerFragment.this.updateTrackInfo();
                if (NowPlayingControllerFragment.this.mQueueAdapter != null) {
                    NowPlayingControllerFragment.this.mQueueAdapter.swapCursor(NowPlayingControllerFragment.this.mQueueCursor);
                }
                if (cursor2 != null) {
                    cursor2.close();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshPlaybackControls() {
        PlaybackState playbackState;
        this.mPlaybackControls.refreshButtonsState();
        PlaybackControls playbackControls = this.mTabletCollapsedPlaybackControls;
        if (playbackControls != null) {
            playbackControls.refreshButtonsState();
        }
        if (this.mHeaderPauseButton != null && (playbackState = this.mPlaybackState) != null) {
            int i = playbackState.playerState;
            if (i == 1) {
                this.mHeaderPauseButton.setCurrentPlayState(1);
            } else if (i == 3) {
                this.mHeaderPauseButton.setCurrentPlayState(2);
            } else {
                this.mHeaderPauseButton.setCurrentPlayState(3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void queueNextRefresh(long delay) {
        Message obtainMessage = this.mHandler.obtainMessage(1);
        this.mHandler.removeMessages(1);
        this.mHandler.sendMessageDelayed(obtainMessage, delay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long refreshNow() {
        if (this.mPlaybackState == null || this.mCurrentState == ExpandingScrollView.ExpandingState.HIDDEN) {
            return 500L;
        }
        long elapsedTrackTimeMillis = PlaybackClient.getInstance(getContext()).getElapsedTrackTimeMillis();
        long j = this.mPosOverride;
        if (j >= 0) {
            elapsedTrackTimeMillis = j;
        }
        long j2 = this.mRefreshDelayMs;
        long j3 = j2 - (elapsedTrackTimeMillis % j2);
        if (elapsedTrackTimeMillis >= 0 && this.mDuration > 0) {
            long j4 = elapsedTrackTimeMillis / 1000;
            if (this.secondsOfLastTimestampRefresh != j4) {
                this.mCurrentTime.setText(StringUtils.makeTimeString(getActivity(), elapsedTrackTimeMillis));
                this.secondsOfLastTimestampRefresh = j4;
            }
            this.mProgress.setProgress((int) ((elapsedTrackTimeMillis * 1000) / this.mDuration));
        } else {
            this.mCurrentTime.setText(getContext().getString(R.string.no_time));
            this.secondsOfLastTimestampRefresh = 0L;
            this.mProgress.setProgress(0);
        }
        if (this.mPlaybackState.playerState != 3) {
            return -1L;
        }
        return j3;
    }

    /* loaded from: classes2.dex */
    private static class NowPlayingHandler extends Handler {
        final WeakReference<NowPlayingControllerFragment> mOwner;

        NowPlayingHandler(WeakReference<NowPlayingControllerFragment> owner) {
            this.mOwner = owner;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NowPlayingControllerFragment nowPlayingControllerFragment = this.mOwner.get();
            if (nowPlayingControllerFragment == null || !nowPlayingControllerFragment.isAdded()) {
                return;
            }
            int i = msg.what;
            if (i != 1) {
                if (i == 2) {
                    nowPlayingControllerFragment.setupPlayQueue();
                    return;
                }
                return;
            }
            long refreshNow = nowPlayingControllerFragment.refreshNow();
            if (nowPlayingControllerFragment.mIsStarted && refreshNow != -1) {
                nowPlayingControllerFragment.queueNextRefresh(refreshNow);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lockNowPlayingScreen() {
        if (DEBUG) {
            Log.d("NowPlayingController", "lockNowPlayingScreen");
        }
        QueueTrackListAdapter queueTrackListAdapter = this.mQueueAdapter;
        if (queueTrackListAdapter != null) {
            queueTrackListAdapter.setEnabled(false);
        }
        QueuePlayingFromHeaderView queuePlayingFromHeaderView = this.mQueuePlayingFromHeaderView;
        if (queuePlayingFromHeaderView != null) {
            queuePlayingFromHeaderView.lockQueueHeader();
        }
        this.mLockNowPlayingScreen = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unlockNowPlayingScreen() {
        if (DEBUG) {
            Log.d("NowPlayingController", "unlockNowPlayingScreen");
        }
        QueueTrackListAdapter queueTrackListAdapter = this.mQueueAdapter;
        if (queueTrackListAdapter != null) {
            queueTrackListAdapter.setEnabled(true);
        }
        QueuePlayingFromHeaderView queuePlayingFromHeaderView = this.mQueuePlayingFromHeaderView;
        if (queuePlayingFromHeaderView != null) {
            queuePlayingFromHeaderView.unlockQueueHeader();
        }
        this.mLockNowPlayingScreen = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTrackInfo() {
        int i;
        String str;
        String str2;
        PlaybackState playbackState;
        if (getActivity() == null || this.mQueueCursor == null) {
            return;
        }
        if (DEBUG) {
            Log.d("NowPlayingController", "updateTrackInfo");
        }
        if (this.mPlaybackState != null) {
            if (isCurrentTrackAudioAd()) {
                NowPlayingCompanionAdsView nowPlayingCompanionAdsView = this.mCompanionAdsView;
                if (nowPlayingCompanionAdsView != null) {
                    nowPlayingCompanionAdsView.setAdInfo(this.mPlaybackState.adInfo);
                }
                updateHeaderPagerAdapter();
                if (this.mPlaybackState.adInfo != null) {
                    this.mDuration = this.mPlaybackState.adInfo.durationMillis();
                } else {
                    Log.w("NowPlayingController", "adInfo is null even though we're playing an ad");
                    this.mDuration = 30000L;
                }
                this.mTotalTime.setText(StringUtils.makeTimeString(getContext(), this.mDuration));
                return;
            }
            NowPlayingCompanionAdsView nowPlayingCompanionAdsView2 = this.mCompanionAdsView;
            if (nowPlayingCompanionAdsView2 != null) {
                nowPlayingCompanionAdsView2.onTrackChanged();
            }
            NowPlayingOverlayAdsView nowPlayingOverlayAdsView = this.mOverlayAdsView;
            if (nowPlayingOverlayAdsView != null) {
                nowPlayingOverlayAdsView.onTrackChanged();
            }
            int i2 = this.mPlaybackState.queuePosition;
            if (i2 >= 0) {
                setCurrentPage(i2);
            } else {
                Log.w("NowPlayingController", "updateTrackInfo for an invalid queue position in the playback state");
            }
            int position = this.mQueueCursor.getPosition();
            int columnIndexOrThrow = this.mQueueCursor.getColumnIndexOrThrow("title");
            int columnIndexOrThrow2 = this.mQueueCursor.getColumnIndexOrThrow("artist");
            int columnIndexOrThrow3 = this.mQueueCursor.getColumnIndexOrThrow("album_id");
            int columnIndexOrThrow4 = this.mQueueCursor.getColumnIndexOrThrow("AlbumArtLocation");
            int columnIndexOrThrow5 = this.mQueueCursor.getColumnIndexOrThrow("Vid");
            int columnIndexOrThrow6 = this.mQueueCursor.getColumnIndexOrThrow("Nid");
            int columnIndexOrThrow7 = this.mQueueCursor.getColumnIndexOrThrow("duration");
            int columnIndexOrThrow8 = this.mQueueCursor.getColumnIndexOrThrow("audio_id");
            int columnIndexOrThrow9 = this.mQueueCursor.getColumnIndexOrThrow("Domain");
            int columnIndexOrThrow10 = this.mQueueCursor.getColumnIndexOrThrow("Rating");
            if (this.mQueueCursor.moveToPosition(i2)) {
                this.mDuration = this.mQueueCursor.getLong(columnIndexOrThrow7);
                if (getContext() == null) {
                    i = position;
                } else {
                    this.mTotalTime.setText(StringUtils.makeTimeString(getContext(), this.mDuration));
                    long j = this.mQueueCursor.getLong(columnIndexOrThrow8);
                    int i3 = this.mQueueCursor.getInt(columnIndexOrThrow9);
                    int i4 = this.mQueueCursor.getInt(columnIndexOrThrow10);
                    if (!DEBUG) {
                        i = position;
                    } else {
                        i = position;
                        StringBuilder sb = new StringBuilder(82);
                        sb.append("setCurrentPage: musicId ");
                        sb.append(j);
                        sb.append(" domain ");
                        sb.append(i3);
                        sb.append(" rating ");
                        sb.append(i4);
                        Log.i("NowPlayingController", sb.toString());
                    }
                    this.mCurrentAudioId = new ContentIdentifier(this.mQueueCursor.getLong(columnIndexOrThrow8), ContentIdentifier.Domain.fromDBValue(this.mQueueCursor.getInt(columnIndexOrThrow9)));
                    String string = this.mQueueCursor.getString(columnIndexOrThrow);
                    String string2 = this.mQueueCursor.getString(columnIndexOrThrow2);
                    if (!MusicUtils.isUnknown(string2)) {
                        str = string2;
                    } else {
                        str = getActivity().getString(R.string.unknown_artist_name);
                    }
                    long j2 = this.mQueueCursor.getLong(columnIndexOrThrow3);
                    String string3 = this.mQueueCursor.getString(columnIndexOrThrow4);
                    if (!Feature.get().isYouTubeContentAvailableAndNotCasting(getActivity())) {
                        str2 = null;
                    } else {
                        str2 = this.mQueueCursor.getString(columnIndexOrThrow5);
                    }
                    String string4 = this.mQueueCursor.getString(columnIndexOrThrow6);
                    ContainerDescriptor containerDescriptor = this.mPlaybackState.containerDescriptor;
                    this.mCurrentContainer = containerDescriptor;
                    QueuePlayingFromHeaderView queuePlayingFromHeaderView = this.mQueuePlayingFromHeaderView;
                    if (queuePlayingFromHeaderView != null && (playbackState = this.mPlaybackState) != null) {
                        queuePlayingFromHeaderView.update(containerDescriptor, playbackState.isRadio);
                    }
                    this.mRootView.setContentDescription(getString(R.string.nowplaying_art_content_description, string, str));
                    setRatings(i4);
                    NowPlayingTabletHeaderView nowPlayingTabletHeaderView = this.mTabletHeaderView;
                    if (nowPlayingTabletHeaderView != null) {
                        nowPlayingTabletHeaderView.updateView(string, str, Long.valueOf(j2), string3, str2, string4);
                    }
                }
                this.mQueueCursor.moveToPosition(i);
                queueNextRefresh(refreshNow());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestPlayQueueSetup() {
        if (DEBUG || DEBUG_QUEUE) {
            Log.v("NowPlayingController", "requestPlayQueueSetup");
        }
        this.mHandler.removeMessages(2);
        this.mHandler.sendEmptyMessageDelayed(2, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupPlayQueue() {
        if (this.mLockNowPlayingScreen) {
            if (DEBUG || DEBUG_QUEUE) {
                Log.v("NowPlayingController", "Not setting up play queue as screen is locked");
                return;
            }
            return;
        }
        ExpandingScrollView bottomDrawer = getBottomDrawer();
        PlaybackState playbackState = PlaybackClient.getInstance(getContext()).getPlaybackState();
        boolean z = true;
        if (playbackState != null) {
            CaqPlayQueueSongList caqPlayQueueSongList = new CaqPlayQueueSongList();
            this.mSongList = caqPlayQueueSongList;
            if (caqPlayQueueSongList == null) {
                Log.e("NowPlayingController", "The play queue not available.");
                return;
            } else if (getActivity() == null) {
                Log.e("NowPlayingController", "Not attached to an activity.");
                return;
            } else {
                QueueTrackListAdapter queueTrackListAdapter = new QueueTrackListAdapter(this, this.mSongList, getNetworkPolicyMonitor());
                this.mQueueAdapter = queueTrackListAdapter;
                queueTrackListAdapter.showAlbumArt(this.mQueueShown);
                this.mQueue.setAdapter((ListAdapter) this.mQueueAdapter);
                this.mQueue.setFastScrollEnabled(false);
                this.mQueue.scrollToNowPlaying();
                this.mQueue.setSongList(this.mSongList);
                this.mQueue.setOnItemClickListener(this.mQueueItemClickListener);
                updateButtonsVisibility();
                updatePlaybackMode(isWoodstockRadioMode());
                if (isWoodstockRadioMode()) {
                    boolean isCurrentTrackAudioAd = isCurrentTrackAudioAd();
                    boolean z2 = !isCurrentTrackAudioAd;
                    if (!playbackState.isSkipLimitReached && !isCurrentTrackAudioAd) {
                        z = false;
                    }
                    skipLimitReached(z, z2);
                }
                setupPlaybackMode();
                if (DEBUG || DEBUG_QUEUE) {
                    Log.v("NowPlayingController", "setupPlayQueue - refreshing queue contents");
                }
                refreshQueueContents();
                return;
            }
        }
        showQueue(false, false);
        if (bottomDrawer != null) {
            bottomDrawer.setHidden(true);
        }
    }

    private void setupPlaybackMode() {
        if (this.mSongList.isAlbumInfoExpandableInMediaPlayback()) {
            setupNormalPlaybackMode();
        } else {
            setupRestrictedPlaybackMode();
        }
    }

    private void updateQueueSwitcherState() {
        this.mQueueSwitcher.setImageResource(this.mQueueShown ? R.drawable.ic_queue_selected : R.drawable.ic_queue_dark);
        this.mQueueSwitcher.setContentDescription(getResources().getString(this.mQueueShown ? R.string.queue_switcher_close_description : R.string.queue_switcher_open_description));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showQueue(boolean show, boolean animate) {
        if (DEBUG) {
            Log.d("NowPlayingController", String.format("showQueue: current=%s, new=%s, animate=%s", Boolean.valueOf(this.mQueueShown), Boolean.valueOf(show), Boolean.valueOf(animate)));
        }
        if (this.mLockNowPlayingScreen) {
            return;
        }
        if (animate) {
            Animation animation = this.mArtPager.getAnimation();
            if (animation != null) {
                animation.setAnimationListener(null);
            }
            this.mArtPager.clearAnimation();
        }
        if (show) {
            this.mQueueWrapper.setVisibility(0);
            QueueTrackListAdapter queueTrackListAdapter = this.mQueueAdapter;
            if (queueTrackListAdapter != null) {
                queueTrackListAdapter.showAlbumArt(true);
            }
            this.mQueue.scrollToNowPlaying();
            if (!getPreferences().isXLargeScreen()) {
                enableScrubber(false);
            }
            if (animate) {
                Animation animation2 = this.mArtPager.getAnimation();
                if (animation2 != null) {
                    animation2.setAnimationListener(null);
                }
                this.mQueueFadeInAnimation.setAnimationListener(this.mQueueSlideDownAnimationListener);
                this.mQueueWrapper.startAnimation(this.mQueueFadeInAnimation);
            }
            if (!this.mIsTablet) {
                MediaRouteButton mediaRouteButton = this.mMediaRouteButton;
                if (mediaRouteButton != null) {
                    mediaRouteButton.setImportantForAccessibility(2);
                }
                ImageView imageView = this.mRepeatButton;
                if (imageView != null) {
                    imageView.setImportantForAccessibility(2);
                }
                ImageView imageView2 = this.mShuffleButton;
                if (imageView2 != null) {
                    imageView2.setImportantForAccessibility(2);
                }
            }
        } else {
            this.mArtPager.setVisibility(0);
            if (!this.mIsRestrictedPlaybackMode && !isWoodstockRadioMode()) {
                enableScrubber(true);
            }
            if (animate) {
                this.mQueueFadeOutAnimation.setAnimationListener(this.mQueueSlideUpAnimationListener);
                this.mQueueWrapper.startAnimation(this.mQueueFadeOutAnimation);
            } else {
                this.mQueueWrapper.setVisibility(4);
            }
            if (!this.mIsTablet) {
                MediaRouteButton mediaRouteButton2 = this.mMediaRouteButton;
                if (mediaRouteButton2 != null) {
                    mediaRouteButton2.setImportantForAccessibility(1);
                }
                ImageView imageView3 = this.mRepeatButton;
                if (imageView3 != null) {
                    imageView3.setImportantForAccessibility(1);
                }
                ImageView imageView4 = this.mShuffleButton;
                if (imageView4 != null) {
                    imageView4.setImportantForAccessibility(1);
                }
            }
        }
        this.mQueueShown = show;
        updateQueueSwitcherState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshTabletHeader() {
        if (!this.mIsTablet) {
            return;
        }
        boolean isCurrentTrackAudioAd = isCurrentTrackAudioAd();
        if (this.mCurrentState == ExpandingScrollView.ExpandingState.FULLY_EXPANDED) {
            this.mTabletAdsHeaderView.setVisibility(isCurrentTrackAudioAd ? 0 : 8);
            this.mTabletHeaderAdsWrapper.setVisibility(isCurrentTrackAudioAd ? 0 : 8);
            this.mTabletHeaderView.setVisibility(isCurrentTrackAudioAd ? 8 : 0);
            this.mTabletHeaderView.setIsClosed(false);
            this.mTabletHeaderPlaybackControlsWrapper.setVisibility(8);
            View view = this.mMediaRouteButtonWrapper;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        this.mTabletAdsHeaderView.setVisibility(isCurrentTrackAudioAd ? 0 : 8);
        this.mTabletHeaderAdsWrapper.setVisibility(isCurrentTrackAudioAd ? 0 : 8);
        this.mTabletHeaderView.setVisibility(isCurrentTrackAudioAd ? 8 : 0);
        this.mTabletHeaderView.setIsClosed(true);
        this.mTabletHeaderPlaybackControlsWrapper.setVisibility(isCurrentTrackAudioAd ? 8 : 0);
        View view2 = this.mMediaRouteButtonWrapper;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // com.google.android.music.ui.common.ExpandingScrollView.ExpandingScrollViewListener
    public void onExpandingStateChanged(ExpandingScrollView source, ExpandingScrollView.ExpandingState oldState, ExpandingScrollView.ExpandingState newState) {
        View view;
        View view2;
        if (DEBUG) {
            Log.v("NowPlayingController", String.format("ExpandingStateChanged: oldState=%s, newState=%s", oldState, newState));
        }
        NowPlayingOverlayAdsView nowPlayingOverlayAdsView = this.mOverlayAdsView;
        if (nowPlayingOverlayAdsView != null) {
            nowPlayingOverlayAdsView.updateAdsState(newState);
        }
        setCurrentState(newState);
        if (newState == ExpandingScrollView.ExpandingState.FULLY_EXPANDED) {
            PlayPauseButton playPauseButton = this.mHeaderPauseButton;
            if (playPauseButton != null) {
                playPauseButton.setVisibility(8);
            }
            if (this.mPlaybackState.isAudioAd) {
                this.mOverflowMenu.setVisibility(4);
                this.mRestoreOverflowVisibility = true;
            } else {
                this.mOverflowMenu.setVisibility(0);
            }
            this.mQueueSwitcher.setVisibility(0);
            LinkableViewPager linkableViewPager = this.mHeaderPager;
            if (linkableViewPager != null) {
                linkableViewPager.getBackground().setAlpha(230);
            }
            NowPlayingTabletHeaderView nowPlayingTabletHeaderView = this.mTabletHeaderView;
            if (nowPlayingTabletHeaderView != null) {
                nowPlayingTabletHeaderView.getBackground().setAlpha(230);
            }
            if (this.mIsTablet && (view2 = this.mMediaRouteButtonWrapper) != null) {
                view2.setVisibility(0);
            }
        } else if (newState == ExpandingScrollView.ExpandingState.COLLAPSED) {
            PlayPauseButton playPauseButton2 = this.mHeaderPauseButton;
            if (playPauseButton2 != null) {
                playPauseButton2.setVisibility(0);
            }
            this.mOverflowMenu.setVisibility(8);
            this.mQueueSwitcher.setVisibility(8);
            LinkableViewPager linkableViewPager2 = this.mHeaderPager;
            if (linkableViewPager2 != null) {
                linkableViewPager2.getBackground().setAlpha(255);
            }
            NowPlayingTabletHeaderView nowPlayingTabletHeaderView2 = this.mTabletHeaderView;
            if (nowPlayingTabletHeaderView2 != null) {
                nowPlayingTabletHeaderView2.getBackground().setAlpha(255);
            }
            showQueue(false, false);
            if (this.mIsTablet && (view = this.mMediaRouteButtonWrapper) != null) {
                view.setVisibility(8);
            }
        }
        refreshTabletHeader();
        updateActivityRootVisibility();
        LocalBroadcastManager.getInstance(getActivity()).sendBroadcast(new Intent("com.google.android.music.nowplaying.DRAWER_STATE_CHANGED_ACTION"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTabletMetadataWidth() {
        if (this.mIsTablet) {
            View view = this.mRootView;
            int width = view != null ? view.getWidth() : -2;
            if (width == 0) {
                width = -2;
            }
            this.mTabletHeaderView.setMetadataViewWidth(width);
        }
    }

    /* renamed from: com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment$14  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass14 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState;

        static {
            int[] iArr = new int[ExpandingScrollView.ExpandingState.values().length];
            $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState = iArr;
            try {
                iArr[ExpandingScrollView.ExpandingState.COLLAPSED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState[ExpandingScrollView.ExpandingState.FULLY_EXPANDED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState[ExpandingScrollView.ExpandingState.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    @Override // com.google.android.music.ui.common.ExpandingScrollView.ExpandingScrollViewListener
    public void onMoving(ExpandingScrollView source, ExpandingScrollView.ExpandingState baseState, float ratio) {
        int i = AnonymousClass14.$SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState[baseState.ordinal()];
        if (i == 1) {
            this.mArtPager.setAlpha(Math.max(ratio, 0.5f));
            source.getBackground().setAlpha((int) (ratio * 255.0f));
        } else if (i == 2) {
            this.mArtPager.setAlpha(1.0f);
            source.getBackground().setAlpha(0);
        } else if (i == 3) {
            source.getBackground().setAlpha(0);
        }
        this.mOnMovingState = baseState;
        updateActivityRootVisibility();
    }

    private void updateActivityRootVisibility() {
        int i;
        ExpandingScrollView.ExpandingState expandingState;
        if (this.mCurrentState == ExpandingScrollView.ExpandingState.FULLY_EXPANDED && (expandingState = this.mOnMovingState) != null && expandingState == ExpandingScrollView.ExpandingState.FULLY_EXPANDED) {
            i = 4;
        } else {
            i = 0;
        }
        getBaseActivity().setRootVisibility(i);
    }

    @Override // com.google.android.music.ui.common.ExpandingScrollView.ExpandingScrollViewListener
    public void onDragStarted(ExpandingScrollView source, ExpandingScrollView.ExpandingState currentState) {
        getBaseActivity().enableSideDrawer(false);
        if (this.mIsTablet) {
            this.mTabletHeaderView.setIsClosed(false);
            this.mTabletHeaderPlaybackControlsWrapper.setVisibility(8);
        }
    }

    @Override // com.google.android.music.ui.common.ExpandingScrollView.ExpandingScrollViewListener
    public void onDragEnded(ExpandingScrollView source, ExpandingScrollView.ExpandingState endState) {
        if (!getBaseActivity().isEmptyScreenShowing()) {
            getBaseActivity().enableSideDrawer(endState != ExpandingScrollView.ExpandingState.FULLY_EXPANDED);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v == this.mQueueSwitcher) {
            showQueue(!this.mQueueShown, true);
        } else if (v == this.mOverflowMenu) {
            if (this.mIsRestrictedPlaybackMode) {
                new ScreenMenuHandler(this, new Document(), ScreenMenuHandler.ScreenMenuType.NOW_PLAYING_RESTRICTED).showPopupMenu(v);
            } else if (this.mQueueAdapter != null) {
                new ScreenMenuHandler(this, this.mQueueAdapter.getDocument(PlaybackClient.getInstance(getContext()).getPlaybackState().queuePosition), ScreenMenuHandler.ScreenMenuType.NOW_PLAYING).showPopupMenu(v);
            }
        } else if (v == this.mHeaderPauseButton) {
            this.mPlaybackControls.handlePlayPauseButtonClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupViewPager() {
        PagerAdapter pagerAdapter = this.mArtPagerAdapter;
        if (pagerAdapter == null) {
            this.mArtPagerAdapter = new NowPlayingArtPageAdapter(this.mArtPager);
        } else {
            this.mArtPager.setAdapter(pagerAdapter);
            this.mArtPagerAdapter.notifyDataSetChanged();
        }
        LinkableViewPager linkableViewPager = this.mHeaderPager;
        if (linkableViewPager != null) {
            PagerAdapter pagerAdapter2 = this.mHeaderPagerAdapter;
            if (pagerAdapter2 == null) {
                this.mHeaderPagerAdapter = new NowPlayingHeaderPageAdapter(this.mHeaderPager);
            } else {
                linkableViewPager.setAdapter(pagerAdapter2);
                this.mHeaderPagerAdapter.notifyDataSetChanged();
            }
        }
        PlaybackState playbackState = this.mPlaybackState;
        if (playbackState != null) {
            int i = playbackState.queuePosition;
            if (DEBUG) {
                Log.i("NowPlayingController", String.format("setupViewPager: setCurrentPage to %s", Integer.valueOf(i)));
            }
            if (i >= 0) {
                setCurrentPage(this.mPlaybackState.queuePosition);
            } else {
                Log.w("NowPlayingController", "setupViewPager while queuePos in playback state is uninitialized");
            }
        }
        refreshTabletHeader();
    }

    private void updateHeaderPagerAdapter() {
        PagerAdapter pagerAdapter;
        if (this.mHeaderPager != null && (pagerAdapter = this.mHeaderPagerAdapter) != null) {
            pagerAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getPageCount() {
        MusicUtils.assertUiThread();
        Cursor cursor = this.mQueueCursor;
        if (cursor != null) {
            return cursor.getCount();
        }
        return 0;
    }

    private void setCurrentPage(int queuePos) {
        PagerAdapter pagerAdapter = this.mArtPagerAdapter;
        if (pagerAdapter != null && queuePos < pagerAdapter.getCount()) {
            if (DEBUG) {
                StringBuilder sb = new StringBuilder(38);
                sb.append("setCurrentPage to position ");
                sb.append(queuePos);
                Log.i("NowPlayingController", sb.toString());
            }
            ContentIdentifier contentIdentifier = getContentIdentifier(queuePos);
            this.mArtPager.setCurrentItem(queuePos, (contentIdentifier == null || contentIdentifier.equals(this.mCurrentAudioId)) ? false : true);
        } else if (DEBUG || DEBUG_QUEUE) {
            Log.d("NowPlayingController", "setCurrentPage: Cursor not updated yet. Wait for the next update.");
        }
    }

    private ContentIdentifier getContentIdentifier(int queuePos) {
        Cursor cursor = this.mQueueCursor;
        if (cursor == null) {
            int position = cursor.getPosition();
            try {
                return this.mQueueCursor.moveToPosition(queuePos) ? new ContentIdentifier(this.mQueueCursor.getLong(this.mQueueCursor.getColumnIndexOrThrow("audio_id")), ContentIdentifier.Domain.fromDBValue(this.mQueueCursor.getInt(this.mQueueCursor.getColumnIndexOrThrow("Domain")))) : null;
            } finally {
                this.mQueueCursor.moveToPosition(position);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePageSelected(final int position) {
        if (DEBUG) {
            StringBuilder sb = new StringBuilder(27);
            sb.append("onPageSelected: ");
            sb.append(position);
            Log.d("NowPlayingController", sb.toString());
        }
        if (PlaybackClient.getInstance(getContext()).getPlaybackState().queuePosition == position) {
            if (DEBUG || DEBUG_QUEUE) {
                Log.d("NowPlayingController", "Setting to the same position. No-op.");
                return;
            }
            return;
        }
        PlaybackClient.getInstance(getContext()).playSongList(new CaqPlayQueueSongList(), position);
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        QueuePlayingFromHeaderView queuePlayingFromHeaderView = this.mQueuePlayingFromHeaderView;
        if (queuePlayingFromHeaderView != null) {
            queuePlayingFromHeaderView.updateBackground();
        }
    }

    @Override // com.google.android.music.ui.NowPlayingController
    public void requestOpenNowPlayingScreen(BaseActivity activity) {
        Preconditions.checkArgument(activity == getBaseActivity(), "Now playing screen can only be opened from the activity it's attached to");
        this.mHandler.postDelayed(this.mOpenDrawerRunnable, 500L);
    }

    public boolean onKeyDownMediaRouterHandling(int keyCode, KeyEvent event) {
        if (this.mIsMediaRouterIntegrationEnabled) {
            if (keyCode == 24 || keyCode == 25) {
                MusicUtils.assertMainThread();
                MediaRouter.RouteInfo selectedRoute = MediaRouterWrapper.getInstance().getMediaRouter(getContext()).getSelectedRoute();
                if (CastUtils.isRemoteControlIntentRoute(getContext(), selectedRoute)) {
                    selectedRoute.requestUpdateVolume(keyCode == 24 ? 1 : -1);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.google.android.music.ui.common.RatingSelector.RatingListener
    public void onRatingChanged(int rating) {
        PlaybackClient.getInstance(getContext()).setRating(this.mCurrentAudioId, rating);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class NowPlayingArtPageAdapter extends FragmentStatePagerAdapter implements ViewPager.OnPageChangeListener {
        private ViewPager mPager;

        public NowPlayingArtPageAdapter(ViewPager pager) {
            super(NowPlayingControllerFragment.this.getChildFragmentManager());
            this.mPager = pager;
            pager.setAdapter(this);
            this.mPager.setOnPageChangeListener(this);
        }

        @Override // android.support.v4.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public Parcelable saveState() {
            return null;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object o) {
            if (NowPlayingControllerFragment.this.mQueueCursor != null && NowPlayingControllerFragment.DEBUG) {
                String valueOf = String.valueOf(o);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 39);
                sb.append("getItemPosition: o=");
                sb.append(valueOf);
                sb.append(", result=");
                sb.append(-2);
                Log.d("NowPlayingController", sb.toString());
            }
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return NowPlayingControllerFragment.this.getPageCount();
        }

        @Override // android.support.v4.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            String str;
            String str2;
            String str3;
            MusicUtils.assertUiThread();
            if (NowPlayingControllerFragment.this.mQueueCursor != null) {
                int position2 = NowPlayingControllerFragment.this.mQueueCursor.getPosition();
                try {
                    if (NowPlayingControllerFragment.this.mQueueCursor.moveToPosition(position)) {
                        int columnIndexOrThrow = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("audio_id");
                        int columnIndexOrThrow2 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("title");
                        int columnIndexOrThrow3 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("album_id");
                        int columnIndexOrThrow4 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("album");
                        int columnIndexOrThrow5 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("artist");
                        int columnIndexOrThrow6 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("Vid");
                        int columnIndexOrThrow7 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("VThumbnailUrl");
                        int columnIndexOrThrow8 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("AlbumArtLocation");
                        String string = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow2);
                        long j = NowPlayingControllerFragment.this.mQueueCursor.getLong(columnIndexOrThrow3);
                        String string2 = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow4);
                        String string3 = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow5);
                        long j2 = NowPlayingControllerFragment.this.mQueueCursor.getLong(columnIndexOrThrow);
                        if (!NowPlayingControllerFragment.this.mQueueCursor.isNull(columnIndexOrThrow6)) {
                            str = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow6);
                        } else {
                            str = null;
                        }
                        if (!NowPlayingControllerFragment.this.mQueueCursor.isNull(columnIndexOrThrow7)) {
                            str2 = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow7);
                        } else {
                            str2 = null;
                        }
                        if (MusicUtils.isUnknown(string2)) {
                            string2 = NowPlayingControllerFragment.this.getActivity().getString(R.string.unknown_album_name);
                        }
                        if (MusicUtils.isUnknown(string3)) {
                            string3 = NowPlayingControllerFragment.this.getActivity().getString(R.string.unknown_artist_name);
                        }
                        String albumArtUrl = NowPlayingControllerFragment.this.mSongList instanceof SharedSongList ? ((SharedSongList) NowPlayingControllerFragment.this.mSongList).getAlbumArtUrl(NowPlayingControllerFragment.this.getActivity()) : null;
                        if (TextUtils.isEmpty(albumArtUrl)) {
                            str3 = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow8);
                        } else {
                            str3 = albumArtUrl;
                        }
                        if (NowPlayingControllerFragment.DEBUG) {
                            Log.d("NowPlayingController", String.format("Loading art page: position=%d, title=%s", Integer.valueOf(position), string));
                        }
                        return NowPlayingArtPageFragment.newInstance(position, string, string2, string3, j, str3, j2, str, str2);
                    }
                } finally {
                    NowPlayingControllerFragment.this.mQueueCursor.moveToPosition(position2);
                }
            }
            StringBuilder sb = new StringBuilder(57);
            sb.append("Could not extract metadata for queue position ");
            sb.append(position);
            Log.e("NowPlayingController", sb.toString());
            return NowPlayingArtPageFragment.newInstance(position, "", "", "", 0L, "", 0L, "", "");
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            NowPlayingControllerFragment.this.handlePageSelected(position);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class NowPlayingHeaderPageAdapter extends FragmentStatePagerAdapter implements ViewPager.OnPageChangeListener {
        private boolean mButtonsHidden;
        private NowPlayingBaseHeaderPageFragment mCurrentPrimaryItem;
        private boolean mPageScrolling;
        private ViewPager mPager;

        public NowPlayingHeaderPageAdapter(ViewPager pager) {
            super(NowPlayingControllerFragment.this.getChildFragmentManager());
            this.mCurrentPrimaryItem = null;
            this.mPager = pager;
            pager.setAdapter(this);
            this.mPager.setOnPageChangeListener(this);
        }

        @Override // android.support.v4.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public Parcelable saveState() {
            return null;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object o) {
            if (NowPlayingControllerFragment.DEBUG) {
                String valueOf = String.valueOf(o);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
                sb.append("getItemPosition: ");
                sb.append(valueOf);
                Log.d("NowPlayingController", sb.toString());
                return -2;
            }
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return NowPlayingControllerFragment.this.getPageCount();
        }

        @Override // android.support.v4.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(ViewGroup container, int position, Object object) {
            super.setPrimaryItem(container, position, object);
            NowPlayingBaseHeaderPageFragment nowPlayingBaseHeaderPageFragment = (NowPlayingBaseHeaderPageFragment) object;
            if (nowPlayingBaseHeaderPageFragment != null && !nowPlayingBaseHeaderPageFragment.equals(this.mCurrentPrimaryItem)) {
                NowPlayingBaseHeaderPageFragment nowPlayingBaseHeaderPageFragment2 = this.mCurrentPrimaryItem;
                if (nowPlayingBaseHeaderPageFragment2 != null) {
                    nowPlayingBaseHeaderPageFragment2.setIsCurrentlySelected(false);
                }
                nowPlayingBaseHeaderPageFragment.setIsCurrentlySelected(true);
                this.mCurrentPrimaryItem = nowPlayingBaseHeaderPageFragment;
            }
        }

        @Override // android.support.v4.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            String str;
            String str2;
            String str3;
            MusicUtils.assertUiThread();
            if (NowPlayingControllerFragment.this.mQueueCursor != null && !NowPlayingControllerFragment.this.isCurrentTrackAudioAd()) {
                int position2 = NowPlayingControllerFragment.this.mQueueCursor.getPosition();
                try {
                    if (NowPlayingControllerFragment.this.mQueueCursor.moveToPosition(position)) {
                        int columnIndexOrThrow = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("SourceId");
                        int columnIndexOrThrow2 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("title");
                        int columnIndexOrThrow3 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("artist");
                        int columnIndexOrThrow4 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("album_id");
                        int columnIndexOrThrow5 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("album");
                        int columnIndexOrThrow6 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("Vid");
                        int columnIndexOrThrow7 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("Nid");
                        int columnIndexOrThrow8 = NowPlayingControllerFragment.this.mQueueCursor.getColumnIndexOrThrow("hasRemote");
                        long j = NowPlayingControllerFragment.this.mQueueCursor.getLong(columnIndexOrThrow);
                        String string = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow2);
                        String string2 = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow5);
                        String string3 = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow3);
                        long j2 = NowPlayingControllerFragment.this.mQueueCursor.getLong(columnIndexOrThrow4);
                        boolean z = NowPlayingControllerFragment.this.mQueueCursor.getInt(columnIndexOrThrow8) == 0;
                        if (!NowPlayingControllerFragment.this.mQueueCursor.isNull(columnIndexOrThrow6)) {
                            str = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow6);
                        } else {
                            str = null;
                        }
                        if (!NowPlayingControllerFragment.this.mQueueCursor.isNull(columnIndexOrThrow7)) {
                            str2 = NowPlayingControllerFragment.this.mQueueCursor.getString(columnIndexOrThrow7);
                        } else {
                            str2 = null;
                        }
                        if (!MusicUtils.isUnknown(string2)) {
                            str3 = string2;
                        } else {
                            str3 = NowPlayingControllerFragment.this.getActivity().getString(R.string.unknown_album_name);
                        }
                        if (MusicUtils.isUnknown(string3)) {
                            string3 = NowPlayingControllerFragment.this.getActivity().getString(R.string.unknown_artist_name);
                        }
                        String albumArtUrl = NowPlayingControllerFragment.this.mSongList instanceof SharedSongList ? ((SharedSongList) NowPlayingControllerFragment.this.mSongList).getAlbumArtUrl(NowPlayingControllerFragment.this.getActivity()) : null;
                        if (NowPlayingControllerFragment.DEBUG) {
                            Log.d("NowPlayingController", String.format("Loading header page: position=%d, title=%s", Integer.valueOf(position), string));
                        }
                        return NowPlayingHeaderPageFragment.newInstance(position, string, str3, string3, j2, albumArtUrl, str, str2, j, z);
                    }
                } finally {
                    NowPlayingControllerFragment.this.mQueueCursor.moveToPosition(position2);
                }
            } else if (Feature.get().isAudioAdsEnabled(NowPlayingControllerFragment.this.getContext())) {
                return new NowPlayingAdsHeaderPageFragment();
            }
            StringBuilder sb = new StringBuilder(57);
            sb.append("Could not extract metadata for queue position ");
            sb.append(position);
            Log.e("NowPlayingController", sb.toString());
            return NowPlayingHeaderPageFragment.newInstance(position, "", "", "", 0L, "", "", "", 0L, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
            if (state == 0) {
                if (this.mButtonsHidden) {
                    NowPlayingControllerFragment.this.mHeaderButtonsWrapper.clearAnimation();
                    StatefulAlphaAnimation statefulAlphaAnimation = new StatefulAlphaAnimation(0.0f, 1.0f);
                    statefulAlphaAnimation.setDuration(100L);
                    statefulAlphaAnimation.setFillAfter(true);
                    NowPlayingControllerFragment.this.mHeaderButtonsWrapper.startAnimation(statefulAlphaAnimation);
                    this.mPageScrolling = false;
                    this.mButtonsHidden = false;
                    return;
                }
                return;
            }
            this.mPageScrolling = true;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            if (this.mPageScrolling && !this.mButtonsHidden) {
                double d = positionOffset;
                if ((d > 0.01d && d < 0.5d) || (d < 0.99d && d > 0.5d)) {
                    NowPlayingControllerFragment.this.mHeaderButtonsWrapper.clearAnimation();
                    StatefulAlphaAnimation statefulAlphaAnimation = new StatefulAlphaAnimation(1.0f, 0.0f);
                    statefulAlphaAnimation.setDuration(100L);
                    statefulAlphaAnimation.setFillAfter(true);
                    NowPlayingControllerFragment.this.mHeaderButtonsWrapper.startAnimation(statefulAlphaAnimation);
                    this.mButtonsHidden = true;
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
        }
    }

    /* loaded from: classes2.dex */
    private class UiMediaRouterControllerCallbackImpl implements UiMediaRouterController.Callback {
        private UiMediaRouterControllerCallbackImpl() {
        }

        @Override // com.google.android.music.ui.mrp.UiMediaRouterController.Callback
        public void onVolumeControlStreamChangeRequested(int streamType) {
        }

        @Override // com.google.android.music.ui.mrp.UiMediaRouterController.Callback
        public void onInvalidRouteSelected(MediaRouter.RouteInfo route) {
            CastUtils.showInvalidRouteSelectedToast(NowPlayingControllerFragment.this.getContext(), route);
        }

        @Override // com.google.android.music.ui.mrp.UiMediaRouterController.Callback
        public void onRouteAvailabilityChange(boolean isAvailable) {
        }
    }
}
