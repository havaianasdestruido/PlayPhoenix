package com.google.android.music.ui.sync;

import android.content.SharedPreferences;
import android.os.Handler;
import android.util.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.DebugUtils;
import com.google.common.android.base.AndroidTicker;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class ConfigSyncListener implements SharedPreferences.OnSharedPreferenceChangeListener {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.SYNC);
    private boolean finished;
    private final Handler handler = new Handler();
    private final long lastSyncTimeMillis;
    private OnSyncCompleteCallback onSyncCompleteCallback;
    private final MusicPreferences prefs;
    private Stopwatch stopwatch;
    private long timeoutMillis;

    /* loaded from: classes2.dex */
    public interface OnSyncCompleteCallback {
        void onSyncComplete(MusicPreferences musicPreferences);
    }

    public ConfigSyncListener(MusicPreferences prefs) {
        this.prefs = (MusicPreferences) Preconditions.checkNotNull(prefs);
        this.lastSyncTimeMillis = prefs.getLastConfigSyncTimestampMillis();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
        if (isSyncFinished(key)) {
            this.finished = true;
            this.handler.post(new Runnable() { // from class: com.google.android.music.ui.sync.ConfigSyncListener$$Lambda$0
                private final ConfigSyncListener arg$1;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = ConfigSyncListener.this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.arg$1.bridge$lambda$0$ConfigSyncListener();
                }
            });
        }
    }

    public void listenWithTimeout(OnSyncCompleteCallback onSyncCompleteCallback, long timeout, TimeUnit timeUnit) {
        if (!this.finished) {
            this.onSyncCompleteCallback = onSyncCompleteCallback;
            this.timeoutMillis = timeUnit.toMillis(timeout);
            this.handler.postDelayed(new Runnable() { // from class: com.google.android.music.ui.sync.ConfigSyncListener$$Lambda$1
                private final ConfigSyncListener arg$1;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = ConfigSyncListener.this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.arg$1.bridge$lambda$0$ConfigSyncListener();
                }
            }, this.timeoutMillis);
            if (LOGV) {
                this.stopwatch = Stopwatch.createStarted(AndroidTicker.systemTicker());
            }
            long j = this.timeoutMillis;
            StringBuilder sb = new StringBuilder(56);
            sb.append("Waiting for sync to finish. Timeout=");
            sb.append(j);
            logv(sb.toString());
            return;
        }
        logv("Sync completed before callback registered, delivering results");
        onSyncCompleteCallback.onSyncComplete(this.prefs);
    }

    private boolean isSyncFinished(String key) {
        return "lastConfigSync".equals(key) && this.prefs.getLastConfigSyncTimestampMillis() > this.lastSyncTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: notifyListener */
    public void bridge$lambda$0$ConfigSyncListener() {
        if (this.onSyncCompleteCallback != null) {
            this.handler.removeCallbacksAndMessages(null);
            if (LOGV) {
                long elapsed = this.stopwatch.elapsed(TimeUnit.MILLISECONDS);
                if (elapsed < this.timeoutMillis) {
                    StringBuilder sb = new StringBuilder(85);
                    sb.append("Sync finished within deadline, delivering results. elapsedMillis=");
                    sb.append(elapsed);
                    logv(sb.toString());
                } else {
                    logv("Deadline reached, delivering results anyway.");
                }
            }
            this.onSyncCompleteCallback.onSyncComplete(this.prefs);
        }
        cancel();
    }

    public void cancel() {
        this.prefs.unregisterOnSharedPreferenceChangeListener(this);
        this.onSyncCompleteCallback = null;
        logv("Canceled");
    }

    private void logv(String message) {
        if (LOGV) {
            Log.d("ConfigSyncListener", message);
        }
    }
}
