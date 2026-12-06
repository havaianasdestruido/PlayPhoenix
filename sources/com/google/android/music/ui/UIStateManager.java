package com.google.android.music.ui;

import android.accounts.Account;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.music.Factory;
import com.google.android.music.NautilusStatus;
import com.google.android.music.download.cache.ICacheManager;
import com.google.android.music.download.cache.TrackCacheService;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.playback2.mediarouter.MediaRouterSynchronizer;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MediaStoreImportService;
import com.google.android.music.ui.mrp.UiMediaRouterController;
import com.google.android.music.ui.mrp.UiMediaRouterControllerImpl;
import com.google.android.music.ui.utils.MusicNetworkStack;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MediaRouterWrapper;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.RouteChecker;
import com.google.android.play.utils.NetworkInfoUtil;
import com.google.android.play.utils.PlayCommonNetworkStack;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class UIStateManager {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private static UIStateManager sInstance;
    private final Context mApplicationContext;
    private ICacheManager mCacheManager;
    private NautilusStatus mCachedNautilusStatus;
    private Account mCachedSelectedAccount;
    private final Handler mHandler;
    private PlayCommonNetworkStack mPlayCommonNetworkStack;
    private final PlaybackClientInterface mPlaybackClient;
    private boolean mPreferenceChangeListenerRegistered;
    private final MusicPreferences mPrefs;
    private List<Runnable> mRunOnPlaybackServiceConnected;
    private boolean mShowNowPlayingOnNextResume;
    private Optional<UiMediaRouterController> mUiMediaRouterController;
    private final List<UIStateChangeListener> mStateChangeListeners = new ArrayList();
    private ConfigUtils.ChangeListener mConfigUtilsChangeListener = new ConfigUtils.ChangeListener() { // from class: com.google.android.music.ui.UIStateManager.1
        @Override // com.google.android.music.utils.ConfigUtils.ChangeListener
        public void onReset() {
            UIStateManager.this.refreshAccountStatus();
        }
    };
    private final ServiceConnection mMediaStoreImportConnection = new ServiceConnection(this) { // from class: com.google.android.music.ui.UIStateManager.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };
    private final ServiceConnection mCacheManagerConnection = new ServiceConnection() { // from class: com.google.android.music.ui.UIStateManager.3
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            UIStateManager.this.mCacheManager = ICacheManager.Stub.asInterface(service);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            UIStateManager.this.mCacheManager = null;
        }
    };
    private boolean mCurrentUIVisibility = false;
    private Runnable mMarkUIVisibleRunnable = new Runnable() { // from class: com.google.android.music.ui.UIStateManager.4
        @Override // java.lang.Runnable
        public void run() {
            UIStateManager.this.setUIVisibility(true);
        }
    };
    private Runnable mMarkUIInvisibleRunnable = new Runnable() { // from class: com.google.android.music.ui.UIStateManager.5
        @Override // java.lang.Runnable
        public void run() {
            UIStateManager.this.setUIVisibility(false);
        }
    };
    private final SharedPreferences.OnSharedPreferenceChangeListener mPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.music.ui.UIStateManager.6
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
            UIStateManager.this.refreshAccountStatus();
        }
    };
    private final BroadcastReceiver mAccountReceiver = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.ui.UIStateManager.7
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            UIStateManager.this.refreshAccountStatus();
        }
    };

    /* loaded from: classes2.dex */
    public interface UIStateChangeListener {
        void onAccountStatusUpdate(Account selectedAccount, NautilusStatus nautilusStatus);
    }

    private UIStateManager(Context context) {
        MusicUtils.assertUiThread();
        MusicUtils.assertUiProcess(context, "UIStateManager should be initialized in UI process only");
        Context applicationContext = context.getApplicationContext();
        this.mApplicationContext = applicationContext;
        this.mPlaybackClient = PlaybackClient.getInstance(applicationContext);
        this.mHandler = new Handler();
        MusicPreferences musicPreferences = Factory.getMusicPreferences(this.mApplicationContext);
        this.mPrefs = musicPreferences;
        musicPreferences.registerOnSharedPreferenceChangeListener(this.mPreferenceChangeListener);
        this.mPreferenceChangeListenerRegistered = true;
        MediaRouterSynchronizer newMediaRouterSynchronizer = Factory.newMediaRouterSynchronizer(context, MediaRouterSynchronizer.Process.UI);
        this.mUiMediaRouterController = Optional.of(new UiMediaRouterControllerImpl(context, Factory.newMediaRouterClient(context, newMediaRouterSynchronizer), MediaRouterWrapper.getInstance(), newMediaRouterSynchronizer, new RouteChecker(context), Looper.getMainLooper()));
        this.mApplicationContext.bindService(new Intent(this.mApplicationContext, MediaStoreImportService.class), this.mMediaStoreImportConnection, 1);
        this.mApplicationContext.bindService(new Intent(this.mApplicationContext, TrackCacheService.class), this.mCacheManagerConnection, 1);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.music.accountchanged");
        intentFilter.addAction("android.accounts.LOGIN_ACCOUNTS_CHANGED");
        this.mApplicationContext.registerReceiver(this.mAccountReceiver, intentFilter);
        ConfigUtils.registerChangeListener(this.mConfigUtilsChangeListener);
    }

    public static UIStateManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new UIStateManager(context);
        }
        return sInstance;
    }

    public static UIStateManager getInstance() throws IllegalStateException {
        UIStateManager uIStateManager = sInstance;
        if (uIStateManager == null) {
            throw new IllegalStateException("App state is not initialized");
        }
        return uIStateManager;
    }

    public MusicPreferences getPrefs() {
        return this.mPrefs;
    }

    public ICacheManager getCacheManager() {
        return this.mCacheManager;
    }

    public void onResume() {
        this.mHandler.removeCallbacks(this.mMarkUIInvisibleRunnable);
        this.mHandler.post(this.mMarkUIVisibleRunnable);
    }

    public void onPause() {
        this.mHandler.postDelayed(this.mMarkUIInvisibleRunnable, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUIVisibility(final boolean visible) {
        if (this.mCurrentUIVisibility == visible) {
            return;
        }
        this.mCurrentUIVisibility = visible;
    }

    public void registerUIStateChangeListener(UIStateChangeListener listener) {
        MusicUtils.assertUiThread();
        this.mStateChangeListeners.add(listener);
    }

    public void unregisterUIStateChangeListener(UIStateChangeListener listener) {
        MusicUtils.assertUiThread();
        this.mStateChangeListeners.remove(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAccountStatus() {
        this.mHandler.post(new Runnable() { // from class: com.google.android.music.ui.UIStateManager.8
            @Override // java.lang.Runnable
            public void run() {
                NautilusStatus nautilusStatus = UIStateManager.this.mPrefs.getNautilusStatus();
                Account syncAccount = UIStateManager.this.mPrefs.getSyncAccount();
                if (UIStateManager.this.mCachedNautilusStatus != nautilusStatus || !Objects.equal(syncAccount, UIStateManager.this.mCachedSelectedAccount)) {
                    if (UIStateManager.LOGV) {
                        String valueOf = String.valueOf(UIStateManager.this.mCachedNautilusStatus);
                        String valueOf2 = String.valueOf(nautilusStatus);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28 + String.valueOf(valueOf2).length());
                        sb.append("Nautilus status changed ");
                        sb.append(valueOf);
                        sb.append(" to ");
                        sb.append(valueOf2);
                        Log.v("UIStateManager", sb.toString());
                    }
                    UIStateManager.this.mCachedNautilusStatus = nautilusStatus;
                    UIStateManager.this.mCachedSelectedAccount = syncAccount;
                    for (UIStateChangeListener uIStateChangeListener : UIStateManager.this.mStateChangeListeners) {
                        uIStateChangeListener.onAccountStatusUpdate(UIStateManager.this.mCachedSelectedAccount, UIStateManager.this.mCachedNautilusStatus);
                    }
                }
            }
        });
    }

    public void addRunOnPlaybackServiceConnected(Runnable runnable) {
        runnable.run();
    }

    public void removeRunOnPlaybackServiceConnected(Runnable runnable) {
        if (this.mRunOnPlaybackServiceConnected != null) {
            do {
            } while (this.mRunOnPlaybackServiceConnected.remove(runnable));
        }
    }

    public PlayCommonNetworkStack getPlayCommonNetworkStack() {
        MusicUtils.assertUiThread();
        if (this.mPlayCommonNetworkStack == null) {
            boolean z = !this.mPrefs.isPlayCacheCleaned();
            if (z) {
                Log.i("UIStateManager", "Clearing play cache");
            }
            try {
                this.mPlayCommonNetworkStack = new MusicNetworkStack(this.mApplicationContext, new NetworkInfoUtil.NetworkInfoCache(this) { // from class: com.google.android.music.ui.UIStateManager.9
                    @Override // com.google.android.play.utils.NetworkInfoUtil.NetworkInfoCache
                    public NetworkInfo getNetworkInfo(Context context) {
                        return Factory.getNetworkConnectivityMonitor(context).getNetworkInfo();
                    }
                }, z);
            } finally {
                if (z) {
                    this.mPrefs.setPlayCacheCleaned();
                }
            }
        }
        return this.mPlayCommonNetworkStack;
    }

    public void showNowPlayingOnNextResume() {
        this.mShowNowPlayingOnNextResume = true;
    }

    public boolean clearNowPlayingOnNextResume() {
        boolean z = this.mShowNowPlayingOnNextResume;
        this.mShowNowPlayingOnNextResume = false;
        return z;
    }

    public Optional<UiMediaRouterController> getUiMediaRouterController() {
        return this.mUiMediaRouterController;
    }
}
