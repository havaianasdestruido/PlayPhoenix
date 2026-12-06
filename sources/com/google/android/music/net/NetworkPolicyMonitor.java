package com.google.android.music.net;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import com.google.android.music.log.Log;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.DebugUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class NetworkPolicyMonitor implements SharedPreferences.OnSharedPreferenceChangeListener {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.NET);
    private final Context mContext;
    private final ExecutorService mExecutorService;
    private final MusicPreferences mMusicPreferences;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private final List<StreamabilityChangeListener> mStreamabilityListeners = new ArrayList();
    private final List<DownloadabilityChangeListener> mDownloadabilityListeners = new ArrayList();
    private volatile boolean mIsStreamingAvailable = false;
    private volatile boolean mIsDownloadingAvailable = false;
    final NetworkConnectivityMonitor.NetworkChangedListener mNetworkChangedListener = new NetworkConnectivityMonitor.NetworkChangedListener() { // from class: com.google.android.music.net.NetworkPolicyMonitor.1
        @Override // com.google.android.music.net.NetworkConnectivityMonitor.NetworkChangedListener
        public void onNetworkChange() {
            NetworkPolicyMonitor.this.updateNetworkPolicy();
        }
    };

    /* loaded from: classes2.dex */
    public interface DownloadabilityChangeListener {
        void onDownloadabilityChanged(boolean isDownloadable);
    }

    /* loaded from: classes2.dex */
    public interface Factory {
        NetworkPolicyMonitor create(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, MusicPreferences musicPreferences, ExecutorService executorService);
    }

    /* loaded from: classes2.dex */
    public interface StreamabilityChangeListener {
        void onStreamabilityChanged(boolean isStreamable);
    }

    public NetworkPolicyMonitor(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, MusicPreferences musicPreferences, ExecutorService executorService) {
        this.mContext = context.getApplicationContext();
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        this.mMusicPreferences = musicPreferences;
        this.mExecutorService = executorService;
        networkConnectivityMonitor.registerNetworkChangeListener(this.mNetworkChangedListener);
        this.mMusicPreferences.registerOnSharedPreferenceChangeListener(this);
        updateNetworkPolicy();
    }

    public void destroy() {
        this.mMusicPreferences.unregisterOnSharedPreferenceChangeListener(this);
        this.mNetworkConnectivityMonitor.unregisterNetworkChangeListener(this.mNetworkChangedListener);
        this.mExecutorService.shutdown();
    }

    public boolean isStreamingAvailable() {
        return queryIsStreamingAvailable();
    }

    public boolean isStreamingAvailableIgnoringDownloadedOnlyMode() {
        return queryIsStreamingAvailableIgnoringDownloadedOnlyMode();
    }

    public boolean isDownloadingAvailable() {
        return queryIsDownloadingAvailable();
    }

    public void unregisterStreamabilityChangeListener(StreamabilityChangeListener listener) {
        synchronized (this.mStreamabilityListeners) {
            this.mStreamabilityListeners.remove(listener);
        }
    }

    public void registerStreamabilityChangeListener(StreamabilityChangeListener listener) {
        synchronized (this.mStreamabilityListeners) {
            this.mStreamabilityListeners.add(listener);
        }
    }

    public void unregisterDownloadabilityChangeListener(DownloadabilityChangeListener listener) {
        synchronized (this.mDownloadabilityListeners) {
            this.mDownloadabilityListeners.remove(listener);
        }
    }

    public void registerDownloadabilityChangeListener(DownloadabilityChangeListener listener) {
        synchronized (this.mDownloadabilityListeners) {
            this.mDownloadabilityListeners.add(listener);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
        updateNetworkPolicy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNetworkPolicy() {
        boolean z;
        if (!updateIsDownloadingAvailable()) {
            z = false;
        } else {
            z = true;
        }
        if (updateIsStreamingAvailable()) {
            z = true;
        }
        if (z) {
            this.mContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
        }
    }

    private boolean updateIsStreamingAvailable() {
        boolean queryIsStreamingAvailable = queryIsStreamingAvailable();
        if (queryIsStreamingAvailable == this.mIsStreamingAvailable) {
            return false;
        }
        this.mIsStreamingAvailable = queryIsStreamingAvailable;
        if (LOGV) {
            boolean z = this.mIsStreamingAvailable;
            boolean isUnmeteredWifiOrEthernetConnected = this.mNetworkConnectivityMonitor.isUnmeteredWifiOrEthernetConnected();
            boolean isMobileOrMeteredConnected = this.mNetworkConnectivityMonitor.isMobileOrMeteredConnected();
            StringBuilder sb = new StringBuilder(89);
            sb.append("Stream-ability status changed to (");
            sb.append(z);
            sb.append(") unmetered wifi/eth: ");
            sb.append(isUnmeteredWifiOrEthernetConnected);
            sb.append(" mobileOrMetered: ");
            sb.append(isMobileOrMeteredConnected);
            Log.i("NetworkPolicyMonitor", sb.toString());
        }
        notifyListenersStreamabilityChanged(queryIsStreamingAvailable);
        return true;
    }

    private boolean queryIsStreamingAvailable() {
        if (this.mMusicPreferences.isDownloadedOnlyMode()) {
            return false;
        }
        return queryIsStreamingAvailableIgnoringDownloadedOnlyMode();
    }

    private boolean queryIsStreamingAvailableIgnoringDownloadedOnlyMode() {
        if (this.mMusicPreferences.isStreamOnlyOnWifi()) {
            return this.mNetworkConnectivityMonitor.isUnmeteredWifiOrEthernetConnected();
        }
        return this.mNetworkConnectivityMonitor.isConnected();
    }

    private boolean updateIsDownloadingAvailable() {
        boolean queryIsDownloadingAvailable = queryIsDownloadingAvailable();
        if (queryIsDownloadingAvailable == this.mIsDownloadingAvailable) {
            return false;
        }
        this.mIsDownloadingAvailable = queryIsDownloadingAvailable;
        if (LOGV) {
            boolean z = this.mIsDownloadingAvailable;
            boolean isUnmeteredWifiOrEthernetConnected = this.mNetworkConnectivityMonitor.isUnmeteredWifiOrEthernetConnected();
            boolean isMobileOrMeteredConnected = this.mNetworkConnectivityMonitor.isMobileOrMeteredConnected();
            StringBuilder sb = new StringBuilder(91);
            sb.append("Download-ability status changed to (");
            sb.append(z);
            sb.append(") unmetered wifi/eth: ");
            sb.append(isUnmeteredWifiOrEthernetConnected);
            sb.append(" mobileOrMetered: ");
            sb.append(isMobileOrMeteredConnected);
            Log.i("NetworkPolicyMonitor", sb.toString());
        }
        notifyListenersDownloadabilityChanged(queryIsDownloadingAvailable);
        return true;
    }

    private boolean queryIsDownloadingAvailable() {
        if (this.mMusicPreferences.isOfflineDLOnlyOnWifi()) {
            return this.mNetworkConnectivityMonitor.isUnmeteredWifiOrEthernetConnected();
        }
        return this.mNetworkConnectivityMonitor.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class NotifyListenersStreamabilityChangedRunnable implements Runnable {
        private final boolean mIsStreamable;

        public NotifyListenersStreamabilityChangedRunnable(boolean isStreamable) {
            this.mIsStreamable = isStreamable;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (NetworkPolicyMonitor.this.mStreamabilityListeners) {
                for (StreamabilityChangeListener streamabilityChangeListener : NetworkPolicyMonitor.this.mStreamabilityListeners) {
                    streamabilityChangeListener.onStreamabilityChanged(this.mIsStreamable);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class NotifyListenersDownloadabilityChangedRunnable implements Runnable {
        private final boolean mIsDownloadable;

        public NotifyListenersDownloadabilityChangedRunnable(boolean isDownloadable) {
            this.mIsDownloadable = isDownloadable;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (NetworkPolicyMonitor.this.mDownloadabilityListeners) {
                for (DownloadabilityChangeListener downloadabilityChangeListener : NetworkPolicyMonitor.this.mDownloadabilityListeners) {
                    downloadabilityChangeListener.onDownloadabilityChanged(this.mIsDownloadable);
                }
            }
        }
    }

    private void notifyListenersStreamabilityChanged(final boolean isStreamable) {
        this.mExecutorService.execute(new NotifyListenersStreamabilityChangedRunnable(isStreamable));
    }

    private void notifyListenersDownloadabilityChanged(final boolean isDownloadable) {
        this.mExecutorService.execute(new NotifyListenersDownloadabilityChangedRunnable(isDownloadable));
    }

    /* loaded from: classes2.dex */
    public static class FactoryImpl implements Factory {
        @Override // com.google.android.music.net.NetworkPolicyMonitor.Factory
        public NetworkPolicyMonitor create(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, MusicPreferences musicPreferences, ExecutorService executorService) {
            return new NetworkPolicyMonitor(context, networkConnectivityMonitor, musicPreferences, executorService);
        }
    }
}
